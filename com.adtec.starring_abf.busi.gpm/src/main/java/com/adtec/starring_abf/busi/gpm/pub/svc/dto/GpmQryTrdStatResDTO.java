package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryTrdStatResDTO {
	
	private	String	tranStat = "";
	private	String	retCode = "";
	private	String	retMsg = "";
	private double  tranAmt = 0.00; 
	
    public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        ElemUtil.put(outElemName+"[0].TRAN_STAT", this.getTranStat());
        ElemUtil.put(outElemName+"[0].RET_CODE", this.getRetCode()); 
        ElemUtil.put(outElemName+"[0].RET_MSG", this.getRetMsg()); 
        ElemUtil.put(outElemName+"[0].TRAN_AMT", this.getTranAmt());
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

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}
}
