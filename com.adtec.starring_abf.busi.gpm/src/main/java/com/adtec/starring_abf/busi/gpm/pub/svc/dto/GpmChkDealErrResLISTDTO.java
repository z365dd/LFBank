package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

public class GpmChkDealErrResLISTDTO {
	//调账处理状态：00-未调账 01-已调账 02-调账未明
	public static String  PROC_STAT_UNDO = "00";
	public static String  PROC_STAT_SUCC = "01";
	public static String  PROC_STAT_TIMEOUT = "02";
	private String reqSeq;
	private String reqDate;
	private String procStat;	//	处理状态
	private String retCode;	//	返回码
	private String retMsg;	//	返回信息
	private String platSeq;
	private String platDate;
	private long ser;
	
	public String getPlatSeq() {
		return platSeq;
	}
	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}
	public String getPlatDate() {
		return platDate;
	}
	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}
	public long getSer() {
		return ser;
	}
	public void setSer(long ser) {
		this.ser = ser;
	}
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
	public String getProcStat() {
		return procStat;
	}
	public void setProcStat(String procStat) {
		this.procStat = procStat;
	}
	public String getRetCode() {
		return retCode;
	}
	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}
	public String getRetMsg() {
		return retMsg;
	}
	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}
}
