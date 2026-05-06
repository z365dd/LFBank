package com.adtec.starring_abf.busi.gpm.pub.para.entity;

public class ParaEntrDO {
	public static final String CLR_DIM_TP_MERT_SGL="01";
	public static final String CLR_DIM_TP_MERT_MULTI="11";
	private String entrNo;              //   单位编号          
	private String entrName;            //   单位名称           
	private String entrAcct;            //   单位账号          
	private String entrAcctName;        //   单位账户名称      
	private String clrDimTp;            //清算维度类型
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
	public String getClrDimTp() {
		return clrDimTp;
	}
	public void setClrDimTp(String clrDimTp) {
		this.clrDimTp = clrDimTp;
	}

}