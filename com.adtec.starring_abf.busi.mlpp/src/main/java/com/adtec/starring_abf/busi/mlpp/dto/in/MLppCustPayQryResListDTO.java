package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppCustPayQryResListDTO {

	private String payNo;// 缴费号
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;
	private String custName;// 客户名称
	private String addr;// 地址
	private String signStat;// 签约状态
	private double bal;// 余额
	private double totAmt;// 总金额
	private String payTime;// 支付时间
	private String msgClob;// 报文CLOB
	private String signAcct;
	private String signDate;
	private String acctName;

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getSignAcct() {
		return signAcct;
	}

	public void setSignAcct(String signAcct) {
		this.signAcct = signAcct;
	}

	public String getSignDate() {
		return signDate;
	}

	public void setSignDate(String signDate) {
		this.signDate = signDate;
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getPayTime() {
		return payTime;
	}

	public void setPayTime(String payTime) {
		this.payTime = payTime;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
