package com.adtec.starring_abf.busi.gpm.web.pay;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring_abf.busi.gpm.pub.pay.PayService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayFactPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayFactPayResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmPayFactPay_1_00_001<br>
 * 功能说明: 非联网缴费<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月28日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20180628		梁举仁		创建
 */

public class GpmPayFactPay extends PubFuncDefault{
	public void handle() throws Exception {
		
		//构建平台请求数据对象到非联网缴费服务DTO
		PayService payService = PayService.getInstance();
		GpmPayFactPayReqDTO payFactPayReqDTO = new GpmPayFactPayReqDTO();
		GpmPayFactPayResDTO payFactPayResDTO = new GpmPayFactPayResDTO();
		
		String busiNo =LocalHeadUtil.getBusiNo();
		if (GpmUtil.isChkEnd(busiNo, PubUtil.getPlatDate())){//清算日期已对账
			throw new BaseException("80001071", PubUtil.getPlatDate());
		}
		
		//处理非联网缴费
		payService.gpmPayFactPay( payFactPayReqDTO, payFactPayResDTO);
		
		// 拼接记账组件及外来返回的 MSG_CLOB，返回给内联
		payFactPayResDTO.setMsgClob(payService.msgClobMerge());
		//映射到平台数据对象
		payFactPayResDTO.toDataPool();
	}
}