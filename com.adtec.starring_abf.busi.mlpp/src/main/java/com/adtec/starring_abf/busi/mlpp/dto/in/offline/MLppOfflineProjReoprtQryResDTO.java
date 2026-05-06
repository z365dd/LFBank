package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppOfflineProjReoprtQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数量

	private List<MLppOfflineProjReoprtQryResListDTO> mLppOfflineProjReoprtQryResListDTOList = new ArrayList<MLppOfflineProjReoprtQryResListDTO>();// 批次明细列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppOfflineProjReoprtQryResListDTOList.size(); list++) {
			MLppOfflineProjReoprtQryResListDTO mLppOfflineProjReoprtQryResListDTO = mLppOfflineProjReoprtQryResListDTOList
					.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("BUSI_NO", mLppOfflineProjReoprtQryResListDTO.getBusiNo());
			listCompSDO.setValue("BUSI_NAME", mLppOfflineProjReoprtQryResListDTO.getBusiName());
			listCompSDO.setValue("PROJ_NAME", mLppOfflineProjReoprtQryResListDTO.getProjName());
			listCompSDO.setValue("PROJ_TP", mLppOfflineProjReoprtQryResListDTO.getProjTp());
			listCompSDO.setValue("OWE_MONTH", mLppOfflineProjReoprtQryResListDTO.getOweMonth());
			listCompSDO.setValue("TOT_NUM", mLppOfflineProjReoprtQryResListDTO.getTotNum());
			listCompSDO.setValue("TOT_AMT", mLppOfflineProjReoprtQryResListDTO.getTotAmt());
			listCompSDO.setValue("SUCC_TOT_NUM", mLppOfflineProjReoprtQryResListDTO.getSuccTotNum());
			listCompSDO.setValue("SUCC_TOT_AMT", mLppOfflineProjReoprtQryResListDTO.getSuccTotAmt());
			listCompSDO.setValue("FAIL_TOT_NUM", mLppOfflineProjReoprtQryResListDTO.getFailTotNum());
			listCompSDO.setValue("FAIL_TOT_AMT", mLppOfflineProjReoprtQryResListDTO.getFailTotAmt());
			listCompSDO.setValue("STR_DATE", mLppOfflineProjReoprtQryResListDTO.getStrDate());
			listCompSDO.setValue("END_DATE", mLppOfflineProjReoprtQryResListDTO.getEndDate());
			listCompSDO.setValue("STAT", mLppOfflineProjReoprtQryResListDTO.getStat());
			listCompSDO.setValue("RET_MSG", mLppOfflineProjReoprtQryResListDTO.getRetMsg());
			listCompSDO.setValue("FILE_NAME", mLppOfflineProjReoprtQryResListDTO.getFileName());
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

	public List<MLppOfflineProjReoprtQryResListDTO> getMLppOfflineProjReoprtQryResListDTOList() {
		return mLppOfflineProjReoprtQryResListDTOList;
	}

	public void setMLppOfflineProjReoprtQryResListDTOList(
			List<MLppOfflineProjReoprtQryResListDTO> mLppOfflineProjReoprtQryResListDTOList) {
		this.mLppOfflineProjReoprtQryResListDTOList = mLppOfflineProjReoprtQryResListDTOList;
	}

}
