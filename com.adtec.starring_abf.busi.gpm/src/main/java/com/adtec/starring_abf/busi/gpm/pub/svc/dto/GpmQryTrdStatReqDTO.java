package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryTrdStatReqDTO {
	
	private String origTranSeq = "";
	private String origTranDate = "";
	
	public GpmQryTrdStatReqDTO(){
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
	  
		origTranSeq =  CommUtil.trim((String) req.getValue("ORIG_TRAN_SEQ"));
		origTranDate =  CommUtil.trim((String) req.getValue("ORIG_TRAN_DATE"));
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
	
}
