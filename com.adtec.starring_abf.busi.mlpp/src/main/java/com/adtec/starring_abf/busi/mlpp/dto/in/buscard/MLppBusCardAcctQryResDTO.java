package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardAcctQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数

	private List<MLppBusCardAcctQryResListDTO> mLppBusCardAcctQryResListDTOList = new ArrayList<MLppBusCardAcctQryResListDTO>();// 循环列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppBusCardAcctQryResListDTOList.size(); list++) {
			MLppBusCardAcctQryResListDTO mLppBusCardAcctQryResListDTO = mLppBusCardAcctQryResListDTOList.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("APP_ID", mLppBusCardAcctQryResListDTO.getAppId());
			listCompSDO.setValue("ACCT", mLppBusCardAcctQryResListDTO.getAcct());
			listCompSDO.setValue("ACCT_NAME", mLppBusCardAcctQryResListDTO.getAcctName());
			listCompSDO.setValue("CERT_TP", mLppBusCardAcctQryResListDTO.getCertTp());
			listCompSDO.setValue("CERT_NO", mLppBusCardAcctQryResListDTO.getCertNo());
			listCompSDO.setValue("CUST_NO", mLppBusCardAcctQryResListDTO.getCustNo());
			listCompSDO.setValue("PHONE_NO", mLppBusCardAcctQryResListDTO.getPhoneNo());
			listCompSDO.setValue("STAT", mLppBusCardAcctQryResListDTO.getStat());
			listCompSDO.setValue("EFFT_DATE", mLppBusCardAcctQryResListDTO.getEfftDate());
			listCompSDO.setValue("DEPOT_AMT", mLppBusCardAcctQryResListDTO.getDepotAmt());
			listCompSDO.setValue("CARD_KD", mLppBusCardAcctQryResListDTO.getCardKd());
			listCompSDO.setValue("REG_DATE", mLppBusCardAcctQryResListDTO.getRegDate());
			listCompSDO.setValue("RFND_TP", mLppBusCardAcctQryResListDTO.getRfndTp());
			listCompSDO.setValue("RFND_AMT", mLppBusCardAcctQryResListDTO.getRfndAmt());
			listCompSDO.setValue("RFND_DATE", mLppBusCardAcctQryResListDTO.getRfndDate());
			listCompSDO.setValue("RFND_SEQ", mLppBusCardAcctQryResListDTO.getRfndSeq());
			listCompSDO.setValue("SIGN_STAT", mLppBusCardAcctQryResListDTO.getSignStat());
			listCompSDO.setValue("SIGN_PROT_NO", mLppBusCardAcctQryResListDTO.getSignProtNo());
			listCompSDO.setValue("BRCH", mLppBusCardAcctQryResListDTO.getBrch());
			listCompSDO.setValue("TLR_NO", mLppBusCardAcctQryResListDTO.getTlrNo());
			listCompSDO.setValue("PAY_TP", mLppBusCardAcctQryResListDTO.getPayTp());
			listCompSDO.setValue("REG_TIME", mLppBusCardAcctQryResListDTO.getRegTime());
			listCompSDO.setValue("REQ_SEQ", mLppBusCardAcctQryResListDTO.getReqSeq());
			listCompSDO.setValue("OTH_SEQ", mLppBusCardAcctQryResListDTO.getOthSeq());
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

	public List<MLppBusCardAcctQryResListDTO> getMLppBusCardAcctQryResListDTOList() {
		return mLppBusCardAcctQryResListDTOList;
	}

	public void setMLppBusCardAcctQryResListDTOList(
			List<MLppBusCardAcctQryResListDTO> mLppBusCardAcctQryResListDTOList) {
		this.mLppBusCardAcctQryResListDTOList = mLppBusCardAcctQryResListDTOList;
	}

}
