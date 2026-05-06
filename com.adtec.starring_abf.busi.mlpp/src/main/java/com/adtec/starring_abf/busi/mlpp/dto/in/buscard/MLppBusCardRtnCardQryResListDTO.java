package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

public class MLppBusCardRtnCardQryResListDTO {

	private String appId;// 应用标识号
	private String acct;// 账号
	private String acctName;// 账户名称
	private String certNo;// 证件号码
	private String certTp;// 证件类型
	private String rfndTp;// 退款类型
	private String regDate;// 登记日期
	private String stat;// 状态
	private String days;// 等待天数
	private double rfndAmt;// 退款金额
	private String cardKd;//卡种

	private String brch;
	private String tlrNo;
	private String tranTime;
	private String othSeq;
	private String reqSeq;

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getTranTime() {
		return tranTime;
	}

	public void setTranTime(String tranTime) {
		this.tranTime = tranTime;
	}

	public String getOthSeq() {
		return othSeq;
	}

	public void setOthSeq(String othSeq) {
		this.othSeq = othSeq;
	}

	public String getReqSeq() {
		return reqSeq;
	}

	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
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

	public String getRfndTp() {
		return rfndTp;
	}

	public void setRfndTp(String rfndTp) {
		this.rfndTp = rfndTp;
	}

	public String getRegDate() {
		return regDate;
	}

	public void setRegDate(String regDate) {
		this.regDate = regDate;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getDays() {
		return days;
	}

	public void setDays(String days) {
		this.days = days;
	}

	public double getRfndAmt() {
		return rfndAmt;
	}

	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}

	public String getCardKd() {
		return cardKd;
	}

	public void setCardKd(String cardKd) {
		this.cardKd = cardKd;
	}
}
