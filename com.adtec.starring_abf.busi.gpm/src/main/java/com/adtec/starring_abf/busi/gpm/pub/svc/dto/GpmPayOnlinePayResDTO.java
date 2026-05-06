package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmPayOnlinePayResDTO {
	private String respSeq;
	private String respDate;
	private String respTime;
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
		ElemUtil.put(outElemName + "[0].RESP_SEQ", this.getRespSeq()); // 响应流水号
		ElemUtil.put(outElemName + "[0].RESP_DATE", this.getRespDate()); // 响应日期
		ElemUtil.put(outElemName + "[0].RESP_TIME", this.getRespTime()); // 响应时间
		ElemUtil.put(outElemName + "[0].HOST_DATE", this.getHostDate()); // 核心日期
		ElemUtil.put(outElemName + "[0].HOST_SEQ", this.getHostSeq()); // 核心流水
		ElemUtil.put(outElemName + "[0].MSG_CLOB", this.getMsgClob()); // 核心流水
    }
    
	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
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
