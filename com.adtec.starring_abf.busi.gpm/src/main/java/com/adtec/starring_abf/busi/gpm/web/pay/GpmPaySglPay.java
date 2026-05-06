package com.adtec.starring_abf.busi.gpm.web.pay;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring_abf.busi.gpm.pub.pay.PayService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPaySglPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPaySglPayResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmPaySglPay_1_00_001<br>
 * 功能说明: 单笔代扣<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月1日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20180701		梁举仁		创建
 */

public class GpmPaySglPay extends PubFuncDefault{
	
	public void handle() throws Exception {
		
		//构建平台请求数据对象到单笔代扣服务DTO
		PayService payService = PayService.getInstance();
		GpmPaySglPayReqDTO paySglPayReqDTO = new GpmPaySglPayReqDTO();
		GpmPaySglPayResDTO paySglPayResDTO = new GpmPaySglPayResDTO();
		
		String busiNo =LocalHeadUtil.getBusiNo();
		if ( GpmUtil.isChkEnd(busiNo, paySglPayReqDTO.getClrDate()) ) {//清算日期已对账
			throw new BaseException("80001071", paySglPayReqDTO.getClrDate());
		}
		
		//处理单笔代扣
		payService.gpmPaySglPay( paySglPayReqDTO, paySglPayResDTO);

		// 拼接记账组件及外来返回的 MSG_CLOB，返回给内联
		paySglPayResDTO.setMsgClob(payService.msgClobMerge());

		//映射到平台数据对象
		paySglPayResDTO.toDataPool();
	}
}