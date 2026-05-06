package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardRegReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardRegResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 退卡登记
 */
public class MLppBusCardRtnCardRegService {
	// 单例模式
	private static MLppBusCardRtnCardRegService inst = null;

	private MLppBusCardRtnCardRegService() {
	}

	public static synchronized MLppBusCardRtnCardRegService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardRtnCardRegService();
		}
		return inst;
	}

	public MLppBusCardRtnCardRegResDTO cardRtnReg(MLppBusCardRtnCardRegReqDTO reqDTO) {
		MLppBusCardRtnCardRegResDTO resDTO = new MLppBusCardRtnCardRegResDTO();

		BusCardAcctDao acctDao = BusCardAcctDao.getInstance();
		try {
			BusCardAcctDO acctDO = null;
			// 获取公交卡账户信息
			if (!StringTool.isNullOrEmpty(reqDTO.getAppId())) {
				acctDO = acctDao.getBusCardAcctById(reqDTO.getAppId());
			} else {
				//已退卡登记的公交卡再次做退卡登记 报错提示信息不准确
				//一张银行卡最多存在一张不是非已退卡状态的卡
				acctDO = acctDao.getNotRtnSuccBuscard(reqDTO.getAcct());
			}

			if (acctDO == null) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该公交卡未激活或已退卡，请查询确认");
			}
			if (BusCardAcctDO.STAT_NOT_ACTIVE.equals(acctDO.getStat())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡未激活，请核实");
			} else if (BusCardAcctDO.STAT_RTN_REG.equals(acctDO.getStat())
					|| BusCardAcctDO.STAT_RTN_FAIL.equals(acctDO.getStat())
					|| BusCardAcctDO.STAT_RTN_TIMEOUT.equals(acctDO.getStat())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡登记，请勿重复提交");
			} else if (BusCardAcctDO.STAT_RTN_SUCC.equals(acctDO.getStat())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡，请核实");
			}
			if(StringTool.isNullOrEmpty(reqDTO.getAppId())){
				reqDTO.setAppId(acctDO.getAppId());
			}
			//记录登记时间
			acctDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
			callOcpCardRtnReg(reqDTO,resDTO);
			acctDO.setStat(BusCardAcctDO.STAT_RTN_REG);
			acctDO.setRfndTp(reqDTO.getRfndTp());
			acctDO.setRegDate(PubUtil.getPlatDate());
			acctDO.setBrch(AppHeadUtil.getBrch());
			acctDO.setTlrNo(AppHeadUtil.getTlrNo());
			//获取柜面请求流水
			acctDO.setReqSeq(SysHeadUtil.getChnlSeq());
			//获取请求公交流水
			acctDO.setOthSeq(resDTO.getOthSeq());
			acctDao.updateAcct(acctDO, acctDO);
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

	// 调用外联退卡登记
	public void callOcpCardRtnReg(MLppBusCardRtnCardRegReqDTO reqDTO, MLppBusCardRtnCardRegResDTO resDTO) {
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
			req.setValue("BTYPE", "3013");
//			req.setValue("OPNO", jrnlDO.getTlrNo());
//			req.setValue("TERNO", jrnlDO.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号
			input.setValue("RETURNTYPE", reqDTO.getRfndTp()); // 退卡原因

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
			resDTO.setOthSeq(othSeq);
			resDTO.setAcct(reqDTO.getAcct());
			resDTO.setAppId(reqDTO.getAppId());
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}
	}

}
