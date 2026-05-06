package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppPayQryTrdLoanResDTO {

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
	private String busiName;

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("PAY_NO", payNo);
		body.setValue("NAME", name);
		body.setValue("ADDR", addr);
		body.setValue("AMT", amt);
		body.setValue("LATE_FEE_AMT", lateFeeAmt);
		body.setValue("FEE_AMT", feeAmt);
		body.setValue("TOT_AMT", totAmt);
		body.setValue("MSG_CLOB", msgClob);
		body.setValue("BAL", bal);
		body.setValue("PAY_TIME", payTime);
		body.setValue("BUSI_NAME", busiName);
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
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
