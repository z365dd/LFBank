package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;


public class GpmQryBookSingleReqDTO {
	private String respSeq;
	private String respDate;
	private String chnlNo;
	private String msgClob;
	public GpmQryBookSingleReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		respSeq = CommUtil.trim((String) req.getValue("RESP_SEQ"));
		chnlNo = CommUtil.trim((String) req.getValue("CHNL_NO"));
		respDate = CommUtil.trim((String) req.getValue("RESP_DATE"));
		msgClob = CommUtil.trim((String) req.getValue("MSG_CLOB"));
	}
	public String getRespDate() {
		return respDate;
	}

	public void setRespDate(String respDate) {
		this.respDate = respDate;
	}

	public String getRespSeq() {
		return respSeq;
	}

	public void setRespSeq(String respSeq) {
		this.respSeq = respSeq;
	}
	
	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}
	
	public String getmsgClob() {
		return msgClob;
	}

	public void setmsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	@Override
	public String toString() {
		return "GpmQryBookDtlReqDTO_1_00_001 [respSeq=" + respSeq + ", respDate=" + respDate + ", chnlNo=" + chnlNo
				+ ",msgClob="+ msgClob +"]";
	}
	
}
