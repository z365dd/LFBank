package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppBatFileGetResDTO {
	private String fileName;

	private List<OcpLppBatFileGetResListDTO> ocpLppBatFileGetResListDTOList = new ArrayList<OcpLppBatFileGetResListDTO>();// 响应文件名列表LIST

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPBATFILEGET_RES");
		fileName = (String) body.getValue("FILE_NAME");

		List<OcpLppBatFileGetResListDTO> ocpLppBatFileGetResListDTOList = this.getOcpLppBatFileGetResListDTOList();
		FieldSDO listFieldSDO = body.getItemList().get("LIST");
		if (listFieldSDO != null) {
			List<Object> listList = listFieldSDO.get();
			for (int list = 0; list < listList.size(); list++) {
				CompSDO listSDO = (CompSDO) listList.get(list);
				OcpLppBatFileGetResListDTO ocpLppBatFileGetResListDTO = new OcpLppBatFileGetResListDTO();
				ocpLppBatFileGetResListDTOList.add(ocpLppBatFileGetResListDTO);

				ocpLppBatFileGetResListDTO.setFileSetSeq((String) listSDO.getValue("FILE_SET_SEQ"));
				ocpLppBatFileGetResListDTO.setFileName((String) listSDO.getValue("FILE_NAME"));
			}
		}

	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<OcpLppBatFileGetResListDTO> getOcpLppBatFileGetResListDTOList() {
		return ocpLppBatFileGetResListDTOList;
	}

	public void setOcpLppBatFileGetResListDTOList(List<OcpLppBatFileGetResListDTO> ocpLppBatFileGetResListDTOList) {
		this.ocpLppBatFileGetResListDTOList = ocpLppBatFileGetResListDTOList;
	}

}
