package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineFileImportReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineFileImportResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineFileImportService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflineFileImport extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflineFileImportReqDTO reqDTO = new MLppOfflineFileImportReqDTO();

		// TODO 逻辑处理
		MLppOfflineFileImportResDTO resDTO = MLppOfflineFileImportService.getInstance().importOfflineFile(reqDTO);
		resDTO.toDataPool();
	}
}
