package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : DayNoticeDO
 * 功能说明: 日切通知表
 */
public class OthNoticeDO {

	private static final String TABLE_NAME = "T_MLPP_OTH_NOTICE";
	public static final String STAT_WAIT_NOTICE = "0";
	public static final String STAT_NOTICE_SUCC = "1";
	public static final String TASK_TP_DAY_NOTICE = "1";
	public static final String TASK_TP_CHK_NOTICE = "2";
	// 锁定状态
	public static final String LOCK_STAT_YES = "Y"; // Y-锁定
	public static final String LOCK_STAT_NO = "N"; // N-未锁定

	private String chkDate;// 对账日期
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String taskTp;
	private String fileName;
	private String stat;// 状态
	private String lockStat;// 锁定状态
	private String reqDate;// 请求日期
	private String reqSeq;// 请求流水
	private String sys;// 系统
	private long procNum;// 处理数量
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String ip;
	private long totNum;
	private double totAmt;

	/*
	 * 初始化
	 */
	public OthNoticeDO() {
		chkDate = "";
		busiNo = "";
		busiName = "";
		taskTp = "";
		fileName = "";
		stat = "";
		lockStat = "";
		reqDate = "";
		reqSeq = "";
		sys = "";
		procNum = 0;
		retCode = "";
		retMsg = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		ip = "";
		totNum = 0;
		totAmt = 0.00;

	}

	/*
	 * 从数据对象构造实例
	 */
	public OthNoticeDO(int idx) {
		chkDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_DATE");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		taskTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TASK_TP");
		fileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_NAME");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		reqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
		sys = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SYS");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		ip = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].IP");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		} else {
			totNum = 0;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		} else {
			totAmt = 0.00;
		}
	}

	/*
	 * 从map构造实例
	 */
	public OthNoticeDO(Map<String, Object> map) {
		chkDate = (String) map.get("CHK_DATE");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		taskTp = (String) map.get("TASK_TP");
		fileName = (String) map.get("FILE_NAME");
		stat = (String) map.get("STAT");
		lockStat = (String) map.get("LOCK_STAT");
		reqDate = (String) map.get("REQ_DATE");
		reqSeq = (String) map.get("REQ_SEQ");
		sys = (String) map.get("SYS");
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		ip = (String) map.get("IP");
		if (map.get("TOT_NUM") != null) {
			totNum = Long.parseLong(map.get("TOT_NUM").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_DATE", CommUtil.trim(chkDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TASK_TP", CommUtil.trim(taskTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_NAME", CommUtil.trim(fileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SYS", CommUtil.trim(sys));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].IP", CommUtil.trim(ip));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
	}

	@Override
	public String toString() {
		return "OthNoticeDO [chkDate=" + chkDate + ", busiNo=" + busiNo + ", busiName=" + busiName + ", taskTp="
				+ taskTp + ", fileName=" + fileName + ", stat=" + stat + ", lockStat=" + lockStat + ", reqDate="
				+ reqDate + ", reqSeq=" + reqSeq + ", sys=" + sys + ", procNum=" + procNum + ", retCode=" + retCode
				+ ", retMsg=" + retMsg + ", lastUptTime=" + lastUptTime + ", shortRmrk=" + shortRmrk + ", midRmrk="
				+ midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + ", ip=" + ip + ", totNum=" + totNum
				+ ", totAmt=" + totAmt + "]";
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

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getTaskTp() {
		return taskTp;
	}

	public void setTaskTp(String taskTp) {
		this.taskTp = taskTp;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqSeq() {
		return reqSeq;
	}

	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
	}

	public String getSys() {
		return sys;
	}

	public void setSys(String sys) {
		this.sys = sys;
	}

	public long getProcNum() {
		return procNum;
	}

	public void setProcNum(long procNum) {
		this.procNum = procNum;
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

	public String getLastUptTime() {
		return lastUptTime;
	}

	public void setLastUptTime(String lastUptTime) {
		this.lastUptTime = lastUptTime;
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
