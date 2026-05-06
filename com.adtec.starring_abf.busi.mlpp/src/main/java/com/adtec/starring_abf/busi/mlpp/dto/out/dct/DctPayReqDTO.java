package com.adtec.starring_abf.busi.mlpp.dto.out.dct;

import java.util.ArrayList;
import java.util.List;

public class DctPayReqDTO {

	private String chnlNo;// 渠道号
	private String custNo;// 客户号
	private String phoneNo;// 手机号码
	private String card;// 银联卡
	private String busiNo;// 业务编号
	private double totAmt;// 总金额
	private double prctlAmt;// 实际金额
	private double dctAmt;// 优惠金额
	private String ordNo;// 订单号
	private String payMeth;// 支付方式
	private String userName;// 用户名称

	private List<DctPayReqDctListDTO> dctPayReqDctListDTOList = new ArrayList<DctPayReqDctListDTO>();// 优惠计算列表

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getCard() {
		return card;
	}

	public void setCard(String card) {
		this.card = card;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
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

	public String getOrdNo() {
		return ordNo;
	}

	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}

	public String getPayMeth() {
		return payMeth;
	}

	public void setPayMeth(String payMeth) {
		this.payMeth = payMeth;
	}

	public List<DctPayReqDctListDTO> getDctPayReqDctListDTOList() {
		return dctPayReqDctListDTOList;
	}

	public void setDctPayReqDctListDTOList(List<DctPayReqDctListDTO> dctPayReqDctListDTOList) {
		this.dctPayReqDctListDTOList = dctPayReqDctListDTOList;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

}
