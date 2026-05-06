package com.adtec.starring_abf.busi.mlpp.pub.bat.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : BatCtrlDO
 * 功能说明: 批量控制表
 */
public class BatCtrlDO {

	public static final String TABLE_NAME = "T_MLPP_BAT_CTRL";
	public static final String BAT_TASK_TP_DK = "1"; // 1-代收
	public static final String BAT_TASK_TP_DF = "2"; // 2-代付

	public static final String BAT_CLR_TP_TMR = "1"; // 次日统一清算
	public static final String BAT_CLR_TP_NOW = "1"; // 本地单独清算

	public static final String LOCK_STAT_N = "N"; // N-未锁定
	public static final String LOCK_STAT_Y = "Y"; // Y-锁定

	public static final String TP_PRE_PLAT_DATE = "1";// 当前日期前的记录

	public static final String REQ_TP_FILE = "0";// 文件
	public static final String REQ_TP_FMT = "1";// 报文

	public static final String NOTE_TP_FILE = "0";// 文件
	public static final String NOTE_TP_FILE_FMT = "1";// 文件+报文

	private String platDate;// 平台日期
	private String batNo;// 批次号
	private String subBatNo;// 子批次号
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String chnlNo;// 渠道号
	private String chnlSeq;// 渠道流水
	private String chnlDate;// 渠道日期
	private String taskTp;// 任务类型
	private String clrTp;// 任务类型
	private String reqFileName;// 请求文件名称
	private String resFileName;// 响应文件名称
	private String reqHostFileName;// 请求核心文件名
	private String resHostFileName;// 核心应答文件名
	private String stat;// 状态
	private String batSeq;// 批次流水
	private String noteFlg;// 通知标志
	private String reqTp;// 请求类型
	private String noteTp;// 通知类型
	private String entrAcct;// 单位账号
	private String entrAcctName;// 单位账户名称
	private String intrmAcctFlg;// 过渡账户标志
	private String intrmAcct;// 过渡账户
	private String intrmAcctName;// 过渡账户名称
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private long succTotNum;// 成功总数量
	private double succTotAmt;// 成功总金额
	private long failTotNum;// 失败的总数量
	private double failTotAmt;// 失败总金额
	private String postingDate;// 过账日期
	private String postingSeq;// 过账流水
	private String postingStat;// 过账状态
	private String lockStat;// 锁定状态
	private long procNum;// 处理数量
	private String lastUptTime;// 最后更新时间
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String fileEncoding;
	private String fileSplit;

