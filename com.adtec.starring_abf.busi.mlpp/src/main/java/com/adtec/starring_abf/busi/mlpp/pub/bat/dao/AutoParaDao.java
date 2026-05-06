package com.adtec.starring_abf.busi.mlpp.pub.bat.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.AutoParaDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : AutoParaDao
 * 功能说明: 自动批量配置表
 */
public class AutoParaDao {

	private static final String TABLE_NAME = "T_MLPP_AUTO_PARA";

	private static AutoParaDao inst = null;

	public static synchronized AutoParaDao getInstance() {

		if (inst == null) {
			inst = new AutoParaDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public AutoParaDO getAutoParaDO(String busiNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", busiNo);

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, busiNo);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		AutoParaDO autoParaDO = new AutoParaDO((Map<String, Object>) resList.get(1));
		return autoParaDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertAutoPara(AutoParaDO autoParaDO) {

		String logFile = PubUtil.getLogFile();
		try {
			autoParaDO.setLastUptTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
			autoParaDO.toDataPool(0);
			IBaseDos dos = DBUtil.getIBaseDos();
			dos.insert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			TrcLog.info(logFile, autoParaDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateAutoPara(AutoParaDO uptAutoParaDO, AutoParaDO whereAutoParaDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereAutoParaDO.getBusiNo());
		sqlWhere.append(" AND BAT_TP=#{WHERE_BAT_TP,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BAT_TP", whereAutoParaDO.getBatTp());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptAutoParaDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getTaskTp())) { // 业务名称
			sqlUpdate.append(", TASK_TP=#{TASK_TP,jdbcType=VARCHAR}");
			map.put("TASK_TP", uptAutoParaDO.getTaskTp());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getClrTp())) { // 业务名称
			sqlUpdate.append(", CLR_TP=#{CLR_TP,jdbcType=VARCHAR}");
			map.put("CLR_TP", uptAutoParaDO.getClrTp());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getBatTp())) { // 业务名称
			sqlUpdate.append(", BAT_TP=#{BAT_TP,jdbcType=VARCHAR}");
			map.put("BAT_TP", uptAutoParaDO.getBatTp());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getStrTime())) { // 开始时间
			sqlUpdate.append(", STR_TIME=#{STR_TIME,jdbcType=VARCHAR}");
			map.put("STR_TIME", uptAutoParaDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getEndTime())) { // 结束时间
			sqlUpdate.append(", END_TIME=#{END_TIME,jdbcType=VARCHAR}");
			map.put("END_TIME", uptAutoParaDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getPlatDate())) { // 平台日期
			sqlUpdate.append(", PLAT_DATE=#{PLAT_DATE,jdbcType=VARCHAR}");
			map.put("PLAT_DATE", uptAutoParaDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getNoteFlg())) { // 0-否1-是通知第三方批次结果标志
			sqlUpdate.append(", NOTE_FLG=#{NOTE_FLG,jdbcType=VARCHAR}");
			map.put("NOTE_FLG", uptAutoParaDO.getNoteFlg());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getReqTp())) { // 0-文件1-报文自动获取文件的方式
			sqlUpdate.append(", REQ_TP=#{REQ_TP,jdbcType=VARCHAR}");
			map.put("REQ_TP", uptAutoParaDO.getReqTp());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getNoteTp())) { // 0-文件1-文件+报文通知第三方批次结果的方式
			sqlUpdate.append(", NOTE_TP=#{NOTE_TP,jdbcType=VARCHAR}");
			map.put("NOTE_TP", uptAutoParaDO.getNoteTp());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getFileName())) { // 自动批量获取文件的名称
			sqlUpdate.append(", FILE_NAME=#{FILE_NAME,jdbcType=VARCHAR}");
			map.put("FILE_NAME", uptAutoParaDO.getFileName());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getRsltFileName())) { // 0-未处理1-处理中
			sqlUpdate.append(", RSLT_FILE_NAME=#{RSLT_FILE_NAME,jdbcType=VARCHAR}");
			map.put("RSLT_FILE_NAME", uptAutoParaDO.getRsltFileName());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getProcStat())) { // 0-未处理1-处理中
			sqlUpdate.append(", PROC_STAT=#{PROC_STAT,jdbcType=VARCHAR}");
			map.put("PROC_STAT", uptAutoParaDO.getProcStat());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getBatNo())) { // 批次号
			sqlUpdate.append(", BAT_NO=#{BAT_NO,jdbcType=VARCHAR}");
			map.put("BAT_NO", uptAutoParaDO.getBatNo());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getSys())) { // 存放第三方渠道号
			sqlUpdate.append(", SYS=#{SYS,jdbcType=VARCHAR}");
			map.put("SYS", uptAutoParaDO.getSys());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getRegTime())) { // 登记时间
			sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
			map.put("REG_TIME", uptAutoParaDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getShortRmrk())) { // 存放文件搜索的正则表达式
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptAutoParaDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptAutoParaDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptAutoParaDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptAutoParaDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getFileEncoding())) { // DAC
			sqlUpdate.append(", FILE_ENCODING=#{FILE_ENCODING,jdbcType=VARCHAR}");
			map.put("FILE_ENCODING", uptAutoParaDO.getFileEncoding());
		}
		if (!StringTool.isNullOrEmpty(uptAutoParaDO.getFileSplit())) { // DAC
			sqlUpdate.append(", FILE_SPLIT=#{FILE_SPLIT,jdbcType=VARCHAR}");
			map.put("FILE_SPLIT", uptAutoParaDO.getFileSplit());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		TrcLog.log(logFile, "sql:" + sql);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptAutoParaDO.toString());
			TrcLog.info(logFile, whereAutoParaDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_UPDATE, e, TABLE_NAME + "更新失败");
		}
		int iRet = (int) resList.get(0);
		TrcLog.info(logFile, "更新表记录[" + iRet + "]条");
		if (iRet == 0) {
			TrcLog.error(logFile, "表无对应记录");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, TABLE_NAME + "无对应记录");
		}
		return iRet;
	}

	/**
	 * 获取自动批量配置列表
	 * 
	 * @param autoParaDo
	 * @param tp         1:当前日期前的记录
	 * @return List<AutoParaDO>
	 * @throws Exception
	 */
