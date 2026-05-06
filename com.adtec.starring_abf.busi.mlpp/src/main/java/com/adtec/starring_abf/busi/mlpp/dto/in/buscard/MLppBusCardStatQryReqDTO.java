package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardStatQryReqDTO {

	private String origReqDate;// 原请求日期
	private String origReqSeq;// 原请求流水

	public MLppBusCardStatQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		origReqDate = CommUtil.trim((String) body.getValue("ORIG_REQ_DATE"));
		if (StringTool.isNullOrEmpty(origReqDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空");
		}
		origReqSeq = CommUtil.trim((String) body.getValue("ORIG_REQ_SEQ"));
		if (StringTool.isNullOrEmpty(origReqSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水不能为空");
		}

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

}
