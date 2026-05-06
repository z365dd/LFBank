package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActQryAcctInfoResListDTO {
	private String custNo;
	private String acct;
	private String acctSer;
	private String acctName;
	private String openDate;
	private String openBrch;
	private String frzFlg;
	private String openChnl;
	private String openTlrNo;
	private String openBrchName;
	private String acctStat;
	private String zeroAcctFlg;
	private double lastDayBal;
	private double bal;
	private double valBal;
	private String prodCode;
	private String curr;

	@Override
	public String toString() {
		return "FActQryAcctInfoResListDTO [custNo=" + custNo + ", acct=" + acct + ", acctSer=" + acctSer + ", acctName="
				+ acctName + ", openDate=" + openDate + ", openBrch=" + openBrch + ", frzFlg=" + frzFlg + ", openChnl="
				+ openChnl + ", openTlrNo=" + openTlrNo + ", openBrchName=" + openBrchName + ", acctStat=" + acctStat
				+ ", zeroAcctFlg=" + zeroAcctFlg + ", lastDayBal=" + lastDayBal + ", bal=" + bal + ", valBal=" + valBal
				+ ", prodCode=" + prodCode + ", curr=" + curr + "]";
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAcctSer() {
		return acctSer;
	}

	public void setAcctSer(String acctSer) {
		this.acctSer = acctSer;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getOpenDate() {
		return openDate;
	}

	public void setOpenDate(String openDate) {
		this.openDate = openDate;
	}

	public String getOpenBrch() {
		return openBrch;
	}

	public void setOpenBrch(String openBrch) {
		this.openBrch = openBrch;
	}

	public String getFrzFlg() {
		return frzFlg;
	}

	public void setFrzFlg(String frzFlg) {
		this.frzFlg = frzFlg;
	}

	public String getOpenChnl() {
		return openChnl;
	}

	public void setOpenChnl(String openChnl) {
		this.openChnl = openChnl;
	}

	public String getOpenTlrNo() {
		return openTlrNo;
	}

	public void setOpenTlrNo(String openTlrNo) {
		this.openTlrNo = openTlrNo;
	}

	public String getOpenBrchName() {
		return openBrchName;
	}

	public void setOpenBrchName(String openBrchName) {
		this.openBrchName = openBrchName;
	}

	public String getAcctStat() {
		return acctStat;
	}

	public void setAcctStat(String acctStat) {
		this.acctStat = acctStat;
	}

	public String getZeroAcctFlg() {
		return zeroAcctFlg;
	}

	public void setZeroAcctFlg(String zeroAcctFlg) {
		this.zeroAcctFlg = zeroAcctFlg;
	}

	public double getLastDayBal() {
		return lastDayBal;
	}

	public void setLastDayBal(double lastDayBal) {
		this.lastDayBal = lastDayBal;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	public double getValBal() {
		return valBal;
	}

	public void setValBal(double valBal) {
		this.valBal = valBal;
	}

	public String getProdCode() {
		return prodCode;
	}

	public void setProdCode(String prodCode) {
		this.prodCode = prodCode;
	}

	public String getCurr() {
		return curr;
	}

	public void setCurr(String curr) {
		this.curr = curr;
	}

}
