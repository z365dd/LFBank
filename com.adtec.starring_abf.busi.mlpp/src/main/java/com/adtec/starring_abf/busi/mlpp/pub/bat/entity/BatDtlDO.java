package com.adtec.starring_abf.busi.mlpp.pub.bat.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : RevcDtlDO
 * 功能说明: 批量代收明细模板表
 */
public class BatDtlDO {

	public static final String TABLE_NAME = "T_MLPP_BAT_DTL";
	public static final String STAT_INIT = "00"; // 初始
	public static final String STAT_SUCC = "10"; // 成功
	public static final String STAT_FAIL = "20"; // 失败
	public static final String STAT_FAIL_NOSIGN = "21"; // 失败,未签约

	private String platDate;
	private String batNo;// 批次号
	private long ser;// 序号
	private String stat;// 状态
	private String othSeq;// 第三方流水
	private String payAcct;// 付款账号
	private String payAcctName;// 付款账户名称
	private String payBank;// 付款行号
	private String payOpenBank;// 缴费开行号
	private String payAcctTp;// 付款账户类型
	private String payeeAcct;// 收款账号
	private String payeeAcctName;// 收款账户名称
	private String payeeBank;// 收款行号
	private String payeeOpenBank;// 收款开行号
	private String payeeAcctTp;// 收款账户类型
	private String protNo;// 协议书号
	private double tranAmt;// 交易金额
	private String custName;//
	private String addr;//
	private String custNo;// 核心客户号
	private String tranDesc;// 交易描述
	private String realPayAcct;// 实际付款账号
	private String realPayAcctName;// 真实付款账户名称
	private String realPayeeAcct;// 实际收款账号
	private String realPayeeAcctName;// 实际收款账号名称
	private double realAmt;// 真实金额
	private String sumCode;// 摘要代码
	private String sumDesc;// 摘要描述
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private double payAcctBal;// 付款账号余额
	private double payeeAcctBal;// 收款账号余额
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String msgClob;// 报文CLOB
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String busiNo;//业务编号
	private String busiName;//业务名称

