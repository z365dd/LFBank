package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmMmngQryPayStatsReqDTO {
	private String statsIp;//统计类型
	private String busiNo;//业务编号
	private String strDate;//开始日期
	private String endDate;//结束日期
	
	public GpmMmngQryPayStatsReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
	      statsIp  = CommUtil.trim((String) req.getValue("STATS_TP"));
		  busiNo = CommUtil.trim((String) req.getValue("BUSI_NO"));
		  strDate= CommUtil.trim((String) req.getValue("STR_DATE"));	
		  endDate  = CommUtil.trim((String) req.getValue("END_DATE"));
	}

	public String getStatsIp() {
		return statsIp;
	}

	public void setStatsIp(String statsIp) {
		this.statsIp = statsIp;
	}

	public String getBusiNo() {
		return busiNo;
	}
	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}
	public String getStrDate() {
		return strDate;
	}
	public void setStrDate(String strDate) {
		this.strDate = strDate;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	@Override
	public String toString() {
		return "GpmMmngQryPayStatsReqDTO_1_00_001 	[statsIp="+ statsIp +",busiNo="+ busiNo +",strDate="+ strDate +", endDate=" + endDate + "]";
	}
}
