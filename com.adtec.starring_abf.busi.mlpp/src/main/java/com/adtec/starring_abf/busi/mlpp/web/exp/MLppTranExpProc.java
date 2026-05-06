package com.adtec.starring_abf.busi.mlpp.web.exp;

import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.exp.dao.ExpBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.exp.entity.ExpBookDO;
import com.adtec.starring_abf.busi.mlpp.pub.exp.service.MLppTranExpProcService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 联机交易异常处理
 */
public class MLppTranExpProc extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();

		// 获取待自动处理的记录列表
		String compNo = PubUtil.getCompNo();
		String svcCode = PubUtil.getLocalSvcCode();
		int maxRecNum = PubUtil.getAutoTaskProcMaxNum(compNo, svcCode);
		int maxProcNum = PubUtil.getAutoTaskFailMaxNum(compNo, svcCode);
		ExpBookDao instance = ExpBookDao.getInstance();
		List<ExpBookDO> expBookDOLists = instance.listExpBookForDeal(maxRecNum, maxProcNum);
		// 轮询记录
		for (ExpBookDO expBookDO : expBookDOLists) {
			TrcLog.log(logFile, "准备处理异常任务：" + expBookDO.getPlatDate() + "," + expBookDO.getPlatSeq());
			// 并发控制
			int rec = instance.updateExpBookForLockStat(expBookDO, BatConst.LOCK_STAT_NO, BatConst.LOCK_STAT_YES);
			if (rec == 0) {
				TrcLog.log(logFile, "占用记录锁失败");
				continue;
			}
			// 必须设置为锁定，防止调用过程中有数据库更新操作，导致锁更新为未锁定状态
			expBookDO.setLockStat(BatConst.LOCK_STAT_YES);
			// 装载业务参数
			PubUtil.getLocalMap().put("BUSI_PARA",
					PubUtil.getBusiPara(expBookDO.getBusiNo(), PubUtil.getLocalSvcCode()));

			try {
				MLppTranExpProcService.getInstance().tranExpProcDeal(expBookDO);
				TrcLog.log(logFile, "成功后处理");
				// 成功后处理
				expBookDO.setLockStat(BatConst.LOCK_STAT_NO);
				instance.updateExpBook(expBookDO);
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				expBookDO.setLockStat(BatConst.LOCK_STAT_NO);
				if (e instanceof BaseException) {
					expBookDO.setRetCode(((BaseException) e).getErrorCode());
					expBookDO.setRetMsg(((BaseException) e).getErrorDesc());
				} else {
					expBookDO.setRetCode(CommUtil.ERROR_NORMAL);
					expBookDO.setRetMsg(e.getLocalizedMessage());
				}
				expBookDO.setProcNum(expBookDO.getProcNum() + 1);
				expBookDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
				rec = instance.updateExpBookForLockStat(expBookDO, BatConst.LOCK_STAT_YES, BatConst.LOCK_STAT_NO);
				if (rec == 0) {
					TrcLog.error(logFile, "恢复记录锁失败");
					continue;
				}
			} finally {
				DBUtil.commit();
			}
		}
	}

}
