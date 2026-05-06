package com.adtec.starring_abf.busi.mlpp.dto.out.fbat;

public class FBatCtrlRsltQryResDTO {
	// 状态
	public static final String STAT_SUCCES = "00";// 00-处理完成
	public static final String STAT_DEALING = "01";// 01-处理中
	public static final String STAT_UNUSUAL = "02";// 02-异常
	// 返盘文件内容状态
	public static final String DTL_STAT_SUCCES = "01";// 01-成功
	public static final String DTL_STAT_FAIL = "02";// 02-失败
	public static final String DTL_RET_CODE_SUCCES = "00000000";// 00000000-成功

	private String fileSetSeq;// 文件集流水
	private String stat;// 状态
	private String hostDate;
	private String hostSeq;

	private String batSeq; // 委托号
	private double succAmt;
	private long succNum;
	private double failAmt;
	private long failNum;
	private String succFileName;
	private String failFileName;
	private String fileName;
	private long totNum;
	private double totAmt;
	private String errMsg;
	private String batFileName;

	public String getBatFileName() {
		return batFileName;
	}

	public void setBatFileName(String batFileName) {
		this.batFileName = batFileName;
	}

	public String getErrMsg() {
		return errMsg;
	}

	public void setErrMsg(String errMsg) {
		this.errMsg = errMsg;
	}

	public String getBatSeq() {
		return batSeq;
	}

	public void setBatSeq(String batSeq) {
		this.batSeq = batSeq;
	}

	public double getSuccAmt() {
		return succAmt;
	}

	public void setSuccAmt(double succAmt) {
		this.succAmt = succAmt;
	}

	public long getSuccNum() {
		return succNum;
	}

	public void setSuccNum(long succNum) {
		this.succNum = succNum;
	}

	public double getFailAmt() {
		return failAmt;
	}

	public void setFailAmt(double failAmt) {
		this.failAmt = failAmt;
	}

	public long getFailNum() {
		return failNum;
	}

	public void setFailNum(long failNum) {
		this.failNum = failNum;
	}

	public String getSuccFileName() {
		return succFileName;
	}

	public void setSuccFileName(String succFileName) {
		this.succFileName = succFileName;
	}

	public String getFailFileName() {
		return failFileName;
	}

	public void setFailFileName(String failFileName) {
		this.failFileName = failFileName;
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

	public String getFileSetSeq() {
		return fileSetSeq;
	}

	public void setFileSetSeq(String fileSetSeq) {
		this.fileSetSeq = fileSetSeq;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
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
