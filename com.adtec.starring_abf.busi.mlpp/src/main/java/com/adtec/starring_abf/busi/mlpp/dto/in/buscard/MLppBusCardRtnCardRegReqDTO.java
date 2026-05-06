package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRtnCardRegReqDTO {

	private String rfndTp;// 退款类型
	private String appId;// 应用标识号
	private String acct;// 账号
	private String acctName;// 账户名称
	private String certNo;// 证件号码
	private String certTp;// 证件类型
	private String othSys;// 第三方系统

	public MLppBusCardRtnCardRegReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		rfndTp = CommUtil.trim((String) body.getValue("RFND_TP"));
		if (StringTool.isNullOrEmpty(rfndTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退款类型不能为空");
		}
		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct) && StringTool.isNullOrEmpty(appId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号和应用序列号不能同时为空");
		}
		acctName = CommUtil.trim((String) body.getValue("ACCT_NAME"));
		certNo = CommUtil.trim((String) body.getValue("CERT_NO"));
		certTp = CommUtil.trim((String) body.getValue("CERT_TP"));
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}

	}

	public String getRfndTp() {
		return rfndTp;
	}

	public void setRfndTp(String rfndTp) {
		this.rfndTp = rfndTp;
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

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
	}

}
