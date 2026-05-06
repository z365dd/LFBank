package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppPayRefundReqListDTO {

	private String projName;// 项目名称
	private String oweMonth;// 欠费月份
	private long subSer;// 子序号
	private String name;// 名称
	private String payNo;// 缴费号
	private String phoneNo;// 手机号码
	private double rfndAmt;// 退款金额

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public long getSubSer() {
		return subSer;
	}

	public void setSubSer(long subSer) {
		this.subSer = subSer;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public double getRfndAmt() {
		return rfndAmt;
	}

	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}

}
