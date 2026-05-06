package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import java.util.Map;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ClrRulDO
 * 功能说明: 清算规则表
 */
public class ClrRulDO {

	private static final String TABLE_NAME = "T_MLPP_CLR_RUL";
	public static final String RULE_ALL = "0"; // 0-全部清算
	public static final String RULE_FEE_CHNL = "2"; // 2-有手续费渠道清算
	public static final String RULE_CHNL = "3"; // 3-按渠道清算
	public static final String CHK_NOTE = "1";
	public static final String CHK_NOT_NOTE = "2";

	public static final String RTN_TP_ENTR = "1";// 1-单位账户直接退费
	public static final String RTN_TP_INER = "2"; // 2-内部户退费
	public static final String RTN_TP_TMP = "3"; // 3-垫款户退费
	public static final String RTN_TP_NOT = "4"; // 4-不允许退费

	public static final String DAY_NOTE = "1";
	public static final String DAY_NOT_NOTE = "2";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String chkTp;// 对账类型
	private String clrTp;// 清算类型
	private String rfndTp;// 退款类型
	private String noteTp;// 通知类型
	private String entrAcct;// 单位账号
	private String entrAcctName;// 单位账户名称
	private String intrmAcct;// 过渡账户
	private String intrmAcctName;// 过渡账户名称
	private String tempAcct;// 临时账户
	private String tempAcctName;// 临时的账户名称
	private String brch;// 机构
	private String tlrNo;// 柜员号
	private String dayNoteTp;//

	private String regTime;// 登记时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public ClrRulDO() {

		busiNo = "";
		busiName = "";
		chkTp = "";
		clrTp = "";
		rfndTp = "";
		noteTp = "";
		entrAcct = "";
		entrAcctName = "";
		intrmAcct = "";
		intrmAcctName = "";
		tempAcct = "";
		tempAcctName = "";
		brch = "";
		tlrNo = "";
		regTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		dayNoteTp = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public ClrRulDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		chkTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_TP");
		clrTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_TP");
		rfndTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RFND_TP");
		noteTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NOTE_TP");
		entrAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_ACCT");
		entrAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_ACCT_NAME");
		intrmAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INTRM_ACCT");
		intrmAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INTRM_ACCT_NAME");
		tempAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TEMP_ACCT");
		tempAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TEMP_ACCT_NAME");
		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
		tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
		regTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		dayNoteTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAY_NOTE_TP");
	}

	/*
	 * 从map构造实例
	 */
	public ClrRulDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		chkTp = (String) map.get("CHK_TP");
		clrTp = (String) map.get("CLR_TP");
		rfndTp = (String) map.get("RFND_TP");
		noteTp = (String) map.get("NOTE_TP");
		entrAcct = (String) map.get("ENTR_ACCT");
		entrAcctName = (String) map.get("ENTR_ACCT_NAME");
		intrmAcct = (String) map.get("INTRM_ACCT");
		intrmAcctName = (String) map.get("INTRM_ACCT_NAME");
		tempAcct = (String) map.get("TEMP_ACCT");
		tempAcctName = (String) map.get("TEMP_ACCT_NAME");
		brch = (String) map.get("BRCH");
		tlrNo = (String) map.get("TLR_NO");
		regTime = (String) map.get("REG_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		dayNoteTp = (String) map.get("DAY_NOTE_TP");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_TP", CommUtil.trim(chkTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_TP", CommUtil.trim(clrTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_TP", CommUtil.trim(rfndTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NOTE_TP", CommUtil.trim(noteTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_ACCT", CommUtil.trim(entrAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_ACCT_NAME", CommUtil.trim(entrAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INTRM_ACCT", CommUtil.trim(intrmAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INTRM_ACCT_NAME", CommUtil.trim(intrmAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TEMP_ACCT", CommUtil.trim(tempAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TEMP_ACCT_NAME", CommUtil.trim(tempAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_TIME", CommUtil.trim(regTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAY_NOTE_TP", CommUtil.trim(dayNoteTp));
	}

	@Override
	public String toString() {
		return "ClrRulDO [busiNo=" + busiNo + ", busiName=" + busiName + ", chkTp=" + chkTp + ", clrTp=" + clrTp
				+ ", rfndTp=" + rfndTp + ", noteTp=" + noteTp + ", entrAcct=" + entrAcct + ", entrAcctName="
				+ entrAcctName + ", intrmAcct=" + intrmAcct + ", intrmAcctName=" + intrmAcctName + ", tempAcct="
				+ tempAcct + ", tempAcctName=" + tempAcctName + ", brch=" + brch + ", tlrNo=" + tlrNo + ", dayNoteTp="
				+ dayNoteTp + ", regTime=" + regTime + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk
				+ ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}

	public String getDayNoteTp() {
		return dayNoteTp;
	}

	public void setDayNoteTp(String dayNoteTp) {
		this.dayNoteTp = dayNoteTp;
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

	public String getChkTp() {
		return chkTp;
	}

	public void setChkTp(String chkTp) {
		this.chkTp = chkTp;
	}

	public String getClrTp() {
		return clrTp;
	}

	public void setClrTp(String clrTp) {
		this.clrTp = clrTp;
	}

	public String getRfndTp() {
		return rfndTp;
	}

	public void setRfndTp(String rfndTp) {
		this.rfndTp = rfndTp;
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

	public String getTempAcct() {
		return tempAcct;
	}

	public void setTempAcct(String tempAcct) {
		this.tempAcct = tempAcct;
	}

	public String getTempAcctName() {
		return tempAcctName;
	}

	public void setTempAcctName(String tempAcctName) {
		this.tempAcctName = tempAcctName;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getRegTime() {
		return regTime;
	}

	public void setRegTime(String regTime) {
		this.regTime = regTime;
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
