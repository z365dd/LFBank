package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ClrlDtlDO
 * 功能说明: 清算明细表
 */
public class ClrDtlDO {

	private static final String TABLE_NAME = "T_MLPP_CLR_DTL";
	public static final String STAT_INIT = "00";
	public static final String STAT_SUCC = "01";
	public static final String STAT_FAIL = "02";
	public static final String STAT_TIMEOUT = "03";

	public static final String CLR_BANK_DCT = "1"; // 银行优惠清算
	public static final String CLR_MERT = "2"; // 商户清算
	public static final String CLR_POS = "3"; // pos清算
	public static final String CLR_RTN = "4"; // 退费

	public static final String RULE_ALL = "0"; // 0-全部清算
	public static final String RULE_NO_FEE_CHNL = "1"; // 1-无手续费渠道交易
	public static final String RULE_FEE_CHNL = "2"; // 2-有手续费渠道清算
	public static final String RULE_CHNL = "3"; // 3-按渠道清算

	private String clrDate;// 清算日期
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String tranTp;// 交易类型
	private String ruleTp;// 规则类型
	private String ruleName;// 规则名称
	private long ser;// 序号
	private String chnlNo;// 渠道号
	private String reqDate;// 请求日期
	private String reqSeq;// 请求流水
	private double tranAmt;// 交易金额
	private String payAcct;// 付款账号
	private String payAcctName;// 付款账户名称
	private String payeeAcct;// 收款账号
	private String payeeAcctName;// 收款账户名称
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String stat;// 状态
	private long totNum;// 总数量
	private double totAmt;// 总金额
	private double clrAmt;// 清算金额
	private double feeAmt;// 手续费金额
	private double prctlAmt;// 实际金额
	private double dctAmt;// 优惠金额
	private double dctBankAmt;// 本行承担金额
	private double dctMertAmt;// 商户补贴金额
	private double batAmt;//批量金额
	private String dctBankAcct;// 机构承担核销账号
	private String dctBankAcctName;// 银行内部账号名称
	private String lockStat;// 锁定状态
	private long procNum;// 处理数量
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String regTime;// 登记时间
	private String lastUptTime;// 修改时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private double rfndAmt;// 退款金额
	private long rfndNum;// 退款数量
	private double othAmt;// 其他交易金额
	private long othNum;// 其他交易笔数
	private double mualAmt;// 其他交易笔数
	private long mualNum;// 其他交易笔数

	/*
	 * 初始化
	 */
	public ClrDtlDO() {

		clrDate = "";
		busiNo = "";
		busiName = "";
		tranTp = "";
		ruleTp = "";
		ruleName = "";
		ser = 0;
		chnlNo = "";
		reqDate = "";
		reqSeq = "";
		tranAmt = 0.00;
		payAcct = "";
		payAcctName = "";
		payeeAcct = "";
		payeeAcctName = "";
		hostDate = "";
		hostSeq = "";
		stat = "";
		totNum = 0;
		totAmt = 0.00;
		clrAmt = 0.00;
		feeAmt = 0.00;
		prctlAmt = 0.00;
		dctAmt = 0.00;
		batAmt = 0.00;
		dctBankAmt = 0.00;
		dctMertAmt = 0.00;
		dctBankAcct = "";
		dctBankAcctName = "";
		lockStat = "";
		procNum = 0;
		retCode = "";
		retMsg = "";
		regTime = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		rfndAmt = 0.00;
		rfndNum = 0;
		othAmt = 0.00;
		othNum = 0;
		mualAmt = 0.00;
		mualNum = 0;
	}