//	public List<AutoParaDO> listAutoPara(AutoParaDO autoParaDo, String tp) throws Exception {
//		String busiNo = autoParaDo.getBusiNo();
//
//		List<AutoParaDO> autoParaDOList = new ArrayList<AutoParaDO>();
//		if (!StringTool.isNullOrEmpty(busiNo)) {
//			AutoParaDO doTemp = AutoParaDao.getInstance().getAutoParaDO(busiNo);
//			if (doTemp != null) {
//				autoParaDOList.add(doTemp);
//			}
//		} else {
//			Map<String, Object> map = new HashMap<>();
//			String sqlWhere = " 1=1 ";
//			String procStat = autoParaDo.getProcStat();
//			if (!StringTool.isNullOrEmpty(procStat)) {
//				sqlWhere = sqlWhere + " AND PROC_STAT='" + procStat + "' ";
//				map.put("WHERE_PROC_STAT", procStat);
//			}
//			if (AutoParaDO.TP_PRE_PLAT_DATE.equals(tp)) {
//				String platDate = autoParaDo.getPlatDate();
//				sqlWhere = sqlWhere + " AND PLAT_DATE <='" + platDate + "' ";
//				map.put("WHERE_PLAT_DATE", platDate);
//			}
//			sqlWhere = sqlWhere + " ORDER BY LAST_UPT_TIME ASC ";
//			String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + sqlWhere;
//			TrcLog.log(PubUtil.getLogFile(), "sql=[" + sql + "]");
//
//			List<Object> resList = null;
//			try {
//				resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
//			} catch (Exception e) {
//				String sqlStat = DBUtil.getSQLState(e);
//				int sqlCode = DBUtil.getErrCode(e);
//				TrcLog.error(PubUtil.getLogFile(), "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
//				e.printStackTrace(BaseLog.getExpOut());
//				throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
//			}
//
//			int rec = (int) resList.get(0);
//			if (rec == 0) {
//				return autoParaDOList;
//			}
//			for (int iNum = 0; iNum < rec; iNum++) {
//				autoParaDOList.add(new AutoParaDO((Map<String, Object>) resList.get(iNum + 1)));
//			}
//		}
//		return autoParaDOList;
//	}

	/**
	 * 获取所有待处理的任务
	 * 
	 * @param autoParaDo
	 * @return
	 * @throws Exception
	 */
	public List<AutoParaDO> listAutoPara(AutoParaDO autoParaDo) throws Exception {

		List<AutoParaDO> autoParaDOList = new ArrayList<AutoParaDO>();
		try {
			// 获取当前两位日期
			String date = autoParaDo.getPlatDate().substring(6);

			// 获取当日可以处理的任务列表
			String sql = String.format(
					"SELECT * FROM %s WHERE (BAT_TP='1' AND PROC_DATE_PARA_VAL LIKE '%%%s%%' AND ( PROC_STAT = '0' OR( PROC_STAT = '1' AND PLAT_DATE!='%s')) )"
							+ " OR ( BAT_TP='2' AND PROC_DATE_PARA_VAL = '%s' AND PROC_STAT = '0')",
					TABLE_NAME, date, autoParaDo.getPlatDate(), autoParaDo.getPlatDate());

			int rec = DBUtil.executeSelect(sql, TABLE_NAME);
			for (int i = 0; i < rec; i++) {
				autoParaDOList.add(new AutoParaDO(i));
			}

		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(PubUtil.getLogFile(), "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}

		return autoParaDOList;
	}

	/*
	 * list获取表记录
	 */
	public List<AutoParaDO> listAutoParaDO(AutoParaDO whereAutoParaDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereAutoParaDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<AutoParaDO> autoParaDOList = new ArrayList<AutoParaDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return autoParaDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			autoParaDOList.add(new AutoParaDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return autoParaDOList;
	}

	public int updateAutoParaForLockStat(AutoParaDO autoParaDO, String lockStat, String platDate) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(" AND BUSI_NO='%s' AND TASK_TP='%s' AND BAT_TP='%s' AND (DAC IS NULL OR DAC ='%s' ) AND ( PROC_STAT!='1' OR (PROC_STAT = '1' AND PLAT_DATE!='%s')) ",
				autoParaDO.getBusiNo(), autoParaDO.getTaskTp(), autoParaDO.getBatTp(), AutoParaDO.NOT_LOCK_STAT, platDate);

		String sql = String.format("UPDATE %s SET " + "DAC='%s' " + " WHERE 1=1 %s  ", TABLE_NAME, lockStat, sqlWhere);

		TrcLog.log(logFile, "sql=[" + sql + "]");
		IBaseDos dos = DBUtil.getIBaseDos();
		int rec;
		try {
			rec = dos.executeSql(Sql.UPDATE, sql, null);
			DBUtil.commit();
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
		return rec;
	}
	public int updateAutoParaForUnLockStat(AutoParaDO autoParaDO) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(" AND BUSI_NO='%s' AND TASK_TP='%s' AND BAT_TP='%s'",
				autoParaDO.getBusiNo(), autoParaDO.getTaskTp(), autoParaDO.getBatTp());

		String sql = String.format("UPDATE %s SET " + "DAC='%s' " + " WHERE 1=1 %s  ", TABLE_NAME, AutoParaDO.NOT_LOCK_STAT, sqlWhere);

		TrcLog.log(logFile, "sql=[" + sql + "]");
		IBaseDos dos = DBUtil.getIBaseDos();
		int rec;
		try {
			rec = dos.executeSql(Sql.UPDATE, sql, null);
			DBUtil.commit();
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
		return rec;
	}

}
