package com.adtec.starring_abf.busi.mlpp.frame.buscard;

import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.InAppHeadResUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : SvcBefore<br>
 * 功能说明: 生活缴费平台模型服务前处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间: 2023年08月09日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023-08-09 yangjqa 创建<br>
 */
public class BusCardSvcSucc extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		DBUtil.commitEnd();
		if (ElemUtil.isSvcLogicAutoTask()) {
			return;// 自动任务直接返回
		}
		// 报文头赋值
		InAppHeadResUtil.setRespSeq((String) PubUtil.getLocalMap().get("RESP_SEQ"));
		InAppHeadResUtil.setRespDate((String) PubUtil.getPlatDate());
		// 赋成功交易状态
		ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_STAT", "S"); // S-交易成功
		// 赋值返回信息
		ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", "交易成功");
		// 赋成功返回码和成功返回信息
		ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", CommUtil.SUCCESS_CODE); // 交易成功

		// 本线程共享MAP清空，以便垃圾回收
		PubUtil.removeLocalMap();

	}
}
