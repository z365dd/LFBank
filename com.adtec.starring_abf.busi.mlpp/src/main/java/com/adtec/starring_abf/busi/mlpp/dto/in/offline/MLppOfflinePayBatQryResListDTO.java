package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

public class MLppOfflinePayBatQryResListDTO {

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String batNo;// 批次号
	private String batName;// 批次名称
	private String crtDate;// 创建日期
	private String tranTp;// 交易类型
	private String stat;// 状态
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private String fileName;// 文件名称
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private long succTotNum;// 已缴费总笔数
	private double succTotAmt;// 已缴费总金额
	private long failTotNum;// 未缴费总笔数
	private double failTotAmt;// 未缴费总金额
	private String clrTp;// 清算类型
	private String tlrNo;// 柜员号
	private String brch;// 机构
	private String busiKd;// 业务种类

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getBatName() {
		return batName;
	}

	public void setBatName(String batName) {
		this.batName = batName;
	}

	public String getCrtDate() {
		return crtDate;
	}

	public void setCrtDate(String crtDate) {
		this.crtDate = crtDate;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getStrDate() {
		return strDate;
	}

	public void setStrDate(String strDate) {
		this.strDate = strDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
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

	public long getSuccTotNum() {
		return succTotNum;
	}

	public void setSuccTotNum(long succTotNum) {
		this.succTotNum = succTotNum;
	}

	public double getSuccTotAmt() {
		return succTotAmt;
	}

	public void setSuccTotAmt(double succTotAmt) {
		this.succTotAmt = succTotAmt;
	}

	public long getFailTotNum() {
		return failTotNum;
	}

	public void setFailTotNum(long failTotNum) {
		this.failTotNum = failTotNum;
	}

	public double getFailTotAmt() {
		return failTotAmt;
	}

	public void setFailTotAmt(double failTotAmt) {
		this.failTotAmt = failTotAmt;
	}

	public String getClrTp() {
		return clrTp;
	}

	public void setClrTp(String clrTp) {
		this.clrTp = clrTp;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getBusiKd() {
		return busiKd;
	}

	public void setBusiKd(String busiKd) {
		this.busiKd = busiKd;
	}

}
