package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppQryBookDtlService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppQryBookDtl extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppQryBookDtlReqDTO reqDTO = new MLppQryBookDtlReqDTO();
		// TODO 逻辑处理
		MLppQryBookDtlResDTO resDTO = MLppQryBookDtlService.getInstance().dealMLppQryBookDtl(reqDTO);
		resDTO.toDataPool();
	}

}
