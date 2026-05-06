package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardRegReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardRegResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardRtnCardRegService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardRtnCardReg extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardRtnCardRegReqDTO reqDTO = new MLppBusCardRtnCardRegReqDTO();

		// TODO 逻辑处理
		MLppBusCardRtnCardRegResDTO resDTO = MLppBusCardRtnCardRegService.getInstance().cardRtnReg(reqDTO);
		resDTO.toDataPool();
	}

}
