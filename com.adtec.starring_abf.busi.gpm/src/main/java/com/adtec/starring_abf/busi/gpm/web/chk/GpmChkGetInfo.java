package com.adtec.starring_abf.busi.gpm.web.chk;

import com.adtec.starring_abf.busi.gpm.pub.chk.service.ChkBookService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkGetInfoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkGetInfoResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类  名  称: GpmChkGetInfo_1_00_001<br>
 * 功能说明: 对账结果获取<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年11月14日上午10:25:27<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                       修改人员            修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018年11月14日        梁举仁                  创建<br>
 */

public class GpmChkGetInfo extends PubFuncDefault {

	public void handle() throws Exception {

		ChkBookService chkBookService = ChkBookService.getInstance();
		GpmChkGetInfoReqDTO chkGetInfoReqDTO = new GpmChkGetInfoReqDTO();
		GpmChkGetInfoResDTO chkGetInfoResDTO = new GpmChkGetInfoResDTO();

		// 调用service，处理对账结果查询
		chkBookService.chkGetInfoFlow(chkGetInfoReqDTO, chkGetInfoResDTO);

		// 从实体DTO赋值到返回的数据对象
		chkGetInfoResDTO.toDataPool();
	}
}
