package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRechargeResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardRechargeService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardRecharge extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardRechargeReqDTO reqDTO = new MLppBusCardRechargeReqDTO();

		// TODO 逻辑处理
		MLppBusCardRechargeResDTO resDTO = MLppBusCardRechargeService.getInstance().busCardRecharge(reqDTO);
		resDTO.toDataPool();
	}

}
