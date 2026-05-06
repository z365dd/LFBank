package com.adtec.starring_abf.busi.mlpp.pub.buscard.entity;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : JrnlDO
 * 功能说明: 公交卡交易流水表
 */
public class BusCardJrnlDO {

	public static final String TABLE_NAME = "T_BUSCARD_JRNL";
	public static final String STAT_INIT = "00";
	public static final String STAT_SUCC = "01";
	public static final String STAT_FAIL = "02";
	public static final String STAT_TIMEOUT = "03";
	public static final String STAT_REVS = "04";
	public static final String TRAN_TP_ACTIVE = "01";
	public static final String TRAN_TP_CHARGE = "02";
	public static final String TRAN_TP_RTN = "03";
	public static final String CONFM_NO = "00";
	public static final String CONFM_SUCC_YES = "10";
	public static final String CONFM_SUCC_NO = "20";
	public static final String FLG_SUCC = "Y";
	public static final String FLG_FAIL = "N";

	public static final String CLR_YES = "Y";
	public static final String CLR_NO = "N";

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String appId;// 应用标识号
	private String tranTp;// 交易类型
	private String chnlNo;// 渠道号
	private String reqDate;// 请求日期
	private String reqSeq;// 请求流水
	private String reqTime;// 请求时间
	private String tranStat;// 交易状态
	private double tranAmt;// 交易金额
	private String confmStat;// 确认状态
	private String payAcct;// 付款账号
	private String payAcctName;// 付款账户名称
	private String payeeAcct;// 收款账号
	private String payeeAcctName;// 收款账户名称
	private String othSys;// 第三方系统
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String reqHostDate;// 请求主机日期
	private String reqHostSeq;// 请求主机流水
	private String hostStat;// 核心状态
	private String othDate;// 第三方日期
	private String othSeq;// 第三方流水
	private String othStat;// 第三方状态
	private String origReqDate;// 原请求日期
	private String origReqSeq;// 原请求流水
	private String confmDate;// 确认日期
	private String confmSeq;// 确认流水
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String certNo;// 证件号码
	private String certTp;// 证件类型
	private String phoneNo;// 手机号码
	private String custNo;// 手机号码
	private String sumCode;// 摘要代码
	private String sumDesc;// 摘要描述
	private String busiKd;// 业务种类

	private String brch;// 机构
	private String tlrNo;// 柜员号
	private String termNo;// 终端号
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String chkStat;// 对账状态
	private String clrStat;// 对账状态
	private String lockStat;// 锁定状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注

