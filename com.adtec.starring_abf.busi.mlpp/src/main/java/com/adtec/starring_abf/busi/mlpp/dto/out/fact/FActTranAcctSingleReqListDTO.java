package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActTranAcctSingleReqListDTO {

	private String acctNo;
	private String acctName;
	private String dcFlg;
	private String oppAcctNo;
	private String oppAcctName;
	private String oppAcctTp;
	private String oppOrgCode;
	private String oppOrgName;
	private String oppOrgTp;
	private String sumCode;
	private String sumDesc;
	private double tranAmt;
	private String payTp;

	public String getOppOrgTp() {
		return oppOrgTp;
	}

	public void setOppOrgTp(String oppOrgTp) {
		this.oppOrgTp = oppOrgTp;
	}

	public String getAcctNo() {
		return acctNo;
	}

	public void setAcctNo(String acctNo) {
		this.acctNo = acctNo;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getDcFlg() {
		return dcFlg;
	}

	public void setDcFlg(String dcFlg) {
		this.dcFlg = dcFlg;
	}

	public String getOppAcctNo() {
		return oppAcctNo;
	}

	public void setOppAcctNo(String oppAcctNo) {
		this.oppAcctNo = oppAcctNo;
	}

	public String getOppAcctName() {
		return oppAcctName;
	}

	public void setOppAcctName(String oppAcctName) {
		this.oppAcctName = oppAcctName;
	}

	public String getOppAcctTp() {
		return oppAcctTp;
	}

	public void setOppAcctTp(String oppAcctTp) {
		this.oppAcctTp = oppAcctTp;
	}

	public String getOppOrgCode() {
		return oppOrgCode;
	}

	public void setOppOrgCode(String oppOrgCode) {
		this.oppOrgCode = oppOrgCode;
	}

	public String getOppOrgName() {
		return oppOrgName;
	}

	public void setOppOrgName(String oppOrgName) {
		this.oppOrgName = oppOrgName;
	}

	public String getSumCode() {
		return sumCode;
	}

	public void setSumCode(String sumCode) {
		this.sumCode = sumCode;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	@Override
	public String toString() {
		return "FActTranAcctSingleReqListDTO [acctNo=" + acctNo + ", acctName=" + acctName + ", dcFlg=" + dcFlg
				+ ", oppAcctNo=" + oppAcctNo + ", oppAcctName=" + oppAcctName + ", oppAcctTp=" + oppAcctTp
				+ ", oppOrgCode=" + oppOrgCode + ", oppOrgName=" + oppOrgName + ", oppOrgTp=" + oppOrgTp + ", sumCode="
				+ sumCode + ", sumDesc=" + sumDesc + ", tranAmt=" + tranAmt + ", payTp=" + payTp + "]";
	}

}
