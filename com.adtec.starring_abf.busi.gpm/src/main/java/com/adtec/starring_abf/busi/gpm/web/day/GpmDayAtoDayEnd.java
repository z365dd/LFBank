package com.adtec.starring_abf.busi.gpm.web.day;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.day.dao.DayCtrDao;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayCtrDO;
import com.adtec.starring_abf.busi.gpm.pub.day.service.DayService;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmDayAtoDayEnd extends PubFuncDefault{
	
	@Override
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
		
		//检查送入报文的组件号是否本组件
		if(!GpmUtil.getModlNo().equals(compNo)){
			TrcLog.log(logFile, "传入的组件号[" + compNo + "]与本组件号[" + GpmUtil.getModlNo() + "]不匹配");
			resBody.setValue("STAT", "2", 0);
			return;
		}
		//检查送入报文的租户号是否本租户
		if(!PubUtil.getRentNo().equals(tntNo)){
			TrcLog.log(logFile, "传入的租户号[" + tntNo + "]与本租户号[" + PubUtil.getRentNo() + "]不匹配");
			resBody.setValue("STAT", "2", 0);
			return;
		}
				
		DayCtrDao dao = DayCtrDao.getInstance();
		//获取日终步骤DO
		DayCtrDO endStepDO = dao.getEndStepDO(stepNo);
		if(endStepDO==null){
			TrcLog.log(logFile, "日终处理步骤表记录不存在["+stepNo+"]");
			resBody.setValue("STAT", "2", 0);
			return;
		}
		//判断是否同一天
		if(tranDate.equals(endStepDO.getDate())){
			if(DayCtrDO.PROC_STAT_SUCCESS.equals(endStepDO.getProcStat())){
				TrcLog.log(logFile, "日终处理成功...");
				resBody.setValue("STAT", "1", 0);	//当天日终处理结果已处理成功的回复已成功
			}else{
				//不是成功继续处理
				//更新状态为处理中，并提交事物，锁定只能为本次处理
				dao.updateEndStepProcStat(stepNo, endStepDO.getProcStat(), DayCtrDO.PROC_STAT_ING);
				DBUtil.commit();
				
				DayService service = DayService.getInstance();
				try{
					//执行日终处理
					service.doDayEnd(stepNo);
					endStepDO.setProcStat(DayCtrDO.PROC_STAT_SUCCESS);
					endStepDO.setRetMsg("处理成功");
				}catch (Exception e) {
					TrcLog.log(logFile, "日终步骤[" + stepNo + "],处理失败。。。");
					endStepDO.setProcStat(DayCtrDO.PROC_STAT_FAIL);
					endStepDO.setRetMsg(e.getMessage());
				}
				//更新日终步骤结果,并提交事务
				dao.updateEndStep(endStepDO);
				DBUtil.commit();
			}
		}else{
			return;
		}
		
	}
}
