package com.adtec.starring_abf.busi.mlpp.dto.out.dct;

import java.util.ArrayList;
import java.util.List;

public class DctPayResDTO {

	private String ordNo;// 订单号
	private double dctAmt;// 优惠金额
	private String busiNo;// 业务编号
	private String msgClob;// 报文CLOB

	private List<DctPayResDctListDTO> dctPayResDctListDTOList = new ArrayList<DctPayResDctListDTO>();// 优惠计算列表

	public String getOrdNo() {
		return ordNo;
	}

	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public List<DctPayResDctListDTO> getDctPayResDctListDTOList() {
		return dctPayResDctListDTOList;
	}

	public void setDctPayResDctListDTOList(List<DctPayResDctListDTO> dctPayResDctListDTOList) {
		this.dctPayResDctListDTOList = dctPayResDctListDTOList;
	}

}
