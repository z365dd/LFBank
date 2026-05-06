package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.Base64;
import java.util.Map;

import org.apache.commons.collections4.map.HashedMap;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;

/**
 * 圈存/充值
 */
public class MLppBusCardRechargeService {
	// 单例模式
	private static MLppBusCardRechargeService inst = null;

	private MLppBusCardRechargeService() {
	}

	public static synchronized MLppBusCardRechargeService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardRechargeService();
		}
		return inst;
	}

	/**
	 * 公交卡圈存
	 * 
	 * @param reqDTO
	 * @return
	 */
	public MLppBusCardRechargeResDTO busCardRecharge(MLppBusCardRechargeReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		BusCardJrnlDao jrnlDao = BusCardJrnlDao.getInstance();
		MLppBusCardRechargeResDTO resDTO = new MLppBusCardRechargeResDTO();
		// 公共检查
		BusCardAcctDO acctDO = cardActiveCheck(reqDTO);
		boolean flg = false;
		BusCardJrnlDO jrnlDO = new BusCardJrnlDO();
		try {
			// 登记流水
			buildJrnl(jrnlDO, reqDTO, acctDO);
			flg = true;
			TrcLog.info(logFile, "流水登记完成");
			// 调用公交卡系统下发圈存指令
			callOcpCardRecharge(reqDTO, jrnlDO, resDTO);
			TrcLog.info(logFile, "调用三方公交卡下发圈存指令完成");
			if (!StringTool.isNullOrEmpty(reqDTO.getPwd())) {
				// 密码字段特殊处理(为了适配核心记账通用逻辑)
				Map<String, Object> map = new HashedMap<String, Object>();
				map.put("pwd", reqDTO.getPwd());
				map.put("pwdTp", "11");// 11-交易密码， 00-不校验
				String clob = JSON.toJSONString(map);
				String msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));
				ElemUtil.put("STARRING_REQ[0].LOCAL_HEAD[0].MSG_CLOB", msgClob);
			}
			// 调用核心记账
			dealPayCallHost(jrnlDO, acctDO);
			TrcLog.info(logFile, "调用核心1650记账成功");
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_SUCC);
			jrnlDO.setRetCode(CommUtil.SUCCESS_CODE);
			jrnlDO.setRetMsg("交易成功");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			if (e instanceof BaseException) {
				BaseException bException = (BaseException) e;
				jrnlDO.setRetCode(bException.getErrorCode());
				jrnlDO.setRetMsg(bException.getErrorDesc());
			} else {
				jrnlDO.setRetCode(CommUtil.ERROR_NORMAL);
				jrnlDO.setRetMsg(e.getMessage());
			}
			throw e;
		} finally {
			if (flg) {
				jrnlDao.updateJrnl(jrnlDO, jrnlDO);
			}
		}
		return resDTO;
	}

	/**
	 * 调用核心记账
	 * 
	 * @param jrnlDO
	 */
	public void dealPayCallHost(BusCardJrnlDO jrnlDO, BusCardAcctDO acctDO) {
		BaseException ex = null;
		String logFile = PubUtil.getLogFile();
		jrnlDO.setReqHostDate(jrnlDO.getPlatDate());
		jrnlDO.setReqHostSeq(LppsUtils.getLfBankSeq());
		try {
			// 调用记账
			FActTranAcctSingleReqDTO factReqDTO = new FActTranAcctSingleReqDTO();
			factReqDTO.setDeAcct(jrnlDO.getPayAcct());
			factReqDTO.setDeAcctName(jrnlDO.getPayAcctName());
			factReqDTO.setDeCurr("01");
			factReqDTO.setCrAcct(jrnlDO.getPayeeAcct());
			factReqDTO.setCrAcctName(jrnlDO.getPayeeAcctName());
			factReqDTO.setTranAmt(jrnlDO.getTranAmt());
			factReqDTO.setSumCode(jrnlDO.getSumCode());
			factReqDTO.setSumDesc(jrnlDO.getSumDesc());
			factReqDTO.setBusiNo(jrnlDO.getBusiNo());
			// 现转标识-转账
			factReqDTO.setPayTp(BookDOConst.PAY_TYPE_TRAN);
			// 业务种类编码
			factReqDTO.setBusiKdNo(jrnlDO.getBusiKd());
			// 00--同业客户,01--对私客户,02--对公客户,03--内部客户
			factReqDTO.setDeAcctTp("01");
			factReqDTO.setCrAcctTp("03");
			// 对手金融机构字段赋值。
			// 借方金融机构信息。如果交易类型为转账。则调用1671查询账户信息
			factReqDTO.setDeOrgCode(acctDO.getOpenCustBrch());
			factReqDTO.setDeOrgName(acctDO.getOpenCustBrchName());
			factReqDTO.setDeOrgTp("13");

			// 处理贷方的金融机构信息。
			factReqDTO.setCrOrgTp("13");
			factReqDTO.setCrOrgName("廊坊银行股份有限公司");
			String crOrgCode = "";
			if (!StringTool.isNullOrEmpty(factReqDTO.getCrAcct()) && factReqDTO.getCrAcct().length() > 6) {
				crOrgCode = factReqDTO.getCrAcct().substring(0, 6);
			}
			factReqDTO.setCrOrgCode(crOrgCode);

			FActTranAcctSingleResDTO factTranAcctSingleResDTO = HostService.getInstance()
					.callFActTranAcctSingle(factReqDTO, jrnlDO.getReqHostDate(), jrnlDO.getReqHostSeq());

			// 状态赋值
			jrnlDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
			jrnlDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
			jrnlDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());

		} catch (BaseException e) {
			ex = e;
			// 状态赋值
			if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
			} else {
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
			}

			// 记账失败的登记核心返回的日期和流水。
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String outElemName = svcLogic.getOutElemName();
			String hostDate = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyirq");
			String hostSeq = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyils");
			jrnlDO.setHostDate(hostDate);
			jrnlDO.setHostSeq(hostSeq);
			jrnlDO.setRetCode(e.getErrorCode());
			jrnlDO.setRetMsg(e.getErrorDesc());

			String errCode = SysHeadResUtil.getRetCode();
			String errMsg = SysHeadResUtil.getRetMsg();
			String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
			if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
				jrnlDO.setRetCode(retCode);
				jrnlDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
			} else {
				String txStat = SysHeadResUtil.getTranStat();
				if (!StringTool.isNullOrEmpty(txStat) && CommUtil.TRAN_STAT_TIMEOUT.equals(txStat)) {
					String retMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]");
					errCode = retCode;
					errMsg = retMsg;
				}
				if (StringTool.isNullOrEmpty(errCode)) {
					errCode = CommUtil.ERROR_NORMAL;
				}
				if (StringTool.isNullOrEmpty(errMsg)) {
					errMsg = "通用系统错误";
				}

				jrnlDO.setRetCode(errCode);
				jrnlDO.setRetMsg(errMsg);
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
			}
			throw e;
		} finally {
			// 如果核心记账超时，发起冲正。
			if (BusCardJrnlDO.STAT_TIMEOUT.equals(jrnlDO.getHostStat())) {
				TrcLog.info(logFile, "记账超时，准备冲正");
				revsHost(jrnlDO, ex);
			}
		}
	}

	/**
	 * 流水表赋值
	 * 
	 * @param jrnlDO
	 * @param reqDTO
	 */
	public void buildJrnl(BusCardJrnlDO jrnlDO, MLppBusCardRechargeReqDTO reqDTO, BusCardAcctDO acctDO) {
		BusCardJrnlDao jrnlDao = BusCardJrnlDao.getInstance();

		jrnlDO.setPlatDate(PubUtil.getPlatDate());
		jrnlDO.setPlatSeq((String) PubUtil.getLocalMap().get("PLAT_SEQ"));
		jrnlDO.setReqDate(SysHeadUtil.getChnlDate());
		jrnlDO.setReqSeq(SysHeadUtil.getChnlSeq());
		jrnlDO.setTranTp(BusCardJrnlDO.TRAN_TP_CHARGE); // 圈存
		jrnlDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		jrnlDO.setChnlNo(SysHeadUtil.getChnlNo());
		jrnlDO.setTranStat(BusCardJrnlDO.STAT_INIT);
		jrnlDO.setHostStat(BusCardJrnlDO.STAT_INIT);
		jrnlDO.setOthStat(BusCardJrnlDO.STAT_INIT);
		jrnlDO.setOthDate(jrnlDO.getPlatDate());
		jrnlDO.setOthSeq(LppsUtils.getLfBankSeq());
		jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_NO);
		jrnlDO.setAppId(reqDTO.getAppId());
		jrnlDO.setOthSys(reqDTO.getOthSys());
		// 圈存金额
		jrnlDO.setTranAmt(reqDTO.getTranAmt());
		jrnlDO.setPayAcct(reqDTO.getAcct());
		jrnlDO.setPayAcctName(acctDO.getAcctName());
		jrnlDO.setCertNo(acctDO.getCertNo());
		jrnlDO.setCertTp(acctDO.getCertTp());
		jrnlDO.setPhoneNo(acctDO.getPhoneNo());

		// 根据业务编号获取对应的清算账户和内部户。
		ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
		jrnlDO.setPayeeAcct(paraEntrDO.getIntrmAcct());// 内部账户
		jrnlDO.setPayeeAcctName(paraEntrDO.getIntrmAcctName());// 内部账户名称
		jrnlDO.setBusiNo(LocalHeadUtil.getBusiNo());
		jrnlDO.setBusiName(ParaBusiBaseDO.getBusiName());

		// 摘要代码
		jrnlDO.setSumCode(ParaBusiDO.getMLppPayOnlinePaySumCode());
		jrnlDO.setSumDesc(ParaBusiDO.getMLppPayOnlinePaySumDesc());
		// 业务种类编码， 记账和对账都要使用
		jrnlDO.setBusiKd(ParaBusiDO.getMLppPayOnlinePayBusiKdNo());
		if (StringTool.isNullOrEmpty(jrnlDO.getBusiKd())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "核心记账业务种类编码未配置");
		}

		jrnlDO.setTermNo(AppHeadUtil.getTermNo());
		jrnlDO.setBrch(AppHeadUtil.getBrch());
		jrnlDO.setTlrNo(AppHeadUtil.getTlrNo());

		jrnlDO.setLockStat("N");
		jrnlDO.setChkStat("00");

		jrnlDao.insertJrnl(jrnlDO);
	}

	public BusCardAcctDO cardActiveCheck(MLppBusCardRechargeReqDTO reqDTO) {
		BusCardAcctDao acctDao = BusCardAcctDao.getInstance();
		// 检查卡号是否已经激活
		BusCardAcctDO acctDO = acctDao.getBusCardAcctById(reqDTO.getAppId());
		if (acctDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡信息不存在");
		} else if (BusCardAcctDO.STAT_NOT_ACTIVE.equals(acctDO.getStat())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡未激活");
		} else if (BusCardAcctDO.STAT_RTN_REG.equals(acctDO.getStat())
				|| BusCardAcctDO.STAT_RTN_FAIL.equals(acctDO.getStat())
				|| BusCardAcctDO.STAT_RTN_TIMEOUT.equals(acctDO.getStat())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已申请退卡，不能进行圈存");
		}

		// 英才卡不用充值
		if (BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(acctDO.getCardKd())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "英才卡不能进行圈存");
		}

		if (LppsUtils.compareZeroAmt(reqDTO.getTranAmt()) <= 0
				|| LppsUtils.compareZeroAmt(LppsUtils.sub(reqDTO.getTranAmt(), 1000)) > 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "圈存金额不合法");
		}

		return acctDO;
	}

	// 调用外联平台公交卡激活
	public void callOcpCardRecharge(MLppBusCardRechargeReqDTO reqDTO, BusCardJrnlDO jrnlDO,
			MLppBusCardRechargeResDTO resDTO) {
		try {
			String logFile = PubUtil.getLogFile();

			// 获取数据对象
			DtaInfo dtaInfo = DtaInfo.getInstance();
			String svcName = dtaInfo.getSvcName().replace("MLpp", "");
			CompSDO req = ElemUtil.getRootSDO(svcName.toUpperCase() + "_REQ");
			// 服务码前面加关联系统编号了。
			String realSvcName = reqDTO.getOthSys() + "_" + svcName;
			// 报文头请求日期和流水号
			AppHeadUtil.setReqDate(jrnlDO.getOthDate());
			AppHeadUtil.setReqSeq(jrnlDO.getOthSeq());
			// 公交卡公共部分赋值
			req.setValue("BTYPE", "3004");
//			req.setValue("OPNO", jrnlDO.getTlrNo());
//			req.setValue("TERNO", jrnlDO.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", jrnlDO.getAppId()); // 应用序列号
			input.setValue("RMONEY", LppsUtils.YuanToFen(jrnlDO.getTranAmt())); // 充值金额，单位为分。
			input.setValue("SERIALNO", jrnlDO.getOthSeq()); // 业务流水号
			input.setValue("DATA1", reqDTO.getData1());
			input.setValue("DATA2", reqDTO.getData2());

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
			resDTO.setApdu((String) output.getValue("APDU"));
			jrnlDO.setOthStat(BusCardJrnlDO.STAT_SUCC);
		} catch (Exception e) {
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
			jrnlDO.setOthStat(BusCardJrnlDO.STAT_FAIL);
			String errMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG");
			String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
			jrnlDO.setRetCode(errCode);
			jrnlDO.setRetMsg(errMsg);
			if (CommUtil.ERROR_TIME_OUT.equals(errCode)) {
				jrnlDO.setOthStat(BusCardJrnlDO.STAT_TIMEOUT);
			}
			throw e;
		}
	}

	/**
	 * 核心记账超时，发起冲正。
	 * 
	 * @param jrnlDO
	 */
	public void revsHost(BusCardJrnlDO jrnlDO, BaseException ex) {
		String logFile = PubUtil.getLogFile();
		// 请求核心
		FActTranAcctRvsReqDTO fActTranAcctRvsReqDTO = new FActTranAcctRvsReqDTO();
		fActTranAcctRvsReqDTO.setSumDesc("");
		fActTranAcctRvsReqDTO.setOrigTranDate(jrnlDO.getReqHostDate());
		fActTranAcctRvsReqDTO.setOrigTranSeq(jrnlDO.getReqHostSeq());
		fActTranAcctRvsReqDTO.setFlg("0");// 是否隔日冲正。0--允许1--不允许
		String revsDate = PubUtil.getPlatDate();
		String revsSeq = LppsUtils.getLfBankSeq();

		try {
			HostService.getInstance().callFActTranAcctRvs(fActTranAcctRvsReqDTO, revsDate, revsSeq);
			jrnlDO.setHostStat(BusCardJrnlDO.STAT_REVS);
			// 修改交易状态为失败
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
			// 冲正成功，将上层异常改为交易失败，并返回。
			throw PubUtil.getBaseException(CommUtil.ERROR_SERVICE_CALL, "核心记账失败");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			TrcLog.info(logFile, "冲正异常：" + e.getMessage());
			// 冲正异常，不抛错了，仍然使用上层的记账错误信息。
			String msg = ex.getErrorDesc();
			int idx = msg.indexOf(":");
			if (idx != -1) {
				msg = msg.substring(idx + 1);
			}
			throw PubUtil.getBaseException(ex.getErrorCode(), msg);
		}
	}

}
