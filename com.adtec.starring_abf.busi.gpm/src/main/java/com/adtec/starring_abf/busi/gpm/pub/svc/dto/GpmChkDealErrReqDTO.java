package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmChkDealErrReqDTO {

	private String busiNo;
	private String compNo;
	private String chkDate;
	private List<GpmChkDealErrReqLISTDTO> listReq = new ArrayList<GpmChkDealErrReqLISTDTO>();
	
	public GpmChkDealErrReqDTO(){
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		busiNo= CommUtil.trim((String) req.getValue("BUSI_NO"));
		compNo= CommUtil.trim((String) req.getValue("COMP_NO"));
		chkDate= CommUtil.trim((String) req.getValue("CLR_DATE"));
		List reqItemSDOList = req.getItemList().get("LIST").get();
		for(int i=0;i<reqItemSDOList.size();i++)
		{
			GpmChkDealErrReqLISTDTO GpmChkDealErrReqLISTDTO = new GpmChkDealErrReqLISTDTO();
			listReq.add(GpmChkDealErrReqLISTDTO);	
			CompSDO reqItemSDO = (CompSDO) reqItemSDOList.get(i);
			
			GpmChkDealErrReqLISTDTO.setReqSeq((String)reqItemSDO.getValue("REQ_SEQ"));
			GpmChkDealErrReqLISTDTO.setReqDate((String)reqItemSDO.getValue("REQ_DATE"));
			GpmChkDealErrReqLISTDTO.setErrSrcSys((String)reqItemSDO.getValue("ERR_SRC_SYS"));
			GpmChkDealErrReqLISTDTO.setErrTp((String)reqItemSDO.getValue("ERR_TP"));
			GpmChkDealErrReqLISTDTO.setErrDesc((String)reqItemSDO.getValue("ERR_DESC"));
			GpmChkDealErrReqLISTDTO.setErrProcTp((String)reqItemSDO.getValue("ERR_PROC_TP"));
			GpmChkDealErrReqLISTDTO.setFileName((String)reqItemSDO.getValue("FILE_NAME"));
			GpmChkDealErrReqLISTDTO.setSer((long)reqItemSDO.getValue("SER"));
			//GpmChkDealErrReqLISTDTO.setAmt((double)reqItemSDO.getValue("AMT"));
			GpmChkDealErrReqLISTDTO.setPlatDate((String)reqItemSDO.getValue("PLAT_DATE"));
			GpmChkDealErrReqLISTDTO.setPlatSeq((String)reqItemSDO.getValue("PLAT_SEQ"));
			GpmChkDealErrReqLISTDTO.setTfOutAcct((String)reqItemSDO.getValue("TF_OUT_ACCT"));
			GpmChkDealErrReqLISTDTO.setTfOutAcctName((String)reqItemSDO.getValue("TF_OUT_ACCT_NAME"));
			GpmChkDealErrReqLISTDTO.setTfInAcct((String)reqItemSDO.getValue("TF_IN_ACCT"));
			GpmChkDealErrReqLISTDTO.setTfInAcctName((String)reqItemSDO.getValue("TF_IN_ACCT_NAME"));
			GpmChkDealErrReqLISTDTO.setDynData((String)reqItemSDO.getValue("DYN_DATA"));
		}
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getCompNo() {
		return compNo;
	}

	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}

	public List<GpmChkDealErrReqLISTDTO> getListReq() {
		return listReq;
	}

	public void setListReq(List<GpmChkDealErrReqLISTDTO> listReq) {
		this.listReq = listReq;
	}
}
