package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryBankStatByOrdNoReqDTO {
	private String ordNo;//订单号
	private String payNo;//缴费号
	
	public GpmQryBankStatByOrdNoReqDTO(){
			
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String inElemName = svcLogic.getInElemName();
			CompSDO req = ElemUtil.getRootSDO(inElemName);
		  
			ordNo  = CommUtil.trim((String) req.getValue("ORD_NO"));	
			payNo  = CommUtil.trim((String) req.getValue("PAY_NO"));	
	}
	public String getOrdNo() {
		return ordNo;
	}
	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}
	public String getPayNo() {
		return payNo;
	}
	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}
	@Override
	public String toString() {
		return "GpmQryBankStatByOrdNoReqDTO_1_00_001 [ordNo=" + ordNo + ",payNo="+ payNo +"]";
	}
}
