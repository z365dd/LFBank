package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeConfmResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardRechargeConfmService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardRechargeConfm extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardRechargeConfmReqDTO reqDTO = new MLppBusCardRechargeConfmReqDTO();

		// TODO 逻辑处理
		MLppBusCardRechargeConfmResDTO resDTO = MLppBusCardRechargeConfmService.getInstance()
				.busCardRechargeConfm(reqDTO);
		resDTO.toDataPool();
	}

}
