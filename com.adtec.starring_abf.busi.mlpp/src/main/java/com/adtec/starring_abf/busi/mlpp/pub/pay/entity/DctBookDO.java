package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : DctBookDO
 * 功能说明: 优惠信息登记簿
 */
public class DctBookDO {

	private static final String TABLE_NAME = "T_MLPP_DCT_BOOK";

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private long ser;// 序号
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String dctStat;// 优惠状态
	private String ordNo;// 订单号

	private String dctId;// 优惠编号
	private String dctName;// 优惠名称
	private String dctTp;// 优惠类型
	private String dctSubTp;// 优惠子类型
	private double dctQta;// 优惠额度
	private double dctAmt;// 优惠金额
	private double dctBankAmt;// 本行承担金额
	private double dctMertAmt;// 商户补贴金额
	private String dctFeeTp;// 手续费优惠方式
	private String dctBankPart;// 本行占本分比
	private String dctMertPart;// 商户占半分比
	private String dctDesc;// 优惠描述
	private String dctBankAcct;// 机构承担核销账号
	private String dctBankBrch;// 银行承担机构号
	private String dctMertAcct;// 商户内部账号
	private String dctBankAcctName;// 银行内部账号名称
	private String dctMertBrch;// 商户开户机构
	private String dctMertBrchName;// 商户开户机构名称
	private String dctShareTp;// 分摊方式
	private String chkStat;// 对账状态
	private String errTp;// 差错类型
	private String lockStat;// 锁定状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public DctBookDO() {

