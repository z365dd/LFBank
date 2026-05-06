package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusiInfoQryReqDTO {

	private String mertNo;// 商户号
	private String mertTp;// 类型
	private long pagetNum;
	private long reqRecNum;

	public MLppBusiInfoQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);
		mertTp = (String) body.getValue("MERT_TP");
		mertNo = (String) body.getValue("MERT_NO");
		pagetNum = AppHeadUtil.getStrRecSer();
		reqRecNum = AppHeadUtil.getReqRecNum();
	}

	public String getMertNo() {
		return mertNo;
	}

	public void setMertNo(String mertNo) {
		this.mertNo = mertNo;
	}

	public String getMertTp() {
		return mertTp;
	}

	public void setMertTp(String mertTp) {
		this.mertTp = mertTp;
	}

	public long getPagetNum() {
		return pagetNum;
	}

	public void setPagetNum(long pagetNum) {
		this.pagetNum = pagetNum;
	}

	public long getReqRecNum() {
		return reqRecNum;
	}

	public void setReqRecNum(long reqRecNum) {
		this.reqRecNum = reqRecNum;
	}

}
