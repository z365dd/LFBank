package com.adtec.starring_abf.busi.mlpp.web.pay;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPrtDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPrtDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppPrtDtlService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 交易补打
 * 
 * @author sunlu8719
 *
 */
public class MLppPrtDtl extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		CLog.info(logFile, "%s", () -> "通用欠费查询开始");
		// 获取数据对象到DTO
		MLppPrtDtlReqDTO reqDTO = new MLppPrtDtlReqDTO();
		MLppPrtDtlResDTO resDTO = new MLppPrtDtlResDTO();

		// TODO 逻辑处理
		resDTO = MLppPrtDtlService.getInstance().dealMLppPrtDtl(reqDTO);
		// 返回DTO赋值，并转换DTO到数据对象

		resDTO.toDataPool();
		CLog.info(logFile, "%s", () -> "通用欠费查询结束");
	}
}
