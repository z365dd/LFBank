package com.adtec.starring_abf.busi.mlpp.pub.buscard.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardWhiteDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : WhiteDao
 * 功能说明: 公交押金白名单表
 */
public class BusCardWhiteDao {

	private static final String TABLE_NAME = "T_BUSCARD_WHITE";

	private static BusCardWhiteDao inst = null;

	public static synchronized BusCardWhiteDao getInstance() {

		if (inst == null) {
			inst = new BusCardWhiteDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public BusCardWhiteDO getWhiteDOByAcct(BusCardWhiteDO whereWhiteDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
		map.put("WHERE_ACCT", whereWhiteDO.getAcct());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereWhiteDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		BusCardWhiteDO whiteDO = new BusCardWhiteDO((Map<String, Object>) resList.get(1));
		return whiteDO;
	}

	public BusCardWhiteDO getWhiteDOByAcct(String acct) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
		map.put("WHERE_ACCT", acct);

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		BusCardWhiteDO whiteDO = new BusCardWhiteDO((Map<String, Object>) resList.get(1));
		return whiteDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertWhite(BusCardWhiteDO whiteDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(whiteDO.getAcct())) {// 账号
			sqlField.append(" ACCT,");
			sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
			map.put("ACCT", whiteDO.getAcct());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getAcctName())) {// 账户名称
			sqlField.append(" ACCT_NAME,");
			sqlVaule.append("#{ACCT_NAME,jdbcType=VARCHAR},");
			map.put("ACCT_NAME", whiteDO.getAcctName());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getAppId())) {// 应用标识号
			sqlField.append(" APP_ID,");
			sqlVaule.append("#{APP_ID,jdbcType=VARCHAR},");
			map.put("APP_ID", whiteDO.getAppId());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getCertTp())) {// 证件类型
			sqlField.append(" CERT_TP,");
			sqlVaule.append("#{CERT_TP,jdbcType=VARCHAR},");
			map.put("CERT_TP", whiteDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getCertNo())) {// 证件号码
			sqlField.append(" CERT_NO,");
			sqlVaule.append("#{CERT_NO,jdbcType=VARCHAR},");
			map.put("CERT_NO", whiteDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getCustNo())) {// 客户号
			sqlField.append(" CUST_NO,");
			sqlVaule.append("#{CUST_NO,jdbcType=VARCHAR},");
			map.put("CUST_NO", whiteDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getStat())) {// Y-有效N-无效
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", whiteDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getCrtDate())) {// 创建日期
			sqlField.append(" CRT_DATE,");
			sqlVaule.append("#{CRT_DATE,jdbcType=VARCHAR},");
			map.put("CRT_DATE", whiteDO.getCrtDate());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(whiteDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", whiteDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", whiteDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(whiteDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", whiteDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "whiteDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whiteDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateWhite(BusCardWhiteDO uptWhiteDO, BusCardWhiteDO whereWhiteDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
		map.put("WHERE_ACCT", whereWhiteDO.getAcct());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptWhiteDO.getAcctName())) { // 账户名称
			sqlUpdate.append(", ACCT_NAME=#{ACCT_NAME,jdbcType=VARCHAR}");
			map.put("ACCT_NAME", uptWhiteDO.getAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getAppId())) { // 应用标识号
			sqlUpdate.append(", APP_ID=#{APP_ID,jdbcType=VARCHAR}");
			map.put("APP_ID", uptWhiteDO.getAppId());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getCertTp())) { // 证件类型
			sqlUpdate.append(", CERT_TP=#{CERT_TP,jdbcType=VARCHAR}");
			map.put("CERT_TP", uptWhiteDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getCertNo())) { // 证件号码
			sqlUpdate.append(", CERT_NO=#{CERT_NO,jdbcType=VARCHAR}");
			map.put("CERT_NO", uptWhiteDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getCustNo())) { // 客户号
			sqlUpdate.append(", CUST_NO=#{CUST_NO,jdbcType=VARCHAR}");
			map.put("CUST_NO", uptWhiteDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getStat())) { // Y-有效N-无效
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptWhiteDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getCrtDate())) { // 创建日期
			sqlUpdate.append(", CRT_DATE=#{STAT,jdbcType=VARCHAR}");
			map.put("CRT_DATE", uptWhiteDO.getCrtDate());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptWhiteDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptWhiteDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptWhiteDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptWhiteDO.getLongRmrk());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptWhiteDO.toString());
			TrcLog.info(logFile, whereWhiteDO.toString());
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
	public List<BusCardWhiteDO> listWhiteDO(BusCardWhiteDO whereWhiteDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getAcct())) {
			sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
			map.put("WHERE_ACCT", whereWhiteDO.getAcct());
		}

		if (!StringTool.isNullOrEmpty(whereWhiteDO.getCertNo())) {
			sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_CERT_NO", whereWhiteDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getCustNo())) {
			sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_CUST_NO", whereWhiteDO.getCustNo());
		}

		sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 证件号码
		map.put("WHERE_STAT", BusCardWhiteDO.STAT_VALID);

		sqlWhere.append(" ORDER BY ACCT ");
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereWhiteDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardWhiteDO> whiteDOList = new ArrayList<BusCardWhiteDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return whiteDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			whiteDOList.add(new BusCardWhiteDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return whiteDOList;
	}

	/**
	 * 翻页查询
	 * 
	 * @param whereWhiteDO
	 * @return
	 */
	public List<BusCardWhiteDO> listWhiteDOPage(BusCardWhiteDO whereWhiteDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getAcct())) {
			sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
			map.put("WHERE_ACCT", whereWhiteDO.getAcct());
		}

		if (!StringTool.isNullOrEmpty(whereWhiteDO.getCertNo())) {
			sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_CERT_NO", whereWhiteDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getCustNo())) {
			sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_CUST_NO", whereWhiteDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_STAT", whereWhiteDO.getStat());
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			int reqRecNum = (int) AppHeadUtil.getReqRecNum();
			int strRecSer = (int) AppHeadUtil.getStrRecSer();
			int start = (strRecSer - 1) * reqRecNum + 1;
			int end = start + reqRecNum - 1;
			resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
		} catch (Exception e) {
			TrcLog.info(logFile, whereWhiteDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardWhiteDO> whiteDOList = new ArrayList<BusCardWhiteDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return whiteDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			whiteDOList.add(new BusCardWhiteDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return whiteDOList;
	}

	/**
	 * 获取汇总信息
	 * 
	 * @param whereWhiteDO
	 * @return
	 */
	public Map<String, Object> countTotal(BusCardWhiteDO whereWhiteDO) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getAcct())) {
			sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
			map.put("WHERE_ACCT", whereWhiteDO.getAcct());
		}

		if (!StringTool.isNullOrEmpty(whereWhiteDO.getCertNo())) {
			sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_CERT_NO", whereWhiteDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getCustNo())) {
			sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_CUST_NO", whereWhiteDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(whereWhiteDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 证件号码
			map.put("WHERE_STAT", whereWhiteDO.getStat());
		}

		List<Object> resList = null;
		String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM %s %s ", TABLE_NAME, sqlWhere.toString());
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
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
	 * 删除
	 * 
	 * @param whereWhiteDO
	 * @return
	 */
	public int deleteWhiteDO(BusCardWhiteDO whereWhiteDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 证件号码
		map.put("WHERE_ACCT", whereWhiteDO.getAcct());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereWhiteDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardWhiteDO> whiteDOList = new ArrayList<BusCardWhiteDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
