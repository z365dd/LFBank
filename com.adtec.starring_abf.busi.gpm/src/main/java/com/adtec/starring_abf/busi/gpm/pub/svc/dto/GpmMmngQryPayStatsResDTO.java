package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmMmngQryPayStatsResDTO {
	private List<GpmMmngQryPayStatsResLISTDTO> listRes=
			 new ArrayList<GpmMmngQryPayStatsResLISTDTO>();
	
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

		for(GpmMmngQryPayStatsResLISTDTO listDTO: listRes){
			CompSDO sdoResDTO = new CompSDO("GPMMMNGQRYPAYSTATS_RES_LIST");
			listFieldSDOList.add(sdoResDTO);
			sdoResDTO.setValue("STATS_TP_NAME", listDTO.getStatsIpName());
			sdoResDTO.setValue("BUSI_NAME", listDTO.getBusiName());
			sdoResDTO.setValue("SUCC_TOT_NUM", listDTO.getSuccTotNum());
			sdoResDTO.setValue("FAIL_TOT_NUM", listDTO.getFailTotNum());
			sdoResDTO.setValue("TOT_NUM", listDTO.getTotNum());
			sdoResDTO.setValue("SUCC_AMT", listDTO.getSuccAmt());
			TrcLog.info(PubUtil.getLogFile(), listDTO.getStatsIpName());
		}
    }

	public List<GpmMmngQryPayStatsResLISTDTO> getListRes() {
		return listRes;
	}

	public void setListRes(List<GpmMmngQryPayStatsResLISTDTO> listRes) {
		this.listRes = listRes;
	}		 
}
