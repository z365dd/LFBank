package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : HolidaysDO
 * 功能说明: 节假日表
 */
public class HolidaysDO {
	public static final String TABLE_NAME = "T_MLPP_HOLIDAYS";

	private String crtTime;// 创建时间
	private String legaNo;// 法人号
	private String nationCode;// 国家代码
	private String brch;// 机构
	private String curr;// 币种
	private String flg;// 对公对私标志
	private String date;// 日期
	private String efftDate;// 生效日期
	private String rmrk;// 备注
	private String modTlrNo;// 修改柜员号
	private String modBrch;// 修改机构
	private String modDate;// 修改日期
	private String timestamp;// 时间戳
	private String stat;// 状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注

	/*
	 * 初始化
	 */
	public HolidaysDO() {

		crtTime = "";
		legaNo = "";
		nationCode = "";
		brch = "";
		curr = "";
		flg = "";
		date = "";
		efftDate = "";
		rmrk = "";
		modTlrNo = "";
		modBrch = "";
		modDate = "";
		timestamp = "";
		stat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public HolidaysDO(int idx) {
		crtTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CRT_TIME");
		legaNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LEGA_NO");
		nationCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NATION_CODE");
		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
		curr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CURR");
		flg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FLG");
		date = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DATE");
		efftDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].EFFT_DATE");
		rmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RMRK");
		modTlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MOD_TLR_NO");
		modBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MOD_BRCH");
		modDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MOD_DATE");
		timestamp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TIMESTAMP");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
	}

	/*
	 * 从map构造实例
	 */
	public HolidaysDO(Map<String, Object> map) {
		crtTime = (String) map.get("CRT_TIME");
		legaNo = (String) map.get("LEGA_NO");
		nationCode = (String) map.get("NATION_CODE");
		brch = (String) map.get("BRCH");
		curr = (String) map.get("CURR");
		flg = (String) map.get("FLG");
		date = (String) map.get("DATE");
		efftDate = (String) map.get("EFFT_DATE");
		rmrk = (String) map.get("RMRK");
		modTlrNo = (String) map.get("MOD_TLR_NO");
		modBrch = (String) map.get("MOD_BRCH");
		modDate = (String) map.get("MOD_DATE");
		timestamp = (String) map.get("TIMESTAMP");

		stat = (String) map.get("STAT");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRT_TIME", CommUtil.trim(crtTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LEGA_NO", CommUtil.trim(legaNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NATION_CODE", CommUtil.trim(nationCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CURR", CommUtil.trim(curr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FLG", CommUtil.trim(flg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DATE", CommUtil.trim(date));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].EFFT_DATE", CommUtil.trim(efftDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RMRK", CommUtil.trim(rmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MOD_TLR_NO", CommUtil.trim(modTlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MOD_BRCH", CommUtil.trim(modBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MOD_DATE", CommUtil.trim(modDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TIMESTAMP", timestamp);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));

	/*
	 * toString
	 */
	}

	public String getCrtTime() {
		return crtTime;
	}

	public void setCrtTime(String crtTime) {
		this.crtTime = crtTime;
	}

	public String getLegaNo() {
		return legaNo;
	}

	public void setLegaNo(String legaNo) {
		this.legaNo = legaNo;
	}

	public String getNationCode() {
		return nationCode;
	}

	public void setNationCode(String nationCode) {
		this.nationCode = nationCode;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getCurr() {
		return curr;
	}

	public void setCurr(String curr) {
		this.curr = curr;
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getEfftDate() {
		return efftDate;
	}

	public void setEfftDate(String efftDate) {
		this.efftDate = efftDate;
	}

	public String getRmrk() {
		return rmrk;
	}

	public void setRmrk(String rmrk) {
		this.rmrk = rmrk;
	}

	public String getModTlrNo() {
		return modTlrNo;
	}

	public void setModTlrNo(String modTlrNo) {
		this.modTlrNo = modTlrNo;
	}

	public String getModBrch() {
		return modBrch;
	}

	public void setModBrch(String modBrch) {
		this.modBrch = modBrch;
	}

	public String getModDate() {
		return modDate;
	}

	public void setModDate(String modDate) {
		this.modDate = modDate;
	}

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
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
