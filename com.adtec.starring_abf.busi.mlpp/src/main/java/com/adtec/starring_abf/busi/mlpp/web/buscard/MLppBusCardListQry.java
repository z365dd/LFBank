package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardListQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardListQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardListQryReqDTO reqDTO = new MLppBusCardListQryReqDTO();
		MLppBusCardListQryResDTO resDTO = MLppBusCardListQryService.getInstance().cardListQry(reqDTO);
		resDTO.toDataPool();
	}

}
