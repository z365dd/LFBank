package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflinePayBatQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflinePayBatQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflinePayBatQryReqDTO reqDTO = new MLppOfflinePayBatQryReqDTO();
		MLppOfflinePayBatQryResDTO resDTO = MLppOfflinePayBatQryService.getInstance().offLinePayBatQryPage(reqDTO);
		resDTO.toDataPool();
	}

}
