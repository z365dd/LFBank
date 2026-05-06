package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineProjQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflineProjQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflineProjQryReqDTO reqDTO = new MLppOfflineProjQryReqDTO();

		// TODO 逻辑处理
		MLppOfflineProjQryResDTO resDTO = MLppOfflineProjQryService.getInstance().qryProjPage(reqDTO);
		resDTO.toDataPool();
	}

}
