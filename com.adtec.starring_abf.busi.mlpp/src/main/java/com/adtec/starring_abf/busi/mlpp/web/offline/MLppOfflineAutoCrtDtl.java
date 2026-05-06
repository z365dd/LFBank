package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineAutoCrtDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineAutoCrtDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineAutoCrtDtlService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflineAutoCrtDtl extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflineAutoCrtDtlReqDTO reqDTO = new MLppOfflineAutoCrtDtlReqDTO();

		// TODO 逻辑处理
		MLppOfflineAutoCrtDtlResDTO resDTO = MLppOfflineAutoCrtDtlService.getInstance().autoCrtDtl(reqDTO);
		resDTO.toDataPool();
	}

}
