package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardClrListQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数

	private List<MLppBusCardClrListQryResListDTO> mLppBusCardClrListQryResListDTOList = new ArrayList<MLppBusCardClrListQryResListDTO>();// 循环列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppBusCardClrListQryResListDTOList.size(); list++) {
			MLppBusCardClrListQryResListDTO mLppBusCardClrListQryResListDTO = mLppBusCardClrListQryResListDTOList
					.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("CLR_DATE", mLppBusCardClrListQryResListDTO.getClrDate());
			listCompSDO.setValue("BUSI_NO", mLppBusCardClrListQryResListDTO.getBusiNo());
			listCompSDO.setValue("BUSI_NAME", mLppBusCardClrListQryResListDTO.getBusiName());
			listCompSDO.setValue("FEE_TOT_AMT", mLppBusCardClrListQryResListDTO.getFeeTotAmt());
			listCompSDO.setValue("FEE_TOT_NUM", mLppBusCardClrListQryResListDTO.getFeeTotNum());
			listCompSDO.setValue("CRFLD_TOT_AMT", mLppBusCardClrListQryResListDTO.getCrfldTotAmt());
			listCompSDO.setValue("CRFLD_TOT_NUM", mLppBusCardClrListQryResListDTO.getCrfldTotNum());
			listCompSDO.setValue("RFND_TOT_AMT", mLppBusCardClrListQryResListDTO.getRfndTotAmt());
			listCompSDO.setValue("RFND_TOT_NUM", mLppBusCardClrListQryResListDTO.getRfndTotNum());
			listCompSDO.setValue("NETG_AMT", mLppBusCardClrListQryResListDTO.getNetgAmt());
			listCompSDO.setValue("CLR_AMT", mLppBusCardClrListQryResListDTO.getClrAmt());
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

	public List<MLppBusCardClrListQryResListDTO> getMLppBusCardClrListQryResListDTOList() {
		return mLppBusCardClrListQryResListDTOList;
	}

	public void setMLppBusCardClrListQryResListDTOList(
			List<MLppBusCardClrListQryResListDTO> mLppBusCardClrListQryResListDTOList) {
		this.mLppBusCardClrListQryResListDTOList = mLppBusCardClrListQryResListDTOList;
	}

}
