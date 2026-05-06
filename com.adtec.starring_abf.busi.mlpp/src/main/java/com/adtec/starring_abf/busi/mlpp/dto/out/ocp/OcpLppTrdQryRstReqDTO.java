package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppTrdQryRstReqDTO {

	private String tranTp;// 交易类型
	private String origRespSeq;// 原响应流水
	private String origRespDate;// 原响应日期
	private String origReqSeq;// 原请求流水
	private String origReqDate;// 原请求日期
	private String payNo;// 缴费号
	private String acct;// 账号
	private double totAmt;// 总金额
	private String revsDesc;// 冲正描述
	private String othSeq;// 第三方流水
	private String msgClob;// 报文CLOB

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPQRYRST_REQ");

//		body.setValue("TRAN_TP", tranTp);
//		body.setValue("ORIG_RESP_SEQ", origRespSeq);
//		body.setValue("ORIG_RESP_DATE", origRespDate);
		body.setValue("ORIG_REQ_SEQ", origReqSeq);
		body.setValue("ORIG_REQ_DATE", origReqDate);
//		body.setValue("PAY_NO", payNo);
//		body.setValue("ACCT", acct);
//		body.setValue("TOT_AMT", totAmt);
//		body.setValue("REVS_DESC", revsDesc);
//		body.setValue("OTH_SEQ", othSeq);
//		body.setValue("MSG_CLOB", msgClob);

	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getOrigRespSeq() {
		return origRespSeq;
	}

	public void setOrigRespSeq(String origRespSeq) {
		this.origRespSeq = origRespSeq;
	}

	public String getOrigRespDate() {
		return origRespDate;
	}

	public void setOrigRespDate(String origRespDate) {
		this.origRespDate = origRespDate;
	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getRevsDesc() {
		return revsDesc;
	}

	public void setRevsDesc(String revsDesc) {
		this.revsDesc = revsDesc;
	}

	public String getOthSeq() {
		return othSeq;
	}

	public void setOthSeq(String othSeq) {
		this.othSeq = othSeq;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
