package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmSgnQrySignDtlReqDTO {
	
	private String payNo;	//	缴费号
	private String acct;	//	帐号

	public GpmSgnQrySignDtlReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
	    
		payNo  = CommUtil.trim((String) req.getValue("PAY_NO"));
		acct  = CommUtil.trim((String) req.getValue("ACCT"));
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	@Override
	public String toString() {
		return "GpmSgnQrySignDtlReqDTO_1_00_001 [payNo=" + payNo + ", acct=" + acct + "]";
	}

}
