package com.adtec.starring_abf.busi.mlpp.pub.offline.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineProjDao
 * 功能说明: 脱机缴费项目表
 */
public class OfflineProjDao {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_PROJ";
	private static final String B_TABLE_NAME = "T_PIP_BUSI";
	private static final String E_TABLE_NAME = "T_PIP_ENTR";
	public static final String OPER_INST = "1";
	public static final String OPER_UPT = "2";
	public static final String OPER_DEL = "3";

	private static OfflineProjDao inst = null;

	public static synchronized OfflineProjDao getInstance() {

		if (inst == null) {
			inst = new OfflineProjDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public OfflineProjDO getOfflineProjDO(OfflineProjDO whereOfflineProjDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineProjDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineProjDO.getProjName());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineProjDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		OfflineProjDO offlineProjDO = new OfflineProjDO((Map<String, Object>) resList.get(1));
		return offlineProjDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertOfflineProj(OfflineProjDO offlineProjDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(offlineProjDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", offlineProjDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", offlineProjDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getBusiTp())) {// 业务类型
			sqlField.append(" BUSI_TP,");
			sqlVaule.append("#{BUSI_TP,jdbcType=VARCHAR},");
			map.put("BUSI_TP", offlineProjDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getProjNo())) {// 暂未使用
			sqlField.append(" PROJ_NO,");
			sqlVaule.append("#{PROJ_NO,jdbcType=VARCHAR},");
			map.put("PROJ_NO", offlineProjDO.getProjNo());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getProjName())) {// 收费名称
			sqlField.append(" PROJ_NAME,");
			sqlVaule.append("#{PROJ_NAME,jdbcType=VARCHAR},");
			map.put("PROJ_NAME", offlineProjDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getProjDesc())) {// 收费描述
			sqlField.append(" PROJ_DESC,");
			sqlVaule.append("#{PROJ_DESC,jdbcType=VARCHAR},");
			map.put("PROJ_DESC", offlineProjDO.getProjDesc());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getProjTp())) {// 00-非自主录入 01-自主录入
			sqlField.append(" PROJ_TP,");
			sqlVaule.append("#{PROJ_TP,jdbcType=VARCHAR},");
			map.put("PROJ_TP", offlineProjDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getOweMonth())) {
			sqlField.append(" OWE_MONTH,");
			sqlVaule.append("#{OWE_MONTH,jdbcType=VARCHAR},");
			map.put("OWE_MONTH", offlineProjDO.getOweMonth());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getStat())) {// 00-无效01-有效(默认）
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", offlineProjDO.getStat());
		}
		sqlField.append(" AMT,"); // 默认0
		sqlVaule.append("#{AMT,jdbcType=DOUBLE},");
		map.put("AMT", offlineProjDO.getAmt());
		if (!StringTool.isNullOrEmpty(offlineProjDO.getCrtDate())) {// 创建日期
			sqlField.append(" CRT_DATE,");
			sqlVaule.append("#{CRT_DATE,jdbcType=VARCHAR},");
			map.put("CRT_DATE", offlineProjDO.getCrtDate());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getStrDate())) {// 开始日期
			sqlField.append(" STR_DATE,");
			sqlVaule.append("#{STR_DATE,jdbcType=VARCHAR},");
			map.put("STR_DATE", offlineProjDO.getStrDate());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getEndDate())) {// 结束日期
			sqlField.append(" END_DATE,");
			sqlVaule.append("#{END_DATE,jdbcType=VARCHAR},");
			map.put("END_DATE", offlineProjDO.getEndDate());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", offlineProjDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", offlineProjDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", offlineProjDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineProjDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", offlineProjDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "offlineProjDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, offlineProjDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateOfflineProj(OfflineProjDO uptOfflineProjDO, OfflineProjDO whereOfflineProjDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", uptOfflineProjDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_ORIG_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_ORIG_PROJ_NAME", uptOfflineProjDO.getProjName());



		sqlUpdate.append(" SET PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineProjDO.getProjName());

		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjDesc())) { // 业务名称
			sqlUpdate.append(", PROJ_DESC=#{PROJ_DESC,jdbcType=VARCHAR}");
			map.put("PROJ_DESC", whereOfflineProjDO.getProjDesc());
		}

		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, whereOfflineProjDO.toString());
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

	/*
	 * list获取表记录
	 */
	public List<OfflineProjDO> listOfflineProjDO(OfflineProjDO whereOfflineProjDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineProjDO.getBusiNo());

		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineProjDO.getProjName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH =#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_OWE_MONTH", whereOfflineProjDO.getOweMonth());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_TP", whereOfflineProjDO.getProjTp());
		}
		sqlWhere.append(" ORDER BY LAST_UPT_TIME DESC");

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineProjDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineProjDO> offlineProjDOList = new ArrayList<OfflineProjDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineProjDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineProjDOList.add(new OfflineProjDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineProjDOList;
	}

	/**
	 * 删除记录
	 * 
	 * @param whereOfflineProjDO
	 * @return
	 */
	public int deleteOfflineProjDO(OfflineProjDO whereOfflineProjDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineProjDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineProjDO.getProjName());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineProjDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineProjDO> offlineProjDOList = new ArrayList<OfflineProjDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	public List<OfflineProjDO> listOfflineProjDOPage(OfflineProjDO whereOfflineProjDO, long page, long size) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineProjDO.getBusiNo());

		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineProjDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_TP", whereOfflineProjDO.getProjTp());
		}

		sqlWhere.append(" ORDER BY CRT_DATE DESC, PROJ_NAME ");

//		long max = page * size;
//		long min = max - size;
//		String sql = String.format("SELECT * FROM %s %s limit %d, %d ", TABLE_NAME, sqlWhere.toString(), min, max);
		String sql = String.format("SELECT * FROM %s %s ", TABLE_NAME, sqlWhere.toString());
		List<Object> resList = null;
		try {
			int reqRecNum = (int) AppHeadUtil.getReqRecNum();
			int strRecSer = (int) AppHeadUtil.getStrRecSer();
			int start = (strRecSer - 1) * reqRecNum + 1;
			int end = start + reqRecNum - 1;
			resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
//			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineProjDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineProjDO> offlineProjDOList = new ArrayList<OfflineProjDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineProjDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineProjDOList.add(new OfflineProjDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineProjDOList;
	}

	public Map<String, Object> getTotDtlNum(OfflineProjDO whereOfflineProjDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineProjDO.getBusiNo());

		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineProjDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineProjDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_TP", whereOfflineProjDO.getProjTp());
		}
		String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM %s %s", TABLE_NAME, sqlWhere.toString());
		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineProjDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return null;
		}

		Map<String, Object> object = (Map<String, Object>) resList.get(1);
		return object;
	}

	/**
	 * 获取该商户是否支持拆分支付
	 * @param whereOfflineDtlDO
	 * @return
	 */
	public Map<String,Object> getSepaFlg(OfflineDtlDO whereOfflineDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());


		String sql = String.format("SELECT B.LONG_RMRK AS FLG FROM %s A INNER JOIN %s B ON A.ENTR_NO = B.ENTR_NO %s", B_TABLE_NAME, E_TABLE_NAME,sqlWhere.toString());
		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return null;
		}

		Map<String, Object> item = (Map<String, Object>) resList.get(1);
		return item;
	}
}
