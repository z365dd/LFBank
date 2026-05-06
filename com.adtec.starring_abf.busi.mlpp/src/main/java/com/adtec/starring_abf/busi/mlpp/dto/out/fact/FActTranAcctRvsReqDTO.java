package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActTranAcctRvsReqDTO {

	private String origTranDate;
	private String origTranSeq;
	private String sumDesc;
	private String origChnlno;
	private String hostDate;
	private String hostSeq;
	private String payeeAcct;
	private String payAcct;
	private Double tranAmt;
	private String flg;  //是否隔日冲正。0--允许1--不允许
	private String payTp; //支付类型。如果原交易是现金交易则需要特殊处理

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
	}

	public String getOrigTranDate() {
		return origTranDate;
	}

	public void setOrigTranDate(String origTranDate) {
		this.origTranDate = origTranDate;
	}

	public String getOrigTranSeq() {
		return origTranSeq;
	}

	public void setOrigTranSeq(String origTranSeq) {
		this.origTranSeq = origTranSeq;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getOrigChnlno() {
		return origChnlno;
	}

	public void setOrigChnlno(String origChnlno) {
		this.origChnlno = origChnlno;
	}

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

	public String getPayeeAcct() {
		return payeeAcct;
	}

	public void setPayeeAcct(String payeeAcct) {
		this.payeeAcct = payeeAcct;
	}

	public String getPayAcct() {
		return payAcct;
	}

	public void setPayAcct(String payAcct) {
		this.payAcct = payAcct;
	}

	public Double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(Double tranAmt) {
		this.tranAmt = tranAmt;
	}

}
