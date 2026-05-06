package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardAcctQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardAcctQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardAcctQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardAcctQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardAcctQryReqDTO reqDTO = new MLppBusCardAcctQryReqDTO();
		MLppBusCardAcctQryResDTO resDTO = MLppBusCardAcctQryService.getInstance().cardListQry(reqDTO);
		resDTO.toDataPool();
	}

}
