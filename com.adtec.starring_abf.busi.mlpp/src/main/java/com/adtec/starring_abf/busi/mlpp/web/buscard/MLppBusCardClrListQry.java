package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardClrListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardClrListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardClrListQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardClrListQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardClrListQryReqDTO reqDTO = new MLppBusCardClrListQryReqDTO();
		MLppBusCardClrListQryResDTO resDTO = MLppBusCardClrListQryService.getInstance().cardListQry(reqDTO);
		resDTO.toDataPool();
	}

}
