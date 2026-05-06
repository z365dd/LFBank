package com.adtec.starring_abf.busi.mlpp.web.buscard;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.service.MLppBusCardWhiteQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 激活白名单查询
 */
public class MLppBusCardWhiteQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppBusCardWhiteQryReqDTO reqDTO = new MLppBusCardWhiteQryReqDTO();
		// 返回DTO赋值，并转换DTO到数据对象
		MLppBusCardWhiteQryResDTO resDTO = MLppBusCardWhiteQryService.getInstance().qryAcctIsWhite(reqDTO);
		resDTO.toDataPool();
	}

}
