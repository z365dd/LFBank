package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveConfmResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardActiveConfmService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardActiveConfm extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardActiveConfmReqDTO reqDTO = new MLppBusCardActiveConfmReqDTO();

		// TODO 逻辑处理
		MLppBusCardActiveConfmResDTO resDTO = MLppBusCardActiveConfmService.getInstance().busCardActiveConfm(reqDTO);
		resDTO.toDataPool();
	}

}
