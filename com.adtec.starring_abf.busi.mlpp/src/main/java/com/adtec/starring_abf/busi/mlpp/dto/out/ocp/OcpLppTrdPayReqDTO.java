package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppTrdPayReqDTO {

	private String tranTp;// 交易类型
	private String payTp;// 支付类型
	private String payNo;// 缴费号
	private String month;// 月
	private String acct;// 账号
	private String acctName;// 账户名称
	private double amt;// 金额
	private double feeAmt;// 手续费金额
	private double lateFeeAmt;// 滞纳金金额
	private double totAmt;// 总金额
	private String curr;// 币种
	private String msgClob;// 报文CLOB

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPTRDPAY_REQ");

		body.setValue("TRAN_TP", tranTp);
		body.setValue("PAY_TP", payTp);
		body.setValue("PAY_NO", payNo);
		body.setValue("MONTH", month);
		body.setValue("ACCT", acct);
		body.setValue("ACCT_NAME", acctName);
		body.setValue("AMT", amt);
		body.setValue("FEE_AMT", feeAmt);
		body.setValue("LATE_FEE_AMT", lateFeeAmt);
		body.setValue("TOT_AMT", totAmt);
		body.setValue("CURR", curr);
		body.setValue("MSG_CLOB", msgClob);

	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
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

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getLateFeeAmt() {
		return lateFeeAmt;
	}

	public void setLateFeeAmt(double lateFeeAmt) {
		this.lateFeeAmt = lateFeeAmt;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getCurr() {
		return curr;
	}

	public void setCurr(String curr) {
		this.curr = curr;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
