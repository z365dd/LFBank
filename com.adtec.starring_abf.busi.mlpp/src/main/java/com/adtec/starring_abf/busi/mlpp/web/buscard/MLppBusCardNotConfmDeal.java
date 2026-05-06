package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardNotConfmDealReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardNotConfmDealResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardNotConfmDealService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBusCardNotConfmDeal extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardNotConfmDealReqDTO reqDTO = new MLppBusCardNotConfmDealReqDTO();

		// 返回DTO赋值，并转换DTO到数据对象
		MLppBusCardNotConfmDealResDTO resDTO = MLppBusCardNotConfmDealService.getInstance().notConfmJrnlDeal(reqDTO);
		resDTO.toDataPool();
	}

}
