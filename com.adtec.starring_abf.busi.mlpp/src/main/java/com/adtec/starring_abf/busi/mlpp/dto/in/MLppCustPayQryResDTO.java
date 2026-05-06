package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppCustPayQryResDTO {

	private long recNum;// 记录数量
	private String 返回;//

	private List<MLppCustPayQryResListDTO> mLppCustPayQryResListDTOList = new ArrayList<MLppCustPayQryResListDTO>();// 优惠列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("REC_NUM", recNum);
		for (int list = 0; list < mLppCustPayQryResListDTOList.size(); list++) {
			MLppCustPayQryResListDTO mLppCustPayQryResListDTO = mLppCustPayQryResListDTOList.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("PAY_NO", mLppCustPayQryResListDTO.getPayNo());
			listCompSDO.setValue("BUSI_NO", mLppCustPayQryResListDTO.getBusiNo());
			listCompSDO.setValue("BUSI_NAME", mLppCustPayQryResListDTO.getBusiName());
			listCompSDO.setValue("CUST_NAME", mLppCustPayQryResListDTO.getCustName());
			listCompSDO.setValue("ADDR", mLppCustPayQryResListDTO.getAddr());
			listCompSDO.setValue("SIGN_STAT", mLppCustPayQryResListDTO.getSignStat());
			listCompSDO.setValue("BAL", mLppCustPayQryResListDTO.getBal());
			listCompSDO.setValue("TOT_AMT", mLppCustPayQryResListDTO.getTotAmt());
			listCompSDO.setValue("PAY_TIME", mLppCustPayQryResListDTO.getPayTime());
			listCompSDO.setValue("MSG_CLOB", mLppCustPayQryResListDTO.getMsgClob());
			listCompSDO.setValue("SIGN_DATE", mLppCustPayQryResListDTO.getSignDate());
			listCompSDO.setValue("SIGN_ACCT", mLppCustPayQryResListDTO.getSignAcct());
			listCompSDO.setValue("ACCT_NAME", mLppCustPayQryResListDTO.getAcctName());
		}

	}

	public long getRecNum() {
		return recNum;
	}

	public void setRecNum(long recNum) {
		this.recNum = recNum;
	}

	public String get返回() {
		return 返回;
	}

	public void set返回(String 返回) {
		this.返回 = 返回;
	}

	public List<MLppCustPayQryResListDTO> getMLppCustPayQryResListDTOList() {
		return mLppCustPayQryResListDTOList;
	}

	public void setMLppCustPayQryResListDTOList(List<MLppCustPayQryResListDTO> mLppCustPayQryResListDTOList) {
		this.mLppCustPayQryResListDTOList = mLppCustPayQryResListDTOList;
	}

}
