package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActQryAcctSignResListDTO {

	private String modDate;// 维护日期
	private String agtBusiNo;// 代理业务号
	private String brch;// 营业机构
	private String busiKdNo;// 业务种类编号
	private String dcFlg;// 收付标志
	private String signKdName;// 签约种类名称
	private String acct;// 单位账号
	private String clrAcct;// 商户结算账号
	private String openFlg;// 开通标志
	private String feeFlg;// 手续费收取标志
	private String feeTp;// 手续费率种类
	private String entrBusiNo;// 单位编号
	private String entrBusiName;// 单位名称
	private String flg;// 是否标志  自动入账1--是  0--否
	private String inerDirAcctFlg;// 过渡户是否指定转出账户标志
	private String inerAcct;// 指定转出账户
	private String custNo;// 客户号

	private String hostDate;// 核心日期.

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getModDate() {
		return modDate;
	}

	public void setModDate(String modDate) {
		this.modDate = modDate;
	}

	public String getAgtBusiNo() {
		return agtBusiNo;
	}

	public void setAgtBusiNo(String agtBusiNo) {
		this.agtBusiNo = agtBusiNo;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getBusiKdNo() {
		return busiKdNo;
	}

	public void setBusiKdNo(String busiKdNo) {
		this.busiKdNo = busiKdNo;
	}

	public String getDcFlg() {
		return dcFlg;
	}

	public void setDcFlg(String dcFlg) {
		this.dcFlg = dcFlg;
	}

	public String getSignKdName() {
		return signKdName;
	}

	public void setSignKdName(String signKdName) {
		this.signKdName = signKdName;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getClrAcct() {
		return clrAcct;
	}

	public void setClrAcct(String clrAcct) {
		this.clrAcct = clrAcct;
	}

	public String getOpenFlg() {
		return openFlg;
	}

	public void setOpenFlg(String openFlg) {
		this.openFlg = openFlg;
	}

	public String getFeeFlg() {
		return feeFlg;
	}

	public void setFeeFlg(String feeFlg) {
		this.feeFlg = feeFlg;
	}

	public String getFeeTp() {
		return feeTp;
	}

	public void setFeeTp(String feeTp) {
		this.feeTp = feeTp;
	}

	public String getEntrBusiNo() {
		return entrBusiNo;
	}

	public void setEntrBusiNo(String entrBusiNo) {
		this.entrBusiNo = entrBusiNo;
	}

	public String getEntrBusiName() {
		return entrBusiName;
	}

	public void setEntrBusiName(String entrBusiName) {
		this.entrBusiName = entrBusiName;
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
	}

	public String getInerDirAcctFlg() {
		return inerDirAcctFlg;
	}

	public void setInerDirAcctFlg(String inerDirAcctFlg) {
		this.inerDirAcctFlg = inerDirAcctFlg;
	}

	public String getInerAcct() {
		return inerAcct;
	}

	public void setInerAcct(String inerAcct) {
		this.inerAcct = inerAcct;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	@Override
	public String toString() {
		return "FActQryAcctSignResListDTO [modDate=" + modDate + ", agtBusiNo=" + agtBusiNo + ", brch=" + brch
				+ ", busiKdNo=" + busiKdNo + ", dcFlg=" + dcFlg + ", signKdName=" + signKdName + ", acct=" + acct
				+ ", clrAcct=" + clrAcct + ", openFlg=" + openFlg + ", feeFlg=" + feeFlg + ", feeTp=" + feeTp
				+ ", entrBusiNo=" + entrBusiNo + ", entrBusiName=" + entrBusiName + ", flg=" + flg + ", inerDirAcctFlg="
				+ inerDirAcctFlg + ", inerAcct=" + inerAcct + ", custNo=" + custNo + "]";
	}

}
