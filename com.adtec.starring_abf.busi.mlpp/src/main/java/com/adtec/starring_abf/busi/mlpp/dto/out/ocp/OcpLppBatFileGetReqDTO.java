package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppBatFileGetReqDTO {

	private String chnlNo;// 渠道号
	private String platDate;// 平台日期
	private String fileName;// 文件名称
	private String dynData;// 动态数据

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPBATFILEGET_REQ");

		body.setValue("CHNL_NO", chnlNo);
		body.setValue("PLAT_DATE", platDate);
		body.setValue("FILE_NAME", fileName);
		body.setValue("DYN_DATA", dynData);

	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getDynData() {
		return dynData;
	}

	public void setDynData(String dynData) {
		this.dynData = dynData;
	}

}
