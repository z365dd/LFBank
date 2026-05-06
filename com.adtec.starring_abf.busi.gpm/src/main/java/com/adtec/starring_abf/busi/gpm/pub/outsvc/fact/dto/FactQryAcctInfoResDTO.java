package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

public class FactQryAcctInfoResDTO {

	private String acct;	//	帐号
	private String acctName;	//	账号名称
	private String prodCode;	//	产品代码
	private String openAcctBrch;	//	开户机构号
	private String openAcctDate;	//	开户日期
	private String curr;	//	币种
	private String acctTp;	//	帐户类型
	private String acctStat;	//	账户状态
	private String wdrMeth;	//	支取方式
	private String vchTp;	//	凭证类型
	private String vchNo;	//	凭证号码
	private String vchStat; // 凭证状态
	private double bal;	//	余额
	private double validBal;	//	可用余额
	private String custName;	//	客户名称
	private String homeTelNo;	//	家庭电话
	private String entrTelNo;	//	单位电话
	private String certTp;	//	证件类型
	private String certNo;	//	证件号码
	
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
	public String getProdCode() {
		return prodCode;
	}
	public void setProdCode(String prodCode) {
		this.prodCode = prodCode;
	}
	public String getOpenAcctBrch() {
		return openAcctBrch;
	}
	public void setOpenAcctBrch(String openAcctBrch) {
		this.openAcctBrch = openAcctBrch;
	}
	public String getOpenAcctDate() {
		return openAcctDate;
	}
	public void setOpenAcctDate(String openAcctDate) {
		this.openAcctDate = openAcctDate;
	}
	public String getCurr() {
		return curr;
	}
	public void setCurr(String curr) {
		this.curr = curr;
	}
	public String getAcctTp() {
		return acctTp;
	}
	public void setAcctTp(String acctTp) {
		this.acctTp = acctTp;
	}
	public String getAcctStat() {
		return acctStat;
	}
	public void setAcctStat(String acctStat) {
		this.acctStat = acctStat;
	}
	public String getWdrMeth() {
		return wdrMeth;
	}
	public void setWdrMeth(String wdrMeth) {
		this.wdrMeth = wdrMeth;
	}
	public String getVchTp() {
		return vchTp;
	}
	public void setVchTp(String vchTp) {
		this.vchTp = vchTp;
	}
	public String getVchNo() {
		return vchNo;
	}
	public void setVchNo(String vchNo) {
		this.vchNo = vchNo;
	}
	public String getVchStat() {
		return vchStat;
	}
	public void setVchStat(String vchStat) {
		this.vchStat = vchStat;
	}
	public double getBal() {
		return bal;
	}
	public void setBal(double bal) {
		this.bal = bal;
	}
	public double getValidBal() {
		return validBal;
	}
	public void setValidBal(double validBal) {
		this.validBal = validBal;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	public String getHomeTelNo() {
		return homeTelNo;
	}
	public void setHomeTelNo(String homeTelNo) {
		this.homeTelNo = homeTelNo;
	}
	public String getEntrTelNo() {
		return entrTelNo;
	}
	public void setEntrTelNo(String entrTelNo) {
		this.entrTelNo = entrTelNo;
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

	@Override
	public String toString() {
		return "FactQryAcctInfoResDTO_1_00_001 [acct=" + acct + ", acctName=" + acctName + ", prodCode=" + prodCode
				+ ", openAcctBrch=" + openAcctBrch + ", openAcctDate=" + openAcctDate + ", curr=" + curr + ", acctTp="
				+ acctTp + ", acctStat=" + acctStat + ", wdrMeth=" + wdrMeth + ", vchTp=" + vchTp + ", vchNo=" + vchNo
				+ ", vchStat=" + vchStat + ", bal=" + bal + ", validBal=" + validBal + ", custName=" + custName
				+ ", homeTelNo=" + homeTelNo + ", entrTelNo=" + entrTelNo + ", certTp=" + certTp + ", certNo=" + certNo
				+ "]";
	}
}
