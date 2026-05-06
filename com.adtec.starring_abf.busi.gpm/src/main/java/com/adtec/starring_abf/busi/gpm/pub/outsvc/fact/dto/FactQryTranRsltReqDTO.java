package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FactQryTranRsltReqDTO {
	
	private String origTranDate;
	private String origTranSeq;

	public void toDataPool() {
		
		// 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        
        ElemUtil.put(outElemName+"[0].ORIG_TRAN_DATE",this.getOrigTranDate());
        ElemUtil.put(outElemName+"[0].ORIG_TRAN_SEQ",this.getOrigTranSeq());
	}

	public String getOrigTranDate() {
		return origTranDate;
	}

	public void setOrigTranDate(String origTranDate) {
		this.origTranDate = origTranDate;
	}

	public String getOrigTranSeq() {
		return origTranSeq;
	}

	public void setOrigTranSeq(String origTranSeq) {
		this.origTranSeq = origTranSeq;
	}

	@Override
	public String toString() {
		return "FactQryTranRsltReqDTO_1_00_001 [origTranDate=" + origTranDate + ", origTranSeq=" + origTranSeq + "]";
	}
	
}
