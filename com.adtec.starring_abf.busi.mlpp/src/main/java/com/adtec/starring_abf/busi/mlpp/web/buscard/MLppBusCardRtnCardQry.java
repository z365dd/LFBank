package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardRtnCardQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardRtnCardQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardRtnCardQryReqDTO reqDTO = new MLppBusCardRtnCardQryReqDTO();

		MLppBusCardRtnCardQryResDTO resDTO = MLppBusCardRtnCardQryService.getInstance().cardRtnQry(reqDTO);
		resDTO.toDataPool();
	}

}
