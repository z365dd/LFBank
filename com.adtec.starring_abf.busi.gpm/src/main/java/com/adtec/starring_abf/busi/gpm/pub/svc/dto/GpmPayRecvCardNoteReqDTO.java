package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmPayRecvCardNoteReqDTO {
    private	String	origTranSeq;
	private	String	origTranDate;
	private	String	stat;
	
	public GpmPayRecvCardNoteReqDTO()
	{
		CompSDO req = ElemUtil.getInSdo();
		origTranSeq        = CommUtil.trim((String) req.getValue("ORIG_TRAN_SEQ"));
		origTranDate        = CommUtil.trim((String) req.getValue("ORIG_TRAN_DATE"));
		stat        = CommUtil.trim((String) req.getValue("STAT"));
		CLog.info(PubUtil.getLogFile(), "原交易日期[%s]原交易流水[%s]状态[%s]", ()->origTranDate, ()->origTranSeq, ()->stat);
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
	public String getStat() {
		return stat;
	}
	public void setStat(String stat) {
		this.stat = stat;
	}
	
	@Override
	public String toString() {
		return "GpmPayRecvCardNoteReqDTO_1_00_001 [origTranSeq=" + origTranSeq + ", origTranDate=" + origTranDate
				+ ", stat=" + stat + "]";
	}
}
