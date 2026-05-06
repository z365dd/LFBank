package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ChnlCountDO
 * 功能说明: 渠道汇总表
 */
public class ChnlCountDO {

	private static final String TABLE_NAME = "T_MLPP_CHNL_COUNT";

	private String clrDate;// 清算日期
	private long ser;// 序号
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String chnlNo;// 渠道号
	private String payTp;// 支付类型
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private double clrAmt;// 清算金额
	private double feeAmt;// 手续费金额
	private double prctlAmt;// 实际金额
	private double dctAmt;// 优惠金额
	private double batAmt;//批量金额
	private double dctBankAmt;// 本行承担金额
	private double dctMertAmt;// 商户补贴金额
	private String regTime;// 登记时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public ChnlCountDO() {

		clrDate = "";
		ser = 0;
		busiNo = "";
		busiName = "";
		chnlNo = "";
		payTp = "";
		totNum = 0;
		totAmt = 0.00;
		clrAmt = 0.00;
		feeAmt = 0.00;
		prctlAmt = 0.00;
		dctAmt = 0.00;
		batAmt = 0.00;
		dctBankAmt = 0.00;
		dctMertAmt = 0.00;
		regTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public ChnlCountDO(int idx) {
		clrDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_DATE");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SER")) {
			ser = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SER");
		}
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		payTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_TP");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].CLR_AMT")) {
			clrAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].CLR_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
			feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT")) {
			prctlAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].BAT_AMT")) {
			batAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].BAT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT")) {
			dctBankAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT")) {
			dctMertAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT");
		}
		regTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public ChnlCountDO(Map<String, Object> map) {
		clrDate = (String) map.get("CLR_DATE");
		if (map.get("SER") != null) {
			ser = Long.parseLong(map.get("SER").toString());
		}
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		chnlNo = (String) map.get("CHNL_NO");
		payTp = (String) map.get("PAY_TP");
		if (map.get("TOT_NUM") != null) {
			totNum = Long.parseLong(map.get("TOT_NUM").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("CLR_AMT") != null) {
			clrAmt = Double.parseDouble(map.get("CLR_AMT").toString());
		}
		if (map.get("FEE_AMT") != null) {
			feeAmt = Double.parseDouble(map.get("FEE_AMT").toString());
		}
		if (map.get("PRCTL_AMT") != null) {
			prctlAmt = Double.parseDouble(map.get("PRCTL_AMT").toString());
		}
		if (map.get("DCT_AMT") != null) {
			dctAmt = Double.parseDouble(map.get("DCT_AMT").toString());
		}
		if (map.get("BAT_AMT") != null) {
			batAmt = Double.parseDouble(map.get("BAT_AMT").toString());
		}
		if (map.get("DCT_BANK_AMT") != null) {
			dctBankAmt = Double.parseDouble(map.get("DCT_BANK_AMT").toString());
		}
		if (map.get("DCT_MERT_AMT") != null) {
			dctMertAmt = Double.parseDouble(map.get("DCT_MERT_AMT").toString());
		}
		regTime = (String) map.get("REG_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SER", ser);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_TP", CommUtil.trim(payTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_AMT", clrAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRCTL_AMT", prctlAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_AMT", batAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT", dctBankAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT", dctMertAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_TIME", CommUtil.trim(regTime));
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
		return "ChnlCountDO [clrDate=" + clrDate + ",ser=" + ser + ",busiNo=" + busiNo + ",busiName=" + busiName
				+ ",chnlNo=" + chnlNo + ",payTp=" + payTp + ",totNum=" + totNum + ",totAmt=" + totAmt + ",clrAmt="
				+ clrAmt + ",feeAmt=" + feeAmt + ",prctlAmt=" + prctlAmt + ",dctAmt=" + dctAmt + ",dctBankAmt="
				+ dctBankAmt + ",dctMertAmt=" + dctMertAmt + ",regTime=" + regTime + ",shortRmrk=" + shortRmrk
				+ ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + ",batAmt=" + batAmt + "]";
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public long getSer() {
		return ser;
	}

	public void setSer(long ser) {
		this.ser = ser;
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

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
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

	public double getClrAmt() {
		return clrAmt;
	}

	public void setClrAmt(double clrAmt) {
		this.clrAmt = clrAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getPrctlAmt() {
		return prctlAmt;
	}

	public void setPrctlAmt(double prctlAmt) {
		this.prctlAmt = prctlAmt;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public double getDctBankAmt() {
		return dctBankAmt;
	}

	public void setDctBankAmt(double dctBankAmt) {
		this.dctBankAmt = dctBankAmt;
	}

	public double getDctMertAmt() {
		return dctMertAmt;
	}

	public void setDctMertAmt(double dctMertAmt) {
		this.dctMertAmt = dctMertAmt;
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

	public double getBatAmt() {
		return batAmt;
	}

	public void setBatAmt(double batAmt) {
		this.batAmt = batAmt;
	}
}
