package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppChkDealErrResDTO {
	
	private List<MLppChkDealErrResLISTDTO> listRes = new ArrayList<MLppChkDealErrResLISTDTO>();

	public void toDataPool() {
		
        //赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
        		PoolOperate.LOGIC, dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO res = ElemUtil.getRootSDO(outElemName);
        
        FieldSDO listFieldSDO = new FieldSDO(res.getDataElement().getItemList().get("LIST"));
		res.getItemList().put("LIST", listFieldSDO);
		List<Object> listFieldSDOList = listFieldSDO.get();	
		for(MLppChkDealErrResLISTDTO listDTO: listRes){
			CompSDO sdoResDTO = new CompSDO("MBCRCHKDEALERR_RES_LIST");
			listFieldSDOList.add(sdoResDTO);
			sdoResDTO.setValue("REQ_SEQ", listDTO.getReqSeq());
			sdoResDTO.setValue("REQ_DATE", listDTO.getReqDate());
			sdoResDTO.setValue("PROC_STAT", listDTO.getProcStat());
			sdoResDTO.setValue("RET_CODE", listDTO.getRetCode());
			sdoResDTO.setValue("RET_MSG", listDTO.getRetMsg());
			sdoResDTO.setValue("SER", listDTO.getSer());
			sdoResDTO.setValue("PLAT_SEQ", listDTO.getPlatSeq());
			sdoResDTO.setValue("PLAT_DATE", listDTO.getPlatDate());
		}
	}

	public List<MLppChkDealErrResLISTDTO> getListRes() {
		return listRes;
	}

	public void setListRes(List<MLppChkDealErrResLISTDTO> listRes) {
		this.listRes = listRes;
	}
}
