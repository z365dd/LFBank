package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineCtrlDO
 * 功能说明: 脱机缴费控制表
 */
public class OfflineCtrlDO {

	public static final String TABLE_NAME = "T_MLPP_OFFLINE_CTRL";
	public static final String STAT_INIT = "00";
	public static final String STAT_SUCC = "01";
	public static final String STAT_FAIL = "02";
	public static final String STAT_DOING = "99";

	public static final long MAX_FILE_NUM = 1000000;

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;// 业务类型
	private String crtDate;// 创建日期
	private String projName;// 收费名称
	private String projDesc;// 收费描述
	private String projTp;// 项目类型
	private String oweMonth;// 欠费月份
	private String fileName;// 文件名称
	private String stat;// 状态
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private String tlrNo;// 柜员号
	private String brch;// 机构
	private String lockStat;// 锁定状态
	private long procNum;// 处理数量
	private String lastUptTime;// 最后更新时间
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public OfflineCtrlDO() {

		busiNo = "";
		busiName = "";
		busiTp = "";
		crtDate = "";
		projName = "";
		projDesc = "";
		projTp = "";
		oweMonth = "";
		fileName = "";
		stat = "";
		totNum = 0;
		totAmt = 0.00;
		strDate = "";
		endDate = "";
		tlrNo = "";
		brch = "";
		lockStat = "";
		procNum = 0;
		lastUptTime = "";
		retCode = "";
		retMsg = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public OfflineCtrlDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		busiTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_TP");
		crtDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CRT_DATE");
		projName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_NAME");
		projDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_DESC");
		projTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_TP");
		oweMonth = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OWE_MONTH");
		fileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_NAME");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		strDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_DATE");
		endDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_DATE");
		tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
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
	}

	/*
	 * 从map构造实例
	 */
	public OfflineCtrlDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		busiTp = (String) map.get("BUSI_TP");
		crtDate = (String) map.get("CRT_DATE");
		projName = (String) map.get("PROJ_NAME");
		projDesc = (String) map.get("PROJ_DESC");
		projTp = (String) map.get("PROJ_TP");
		oweMonth = (String) map.get("OWE_MONTH");
		fileName = (String) map.get("FILE_NAME");
		stat = (String) map.get("STAT");
		if (map.get("TOT_NUM") != null) {
			totNum = Long.parseLong(map.get("TOT_NUM").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		strDate = (String) map.get("STR_DATE");
		endDate = (String) map.get("END_DATE");
		tlrNo = (String) map.get("TLR_NO");
		brch = (String) map.get("BRCH");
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
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_TP", CommUtil.trim(busiTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRT_DATE", CommUtil.trim(crtDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_NAME", CommUtil.trim(projName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_DESC", CommUtil.trim(projDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_TP", CommUtil.trim(projTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OWE_MONTH", CommUtil.trim(oweMonth));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_NAME", CommUtil.trim(fileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_DATE", CommUtil.trim(strDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_DATE", CommUtil.trim(endDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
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
		return "OfflineCtrlDO [busiNo=" + busiNo + ",busiName=" + busiName + ",busiTp=" + busiTp + ",crtDate=" + crtDate
				+ ",projName=" + projName + ",projDesc=" + projDesc + ",projTp=" + projTp + ",oweMonth=" + oweMonth
				+ ",fileName=" + fileName + ",stat=" + stat + ",totNum=" + totNum + ",totAmt=" + totAmt + ",strDate="
				+ strDate + ",endDate=" + endDate + ",tlrNo=" + tlrNo + ",brch=" + brch + ",lockStat=" + lockStat
				+ ",procNum=" + procNum + ",lastUptTime=" + lastUptTime + ",retCode=" + retCode + ",retMsg=" + retMsg
				+ ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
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

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getCrtDate() {
		return crtDate;
	}

	public void setCrtDate(String crtDate) {
		this.crtDate = crtDate;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public String getProjDesc() {
		return projDesc;
	}

	public void setProjDesc(String projDesc) {
		this.projDesc = projDesc;
	}

	public String getProjTp() {
		return projTp;
	}

	public void setProjTp(String projTp) {
		this.projTp = projTp;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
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
