package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring_pubfunc.util.ElemUtil;

public class BusiInfoDO {
	public static final String TABLE_NAME = "BUSI_INFO";
	private String mertTp;
	private String mertNo;
	private String mertName;
	private String mertAddr;
	private String payFlg;
	private String signFlg;
	private String ruleTp;
	private String strTime;
	private String endTime;
	private String phoneNo;
	private String city;
	private String busiNo;

	public BusiInfoDO() {
		mertTp = "";
		mertNo = "";
		mertName = "";
		mertAddr = "";
		payFlg = "";
		signFlg = "";
		ruleTp = "";
		strTime = "";
		endTime = "";
		phoneNo = "";
		city = "";
		busiNo = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BusiInfoDO(int idx) {
		mertTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MERT_TP");
		mertNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MERT_NO");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		mertName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MERT_NAME");
		mertAddr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MERT_ADDR");
		payFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_FLG");
		signFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_FLG");
		ruleTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RULE_TP");
		strTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_TIME");
		endTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_TIME");
		phoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PHONE_NO");
		city = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CITY");
	}

	public String getMertTp() {
		return mertTp;
	}

	public void setMertTp(String mertTp) {
		this.mertTp = mertTp;
	}

	public String getMertNo() {
		return mertNo;
	}

	public void setMertNo(String mertNo) {
		this.mertNo = mertNo;
	}

	public String getMertName() {
		return mertName;
	}

	public void setMertName(String mertName) {
		this.mertName = mertName;
	}

	public String getMertAddr() {
		return mertAddr;
	}

	public void setMertAddr(String mertAddr) {
		this.mertAddr = mertAddr;
	}

	public String getPayFlg() {
		return payFlg;
	}

	public void setPayFlg(String payFlg) {
		this.payFlg = payFlg;
	}

	public String getSignFlg() {
		return signFlg;
	}

	public void setSignFlg(String signFlg) {
		this.signFlg = signFlg;
	}

	public String getRuleTp() {
		return ruleTp;
	}

	public void setRuleTp(String ruleTp) {
		this.ruleTp = ruleTp;
	}

	public String getStrTime() {
		return strTime;
	}

	public void setStrTime(String strTime) {
		this.strTime = strTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

}
