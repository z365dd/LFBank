package com.adtec.starring_abf.busi.mlpp.pub.buscard.entity;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : WhiteDO
 * 功能说明: 公交押金白名单表
 */
public class BusCardWhiteDO {

	private static final String TABLE_NAME = "T_BUSCARD_WHITE";
	public static final String STAT_VALID = "Y";

	private String acct;// 账号
	private String acctName;// 账户名称
	private String appId;// 应用标识号
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String custNo;// 客户号
	private String stat;// 状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String crtDate;// 创建日期

	/*
	 * 初始化
	 */
	public BusCardWhiteDO() {

		acct = "";
		acctName = "";
		appId = "";
		certTp = "";
		certNo = "";
		custNo = "";
		stat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		crtDate = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BusCardWhiteDO(int idx) {
		acct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT");
		acctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT_NAME");
		appId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].APP_ID");
		certTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_TP");
		certNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_NO");
		custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		crtDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CRT_DATE");
	}

	/*
	 * 从map构造实例
	 */
	public BusCardWhiteDO(Map<String, Object> map) {
		acct = (String) map.get("ACCT");
		acctName = (String) map.get("ACCT_NAME");
		appId = (String) map.get("APP_ID");
		certTp = (String) map.get("CERT_TP");
		certNo = (String) map.get("CERT_NO");
		custNo = (String) map.get("CUST_NO");
		stat = (String) map.get("STAT");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		crtDate = (String) map.get("CRT_DATE");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT", CommUtil.trim(acct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT_NAME", CommUtil.trim(acctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].APP_ID", CommUtil.trim(appId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_TP", CommUtil.trim(certTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_NO", CommUtil.trim(certNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRT_DATE", CommUtil.trim(crtDate));
	}

	@Override
	public String toString() {
		return "BusCardWhiteDO [acct=" + acct + ", acctName=" + acctName + ", appId=" + appId + ", certTp=" + certTp
				+ ", certNo=" + certNo + ", custNo=" + custNo + ", stat=" + stat + ", lastUptTime=" + lastUptTime
				+ ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", crtDate="
				+ crtDate + "]";
	}

	public String getCrtDate() {
		return crtDate;
	}

	public void setCrtDate(String crtDate) {
		this.crtDate = crtDate;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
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
}
