package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppChkDealErrReqDTO {

	private String busiNo;
	private String compNo;
	private String chkDate;
	private List<MLppChkDealErrReqLISTDTO> listReq = new ArrayList<MLppChkDealErrReqLISTDTO>();
	
	public MLppChkDealErrReqDTO(){
		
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
			MLppChkDealErrReqLISTDTO chkDealErrReqLISTDTO = new MLppChkDealErrReqLISTDTO();
			listReq.add(chkDealErrReqLISTDTO);	
			CompSDO reqItemSDO = (CompSDO) reqItemSDOList.get(i);
			
			chkDealErrReqLISTDTO.setReqSeq((String)reqItemSDO.getValue("REQ_SEQ"));
			chkDealErrReqLISTDTO.setReqDate((String)reqItemSDO.getValue("REQ_DATE"));
			chkDealErrReqLISTDTO.setErrSrcSys((String)reqItemSDO.getValue("ERR_SRC_SYS"));
			chkDealErrReqLISTDTO.setErrTp((String)reqItemSDO.getValue("ERR_TP"));
			chkDealErrReqLISTDTO.setErrDesc((String)reqItemSDO.getValue("ERR_DESC"));
			chkDealErrReqLISTDTO.setErrProcTp((String)reqItemSDO.getValue("ERR_PROC_TP"));
			chkDealErrReqLISTDTO.setFileName((String)reqItemSDO.getValue("FILE_NAME"));
			chkDealErrReqLISTDTO.setSer((long)reqItemSDO.getValue("SER"));
			chkDealErrReqLISTDTO.setPlatDate((String)reqItemSDO.getValue("PLAT_DATE"));
			chkDealErrReqLISTDTO.setPlatSeq((String)reqItemSDO.getValue("PLAT_SEQ"));
			chkDealErrReqLISTDTO.setTfOutAcct((String)reqItemSDO.getValue("TF_OUT_ACCT"));
			chkDealErrReqLISTDTO.setTfOutAcctName((String)reqItemSDO.getValue("TF_OUT_ACCT_NAME"));
			chkDealErrReqLISTDTO.setTfInAcct((String)reqItemSDO.getValue("TF_IN_ACCT"));
			chkDealErrReqLISTDTO.setTfInAcctName((String)reqItemSDO.getValue("TF_IN_ACCT_NAME"));
			chkDealErrReqLISTDTO.setDynData((String)reqItemSDO.getValue("DYN_DATA"));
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

	public List<MLppChkDealErrReqLISTDTO> getListReq() {
		return listReq;
	}

	public void setListReq(List<MLppChkDealErrReqLISTDTO> listReq) {
		this.listReq = listReq;
	}
}
