package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FSignVerifBatRsltQryReqDTO {

	private String origReqSeq;// 原请求流水

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO svcLogicBody = ElemUtil.getRootSDO(inElemName);

		CompSDO body = (CompSDO) svcLogicBody.getValue("FSIGNVERIFBATRSLTQRY_REQ");

		body.setValue("ORIG_REQ_SEQ", origReqSeq);

	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

}
