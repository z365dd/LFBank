package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppPrtDtlReqDTO {

	private String payNo;
	private String origReqDate;
	private String origReqSeq;
	private String acct;

	public MLppPrtDtlReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		origReqSeq = CommUtil.trim((String) body.getValue("ORIG_REQ_SEQ"));
		if (StringTool.isNullOrEmpty(origReqSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水不能为空");
		}
		origReqDate = CommUtil.trim((String) body.getValue("ORIG_REQ_DATE"));
		if (StringTool.isNullOrEmpty(origReqDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空");
		}
		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		if (StringTool.isNullOrEmpty(payNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号不能为空");
		}
		
		acct = CommUtil.trim((String) body.getValue("ACCT"));


	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

}