	/*
	 * 初始化
	 */
	public BusCardJrnlDO() {

		platDate = "";
		platSeq = "";
		appId = "";
		tranTp = "";
		chnlNo = "";
		reqDate = "";
		reqSeq = "";
		reqTime = "";
		tranStat = "";
		tranAmt = 0.00;
		confmStat = "";
		payAcct = "";
		payAcctName = "";
		payeeAcct = "";
		payeeAcctName = "";
		othSys = "";
		busiNo = "";
		busiName = "";
		reqHostDate = "";
		reqHostSeq = "";
		hostStat = "";
		othDate = "";
		othSeq = "";
		othStat = "";
		origReqDate = "";
		origReqSeq = "";
		confmDate = "";
		confmSeq = "";
		hostDate = "";
		hostSeq = "";
		certNo = "";
		certTp = "";
		phoneNo = "";
		brch = "";
		tlrNo = "";
		termNo = "";
		retCode = "";
		retMsg = "";
		chkStat = "";
		clrStat = "";
		lockStat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		busiKd = "";
		sumCode = "";
		sumDesc = "";
		custNo = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BusCardJrnlDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		appId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].APP_ID");
		tranTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_TP");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		reqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
		reqTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_TIME");
		tranStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT")) {
			tranAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT");
		}
		confmStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CONFM_STAT");
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		payeeAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME");
		othSys = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SYS");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		reqHostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE");
		reqHostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ");
		hostStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_STAT");
		othDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_DATE");
		othSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SEQ");
		othStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_STAT");
		origReqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORIG_REQ_DATE");
		origReqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORIG_REQ_SEQ");
		confmDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CONFM_DATE");
		confmSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CONFM_SEQ");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		certNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_NO");
		certTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_TP");
		phoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PHONE_NO");
		custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
		sumCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_CODE");
		sumDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_DESC");
		busiKd = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_KD");

		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
		tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
		termNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TERM_NO");
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		clrStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_STAT");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
	}

	/*
	 * 从map构造实例
	 */
	public BusCardJrnlDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		appId = (String) map.get("APP_ID");
		tranTp = (String) map.get("TRAN_TP");
		chnlNo = (String) map.get("CHNL_NO");
		reqDate = (String) map.get("REQ_DATE");
		reqSeq = (String) map.get("REQ_SEQ");
		reqTime = (String) map.get("REQ_TIME");
		tranStat = (String) map.get("TRAN_STAT");
		if (map.get("TRAN_AMT") != null) {
			tranAmt = Double.parseDouble(map.get("TRAN_AMT").toString());
		}
		confmStat = (String) map.get("CONFM_STAT");
		payAcct = (String) map.get("PAY_ACCT");
		payAcctName = (String) map.get("PAY_ACCT_NAME");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		payeeAcctName = (String) map.get("PAYEE_ACCT_NAME");
		othSys = (String) map.get("OTH_SYS");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		reqHostDate = (String) map.get("REQ_HOST_DATE");
		reqHostSeq = (String) map.get("REQ_HOST_SEQ");
		hostStat = (String) map.get("HOST_STAT");
		othDate = (String) map.get("OTH_DATE");
		othSeq = (String) map.get("OTH_SEQ");
		othStat = (String) map.get("OTH_STAT");
		origReqDate = (String) map.get("ORIG_REQ_DATE");
		origReqSeq = (String) map.get("ORIG_REQ_SEQ");
		confmDate = (String) map.get("CONFM_DATE");
		confmSeq = (String) map.get("CONFM_SEQ");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		certNo = (String) map.get("CERT_NO");
		certTp = (String) map.get("CERT_TP");
		phoneNo = (String) map.get("PHONE_NO");
		custNo = (String) map.get("CUST_NO");
		sumCode = (String) map.get("SUM_CODE");
		sumDesc = (String) map.get("SUM_DESC");
		busiKd = (String) map.get("BUSI_KD");
		brch = (String) map.get("BRCH");
		tlrNo = (String) map.get("TLR_NO");
		termNo = (String) map.get("TERM_NO");
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		chkStat = (String) map.get("CHK_STAT");
		clrStat = (String) map.get("CLR_STAT");
		lockStat = (String) map.get("LOCK_STAT");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].APP_ID", CommUtil.trim(appId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_TP", CommUtil.trim(tranTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_TIME", CommUtil.trim(reqTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_STAT", CommUtil.trim(tranStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CONFM_STAT", CommUtil.trim(confmStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME", CommUtil.trim(payAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME", CommUtil.trim(payeeAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SYS", CommUtil.trim(othSys));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE", CommUtil.trim(reqHostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ", CommUtil.trim(reqHostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_STAT", CommUtil.trim(hostStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_DATE", CommUtil.trim(othDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_STAT", CommUtil.trim(othStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ORIG_REQ_DATE", CommUtil.trim(origReqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ORIG_REQ_SEQ", CommUtil.trim(origReqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CONFM_DATE", CommUtil.trim(confmDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CONFM_SEQ", CommUtil.trim(confmSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_NO", CommUtil.trim(certNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_TP", CommUtil.trim(certTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PHONE_NO", CommUtil.trim(phoneNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_CODE", CommUtil.trim(sumCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_DESC", CommUtil.trim(sumDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_KD", CommUtil.trim(busiKd));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TERM_NO", CommUtil.trim(termNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_STAT", CommUtil.trim(clrStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
	}

	public String getClrStat() {
		return clrStat;
	}

	public void setClrStat(String clrStat) {
		this.clrStat = clrStat;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getSumCode() {
		return sumCode;
	}

	public void setSumCode(String sumCode) {
		this.sumCode = sumCode;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getBusiKd() {
		return busiKd;
	}

	public void setBusiKd(String busiKd) {
		this.busiKd = busiKd;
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

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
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

	public String getReqTime() {
		return reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}

	public String getTranStat() {
		return tranStat;
	}

	public void setTranStat(String tranStat) {
		this.tranStat = tranStat;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getConfmStat() {
		return confmStat;
	}

	public void setConfmStat(String confmStat) {
		this.confmStat = confmStat;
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

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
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

	public String getReqHostDate() {
		return reqHostDate;
	}

	public void setReqHostDate(String reqHostDate) {
		this.reqHostDate = reqHostDate;
	}

	public String getReqHostSeq() {
		return reqHostSeq;
	}

	public void setReqHostSeq(String reqHostSeq) {
		this.reqHostSeq = reqHostSeq;
	}

	public String getHostStat() {
		return hostStat;
	}

	public void setHostStat(String hostStat) {
		this.hostStat = hostStat;
	}

	public String getOthDate() {
		return othDate;
	}

	public void setOthDate(String othDate) {
		this.othDate = othDate;
	}

	public String getOthSeq() {
		return othSeq;
	}

	public void setOthSeq(String othSeq) {
		this.othSeq = othSeq;
	}

	public String getOthStat() {
		return othStat;
	}

	public void setOthStat(String othStat) {
		this.othStat = othStat;
	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getConfmDate() {
		return confmDate;
	}

	public void setConfmDate(String confmDate) {
		this.confmDate = confmDate;
	}

	public String getConfmSeq() {
		return confmSeq;
	}

	public void setConfmSeq(String confmSeq) {
		this.confmSeq = confmSeq;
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

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getTermNo() {
		return termNo;
	}

	public void setTermNo(String termNo) {
		this.termNo = termNo;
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

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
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
}
