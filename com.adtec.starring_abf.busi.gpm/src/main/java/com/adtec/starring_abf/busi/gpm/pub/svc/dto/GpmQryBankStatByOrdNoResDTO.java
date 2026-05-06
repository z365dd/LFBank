package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryBankStatByOrdNoResDTO {
	
	public final static String TRANSACTION_SUCC_STAT="01";//交易成功
	public final static String TRANSACTION_FAIL_STAT="02";//交易失败
	private String respOrdNo;//响应订单号
	private String tranStat;//交易状态
	private String retCode;//返回码
	private String retMsg;//返回信息
	
    public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        ElemUtil.put(outElemName+"[0].RESP_ORD_NO", this.getRespOrdNo());//响应订单号
        ElemUtil.put(outElemName+"[0].TRAN_STAT", this.getTranStat());//交易状态
        ElemUtil.put(outElemName+"[0].RET_CODE", this.getRetCode());//返回码
        ElemUtil.put(outElemName+"[0].RET_MSG", this.getRetMsg());//返回信息
    }
	public String getRespOrdNo() {
		return respOrdNo;
	}
	public void setRespOrdNo(String respOrdNo) {
		this.respOrdNo = respOrdNo;
	}
	public String getTranStat() {
		return tranStat;
	}
	public void setTranStat(String tranStat) {
		this.tranStat = tranStat;
	}
	public String getRetCode() {
		return retCode;
	}
	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}
	public String getRetMsg() {
		return retMsg;
	}
	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}

}
