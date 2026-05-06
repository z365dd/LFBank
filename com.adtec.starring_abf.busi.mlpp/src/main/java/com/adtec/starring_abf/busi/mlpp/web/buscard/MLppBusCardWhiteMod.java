package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteModResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardWhiteModService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardWhiteMod extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardWhiteModReqDTO reqDTO = new MLppBusCardWhiteModReqDTO();

		MLppBusCardWhiteModResDTO resDTO = MLppBusCardWhiteModService.getInstance().whiteAcctMod(reqDTO);
		resDTO.toDataPool();
	}

}
