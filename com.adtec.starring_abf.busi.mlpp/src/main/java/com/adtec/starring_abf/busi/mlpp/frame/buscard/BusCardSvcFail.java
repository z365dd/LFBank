package com.adtec.starring_abf.busi.mlpp.frame.buscard;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.InAppHeadResUtil;
import com.adtec.starring_pubfunc.head.util.InSysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : SvcFail<br>
 * 功能说明: 生活缴费平台模型服务失败后处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间: 2023年08月09日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023-08-09 yangjqa 创建<br>
 */
public class BusCardSvcFail extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		DBUtil.commitEnd();
		// 报文头赋值
		InAppHeadResUtil.setRespSeq((String) PubUtil.getLocalMap().get("RESP_SEQ"));
		InAppHeadResUtil.setRespDate((String) PubUtil.getPlatDate());

		if (ElemUtil.isSvcLogicAutoTask()) {
			return;// 自动任务直接返回
		}

		String tranStat = SysHeadResUtil.getTranStat();
		TrcLog.log(logFile, "output call STARRING_RES[0].SYS_HEAD.TRAN_STAT[" + tranStat + "]");
		if (CommUtil.TRAN_STAT_TIMEOUT.equals(tranStat)
				|| CommUtil.ERROR_TIME_OUT.equals(SysHeadResUtil.getRetCode())) {
			InSysHeadResUtil.setTranStat(CommUtil.TRAN_STAT_TIMEOUT);// T-交易超时
		} else {
			InSysHeadResUtil.setTranStat(CommUtil.TRAN_STAT_FAIL);// F-交易失败
		}

		String insRetCode = InSysHeadResUtil.getRetCode();
		TrcLog.log(logFile, "IN_STARRING_RES[0].SYS_HEAD.TRAN_RET.RET_CODE[" + insRetCode + "]");
		if (StringTool.isNullOrEmpty(insRetCode)) {// 返回给接入点的返回码为空
			String retCode = SysHeadResUtil.getRetCode();
			TrcLog.log(logFile, "STARRING_RES[0].SYS_HEAD.TRAN_RET.RET_CODE[" + retCode + "]");
			if (StringTool.isNullOrEmpty(retCode) || CommUtil.SUCCESS_CODE.equals(retCode)) {// 接出点返回码为空或为成功
				// 取平台错误码
				String errCode = CommUtil.trim((String) ElemUtil.get("__PLAT_FLOW[0].__ERR_CODE"));
				TrcLog.log(logFile, "__PLAT_FLOW[0].__ERR_CODE[" + errCode + "]");
				if (!StringTool.isNullOrEmpty(errCode) && !"0".equals(errCode.trim())) {// 平台错误码不为空且不为0，则取平台错误码
					TrcLog.log(logFile, "平台错误码不为空或0，则取平台错误码");
					ElemUtil.copy("__PLAT_FLOW[0].__ERR_CODE", "IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE");
					ElemUtil.copy("__PLAT_FLOW[0].__ERR_MSG", "IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG");
				} else {// 否则赋值内部系统错误
					InSysHeadResUtil.setRetCode(CommUtil.ERROR_NORMAL);
					InSysHeadResUtil.setRetMsg("系统内部错误");
				}
			} else {// 接出点返回码为失败
				InSysHeadResUtil.setRetCode(SysHeadResUtil.getRetCode());
				InSysHeadResUtil.setRetMsg(SysHeadResUtil.getRetMsg());
			}

			// TRAN_STAT调整为错误码对应的状态
			if (CommUtil.ERROR_TIME_OUT.equals(InSysHeadResUtil.getRetCode())) {
				InSysHeadResUtil.setTranStat(CommUtil.TRAN_STAT_TIMEOUT); // T-交易超时
			} else {
				InSysHeadResUtil.setTranStat(CommUtil.TRAN_STAT_FAIL); // F-交易失败
			}
			TrcLog.log(logFile, "IN_STARRING_RES[0].SYS_HEAD[0].TRAN_STAT[0][" + InSysHeadResUtil.getTranStat() + "]");
		}

		// 错误信息过滤一下。
		String errMsg = ElemUtil.getString("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG");
		if (errMsg != null && errMsg.startsWith("交易失败:") || errMsg.startsWith("交易超时:")) {
			errMsg = errMsg.substring(5);
			ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", errMsg);
		}

		// 本线程共享MAP清空，以便垃圾回收
		PubUtil.removeLocalMap();

	}
}
