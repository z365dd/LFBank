package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import java.util.Map;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineTmplDO
 * 功能说明: 脱机缴费模板表
 */
public class OfflineTmplDO {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_TMPL";

	private String tmplId;// 模板ID
	private String tmplDesc;// 模板描述

	/*
	 * 初始化
	 */
	public OfflineTmplDO() {

		tmplId = "";
		tmplDesc = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public OfflineTmplDO(int idx) {
		tmplId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TMPL_ID");
		tmplDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TMPL_DESC");
	}

	/*
	 * 从map构造实例
	 */
	public OfflineTmplDO(Map<String, Object> map) {
		tmplId = (String) map.get("TMPL_ID");
		tmplDesc = (String) map.get("TMPL_DESC");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TMPL_ID", CommUtil.trim(tmplId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TMPL_DESC", CommUtil.trim(tmplDesc));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "OfflineTmplDO [tmplId=" + tmplId + ",tmplDesc=" + tmplDesc + "]";
	}

	public String getTmplId() {
		return tmplId;
	}

	public void setTmplId(String tmplId) {
		this.tmplId = tmplId;
	}

	public String getTmplDesc() {
		return tmplDesc;
	}

	public void setTmplDesc(String tmplDesc) {
		this.tmplDesc = tmplDesc;
	}
}
