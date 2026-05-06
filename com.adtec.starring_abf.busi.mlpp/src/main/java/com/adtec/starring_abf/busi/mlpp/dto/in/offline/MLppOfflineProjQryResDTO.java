package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppOfflineProjQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数量

	private List<MLppOfflineProjQryResListDTO> mLppOfflineProjQryResListDTOList = new ArrayList<MLppOfflineProjQryResListDTO>();// 批次明细列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppOfflineProjQryResListDTOList.size(); list++) {
			MLppOfflineProjQryResListDTO mLppOfflineProjQryResListDTO = mLppOfflineProjQryResListDTOList.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("BUSI_NO", mLppOfflineProjQryResListDTO.getBusiNo());
			listCompSDO.setValue("BUSI_NAME", mLppOfflineProjQryResListDTO.getBusiName());
			listCompSDO.setValue("PROJ_NAME", mLppOfflineProjQryResListDTO.getProjName());
			listCompSDO.setValue("PROJ_DESC", mLppOfflineProjQryResListDTO.getProjDesc());
			listCompSDO.setValue("PROJ_TP", mLppOfflineProjQryResListDTO.getProjTp());
			listCompSDO.setValue("STAT", mLppOfflineProjQryResListDTO.getStat());
			listCompSDO.setValue("AMT", mLppOfflineProjQryResListDTO.getAmt());
			listCompSDO.setValue("CRT_DATE", mLppOfflineProjQryResListDTO.getCrtDate());
			listCompSDO.setValue("OWE_MONTH", mLppOfflineProjQryResListDTO.getOweMonth());
		}

	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public long getRecNum() {
		return recNum;
	}

	public void setRecNum(long recNum) {
		this.recNum = recNum;
	}

	public List<MLppOfflineProjQryResListDTO> getMLppOfflineProjQryResListDTOList() {
		return mLppOfflineProjQryResListDTOList;
	}

	public void setMLppOfflineProjQryResListDTOList(
			List<MLppOfflineProjQryResListDTO> mLppOfflineProjQryResListDTOList) {
		this.mLppOfflineProjQryResListDTOList = mLppOfflineProjQryResListDTOList;
	}

}
