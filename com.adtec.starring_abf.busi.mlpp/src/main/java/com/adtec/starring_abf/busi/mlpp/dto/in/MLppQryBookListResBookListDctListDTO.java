package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppQryBookListResBookListDctListDTO {

	private String dctId;// 优惠编号
	private String dctName;// 优惠名称
	private String dctTp;// 优惠类型
	private String dctSubTp;// 优惠子类型
	private double dctQta;// 优惠额度
	private double dctAmt;// 优惠金额


	public String getDctId() {
		return dctId;
	}

	public void setDctId(String dctId) {
		this.dctId = dctId;
	}

	public String getDctName() {
		return dctName;
	}

	public void setDctName(String dctName) {
		this.dctName = dctName;
	}

	public String getDctTp() {
		return dctTp;
	}

	public void setDctTp(String dctTp) {
		this.dctTp = dctTp;
	}

	public String getDctSubTp() {
		return dctSubTp;
	}

	public void setDctSubTp(String dctSubTp) {
		this.dctSubTp = dctSubTp;
	}

	public double getDctQta() {
		return dctQta;
	}

	public void setDctQta(double dctQta) {
		this.dctQta = dctQta;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

}
