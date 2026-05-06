package com.adtec.starring_abf.busi.mlpp.pub.para.entity;

public class ParaEntrDO {
	public static final String CLR_DIM_TP_MERT_SGL = "01";
	public static final String CLR_DIM_TP_MERT_MULTI = "11";
	private String entrNo; // 单位编号
	private String entrName; // 单位名称
	private String entrAcct; // 单位账号
	private String entrAcctName; // 单位账户名称
	private String intrmAcctFlg; // 使用内部账标志
	private String intrmAcct; // 内部账户
	private String intrmAcctName; // 内部账户户名
	private String clrDimTp; // 清算维度类型
	private String entrAcctBank;

	public String getEntrNo() {
		return entrNo;
	}

	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}

	public String getEntrName() {
		return entrName;
	}

	public void setEntrName(String entrName) {
		this.entrName = entrName;
	}

	public String getEntrAcct() {
		return entrAcct;
	}

	public void setEntrAcct(String entrAcct) {
		this.entrAcct = entrAcct;
	}

	public String getEntrAcctName() {
		return entrAcctName;
	}

	public void setEntrAcctName(String entrAcctName) {
		this.entrAcctName = entrAcctName;
	}

	public String getIntrmAcctFlg() {
		return intrmAcctFlg;
	}

	public void setIntrmAcctFlg(String intrmAcctFlg) {
		this.intrmAcctFlg = intrmAcctFlg;
	}

	public String getIntrmAcct() {
		return intrmAcct;
	}

	public void setIntrmAcct(String intrmAcct) {
		this.intrmAcct = intrmAcct;
	}

	public String getIntrmAcctName() {
		return intrmAcctName;
	}

	public void setIntrmAcctName(String intrmAcctName) {
		this.intrmAcctName = intrmAcctName;
	}

	public String getClrDimTp() {
		return clrDimTp;
	}

	public void setClrDimTp(String clrDimTp) {
		this.clrDimTp = clrDimTp;
	}

	public String getEntrAcctBank() {
		return entrAcctBank;
	}

	public void setEntrAcctBank(String entrAcctBank) {
		this.entrAcctBank = entrAcctBank;
	}

}