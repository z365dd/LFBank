package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveConfmResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActSignUnSignReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardWhiteDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardWhiteDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardActiveConfmService {
	// 单例模式
	private static MLppBusCardActiveConfmService inst = null;
	private static final String CONFM_SUCC = "Y";
	private static final String CONFM_FAIL = "N";

	private MLppBusCardActiveConfmService() {
	}

	public static synchronized MLppBusCardActiveConfmService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardActiveConfmService();
		}
		return inst;
	}

	/**
	 * 公交卡激活确认
	 * 
	 * @param reqDTO
	 * @return
	 */
	public MLppBusCardActiveConfmResDTO busCardActiveConfm(MLppBusCardActiveConfmReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppBusCardActiveConfmResDTO resDTO = new MLppBusCardActiveConfmResDTO();
		BusCardJrnlDO jrnlDO = null;
		// 公共检查
		BusCardAcctDO acctDO = cardActiveCheckConfm(reqDTO);
		try {
			TrcLog.info(logFile, "渠道激活成功标识：" + reqDTO.getSuccFlg());
			// 获取原激活指令下发交易流水。
			jrnlDO = BusCardJrnlDao.getInstance().getJrnlDOByChnlSeq(reqDTO.getOrigReqDate(), reqDTO.getOrigReqSeq());
			if (jrnlDO == null) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易信息不存在");
			}
			if (CONFM_FAIL.equals(reqDTO.getSuccFlg())) {
				jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_SUCC_NO);
			}
			jrnlDO.setConfmDate(SysHeadUtil.getChnlDate());
			jrnlDO.setConfmSeq(SysHeadUtil.getChnlSeq());
			// 渠道激活失败，调用核心1692进行冲正
			if (!CONFM_SUCC.equals(reqDTO.getSuccFlg())) {
				if (!BusCardJrnlDO.STAT_SUCC.equals(jrnlDO.getHostStat())
						&& !BusCardJrnlDO.STAT_TIMEOUT.equals(jrnlDO.getHostStat())) {
					TrcLog.info(logFile, "原交易非成功，不用冲正");
					return resDTO;
				} else {
					if (!BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(acctDO.getCardKd())) {
						revsHost(jrnlDO);
						TrcLog.info(logFile, "渠道激活失败，核心冲正完成");
					} else {
						TrcLog.info(logFile, "渠道激活失败，英才卡无需冲正");
					}
					// 修改交易状态为失败。
					jrnlDO.setHostStat(BusCardJrnlDO.STAT_REVS);
					jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
					return resDTO;
				}
			} else {
				acctDO.setStat(BusCardAcctDO.STAT_ACTIVE);
				acctDO.setEfftDate(PubUtil.getPlatDate());
				// 签约号规则，账号+appid. 中间业务原来送的是默认值0001，保持一致吧，都用0001
//				acctDO.setSignProtNo(acctDO.getAcct() + "_" + acctDO.getAppId());
				acctDO.setSignProtNo("0001");
				// 渠道激活成功，先调用核心5642进行签约，然后调用公交卡公司激活确认接口。
				TrcLog.info(logFile, "渠道激活成功，准备进行签约");
				activeHostSign(acctDO);
				// 调用公交卡系统激活确认
				callOcpCardActiveConfm(reqDTO, jrnlDO);
				BusCardWhiteDao instance = BusCardWhiteDao.getInstance();
				BusCardWhiteDO busCardWhiteDO = new BusCardWhiteDO();
				busCardWhiteDO.setAcct(acctDO.getAcct());
				busCardWhiteDO.setStat("N");
				instance.updateWhite(busCardWhiteDO,busCardWhiteDO);
				TrcLog.info(logFile, "公交卡激活确认完成");
			}
			// 原交易流水确认状态和流水更新
			if (CONFM_SUCC.equals(reqDTO.getSuccFlg())) {
				jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_SUCC_YES);
			}
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			if (e instanceof BaseException) {
				BaseException bException = (BaseException) e;
				if(null != jrnlDO){
					jrnlDO.setRetCode(bException.getErrorCode());
					jrnlDO.setRetMsg(bException.getErrorDesc());
				}
			} else {
				if(null != jrnlDO){
					jrnlDO.setRetCode(CommUtil.ERROR_NORMAL);
					jrnlDO.setRetMsg(e.getMessage());
				}

			}
			if(null != jrnlDO){
				if(jrnlDO.getTranStat().equals(BusCardJrnlDO.STAT_INIT)){
					jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
				}
			}
			throw e;
		} finally {
			if (acctDO != null) {
				BusCardAcctDao.getInstance().updateAcct(acctDO, acctDO);
			}
			if (jrnlDO != null) {
				BusCardJrnlDao.getInstance().updateJrnl(jrnlDO, jrnlDO);
			}
		}
		return resDTO;
	}

	/**
	 * 公共信息检查
	 * 
	 * @param reqDTO
	 */
	public BusCardAcctDO cardActiveCheckConfm(MLppBusCardActiveConfmReqDTO reqDTO) {
		if (!CONFM_SUCC.equals(reqDTO.getSuccFlg()) && !CONFM_FAIL.equals(reqDTO.getSuccFlg())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "成功标识不合法");
		}
		// 检查账号表是否存在记录
		BusCardAcctDO acctDO = BusCardAcctDao.getInstance().getBusCardAcctById(reqDTO.getAppId());
		if (acctDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "不存在对应公交卡信息");
		} else {
			String stat = acctDO.getStat();
			if (BusCardAcctDO.STAT_ACTIVE.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已激活");
			}
			if (BusCardAcctDO.STAT_RTN_REG.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已发起退卡登记");
			}
			if (BusCardAcctDO.STAT_RTN_SUCC.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡");
			}
			if (BusCardAcctDO.STAT_RTN_FAIL.equals(stat) || BusCardAcctDO.STAT_RTN_TIMEOUT.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已发起退卡，不能再次激活");
			}
		}

		return acctDO;
	}

	// 调用外联平台公交卡激活
	public void callOcpCardActiveConfm(MLppBusCardActiveConfmReqDTO reqDTO, BusCardJrnlDO jrnlDO) {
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
			req.setValue("BTYPE", "3012");
//			req.setValue("OPNO", jrnlDO.getTlrNo());
//			req.setValue("TERNO", jrnlDO.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号
			input.setValue("SERNO", jrnlDO.getOthSeq()); // 业务流水号, 需要与激活指令下发流水号一致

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

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_NO);
			// 确认失败需要返回报错 确认失败公交卡不能做圈存。
			throw e;
		}
	}

	/**
	 * 渠道激活卡失败，需要进行账务冲正。
	 * 
	 * @param jrnlDO
	 */
	public void revsHost(BusCardJrnlDO jrnlDO) {
		String logFile = PubUtil.getLogFile();

		// 请求核心冲正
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
			// 修改交易状态为失败。
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
		} catch (BaseException e) {
			// 冲正失败，则统一修改交易状态为异常。
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_TIMEOUT);
			TrcLog.info(logFile, "冲正异常，" + e.getMessage());
			throw e;
		}
	}

	/**
	 * 调用核心进行签约
	 * 
	 * @param acctDO
	 */
	public void activeHostSign(BusCardAcctDO acctDO) {
		String logFile = PubUtil.getLogFile();
		try {
			// 调用核心综合签约解约接口。
			FActSignUnSignReqDTO reqDTO = new FActSignUnSignReqDTO();
			// 业务种类编号，先赋固定值。
			reqDTO.setBusiKdNo("2003");
			// 5642接口是非柜面接口，因此机构和柜员都统一转为生活缴费平台的机构和柜员。
			String brch = ResPool.configMap.get("LPPS_BRCH");
			String tlrNo = LppsUtils.getTlrNo();
			reqDTO.setBrch(brch);
			reqDTO.setTlrNo(tlrNo);
			SysHeadUtil.setChnlNo(LppsUtils.LPPS_CHNL);
			AppHeadUtil.setBrch(brch);
			AppHeadUtil.setTlrNo(tlrNo);

			reqDTO.setAcctNo(acctDO.getAcct());
			reqDTO.setSignStat("1");
			reqDTO.setRelBusiNo(acctDO.getSignProtNo());
			reqDTO.setOpenDate(acctDO.getEfftDate());
			HostService.getInstance().callFActSignUnSign(reqDTO);
			// 设置签约状态。
			acctDO.setSignStat(BusCardAcctDO.SIGN_STAT_YES);
		} catch (Exception e) {
			String msg = "生活缴费平台公交卡激活交易，银行卡号[" + acctDO.getAcct() + "]签约异常，请处理";
			LppsUtils.sendWarnMsg(msg, null, null);
			e.printStackTrace(BaseLog.getExpOut());
			TrcLog.info(logFile, "调用签约接口异常:%s", e.getMessage());
			throw e;
		}
	}

}
