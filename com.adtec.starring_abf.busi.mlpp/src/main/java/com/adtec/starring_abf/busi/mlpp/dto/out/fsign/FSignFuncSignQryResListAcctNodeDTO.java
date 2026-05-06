package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

public class FSignFuncSignQryResListAcctNodeDTO {

	private String acct;// 账号
	private String curMainAcct;// 活期主账户
	private String acctName;// 账户名称
	private String acctTp;// 账户类型
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String phoneNo;// 手机号码
	private String commAddr;// 通信地址
	private String emailAddr;// 电子邮件地址

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getCurMainAcct() {
		return curMainAcct;
	}

	public void setCurMainAcct(String curMainAcct) {
		this.curMainAcct = curMainAcct;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getAcctTp() {
		return acctTp;
	}

	public void setAcctTp(String acctTp) {
		this.acctTp = acctTp;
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

	public String getCommAddr() {
		return commAddr;
	}

	public void setCommAddr(String commAddr) {
		this.commAddr = commAddr;
	}

	public String getEmailAddr() {
		return emailAddr;
	}

	public void setEmailAddr(String emailAddr) {
		this.emailAddr = emailAddr;
	}

}
