package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardListQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数

	private List<MLppBusCardListQryResListDTO> mLppBusCardListQryResListDTOList = new ArrayList<MLppBusCardListQryResListDTO>();// 循环列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppBusCardListQryResListDTOList.size(); list++) {
			MLppBusCardListQryResListDTO mLppBusCardListQryResListDTO = mLppBusCardListQryResListDTOList.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("ACCT", mLppBusCardListQryResListDTO.getAcct());
			listCompSDO.setValue("APP_ID", mLppBusCardListQryResListDTO.getAppId());
			listCompSDO.setValue("TRAN_TP", mLppBusCardListQryResListDTO.getTranTp());
			listCompSDO.setValue("REQ_DATE", mLppBusCardListQryResListDTO.getReqDate());
			listCompSDO.setValue("REQ_SEQ", mLppBusCardListQryResListDTO.getReqSeq());
			listCompSDO.setValue("STAT", mLppBusCardListQryResListDTO.getStat());
			listCompSDO.setValue("CONFM_STAT", mLppBusCardListQryResListDTO.getConfmStat());
			listCompSDO.setValue("TRAN_AMT", mLppBusCardListQryResListDTO.getTranAmt());
			listCompSDO.setValue("ACCT_NAME", mLppBusCardListQryResListDTO.getAcctName());
			listCompSDO.setValue("CERT_NO", mLppBusCardListQryResListDTO.getCertNo());
			listCompSDO.setValue("CERT_TP", mLppBusCardListQryResListDTO.getCertTp());
			listCompSDO.setValue("CHNL_NO", mLppBusCardListQryResListDTO.getChnlNo());
			listCompSDO.setValue("HOST_DATE", mLppBusCardListQryResListDTO.getHostDate());
			listCompSDO.setValue("HOST_SEQ", mLppBusCardListQryResListDTO.getHostSeq());
			listCompSDO.setValue("REQ_TIME", mLppBusCardListQryResListDTO.getReqTime());
			listCompSDO.setValue("PLAT_DATE", mLppBusCardListQryResListDTO.getPlatDate());
			listCompSDO.setValue("PLAT_SEQ", mLppBusCardListQryResListDTO.getPlatSeq());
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

	public List<MLppBusCardListQryResListDTO> getMLppBusCardListQryResListDTOList() {
		return mLppBusCardListQryResListDTOList;
	}

	public void setMLppBusCardListQryResListDTOList(
			List<MLppBusCardListQryResListDTO> mLppBusCardListQryResListDTOList) {
		this.mLppBusCardListQryResListDTOList = mLppBusCardListQryResListDTOList;
	}

}
