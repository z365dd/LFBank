package com.adtec.starring_abf.busi.mlpp.pub.outSvc.fbat.service;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlRsltQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlRsltQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlSubmitReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlSubmitResDTO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class FBatService {
	// 单例模式
	private static FBatService inst = null;

	private FBatService() {
	}

	public static synchronized FBatService getInstance() {
		if (inst == null) {
			inst = new FBatService();
		}
		return inst;
	}

	/**
	 * 调用批量组件服务
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FBatCtrlSubmitResDTO callFBatCtrlSubmit(FBatCtrlSubmitReqDTO reqDTO) {
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1600";
		String logFile = PubUtil.getLogFile();
		try {
			// 赋值请求报文
//			LppsUtils.setAipsReqHead(reqDTO.getPlatDate(), reqDTO.getPlatSeq(), svcName, "批量代发代扣文件上送");
			LppsUtils.setAipsReqHead(reqDTO.getBatDate(), reqDTO.getPlatSeq(), svcName, "批量代发代扣文件上送");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			req.setValue("pldlibho", reqDTO.getBatBusiNo());
			req.setValue("ywzlbhao", reqDTO.getBusiTpNo());
			req.setValue("danwebho", reqDTO.getEntrNo());
			req.setValue("shoufubz", reqDTO.getRecvPayFlg());
			req.setValue("dawezhha", reqDTO.getEntrAcct());
			req.setValue("danweimc", reqDTO.getEntrAcctName());
			req.setValue("plclmich", reqDTO.getBatFile());
			req.setValue("chliriqi", reqDTO.getBatDate());
			req.setValue("zongjine", reqDTO.getTotAmt());
			req.setValue("zongbshu", reqDTO.getTotNum());
			req.setValue("jiamiibz", "0"); // 加密标志1--是 0--否
			req.setValue("zhaiyodm", reqDTO.getSumCode());
			req.setValue("zhaiyoms", reqDTO.getSumDesc());
			req.setValue("xitongma", reqDTO.getSysCode());
			req.setValue("sfjichyh", "1"); // 用户名是否检查标志 1-是 0-否
			req.setValue("huobdaih", "01"); // 货币代号
			req.setValue("chaohubz", "0"); // 钞汇标志
			req.setValue("jishclbz", reqDTO.getDealFlg());
			req.setValue("zdkzbzhi", reqDTO.getAutoFlg());
			req.setValue("jioyywcj", reqDTO.getTranSence());

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);
			TrcLog.log(logFile, "调用核心批量请求成功");
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");

			// 取输出数据对象
			FBatCtrlSubmitResDTO resDTO = new FBatCtrlSubmitResDTO();
			resDTO.setBatNo((String) resOutput.getValue("weituoho"));
			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			TrcLog.log(logFile, e.getMessage());
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

	/**
	 * 调用批量组件服务
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public List<FBatCtrlRsltQryResDTO> callFBatCtrlRsltQry(FBatCtrlRsltQryReqDTO reqDTO) throws Exception {
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1604";
		String logFile = PubUtil.getLogFile();

		try {
			// 赋值请求报文
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "批量代发代扣文件上送");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			req.setValue("weituoho", reqDTO.getBatNo());
			// 如果委托号为空的话用文件名去查询
			if (StringTool.isNullOrEmpty(reqDTO.getBatNo())) {
				req.setValue("plclmich", reqDTO.getFileName()); // 批量处理文件名
				req.setValue("weitriqi", reqDTO.getBatDate());
			}
			req.setValue("caozbzhi", reqDTO.getOperaTp());
			req.setValue("qishibis", reqDTO.getBegNum()); // 开始笔数
			if (reqDTO.getQryNum() == 0) {
				reqDTO.setQryNum(20);
			}
			req.setValue("chxunbis", reqDTO.getQryNum()); // 查询笔数
			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			FieldSDO listSdo = resOutput.getItemList().get("listnm01");
			List<FBatCtrlRsltQryResDTO> lists = new ArrayList<FBatCtrlRsltQryResDTO>();
			if (listSdo != null) {
				List<Object> objlists = listSdo.get();
				for (int i = 0; i < listSdo.size(); i++) {
					CompSDO objlist = (CompSDO) objlists.get(i);
					FBatCtrlRsltQryResDTO resDto = new FBatCtrlRsltQryResDTO();
					resDto.setBatSeq((String) objlist.getValue("weituoho"));
					resDto.setTotAmt((double) objlist.getValue("zongjine"));
					resDto.setTotNum((long) objlist.getValue("zongbshu"));
					resDto.setFailAmt((double) objlist.getValue("shbajine"));
					resDto.setFailNum((long) objlist.getValue("shbabshu"));
					resDto.setSuccAmt((double) objlist.getValue("chgojine"));
					resDto.setSuccNum((long) objlist.getValue("chgobshu"));
					resDto.setBatFileName((String) objlist.getValue("plclmich")); //批处理文件名
					resDto.setSuccFileName((String) objlist.getValue("cgclmich"));
					resDto.setFailFileName((String) objlist.getValue("sbclmich"));
					resDto.setFileName((String) objlist.getValue("huipawej"));
					resDto.setStat((String) objlist.getValue("weituozt"));
					resDto.setErrMsg((String) objlist.getValue("cuowuxix"));
					lists.add(resDto);
				}
			}
			return lists;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			TrcLog.log(logFile, e.getMessage());
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}
}
