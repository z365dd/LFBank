package com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class OcpGpmTrdPayResDTO {

	private String respSeq;
	private String respDate;
	private String respTime;
	private String msgClob;
		
    public OcpGpmTrdPayResDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO req = ElemUtil.getRootSDO(outElemName);
		CompSDO bodyReq = (CompSDO)req.getValue("OCPGPMTRDPAY_RES");
		respSeq = CommUtil.trim((String) bodyReq.getValue("RESP_SEQ"));
		respDate = CommUtil.trim((String) bodyReq.getValue("RESP_DATE"));
		respTime = CommUtil.trim((String) bodyReq.getValue("RESP_TIME"));
		msgClob = CommUtil.trim((String) bodyReq.getValue("MSG_CLOB"));
	
    }

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getRespSeq() {
		return respSeq;
	}
	public void setRespSeq(String respSeq) {
		this.respSeq = respSeq;
	}
	public String getRespDate() {
		return respDate;
	}
	public void setRespDate(String respDate) {
		this.respDate = respDate;
	}
	public String getRespTime() {
		return respTime;
	}
	public void setRespTime(String respTime) {
		this.respTime = respTime;
	}

}
