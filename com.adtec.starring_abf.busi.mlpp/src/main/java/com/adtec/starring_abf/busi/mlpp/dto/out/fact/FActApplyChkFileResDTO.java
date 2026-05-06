package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActApplyChkFileResDTO {
	private String hostSeq;// 业务委托号
	private String stat;// 委托状态
	private String fileName;// 对账文件名
	private String hostDate; // 核心日期

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getHostSeq() {
		return hostSeq;
	}

	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
