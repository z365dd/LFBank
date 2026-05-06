package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

public class FactTranAcctRvsResDTO {
	private String hostTime;
	private String hostSeq;
	private String hostDate;
	private String msgClob;
	
	public String getHostTime() {
		return hostTime;
	}

	public void setHostTime(String hostTime) {
		this.hostTime = hostTime;
	}

	public String getHostSeq() {
		return hostSeq;
	}

	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	@Override
	public String toString() {
		return "GpmPayComnRevsResDTO [hostTime=" + hostTime + ", hostSeq=" + hostSeq + ", hostDate=" + hostDate
				+ ", msgClob=" + msgClob + "]";
	}
    
}
