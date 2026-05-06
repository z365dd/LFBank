package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmPayRefundReqDTO {
	
	  private	String	origTranSeq;
	  private	String	origTranDate;
	  private	String	payNo;
	  private	double	totAmt;
	  private	String	reqOrdNo;
	  
	public GpmPayRefundReqDTO()
	{
		CompSDO req = ElemUtil.getInSdo();
	    origTranSeq        = CommUtil.trim((String) req.getValue("ORIG_TRAN_SEQ"));
		if (StringTool.isNullOrEmpty(origTranSeq)) {
			throw new BaseException("80001004", "原流水号为空");
		}
		origTranDate        = CommUtil.trim((String) req.getValue("ORIG_TRAN_DATE"));
		if (StringTool.isNullOrEmpty(origTranDate)) {
			throw new BaseException("80001004", "原交易日期为空");
		}
	    payNo        = CommUtil.trim((String) req.getValue("PAY_NO"));
		totAmt        = (double) req.getValue("TOT_AMT");
		reqOrdNo        = CommUtil.trim((String) req.getValue("REQ_ORD_NO"));
		CLog.info(PubUtil.getLogFile(), "原交易日期[%s]原交易流水[%s]缴费号[%s]退款金额[%s]订单号[%s]", 
				()->origTranDate, ()->origTranSeq, ()->payNo, ()->(totAmt+""), ()->reqOrdNo);
	}
		
	public String getOrigTranSeq() {
		return origTranSeq;
	}
	public void setOrigTranSeq(String origTranSeq) {
		this.origTranSeq = origTranSeq;
	}
	public String getOrigTranDate() {
		return origTranDate;
	}
	public void setOrigTranDate(String origTranDate) {
		this.origTranDate = origTranDate;
	}
	public String getPayNo() {
		return payNo;
	}
	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}
	public double getTotAmt() {
		return totAmt;
	}
	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}
	public String getReqOrdNo() {
		return reqOrdNo;
	}
	public void setReqOrdNo(String reqOrdNo) {
		this.reqOrdNo = reqOrdNo;
	}

	@Override
	public String toString() {
		return "GpmPayRefundReqDTO_1_00_001 [origTranSeq=" + origTranSeq + ", origTranDate=" + origTranDate + ", payNo="
				+ payNo + ", totAmt=" + totAmt + ", reqOrdNo=" + reqOrdNo + "]";
	}
}
