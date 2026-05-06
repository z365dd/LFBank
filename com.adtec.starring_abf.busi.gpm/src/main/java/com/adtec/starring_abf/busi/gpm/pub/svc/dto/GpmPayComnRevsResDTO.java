package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmPayComnRevsResDTO {
	private String hostTime;
	private String hostSeq;
	private String hostDate;
	private String msgClob;
		
    public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
		ElemUtil.put(outElemName + "[0].HOST_TIME", this.getHostTime()); // 核心时间
		ElemUtil.put(outElemName + "[0].HOST_DATE", this.getHostDate()); // 核心日期
		ElemUtil.put(outElemName + "[0].HOST_SEQ", this.getHostSeq()); // 核心流水
		ElemUtil.put(outElemName + "[0].MSG_CLOB", this.getMsgClob()); // 核心流水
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

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	@Override
	public String toString() {
		return "GpmPayComnRevsResDTO [hostTime=" + hostTime + ", hostSeq=" + hostSeq + ", hostDate=" + hostDate
				+ ", msgClob=" + msgClob + "]";
	}
    
    

}
