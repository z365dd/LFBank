package com.adtec.starring_abf.busi.gpm.web.pay;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring_abf.busi.gpm.pub.pay.PayService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOnlinePayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOnlinePayResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmPayOnlinePay_1_00_001<br>
 * 功能说明: 联网缴费<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月26日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20180626		梁举仁		创建
 */

public class GpmPayOnlinePay extends PubFuncDefault{
	
	public void handle() throws Exception {
		
		//构建平台请求数据对象到联网缴费服务DTO
		GpmPayOnlinePayReqDTO payOnlineReqDTO = new GpmPayOnlinePayReqDTO();
		GpmPayOnlinePayResDTO payOnlineResDTO = new GpmPayOnlinePayResDTO();
		
		String busiNo =(String) LocalHeadUtil.getBusiNo();
		if ( GpmUtil.isChkEnd(busiNo, PubUtil.getPlatDate()) ) {//清算日期已对账
			throw new BaseException("80001071", PubUtil.getPlatDate());
		}
		
		//处理联网缴费
		PayService payService = PayService.getInstance();
		try {
			payService.gpmPayOnlinePay( payOnlineReqDTO, payOnlineResDTO);
		} catch (Exception e) {
			throw e;
		} finally {
			// 拼接记账组件及外来返回的 MSG_CLOB，返回给内联
			payOnlineResDTO.setMsgClob(payService.msgClobMerge());
			//映射到平台数据对象
			payOnlineResDTO.toDataPool();
		}
		
	}
}
