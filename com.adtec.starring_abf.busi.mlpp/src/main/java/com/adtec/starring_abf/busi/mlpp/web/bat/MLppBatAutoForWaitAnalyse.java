package com.adtec.starring_abf.busi.mlpp.web.bat;

import java.util.List;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.service.MLppBatAutoForWaitAnalyseService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：MLppBatAutoPayeeForWaitAnalyse.java<br>
 * 功能说明：自动处理批量代收批次-解析文件<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月14日下午3:57:59<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月14日 yangjqa 创建<br>
 */
public class MLppBatAutoForWaitAnalyse extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();

		// 获取待自动处理的记录列表
		String compNo = PubUtil.getCompNo();
		String svcCode = PubUtil.getLocalSvcCode();
		int maxRecNum = PubUtil.getAutoTaskProcMaxNum(compNo, svcCode);
		int maxProcNum = PubUtil.getAutoTaskFailMaxNum(compNo, svcCode);
		TrcLog.log(logFile, "maxRecNum:" + maxRecNum + ", maxProcNum:" + maxProcNum);
		String ctrlCurrStat = BatConst.STAT_WAIT_INSERT;
		List<BatCtrlDO> batCtrlDOList = BatCtrlDao.getInstance().listBatCtrlForDeal(maxRecNum, maxProcNum,
				ctrlCurrStat);

		// 轮询记录
		String currStat = "";
		for (BatCtrlDO batCtrlDO : batCtrlDOList) {
			CLog.info(logFile, "处理开始批次号：%s批量业务", () -> batCtrlDO.getBatNo());
			// 根据不同状态处理
			try {
				// 并发控制
				currStat = batCtrlDO.getStat();
				int rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatConst.LOCK_STAT_NO,
						BatConst.LOCK_STAT_YES, currStat);
				if (rec == 0) {
					CLog.info(logFile, "%s", () -> "占用记录锁失败");
					continue;
				}
				// 必须设置为锁定，防止调用过程中有数据库更新操作，导致锁更新为未锁定状态
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_YES);

				// 装载业务参数
				PubUtil.getLocalMap().put("BUSI_PARA",
						PubUtil.getBusiPara(batCtrlDO.getBusiNo(), PubUtil.getLocalSvcCode()));

				// 01-待明细拷入
				MLppBatAutoForWaitAnalyseService.getInstance().autoBatCtrlForWaitAnalyse(batCtrlDO);
				CLog.info(logFile, "%s", () -> "成功后处理");
				// 成功后处理
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
				batCtrlDO.setProcNum(0);
				BatCtrlDao.getInstance().updateBatCtrl(batCtrlDO, ctrlCurrStat);
				DBUtil.commit();
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				DBUtil.rollback();

				TrcLog.error(logFile, CommUtil.getEstack(e));
				if (e instanceof BaseException) {
					batCtrlDO.setRetCode(((BaseException) e).getErrorCode());
					batCtrlDO.setRetMsg(((BaseException) e).getErrorDesc());
				} else {
					batCtrlDO.setRetCode(CommUtil.ERROR_NORMAL);
					batCtrlDO.setRetMsg(e.getLocalizedMessage());
				}
				batCtrlDO.setProcNum(batCtrlDO.getProcNum() + 1);
				batCtrlDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
				currStat = batCtrlDO.getStat();
				TrcLog.log(logFile, "currStat:" + currStat);
				int rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatConst.LOCK_STAT_YES,
						BatConst.LOCK_STAT_NO, currStat);
				if (rec == 0) {
					CLog.info(logFile, "%s", () -> "恢复记录锁失败");
				}
			}
		}

		ctrlCurrStat = BatConst.CTRL_STAT_WAIT_FSIGN_SMT;
		batCtrlDOList = BatCtrlDao.getInstance().listBatCtrlForDeal(maxRecNum, maxProcNum, ctrlCurrStat);

		// 轮询记录
		// 处理签约信息
		for (BatCtrlDO batCtrlDO : batCtrlDOList) {
			TrcLog.log(logFile, "批量代收处理开始，批次号：" + batCtrlDO.getBatNo());
			// 根据不同状态处理
			try {
				// 并发控制
				currStat = batCtrlDO.getStat();
				int rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatConst.LOCK_STAT_NO,
						BatConst.LOCK_STAT_YES, currStat);
				if (rec == 0) {
					CLog.info(logFile, "%s", () -> "锁定记录锁失败");
					continue;
				}
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_YES);

				// 装载业务参数
				PubUtil.getLocalMap().put("BUSI_PARA",
						PubUtil.getBusiPara(batCtrlDO.getBusiNo(), PubUtil.getLocalSvcCode()));

				// 校验签约信息
				MLppBatAutoForWaitAnalyseService.getInstance().autoBatCtrlDtlSign(batCtrlDO);
				CLog.info(logFile, "%s", () -> "校验签约信息成功后处理");
				// 成功后处理
				batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_FBAT_SMT);
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
				batCtrlDO.setProcNum(0);
				BatCtrlDao.getInstance().updateBatCtrl(batCtrlDO, ctrlCurrStat);
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());

				DBUtil.rollback();
				if (e instanceof BaseException) {
					batCtrlDO.setRetCode(((BaseException) e).getErrorCode());
					batCtrlDO.setRetMsg(((BaseException) e).getErrorDesc());
				} else {
					batCtrlDO.setRetCode(CommUtil.ERROR_NORMAL);
					batCtrlDO.setRetMsg(e.getLocalizedMessage());
				}
				batCtrlDO.setProcNum(batCtrlDO.getProcNum() + 1);
				CLog.info(logFile, "%s", () -> "恢复并发状态");
				// 恢复并发状态
				batCtrlDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
				currStat = batCtrlDO.getStat();
				int rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatConst.LOCK_STAT_YES,
						BatConst.LOCK_STAT_NO, currStat);
				if (rec == 0) {
					CLog.error(logFile, "%s", () -> "恢复记录锁失败");
					continue;
				}
			}
		}
	}

}
