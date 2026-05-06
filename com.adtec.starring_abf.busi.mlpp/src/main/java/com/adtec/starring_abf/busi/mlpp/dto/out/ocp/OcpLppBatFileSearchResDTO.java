package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppBatFileSearchResDTO {

	private List<OcpLppBatFileSearchResListDTO> ocpLppBatFileSearchResListDTOList = new ArrayList<OcpLppBatFileSearchResListDTO>();// 响应文件名列表LIST

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPBATFILESEARCH_RES");

		List<OcpLppBatFileSearchResListDTO> ocpLppBatFileSearchResListDTOList = this
				.getOcpLppBatFileSearchResListDTOList();
		FieldSDO listFieldSDO = body.getItemList().get("LIST");
		if (listFieldSDO != null) {
			List<Object> listList = listFieldSDO.get();
			for (int list = 0; list < listList.size(); list++) {
				CompSDO listSDO = (CompSDO) listList.get(list);
				OcpLppBatFileSearchResListDTO ocpLppBatFileSearchResListDTO = new OcpLppBatFileSearchResListDTO();
				ocpLppBatFileSearchResListDTOList.add(ocpLppBatFileSearchResListDTO);

				ocpLppBatFileSearchResListDTO.setFileSetSeq((String) listSDO.getValue("FILE_SET_SEQ"));
				ocpLppBatFileSearchResListDTO.setFileName((String) listSDO.getValue("FILE_NAME"));
			}
		}

	}

	public List<OcpLppBatFileSearchResListDTO> getOcpLppBatFileSearchResListDTOList() {
		return ocpLppBatFileSearchResListDTOList;
	}

	public void setOcpLppBatFileSearchResListDTOList(
			List<OcpLppBatFileSearchResListDTO> ocpLppBatFileSearchResListDTOList) {
		this.ocpLppBatFileSearchResListDTOList = ocpLppBatFileSearchResListDTOList;
	}

}
