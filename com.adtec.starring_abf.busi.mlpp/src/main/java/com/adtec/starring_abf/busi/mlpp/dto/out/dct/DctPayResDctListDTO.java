package com.adtec.starring_abf.busi.mlpp.dto.out.dct;

public class DctPayResDctListDTO {

	private String dctId;// 优惠编号
	private String dctName;// 优惠名称
	private String dctTp;// 优惠类型
	private String dctSubTp;// 优惠子类型
	private double dctBankAmt;// 本行承担金额
	private double dctMertAmt;// 商户补贴金额
	private String dctDesc;// 优惠描述
	private String dctBankAcct;// 机构承担核销账号
	private String dctBankBrch;// 银行承担机构号
	private String dctBankAcctName;
	private String dctMertAcct;// 商户内部账号
	private String dctMertBrch;// 商户开户机构
	private String dctMertBrchName;// 商户开户机构名称
	private String dctShareTp;// 分摊方式
	private String dctFeeTp;// 手续费优惠方式
	private String dctBankPart;// 本行占本分比
	private String dctMertPart;// 商户占半分比

	public String getDctBankAcctName() {
		return dctBankAcctName;
	}

	public void setDctBankAcctName(String dctBankAcctName) {
		this.dctBankAcctName = dctBankAcctName;
	}

	public String getDctId() {
		return dctId;
	}

	public void setDctId(String dctId) {
		this.dctId = dctId;
	}

	public String getDctName() {
		return dctName;
	}

	public void setDctName(String dctName) {
		this.dctName = dctName;
	}

	public String getDctTp() {
		return dctTp;
	}

	public void setDctTp(String dctTp) {
		this.dctTp = dctTp;
	}

	public String getDctSubTp() {
		return dctSubTp;
	}

	public void setDctSubTp(String dctSubTp) {
		this.dctSubTp = dctSubTp;
	}

	public double getDctBankAmt() {
		return dctBankAmt;
	}

	public void setDctBankAmt(double dctBankAmt) {
		this.dctBankAmt = dctBankAmt;
	}

	public double getDctMertAmt() {
		return dctMertAmt;
	}

	public void setDctMertAmt(double dctMertAmt) {
		this.dctMertAmt = dctMertAmt;
	}

	public String getDctDesc() {
		return dctDesc;
	}

	public void setDctDesc(String dctDesc) {
		this.dctDesc = dctDesc;
	}

	public String getDctBankAcct() {
		return dctBankAcct;
	}

	public void setDctBankAcct(String dctBankAcct) {
		this.dctBankAcct = dctBankAcct;
	}

	public String getDctBankBrch() {
		return dctBankBrch;
	}

	public void setDctBankBrch(String dctBankBrch) {
		this.dctBankBrch = dctBankBrch;
	}

	public String getDctMertAcct() {
		return dctMertAcct;
	}

	public void setDctMertAcct(String dctMertAcct) {
		this.dctMertAcct = dctMertAcct;
	}

	public String getDctMertBrch() {
		return dctMertBrch;
	}

	public void setDctMertBrch(String dctMertBrch) {
		this.dctMertBrch = dctMertBrch;
	}

	public String getDctMertBrchName() {
		return dctMertBrchName;
	}

	public void setDctMertBrchName(String dctMertBrchName) {
		this.dctMertBrchName = dctMertBrchName;
	}

	public String getDctShareTp() {
		return dctShareTp;
	}

	public void setDctShareTp(String dctShareTp) {
		this.dctShareTp = dctShareTp;
	}

	public String getDctFeeTp() {
		return dctFeeTp;
	}

	public void setDctFeeTp(String dctFeeTp) {
		this.dctFeeTp = dctFeeTp;
	}

	public String getDctBankPart() {
		return dctBankPart;
	}

	public void setDctBankPart(String dctBankPart) {
		this.dctBankPart = dctBankPart;
	}

	public String getDctMertPart() {
		return dctMertPart;
	}

	public void setDctMertPart(String dctMertPart) {
		this.dctMertPart = dctMertPart;
	}

	@Override
	public String toString() {
		return "DctPayResDctListDTO [dctId=" + dctId + ", dctName=" + dctName + ", dctTp=" + dctTp + ", dctSubTp="
				+ dctSubTp + ", dctBankAmt=" + dctBankAmt + ", dctMertAmt=" + dctMertAmt + ", dctDesc=" + dctDesc
				+ ", dctBankAcct=" + dctBankAcct + ", dctBankBrch=" + dctBankBrch + ", dctBankAcctName="
				+ dctBankAcctName + ", dctMertAcct=" + dctMertAcct + ", dctMertBrch=" + dctMertBrch
				+ ", dctMertBrchName=" + dctMertBrchName + ", dctShareTp=" + dctShareTp + ", dctFeeTp=" + dctFeeTp
				+ ", dctBankPart=" + dctBankPart + ", dctMertPart=" + dctMertPart + "]";
	}

}
