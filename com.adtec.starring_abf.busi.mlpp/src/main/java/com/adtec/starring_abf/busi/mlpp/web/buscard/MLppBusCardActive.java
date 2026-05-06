package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardActiveService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 公交卡激活指令下发
 */
public class MLppBusCardActive extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardActiveReqDTO reqDTO = new MLppBusCardActiveReqDTO();
		MLppBusCardActiveResDTO resDTO = MLppBusCardActiveService.getInstance().busCardActive(reqDTO);
		resDTO.toDataPool();
	}
}
