package com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpGpmTrdWriteBackReqDTO {

	private String origPlatSeq;
	private String origPlatDate;
	private String stat;
	private String payNo;
	private String msgClob;

	public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        
		String inElemName = svcLogic.getInElemName() + "[0].OCPGPMTRDWRITEBACK_REQ";

		ElemUtil.put(inElemName + "[0].ORIG_PLAT_SEQ", this.getOrigPlatSeq());
		ElemUtil.put(inElemName + "[0].ORIG_PLAT_DATE", this.getOrigPlatDate());
		ElemUtil.put(inElemName + "[0].STAT", this.getStat());
		ElemUtil.put(inElemName + "[0].PAY_NO", this.getPayNo());
		ElemUtil.put(inElemName + "[0].MSG_CLOB", this.getMsgClob());
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getOrigPlatSeq() {
		return origPlatSeq;
	}

	public void setOrigPlatSeq(String origPlatSeq) {
		this.origPlatSeq = origPlatSeq;
	}

	public String getOrigPlatDate() {
		return origPlatDate;
	}

	public void setOrigPlatDate(String origPlatDate) {
		this.origPlatDate = origPlatDate;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}
}
