package com.adtec.starring_abf.busi.mlpp.web.bat;

import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.service.MLppBatAutoForSmtService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：MLppBatAutoPayeeForSmt.java<br>
 * 功能说明：批量代收提交<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月14日上午9:57:59<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月14日 yangjqa 创建<br>
 */
public class MLppBatAutoForSmt extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();

		// 获取待自动处理的记录列表
		String compNo = PubUtil.getCompNo();
		String svcCode = PubUtil.getLocalSvcCode();
		int maxRecNum = PubUtil.getAutoTaskProcMaxNum(compNo, svcCode);
		int maxProcNum = PubUtil.getAutoTaskFailMaxNum(compNo, svcCode);
		String ctrlCurrStat = BatConst.CTRL_STAT_WAIT_FBAT_SMT;
		List<BatCtrlDO> batCtrlDOList = BatCtrlDao.getInstance().listBatCtrlForDeal(maxRecNum, maxProcNum,
				ctrlCurrStat);

		String currStat = "";
		// 轮询记录
		for (BatCtrlDO batCtrlDO : batCtrlDOList) {
			CLog.info(logFile, "处理开始批次号：%s批量业务", () -> batCtrlDO.getBatNo());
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

			try {
				// 21-待批量提交
				MLppBatAutoForSmtService.getInstance().autoBatCtrlForWaitFBatSmt(batCtrlDO);
				CLog.info(logFile, "%s", () -> "开始处理");
				// 成功后处理
				batCtrlDO.setProcNum(0);
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
				BatCtrlDao.getInstance().updateBatCtrl(batCtrlDO, currStat);
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
				if (e instanceof BaseException) {
					batCtrlDO.setRetCode(((BaseException) e).getErrorCode());
					batCtrlDO.setRetMsg(((BaseException) e).getErrorDesc());
				} else {
					batCtrlDO.setRetCode(CommUtil.ERROR_NORMAL);
					batCtrlDO.setRetMsg(e.getLocalizedMessage());
				}
				// 如果交易超时不累计次数。
				if (!BatConst.CTRL_STAT_HOST_REQ_TIMEOUT.equals(batCtrlDO.getStat())) {
					batCtrlDO.setProcNum(batCtrlDO.getProcNum() + 1);
				}
				batCtrlDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
				rec = BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatConst.LOCK_STAT_YES,
						BatConst.LOCK_STAT_NO, currStat);
				if (rec == 0) {
					CLog.debug(logFile, "%s", () -> "恢复记录锁失败");
					continue;
				}
				// 发送核心失败则发送告警短信
				if (BatConst.CTRL_STAT_HOST_REQ_ERR.equals(batCtrlDO.getStat()) && batCtrlDO.getProcNum() < 2) {
					String msg = String.format("生活缴费平台%s批次编号[%s]批量交易请求核心异常!", batCtrlDO.getBusiName(),
							batCtrlDO.getBatNo());
					LppsUtils.sendWarnMsg(msg, batCtrlDO.getPlatDate(), LppsUtils.getLfBankSeq());
				}
			} finally {
				DBUtil.commit();
			}
		}
	}

}
