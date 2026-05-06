package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppBatRsltNoteReqDTO {

	private String filePath;// 文件路径
	private String fileName;// 文件名称
	private String batNo;// 批次号
	private String batDate;
	private String reqSeq;// 请求流水
	private String dynData;// 动态数据

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPBATRSLTNOTE_REQ");

		body.setValue("FILE_PATH", filePath);
		body.setValue("FILE_NAME", fileName);
		body.setValue("BAT_NO", batNo);
		body.setValue("REQ_SEQ", reqSeq);
		body.setValue("DYN_DATA", dynData);
		body.setValue("BAT_DATE", batDate);
	}

	public String getBatDate() {
		return batDate;
	}

	public void setBatDate(String batDate) {
		this.batDate = batDate;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getReqSeq() {
		return reqSeq;
	}

	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
	}

	public String getDynData() {
		return dynData;
	}

	public void setDynData(String dynData) {
		this.dynData = dynData;
	}

}
