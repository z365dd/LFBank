package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

/**
 * 系统名称: 金融交易云<br>
 * 模板名称: 签约组件<br>
 * 类  名  称: CustSignDO<br>
 * 功能说明: 客户签约表数据库操作类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: duangm<br>
 * 开发时间: 2018年10月12日 上午11:50:21<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期              修改人员              修改说明<br>
 * ===========    ===========    =============================<br>
 * 2018-10-12      段国明                创建<br>
 */

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class CustSignDO {
	// 签约状态
	public static final String SIGN_STAT_YES = "00"; // 00-已签约
	public static final String SIGN_STAT_CAN = "10"; // 10-已解约

	// 主机状态
	public static final String HOST_STAT_NOT_NOTICE = "00"; // 00-不通知
	public static final String HOST_STAT_NOTICE = "12"; // 12-已通知

	// 第三方状态
	public static final String OTH_STAT_NOT_NOTICE = "00"; // 00-不通知
	public static final String OTH_STAT_NOTICE = "12"; // 12-已通知

	// 差错类型
	public static final String ERR_TP_INIT = "00"; // 00-初始
	public static final String ERR_TP_NORMAL = "01"; // 01-正常
	public static final String ERR_TP_ERROR_MORE = "11"; // 11-本行签约对方未签约
	public static final String ERR_TP_ERROR_LESS = "12"; // 12-本行未签约对方签约

	private static final String TABLE_NAME = "T_FSIGN_CUST_SIGN";

	private String signProtTpId;// 签约协议类型标识号
	private String signProtNo;// 签约协议号
	private String othCustNo;// 第三方客户号
	private String othEntrNo;// 第三方单位编号
	private String acct;// 账号
	private String curMainAcct;// 活期主账户--->核心客户号
	private String acctName;// 账户名称
	private String acctTp;// 账户类型
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String phoneNo;// 手机号码
	private String commAddr;// 。。。。三方地址
	private String emailAddr;// 电子邮件地址
	private String signCtrctNo;// 签约合同号
	private String protEfftDate;// 协议生效日期
	private String protEndDate;// 协议结束日期
	private String signStat;// 签约状态
	private String hostStat;// 核心状态
	private String othStat;// 第三方状态
	private String openGrpChnlNo;// 开通组渠道号
	private String errTp;// 差错类型
	private String signDate;// 签约日期
	private String signTime;// 签约时间
	private String signBrch;// 签约机构
	private String signTlrNo;// 签约柜员号
	private String signModDate;// 签约修改日期
	private String modSignTime;// 修改签约时间
	private String signModBrch;// 签约修改机构
	private String signModTlrNo;// 签约修改柜员号
	private String canclSignDate;// 撤销签约日期
	private String canclSignTime;// 解约时间
	private String canclSignBrch;// 撤销签约机构
	private String canclSignTlrNo;// 取消签约柜员号
	private String shortRmrk;// 短备注...三方客户名称
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	/*
	 * 初始化
	 */
	public CustSignDO() {

		signProtTpId = "";
		signProtNo = "";
		othCustNo = "";
		othEntrNo = "";
		acct = "";
		curMainAcct = "";
		acctName = "";
		acctTp = "";
		certTp = "";
		certNo = "";
		phoneNo = "";
		commAddr = "";
		emailAddr = "";
		signCtrctNo = "";
		protEfftDate = "";
		protEndDate = "";
		signStat = "";
		hostStat = "";
		othStat = "";
		openGrpChnlNo = "";
		errTp = "";
		signDate = "";
		signTime = "";
		signBrch = "";
		signTlrNo = "";
		signModDate = "";
		modSignTime = "";
		signModBrch = "";
		signModTlrNo = "";
		canclSignDate = "";
		canclSignTime = "";
		canclSignBrch = "";
		canclSignTlrNo = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public CustSignDO(int idx) {
		signProtTpId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_PROT_TP_ID");
		signProtNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_PROT_NO");
		othCustNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_CUST_NO");
		othEntrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_ENTR_NO");
		acct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT");
		curMainAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUR_MAIN_ACCT");
		acctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT_NAME");
		acctTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT_TP");
		certTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_TP");
		certNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_NO");
		phoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PHONE_NO");
		commAddr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].COMM_ADDR");
		emailAddr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].EMAIL_ADDR");
		signCtrctNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_CTRCT_NO");
		protEfftDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROT_EFFT_DATE");
		protEndDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROT_END_DATE");
		signStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_STAT");
		hostStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_STAT");
		othStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_STAT");
		openGrpChnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPEN_GRP_CHNL_NO");
		errTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_TP");
		signDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_DATE");
		signTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_TIME");
		signBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_BRCH");
		signTlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_TLR_NO");
		signModDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_MOD_DATE");
		modSignTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MOD_SIGN_TIME");
		signModBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_MOD_BRCH");
		signModTlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_MOD_TLR_NO");
		canclSignDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CANCL_SIGN_DATE");
		canclSignTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CANCL_SIGN_TIME");
		canclSignBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CANCL_SIGN_BRCH");
		canclSignTlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CANCL_SIGN_TLR_NO");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_PROT_TP_ID", CommUtil.trim(signProtTpId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_PROT_NO", CommUtil.trim(signProtNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_CUST_NO", CommUtil.trim(othCustNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_ENTR_NO", CommUtil.trim(othEntrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT", CommUtil.trim(acct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUR_MAIN_ACCT", CommUtil.trim(curMainAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT_NAME", CommUtil.trim(acctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT_TP", CommUtil.trim(acctTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_TP", CommUtil.trim(certTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_NO", CommUtil.trim(certNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PHONE_NO", CommUtil.trim(phoneNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].COMM_ADDR", CommUtil.trim(commAddr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].EMAIL_ADDR", CommUtil.trim(emailAddr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_CTRCT_NO", CommUtil.trim(signCtrctNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROT_EFFT_DATE", CommUtil.trim(protEfftDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROT_END_DATE", CommUtil.trim(protEndDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_STAT", CommUtil.trim(signStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_STAT", CommUtil.trim(hostStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_STAT", CommUtil.trim(othStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OPEN_GRP_CHNL_NO", CommUtil.trim(openGrpChnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_TP", CommUtil.trim(errTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_DATE", CommUtil.trim(signDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_TIME", CommUtil.trim(signTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_BRCH", CommUtil.trim(signBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_TLR_NO", CommUtil.trim(signTlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_MOD_DATE", CommUtil.trim(signModDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MOD_SIGN_TIME", CommUtil.trim(modSignTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_MOD_BRCH", CommUtil.trim(signModBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_MOD_TLR_NO", CommUtil.trim(signModTlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CANCL_SIGN_DATE", CommUtil.trim(canclSignDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CANCL_SIGN_TIME", CommUtil.trim(canclSignTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CANCL_SIGN_BRCH", CommUtil.trim(canclSignBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CANCL_SIGN_TLR_NO", CommUtil.trim(canclSignTlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
	}

	/*
	 * toString
	 */
	public String toString() {
		return "CustSignDO [signProtTpId=" + signProtTpId + ",signProtNo=" + signProtNo + ",othCustNo=" + othCustNo
				+ ",othEntrNo=" + othEntrNo + ",acct=" + acct + ",curMainAcct=" + curMainAcct + ",acctName=" + acctName
				+ ",acctTp=" + acctTp + ",certTp=" + certTp + ",certNo=" + certNo + ",phoneNo=" + phoneNo + ",commAddr="
				+ commAddr + ",emailAddr=" + emailAddr + ",signCtrctNo=" + signCtrctNo + ",protEfftDate=" + protEfftDate
				+ ",protEndDate=" + protEndDate + ",signStat=" + signStat + ",hostStat=" + hostStat + ",othStat="
				+ othStat + ",openGrpChnlNo=" + openGrpChnlNo + ",errTp=" + errTp + ",signDate=" + signDate
				+ ",signTime=" + signTime + ",signBrch=" + signBrch + ",signTlrNo=" + signTlrNo + ",signModDate="
				+ signModDate + ",modSignTime=" + modSignTime + ",signModBrch=" + signModBrch + ",signModTlrNo="
				+ signModTlrNo + ",canclSignDate=" + canclSignDate + ",canclSignTime=" + canclSignTime
				+ ",canclSignBrch=" + canclSignBrch + ",canclSignTlrNo=" + canclSignTlrNo + ",shortRmrk=" + shortRmrk
				+ ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
	}

	public String getSignProtTpId() {
		return signProtTpId;
	}

	public void setSignProtTpId(String signProtTpId) {
		this.signProtTpId = signProtTpId;
	}

	public String getSignProtNo() {
		return signProtNo;
	}

	public void setSignProtNo(String signProtNo) {
		this.signProtNo = signProtNo;
	}

	public String getOthCustNo() {
		return othCustNo;
	}

	public void setOthCustNo(String othCustNo) {
		this.othCustNo = othCustNo;
	}

	public String getOthEntrNo() {
		return othEntrNo;
	}

	public void setOthEntrNo(String othEntrNo) {
		this.othEntrNo = othEntrNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getCurMainAcct() {
		return curMainAcct;
	}

	public void setCurMainAcct(String curMainAcct) {
		this.curMainAcct = curMainAcct;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getAcctTp() {
		return acctTp;
	}

	public void setAcctTp(String acctTp) {
		this.acctTp = acctTp;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getCommAddr() {
		return commAddr;
	}

	public void setCommAddr(String commAddr) {
		this.commAddr = commAddr;
	}

	public String getEmailAddr() {
		return emailAddr;
	}

	public void setEmailAddr(String emailAddr) {
		this.emailAddr = emailAddr;
	}

	public String getSignCtrctNo() {
		return signCtrctNo;
	}

	public void setSignCtrctNo(String signCtrctNo) {
		this.signCtrctNo = signCtrctNo;
	}

	public String getProtEfftDate() {
		return protEfftDate;
	}

	public void setProtEfftDate(String protEfftDate) {
		this.protEfftDate = protEfftDate;
	}

	public String getProtEndDate() {
		return protEndDate;
	}

	public void setProtEndDate(String protEndDate) {
		this.protEndDate = protEndDate;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public String getHostStat() {
		return hostStat;
	}

	public void setHostStat(String hostStat) {
		this.hostStat = hostStat;
	}

	public String getOthStat() {
		return othStat;
	}

	public void setOthStat(String othStat) {
		this.othStat = othStat;
	}

	public String getOpenGrpChnlNo() {
		return openGrpChnlNo;
	}

	public void setOpenGrpChnlNo(String openGrpChnlNo) {
		this.openGrpChnlNo = openGrpChnlNo;
	}

	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public String getSignDate() {
		return signDate;
	}

	public void setSignDate(String signDate) {
		this.signDate = signDate;
	}

	public String getSignTime() {
		return signTime;
	}

	public void setSignTime(String signTime) {
		this.signTime = signTime;
	}

	public String getSignBrch() {
		return signBrch;
	}

	public void setSignBrch(String signBrch) {
		this.signBrch = signBrch;
	}

	public String getSignTlrNo() {
		return signTlrNo;
	}

	public void setSignTlrNo(String signTlrNo) {
		this.signTlrNo = signTlrNo;
	}

	public String getSignModDate() {
		return signModDate;
	}

	public void setSignModDate(String signModDate) {
		this.signModDate = signModDate;
	}

	public String getModSignTime() {
		return modSignTime;
	}

	public void setModSignTime(String modSignTime) {
		this.modSignTime = modSignTime;
	}

	public String getSignModBrch() {
		return signModBrch;
	}

	public void setSignModBrch(String signModBrch) {
		this.signModBrch = signModBrch;
	}

	public String getSignModTlrNo() {
		return signModTlrNo;
	}

	public void setSignModTlrNo(String signModTlrNo) {
		this.signModTlrNo = signModTlrNo;
	}

	public String getCanclSignDate() {
		return canclSignDate;
	}

	public void setCanclSignDate(String canclSignDate) {
		this.canclSignDate = canclSignDate;
	}

	public String getCanclSignTime() {
		return canclSignTime;
	}

	public void setCanclSignTime(String canclSignTime) {
		this.canclSignTime = canclSignTime;
	}

	public String getCanclSignBrch() {
		return canclSignBrch;
	}

	public void setCanclSignBrch(String canclSignBrch) {
		this.canclSignBrch = canclSignBrch;
	}

	public String getCanclSignTlrNo() {
		return canclSignTlrNo;
	}

	public void setCanclSignTlrNo(String canclSignTlrNo) {
		this.canclSignTlrNo = canclSignTlrNo;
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
