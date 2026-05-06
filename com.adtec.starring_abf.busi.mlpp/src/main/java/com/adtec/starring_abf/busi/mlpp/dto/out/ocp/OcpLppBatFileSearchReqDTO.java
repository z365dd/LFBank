package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppBatFileSearchReqDTO {

	private String chnlNo;// 渠道号
	private String platDate;// 平台日期
	private String dynData;// 动态数据
	private String expr;// 表达式

	private List<OcpLppBatFileSearchReqListDTO> ocpLppBatFileSearchReqListDTOList = new ArrayList<OcpLppBatFileSearchReqListDTO>();// 搜索文件名列表LIST

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPBATFILESEARCH_REQ");

		body.setValue("CHNL_NO", chnlNo);
		body.setValue("PLAT_DATE", platDate);
		body.setValue("DYN_DATA", dynData);
		body.setValue("EXPR", expr);

		List<OcpLppBatFileSearchReqListDTO> ocpLppBatFileSearchReqListDTOList = this
				.getOcpLppBatFileSearchReqListDTOList();
		for (int list = 0; list < ocpLppBatFileSearchReqListDTOList.size(); list++) {
			OcpLppBatFileSearchReqListDTO ocpLppBatFileSearchReqListDTO = ocpLppBatFileSearchReqListDTOList.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);
			listCompSDO.setValue("FILE_NAME", ocpLppBatFileSearchReqListDTO.getFileName());
		}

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

	public String getDynData() {
		return dynData;
	}

	public void setDynData(String dynData) {
		this.dynData = dynData;
	}

	public String getExpr() {
		return expr;
	}

	public void setExpr(String expr) {
		this.expr = expr;
	}

	public List<OcpLppBatFileSearchReqListDTO> getOcpLppBatFileSearchReqListDTOList() {
		return ocpLppBatFileSearchReqListDTOList;
	}

	public void setOcpLppBatFileSearchReqListDTOList(
			List<OcpLppBatFileSearchReqListDTO> ocpLppBatFileSearchReqListDTOList) {
		this.ocpLppBatFileSearchReqListDTOList = ocpLppBatFileSearchReqListDTOList;
	}

}
