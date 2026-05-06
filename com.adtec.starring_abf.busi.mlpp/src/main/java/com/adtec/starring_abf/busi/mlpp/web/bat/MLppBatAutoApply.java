package com.adtec.starring_abf.busi.mlpp.web.bat;

import java.util.List;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.AutoParaDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.AutoParaDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：MLppBatApply.java<br>
 * 功能说明：批量申请<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月14日上午9:57:59<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月14日 yangjqa 创建<br>
 */
public class MLppBatAutoApply extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();

		// 获取自动批量配置列表
		TrcLog.log(logFile, "====开始获取自动批量配置列表====");
		AutoParaDO autoParaDo = new AutoParaDO();
		String platDate = PubUtil.getPlatDate();
		autoParaDo.setPlatDate(platDate);
		List<AutoParaDO> list = AutoParaDao.getInstance().listAutoPara(autoParaDo);
		for (int i = 0; i < list.size(); i++) {
			try {
				autoParaDo = list.get(i);
				// 判断是否到了开始时间。
				TrcLog.info(logFile, "自动任务配置的开始时间" + autoParaDo.getStrTime());

				String time = LppsUtils.getDateTimeByFmt("HHmmss");
				TrcLog.info(logFile, "当前时间" + time);
				if (!StringTool.isNullOrEmpty(autoParaDo.getStrTime())) {
					if (autoParaDo.getStrTime().compareTo(time) > 0) {
						TrcLog.info(logFile, "任务开始时间未到，等下一次进行处理");
						continue;
					}
				}
				if (!StringTool.isNullOrEmpty(autoParaDo.getEndTime())) {
					if (autoParaDo.getEndTime().compareTo(time) < 0) {
						TrcLog.info(logFile, "任务已超过结束时间，暂不处理");
						continue;
					}
				}
				// 锁定任务。
				int rec = AutoParaDao.getInstance().updateAutoParaForLockStat(autoParaDo, AutoParaDO.LOCK_STAT,
						platDate);
				if (rec < 1) {
					continue;
				}

				instAutoTask(autoParaDo);
			} catch (Exception e) {
				TrcLog.error(logFile, "登记批量任务失败[" + MLppUtil.getExceptionAllinformation(e) + "]");
			}
		}

	}

	// 登记自动批量任务
	public void instAutoTask(AutoParaDO autoParaDo) {
		try {
			LocalHeadUtil.setBusiNo(autoParaDo.getBusiNo());
			TrcLog.log(PubUtil.getLogFile(), autoParaDo.toString());
			// 登记对应批量控制表
			BatCtrlDO batCtrlDO = new BatCtrlDO();
			batCtrlDO.setPlatDate(PubUtil.getPlatDate());
			// 批次号,
//			batCtrlDO.setBatNo(SeqUtil.getOutSysSeq(ParaTechDO.getMLppBatSeqCrtId()));
			// 规则后续替换
			batCtrlDO.setBatNo(LppsUtils.getLfBankSeq());
			batCtrlDO.setBusiNo(autoParaDo.getBusiNo());
			batCtrlDO.setBusiName(autoParaDo.getBusiName());
			batCtrlDO.setReqFileName(autoParaDo.getFileName());
			batCtrlDO.setTaskTp(autoParaDo.getTaskTp());

			batCtrlDO.setStat(BatConst.CTRL_STAT_INIT);
			batCtrlDO.setTotNum(0);
			batCtrlDO.setTotAmt(0.00);
			batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
			batCtrlDO.setNoteFlg(autoParaDo.getNoteFlg());
			batCtrlDO.setNoteTp(autoParaDo.getNoteTp());
			batCtrlDO.setReqTp(autoParaDo.getReqTp());

			batCtrlDO.setFileEncoding(autoParaDo.getFileEncoding());
			batCtrlDO.setClrTp(autoParaDo.getClrTp());
			batCtrlDO.setFileSplit(autoParaDo.getFileSplit());
			// 赋值过度账户, 根据业务编号，获取规则id（表T_PIP_RULE_RELAT）
			// ，再用规则id查询T_PIP_CLR_MERT_ACCT获取内部户和单位账户

			ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
			batCtrlDO.setIntrmAcctFlg(paraEntrDO.getIntrmAcctFlg());
			batCtrlDO.setIntrmAcct(paraEntrDO.getIntrmAcct());// 转入账户
			batCtrlDO.setIntrmAcctName(paraEntrDO.getIntrmAcctName());// 转入账号名称
			batCtrlDO.setEntrAcct(paraEntrDO.getEntrAcct());// 转入账户
			batCtrlDO.setEntrAcctName(paraEntrDO.getEntrAcctName());// 转入账号名称
			batCtrlDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
			BatCtrlDao.getInstance().insertBatCtrl(batCtrlDO);
			// 登记成功，更新参数表为已处理，平台日期为当前日期
			autoParaDo.setPlatDate(batCtrlDO.getPlatDate());
			autoParaDo.setProcStat(AutoParaDO.PROC_STAT_PROC);
			autoParaDo.setBatNo(batCtrlDO.getBatNo());
			autoParaDo.setDac(AutoParaDO.NOT_LOCK_STAT);

			AutoParaDO whereAutoParaDO = new AutoParaDO();
			whereAutoParaDO.setBusiNo(autoParaDo.getBusiNo());
			whereAutoParaDO.setProcStat(autoParaDo.getProcStat());
			whereAutoParaDO.setBatTp(autoParaDo.getBatTp());
			AutoParaDao.getInstance().updateAutoPara(autoParaDo, whereAutoParaDO);
			DBUtil.commit();
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			DBUtil.rollback();
			throw e;
		} finally {
			// 释放一下锁。
			autoParaDo.setDac(AutoParaDO.NOT_LOCK_STAT);
			AutoParaDao.getInstance().updateAutoParaForUnLockStat(autoParaDo);
		}
	}

}
