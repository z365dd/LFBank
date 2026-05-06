package com.adtec.starring_abf.busi.mlpp.web.bat;

import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.service.MLppBatAutoForRsltNoteService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：MLppBatAutoPayeeForRsltNote.java<br>
 * 功能说明：批量代收批量结果通知<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月14日上午9:57:59<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月14日 yangjqa 创建<br>
 */
public class MLppBatAutoForRsltNote extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();

		// 获取待自动处理的记录列表
		String compNo = PubUtil.getCompNo();
		String svcCode = PubUtil.getLocalSvcCode();
		int maxRecNum = PubUtil.getAutoTaskProcMaxNum(compNo, svcCode);
		int maxProcNum = PubUtil.getAutoTaskFailMaxNum(compNo, svcCode);
		String ctrlCurrStat = BatConst.CTRL_STAT_WAIT_RET_OTH;
		List<BatCtrlDO> batCtrlDOList = BatCtrlDao.getInstance().listBatCtrlForDeal(maxRecNum,
				maxProcNum, ctrlCurrStat);

		// 轮询记录
		String currStat = "";
		for (BatCtrlDO batCtrlDO : batCtrlDOList) {
			TrcLog.log(logFile, "批量代收处理开始，批次号：" + batCtrlDO.getBatNo());
			// 并发控制
			currStat = batCtrlDO.getStat();
			int rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO,
					BatConst.LOCK_STAT_NO, BatConst.LOCK_STAT_YES, currStat);
			if (rec == 0) {
				TrcLog.log(logFile, "占用记录锁失败");
				continue;
			}
			batCtrlDO.setLockStat(BatConst.LOCK_STAT_YES);

			// 根据不同状态处理
			try {
				MLppBatAutoForRsltNoteService.getInstance().autoBatCtrlForWaitRsltNote(batCtrlDO);
				TrcLog.log(logFile, "成功后处理");
				// 成功后处理
				batCtrlDO.setProcNum(0);
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);

				// 上面处理方法已经更新状态了，此处用原状态更新会有问题。
//				BatCtrlPayeeDao.getInstance().updateBatCtrlPayee(batCtrlDO, ctrlCurrStat);
				BatCtrlDao.getInstance().updateBatCtrl(batCtrlDO, batCtrlDO.getStat());
			} catch (Exception e) {
				TrcLog.error(logFile, CommUtil.getEstack(e));
				if (e instanceof BaseException) {
					batCtrlDO.setRetCode(((BaseException) e).getErrorCode());
					batCtrlDO.setRetMsg(((BaseException) e).getErrorDesc());
				} else {
					batCtrlDO.setRetCode(CommUtil.ERROR_NORMAL);
					batCtrlDO.setRetMsg(e.getLocalizedMessage());
				}
				batCtrlDO.setProcNum(batCtrlDO.getProcNum() + 1);
				// 恢复并发状态
				batCtrlDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
				currStat = batCtrlDO.getStat();
				rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO,
						BatConst.LOCK_STAT_YES, BatConst.LOCK_STAT_NO, currStat);
				if (rec == 0) {
					TrcLog.error(logFile, "恢复记录锁失败");
					continue;
				}
				DBUtil.commit();
			} 
		} // end loop
	}

}
