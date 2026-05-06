package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardRtnCardService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardRtnCard extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardRtnCardReqDTO reqDTO = new MLppBusCardRtnCardReqDTO();

		MLppBusCardRtnCardResDTO resDTO = MLppBusCardRtnCardService.getInstance().busCardARtn(reqDTO);
		resDTO.toDataPool();
	}

}
