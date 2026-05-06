package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

public class GpmMmngQryPayStatsResLISTDTO {
	private String statsIpName;//统计类型名称
	private String busiName;//业务名称
	private long succTotNum;//成功总笔数
	private long failTotNum;//失败总笔数
	private long totNum;//总笔数
	private double succAmt;//成功金额
	
	public String getStatsIpName() {
		return statsIpName;
	}

	public void setStatsIpName(String statsIpName) {
		this.statsIpName = statsIpName;
	}

	public String getBusiName() {
		return busiName;
	}
	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}
	public long getSuccTotNum() {
		return succTotNum;
	}
	public void setSuccTotNum(long succTotNum) {
		this.succTotNum = succTotNum;
	}

	public long getFailTotNum() {
		return failTotNum;
	}

	public void setFailTotNum(long failTotNum) {
		this.failTotNum = failTotNum;
	}

	public long getTotNum() {
		return totNum;
	}
	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}
	public double getSuccAmt() {
		return succAmt;
	}
	public void setSuccAmt(double succAmt) {
		this.succAmt = succAmt;
	}
	
}
