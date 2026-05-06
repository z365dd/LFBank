package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppPayOnlinePayResDTO {

	private String signStat;// 签约状态
	private String respSeq;// 响应流水
	private String respDate;// 响应日期
	private String respTime;// 响应时间
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String msgClob;// 报文CLOB
	private String addr;
	private String custName;
	private String payNo;
	private Double bal;
	private String busiNo;
	private String busiName;
	private double prctlAmt;
	private double dctAmt;
	private double redAmt;

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("SIGN_STAT", signStat);
		body.setValue("RESP_SEQ", respSeq);
		body.setValue("RESP_DATE", respDate);
		body.setValue("RESP_TIME", respTime);
		body.setValue("HOST_DATE", hostDate);
		body.setValue("HOST_SEQ", hostSeq);
		body.setValue("MSG_CLOB", msgClob);
		body.setValue("ADDR", addr);
		body.setValue("CUST_NAME", custName);
		body.setValue("BAL", bal);
		body.setValue("PAY_NO", payNo);
		body.setValue("BUSI_NO", busiNo);
		body.setValue("BUSI_NAME", busiName);
		body.setValue("DCT_AMT", dctAmt);
		body.setValue("PRCTL_AMT", prctlAmt);
		body.setValue("RED_AMT", redAmt);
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

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public Double getBal() {
		return bal;
	}

	public void setBal(Double bal) {
		this.bal = bal;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public String getRespSeq() {
		return respSeq;
	}

	public void setRespSeq(String respSeq) {
		this.respSeq = respSeq;
	}

	public String getRespDate() {
		return respDate;
	}

	public void setRespDate(String respDate) {
		this.respDate = respDate;
	}

	public String getRespTime() {
		return respTime;
	}

	public void setRespTime(String respTime) {
		this.respTime = respTime;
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

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public double getRedAmt() {
		return redAmt;
	}

	public void setRedAmt(double redAmt) {
		this.redAmt = redAmt;
	}
}
