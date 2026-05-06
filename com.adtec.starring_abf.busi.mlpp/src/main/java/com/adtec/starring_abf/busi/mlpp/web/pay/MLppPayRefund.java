package com.adtec.starring_abf.busi.mlpp.web.pay;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayRefundReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayRefundResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppPayRefundService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppPayRefund extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppPayRefundReqDTO reqDTO = new MLppPayRefundReqDTO();

		// 返回DTO赋值，并转换DTO到数据对象
		MLppPayRefundResDTO resDTO = MLppPayRefundService.getInstance().dealPayRefund(reqDTO);
		resDTO.toDataPool();
	}

}
