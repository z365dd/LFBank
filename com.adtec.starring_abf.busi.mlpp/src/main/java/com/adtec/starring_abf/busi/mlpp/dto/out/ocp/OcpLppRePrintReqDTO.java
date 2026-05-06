package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppRePrintReqDTO {

	private String origReqSeq;// 原请求流水
	private String origReqDate;// 原请求日期
	private String payNo;

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPREPRINT_REQ");

		body.setValue("ORIG_REQ_SEQ", origReqSeq);
		body.setValue("ORIG_REQ_DATE", origReqDate);
		body.setValue("PAY_NO", payNo);

	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

}
