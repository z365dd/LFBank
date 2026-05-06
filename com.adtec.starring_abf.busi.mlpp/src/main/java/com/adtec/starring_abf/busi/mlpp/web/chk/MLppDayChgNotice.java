package com.adtec.starring_abf.busi.mlpp.web.chk;

import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.OthNoticeDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.OthNoticeDO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;

/**
 * 切日通知
 * 
 * @author sunlu8719
 *
 */
public class MLppDayChgNotice extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		String platDate = PubUtil.getPlatDate();
		String nowDate = DateTool.getNowDate();
		TrcLog.log(logFile, "平台日期：" + platDate + ", 当前系统日期:" + nowDate);
		if (platDate.compareTo(nowDate) == 0) {
			OthNoticeDO whereOthNoticeDO = new OthNoticeDO();
			String chkDate = CommUtil.addDay(platDate, -1);
			whereOthNoticeDO.setChkDate(chkDate);
			whereOthNoticeDO.setStat(OthNoticeDO.STAT_WAIT_NOTICE);
			whereOthNoticeDO.setTaskTp(OthNoticeDO.TASK_TP_DAY_NOTICE);
			List<OthNoticeDO> listothNoticeDO = OthNoticeDao.getInstance().listOthNoticeDO(whereOthNoticeDO);
			TrcLog.log(logFile, "准备发送日切通知");
			if (listothNoticeDO.size() > 0) {
				for (int i = 0; i < listothNoticeDO.size(); i++) {
					OthNoticeDO othNoticeDO = listothNoticeDO.get(i);
					try {
						int rec = OthNoticeDao.getInstance().updateNoticeForLockStat(othNoticeDO,
								OthNoticeDO.LOCK_STAT_NO, OthNoticeDO.LOCK_STAT_YES);
						if (rec == 0) {
							TrcLog.log(logFile, "占用记录锁失败");
							continue;
						}
						AppHeadUtil.setReqDate(platDate);
						String reqSeq = SeqUtil.getChnlSeq(othNoticeDO.getBusiNo());
						othNoticeDO.setReqDate(platDate);
						othNoticeDO.setReqSeq(reqSeq);
						AppHeadUtil.setReqSeq(reqSeq);
						LocalHeadUtil.setBusiNo(othNoticeDO.getBusiNo());
						ElemUtil.put("OCPCUTOFF_REQ[0].CHK_DATE", chkDate);
						// call调用
						ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
						PubUtil.dtaCall("MLPP_OUTPUT", "OcpCutOff");
						othNoticeDO.setStat(OthNoticeDO.STAT_NOTICE_SUCC);
						othNoticeDO.setRetCode(CommUtil.SUCCESS_CODE);
						othNoticeDO.setRetMsg("通知成功");
					} catch (Exception e) {
						e.printStackTrace(BaseLog.getExpOut());
						if (e instanceof BaseException) {
							othNoticeDO.setRetCode(((BaseException) e).getErrorCode());
							othNoticeDO.setRetMsg(((BaseException) e).getErrorDesc());
						} else {
							othNoticeDO.setRetMsg(e.getMessage().substring(0, 256));
						}

					} finally {
						othNoticeDO.setProcNum(othNoticeDO.getProcNum() + 1);
						othNoticeDO.setLockStat(OthNoticeDO.LOCK_STAT_NO);
						whereOthNoticeDO.setBusiNo(othNoticeDO.getBusiNo());
						OthNoticeDao.getInstance().updateOthNotice(othNoticeDO, whereOthNoticeDO);
					}
				}
			}
		}

	}

}
