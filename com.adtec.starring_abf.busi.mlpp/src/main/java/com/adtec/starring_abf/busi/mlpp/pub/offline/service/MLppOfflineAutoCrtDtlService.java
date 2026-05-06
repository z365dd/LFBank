package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineAutoCrtDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineAutoCrtDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import org.springframework.beans.BeanUtils;

public class MLppOfflineAutoCrtDtlService {
	// 单例模式
	private static MLppOfflineAutoCrtDtlService inst = null;

	private MLppOfflineAutoCrtDtlService() {
	}

	public static synchronized MLppOfflineAutoCrtDtlService getInstance() {
		if (inst == null) {
			inst = new MLppOfflineAutoCrtDtlService();
		}
		return inst;
	}

	public MLppOfflineAutoCrtDtlResDTO autoCrtDtl(MLppOfflineAutoCrtDtlReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppOfflineAutoCrtDtlResDTO resDTO = new MLppOfflineAutoCrtDtlResDTO();
		boolean crtTabFlg = false;
		boolean crtTaskFlg = false;
		boolean succFlg = false;
		String tmpTable = OfflineDtlDO.TABLE_NAME + "_" + LppsUtils.getPlatSeq();
		OfflineCtrlDO offlineCtrlDO = null;
		try {
			// 1、 检查对应账单周期是否存在。
			offlineCtrlDO = autoCrtDtlChk(reqDTO);
			crtTaskFlg = true;
			// 2、根据账单周期数据重新生成明细。
			// 2.1生成临时表
			String sql = String.format("CREATE TABLE %s AS SELECT * FROM %s WHERE 1=2", tmpTable,
					OfflineDtlDO.TABLE_NAME);
			TrcLog.info(logFile, sql);
			int num = DBUtil.executeCreate(sql);
			crtTabFlg = true;
			// 2.2 将上次账单明细导入临时表
			String sqlWhere = String.format(" BUSI_NO='%s' AND PROJ_NAME='%s' AND OWE_MONTH='%s'",
					offlineCtrlDO.getBusiNo(), offlineCtrlDO.getProjName(), reqDTO.getLastTranDate());
			sql = String.format("INSERT INTO %s SELECT * FROM %s WHERE %s", tmpTable, OfflineDtlDO.TABLE_NAME,
					sqlWhere);
			TrcLog.info(logFile, sql);
			num = DBUtil.executeInsert(sql);
			TrcLog.info(logFile, "插入临时表数据条数:" + num);
			// 2.3将临时表明细数据状态和账单周期进行修改。
			sql = String.format(
					"UPDATE %s SET OWE_MONTH='%s', STAT='00', CRT_DATE='%s',PLAT_DATE='', PLAT_SEQ='', CLR_DATE='', CLR_FLG='N',LOCK_STAT='N',RET_CODE='', RET_MSG='', STR_DATE='%s',END_DATE='%s' WHERE %s",
					tmpTable, reqDTO.getOweMonth(), PubUtil.getPlatDate(),reqDTO.getStrDate(),reqDTO.getEndDate(), sqlWhere);
			TrcLog.info(logFile, sql);
			num = DBUtil.executeUpdate(sql);
			TrcLog.info(logFile, "更新临时表数据条数:" + num);
			// 2.4 将明细数据从临时表导入明细表。
			sql = String.format("INSERT INTO %s SELECT * FROM %s", OfflineDtlDO.TABLE_NAME, tmpTable);
			TrcLog.info(logFile, sql);
			num = DBUtil.executeInsert(sql);
			// 2.5删除临时表。
			sql = "DROP TABLE " + tmpTable;
			num = DBUtil.executeDrop(sql);
			TrcLog.info(logFile, "删除临时表：" + sql);
			// 3.更新批次任务.
			offlineCtrlDO.setStat(OfflineCtrlDO.STAT_SUCC);
			offlineCtrlDO.setLockStat("N");
			OfflineCtrlDO offlineCtrlDO1 = new OfflineCtrlDO();
			BeanUtils.copyProperties(offlineCtrlDO, offlineCtrlDO1);
			offlineCtrlDO1.setLockStat("Y");
			OfflineCtrlDao.getInstance().updateOfflineCtrl(offlineCtrlDO, offlineCtrlDO1);

			// 汇总插入总笔数和总金额。
			OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
			whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
			whereOfflineDtlDO.setProjName(reqDTO.getProjName());
			whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
			List<Map<String, Object>> lists = OfflineDtlDao.getInstance().countOfflineDtl(whereOfflineDtlDO);
			if (lists.size() > 0) {
				Map<String, Object> map = lists.get(0);
				if (map.get("TOT_NUM") != null) {
					long totNum = Long.parseLong("" + map.get("TOT_NUM"));
					resDTO.setTotNum(totNum);
				}
				if (map.get("TOT_AMT") != null) {
					double totAmt = Double.parseDouble("" + map.get("TOT_AMT"));
					resDTO.setTotAmt(totAmt);
				}
			}

			DBUtil.commit();

			succFlg = true;
		} catch (Exception e) {
			DBUtil.rollback();
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		} finally {
			// ddl语句不能回滚，手动进行处理。
			if (!succFlg) {
				if (crtTabFlg) {
					try {
						String sql = "DROP TABLE " + tmpTable;
						DBUtil.executeDrop(sql);
					} catch (Exception e2) {
						TrcLog.info(logFile, "删除临时表%s异常", tmpTable);
					}

				}

				if (crtTaskFlg && offlineCtrlDO != null) {
					try {
						OfflineCtrlDao.getInstance().deleteOfflineCtrlDO(offlineCtrlDO);
						DBUtil.commit();
					} catch (Exception e2) {
						TrcLog.info(logFile, "删除数据异常");
					}
				}
			}

		}

		return resDTO;
	}

