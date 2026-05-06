package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpSndChkFileReqDTO {
	private String chkDate;
	private long totNum;
	private String totAmt;
	private String fileName;
	private String othDate;
	private String othSeq;

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPSNDCHKFILE_REQ");

		body.setValue("CHK_DATE", chkDate);
		body.setValue("TOT_AMT", totAmt);
		body.setValue("FILE_NAME", fileName);
		body.setValue("TOT_NUM", totNum);

	}

	public String getOthDate() {
		return othDate;
	}

	public void setOthDate(String othDate) {
		this.othDate = othDate;
	}

	public String getOthSeq() {
		return othSeq;
	}

	public void setOthSeq(String othSeq) {
		this.othSeq = othSeq;
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public String getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(String totAmt) {
		this.totAmt = totAmt;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

}
