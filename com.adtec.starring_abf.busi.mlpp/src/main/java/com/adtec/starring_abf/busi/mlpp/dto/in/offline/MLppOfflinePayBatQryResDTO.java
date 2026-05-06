package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppOfflinePayBatQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数量

	private List<MLppOfflinePayBatQryResListDTO> mLppOfflinePayBatQryResListDTOList = new ArrayList<MLppOfflinePayBatQryResListDTO>();// 批次明细列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppOfflinePayBatQryResListDTOList.size(); list++) {
			MLppOfflinePayBatQryResListDTO mLppOfflinePayBatQryResListDTO = mLppOfflinePayBatQryResListDTOList
					.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("BUSI_NO", mLppOfflinePayBatQryResListDTO.getBusiNo());
			listCompSDO.setValue("BUSI_NAME", mLppOfflinePayBatQryResListDTO.getBusiName());
			listCompSDO.setValue("BAT_NO", mLppOfflinePayBatQryResListDTO.getBatNo());
			listCompSDO.setValue("BAT_NAME", mLppOfflinePayBatQryResListDTO.getBatName());
			listCompSDO.setValue("CRT_DATE", mLppOfflinePayBatQryResListDTO.getCrtDate());
			listCompSDO.setValue("TRAN_TP", mLppOfflinePayBatQryResListDTO.getTranTp());
			listCompSDO.setValue("STAT", mLppOfflinePayBatQryResListDTO.getStat());
			listCompSDO.setValue("STR_DATE", mLppOfflinePayBatQryResListDTO.getStrDate());
			listCompSDO.setValue("END_DATE", mLppOfflinePayBatQryResListDTO.getEndDate());
			listCompSDO.setValue("FILE_NAME", mLppOfflinePayBatQryResListDTO.getFileName());
			listCompSDO.setValue("TOT_NUM", mLppOfflinePayBatQryResListDTO.getTotNum());
			listCompSDO.setValue("TOT_AMT", mLppOfflinePayBatQryResListDTO.getTotAmt());
			listCompSDO.setValue("SUCC_TOT_NUM", mLppOfflinePayBatQryResListDTO.getSuccTotNum());
			listCompSDO.setValue("SUCC_TOT_AMT", mLppOfflinePayBatQryResListDTO.getSuccTotAmt());
			listCompSDO.setValue("FAIL_TOT_NUM", mLppOfflinePayBatQryResListDTO.getFailTotNum());
			listCompSDO.setValue("FAIL_TOT_AMT", mLppOfflinePayBatQryResListDTO.getFailTotAmt());
			listCompSDO.setValue("CLR_TP", mLppOfflinePayBatQryResListDTO.getClrTp());
			listCompSDO.setValue("TLR_NO", mLppOfflinePayBatQryResListDTO.getTlrNo());
			listCompSDO.setValue("BRCH", mLppOfflinePayBatQryResListDTO.getBrch());
			listCompSDO.setValue("BUSI_KD", mLppOfflinePayBatQryResListDTO.getBusiKd());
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

	public List<MLppOfflinePayBatQryResListDTO> getMLppOfflinePayBatQryResListDTOList() {
		return mLppOfflinePayBatQryResListDTOList;
	}

	public void setMLppOfflinePayBatQryResListDTOList(
			List<MLppOfflinePayBatQryResListDTO> mLppOfflinePayBatQryResListDTOList) {
		this.mLppOfflinePayBatQryResListDTOList = mLppOfflinePayBatQryResListDTOList;
	}

}
