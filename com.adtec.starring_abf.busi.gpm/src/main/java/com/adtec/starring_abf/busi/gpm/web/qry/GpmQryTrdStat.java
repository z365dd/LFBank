package com.adtec.starring_abf.busi.gpm.web.qry;
/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmQryTrdStat_1_00_001<br>
 * 功能说明: 第三方订单信息查询服务<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: zhuwk@adtec.com.cn <br>
 * 开发时间: 2018年6月30日 下午10:30:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20180630		朱文凯		创建
 */

import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryTrdStatReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryTrdStatResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class GpmQryTrdStat extends PubFuncDefault {
	
	public void handle() throws Exception {
		
		GpmQryTrdStatReqDTO gpmQryTrdStatReq = new GpmQryTrdStatReqDTO();
		GpmQryTrdStatResDTO gpmQryTrdStatRes = new GpmQryTrdStatResDTO();
		
		//第三方订单信息查询
		OcpService ocpService_1_00_001 = OcpService.getInstance();
		ocpService_1_00_001.callOcpGpmTrdQryTranStat(gpmQryTrdStatReq, gpmQryTrdStatRes);
		
		gpmQryTrdStatRes.toDataPool();
	}
}
