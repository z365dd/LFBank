package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActSignUnSignResDTO {
	private String busiKdNo;
	private String custNo;
	private String signStat;
	private String tranDate;
	private String tranSeq;

	public String getBusiKdNo() {
		return busiKdNo;
	}

	public void setBusiKdNo(String busiKdNo) {
		this.busiKdNo = busiKdNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public String getTranDate() {
		return tranDate;
	}

	public void setTranDate(String tranDate) {
		this.tranDate = tranDate;
	}

	public String getTranSeq() {
		return tranSeq;
	}

	public void setTranSeq(String tranSeq) {
		this.tranSeq = tranSeq;
	}

}
