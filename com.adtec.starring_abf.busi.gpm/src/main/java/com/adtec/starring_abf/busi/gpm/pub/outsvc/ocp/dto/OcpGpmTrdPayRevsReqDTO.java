package com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpGpmTrdPayRevsReqDTO {
	
	private String busiTp;
	private String origRespSeq;
	private String origRespDate;
	private String origReqSeq;
	private String origReqDate;
	private String payNo;
	private String acct;
	private double totAmt;
	private String sumDesc;
	private String ordNo;
	private String msgClob;
	
	public void toDataPool() {
		// 赋值请求报文
		DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        
        String inElemName = svcLogic.getInElemName()+"[0].OCPGPMTRDPAYREVS_REQ";
		
		ElemUtil.put(inElemName + "[0].BUSI_TP", this.getBusiTp());
		ElemUtil.put(inElemName + "[0].ORIG_RESP_DATE", this.getOrigRespDate());
		ElemUtil.put(inElemName + "[0].ORIG_RESP_SEQ", this.getOrigRespSeq());
		ElemUtil.put(inElemName + "[0].ORIG_REQ_DATE", this.getOrigReqDate());
		ElemUtil.put(inElemName + "[0].ORIG_REQ_SEQ", this.getOrigReqSeq());
		ElemUtil.put(inElemName + "[0].PAY_NO", this.getPayNo());
		ElemUtil.put(inElemName + "[0].ACCT", this.getAcct());
		ElemUtil.put(inElemName + "[0].TOT_AMT", this.getTotAmt());
		ElemUtil.put(inElemName + "[0].SUM_DESC", this.getSumDesc());
		ElemUtil.put(inElemName + "[0].ORD_NO", this.getOrdNo());
		ElemUtil.put(inElemName + "[0].MSG_CLOB", this.getMsgClob());
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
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

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getOrdNo() {
		return ordNo;
	}

	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}


}
