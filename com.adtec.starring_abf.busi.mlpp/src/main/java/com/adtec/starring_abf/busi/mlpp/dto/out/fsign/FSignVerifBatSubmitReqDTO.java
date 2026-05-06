package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FSignVerifBatSubmitReqDTO {

	private String signProtTpId;// 签约协议类型标识号
	private String reqFileSetSeq;// 请求文件集流水

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO svcLogicBody = ElemUtil.getRootSDO(inElemName);

		CompSDO body = (CompSDO) svcLogicBody.getValue("FSIGNVERIFBATSUBMIT_REQ");

		body.setValue("SIGN_PROT_TP_ID", signProtTpId);
		body.setValue("REQ_FILE_SET_SEQ", reqFileSetSeq);

	}

	public String getSignProtTpId() {
		return signProtTpId;
	}

	public void setSignProtTpId(String signProtTpId) {
		this.signProtTpId = signProtTpId;
	}

	public String getReqFileSetSeq() {
		return reqFileSetSeq;
	}

	public void setReqFileSetSeq(String reqFileSetSeq) {
		this.reqFileSetSeq = reqFileSetSeq;
	}

}
