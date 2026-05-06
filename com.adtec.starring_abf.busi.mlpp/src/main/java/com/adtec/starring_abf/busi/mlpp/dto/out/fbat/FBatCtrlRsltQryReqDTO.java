package com.adtec.starring_abf.busi.mlpp.dto.out.fbat;

public class FBatCtrlRsltQryReqDTO {

	private String batNo;// 批次号
	private String fileName;
	private String batDate;
	private String operaTp; // 操作类型
	private long begNum;
	private long qryNum;
	private String platDate;
	private String platSeq;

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

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getBatDate() {
		return batDate;
	}

	public void setBatDate(String batDate) {
		this.batDate = batDate;
	}

	public String getOperaTp() {
		return operaTp;
	}

	public void setOperaTp(String operaTp) {
		this.operaTp = operaTp;
	}

	public long getBegNum() {
		return begNum;
	}

	public void setBegNum(long begNum) {
		this.begNum = begNum;
	}

	public long getQryNum() {
		return qryNum;
	}

	public void setQryNum(long qryNum) {
		this.qryNum = qryNum;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

}
