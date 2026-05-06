package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardNotConfmDealReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardNotConfmDealResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActSignUnSignReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.service.MLppClrTaskService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 公交卡未确认交易处理
 */
public class MLppBusCardNotConfmDealService {
	// 单例模式
	private static MLppBusCardNotConfmDealService inst = null;

	private MLppBusCardNotConfmDealService() {
	}

	public static synchronized MLppBusCardNotConfmDealService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardNotConfmDealService();
		}
		return inst;
	}

	public MLppBusCardNotConfmDealResDTO notConfmJrnlDeal(MLppBusCardNotConfmDealReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "渠道上送确认标识[%s]", reqDTO.getConfmStat());
		MLppBusCardNotConfmDealResDTO resDTO = new MLppBusCardNotConfmDealResDTO();

		BusCardJrnlDO origJrnlDO = BusCardJrnlDao.getInstance().getJrnlDO(reqDTO.getPlatDate(), reqDTO.getPlatSeq());
		if (origJrnlDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易信息不存在");
		}

		if (!BusCardJrnlDO.CONFM_NO.equals(origJrnlDO.getConfmStat())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易确认状态非待确认");
		}
		if (!BusCardJrnlDO.STAT_SUCC.equals(origJrnlDO.getTranStat())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易状态非成功状态");
		}

		if (!BusCardJrnlDO.CONFM_SUCC_NO.equals(reqDTO.getConfmStat())
				&& !BusCardJrnlDO.CONFM_SUCC_YES.equals(reqDTO.getConfmStat())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "上送确认状态不合法");
		}

		BusCardAcctDO acctDO = null;
		try {
			//如果激活未确认公交卡确认成功 需要签约
			if (BusCardJrnlDO.TRAN_TP_ACTIVE.equals(origJrnlDO.getTranTp())
					&& BusCardJrnlDO.CONFM_SUCC_YES.equals(reqDTO.getConfmStat())) {
				// 检查账号表是否存在记录
				acctDO = checkBuscard(origJrnlDO.getAppId());

				// 签约号规则，账号+appid. 中间业务原来送的是默认值0001，保持一致吧，都用0001
				acctDO.setSignProtNo("0001");
				//还未签约进行签约
				if(BusCardAcctDO.SIGN_STAT_INIT.equals(acctDO.getSignStat())){
					TrcLog.info(logFile, "开始签约");
					activeHostSign(acctDO);
				}
				//公交卡激活确认
				callOcpCardActiveConfm(origJrnlDO);
				//三方激活确认成功
				TrcLog.info(logFile, "公交卡手动激活确认成功");
				acctDO.setStat(BusCardAcctDO.STAT_ACTIVE);
				acctDO.setEfftDate(PubUtil.getPlatDate());
				BusCardAcctDao.getInstance().updateAcct(acctDO, acctDO);
			}

			if (BusCardJrnlDO.CONFM_SUCC_NO.equals(reqDTO.getConfmStat())) {
				origJrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
				//标志管理台人工处理 这种不计入差错中
				origJrnlDO.setShortRmrk(LppsUtils.LPPS_CHNL);
			}
			origJrnlDO.setConfmStat(reqDTO.getConfmStat());
			origJrnlDO.setConfmDate(PubUtil.getPlatDate());
			BusCardJrnlDao.getInstance().updateJrnl(origJrnlDO, origJrnlDO);
		}catch (Exception e){
			e.printStackTrace(BaseLog.getExpOut());
			if (e instanceof BaseException) {
				BaseException bException = (BaseException) e;
				origJrnlDO.setRetCode(bException.getErrorCode());
				origJrnlDO.setRetMsg(bException.getErrorDesc());
			} else {
				origJrnlDO.setRetCode(CommUtil.ERROR_NORMAL);
				origJrnlDO.setRetMsg(e.getMessage());
			}
			throw e;
		}finally{
			if (acctDO != null) {
				BusCardAcctDao.getInstance().updateAcct(acctDO, acctDO);
			}
			if (origJrnlDO != null) {
				BusCardJrnlDao.getInstance().updateJrnl(origJrnlDO, origJrnlDO);
			}
		}

		return resDTO;
	}

	// 调用外联平台公交卡激活
	public void callOcpCardActiveConfm(BusCardJrnlDO jrnlDO) {
		try {
			String logFile = PubUtil.getLogFile();

			// 获取数据对象
			String svcName = "BusCardActiveConfm";
			CompSDO req = ElemUtil.getRootSDO(svcName.toUpperCase() + "_REQ");
			// 服务码前面加关联系统编号了。
			String realSvcName = jrnlDO.getOthSys() + "_" + svcName;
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
			input.setValue("APPSID", jrnlDO.getAppId()); // 应用序列号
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
			//如果调用公交激活确认失败
			jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_NO);
			//需要抛出异常 否则公交卡激活不成功  不能做圈存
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
			TrcLog.info(logFile, "签约完成");
		} catch (Exception e) {
			String msg = "生活缴费平台公交卡激活交易，银行卡号[" + acctDO.getAcct() + "]签约异常，请处理";
			LppsUtils.sendWarnMsg(msg, null, null);
			e.printStackTrace(BaseLog.getExpOut());
			TrcLog.info(logFile, "调用签约接口异常:%s", e.getMessage());
			throw e;
		}
	}



	/**
	 * 公共信息检查
	 *
	 * @param appId
	 */
	public BusCardAcctDO checkBuscard(String appId) {
		BusCardAcctDO acctDO = BusCardAcctDao.getInstance().getBusCardAcctById(appId);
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
}
