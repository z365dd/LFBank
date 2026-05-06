package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FSignFuncSignQryReqDTO {

	private String signProtTpId;// 签约协议类型标识号
	private String signProtNo;// 签约协议号
	private String othCustNo;// 第三方客户号
	private String othEntrNo;// 第三方单位编号
	private String acct;// 账号
	private String signCtrctNo;// 签约合同号
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String phoneNo;// 手机号码
	private String signStat;// 签约状态
	private String respFileFlg;// 响应文件标志

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("MHUR_OUTPUT_FSIGNFUNCSIGNQRY_REQ");

		body.setValue("SIGN_PROT_TP_ID", signProtTpId);
		body.setValue("SIGN_PROT_NO", signProtNo);
		body.setValue("OTH_CUST_NO", othCustNo);
		body.setValue("OTH_ENTR_NO", othEntrNo);
		body.setValue("ACCT", acct);
		body.setValue("SIGN_CTRCT_NO", signCtrctNo);
		body.setValue("CERT_TP", certTp);
		body.setValue("CERT_NO", certNo);
		body.setValue("PHONE_NO", phoneNo);
		body.setValue("SIGN_STAT", signStat);
		body.setValue("RESP_FILE_FLG", respFileFlg);

	}

	public String getSignProtTpId() {
		return signProtTpId;
	}

	public void setSignProtTpId(String signProtTpId) {
		this.signProtTpId = signProtTpId;
	}

	public String getSignProtNo() {
		return signProtNo;
	}

	public void setSignProtNo(String signProtNo) {
		this.signProtNo = signProtNo;
	}

	public String getOthCustNo() {
		return othCustNo;
	}

	public void setOthCustNo(String othCustNo) {
		this.othCustNo = othCustNo;
	}

	public String getOthEntrNo() {
		return othEntrNo;
	}

	public void setOthEntrNo(String othEntrNo) {
		this.othEntrNo = othEntrNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getSignCtrctNo() {
		return signCtrctNo;
	}

	public void setSignCtrctNo(String signCtrctNo) {
		this.signCtrctNo = signCtrctNo;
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

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public String getRespFileFlg() {
		return respFileFlg;
	}

	public void setRespFileFlg(String respFileFlg) {
		this.respFileFlg = respFileFlg;
	}

}