		platDate = "";
		platSeq = "";
		ser = 0;
		busiNo = "";
		busiName = "";
		dctStat = "";
		dctId = "";
		dctName = "";
		dctTp = "";
		dctSubTp = "";
		dctQta = 0.00;
		dctAmt = 0.00;
		dctBankAmt = 0.00;
		dctMertAmt = 0.00;
		dctFeeTp = "";
		dctBankPart = "";
		dctMertPart = "";
		dctDesc = "";
		dctBankAcct = "";
		dctBankBrch = "";
		dctMertAcct = "";
		dctBankAcctName = "";
		dctMertBrch = "";
		dctMertBrchName = "";
		dctShareTp = "";
		chkStat = "";
		errTp = "";
		lockStat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public DctBookDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SER")) {
			ser = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SER");
		}
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		dctStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_STAT");
		ordNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORD_NO");
		dctId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_ID");
		dctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_NAME");
		dctTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_TP");
		dctSubTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_SUB_TP");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_QTA")) {
			dctQta = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_QTA");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT")) {
			dctBankAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT")) {
			dctMertAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT");
		}
		dctFeeTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_FEE_TP");
		dctBankPart = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_PART");
		dctMertPart = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_MERT_PART");
		dctDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_DESC");
		dctBankAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT");
		dctBankBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_BRCH");
		dctMertAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_MERT_ACCT");
		dctBankAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT_NAME");
		dctMertBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_MERT_BRCH");
		dctMertBrchName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_MERT_BRCH_NAME");
		dctShareTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_SHARE_TP");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		errTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_TP");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public DctBookDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		if (map.get("SER") != null) {
			ser = Long.parseLong(map.get("SER").toString());
		}
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		dctStat = (String) map.get("DCT_STAT");
		ordNo = (String) map.get("ORD_NO");
		dctId = (String) map.get("DCT_ID");
		dctName = (String) map.get("DCT_NAME");
		dctTp = (String) map.get("DCT_TP");
		dctSubTp = (String) map.get("DCT_SUB_TP");
		if (map.get("DCT_QTA") != null) {
			dctQta = Double.parseDouble(map.get("DCT_QTA").toString());
		}
		if (map.get("DCT_AMT") != null) {
			dctAmt = Double.parseDouble(map.get("DCT_AMT").toString());
		}
		if (map.get("DCT_BANK_AMT") != null) {
			dctBankAmt = Double.parseDouble(map.get("DCT_BANK_AMT").toString());
		}
		if (map.get("DCT_MERT_AMT") != null) {
			dctMertAmt = Double.parseDouble(map.get("DCT_MERT_AMT").toString());
		}
		dctFeeTp = (String) map.get("DCT_FEE_TP");
		dctBankPart = (String) map.get("DCT_BANK_PART");
		dctMertPart = (String) map.get("DCT_MERT_PART");
		dctDesc = (String) map.get("DCT_DESC");
		dctBankAcct = (String) map.get("DCT_BANK_ACCT");
		dctBankBrch = (String) map.get("DCT_BANK_BRCH");
		dctMertAcct = (String) map.get("DCT_MERT_ACCT");
		dctBankAcctName = (String) map.get("DCT_BANK_ACCT_NAME");
		dctMertBrch = (String) map.get("DCT_MERT_BRCH");
		dctMertBrchName = (String) map.get("DCT_MERT_BRCH_NAME");
		dctShareTp = (String) map.get("DCT_SHARE_TP");
		chkStat = (String) map.get("CHK_STAT");
		errTp = (String) map.get("ERR_TP");
		lockStat = (String) map.get("LOCK_STAT");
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SER", ser);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_STAT", CommUtil.trim(dctStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_ID", CommUtil.trim(dctId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ORD_NO", CommUtil.trim(ordNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_NAME", CommUtil.trim(dctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_TP", CommUtil.trim(dctTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_SUB_TP", CommUtil.trim(dctSubTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_QTA", dctQta);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT", dctBankAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT", dctMertAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_FEE_TP", CommUtil.trim(dctFeeTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_PART", CommUtil.trim(dctBankPart));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_PART", CommUtil.trim(dctMertPart));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_DESC", CommUtil.trim(dctDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT", CommUtil.trim(dctBankAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_BRCH", CommUtil.trim(dctBankBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_ACCT", CommUtil.trim(dctMertAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT_NAME", CommUtil.trim(dctBankAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_BRCH", CommUtil.trim(dctMertBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_BRCH_NAME", CommUtil.trim(dctMertBrchName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_SHARE_TP", CommUtil.trim(dctShareTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_TP", CommUtil.trim(errTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
	}

	@Override
	public String toString() {
		return "DctBookDO [platDate=" + platDate + ", platSeq=" + platSeq + ", ser=" + ser + ", busiNo=" + busiNo
				+ ", busiName=" + busiName + ", dctStat=" + dctStat + ", ordNo=" + ordNo + ", dctId=" + dctId
				+ ", dctName=" + dctName + ", dctTp=" + dctTp + ", dctSubTp=" + dctSubTp + ", dctQta=" + dctQta
				+ ", dctAmt=" + dctAmt + ", dctBankAmt=" + dctBankAmt + ", dctMertAmt=" + dctMertAmt + ", dctFeeTp="
				+ dctFeeTp + ", dctBankPart=" + dctBankPart + ", dctMertPart=" + dctMertPart + ", dctDesc=" + dctDesc
				+ ", dctBankAcct=" + dctBankAcct + ", dctBankBrch=" + dctBankBrch + ", dctMertAcct=" + dctMertAcct
				+ ", dctBankAcctName=" + dctBankAcctName + ", dctMertBrch=" + dctMertBrch + ", dctMertBrchName="
				+ dctMertBrchName + ", dctShareTp=" + dctShareTp + ", chkStat=" + chkStat + ", errTp=" + errTp
				+ ", lockStat=" + lockStat + ", lastUptTime=" + lastUptTime + ", shortRmrk=" + shortRmrk + ", midRmrk="
				+ midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}

	public String getOrdNo() {
		return ordNo;
	}

	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}

	public String getDctStat() {
		return dctStat;
	}

	public void setDctStat(String dctStat) {
		this.dctStat = dctStat;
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

	public String getDctId() {
		return dctId;
	}

	public void setDctId(String dctId) {
		this.dctId = dctId;
	}

	public String getDctName() {
		return dctName;
	}

	public void setDctName(String dctName) {
		this.dctName = dctName;
	}

	public String getDctTp() {
		return dctTp;
	}

	public void setDctTp(String dctTp) {
		this.dctTp = dctTp;
	}

	public String getDctSubTp() {
		return dctSubTp;
	}

	public void setDctSubTp(String dctSubTp) {
		this.dctSubTp = dctSubTp;
	}

	public double getDctQta() {
		return dctQta;
	}

	public void setDctQta(double dctQta) {
		this.dctQta = dctQta;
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

	public String getDctFeeTp() {
		return dctFeeTp;
	}

	public void setDctFeeTp(String dctFeeTp) {
		this.dctFeeTp = dctFeeTp;
	}

	public String getDctBankPart() {
		return dctBankPart;
	}

	public void setDctBankPart(String dctBankPart) {
		this.dctBankPart = dctBankPart;
	}

	public String getDctMertPart() {
		return dctMertPart;
	}

	public void setDctMertPart(String dctMertPart) {
		this.dctMertPart = dctMertPart;
	}

	public String getDctDesc() {
		return dctDesc;
	}

	public void setDctDesc(String dctDesc) {
		this.dctDesc = dctDesc;
	}

	public String getDctBankAcct() {
		return dctBankAcct;
	}

	public void setDctBankAcct(String dctBankAcct) {
		this.dctBankAcct = dctBankAcct;
	}

	public String getDctBankBrch() {
		return dctBankBrch;
	}

	public void setDctBankBrch(String dctBankBrch) {
		this.dctBankBrch = dctBankBrch;
	}

	public String getDctMertAcct() {
		return dctMertAcct;
	}

	public void setDctMertAcct(String dctMertAcct) {
		this.dctMertAcct = dctMertAcct;
	}

	public String getDctBankAcctName() {
		return dctBankAcctName;
	}

	public void setDctBankAcctName(String dctBankAcctName) {
		this.dctBankAcctName = dctBankAcctName;
	}

	public String getDctMertBrch() {
		return dctMertBrch;
	}

	public void setDctMertBrch(String dctMertBrch) {
		this.dctMertBrch = dctMertBrch;
	}

	public String getDctMertBrchName() {
		return dctMertBrchName;
	}

	public void setDctMertBrchName(String dctMertBrchName) {
		this.dctMertBrchName = dctMertBrchName;
	}

	public String getDctShareTp() {
		return dctShareTp;
	}

	public void setDctShareTp(String dctShareTp) {
		this.dctShareTp = dctShareTp;
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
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
