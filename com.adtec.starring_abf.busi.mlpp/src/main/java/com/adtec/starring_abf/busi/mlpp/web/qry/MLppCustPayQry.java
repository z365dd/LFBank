package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppCustPayQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppCustPayQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppCustPayQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppCustPayQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppCustPayQryReqDTO reqDTO = new MLppCustPayQryReqDTO();
		// 返回DTO赋值，并转换DTO到数据对象
		MLppCustPayQryResDTO resDTO = MLppCustPayQryService.getInstance().qryCustPayDtl(reqDTO);
		resDTO.toDataPool();
	}

}
