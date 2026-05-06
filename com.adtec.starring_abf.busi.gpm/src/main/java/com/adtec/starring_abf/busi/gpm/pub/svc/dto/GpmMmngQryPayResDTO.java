package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmMmngQryPayResDTO {
	private List<GpmMmngQryPayResLISTDTO> listRes=
			new ArrayList<GpmMmngQryPayResLISTDTO>();
	 public void toDataPool() {
	        // 赋值返回报文
	        DtaInfo dtaInfo = DtaInfo.getInstance();
	        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
	                                PoolOperate.LOGIC,
	                                dtaInfo.getSvcName());
	        String outElemName = svcLogic.getOutElemName();
	        CompSDO res = ElemUtil.getRootSDO(outElemName);
			FieldSDO listFieldSDO = new FieldSDO(res.getDataElement().getItemList().get("LIST"));
			res.getItemList().put("LIST", listFieldSDO);
			List<Object> listFieldSDOList = listFieldSDO.get();	

			for(GpmMmngQryPayResLISTDTO listDTO: listRes){
				CompSDO sdoResDTO = new CompSDO("GPMMMNGQRYPAY_RES_LIST");
				listFieldSDOList.add(sdoResDTO);
				sdoResDTO.setValue("BUSI_NAME", listDTO.getBusiName());
				sdoResDTO.setValue("TRAN_DATE", listDTO.getTranDate());
				sdoResDTO.setValue("TRAN_SEQ", listDTO.getTranSeq());
				sdoResDTO.setValue("TF_OUT_ACCT", listDTO.getIfOutAcct());
				sdoResDTO.setValue("PAY_NO", listDTO.getPayNo());
				sdoResDTO.setValue("TOT_AMT", listDTO.getTotAmt());
			    sdoResDTO.setValue("STAT", listDTO.getStat());
				sdoResDTO.setValue("MID_RMRK", listDTO.getMidRmrk());
			}
	    }
		public List<GpmMmngQryPayResLISTDTO> getListRes() {
			return listRes;
		}
		public void setListRes(List<GpmMmngQryPayResLISTDTO> listRes) {
			this.listRes = listRes;
		}
			 
}
