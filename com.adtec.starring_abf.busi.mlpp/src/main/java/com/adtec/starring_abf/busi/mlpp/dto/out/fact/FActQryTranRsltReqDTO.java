package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActQryTranRsltReqDTO {

	private String batNo;
	private String origReqDate;
	private String origReqSeq;
	private String origBatNo;
	private String rmrk;
	private String prodCode;
	private String platTp;

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getOrigBatNo() {
		return origBatNo;
	}

	public void setOrigBatNo(String origBatNo) {
		this.origBatNo = origBatNo;
	}

	public String getRmrk() {
		return rmrk;
	}

	public void setRmrk(String rmrk) {
		this.rmrk = rmrk;
	}

	public String getProdCode() {
		return prodCode;
	}

	public void setProdCode(String prodCode) {
		this.prodCode = prodCode;
	}

	public String getPlatTp() {
		return platTp;
	}

	public void setPlatTp(String platTp) {
		this.platTp = platTp;
	}

}
