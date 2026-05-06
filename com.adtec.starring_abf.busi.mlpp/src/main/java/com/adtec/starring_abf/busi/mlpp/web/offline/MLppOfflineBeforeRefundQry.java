package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineBeforeRefundQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineBeforeRefundQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineBeforeRefundQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflineBeforeRefundQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflineBeforeRefundQryReqDTO reqDTO = new MLppOfflineBeforeRefundQryReqDTO();
		// 返回DTO赋值，并转换DTO到数据对象
		MLppOfflineBeforeRefundQryResDTO resDTO = MLppOfflineBeforeRefundQryService.getInstance()
				.qryOfflinePayProjInfo(reqDTO);
		resDTO.toDataPool();
	}

}
