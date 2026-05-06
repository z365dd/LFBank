package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmPayQryTrdYfkPayResDTO {
	private double bal;
	private double acctOweBal;
	private String custName;

    public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        ElemUtil.put(outElemName+"[0].BAL", this.getBal()); //余额
        ElemUtil.put(outElemName+"[0].ACCT_OWE_BAL", this.getAcctOweBal());//欠费余额 
        ElemUtil.put(outElemName+"[0].CUST_NAME", this.getCustName()); //客户名称 
    }

	public double getBal() {
		return bal;
	}
	public void setBal(double bal) {
		this.bal = bal;
	}
	public double getAcctOweBal() {
		return acctOweBal;
	}
	public void setAcctOweBal(double acctOweBal) {
		this.acctOweBal = acctOweBal;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
}
