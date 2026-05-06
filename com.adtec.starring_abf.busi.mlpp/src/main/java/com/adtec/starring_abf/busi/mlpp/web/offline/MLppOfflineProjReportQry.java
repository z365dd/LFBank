package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjReoprtQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjReoprtQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineProjReoprtQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppOfflineProjReportQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflineProjReoprtQryReqDTO reqDTO = new MLppOfflineProjReoprtQryReqDTO();

		// TODO 逻辑处理
		MLppOfflineProjReoprtQryResDTO resDTO = MLppOfflineProjReoprtQryService.getInstance().qryProjReport(reqDTO);
		resDTO.toDataPool();
	}

}
