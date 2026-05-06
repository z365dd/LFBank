package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflinePayDtlQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 非联网缴费信息查询
 * 
 * @author sunlu8719
 *
 */
public class MLppOfflinePayDtlQry extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 获取数据对象到DTO
		MLppOfflinePayDtlQryReqDTO reqDTO = new MLppOfflinePayDtlQryReqDTO();
		MLppOfflinePayDtlQryResDTO resDTO = MLppOfflinePayDtlQryService.getInstance().offlinePayDtlQryList(reqDTO);
		resDTO.toDataPool();
	}

}
