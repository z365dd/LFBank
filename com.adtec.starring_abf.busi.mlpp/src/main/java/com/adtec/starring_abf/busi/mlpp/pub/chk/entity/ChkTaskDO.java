package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ChkTaskDO
 * 功能说明: 对账任务表
 */
public class ChkTaskDO {

	private static final String TABLE_NAME = "T_MLPP_CHK_TASK";
	public static final String LOAD_HOST_FILE = "LOAD_HOST_FILE";
	public static final String LOAD_DCT_FILE = "LOAD_DCT_FILE";
	public static final String LOAD_POS_FILE = "LOAD_POS_FILE";
	public static final String CHK_DTL = "CHK_DTL";
	public static final String CHK_ALL = "CHK_ALL";
	public static final String STAT_INIT = "00";
	public static final String STAT_SUCC = "01";
	public static final String STAT_FAIL = "02";
	public static final String STAT_DOING = "03";
	public static final String LOCK_NO = "N";
	public static final String LOCK_YES = "Y";

	public static final String SYS_POS = "POS";
	public static final String SYS_HOST = "HOST";
	public static final String SYS_YXPT = "YXPT";

	private String chkDate;// 对账日期
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String taskNo;// 任务编号
	private String condExpr;// 条件表达式
	private String jobDesc;// 作业描述
	private String chkStat;// 对账状态
	private String lockStat;// 锁定状态
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private long errNum;// 差错数量
	private long procNum;// 处理数量
	private String strTime;// 开始时间
	private String endTime;// 结束时间
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String fileName;// 文件名称
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public ChkTaskDO() {

		chkDate = "";
		busiNo = "";
		busiName = "";
		taskNo = "";
		condExpr = "";
		jobDesc = "";
		chkStat = "";
		lockStat = "";
		totNum = 0;
		totAmt = 0.00;
		errNum = 0;
		procNum = 0;
		strTime = "";
		endTime = "";
		retCode = "";
		retMsg = "";
		fileName = "";
		busiNo = "";
		lastUptTime = "";
		busiName = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public ChkTaskDO(int idx) {
		chkDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_DATE");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		taskNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TASK_NO");
		condExpr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].COND_EXPR");
		jobDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].JOB_DESC");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].ERR_NUM")) {
			errNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].ERR_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		strTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_TIME");
		endTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_TIME");
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		fileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_NAME");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public ChkTaskDO(Map<String, Object> map) {
		chkDate = (String) map.get("CHK_DATE");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		taskNo = (String) map.get("TASK_NO");
		condExpr = (String) map.get("COND_EXPR");
		jobDesc = (String) map.get("JOB_DESC");
		chkStat = (String) map.get("CHK_STAT");
		lockStat = (String) map.get("LOCK_STAT");
		if (map.get("TOT_NUM") != null) {
			totNum = Long.parseLong(map.get("TOT_NUM").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("ERR_NUM") != null) {
			errNum = Long.parseLong(map.get("ERR_NUM").toString());
		}
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		strTime = (String) map.get("STR_TIME");
		endTime = (String) map.get("END_TIME");
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		fileName = (String) map.get("FILE_NAME");
		busiNo = (String) map.get("BUSI_NO");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		busiName = (String) map.get("BUSI_NAME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_DATE", CommUtil.trim(chkDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TASK_NO", CommUtil.trim(taskNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].COND_EXPR", CommUtil.trim(condExpr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].JOB_DESC", CommUtil.trim(jobDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_NUM", errNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_TIME", CommUtil.trim(strTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_TIME", CommUtil.trim(endTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_NAME", CommUtil.trim(fileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "ChkTaskDO [chkDate=" + chkDate + ",busiNo=" + busiNo + ",busiName=" + busiName + ",taskNo=" + taskNo
				+ ",condExpr=" + condExpr + ",jobDesc=" + jobDesc + ",chkStat=" + chkStat + ",lockStat=" + lockStat
				+ ",totNum=" + totNum + ",totAmt=" + totAmt + ",errNum=" + errNum + ",procNum=" + procNum + ",strTime="
				+ strTime + ",endTime=" + endTime + ",retCode=" + retCode + ",retMsg=" + retMsg + ",fileName="
				+ fileName + ",busiNo=" + busiNo + ",lastUptTime=" + lastUptTime + ",busiName=" + busiName
				+ ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}

	public String getTaskNo() {
		return taskNo;
	}

	public void setTaskNo(String taskNo) {
		this.taskNo = taskNo;
	}

	public String getCondExpr() {
		return condExpr;
	}

	public void setCondExpr(String condExpr) {
		this.condExpr = condExpr;
	}

	public String getJobDesc() {
		return jobDesc;
	}

	public void setJobDesc(String jobDesc) {
		this.jobDesc = jobDesc;
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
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

	public long getErrNum() {
		return errNum;
	}

	public void setErrNum(long errNum) {
		this.errNum = errNum;
	}

	public long getProcNum() {
		return procNum;
	}

	public void setProcNum(long procNum) {
		this.procNum = procNum;
	}

	public String getStrTime() {
		return strTime;
	}

	public void setStrTime(String strTime) {
		this.strTime = strTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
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

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getLastUptTime() {
		return lastUptTime;
	}

	public void setLastUptTime(String lastUptTime) {
		this.lastUptTime = lastUptTime;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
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