	/**
	 * 前置检查
	 * 
	 * @param reqDTO
	 * @return
	 */
	public OfflineCtrlDO autoCrtDtlChk(MLppOfflineAutoCrtDtlReqDTO reqDTO) {
		OfflineCtrlDao instance = OfflineCtrlDao.getInstance();
		OfflineCtrlDO whereOfflineCtrlDO = new OfflineCtrlDO();
		whereOfflineCtrlDO.setBusiNo(reqDTO.getBusiNo());
		whereOfflineCtrlDO.setProjName(reqDTO.getProjName());
		OfflineCtrlDO offlineCtrlDO = null;
		if (!StringTool.isNullOrEmpty(reqDTO.getLastTranDate())) {
			whereOfflineCtrlDO.setOweMonth(reqDTO.getLastTranDate());
			// 检查老账单批次是否存在
			offlineCtrlDO = instance.getOfflineCtrlDO(whereOfflineCtrlDO);
		} else {
			List<OfflineCtrlDO> lists = instance.listOfflineCtrlDOPage(whereOfflineCtrlDO, 1, 1);
			if (lists.size() > 0) {
				offlineCtrlDO = lists.get(0);
				reqDTO.setLastTranDate(offlineCtrlDO.getOweMonth());
			}
		}
		if (offlineCtrlDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "不存在已导入账单，无法自动生成账单。");
		}

		// 检查新账单是否存在。
		whereOfflineCtrlDO.setOweMonth(reqDTO.getOweMonth());
		OfflineCtrlDO nofflineCtrlDO2 = instance.getOfflineCtrlDO(whereOfflineCtrlDO);
		if (nofflineCtrlDO2 != null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
					"新账单周期[" + whereOfflineCtrlDO.getOweMonth() + "]已存在，无法新增");
		}
		// 检查新账单明细是存在。
		OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
		whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
		whereOfflineDtlDO.setProjName(reqDTO.getProjName());
		whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
		Map<String, Object> map = OfflineDtlDao.getInstance().getTotDtl(whereOfflineDtlDO);
		if (map.get("TOT_NUM") != null) {
			long totNum = Long.parseLong("" + map.get("TOT_NUM"));
			if (totNum > 0) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
						"新账单周期[" + whereOfflineCtrlDO.getOweMonth() + "]已存在账单明细，无法新增");
			}
		}

		// 检查旧账单是否存在明细。
		whereOfflineDtlDO.setOweMonth(offlineCtrlDO.getOweMonth());
		map = OfflineDtlDao.getInstance().getTotDtl(whereOfflineDtlDO);
		if (map.get("TOT_NUM") != null) {
			long totNum = Long.parseLong("" + map.get("TOT_NUM"));
			if (totNum == 0) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
						"原账单周期[" + whereOfflineCtrlDO.getOweMonth() + "]不存在账单明细，无法新增");
			}
		} else {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
					"获取原账单周期[" + whereOfflineCtrlDO.getOweMonth() + "]缴费明细异常，无法新增");
		}
		// 生成新的批次记录。
		OfflineCtrlDO newOfflineCtrlDO = new OfflineCtrlDO();
		newOfflineCtrlDO.setBusiNo(reqDTO.getBusiNo());
		newOfflineCtrlDO.setProjName(reqDTO.getProjName());
		newOfflineCtrlDO.setBusiName(offlineCtrlDO.getBusiName());
		newOfflineCtrlDO.setBusiTp(offlineCtrlDO.getBusiTp());
		newOfflineCtrlDO.setProjDesc(offlineCtrlDO.getProjDesc());
		newOfflineCtrlDO.setProjTp(offlineCtrlDO.getProjTp());
		newOfflineCtrlDO.setProcNum(0);
		newOfflineCtrlDO.setCrtDate(PubUtil.getPlatDate());
		newOfflineCtrlDO.setOweMonth(reqDTO.getOweMonth());
		newOfflineCtrlDO.setLockStat("Y");
		newOfflineCtrlDO.setStat(OfflineCtrlDO.STAT_DOING);
		newOfflineCtrlDO.setStrDate(reqDTO.getStrDate());
		newOfflineCtrlDO.setEndDate(reqDTO.getEndDate());
		instance.insertOfflineCtrl(newOfflineCtrlDO);
		return newOfflineCtrlDO;
	}

}
