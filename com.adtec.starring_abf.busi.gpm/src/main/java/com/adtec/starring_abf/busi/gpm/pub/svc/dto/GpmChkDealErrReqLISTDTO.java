package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

public class GpmChkDealErrReqLISTDTO {

	//差错来源系统：P-主方 S-次方
	public static String  ERR_SRC_SYS_MAIN = "P";
	public static String  ERR_SRC_SYS_SECONDARY= "S";
	private String reqSeq;
	private String reqDate;
	private String errSrcSys;
	private String errTp;
	private String errDesc;
	private String errProcTp;
	private String fileName;
	private long ser;
	private double amt;
	private String platDate;
	private String platSeq;
	private String tfOutAcct;
	private String tfOutAcctName;
	private String tfInAcct;
	private String tfInAcctName;
	private String dynData;
	public String getReqSeq() {
		return reqSeq;
	}
	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
	}
	public String getReqDate() {
		return reqDate;
	}
	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}
	public String getErrSrcSys() {
		return errSrcSys;
	}
	public void setErrSrcSys(String errSrcSys) {
		this.errSrcSys = errSrcSys;
	}
	public String getErrTp() {
		return errTp;
	}
	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}
	public String getErrDesc() {
		return errDesc;
	}
	public void setErrDesc(String errDesc) {
		this.errDesc = errDesc;
	}
	public String getErrProcTp() {
		return errProcTp;
	}
	public void setErrProcTp(String errProcTp) {
		this.errProcTp = errProcTp;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public long getSer() {
		return ser;
	}
	public void setSer(long ser) {
		this.ser = ser;
	}
	public double getAmt() {
		return amt;
	}
	public void setAmt(double amt) {
		this.amt = amt;
	}
	public String getPlatDate() {
		return platDate;
	}
	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}
	public String getPlatSeq() {
		return platSeq;
	}
	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}
	public String getTfOutAcct() {
		return tfOutAcct;
	}
	public void setTfOutAcct(String tfOutAcct) {
		this.tfOutAcct = tfOutAcct;
	}
	public String getTfOutAcctName() {
		return tfOutAcctName;
	}
	public void setTfOutAcctName(String tfOutAcctName) {
		this.tfOutAcctName = tfOutAcctName;
	}
	public String getTfInAcct() {
		return tfInAcct;
	}
	public void setTfInAcct(String tfInAcct) {
		this.tfInAcct = tfInAcct;
	}
	public String getTfInAcctName() {
		return tfInAcctName;
	}
	public void setTfInAcctName(String tfInAcctName) {
		this.tfInAcctName = tfInAcctName;
	}
	public String getDynData() {
		return dynData;
	}
	public void setDynData(String dynData) {
		this.dynData = dynData;
	}
	
}
