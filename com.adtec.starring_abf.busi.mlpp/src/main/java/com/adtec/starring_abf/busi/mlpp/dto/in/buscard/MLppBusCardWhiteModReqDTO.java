package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardWhiteModReqDTO {

	private String operTp;// 操作类型
	private String acct;// 账号
	private String acctName;// 账户名称
	private String appId;// 应用标识号
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String custNo;// 客户号

	public MLppBusCardWhiteModReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		operTp = CommUtil.trim((String) body.getValue("OPER_TP"));
		if (StringTool.isNullOrEmpty(operTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "操作类型不能为空");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
		}
		acctName = CommUtil.trim((String) body.getValue("ACCT_NAME"));
		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		certTp = CommUtil.trim((String) body.getValue("CERT_TP"));
		certNo = CommUtil.trim((String) body.getValue("CERT_NO"));
		custNo = CommUtil.trim((String) body.getValue("CUST_NO"));

	}

	public String getOperTp() {
		return operTp;
	}

	public void setOperTp(String operTp) {
		this.operTp = operTp;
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

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

}
