package com.adtec.starring_abf.busi.mlpp.dto.out.dct;

import java.util.List;

public class DctCalculateResDTO {

	private double prctlAmt;// 实际金额
	private double dctAmt;// 优惠金额
	private double randomAmt; // 随机优惠总金额
	private String msgClob;// 报文CLOB

	private List<DctCalculateResDctListDTO> lists;

	public List<DctCalculateResDctListDTO> getLists() {
		return lists;
	}

	public void setLists(List<DctCalculateResDctListDTO> lists) {
		this.lists = lists;
	}

	public double getPrctlAmt() {
		return prctlAmt;
	}

	public void setPrctlAmt(double prctlAmt) {
		this.prctlAmt = prctlAmt;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public double getRandomAmt() {
		return randomAmt;
	}

	public void setRandomAmt(double randomAmt) {
		this.randomAmt = randomAmt;
	}

}
