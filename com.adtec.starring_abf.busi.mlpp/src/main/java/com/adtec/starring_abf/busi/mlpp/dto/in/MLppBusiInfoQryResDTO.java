package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusiInfoQryResDTO {
	private long totNum;// 总数量
	private long recNum;// 返回数量
	private List<MLppBusiInfoQryResListDTO> list = new ArrayList<MLppBusiInfoQryResListDTO>();

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		recNum = (list == null ? 0 : list.size());
		body.setValue("REC_NUM", recNum);

		for (int i = 0; i < recNum; i++) {
			MLppBusiInfoQryResListDTO detail = list.get(i);
			CompSDO lsitSDO = (CompSDO) body.getValue("LIST", i);
			lsitSDO.setValue("MERT_TP", detail.getMertTp());
			lsitSDO.setValue("MERT_NO", detail.getMertNo());
			lsitSDO.setValue("MERT_NAME", detail.getMertName());
			lsitSDO.setValue("MERT_ADDR", detail.getMertAddr());
			lsitSDO.setValue("PAY_FLG", detail.getPayFlg());
			lsitSDO.setValue("SIGN_FLG", detail.getSignFlg());
			lsitSDO.setValue("RULE_TP", detail.getRuleTp());
			lsitSDO.setValue("STR_TIME", detail.getStrTime());
			lsitSDO.setValue("END_TIME", detail.getEndTime());
			lsitSDO.setValue("PHONE_NO", detail.getPhoneNo());
			lsitSDO.setValue("CITY", detail.getCity());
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

	public List<MLppBusiInfoQryResListDTO> getList() {
		return list;
	}

	public void setList(List<MLppBusiInfoQryResListDTO> list) {
		this.list = list;
	}

}
