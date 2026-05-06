package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjModResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineProjModService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflineProjMod extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflineProjModReqDTO reqDTO = new MLppOfflineProjModReqDTO();

		// TODO 逻辑处理
		MLppOfflineProjModResDTO resDTO = MLppOfflineProjModService.getInstance().offlineProjMod(reqDTO);
		resDTO.toDataPool();
	}

}
