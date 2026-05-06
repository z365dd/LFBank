package com.adtec.starring_abf.busi.mlpp.pub.para.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ParaDO
 * 功能说明: 生活缴费参数表
 */
public class MlppParaDO {

	private static final String TABLE_NAME = "T_MLPP_PARA";

	private String key;// 键
	private String paraVal;// 参数值
	private String paraDesc;
	private String paraTp;// 类别类型
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String stat;// 状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public MlppParaDO() {
		key = "";
		paraVal = "";
		paraDesc = "";
		paraTp = "";
		busiNo = "";
		busiName = "";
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
	public MlppParaDO(int idx) {
		key = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].KEY");
		paraVal = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PARA_VAL");
		paraDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PARA_DESC");
		paraTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PARA_TP");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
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
	public MlppParaDO(Map<String, Object> map) {
		key = (String) map.get("KEY");
		paraVal = (String) map.get("PARA_VAL");
		paraDesc = (String) map.get("PARA_DESC");
		paraTp = (String) map.get("PARA_TP");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].KEY", CommUtil.trim(key));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PARA_VAL", CommUtil.trim(paraVal));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PARA_DESC", CommUtil.trim(paraDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PARA_TP", CommUtil.trim(paraTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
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
		return "ParaDO [key=" + key + ",paraVal=" + paraVal + ",paraTp=" + paraTp + ",busiNo=" + busiNo + ",busiName="
				+ busiName + ",stat=" + stat + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk="
				+ midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
	}

	
	public String getParaDesc() {
		return paraDesc;
	}

	public void setParaDesc(String paraDesc) {
		this.paraDesc = paraDesc;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String getParaVal() {
		return paraVal;
	}

	public void setParaVal(String paraVal) {
		this.paraVal = paraVal;
	}

	public String getParaTp() {
		return paraTp;
	}

	public void setParaTp(String paraTp) {
		this.paraTp = paraTp;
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
