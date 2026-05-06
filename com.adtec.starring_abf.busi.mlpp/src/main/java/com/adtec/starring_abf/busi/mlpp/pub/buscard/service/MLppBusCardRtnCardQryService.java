package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 退卡登记查询
 */
public class MLppBusCardRtnCardQryService {
	// 单例模式
	private static MLppBusCardRtnCardQryService inst = null;

	private MLppBusCardRtnCardQryService() {
	}

	public static synchronized MLppBusCardRtnCardQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardRtnCardQryService();
		}
		return inst;
	}

	public MLppBusCardRtnCardQryResDTO cardRtnQry(MLppBusCardRtnCardQryReqDTO reqDTO) {
		MLppBusCardRtnCardQryResDTO resDTO = new MLppBusCardRtnCardQryResDTO();

		BusCardAcctDao acctDao = BusCardAcctDao.getInstance();
		try {
			BusCardAcctDO whereBusCardAcctDO = new BusCardAcctDO();
			whereBusCardAcctDO.setAppId(reqDTO.getAppId());
			whereBusCardAcctDO.setAcct(reqDTO.getAcct());
			whereBusCardAcctDO.setCertNo(reqDTO.getCertNo());
			int reqRecNum = (int) reqDTO.getReqRecNum();
			int pagNum = (int) reqDTO.getPagNum();
			Map<String, Object> countTotal = acctDao.countTotal(whereBusCardAcctDO, reqDTO.getStat());
			Object object = countTotal.get("TOT_NUM");
			long totNum = 0L;
			if(null != object){
				totNum = (Long) object;
			}
			resDTO.setTotNum(totNum);
			List<MLppBusCardRtnCardQryResListDTO> resListDTO = new ArrayList<MLppBusCardRtnCardQryResListDTO>();
			if(totNum > 0){
				List<BusCardAcctDO> listAcct = acctDao.listBusCardAcctDORtn(whereBusCardAcctDO, reqDTO.getStat(),pagNum,reqRecNum);
				if(listAcct.size()>0){
					resDTO.setRecNum(listAcct.size());
					for (BusCardAcctDO busCardAcctDO : listAcct) {
						MLppBusCardRtnCardQryResListDTO resList = new MLppBusCardRtnCardQryResListDTO();
						// 非退卡成功，则查询等待天数。
						if (!BusCardAcctDO.STAT_RTN_SUCC.equals(busCardAcctDO.getStat())) {
							//如果是英才卡 无需查询 等待天数和金额都是0
							if(BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(busCardAcctDO.getCardKd())){
								resList.setDays("0");
								resList.setRfndAmt(0.00);
							}else{
								//如果已经调用公交退卡成功 返回等待天数为0 退款金额从本地获取
								if(!StringTool.isNullOrEmpty(busCardAcctDO.getShortRmrk())){
									resList.setDays("0");
									resList.setRfndAmt(busCardAcctDO.getRfndAmt());
								}else{
									if(StringTool.isNullOrEmpty(reqDTO.getAppId())){
										reqDTO.setAppId(busCardAcctDO.getAppId());
									}
									callOcpCardRtnQry(reqDTO, resList);
									busCardAcctDO.setRfndAmt(resList.getRfndAmt());// 退款金额更新
									acctDao.updateAcct(busCardAcctDO, busCardAcctDO);
								}
							}
						} else {
							resList.setDays("0");
							resList.setRfndAmt(busCardAcctDO.getRfndAmt());
						}
						resList.setAppId(busCardAcctDO.getAppId());
						resList.setAcct(busCardAcctDO.getAcct());
						resList.setAcctName(busCardAcctDO.getAcctName());
						resList.setCertNo(busCardAcctDO.getCertNo());
						resList.setCertTp(busCardAcctDO.getCertTp());
						resList.setRfndTp(busCardAcctDO.getRfndTp());
						resList.setRegDate(busCardAcctDO.getRegDate());
						resList.setCardKd(busCardAcctDO.getCardKd());
						resList.setBrch(busCardAcctDO.getBrch());
						resList.setTlrNo(busCardAcctDO.getTlrNo());
						resList.setReqSeq(busCardAcctDO.getReqSeq());
						resList.setOthSeq(busCardAcctDO.getOthSeq());
						resList.setTranTime(busCardAcctDO.getRegTime());
						String stat = "0";
						if (BusCardAcctDO.STAT_RTN_SUCC.equals(busCardAcctDO.getStat())) {
							stat = "1";
						}
						//只有英才卡才会查询到激活状态 2-正常
						if(BusCardAcctDO.STAT_ACTIVE.equals(busCardAcctDO.getStat())){
							stat = "2";
						}
						//如果公交卡状态不是退卡成功 但是调用公交卡退卡登记成功 状态为3-已解约未退款
//						if(!BusCardAcctDO.STAT_RTN_SUCC.equals(busCardAcctDO.getStat())
//								&& !StringTool.isNullOrEmpty(busCardAcctDO.getShortRmrk())){
//							stat = "3";
//						}
						resList.setStat(stat);
						resListDTO.add(resList);
					}
				}
			}
			resDTO.setMLppBusCardRtnCardQryResListDTOList(resListDTO);
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

	// 调用外联退卡登记查询
	public void callOcpCardRtnQry(MLppBusCardRtnCardQryReqDTO reqDTO, MLppBusCardRtnCardQryResListDTO resList) {
		try {
			String logFile = PubUtil.getLogFile();

			// 获取数据对象
			DtaInfo dtaInfo = DtaInfo.getInstance();
			String svcName = dtaInfo.getSvcName().replace("MLpp", "");
			CompSDO req = ElemUtil.getRootSDO(svcName.toUpperCase() + "_REQ");
			// 服务码前面加关联系统编号了。
			String realSvcName = reqDTO.getOthSys() + "_" + svcName;

			String othSeq = LppsUtils.getLfBankSeq();
			// 报文头请求日期和流水号
			AppHeadUtil.setReqDate(PubUtil.getPlatDate());
			AppHeadUtil.setReqSeq(othSeq);
			// 公交卡公共部分赋值
			req.setValue("BTYPE", "3014");
//			req.setValue("OPNO", jrnlDO.getTlrNo());
//			req.setValue("TERNO", jrnlDO.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号

			// call外联服务
			ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
			PubUtil.dtaCall("MLPP_OUTPUT", realSvcName);
			CompSDO res = ElemUtil.getRootSDO(svcName.toUpperCase() + "_RES");
			String code = (String) res.getValue("RESULT");
			String msg = (String) res.getValue("RESMSG");
			TrcLog.info(logFile, "公交三方返回code=[%s], msg[%s]", code, msg);
			// 9000-成功；9990-重复提交；9999 未知错误；9998 未找到匹配的业务;....
			if (!"9000".equals(code)) {
				throw PubUtil.getBaseException("20000009", msg);
			}
			CompSDO output = (CompSDO) res.getValue("OUTPUT");
			resList.setDays((String) output.getValue("DAYS"));
			String amt = (String) output.getValue("RETURNMONEY");
			resList.setRfndAmt(LppsUtils.FenToYuan(amt)); // 金额单位是分
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}
	}

}
