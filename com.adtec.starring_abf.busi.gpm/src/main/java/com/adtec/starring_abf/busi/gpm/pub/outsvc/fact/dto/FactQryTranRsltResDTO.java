package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FactQryTranRsltResDTO {
	
	private	String	origTranStat;
	private	String	retCode;
	private	String	retMsg;
	private	String	recNum;
	private List<FactQryTranRsltResLISTDTO> listReq = new ArrayList<FactQryTranRsltResLISTDTO>();

	public FactQryTranRsltResDTO(){
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		origTranStat = CommUtil.trim((String) req.getValue("ORIG_TRAN_STAT"));
		retCode = CommUtil.trim((String) req.getValue("RET_CODE"));
		retMsg = CommUtil.trim((String) req.getValue("RET_MSG"));
		recNum = CommUtil.trim((String) req.getValue("REC_NUM"));
		List reqItemSDOList = req.getItemList().get("LIST").get();
		for(int i=0;i<reqItemSDOList.size();i++)
		{
			FactQryTranRsltResLISTDTO factQryTranRsltResLISTDTO = new FactQryTranRsltResLISTDTO();
			listReq.add(factQryTranRsltResLISTDTO);	
			CompSDO reqItemSDO = (CompSDO) reqItemSDOList.get(i);
			factQryTranRsltResLISTDTO.setRecSer((String)reqItemSDO.getValue("REC_SER"));
			factQryTranRsltResLISTDTO.setOrigTranStat((String)reqItemSDO.getValue("ORIG_TRAN_STAT"));
			factQryTranRsltResLISTDTO.setRetCode((String)reqItemSDO.getValue("RET_CODE"));
			factQryTranRsltResLISTDTO.setRetMsg((String)reqItemSDO.getValue("RET_MSG"));
		}
	}

	public String getOrigTranStat() {
		return origTranStat;
	}

	public void setOrigTranStat(String origTranStat) {
		this.origTranStat = origTranStat;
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

	public String getRecNum() {
		return recNum;
	}

	public void setRecNum(String recNum) {
		this.recNum = recNum;
	}

	public List<FactQryTranRsltResLISTDTO> getListReq() {
		return listReq;
	}

	public void setListReq(List<FactQryTranRsltResLISTDTO> listReq) {
		this.listReq = listReq;
	}

	@Override
	public String toString() {
		return "FactQryTranRsltResDTO_1_00_001 [origTranStat=" + origTranStat + ", retCode=" + retCode + ", retMsg="
				+ retMsg + ", recNum=" + recNum + ", listReq=" + listReq + "]";
	}
}
