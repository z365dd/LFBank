package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardRtnCardQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数

	private List<MLppBusCardRtnCardQryResListDTO> mLppBusCardRtnCardQryResListDTOList = new ArrayList<MLppBusCardRtnCardQryResListDTO>();// 退卡登记查询循环列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppBusCardRtnCardQryResListDTOList.size(); list++) {
			MLppBusCardRtnCardQryResListDTO mLppBusCardRtnCardQryResListDTO = mLppBusCardRtnCardQryResListDTOList
					.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("APP_ID", mLppBusCardRtnCardQryResListDTO.getAppId());
			listCompSDO.setValue("ACCT", mLppBusCardRtnCardQryResListDTO.getAcct());
			listCompSDO.setValue("ACCT_NAME", mLppBusCardRtnCardQryResListDTO.getAcctName());
			listCompSDO.setValue("CERT_NO", mLppBusCardRtnCardQryResListDTO.getCertNo());
			listCompSDO.setValue("CERT_TP", mLppBusCardRtnCardQryResListDTO.getCertTp());
			listCompSDO.setValue("RFND_TP", mLppBusCardRtnCardQryResListDTO.getRfndTp());
			listCompSDO.setValue("REG_DATE", mLppBusCardRtnCardQryResListDTO.getRegDate());
			listCompSDO.setValue("STAT", mLppBusCardRtnCardQryResListDTO.getStat());
			listCompSDO.setValue("DAYS", mLppBusCardRtnCardQryResListDTO.getDays());
			listCompSDO.setValue("RFND_AMT", mLppBusCardRtnCardQryResListDTO.getRfndAmt());
			listCompSDO.setValue("BRCH", mLppBusCardRtnCardQryResListDTO.getBrch());
			listCompSDO.setValue("TLR_NO", mLppBusCardRtnCardQryResListDTO.getTlrNo());
			listCompSDO.setValue("TRAN_TIME", mLppBusCardRtnCardQryResListDTO.getTranTime());
			listCompSDO.setValue("OTH_SEQ", mLppBusCardRtnCardQryResListDTO.getOthSeq());
			listCompSDO.setValue("REQ_SEQ", mLppBusCardRtnCardQryResListDTO.getReqSeq());
			listCompSDO.setValue("CARD_KD", mLppBusCardRtnCardQryResListDTO.getCardKd());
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

	public List<MLppBusCardRtnCardQryResListDTO> getMLppBusCardRtnCardQryResListDTOList() {
		return mLppBusCardRtnCardQryResListDTOList;
	}

	public void setMLppBusCardRtnCardQryResListDTOList(
			List<MLppBusCardRtnCardQryResListDTO> mLppBusCardRtnCardQryResListDTOList) {
		this.mLppBusCardRtnCardQryResListDTOList = mLppBusCardRtnCardQryResListDTOList;
	}

}