	/*
	 * 初始化
	 */
	public BatDtlDO() {
		platDate = "";
		batNo = "";
		ser = 0;
		stat = "";
		othSeq = "";
		payAcct = "";
		payAcctName = "";
		payBank = "";
		payOpenBank = "";
		payAcctTp = "";
		payeeAcct = "";
		payeeAcctName = "";
		payeeBank = "";
		payeeOpenBank = "";
		payeeAcctTp = "";
		protNo = "";
		tranAmt = 0.00;
		custName = "";
		addr = "";
		custNo = "";
		addr = "";
		custNo = "";
		custNo = "";
		tranDesc = "";
		realPayAcct = "";
		realPayAcctName = "";
		realPayeeAcct = "";
		realPayeeAcctName = "";
		realAmt = 0.00;
		sumCode = "";
		sumDesc = "";
		hostDate = "";
		hostSeq = "";
		payAcctBal = 0.00;
		payeeAcctBal = 0.00;
		retCode = "";
		retMsg = "";
		msgClob = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		busiNo = "";
		busiName = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BatDtlDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		batNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BAT_NO");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SER")) {
			ser = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SER");
		}
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		othSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SEQ");
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME");
		payBank = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_BANK");
		payOpenBank = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_OPEN_BANK");
		payAcctTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT_TP");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		payeeAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME");
		payeeBank = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_BANK");
		payeeOpenBank = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_OPEN_BANK");
		payeeAcctTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_TP");
		protNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROT_NO");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT")) {
			tranAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT");
		}
		custName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NAME");
		addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
		custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
		tranDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_DESC");
		realPayAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REAL_PAY_ACCT");
		realPayAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REAL_PAY_ACCT_NAME");
		realPayeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REAL_PAYEE_ACCT");
		realPayeeAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REAL_PAYEE_ACCT_NAME");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].REAL_AMT")) {
			realAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].REAL_AMT");
		}
		sumCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_CODE");
		sumDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_DESC");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PAY_ACCT_BAL")) {
			payAcctBal = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PAY_ACCT_BAL");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_BAL")) {
			payeeAcctBal = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_BAL");
		}
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		msgClob = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MSG_CLOB");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
	}

	/*
	 * 从map构造实例
	 */
	public BatDtlDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		batNo = (String) map.get("BAT_NO");
		if (map.get("SER") != null) {
			ser = Long.parseLong(map.get("SER").toString());
		}
		stat = (String) map.get("STAT");
		othSeq = (String) map.get("OTH_SEQ");
		payAcct = (String) map.get("PAY_ACCT");
		payAcctName = (String) map.get("PAY_ACCT_NAME");
		payBank = (String) map.get("PAY_BANK");
		payOpenBank = (String) map.get("PAY_OPEN_BANK");
		payAcctTp = (String) map.get("PAY_ACCT_TP");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		payeeAcctName = (String) map.get("PAYEE_ACCT_NAME");
		payeeBank = (String) map.get("PAYEE_BANK");
		payeeOpenBank = (String) map.get("PAYEE_OPEN_BANK");
		payeeAcctTp = (String) map.get("PAYEE_ACCT_TP");
		protNo = (String) map.get("PROT_NO");
		if (map.get("TRAN_AMT") != null) {
			tranAmt = Double.parseDouble(map.get("TRAN_AMT").toString());
		}
		custName = (String) map.get("CUST_NAME");
		addr = (String) map.get("ADDR");
		custNo = (String) map.get("CUST_NO");
		tranDesc = (String) map.get("TRAN_DESC");
		realPayAcct = (String) map.get("REAL_PAY_ACCT");
		realPayAcctName = (String) map.get("REAL_PAY_ACCT_NAME");
		realPayeeAcct = (String) map.get("REAL_PAYEE_ACCT");
		realPayeeAcctName = (String) map.get("REAL_PAYEE_ACCT_NAME");
		if (map.get("REAL_AMT") != null) {
			realAmt = Double.parseDouble(map.get("REAL_AMT").toString());
		}
		sumCode = (String) map.get("SUM_CODE");
		sumDesc = (String) map.get("SUM_DESC");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		if (map.get("PAY_ACCT_BAL") != null) {
			payAcctBal = Double.parseDouble(map.get("PAY_ACCT_BAL").toString());
		}
		if (map.get("PAYEE_ACCT_BAL") != null) {
			payeeAcctBal = Double.parseDouble(map.get("PAYEE_ACCT_BAL").toString());
		}
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		msgClob = (String) map.get("MSG_CLOB");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_NO", CommUtil.trim(batNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SER", ser);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME", CommUtil.trim(payAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_BANK", CommUtil.trim(payBank));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_OPEN_BANK", CommUtil.trim(payOpenBank));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_TP", CommUtil.trim(payAcctTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME", CommUtil.trim(payeeAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_BANK", CommUtil.trim(payeeBank));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_OPEN_BANK", CommUtil.trim(payeeOpenBank));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_TP", CommUtil.trim(payeeAcctTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROT_NO", CommUtil.trim(protNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NAME", CommUtil.trim(custName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_DESC", CommUtil.trim(tranDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REAL_PAY_ACCT", CommUtil.trim(realPayAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REAL_PAY_ACCT_NAME", CommUtil.trim(realPayAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REAL_PAYEE_ACCT", CommUtil.trim(realPayeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REAL_PAYEE_ACCT_NAME", CommUtil.trim(realPayeeAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REAL_AMT", realAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_CODE", CommUtil.trim(sumCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_DESC", CommUtil.trim(sumDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_BAL", payAcctBal);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_BAL", payeeAcctBal);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MSG_CLOB", CommUtil.trim(msgClob));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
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

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public long getSer() {
		return ser;
	}

	public void setSer(long ser) {
		this.ser = ser;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getOthSeq() {
		return othSeq;
	}

	public void setOthSeq(String othSeq) {
		this.othSeq = othSeq;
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

	public String getPayBank() {
		return payBank;
	}

	public void setPayBank(String payBank) {
		this.payBank = payBank;
	}

	public String getPayOpenBank() {
		return payOpenBank;
	}

	public void setPayOpenBank(String payOpenBank) {
		this.payOpenBank = payOpenBank;
	}

	public String getPayAcctTp() {
		return payAcctTp;
	}

	public void setPayAcctTp(String payAcctTp) {
		this.payAcctTp = payAcctTp;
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

	public String getPayeeBank() {
		return payeeBank;
	}

	public void setPayeeBank(String payeeBank) {
		this.payeeBank = payeeBank;
	}

	public String getPayeeOpenBank() {
		return payeeOpenBank;
	}

	public void setPayeeOpenBank(String payeeOpenBank) {
		this.payeeOpenBank = payeeOpenBank;
	}

	public String getPayeeAcctTp() {
		return payeeAcctTp;
	}

	public void setPayeeAcctTp(String payeeAcctTp) {
		this.payeeAcctTp = payeeAcctTp;
	}

	public String getProtNo() {
		return protNo;
	}

	public void setProtNo(String protNo) {
		this.protNo = protNo;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getTranDesc() {
		return tranDesc;
	}

	public void setTranDesc(String tranDesc) {
		this.tranDesc = tranDesc;
	}

	public String getRealPayAcct() {
		return realPayAcct;
	}

	public void setRealPayAcct(String realPayAcct) {
		this.realPayAcct = realPayAcct;
	}

	public String getRealPayAcctName() {
		return realPayAcctName;
	}

	public void setRealPayAcctName(String realPayAcctName) {
		this.realPayAcctName = realPayAcctName;
	}

	public String getRealPayeeAcct() {
		return realPayeeAcct;
	}

	public void setRealPayeeAcct(String realPayeeAcct) {
		this.realPayeeAcct = realPayeeAcct;
	}

	public String getRealPayeeAcctName() {
		return realPayeeAcctName;
	}

	public void setRealPayeeAcctName(String realPayeeAcctName) {
		this.realPayeeAcctName = realPayeeAcctName;
	}

	public double getRealAmt() {
		return realAmt;
	}

	public void setRealAmt(double realAmt) {
		this.realAmt = realAmt;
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

	public double getPayAcctBal() {
		return payAcctBal;
	}

	public void setPayAcctBal(double payAcctBal) {
		this.payAcctBal = payAcctBal;
	}

	public double getPayeeAcctBal() {
		return payeeAcctBal;
	}

	public void setPayeeAcctBal(double payeeAcctBal) {
		this.payeeAcctBal = payeeAcctBal;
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

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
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

	@Override
	public String toString() {
		return "BatDtlDO [platDate=" + platDate + ", batNo=" + batNo + ", ser=" + ser + ", stat=" + stat + ", othSeq="
				+ othSeq + ", payAcct=" + payAcct + ", payAcctName=" + payAcctName + ", payBank=" + payBank
				+ ", payOpenBank=" + payOpenBank + ", payAcctTp=" + payAcctTp + ", payeeAcct=" + payeeAcct
				+ ", payeeAcctName=" + payeeAcctName + ", payeeBank=" + payeeBank + ", payeeOpenBank=" + payeeOpenBank
				+ ", payeeAcctTp=" + payeeAcctTp + ", protNo=" + protNo + ", tranAmt=" + tranAmt + ", custName="
				+ custName + ", addr=" + addr + ", custNo=" + custNo + ", tranDesc=" + tranDesc + ", realPayAcct="
				+ realPayAcct + ", realPayAcctName=" + realPayAcctName + ", realPayeeAcct=" + realPayeeAcct
				+ ", realPayeeAcctName=" + realPayeeAcctName + ", realAmt=" + realAmt + ", sumCode=" + sumCode
				+ ", sumDesc=" + sumDesc + ", hostDate=" + hostDate + ", hostSeq=" + hostSeq + ", payAcctBal="
				+ payAcctBal + ", payeeAcctBal=" + payeeAcctBal + ", retCode=" + retCode + ", retMsg=" + retMsg
				+ ", msgClob=" + msgClob + ", lastUptTime=" + lastUptTime + ", shortRmrk=" + shortRmrk + ", midRmrk="
				+ midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + ", busiNo=" + busiNo + ", busiName=" + busiName +"]";
	}
	
	
}
