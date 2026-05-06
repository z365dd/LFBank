package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import java.util.Map;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineProjDO
 * 功能说明: 脱机缴费项目表
 */
public class OfflineProjDO {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_PROJ";
	public static final String PROJ_TP_SELF_IMPORT = "01";
	public static final String PROJ_TP_MER_IMPORT = "00";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;// 业务类型
	private String projNo;// 项目编号
	private String projName;// 收费名称
	private String projDesc;// 收费描述
	private String projTp;// 收费类型
	private String oweMonth;//账单周期
	private String stat;// 状态
	private double amt;// 金额
	private String crtDate;// 创建日期
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public OfflineProjDO() {

		busiNo = "";
		busiName = "";
		busiTp = "";
		projNo = "";
		projName = "";
		projDesc = "";
		projTp = "";
		oweMonth = "";
		stat = "";
		amt = 0.00;
		crtDate = "";
		strDate = "";
		endDate = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public OfflineProjDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		busiTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_TP");
		oweMonth = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OWE_MONTH");
		projNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_NO");
		projName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_NAME");
		projDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_DESC");
		projTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_TP");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT")) {
			amt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT");
		}
		crtDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CRT_DATE");
		strDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_DATE");
		endDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_DATE");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public OfflineProjDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		busiTp = (String) map.get("BUSI_TP");
		projNo = (String) map.get("PROJ_NO");
		projName = (String) map.get("PROJ_NAME");
		projDesc = (String) map.get("PROJ_DESC");
		projTp = (String) map.get("PROJ_TP");
		oweMonth = (String) map.get("OWE_MONTH");
		stat = (String) map.get("STAT");
		if (map.get("AMT") != null) {
			amt = Double.parseDouble(map.get("AMT").toString());
		}
		crtDate = (String) map.get("CRT_DATE");
		strDate = (String) map.get("STR_DATE");
		endDate = (String) map.get("END_DATE");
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_NO", CommUtil.trim(projNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_NAME", CommUtil.trim(projName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_DESC", CommUtil.trim(projDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_TP", CommUtil.trim(projTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OWE_MONTH", CommUtil.trim(oweMonth));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].AMT", amt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRT_DATE", CommUtil.trim(crtDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_DATE", CommUtil.trim(strDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_DATE", CommUtil.trim(endDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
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

	public String getProjNo() {
		return projNo;
	}

	public void setProjNo(String projNo) {
		this.projNo = projNo;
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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public String getCrtDate() {
		return crtDate;
	}

	public void setCrtDate(String crtDate) {
		this.crtDate = crtDate;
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
