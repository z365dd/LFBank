package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import java.util.Map;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineBusiTmplDO
 * 功能说明: 脱机缴费业务模板关系表
 */
public class OfflineBusiTmplDO {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_BUSI_TMPL";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;// 业务类型
	private String tmplId;// 模板ID
	private String tmplDesc;// 模板描述
	private String stat;// 状态
	private String rmrk;// 备注

	/*
	 * 初始化
	 */
	public OfflineBusiTmplDO() {

		busiNo = "";
		busiName = "";
		busiTp = "";
		tmplId = "";
		tmplDesc = "";
		stat = "";
		rmrk = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public OfflineBusiTmplDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		busiTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_TP");
		tmplId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TMPL_ID");
		tmplDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TMPL_DESC");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		rmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RMRK");
	}

	/*
	 * 从map构造实例
	 */
	public OfflineBusiTmplDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		busiTp = (String) map.get("BUSI_TP");
		tmplId = (String) map.get("TMPL_ID");
		tmplDesc = (String) map.get("TMPL_DESC");
		stat = (String) map.get("STAT");
		rmrk = (String) map.get("RMRK");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_TP", CommUtil.trim(busiTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TMPL_ID", CommUtil.trim(tmplId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TMPL_DESC", CommUtil.trim(tmplDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RMRK", CommUtil.trim(rmrk));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "OfflineBusiTmplDO [busiNo=" + busiNo + ",busiName=" + busiName + ",busiTp=" + busiTp + ",tmplId="
				+ tmplId + ",tmplDesc=" + tmplDesc + ",stat=" + stat + ",rmrk=" + rmrk + "]";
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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getRmrk() {
		return rmrk;
	}

	public void setRmrk(String rmrk) {
		this.rmrk = rmrk;
	}
}
