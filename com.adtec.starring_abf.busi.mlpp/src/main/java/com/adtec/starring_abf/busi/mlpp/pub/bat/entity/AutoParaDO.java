package com.adtec.starring_abf.busi.mlpp.pub.bat.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : AutoParaDO
 * 功能说明: 自动批量配置表
 */
public class AutoParaDO {

	private static final String TABLE_NAME = "T_MLPP_AUTO_PARA";
	public static final String PROC_STAT_PROC = "1"; // 处理中
	public static final String PROC_STAT_INIT = "0"; // 初始

	public static final String TP_PRE_PLAT_DATE = "1";// 当前日期前的记录

	public static final String REQ_TP_FILE = "0";// 文件
	public static final String REQ_TP_FMT = "1";// 报文

	public static final String NOTE_TP_FILE = "0";// 文件
	public static final String NOTE_TP_FILE_FMT = "1";// 文件+报文

	public static final String DAY_NOTICE = "1"; // 是否日切通知
	public static final String LOCK_STAT = "Y"; // 锁定
	public static final String NOT_LOCK_STAT = "N"; // 锁定


	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String taskTp;// 任务类型
	private String clrTp;// 任务类型
	private String batTp;// 批次类型
	private String procDateParaVal;// 处理日期参数值
	private String strTime;// 开始时间
	private String endTime;// 结束时间
	private String platDate;// 平台日期
	private String noteFlg;// 通知标志
	private String reqTp;// 请求类型
	private String noteTp;// 通知类型
	private String fileName;// 文件名称
	private String rsltFileName;// 结果文件名称
	private String procStat;// 处理状态
	private String batNo;// 批次号
	private String sys;// 系统
	private String regTime;// 登记时间
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String fileEncoding;
	private String fileSplit;

	/*
	 * 初始化
	 */
	public AutoParaDO() {

		busiNo = "";
		busiName = "";
		taskTp = "";
		clrTp = "";
		batTp = "";
		procDateParaVal = "";
		strTime = "";
		endTime = "";
		platDate = "";
		noteFlg = "";
		reqTp = "";
		noteTp = "";
		fileName = "";
		rsltFileName = "";
		procStat = "";
		batNo = "";
		sys = "";
		regTime = "";
		lastUptTime = "";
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
	public AutoParaDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		taskTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TASK_TP");
		clrTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_TP");
		batTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BAT_TP");
		procDateParaVal = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROC_DATE_PARA_VAL");
		strTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_TIME");
		endTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_TIME");
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		noteFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NOTE_FLG");
		reqTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_TP");
		noteTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NOTE_TP");
		fileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_NAME");
		rsltFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RSLT_FILE_NAME");
		procStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROC_STAT");
		batNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BAT_NO");
		sys = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SYS");
		regTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_TIME");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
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
	public AutoParaDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		taskTp = (String) map.get("TASK_TP");
		clrTp = (String) map.get("CLR_TP");
		batTp = (String) map.get("BAT_TP");
		procDateParaVal = (String) map.get("PROC_DATE_PARA_VAL");
		strTime = (String) map.get("STR_TIME");
		endTime = (String) map.get("END_TIME");
		platDate = (String) map.get("PLAT_DATE");
		noteFlg = (String) map.get("NOTE_FLG");
		reqTp = (String) map.get("REQ_TP");
		noteTp = (String) map.get("NOTE_TP");
		fileName = (String) map.get("FILE_NAME");
		rsltFileName = (String) map.get("RSLT_FILE_NAME");
		procStat = (String) map.get("PROC_STAT");
		batNo = (String) map.get("BAT_NO");
		sys = (String) map.get("SYS");
		regTime = (String) map.get("REG_TIME");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TASK_TP", CommUtil.trim(taskTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_TP", CommUtil.trim(clrTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_TP", CommUtil.trim(batTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_DATE_PARA_VAL", CommUtil.trim(procDateParaVal));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_TIME", CommUtil.trim(strTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_TIME", CommUtil.trim(endTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NOTE_FLG", CommUtil.trim(noteFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_TP", CommUtil.trim(reqTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NOTE_TP", CommUtil.trim(noteTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_NAME", CommUtil.trim(fileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RSLT_FILE_NAME", CommUtil.trim(rsltFileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_STAT", CommUtil.trim(procStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_NO", CommUtil.trim(batNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SYS", CommUtil.trim(sys));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_TIME", CommUtil.trim(regTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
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

	public String getTaskTp() {
		return taskTp;
	}

	public void setTaskTp(String taskTp) {
		this.taskTp = taskTp;
	}

	public String getBatTp() {
		return batTp;
	}

	public void setBatTp(String batTp) {
		this.batTp = batTp;
	}

	public String getProcDateParaVal() {
		return procDateParaVal;
	}

	public void setProcDateParaVal(String procDateParaVal) {
		this.procDateParaVal = procDateParaVal;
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

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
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

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getRsltFileName() {
		return rsltFileName;
	}

	public void setRsltFileName(String rsltFileName) {
		this.rsltFileName = rsltFileName;
	}

	public String getProcStat() {
		return procStat;
	}

	public void setProcStat(String procStat) {
		this.procStat = procStat;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getSys() {
		return sys;
	}

	public void setSys(String sys) {
		this.sys = sys;
	}

	public String getRegTime() {
		return regTime;
	}

	public void setRegTime(String regTime) {
		this.regTime = regTime;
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
