package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;



public class GpmPayQryTrdLoanResDTO {
	
    private double amt;  //金额
    private double lateFeeAmt;  //滞纳金
    private double totAmt;  //总金额

    public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        ElemUtil.put(outElemName+"[0].AMT", this.getAmt()); //金额
        ElemUtil.put(outElemName+"[0].LATE_FEE_AMT", this.getLateFeeAmt()); //滞纳金
        ElemUtil.put(outElemName+"[0].TOT_AMT", this.getTotAmt());  //总金额
    }


	public double getAmt() {
		return amt;
	}


	public void setAmt(double amt) {
		this.amt = amt;
	}


	public double getLateFeeAmt() {
		return lateFeeAmt;
	}


	public void setLateFeeAmt(double lateFeeAmt) {
		this.lateFeeAmt = lateFeeAmt;
	}


	public double getTotAmt() {
		return totAmt;
	}


	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

}