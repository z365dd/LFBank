package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class TimeCtrlDO {
	private static final String TABLE_NAME = "T_MLPP_TIME_CTRL";
	public static final String RULE_DATE = "2";
	public static final String RULE_TIME = "1";
	public static final String RULE_DATE_TIME = "3";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;// 业务类型
	private String ruleTp;// 规则类型
	private String strTime;// 开始时间
	private String endTime;// 结束时间
	private String ruleNo;// 规则编号
	private String stat;// 状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public TimeCtrlDO() {

		busiNo = "";
		busiName = "";
		busiTp = "";
		ruleTp = "";
		strTime = "";
		endTime = "";
		ruleNo = "";
		stat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public TimeCtrlDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		busiTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_TP");
		ruleTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RULE_TP");
		strTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_TIME");
		endTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_TIME");
		ruleNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RULE_NO");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public TimeCtrlDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		busiTp = (String) map.get("BUSI_TP");
		ruleTp = (String) map.get("RULE_TP");
		strTime = (String) map.get("STR_TIME");
		endTime = (String) map.get("END_TIME");
		ruleNo = (String) map.get("RULE_NO");
		stat = (String) map.get("STAT");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RULE_TP", CommUtil.trim(ruleTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_TIME", CommUtil.trim(strTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_TIME", CommUtil.trim(endTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RULE_NO", CommUtil.trim(ruleNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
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

	public String getRuleTp() {
		return ruleTp;
	}

	public void setRuleTp(String ruleTp) {
		this.ruleTp = ruleTp;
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

	public String getRuleNo() {
		return ruleNo;
	}

	public void setRuleNo(String ruleNo) {
		this.ruleNo = ruleNo;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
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
