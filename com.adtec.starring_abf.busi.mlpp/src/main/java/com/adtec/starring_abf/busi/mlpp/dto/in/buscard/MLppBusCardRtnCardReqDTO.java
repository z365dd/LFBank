package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRtnCardReqDTO {

	private String appId;// 应用标识号
	private String acct;// 账号
	private double rfndAmt;// 退款金额
	private String othSys;// 第三方系统

	public MLppBusCardRtnCardReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		if (StringTool.isNullOrEmpty(appId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "应用标识号不能为空");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
		}
		if (body.getValue("RFND_AMT") != null) {
			rfndAmt = (double) body.getValue("RFND_AMT");
		}
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}

	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public double getRfndAmt() {
		return rfndAmt;
	}

	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
	}

}
