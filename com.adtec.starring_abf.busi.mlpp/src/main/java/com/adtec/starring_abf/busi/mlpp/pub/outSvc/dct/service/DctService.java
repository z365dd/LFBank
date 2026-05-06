package com.adtec.starring_abf.busi.mlpp.pub.outSvc.dct.service;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctCalculateReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctCalculateReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctCalculateResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctCalculateResDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctPayReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctPayReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctPayResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctPayResDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsResDTO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：DctService.java<br>
 * 功能说明：营销平台服务<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月9日下午2:30:16<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月9日 yangjqa 创建<br>
 */
public class DctService {
	// 单例模式
	private static DctService inst = null;

	private DctService() {
	}

	public static synchronized DctService getInstance() {
		if (inst == null) {
			inst = new DctService();
		}
		return inst;
	}

	/**
	 * 调用营销平台-优惠计算
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public DctCalculateResDTO callDctCalculate(DctCalculateReqDTO reqDTO, String platDate, String platSeq) {

		String dtaName = "AIPS_XML_CLT";
		String svcName = "OT02005";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "优惠信息查询");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO reqRoot = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) reqRoot.getValue("input");
//			req.setValue("channelNo", reqDTO.getChnlNo()); // 渠道号
			req.setValue("channelNo", LppsUtils.LPPS_CHNL); // 渠道， 核销使用自己的，否则对账文件会在其他系统的目录。
			req.setValue("coreUserNo", reqDTO.getCustNo()); // 用户核心客户号
			req.setValue("cardNo", reqDTO.getCard()); // 用户支付银行卡号
			req.setValue("mchntNo", reqDTO.getBusiNo()); // 商户号，平台配置需要与营销配置一致。
			req.setValue("preAmount", reqDTO.getTotAmt()); // 待支付金额

			// 20230920营销平台接口变动，需要上送计算随机立减金额。生活缴费平台都需要上送。
			req.setValue("isCountRandom", "1"); // 1-计算随机优惠金额。0-不计算。生活缴费平台固定上送1.

			// 优惠信息列表
			int size = reqDTO.getDctCalculateReqDctListDTOList().size();
			for (int i = 0; i < size; i++) {
				DctCalculateReqDctListDTO dctCalculateReqDctListDTO = reqDTO.getDctCalculateReqDctListDTOList().get(i);
				CompSDO dicList = (CompSDO) req.getValue("discountInfoList", i);
				dicList.setValue("discounId", dctCalculateReqDctListDTO.getDctId());
				dicList.setValue("discountName", dctCalculateReqDctListDTO.getDctName());
				dicList.setValue("discountType", dctCalculateReqDctListDTO.getDctTp());
				dicList.setValue("discountSubType", dctCalculateReqDctListDTO.getDctSubTp());
				dicList.setValue("discountAmount", dctCalculateReqDctListDTO.getDctAmt());
			}

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			// 取输出数据对象
			DctCalculateResDTO resDTO = new DctCalculateResDTO();

			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");

			resDTO.setPrctlAmt(Double.parseDouble((String) resOutput.getValue("payAmount")));
			resDTO.setDctAmt(Double.parseDouble((String) resOutput.getValue("discountAmount")));
			resDTO.setRandomAmt(Double.parseDouble((String) resOutput.getValue("randomDiscountAmt")));
			// 可能有随机优惠金额，这种类型的优惠，渠道默认都送0，需要以营销平台返回的为准。
			List<DctCalculateResDctListDTO> lists = new ArrayList<DctCalculateResDctListDTO>();
			FieldSDO disSdo = resOutput.getItemList().get("countDiscountInfoList");
			if (disSdo != null) {
				List<Object> disListsSrc = disSdo.get();
				for (int i = 0; i < disListsSrc.size(); i++) {
					CompSDO disList = (CompSDO) disListsSrc.get(i);
					DctCalculateResDctListDTO resListDto = new DctCalculateResDctListDTO();
					resListDto.setDctId((String) disList.getValue("discounId"));
					resListDto.setDctName((String) disList.getValue("discountName"));
					resListDto.setDctTp((String) disList.getValue("discountType"));
					resListDto.setDctSubTp((String) disList.getValue("discountSubType"));
					resListDto.setDctAmt(Double.parseDouble((String) disList.getValue("discountAmount")));
					resListDto.setDctBankAmt(Double.parseDouble((String) disList.getValue("bankCostAmt")));
					resListDto.setDctMertAmt(Double.parseDouble((String) disList.getValue("mercCostAmt")));

					lists.add(resListDto);
				}
			}
			resDTO.setLists(lists);

			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());

			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

	/**
	 * 调用营销平台-优惠核销
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public DctPayResDTO callDctPay(DctPayReqDTO reqDTO, String platDate, String platSeq) {

		String dtaName = "AIPS_XML_CLT";
		String svcName = "OT02002";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(platDate, platSeq, svcName, "优惠核销");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO reqRoot = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) reqRoot.getValue("input");
//			req.setValue("channelNo", reqDTO.getChnlNo()); // 渠道号
			req.setValue("channelNo", LppsUtils.LPPS_CHNL); // 渠道， 核销使用自己的，否则对账文件会在其他系统的目录。
			req.setValue("coreUserNo", reqDTO.getCustNo()); // 用户核心客户号
			req.setValue("userMobile", reqDTO.getPhoneNo()); // 用户手机号

			req.setValue("cardNo", reqDTO.getCard()); // 用户支付银行卡号
			req.setValue("mchntNo", reqDTO.getBusiNo()); // 商户号，平台配置需要与营销配置一致。
			req.setValue("orderAmount", reqDTO.getTotAmt()); // 订单金额
			req.setValue("payAmount", reqDTO.getPrctlAmt()); // 实付金额
			req.setValue("discountAmount", reqDTO.getDctAmt()); // 优惠金额
			req.setValue("orderNo", reqDTO.getOrdNo()); // 缴费标识
			req.setValue("payWayType", "lfbankcard"); // 支付方式 wepay微信支付alipay支付宝支付 unionpay银联支付 lfbankcard廊坊银行本行卡支付
			req.setValue("userName", reqDTO.getUserName());
			
			// 优惠信息列表
			int size = reqDTO.getDctPayReqDctListDTOList().size();
			for (int i = 0; i < size; i++) {
				DctPayReqDctListDTO dctPayReqDctListDTO = reqDTO.getDctPayReqDctListDTOList().get(i);
				CompSDO dicList = (CompSDO) req.getValue("discountInfoList", i);
				dicList.setValue("discounId", dctPayReqDctListDTO.getDctId());
				dicList.setValue("discountName", dctPayReqDctListDTO.getDctName());
				dicList.setValue("discountType", dctPayReqDctListDTO.getDctTp());
				dicList.setValue("discountSubType", dctPayReqDctListDTO.getDctSubTp());
				dicList.setValue("discountAmount", dctPayReqDctListDTO.getDctAmt());
				dicList.setValue("discountQuota", dctPayReqDctListDTO.getDctQta());
			}

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			// 取输出数据对象
			DctPayResDTO resDTO = new DctPayResDTO();
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");

			resDTO.setOrdNo((String) resOutput.getValue("orderNo"));
			resDTO.setDctAmt(Double.parseDouble((String) resOutput.getValue("discountAmount")));
			resDTO.setBusiNo((String) resOutput.getValue("mchntNo"));
			List<DctPayResDctListDTO> lists = new ArrayList<DctPayResDctListDTO>();
			FieldSDO disSdo = resOutput.getItemList().get("settlementInsoList");
			if (disSdo != null) {
				List<Object> disListsSrc = disSdo.get();
				for (int i = 0; i < disListsSrc.size(); i++) {
					CompSDO disList = (CompSDO) disListsSrc.get(i);
					DctPayResDctListDTO resListDto = new DctPayResDctListDTO();
					resListDto.setDctId((String) disList.getValue("discounId"));
					resListDto.setDctTp((String) disList.getValue("discountType"));
					resListDto.setDctBankAcct((String) disList.getValue("mompAcctNo"));
					resListDto.setDctBankBrch((String) disList.getValue("bankInstId"));
					resListDto.setDctBankAcctName((String) disList.getValue("acctName"));
					resListDto.setDctMertAcct((String) disList.getValue("mchntAcctNo"));
					resListDto.setDctMertBrch((String) disList.getValue("mchntBankInstId"));
					resListDto.setDctMertBrchName((String) disList.getValue("mchntAcctName"));
					resListDto.setDctBankAmt(Double.parseDouble((String) disList.getValue("bankSubsidy")));
					resListDto.setDctMertAmt(Double.parseDouble((String) disList.getValue("mchntSubsidy")));
					resListDto.setDctFeeTp((String) disList.getValue("mchntFeeDiscountMethod"));
					resListDto.setDctBankPart((String) disList.getValue("bankPercent"));
					resListDto.setDctMertPart((String) disList.getValue("mchntPercent"));
					resListDto.setDctDesc((String) disList.getValue("discountDesc"));
					resListDto.setDctShareTp((String) disList.getValue("mompType"));
					lists.add(resListDto);
				}
			}
			resDTO.setDctPayResDctListDTOList(lists);
			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

	/**
	 * 调用营销平台-优惠冲正
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public void callDctRevs(DctRevsReqDTO reqDTO, String platDate, String platSeq) {
		String dtaName = "AIPS_XML_CLT";
		String svcName = "OT02003";
		String logFile = PubUtil.getLogFile();
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(platDate, platSeq, svcName, "优惠核销");

			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO reqRoot = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) reqRoot.getValue("input");

//			req.setValue("channelNo", reqDTO.getChnlNo()); // 渠道号
			req.setValue("channelNo", LppsUtils.LPPS_CHNL); // 渠道， 核销使用自己的，否则对账文件会在其他系统的目录。
			req.setValue("coreUserNo", reqDTO.getCustNo()); // 用户核心客户号
			req.setValue("userMobile", reqDTO.getPhoneNo()); // 用户手机号

			req.setValue("cardNo", reqDTO.getCard()); // 用户支付银行卡号
			req.setValue("mchntNo", reqDTO.getBusiNo()); // 商户号，平台配置需要与营销配置一致。
			req.setValue("orderAmount", reqDTO.getTotAmt()); // 订单金额
			req.setValue("payAmount", reqDTO.getPrctlAmt()); // 实付金额
			req.setValue("discountAmount", reqDTO.getDctAmt()); // 优惠金额
			req.setValue("orderNo", reqDTO.getOrdNo()); // 缴费标识
			req.setValue("payWayType", "lfbankcard"); // 支付方式 wepay微信支付alipay支付宝支付 unionpay银联支付 lfbankcard廊坊银行本行卡支付
			req.setValue("userName", reqDTO.getUserName());

			// 优惠信息列表
			int size = reqDTO.getDctRevsReqDctListDTOList().size();
			for (int i = 0; i < size; i++) {
				DctRevsReqDctListDTO dctPayReqDctListDTO = reqDTO.getDctRevsReqDctListDTOList().get(i);
				CompSDO dicList = (CompSDO) req.getValue("discountInfoList", i);
				dicList.setValue("discounId", dctPayReqDctListDTO.getDctId());
				dicList.setValue("discountName", dctPayReqDctListDTO.getDctName());
				dicList.setValue("discountType", dctPayReqDctListDTO.getDctTp());
				dicList.setValue("discountSubType", dctPayReqDctListDTO.getDctSubTp());
				dicList.setValue("discountAmount", dctPayReqDctListDTO.getDctAmt());
				dicList.setValue("discountQuota", dctPayReqDctListDTO.getDctQta());
			}

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			// 取输出数据对象
			DctRevsResDTO resDTO = new DctRevsResDTO();
			resDTO.setRsltFlg((String) resOutput.getValue("busiStatus"));
			resDTO.setRsltMsg((String) resOutput.getValue("busiMsg"));

			// 再根据业务状态判断交易是否成功.00-成功，01-失败
			if (!"00".equals(resDTO.getRsltFlg())) {
				throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "优惠核销冲正失败：" + resDTO.getRsltMsg());
			}
		} catch (BaseException bex) {
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String outElemName = svcLogic.getOutElemName();
			String errCode = (String) ElemUtil.get(outElemName + "." + svcName + "_PUB_RES.sys.erorcd", 0);
			String errMsg = (String) ElemUtil.get(outElemName + "." + svcName + "_PUB_RES.sys.erortx", 0);
			// 订单已冲正
			if ("ER1729".equals(errCode)) {
				CLog.info(logFile, "%s, 返回 信息%s", () -> "订单已冲正，当做冲正成功处理", () -> errMsg);
			} else {
				throw bex;
			}
		} catch (Exception e) {
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}
}
