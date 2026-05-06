package com.adtec.starring_abf.busi.gpm.pub.book.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : PayInfoDO
 * 功能说明: 缴费单表
 */
public class PayInfoDO {

	private static final String TABLE_NAME = "T_GPM_PAY_INFO";
	public static final String STAT_WAIT = "00";
	public static final String STAT_SUCC = "01";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String projNo;// 项目编号
	private String projName;// 项目名称
	private String payNo;// 缴费号
	private String custName;// 客户名称
	private double amt;// 金额
	private String addr;// 地址
	private String rmrk;// 备注
	private String stat;// 状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public PayInfoDO() {

		busiNo = "";
		busiName = "";
		projNo = "";
		projName = "";
		payNo = "";
		custName = "";
		amt = 0.00;
		addr = "";
		rmrk = "";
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
	public PayInfoDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		projNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_NO");
		projName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_NAME");
		payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
		custName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT")) {
			amt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT");
		}
		addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
		rmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RMRK");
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
	public PayInfoDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		projNo = (String) map.get("PROJ_NO");
		projName = (String) map.get("PROJ_NAME");
		payNo = (String) map.get("PAY_NO");
		custName = (String) map.get("CUST_NAME");
		if (map.get("AMT") != null) {
			amt = Double.parseDouble(map.get("AMT").toString());
		}
		addr = (String) map.get("ADDR");
		rmrk = (String) map.get("RMRK");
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_NO", CommUtil.trim(projNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_NAME", CommUtil.trim(projName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NAME", CommUtil.trim(custName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].AMT", amt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RMRK", CommUtil.trim(rmrk));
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
		return "PayInfoDO [busiNo=" + busiNo + ",busiName=" + busiName + ",projNo=" + projNo + ",projName=" + projName
				+ ",payNo=" + payNo + ",custName=" + custName + ",amt=" + amt + ",addr=" + addr + ",rmrk=" + rmrk
				+ ",stat=" + stat + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk
				+ ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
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

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getRmrk() {
		return rmrk;
	}

	public void setRmrk(String rmrk) {
		this.rmrk = rmrk;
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
