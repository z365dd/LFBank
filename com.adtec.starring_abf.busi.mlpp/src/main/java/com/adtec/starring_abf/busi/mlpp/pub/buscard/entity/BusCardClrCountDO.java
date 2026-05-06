package com.adtec.starring_abf.busi.mlpp.pub.buscard.entity;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ClrCountDO
 * 功能说明: 公交卡汇总清算统计表
 */
public class BusCardClrCountDO {

	private static final String TABLE_NAME = "T_BUSCARD_CLR_COUNT";

	private String clrDate;// 清算日期
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private double feeTotAmt;// 激活手续费总金额
	private long feeTotNum;// 激活手续费总笔数
	private double crfldTotAmt;// 圈存总金额
	private long crfldTotNum;// 圈存总笔数
	private double rfndTotAmt;// 退款总金额
	private long rfndTotNum;// 退款总笔数
	private double netgAmt;// 轧差金额
	private double clrAmt;// 清算金额
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注

	/*
	 * 初始化
	 */
	public BusCardClrCountDO() {

		clrDate = "";
		busiNo = "";
		busiName = "";
		totNum = 0;
		totAmt = 0.00;
		feeTotAmt = 0.00;
		feeTotNum = 0;
		crfldTotAmt = 0.00;
		crfldTotNum = 0;
		rfndTotAmt = 0.00;
		rfndTotNum = 0;
		netgAmt = 0.00;
		clrAmt = 0.00;
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BusCardClrCountDO(int idx) {
		clrDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_DATE");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_TOT_AMT")) {
			feeTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_TOT_NUM")) {
			feeTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].CRFLD_TOT_AMT")) {
			crfldTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].CRFLD_TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].CRFLD_TOT_NUM")) {
			crfldTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].CRFLD_TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_TOT_AMT")) {
			rfndTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_TOT_NUM")) {
			rfndTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].NETG_AMT")) {
			netgAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].NETG_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].CLR_AMT")) {
			clrAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].CLR_AMT");
		}
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
	}

	/*
	 * 从map构造实例
	 */
	public BusCardClrCountDO(Map<String, Object> map) {
		clrDate = (String) map.get("CLR_DATE");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		if (map.get("TOT_NUM") != null) {
			totNum = Long.parseLong(map.get("TOT_NUM").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("FEE_TOT_AMT") != null) {
			feeTotAmt = Double.parseDouble(map.get("FEE_TOT_AMT").toString());
		}
		if (map.get("FEE_TOT_NUM") != null) {
			feeTotNum = Long.parseLong(map.get("FEE_TOT_NUM").toString());
		}
		if (map.get("CRFLD_TOT_AMT") != null) {
			crfldTotAmt = Double.parseDouble(map.get("CRFLD_TOT_AMT").toString());
		}
		if (map.get("CRFLD_TOT_NUM") != null) {
			crfldTotNum = Long.parseLong(map.get("CRFLD_TOT_NUM").toString());
		}
		if (map.get("RFND_TOT_AMT") != null) {
			rfndTotAmt = Double.parseDouble(map.get("RFND_TOT_AMT").toString());
		}
		if (map.get("RFND_TOT_NUM") != null) {
			rfndTotNum = Long.parseLong(map.get("RFND_TOT_NUM").toString());
		}
		if (map.get("NETG_AMT") != null) {
			netgAmt = Double.parseDouble(map.get("NETG_AMT").toString());
		}
		if (map.get("CLR_AMT") != null) {
			clrAmt = Double.parseDouble(map.get("CLR_AMT").toString());
		}
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_TOT_AMT", feeTotAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_TOT_NUM", feeTotNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRFLD_TOT_AMT", crfldTotAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRFLD_TOT_NUM", crfldTotNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_TOT_AMT", rfndTotAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_TOT_NUM", rfndTotNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NETG_AMT", netgAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_AMT", clrAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "ClrCountDO [clrDate=" + clrDate + ",busiNo=" + busiNo + ",busiName=" + busiName + ",totNum=" + totNum
				+ ",totAmt=" + totAmt + ",feeTotAmt=" + feeTotAmt + ",feeTotNum=" + feeTotNum + ",crfldTotAmt="
				+ crfldTotAmt + ",crfldTotNum=" + crfldTotNum + ",rfndTotAmt=" + rfndTotAmt + ",rfndTotNum="
				+ rfndTotNum + ",netgAmt=" + netgAmt + ",clrAmt=" + clrAmt + ",lastUptTime=" + lastUptTime
				+ ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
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

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public double getFeeTotAmt() {
		return feeTotAmt;
	}

	public void setFeeTotAmt(double feeTotAmt) {
		this.feeTotAmt = feeTotAmt;
	}

	public long getFeeTotNum() {
		return feeTotNum;
	}

	public void setFeeTotNum(long feeTotNum) {
		this.feeTotNum = feeTotNum;
	}

	public double getCrfldTotAmt() {
		return crfldTotAmt;
	}

	public void setCrfldTotAmt(double crfldTotAmt) {
		this.crfldTotAmt = crfldTotAmt;
	}

	public long getCrfldTotNum() {
		return crfldTotNum;
	}

	public void setCrfldTotNum(long crfldTotNum) {
		this.crfldTotNum = crfldTotNum;
	}

	public double getRfndTotAmt() {
		return rfndTotAmt;
	}

	public void setRfndTotAmt(double rfndTotAmt) {
		this.rfndTotAmt = rfndTotAmt;
	}

	public long getRfndTotNum() {
		return rfndTotNum;
	}

	public void setRfndTotNum(long rfndTotNum) {
		this.rfndTotNum = rfndTotNum;
	}

	public double getNetgAmt() {
		return netgAmt;
	}

	public void setNetgAmt(double netgAmt) {
		this.netgAmt = netgAmt;
	}

	public double getClrAmt() {
		return clrAmt;
	}

	public void setClrAmt(double clrAmt) {
		this.clrAmt = clrAmt;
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
