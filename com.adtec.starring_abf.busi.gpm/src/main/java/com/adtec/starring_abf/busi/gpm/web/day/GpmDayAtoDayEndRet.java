package com.adtec.starring_abf.busi.gpm.web.day;

import java.util.List;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.gpm.pub.day.dao.DayCtrDao;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayCtrDO;
import com.adtec.starring_abf.busi.gpm.pub.day.service.DayService;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : GpmDayAtoDayEndRet_1_00_001<br>
 * 功能说明: 日终结果通知<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月3日 下午15:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                      修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-07-03     梁举仁                         创建<br>
 */

public class GpmDayAtoDayEndRet extends PubFuncDefault{
	
	public void handle() throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		DayCtrDao dao = DayCtrDao.getInstance();
		List<DayCtrDO> list = dao.listEndStep(DayCtrDO.FLAG_ENABLE);
		DayService service = DayService.getInstance();
		
		for(DayCtrDO tempDO : list){
			
			String stepNo = tempDO.getStepNo();
			String stat = "";
			
			TrcLog.log(logFile, "日终步骤DO[" + stepNo +"]");
			TrcLog.log(logFile, "日终步骤,步骤号[" + stepNo + "],处理状态[" + tempDO.getProcStat() +"],通知状态[" + tempDO.getNoteStat() +"]");
			
			//日终处理成功或失败的需要发送通知到日终组件
			if(DayCtrDO.PROC_STAT_SUCCESS.equals(tempDO.getProcStat())
					&& DayCtrDO.NOTE_STAT_WAIT.equals(tempDO.getNoteStat())){
				TrcLog.log(logFile, "步骤号[" + stepNo + "],发起成功通知...");
				//发送日终通知(成功)
				stat = "1";
			}else if(DayCtrDO.PROC_STAT_FAIL.equals(tempDO.getProcStat())
					&& DayCtrDO.NOTE_STAT_WAIT.equals(tempDO.getNoteStat())){
				TrcLog.log(logFile, "步骤号[" + stepNo + "],发起失败通知...");
				//发送日终通知(失败)
				stat = "2";
			}else{
				TrcLog.log(logFile, "步骤号[" + stepNo + "],无需发起通知...");
				continue;
			}
			
			try{
				//更新通知状态为通知中，并提交事务，锁定只能本次处理
				dao.updateEndStepNoteStat(stepNo, DayCtrDO.NOTE_STAT_WAIT, DayCtrDO.NOTE_STAT_ING);
				DBUtil.commit();
				TrcLog.log(logFile, "发起日终通知...");
			}catch (Exception e) {
				TrcLog.log(logFile, "日终通知状态更新失败，回滚事务...");
				//更新状态失败后回滚事务，并继续执行下一步骤
				DBUtil.rollback();
				continue;
			}
			
			try{
				//发起日终通知
				service.callDay(GpmUtil.getModlNo(), PubUtil.getRentNo(), 
						tempDO.getStepNo(), stat, tempDO.getRetMsg(), tempDO.getDate());
				//日终通知成功，通知状态更新为已通知，并提交事务
				dao.updateEndStepNoteStat(stepNo, DayCtrDO.NOTE_STAT_ING, DayCtrDO.NOTE_STAT_SUCCESS);
				DBUtil.commit();
				TrcLog.log(logFile, "日终通知处理成功...");
			}catch (Exception e) {
				DBUtil.rollback();
				//日终通知失败，通知状态恢复为待通知，并提交事务
				dao.updateEndStepNoteStat(stepNo, DayCtrDO.NOTE_STAT_ING, DayCtrDO.NOTE_STAT_WAIT);
				DBUtil.commit();
				TrcLog.log(logFile, "日终通知处理失败...");
				throw e;
			}
		}
		
	}


}
