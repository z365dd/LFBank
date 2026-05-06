package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnClearReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnClearResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardRtnClearService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardRtnClear extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardRtnClearReqDTO reqDTO = new MLppBusCardRtnClearReqDTO();

		MLppBusCardRtnClearResDTO resDTO = MLppBusCardRtnClearService.getInstance().cardRtnClr(reqDTO);
		resDTO.toDataPool();
	}
}
