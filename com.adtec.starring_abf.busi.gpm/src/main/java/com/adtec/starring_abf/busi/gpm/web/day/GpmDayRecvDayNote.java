package com.adtec.starring_abf.busi.gpm.web.day;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.day.dao.DayCtrDao;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayCtrDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : GpmDayRecvDayNote_1_00_001<br>
 * 功能说明: 接收日终通知<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年07月03日 上午11:18:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-07-03     梁举仁                   创建<br>
 */

public class GpmDayRecvDayNote extends PubFuncDefault{
	
	public void handle() throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		// 取输入数据对象
		String inElemName = svcLogic.getInElemName();
		CompSDO reqBody = ElemUtil.getRootSDO(inElemName);
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]type["+svcLogic.getLogicType()+"]");
		// 取输出数据对象
		String outElemName = svcLogic.getOutElemName();
		CompSDO resBody = ElemUtil.getRootSDO(outElemName);
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输出数据对象[" + outElemName + "]type["+svcLogic.getLogicType()+"]");
		
		String compNo = (String)reqBody.getValue("COMP_NO", 0);
		String tntNo = (String)reqBody.getValue("TNT_NO", 0);
		String stepNo = (String)reqBody.getValue("STEP_NO", 0);
		String tranDate = (String)reqBody.getValue("TRAN_DATE", 0);
		
		resBody.setValue("COMP_NO", compNo, 0);
		resBody.setValue("TNT_NO", tntNo, 0);
		resBody.setValue("STEP_NO", stepNo, 0);
		resBody.setValue("TRAN_DATE", tranDate, 0);
		
		//检查送入报文的组件号是否本组件
		if(!GpmUtil.getModlNo().equals(compNo)){
			TrcLog.log(logFile, "传入的组件号[" + compNo + "]与本组件号[" + GpmUtil.getModlNo() + "]不匹配");
			resBody.setValue("STAT", "2", 0);
			resBody.setValue("RSLT_MSG", "传入的组件号[" + compNo + "]与本组件号[" + GpmUtil.getModlNo() + "]不匹配", 0);
			return;
		}
		//检查送入报文的租户号是否本租户
		if(!PubUtil.getRentNo().equals(tntNo)){
			TrcLog.log(logFile, "传入的租户号[" + tntNo + "]与本租户号[" + PubUtil.getRentNo() + "]不匹配");
			resBody.setValue("STAT", "2", 0);
			resBody.setValue("RSLT_MSG", "传入的租户号[" + tntNo + "]与本租户号[" + PubUtil.getRentNo() + "]不匹配", 0);
			return;
		}
		
		DayCtrDao dao = DayCtrDao.getInstance();
		//获取日终步骤DO
		DayCtrDO endStepDO = dao.getEndStepDO(stepNo);
		if(endStepDO==null){
			TrcLog.log(logFile, "日终处理步骤表记录不存在["+stepNo+"]");
			resBody.setValue("STAT", "2", 0);
			resBody.setValue("RSLT_MSG", "日终处理步骤表记录不存在["+stepNo+"]", 0);
			return;
		}
		//判断是否同一天
		if(tranDate.equals(endStepDO.getDate())){
			TrcLog.log(logFile, "日终处理已登记...");
			
			if(DayCtrDO.PROC_STAT_SUCCESS.equals(endStepDO.getProcStat())){
				TrcLog.log(logFile, "日终处理成功...");
				resBody.setValue("STAT", "1", 0);	//当天日终处理结果已处理成功的回复已成功
			}else if(DayCtrDO.PROC_STAT_FAIL.equals(endStepDO.getProcStat())){
				TrcLog.log(logFile, "日终处理失败...");
				resBody.setValue("STAT", "2", 0);	//当天日终处理结果已处理失败的回复已失败
			}
		}else{
			TrcLog.log(logFile, "开始登记日终处理...");
			//更新清算日期
			endStepDO.setDate(tranDate);
			//重置处理状态
			endStepDO.setProcStat(DayCtrDO.PROC_STAT_WAIT);
			//重置通知状态
			endStepDO.setNoteStat(DayCtrDO.NOTE_STAT_WAIT);
			//重置返回信息
			endStepDO.setRetMsg("");
			//更新步骤表信息
			dao.updateEndStep(endStepDO);
			
			//收到日终通知后，回复已收到通知
			resBody.setValue("STAT", "0", 0);	//0:已收到通知 1:成功 2:失败
		}
		
	}
}
