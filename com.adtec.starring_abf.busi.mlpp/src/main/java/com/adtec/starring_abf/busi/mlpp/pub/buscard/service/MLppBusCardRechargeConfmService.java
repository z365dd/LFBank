package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeConfmResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRechargeConfmService {
	// 单例模式
	private static MLppBusCardRechargeConfmService inst = null;
	private static final String CONFM_SUCC = "Y";
	private static final String CONFM_FAIL = "N";

	private MLppBusCardRechargeConfmService() {
	}

	public static synchronized MLppBusCardRechargeConfmService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardRechargeConfmService();
		}
		return inst;
	}

	/**
	 * 公交卡圈存确认
	 * 
	 * @param reqDTO
	 * @return
	 */
	public MLppBusCardRechargeConfmResDTO busCardRechargeConfm(MLppBusCardRechargeConfmReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppBusCardRechargeConfmResDTO resDTO = new MLppBusCardRechargeConfmResDTO();
		BusCardJrnlDO jrnlDO = null;
		//公共检查呢
		cardRechargeCheckConfm(reqDTO);
		try {
			TrcLog.info(logFile, "渠道圈存成功标识：" + reqDTO.getSuccFlg());
			// 获取原激活指令下发交易流水。
			jrnlDO = BusCardJrnlDao.getInstance().getJrnlDOByChnlSeq(reqDTO.getOrigReqDate(), reqDTO.getOrigReqSeq());
			if (jrnlDO == null) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原圈存交易信息不存在");
			}
			if (!BusCardJrnlDO.TRAN_TP_CHARGE.equals(jrnlDO.getTranTp())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "交易类型不合法，对应原交易非圈存交易");
			}
			if (CONFM_SUCC.equals(reqDTO.getSuccFlg()) && !BusCardJrnlDO.STAT_SUCC.equals(jrnlDO.getTranStat())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易非成功，确认标识非法");
			}

			// 原交易流水确认状态和流水更新
			if (!CONFM_SUCC.equals(reqDTO.getSuccFlg())) {
				jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_SUCC_NO);
			} else {
				jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_SUCC_YES);
			}
			jrnlDO.setConfmDate(SysHeadUtil.getChnlDate());
			jrnlDO.setConfmSeq(SysHeadUtil.getChnlSeq());
			// 渠道圈存失败，调用核心1692进行冲正
			if (!CONFM_SUCC.equals(reqDTO.getSuccFlg())) {
				if (!BusCardJrnlDO.STAT_SUCC.equals(jrnlDO.getHostStat())
						&& !BusCardJrnlDO.STAT_TIMEOUT.equals(jrnlDO.getHostStat())) {
					TrcLog.info(logFile, "原交易非成功，不用冲正");
					return resDTO;
				} else {
					revsHost(jrnlDO);
					TrcLog.info(logFile, "渠道圈存写卡失败，核心冲正完成");
					return resDTO;
				}
			} else {
				TrcLog.info(logFile, "渠道圈存写卡成功");
				// 调用公交卡系统激活确认
				callOcpCardRechargeConfm(reqDTO, jrnlDO);
				TrcLog.info(logFile, "公交卡圈存确认完成");
			}
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		} finally {
			if (jrnlDO != null) {
				BusCardJrnlDao.getInstance().updateJrnl(jrnlDO, jrnlDO);
			}
		}
		return resDTO;
	}

	/**
	 * 圈存确认公共信息检查
	 * @param reqDTO
	 * @return
	 */
	private BusCardAcctDO cardRechargeCheckConfm(MLppBusCardRechargeConfmReqDTO reqDTO) {
		if (!CONFM_SUCC.equals(reqDTO.getSuccFlg()) && !CONFM_FAIL.equals(reqDTO.getSuccFlg())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "成功标识不合法");
		}
		// 检查账号表是否存在记录
		BusCardAcctDO acctDO = BusCardAcctDao.getInstance().getBusCardAcctById(reqDTO.getAppId());
		if(null == acctDO){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "不存在对应公交卡信息");
		} else{
			String stat = acctDO.getStat();
			if(BusCardAcctDO.STAT_NOT_ACTIVE.equals(stat)){
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡未激活");
			}
			if (BusCardAcctDO.STAT_RTN_SUCC.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡");
			}
			if (BusCardAcctDO.STAT_RTN_REG.equals(stat) || BusCardAcctDO.STAT_RTN_FAIL.equals(stat) || BusCardAcctDO.STAT_RTN_TIMEOUT.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已发起退卡，不能进行圈存");
			}
		}

		return acctDO;
	}

	// 调用外联平台公交卡圈存确认
	public void callOcpCardRechargeConfm(MLppBusCardRechargeConfmReqDTO reqDTO, BusCardJrnlDO jrnlDO) {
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
			req.setValue("BTYPE", "3005");
//			req.setValue("OPNO", jrnlDO.getTlrNo());
//			req.setValue("TERNO", jrnlDO.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号
			input.setValue("SERIALNO", jrnlDO.getOthSeq()); // 业务流水号
			input.setValue("TAC", reqDTO.getTac()); // 圈存指令执行的结果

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
			// 公交卡确认失败不用抛出异常，待日终对账清算给公交公司，因为已经写卡成功。
//			throw e;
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
}
