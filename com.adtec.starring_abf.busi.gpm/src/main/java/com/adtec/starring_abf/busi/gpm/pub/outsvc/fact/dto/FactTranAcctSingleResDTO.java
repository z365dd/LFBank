package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FactTranAcctSingleResDTO {
	
	private String hostDate;
	private String hostTime;
	private String hostSeq;
	private String msgClob;
	
	public FactTranAcctSingleResDTO(){
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO req = ElemUtil.getRootSDO(outElemName);
		CompSDO bodyReq = (CompSDO)req.getValue("FACTTRANACCTSINGLE_RES");
		hostDate = CommUtil.trim((String) bodyReq.getValue("HOST_DATE"));
		hostTime = CommUtil.trim((String) bodyReq.getValue("HOST_TIME"));
		hostSeq = CommUtil.trim((String) bodyReq.getValue("HOST_SEQ"));
		msgClob = CommUtil.trim((String) bodyReq.getValue("MSG_CLOB"));
	}
	
	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getHostDate() {
		return hostDate;
	}
	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}
	public String getHostTime() {
		return hostTime;
	}
	public void setHostTime(String hostTime) {
		this.hostTime = hostTime;
	}
	public String getHostSeq() {
		return hostSeq;
	}
	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

	@Override
	public String toString() {
		return "FactTranAcctSingleResDTO_1_00_001 [hostDate=" + hostDate + ", hostTime=" + hostTime + ", hostSeq="
				+ hostSeq + "]";
	}
	
}
