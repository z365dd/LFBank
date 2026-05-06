package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FSignVerifBatRsltQryResDTO {

	private String batStat;// 批次状态
	private String fileSetSeq;// 文件集流水

	public void toDto() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO svcLogicBody = ElemUtil.getRootSDO(outElemName);

		CompSDO body = (CompSDO) svcLogicBody.getValue("FSIGNVERIFBATRSLTQRY_RES");

		batStat = (String) body.getValue("BAT_STAT");
		fileSetSeq = (String) body.getValue("FILE_SET_SEQ");

	}

	public String getBatStat() {
		return batStat;
	}

	public void setBatStat(String batStat) {
		this.batStat = batStat;
	}

	public String getFileSetSeq() {
		return fileSetSeq;
	}

	public void setFileSetSeq(String fileSetSeq) {
		this.fileSetSeq = fileSetSeq;
	}

}
