package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import java.util.Map;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineTmplDtlDO
 * 功能说明: 脱机缴费模板明细表
 */
public class OfflineTmplDtlDO {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_TMPL_DTL";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private long ser;// 序号
	private String keyNo;// 键编号
	private String keyDesc;// 键描述
	private String defaVal;// 默认值
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String excelStat;// excel模板是否启用
	private String queryStat;// 查询模板是否启用

	/*
	 * 初始化
	 */
	public OfflineTmplDtlDO() {

		busiNo = "";
		busiName = "";
		ser = 0;
		keyNo = "";
		keyDesc = "";
		defaVal = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		excelStat = "";
		queryStat = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public OfflineTmplDtlDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SER")) {
			ser = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SER");
		}
		keyNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].KEY_NO");
		keyDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].KEY_DESC");
		defaVal = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DEFA_VAL");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		excelStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].EXCEL_STAT");
		queryStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].QUERY_STAT");
	}

	/*
	 * 从map构造实例
	 */
	public OfflineTmplDtlDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		if (map.get("SER") != null) {
			ser = Long.parseLong(map.get("SER").toString());
		}
		keyNo = (String) map.get("KEY_NO");
		keyDesc = (String) map.get("KEY_DESC");
		defaVal = (String) map.get("DEFA_VAL");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		excelStat = (String) map.get("EXCEL_STAT");
		queryStat = (String) map.get("QUERY_STAT");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SER", ser);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].KEY_NO", CommUtil.trim(keyNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].KEY_DESC", CommUtil.trim(keyDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DEFA_VAL", CommUtil.trim(defaVal));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].EXCEL_STAT", CommUtil.trim(excelStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].QUERY_STAT", CommUtil.trim(queryStat));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "OfflineTmplDtlDO [busiNo=" + busiNo + ",busiName=" + busiName + ",ser=" + ser + ",keyNo=" + keyNo
				+ ",keyDesc=" + keyDesc + ",defaVal=" + defaVal + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk
				+ ",longRmrk=" + longRmrk + ",excelStat=" + excelStat + ",queryStat=" + queryStat + "]";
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

	public long getSer() {
		return ser;
	}

	public void setSer(long ser) {
		this.ser = ser;
	}

	public String getKeyNo() {
		return keyNo;
	}

	public void setKeyNo(String keyNo) {
		this.keyNo = keyNo;
	}

	public String getKeyDesc() {
		return keyDesc;
	}

	public void setKeyDesc(String keyDesc) {
		this.keyDesc = keyDesc;
	}

	public String getDefaVal() {
		return defaVal;
	}

	public void setDefaVal(String defaVal) {
		this.defaVal = defaVal;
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

	public String getExcelStat() {
		return excelStat;
	}

	public void setExcelStat(String excelStat) {
		this.excelStat = excelStat;
	}

	public String getQueryStat() {
		return queryStat;
	}

	public void setQueryStat(String queryStat) {
		this.queryStat = queryStat;
	}
}