	/*
	 * 从数据对象构造实例
	 */
	public ClrDtlDO(int idx) {
		clrDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_DATE");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		tranTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_TP");
		ruleTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RULE_TP");
		ruleName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RULE_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SER")) {
			ser = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SER");
		}
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		reqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT")) {
			tranAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT");
		}
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		payeeAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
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
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT")) {
			dctBankAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT")) {
			dctMertAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].BAT_AMT")) {
			batAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].BAT_AMT");
		}
		dctBankAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT");
		dctBankAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT_NAME");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		regTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_TIME");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT")) {
			rfndAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_NUM")) {
			rfndNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].OTH_AMT")) {
			othAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].OTH_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].OTH_NUM")) {
			othNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].OTH_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].MUAL_AMT")) {
			mualAmt = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].MUAL_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].MUAL_NUM")) {
			mualNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].MUAL_NUM");
		}
	}

	/*
	 * 从map构造实例
	 */
	public ClrDtlDO(Map<String, Object> map) {
		clrDate = (String) map.get("CLR_DATE");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		tranTp = (String) map.get("TRAN_TP");
		ruleTp = (String) map.get("RULE_TP");
		ruleName = (String) map.get("RULE_NAME");
		if (map.get("SER") != null) {
			ser = Long.parseLong(map.get("SER").toString());
		}
		chnlNo = (String) map.get("CHNL_NO");
		reqDate = (String) map.get("REQ_DATE");
		reqSeq = (String) map.get("REQ_SEQ");
		if (map.get("TRAN_AMT") != null) {
			tranAmt = Double.parseDouble(map.get("TRAN_AMT").toString());
		}
		payAcct = (String) map.get("PAY_ACCT");
		payAcctName = (String) map.get("PAY_ACCT_NAME");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		payeeAcctName = (String) map.get("PAYEE_ACCT_NAME");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		stat = (String) map.get("STAT");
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
		if (map.get("DCT_BANK_AMT") != null) {
			dctBankAmt = Double.parseDouble(map.get("DCT_BANK_AMT").toString());
		}
		if (map.get("DCT_MERT_AMT") != null) {
			dctMertAmt = Double.parseDouble(map.get("DCT_MERT_AMT").toString());
		}
		if (map.get("BAT_AMT") != null) {
			batAmt = Double.parseDouble(map.get("BAT_AMT").toString());
		}
		dctBankAcct = (String) map.get("DCT_BANK_ACCT");
		dctBankAcctName = (String) map.get("DCT_BANK_ACCT_NAME");
		lockStat = (String) map.get("LOCK_STAT");
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		regTime = (String) map.get("REG_TIME");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		if (map.get("RFND_AMT") != null) {
			rfndAmt = Double.parseDouble(map.get("RFND_AMT").toString());
		}
		if (map.get("RFND_NUM") != null) {
			rfndNum = Long.parseLong(map.get("RFND_NUM").toString());
		}
		if (map.get("OTH_AMT") != null) {
			othAmt = Double.parseDouble(map.get("OTH_AMT").toString());
		}
		if (map.get("OTH_NUM") != null) {
			othNum = Long.parseLong(map.get("OTH_NUM").toString());
		}
		if (map.get("MUAL_AMT") != null) {
			mualAmt = Double.parseDouble(map.get("MUAL_AMT").toString());
		}
		if (map.get("MUAL_NUM") != null) {
			mualNum = Long.parseLong(map.get("MUAL_NUM").toString());
		}
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_TP", CommUtil.trim(tranTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RULE_TP", CommUtil.trim(ruleTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RULE_NAME", CommUtil.trim(ruleName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SER", ser);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME", CommUtil.trim(payAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME", CommUtil.trim(payeeAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_NUM", totNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_AMT", clrAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRCTL_AMT", prctlAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT", dctBankAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT", dctMertAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_AMT", batAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT", CommUtil.trim(dctBankAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_ACCT_NAME", CommUtil.trim(dctBankAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_TIME", CommUtil.trim(regTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", CommUtil.trim(lastUptTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_AMT", rfndAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_NUM", rfndNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_AMT", othAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_NUM", othNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MUAL_AMT", mualAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MUAL_NUM", mualNum);
	}

	public double getOthAmt() {
		return othAmt;
	}

	public void setOthAmt(double othAmt) {
		this.othAmt = othAmt;
	}
	public long getOthNum() {
		return othNum;
	}

	public void setOthNum(long othNum) {
		this.othNum = othNum;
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

	public double getBatAmt() {
		return batAmt;
	}

	public void setBatAmt(double batAmt) {
		this.batAmt = batAmt;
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

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getRuleTp() {
		return ruleTp;
	}

	public void setRuleTp(String ruleTp) {
		this.ruleTp = ruleTp;
	}

	public String getRuleName() {
		return ruleName;
	}

	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}

	public long getSer() {
		return ser;
	}

	public void setSer(long ser) {
		this.ser = ser;
	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqSeq() {
		return reqSeq;
	}

	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getPayAcct() {
		return payAcct;
	}

	public void setPayAcct(String payAcct) {
		this.payAcct = payAcct;
	}

	public String getPayAcctName() {
		return payAcctName;
	}

	public void setPayAcctName(String payAcctName) {
		this.payAcctName = payAcctName;
	}

	public String getPayeeAcct() {
		return payeeAcct;
	}

	public void setPayeeAcct(String payeeAcct) {
		this.payeeAcct = payeeAcct;
	}

	public String getPayeeAcctName() {
		return payeeAcctName;
	}

	public void setPayeeAcctName(String payeeAcctName) {
		this.payeeAcctName = payeeAcctName;
	}

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getHostSeq() {
		return hostSeq;
	}

	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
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

	public String getDctBankAcct() {
		return dctBankAcct;
	}

	public void setDctBankAcct(String dctBankAcct) {
		this.dctBankAcct = dctBankAcct;
	}

	public String getDctBankAcctName() {
		return dctBankAcctName;
	}

	public void setDctBankAcctName(String dctBankAcctName) {
		this.dctBankAcctName = dctBankAcctName;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
	}

	public long getProcNum() {
		return procNum;
	}

	public void setProcNum(long procNum) {
		this.procNum = procNum;
	}

	public String getRetCode() {
		return retCode;
	}

	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}

	public String getRetMsg() {
		return retMsg;
	}

	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}

	public String getRegTime() {
		return regTime;
	}

	public void setRegTime(String regTime) {
		this.regTime = regTime;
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

	public double getMualAmt() {
		return mualAmt;
	}

	public void setMualAmt(double mualAmt) {
		this.mualAmt = mualAmt;
	}

	public long getMualNum() {
		return mualNum;
	}

	public void setMualNum(long mualNum) {
		this.mualNum = mualNum;
	}
}
