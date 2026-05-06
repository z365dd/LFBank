package com.adtec.starring_abf.busi.mlpp.dto.out.fbat;

public class FBatCtrlSubmitReqDTO {

	private String batBusiNo;// 批量代理业务编号
	private String busiTpNo;// 业务种类编号
	private String entrNo;// 单位编号
	private String recvPayFlg;// 收付标志
	private String entrAcct;// 单位账号
	private String entrAcctName;// 单位名称
	private String batFile;// 批量处理文件名
	private String batDate;// 处理约定日期
	private double totAmt;// 总金额
	private long totNum;// 总笔数
	private String sumCode;// 摘要代码
	private String sumDesc;// 摘要描述
	private String sysCode;// 系统码
	private String chkNameFlg;// 用户名是否检查标志
	private String autoFlg; // 自动扣款标识
	private String tranSence; // 交易业务场景
	private String dealFlg; //中间业务即时处理标示 0--否1--是
	private String platDate; 
	private String platSeq;

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getPlatSeq() {
		return platSeq;
	}

	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}

	public String getDealFlg() {
		return dealFlg;
	}

	public void setDealFlg(String dealFlg) {
		this.dealFlg = dealFlg;
	}

	public String getSysCode() {
		return sysCode;
	}

	public void setSysCode(String sysCode) {
		this.sysCode = sysCode;
	}

	public String getAutoFlg() {
		return autoFlg;
	}

	public void setAutoFlg(String autoFlg) {
		this.autoFlg = autoFlg;
	}

	public String getTranSence() {
		return tranSence;
	}

	public void setTranSence(String tranSence) {
		this.tranSence = tranSence;
	}

	public String getBatBusiNo() {
		return batBusiNo;
	}

	public void setBatBusiNo(String batBusiNo) {
		this.batBusiNo = batBusiNo;
	}

	public String getBusiTpNo() {
		return busiTpNo;
	}

	public void setBusiTpNo(String busiTpNo) {
		this.busiTpNo = busiTpNo;
	}

	public String getEntrNo() {
		return entrNo;
	}

	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}

	public String getRecvPayFlg() {
		return recvPayFlg;
	}

	public void setRecvPayFlg(String recvPayFlg) {
		this.recvPayFlg = recvPayFlg;
	}

	public String getEntrAcct() {
		return entrAcct;
	}

	public void setEntrAcct(String entrAcct) {
		this.entrAcct = entrAcct;
	}

	public String getEntrAcctName() {
		return entrAcctName;
	}

	public void setEntrAcctName(String entrAcctName) {
		this.entrAcctName = entrAcctName;
	}

	public String getBatFile() {
		return batFile;
	}

	public void setBatFile(String batFile) {
		this.batFile = batFile;
	}

	public String getBatDate() {
		return batDate;
	}

	public void setBatDate(String batDate) {
		this.batDate = batDate;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public String getSumCode() {
		return sumCode;
	}

	public void setSumCode(String sumCode) {
		this.sumCode = sumCode;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getChkNameFlg() {
		return chkNameFlg;
	}

	public void setChkNameFlg(String chkNameFlg) {
		this.chkNameFlg = chkNameFlg;
	}

}
