package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmPayRecvAsynNoteReqDTO {
	
	 private	String	origTranSeq;
	 private	String	origTranDate;
	 private	String	payNo;
	 private	String	stat;
	 
		public GpmPayRecvAsynNoteReqDTO()
		{
			CompSDO req = ElemUtil.getInSdo();
			origTranSeq        = CommUtil.trim((String) req.getValue("ORIG_TRAN_SEQ"));
			if (StringTool.isNullOrEmpty(origTranSeq)) {
				throw new BaseException("80001004", "原交易流水为空");
			}
			origTranDate        = CommUtil.trim((String) req.getValue("ORIG_TRAN_DATE"));
			payNo        = CommUtil.trim((String) req.getValue("PAY_NO"));
			stat        = CommUtil.trim((String) req.getValue("STAT"));
			CLog.info(PubUtil.getLogFile(), "原交易流水[%s],原交易日期[%s]缴费号[%s]状态[%s]", ()->origTranSeq, ()->origTranDate, ()->payNo, ()->stat);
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
	public String getStat() {
		return stat;
	}
	public void setStat(String stat) {
		this.stat = stat;
	}
	
	@Override
	public String toString() {
		return "GpmPayRecvAsynNoteReqDTO_1_00_001 [origTranSeq=" + origTranSeq + ", origTranDate=" + origTranDate
				+ ", payNo=" + payNo + ", stat=" + stat + "]";
	}
}
