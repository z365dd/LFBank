package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppBatRsltNoteResDTO {

	private String respSeq;// 响应流水

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPBATRSLTNOTE_RES");

		respSeq = (String) body.getValue("RESP_SEQ");

	}

	public String getRespSeq() {
		return respSeq;
	}

	public void setRespSeq(String respSeq) {
		this.respSeq = respSeq;
	}

}
