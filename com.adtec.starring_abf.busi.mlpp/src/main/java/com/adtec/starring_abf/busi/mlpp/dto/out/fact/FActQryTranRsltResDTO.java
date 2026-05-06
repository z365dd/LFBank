package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActQryTranRsltResDTO {
	// 状态
	public static final String ORIG_TRAN_STAT_SUCCES = "S";// S-交易成功
	public static final String ORIG_TRAN_STAT_FAIL = "F";// F-交易失败
	public static final String ORIG_TRAN_STAT_NOTEXIST = "Q";// Q-原交易记录不存在

	private String origTranStat;// 原交易状态 1--正常3--已经冲账.  自己添加了一个4-失败。（核心查询返回原信息不存在的时候平台自赋值为4）
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水

	public String getOrigTranStat() {
		return origTranStat;
	}

	public void setOrigTranStat(String origTranStat) {
		this.origTranStat = origTranStat;
	}

	public String getRetCode() {
		return retCode;
	}

	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}

	public String getRetMsg() {
		return retMsg;
	}

	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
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

}
