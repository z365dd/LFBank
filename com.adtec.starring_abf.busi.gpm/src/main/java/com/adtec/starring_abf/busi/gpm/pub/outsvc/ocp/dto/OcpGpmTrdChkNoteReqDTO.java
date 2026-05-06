package com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto;

public class OcpGpmTrdChkNoteReqDTO {

	private String chkDate;
	private long totNum;
	private double totAmt;
	private String localChkFileName;
	
	public String getChkDate() {
		return chkDate;
	}
	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}
	public long getTotNum() {
		return totNum;
	}
	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}
	public double getTotAmt() {
		return totAmt;
	}
	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}
	public String getLocalChkFileName() {
		return localChkFileName;
	}
	public void setLocalChkFileName(String localChkFileName) {
		this.localChkFileName = localChkFileName;
	}	
}
