package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardWhiteListQryResDTO {

	private long totNum;// 总数量
	private long recNum;// 记录数

	private List<MLppBusCardWhiteListQryResListDTO> mLppBusCardWhiteListQryResListDTOList = new ArrayList<MLppBusCardWhiteListQryResListDTO>();// 公交卡白名单查询循环列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppBusCardWhiteListQryResListDTOList.size(); list++) {
			MLppBusCardWhiteListQryResListDTO mLppBusCardWhiteListQryResListDTO = mLppBusCardWhiteListQryResListDTOList
					.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("ACCT", mLppBusCardWhiteListQryResListDTO.getAcct());
			listCompSDO.setValue("ACCT_NAME", mLppBusCardWhiteListQryResListDTO.getAcctName());
			listCompSDO.setValue("APP_ID", mLppBusCardWhiteListQryResListDTO.getAppId());
			listCompSDO.setValue("CERT_TP", mLppBusCardWhiteListQryResListDTO.getCertTp());
			listCompSDO.setValue("CERT_NO", mLppBusCardWhiteListQryResListDTO.getCertNo());
			listCompSDO.setValue("CUST_NO", mLppBusCardWhiteListQryResListDTO.getCustNo());
			listCompSDO.setValue("STAT", mLppBusCardWhiteListQryResListDTO.getStat());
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

	public List<MLppBusCardWhiteListQryResListDTO> getMLppBusCardWhiteListQryResListDTOList() {
		return mLppBusCardWhiteListQryResListDTOList;
	}

	public void setMLppBusCardWhiteListQryResListDTOList(
			List<MLppBusCardWhiteListQryResListDTO> mLppBusCardWhiteListQryResListDTOList) {
		this.mLppBusCardWhiteListQryResListDTOList = mLppBusCardWhiteListQryResListDTOList;
	}

}
