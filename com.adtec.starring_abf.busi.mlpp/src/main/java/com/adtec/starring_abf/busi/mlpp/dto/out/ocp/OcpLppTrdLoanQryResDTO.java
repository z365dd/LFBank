package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppTrdLoanQryResDTO {

	private String payNo;// 缴费号
	private String name;// 名称
	private String addr;// 地址
	private double amt;// 金额
	private double lateFeeAmt;// 滞纳金金额
	private double feeAmt;// 手续费金额
	private double totAmt;// 总金额
	private String msgClob;// 报文CLOB
	private double bal;
	private String payTime;

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPTRDLOANQRY_RES");

		payNo = (String) body.getValue("PAY_NO");
		name = (String) body.getValue("NAME");
		addr = (String) body.getValue("ADDR");
		if (body.getValue("AMT") != null) {
			amt = (double) body.getValue("AMT");
		}
		if (body.getValue("LATE_FEE_AMT") != null) {
			lateFeeAmt = (double) body.getValue("LATE_FEE_AMT");
		}
		if (body.getValue("FEE_AMT") != null) {
			feeAmt = (double) body.getValue("FEE_AMT");
		}
		if (body.getValue("TOT_AMT") != null) {
			totAmt = (double) body.getValue("TOT_AMT");
		}
		msgClob = (String) body.getValue("MSG_CLOB");
		if (body.getValue("BAL") != null) {
			bal = (double) body.getValue("BAL");
		}
		payTime = (String) body.getValue("PAY_TIME");

	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	public String getPayTime() {
		return payTime;
	}

	public void setPayTime(String payTime) {
		this.payTime = payTime;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public double getLateFeeAmt() {
		return lateFeeAmt;
	}

	public void setLateFeeAmt(double lateFeeAmt) {
		this.lateFeeAmt = lateFeeAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
