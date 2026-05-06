package com.adtec.starring_abf.busi.mlpp.pub.bat.entity;

import com.adtec.starring_pubfunc.util.ElemUtil;

public class PubTotTmp {
	public static final String TABLE_NAME = "T_TOT_TMP";

	private String acct;
	private String acctName;
	private String chnlNo;
	private String payTp;
	private long totNum;
	private long failTotNum;
	private long succTotNum;
	private double totAmt;
	private double succTotAmt;
	private double failTotAmt;
	private double feeAmt;
	private double amt;
	private double prctlAmt;
	private double dctAmt;
	private double clrAmt;
	private double rfndAmt;
	private long rfndNum;
	private String tranTp;

	public PubTotTmp() {
		acct = "";
		acctName = "";
		chnlNo = "";
		payTp = "";
		totNum = 0;
		failTotNum = 0;
		succTotNum = 0;
		totAmt = 0.00;
		succTotAmt = 0.00;
		failTotAmt = 0.00;
		feeAmt = 0.00;
		amt = 0.00;
		prctlAmt = 0.00;
		dctAmt = 0.00;
		clrAmt = 0.00;
		rfndAmt = 0.00;
		rfndNum = 0;
		tranTp = "";
	}

	public PubTotTmp(int idx) {
		acct = ElemUtil.getString(TABLE_NAME + "[" + idx + "].ACCT");
		chnlNo = ElemUtil.getString(TABLE_NAME + "[" + idx + "].CHNL_NO");
		payTp = ElemUtil.getString(TABLE_NAME + "[" + idx + "].PAY_TP");
		acctName = ElemUtil.getString(TABLE_NAME + "[" + idx + "].ACCT_NAME");
		tranTp = ElemUtil.getString(TABLE_NAME + "[" + idx + "].TRAN_TP");

		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM")) {
			totNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_NUM");
		} else {
			totNum = 0;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_NUM")) {
			failTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_NUM");
		} else {
			failTotNum = 0;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_NUM")) {
			succTotNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_NUM");
		} else {
			succTotNum = 0;
		}

		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		} else {
			totAmt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_AMT")) {
			succTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].SUCC_TOT_AMT");
		} else {
			succTotAmt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_AMT")) {
			failTotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FAIL_TOT_AMT");
		} else {
			failTotAmt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
			feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
		} else {
			feeAmt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT")) {
			amt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT");
		} else {
			amt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT")) {
			prctlAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT");
		} else {
			prctlAmt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		} else {
			dctAmt = 0.00;
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].CLR_AMT")) {
			clrAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].CLR_AMT");
		} else {
			clrAmt = 0.00;
		}
	}
	public String getTranTp() {
		return tranTp;
	}
	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}
	public double getRfndAmt() {
		return rfndAmt;
	}
	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}
	public long getRfndNum() {
		return rfndNum;
	}
	public void setRfndNum(long rfndNum) {
		this.rfndNum = rfndNum;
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

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public long getFailTotNum() {
		return failTotNum;
	}

	public void setFailTotNum(long failTotNum) {
		this.failTotNum = failTotNum;
	}

	public long getSuccTotNum() {
		return succTotNum;
	}

	public void setSuccTotNum(long succTotNum) {
		this.succTotNum = succTotNum;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public double getSuccTotAmt() {
		return succTotAmt;
	}

	public void setSuccTotAmt(double succTotAmt) {
		this.succTotAmt = succTotAmt;
	}

	public double getFailTotAmt() {
		return failTotAmt;
	}

	public void setFailTotAmt(double failTotAmt) {
		this.failTotAmt = failTotAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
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

	public double getClrAmt() {
		return clrAmt;
	}

	public void setClrAmt(double clrAmt) {
		this.clrAmt = clrAmt;
	}

}