	/*
	 * 初始化
	 */
	public BatCtrlDO() {

		platDate = "";
		batNo = "";
		subBatNo = "";
		busiNo = "";
		busiName = "";
		chnlNo = "";
		chnlSeq = "";
		chnlDate = "";
		taskTp = "";
		clrTp = "";
		reqFileName = "";
		resFileName = "";
		reqHostFileName = "";
		resHostFileName = "";
		stat = "";
		batSeq = "";
		noteFlg = "";
		reqTp = "";
		noteTp = "";
		entrAcct = "";
		entrAcctName = "";
		intrmAcctFlg = "";
		intrmAcct = "";
		intrmAcctName = "";
		totNum = 0;
		totAmt = 0.00;
		succTotNum = 0;
		succTotAmt = 0.00;
		failTotNum = 0;
		failTotAmt = 0.00;
		postingDate = "";
		postingSeq = "";
		postingStat = "";
		lockStat = "";
		procNum = 0;
		lastUptTime = "";
		retCode = "";
		retMsg = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		fileEncoding = "UTF8";
		fileSplit = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BatCtrlDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		batNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BAT_NO");
		subBatNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUB_BAT_NO");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		chnlSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_SEQ");
		chnlDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_DATE");
		taskTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TASK_TP");
		clrTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_TP");
		reqFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_FILE_NAME");
		resFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RES_FILE_NAME");
		reqHostFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_FILE_NAME");
		resHostFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RES_HOST_FILE_NAME");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		batSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BAT_SEQ");
		noteFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NOTE_FLG");
		reqTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_TP");
		noteTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NOTE_TP");
		entrAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_ACCT");
		entrAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_ACCT_NAME");
		intrmAcctFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INTRM_ACCT_FLG");
		intrmAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INTRM_ACCT");
		intrmAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INTRM_ACCT_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_NUM")) {
			succTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_AMT")) {
			succTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_NUM")) {
			failTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_AMT")) {
			failTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_AMT");
		}
		postingDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].POSTING_DATE");
		postingSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].POSTING_SEQ");
		postingStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].POSTING_STAT");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		fileEncoding = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_ENCODING");
		fileSplit = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_SPLIT");

	}

	/*
	 * 从map构造实例
	 */
	public BatCtrlDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		batNo = (String) map.get("BAT_NO");
		subBatNo = (String) map.get("SUB_BAT_NO");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		chnlNo = (String) map.get("CHNL_NO");
		chnlSeq = (String) map.get("CHNL_SEQ");
		chnlDate = (String) map.get("CHNL_DATE");
		taskTp = (String) map.get("TASK_TP");
		clrTp = (String) map.get("CLR_TP");
		reqFileName = (String) map.get("REQ_FILE_NAME");
		resFileName = (String) map.get("RES_FILE_NAME");
		reqHostFileName = (String) map.get("REQ_HOST_FILE_NAME");
		resHostFileName = (String) map.get("RES_HOST_FILE_NAME");
		stat = (String) map.get("STAT");
		batSeq = (String) map.get("BAT_SEQ");
		noteFlg = (String) map.get("NOTE_FLG");
		reqTp = (String) map.get("REQ_TP");
		noteTp = (String) map.get("NOTE_TP");
		entrAcct = (String) map.get("ENTR_ACCT");
		entrAcctName = (String) map.get("ENTR_ACCT_NAME");
		intrmAcctFlg = (String) map.get("INTRM_ACCT_FLG");
		intrmAcct = (String) map.get("INTRM_ACCT");
		intrmAcctName = (String) map.get("INTRM_ACCT_NAME");
		if (map.get("TOT_NUM") != null) {
			totNum = Long.parseLong(map.get("TOT_NUM").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("SUCC_TOT_NUM") != null) {
			succTotNum = Long.parseLong(map.get("SUCC_TOT_NUM").toString());
		}
		if (map.get("SUCC_TOT_AMT") != null) {
			succTotAmt = Double.parseDouble(map.get("SUCC_TOT_AMT").toString());
		}
		if (map.get("FAIL_TOT_NUM") != null) {
			failTotNum = Long.parseLong(map.get("FAIL_TOT_NUM").toString());
		}
		if (map.get("FAIL_TOT_AMT") != null) {
			failTotAmt = Double.parseDouble(map.get("FAIL_TOT_AMT").toString());
		}
		postingDate = (String) map.get("POSTING_DATE");
		postingSeq = (String) map.get("POSTING_SEQ");
		postingStat = (String) map.get("POSTING_STAT");
		lockStat = (String) map.get("LOCK_STAT");
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		fileEncoding = (String) map.get("FILE_ENCODING");
		fileSplit = (String) map.get("FILE_SPLIT");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_NO", CommUtil.trim(batNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUB_BAT_NO", CommUtil.trim(subBatNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_SEQ", CommUtil.trim(chnlSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_DATE", CommUtil.trim(chnlDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TASK_TP", CommUtil.trim(taskTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_TP", CommUtil.trim(clrTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_FILE_NAME", CommUtil.trim(reqFileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RES_FILE_NAME", CommUtil.trim(resFileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_FILE_NAME", CommUtil.trim(reqHostFileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RES_HOST_FILE_NAME", CommUtil.trim(resHostFileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_SEQ", CommUtil.trim(batSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NOTE_FLG", CommUtil.trim(noteFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_TP", CommUtil.trim(reqTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NOTE_TP", CommUtil.trim(noteTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_ACCT", CommUtil.trim(entrAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_ACCT_NAME", CommUtil.trim(entrAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INTRM_ACCT_FLG", CommUtil.trim(intrmAcctFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INTRM_ACCT", CommUtil.trim(intrmAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INTRM_ACCT_NAME", CommUtil.trim(intrmAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUCC_TOT_NUM", succTotNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUCC_TOT_AMT", succTotAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FAIL_TOT_NUM", failTotNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FAIL_TOT_AMT", failTotAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].POSTING_DATE", CommUtil.trim(postingDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].POSTING_SEQ", CommUtil.trim(postingSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].POSTING_STAT", CommUtil.trim(postingStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_ENCODING", CommUtil.trim(fileEncoding));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_SPLIT", CommUtil.trim(fileSplit));

	}

	public String getFileSplit() {
		return fileSplit;
	}

	public void setFileSplit(String fileSplit) {
		this.fileSplit = fileSplit;
	}

	public String getFileEncoding() {
		return fileEncoding;
	}

	public void setFileEncoding(String fileEncoding) {
		this.fileEncoding = fileEncoding;
	}

	public String getClrTp() {
		return clrTp;
	}

	public void setClrTp(String clrTp) {
		this.clrTp = clrTp;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getSubBatNo() {
		return subBatNo;
	}

	public void setSubBatNo(String subBatNo) {
		this.subBatNo = subBatNo;
	}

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

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getChnlSeq() {
		return chnlSeq;
	}

	public void setChnlSeq(String chnlSeq) {
		this.chnlSeq = chnlSeq;
	}

	public String getChnlDate() {
		return chnlDate;
	}

	public void setChnlDate(String chnlDate) {
		this.chnlDate = chnlDate;
	}

	public String getTaskTp() {
		return taskTp;
	}

	public void setTaskTp(String taskTp) {
		this.taskTp = taskTp;
	}

	public String getReqFileName() {
		return reqFileName;
	}

	public void setReqFileName(String reqFileName) {
		this.reqFileName = reqFileName;
	}

	public String getResFileName() {
		return resFileName;
	}

	public void setResFileName(String resFileName) {
		this.resFileName = resFileName;
	}

	public String getReqHostFileName() {
		return reqHostFileName;
	}

	public void setReqHostFileName(String reqHostFileName) {
		this.reqHostFileName = reqHostFileName;
	}

	public String getResHostFileName() {
		return resHostFileName;
	}

	public void setResHostFileName(String resHostFileName) {
		this.resHostFileName = resHostFileName;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getBatSeq() {
		return batSeq;
	}

	public void setBatSeq(String batSeq) {
		this.batSeq = batSeq;
	}

	public String getNoteFlg() {
		return noteFlg;
	}

	public void setNoteFlg(String noteFlg) {
		this.noteFlg = noteFlg;
	}

	public String getReqTp() {
		return reqTp;
	}

	public void setReqTp(String reqTp) {
		this.reqTp = reqTp;
	}

	public String getNoteTp() {
		return noteTp;
	}

	public void setNoteTp(String noteTp) {
		this.noteTp = noteTp;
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

	public String getIntrmAcctFlg() {
		return intrmAcctFlg;
	}

	public void setIntrmAcctFlg(String intrmAcctFlg) {
		this.intrmAcctFlg = intrmAcctFlg;
	}

	public String getIntrmAcct() {
		return intrmAcct;
	}

	public void setIntrmAcct(String intrmAcct) {
		this.intrmAcct = intrmAcct;
	}

	public String getIntrmAcctName() {
		return intrmAcctName;
	}

	public void setIntrmAcctName(String intrmAcctName) {
		this.intrmAcctName = intrmAcctName;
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

	public String getPostingDate() {
		return postingDate;
	}

	public void setPostingDate(String postingDate) {
		this.postingDate = postingDate;
	}

	public String getPostingSeq() {
		return postingSeq;
	}

	public void setPostingSeq(String postingSeq) {
		this.postingSeq = postingSeq;
	}

	public String getPostingStat() {
		return postingStat;
	}

	public void setPostingStat(String postingStat) {
		this.postingStat = postingStat;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
	}

	public long getProcNum() {
		return procNum;
	}

	public void setProcNum(long procNum) {
		this.procNum = procNum;
	}

	public String getLastUptTime() {
		return lastUptTime;
	}

	public void setLastUptTime(String lastUptTime) {
		this.lastUptTime = lastUptTime;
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

	public String getShortRmrk() {
		return shortRmrk;
	}

	public void setShortRmrk(String shortRmrk) {
		this.shortRmrk = shortRmrk;
	}

	public String getMidRmrk() {
		return midRmrk;
	}

	public void setMidRmrk(String midRmrk) {
		this.midRmrk = midRmrk;
	}

	public String getLongRmrk() {
		return longRmrk;
	}

	public void setLongRmrk(String longRmrk) {
		this.longRmrk = longRmrk;
	}

	public String getDac() {
		return dac;
	}

	public void setDac(String dac) {
		this.dac = dac;
	}
}
