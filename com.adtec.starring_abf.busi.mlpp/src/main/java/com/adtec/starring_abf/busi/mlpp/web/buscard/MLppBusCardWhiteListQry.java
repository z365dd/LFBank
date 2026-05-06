package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardWhiteListQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardWhiteListQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardWhiteListQryReqDTO reqDTO = new MLppBusCardWhiteListQryReqDTO();
		MLppBusCardWhiteListQryResDTO resDTO = MLppBusCardWhiteListQryService.getInstance().whiteListQry(reqDTO);
		resDTO.toDataPool();
	}

}
