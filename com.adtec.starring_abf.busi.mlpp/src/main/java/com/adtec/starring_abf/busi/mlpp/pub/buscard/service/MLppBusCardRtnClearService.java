package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnClearReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnClearResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 退卡余额清除
 */
public class MLppBusCardRtnClearService {
	// 单例模式
	private static MLppBusCardRtnClearService inst = null;

	private MLppBusCardRtnClearService() {
	}

	public static synchronized MLppBusCardRtnClearService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardRtnClearService();
		}
		return inst;
	}

	public MLppBusCardRtnClearResDTO cardRtnClr(MLppBusCardRtnClearReqDTO reqDTO) {
		MLppBusCardRtnClearResDTO resDTO = new MLppBusCardRtnClearResDTO();
		try {
			cardStatCheck(reqDTO.getAppId());
			// 调用公交卡系统余额清除
			callOcpCardRtnClr(reqDTO, resDTO);
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

	public void cardStatCheck(String appId) {
		BusCardAcctDao acctDao = BusCardAcctDao.getInstance();
		// 检查卡号是否已经激活
		BusCardAcctDO acctDO = acctDao.getBusCardAcctById(appId);
		if (acctDO != null) {
			String stat = acctDO.getStat();
			if (BusCardAcctDO.STAT_RTN_REG.equals(acctDO.getStat())
					|| BusCardAcctDO.STAT_RTN_FAIL.equals(acctDO.getStat())
					|| BusCardAcctDO.STAT_RTN_TIMEOUT.equals(acctDO.getStat())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已进行退卡登记，不能再次在渠道进行退卡");
			}
			if (BusCardAcctDO.STAT_RTN_SUCC.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡");
			}
		}else{
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡信息不存在");
		}

	}

	// 调用外联退卡
	public void callOcpCardRtnClr(MLppBusCardRtnClearReqDTO reqDTO, MLppBusCardRtnClearResDTO resDTO) {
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
			req.setValue("BTYPE", "3015");
//			req.setValue("OPNO", AppHeadUtil.getTlrNo());
//			req.setValue("TERNO", AppHeadUtil.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号
			input.setValue("RMONEY", LppsUtils.YuanToFen(reqDTO.getTranAmt()));// 清除金额，单位分
			input.setValue("DATA1", reqDTO.getData1()); // 8050的完整指令
			input.setValue("DATA2", reqDTO.getData2()); // 8050指令执行的结果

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
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}
	}

}
