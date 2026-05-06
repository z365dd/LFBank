package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryDelBookReqDTO {
	
	private String origTranDate;
	private String origTranSeq;
	private double totAmt;
	
	public GpmQryDelBookReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		origTranDate= CommUtil.trim((String) req.getValue("ORIG_TRAN_DATE"));
		origTranSeq= CommUtil.trim((String) req.getValue("ORIG_TRAN_SEQ"));
		totAmt= (double) req.getValue("TOT_AMT");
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

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	@Override
	public String toString() {
		return "GpmQryDelBookReqDTO_1_00_001 [origTranDate=" + origTranDate + ", origTranSeq=" + origTranSeq
				+ ", totAmt=" + totAmt + "]";
	}
}
