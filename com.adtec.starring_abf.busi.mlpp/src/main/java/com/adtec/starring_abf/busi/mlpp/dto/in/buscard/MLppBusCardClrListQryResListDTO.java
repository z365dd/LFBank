package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

public class MLppBusCardClrListQryResListDTO {

	private String clrDate;// 清算日期
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private double feeTotAmt;// 手续费总金额
	private long feeTotNum;// 手续费总笔数
	private double crfldTotAmt;// 圈存总金额
	private long crfldTotNum;// 圈存总笔数
	private double rfndTotAmt;// 退款总金额
	private long rfndTotNum;// 退汇总数量
	private double netgAmt;// 轧差金额
	private double clrAmt;// 清算金额

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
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

	public double getFeeTotAmt() {
		return feeTotAmt;
	}

	public void setFeeTotAmt(double feeTotAmt) {
		this.feeTotAmt = feeTotAmt;
	}

	public long getFeeTotNum() {
		return feeTotNum;
	}

	public void setFeeTotNum(long feeTotNum) {
		this.feeTotNum = feeTotNum;
	}

	public double getCrfldTotAmt() {
		return crfldTotAmt;
	}

	public void setCrfldTotAmt(double crfldTotAmt) {
		this.crfldTotAmt = crfldTotAmt;
	}

	public long getCrfldTotNum() {
		return crfldTotNum;
	}

	public void setCrfldTotNum(long crfldTotNum) {
		this.crfldTotNum = crfldTotNum;
	}

	public double getRfndTotAmt() {
		return rfndTotAmt;
	}

	public void setRfndTotAmt(double rfndTotAmt) {
		this.rfndTotAmt = rfndTotAmt;
	}

	public long getRfndTotNum() {
		return rfndTotNum;
	}

	public void setRfndTotNum(long rfndTotNum) {
		this.rfndTotNum = rfndTotNum;
	}

	public double getNetgAmt() {
		return netgAmt;
	}

	public void setNetgAmt(double netgAmt) {
		this.netgAmt = netgAmt;
	}

	public double getClrAmt() {
		return clrAmt;
	}

	public void setClrAmt(double clrAmt) {
		this.clrAmt = clrAmt;
	}

}
