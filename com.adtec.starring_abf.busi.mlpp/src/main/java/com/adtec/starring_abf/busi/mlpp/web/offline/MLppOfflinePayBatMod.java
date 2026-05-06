package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatModResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflinePayBatModService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflinePayBatMod extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflinePayBatModReqDTO reqDTO = new MLppOfflinePayBatModReqDTO();
		// 返回DTO赋值，并转换DTO到数据对象
		MLppOfflinePayBatModResDTO resDTO = MLppOfflinePayBatModService.getInstance().offLinePayBatMod(reqDTO);
		resDTO.toDataPool();
	}

}
