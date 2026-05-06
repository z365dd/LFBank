package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : BookCustDO
 * 功能说明: 客户缴费记录表
 */
public class BookCustDO {

	private static final String TABLE_NAME = "T_MLPP_BOOK_CUST";

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;// 业务类型
	private String tranCode;// 交易代码
	private String custNo;// 客户号
	private String payNo;// 缴费号
	private String custName;// 客户名称
	private String addr;// 地址
	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String acct;// 账号
	private double totAmt;// 总金额
	private double prctlAmt;// 实际金额
	private double dctAmt;// 优惠金额
	private double feeAmt;// 手续费金额
	private String payTime;// 支付时间
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String signStat;
	private String signPat;
	private String signDate;
	private String signAcct;
	private String acctName;

	/*
	 * 初始化
	 */
	public BookCustDO() {
		busiNo = "";
		busiName = "";
		busiTp = "";
		tranCode = "";
		custNo = "";
		payNo = "";
		custName = "";
		addr = "";
		platDate = "";
		platSeq = "";
		acct = "";
		totAmt = 0.00;
		prctlAmt = 0.00;
		dctAmt = 0.00;
		feeAmt = 0.00;
		payTime = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		signStat = "";
		signPat = "";
		signAcct = "";
		signDate = "";
		acctName = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BookCustDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		busiTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_TP");
		tranCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_CODE");
		custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
		payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
		custName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NAME");
		addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		acct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT")) {
			prctlAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
			feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
		}
		payTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_TIME");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		signStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_STAT");
		signPat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_PAT");
		signAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_ACCT");
		signDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_DATE");
		acctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT_NAME");
	}

	/*
	 * 从map构造实例
	 */
	public BookCustDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		busiTp = (String) map.get("BUSI_TP");
		tranCode = (String) map.get("TRAN_CODE");
		custNo = (String) map.get("CUST_NO");
		payNo = (String) map.get("PAY_NO");
		custName = (String) map.get("CUST_NAME");
		addr = (String) map.get("ADDR");
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		acct = (String) map.get("ACCT");
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("PRCTL_AMT") != null) {
			prctlAmt = Double.parseDouble(map.get("PRCTL_AMT").toString());
		}
		if (map.get("DCT_AMT") != null) {
			dctAmt = Double.parseDouble(map.get("DCT_AMT").toString());
		}
		if (map.get("FEE_AMT") != null) {
			feeAmt = Double.parseDouble(map.get("FEE_AMT").toString());
		}
		payTime = (String) map.get("PAY_TIME");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		signStat = (String) map.get("SIGN_STAT");
		signPat = (String) map.get("SIGN_PAT");
		acctName = (String) map.get("ACCT_NAME");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_TP", CommUtil.trim(busiTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_CODE", CommUtil.trim(tranCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NAME", CommUtil.trim(custName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT", CommUtil.trim(acct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRCTL_AMT", prctlAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_TIME", CommUtil.trim(payTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_STAT", CommUtil.trim(signStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_PAT", CommUtil.trim(signPat));
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getSignDate() {
		return signDate;
	}

	public void setSignDate(String signDate) {
		this.signDate = signDate;
	}

	public String getSignAcct() {
		return signAcct;
	}

	public void setSignAcct(String signAcct) {
		this.signAcct = signAcct;
	}

	public String getSignPat() {
		return signPat;
	}

	public void setSignPat(String signPat) {
		this.signPat = signPat;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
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

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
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

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getPlatSeq() {
		return platSeq;
	}

	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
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

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getPayTime() {
		return payTime;
	}

	public void setPayTime(String payTime) {
		this.payTime = payTime;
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
