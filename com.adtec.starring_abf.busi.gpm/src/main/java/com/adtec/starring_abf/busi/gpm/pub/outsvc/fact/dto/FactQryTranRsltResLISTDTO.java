package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

public class FactQryTranRsltResLISTDTO {
	
	private	String	recSer;
	private	String	origTranStat;
	private	String	retCode;
	private	String	retMsg;
	
	public String getRecSer() {
		return recSer;
	}
	public void setRecSer(String recSer) {
		this.recSer = recSer;
	}
	public String getOrigTranStat() {
		return origTranStat;
	}
	public void setOrigTranStat(String origTranStat) {
		this.origTranStat = origTranStat;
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
	@Override
	public String toString() {
		return "FactQryTranRsltResLISTDTO_1_00_001 [recSer=" + recSer + ", origTranStat=" + origTranStat + ", retCode="
				+ retCode + ", retMsg=" + retMsg + "]";
	}
}
