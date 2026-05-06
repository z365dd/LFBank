package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FSignVerifBatSubmitResDTO {

	public void toDto() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO svcLogicBody = ElemUtil.getRootSDO(outElemName);

		CompSDO body = (CompSDO) svcLogicBody.getValue("FSIGNVERIFBATSUBMIT_RES");

	}

}
