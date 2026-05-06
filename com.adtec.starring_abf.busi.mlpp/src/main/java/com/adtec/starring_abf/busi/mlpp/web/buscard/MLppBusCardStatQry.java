package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardStatQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardStatQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardStatQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 激活白名单查询
 */
public class MLppBusCardStatQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardStatQryReqDTO reqDTO = new MLppBusCardStatQryReqDTO();
		// 返回DTO赋值，并转换DTO到数据对象
		MLppBusCardStatQryResDTO resDTO = MLppBusCardStatQryService.getInstance().qryBusCardStat(reqDTO);
		resDTO.toDataPool();
	}

}
