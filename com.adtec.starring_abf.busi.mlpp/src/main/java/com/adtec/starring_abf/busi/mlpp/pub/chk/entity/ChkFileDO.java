package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ChkFileDO
 * 功能说明: 对账文件控制表
 */
public class ChkFileDO {

	private static final String TABLE_NAME = "T_MLPP_CHK_FILE";
	public static  final String STAT_INIT="00";
	public static  final String STAT_SUCC="01";
	public static  final String LOCK_NO="N";
	public static  final String LOCK_YES="Y";
	

	private String chkDate;// 对账日期
	private String sys;// 系统
	private String busiKd;// 业务种类
	private String stat;// 状态
	private String lockStat;// 锁定状态
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String ip;// IP
	private String fileName;// 文件名称
	private long procNum;// 处理数量
	private String strTime;// 开始时间
	private String endTime;// 结束时间
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注

	/*
	 * 初始化
	 */
	public ChkFileDO() {

		chkDate = "";
		sys = "";
		busiKd = "";
		stat = "";
		lockStat = "";
		hostDate = "";
		hostSeq = "";
		ip = "";
		fileName = "";
		procNum = 0;
		strTime = "";
		endTime = "";
		retCode = "";
		retMsg = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public ChkFileDO(int idx) {
		chkDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_DATE");
		sys = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SYS");
		busiKd = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_KD");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		ip = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].IP");
		fileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		strTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_TIME");
		endTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_TIME");
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
	}

	/*
	 * 从map构造实例
	 */
	public ChkFileDO(Map<String, Object> map) {
		chkDate = (String) map.get("CHK_DATE");
		sys = (String) map.get("SYS");
		busiKd = (String) map.get("BUSI_KD");
		stat = (String) map.get("STAT");
		lockStat = (String) map.get("LOCK_STAT");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		ip = (String) map.get("IP");
		fileName = (String) map.get("FILE_NAME");
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		strTime = (String) map.get("STR_TIME");
		endTime = (String) map.get("END_TIME");
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_DATE", CommUtil.trim(chkDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SYS", CommUtil.trim(sys));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_KD", CommUtil.trim(busiKd));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].IP", CommUtil.trim(ip));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_NAME", CommUtil.trim(fileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_TIME", CommUtil.trim(strTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_TIME", CommUtil.trim(endTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "ChkFileDO [chkDate=" + chkDate + ",sys=" + sys + ",busiKd=" + busiKd + ",stat=" + stat + ",lockStat="
				+ lockStat + ",hostDate=" + hostDate + ",hostSeq=" + hostSeq + ",ip=" + ip + ",fileName=" + fileName
				+ ",procNum=" + procNum + ",strTime=" + strTime + ",endTime=" + endTime + ",retCode=" + retCode
				+ ",retMsg=" + retMsg + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk="
				+ midRmrk + ",longRmrk=" + longRmrk + "]";
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}

	public String getSys() {
		return sys;
	}

	public void setSys(String sys) {
		this.sys = sys;
	}

	public String getBusiKd() {
		return busiKd;
	}

	public void setBusiKd(String busiKd) {
		this.busiKd = busiKd;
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

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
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
}
