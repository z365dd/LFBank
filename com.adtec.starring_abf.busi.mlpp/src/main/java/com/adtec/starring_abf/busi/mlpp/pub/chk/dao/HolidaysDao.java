package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.HolidaysDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : HolidaysDao
 * 功能说明: 节假日表
 */
public class HolidaysDao {

	private static final String TABLE_NAME = "T_MLPP_HOLIDAYS";

	private static HolidaysDao inst = null;

	public static synchronized HolidaysDao getInstance() {

		if (inst == null) {
			inst = new HolidaysDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public HolidaysDO getHolidaysDO(String date) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE DATE=#{WHERE_DATE,jdbcType=VARCHAR} ");// 日期
		map.put("WHERE_DATE", date);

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
		HolidaysDO holidaysDO = new HolidaysDO((Map<String, Object>) resList.get(1));
		return holidaysDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertHolidays(HolidaysDO holidaysDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(holidaysDO.getCrtTime())) {// 创建时间
			sqlField.append(" CRT_TIME,");
			sqlVaule.append("#{CRT_TIME,jdbcType=VARCHAR},");
			map.put("CRT_TIME", holidaysDO.getCrtTime());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getLegaNo())) {// 法人号
			sqlField.append(" LEGA_NO,");
			sqlVaule.append("#{LEGA_NO,jdbcType=VARCHAR},");
			map.put("LEGA_NO", holidaysDO.getLegaNo());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getNationCode())) {// 国家代码
			sqlField.append(" NATION_CODE,");
			sqlVaule.append("#{NATION_CODE,jdbcType=VARCHAR},");
			map.put("NATION_CODE", holidaysDO.getNationCode());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getBrch())) {// 机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", holidaysDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getCurr())) {// 币种
			sqlField.append(" CURR,");
			sqlVaule.append("#{CURR,jdbcType=VARCHAR},");
			map.put("CURR", holidaysDO.getCurr());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getFlg())) {// 对公对私标志
			sqlField.append(" FLG,");
			sqlVaule.append("#{FLG,jdbcType=VARCHAR},");
			map.put("FLG", holidaysDO.getFlg());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getDate())) {// 日期
			sqlField.append(" DATE,");
			sqlVaule.append("#{DATE,jdbcType=VARCHAR},");
			map.put("DATE", holidaysDO.getDate());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getEfftDate())) {// 生效日期
			sqlField.append(" EFFT_DATE,");
			sqlVaule.append("#{EFFT_DATE,jdbcType=VARCHAR},");
			map.put("EFFT_DATE", holidaysDO.getEfftDate());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getRmrk())) {// 备注
			sqlField.append(" RMRK,");
			sqlVaule.append("#{RMRK,jdbcType=VARCHAR},");
			map.put("RMRK", holidaysDO.getRmrk());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getModTlrNo())) {// 修改柜员号
			sqlField.append(" MOD_TLR_NO,");
			sqlVaule.append("#{MOD_TLR_NO,jdbcType=VARCHAR},");
			map.put("MOD_TLR_NO", holidaysDO.getModTlrNo());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getModBrch())) {// 修改机构
			sqlField.append(" MOD_BRCH,");
			sqlVaule.append("#{MOD_BRCH,jdbcType=VARCHAR},");
			map.put("MOD_BRCH", holidaysDO.getModBrch());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getModDate())) {// 修改日期
			sqlField.append(" MOD_DATE,");
			sqlVaule.append("#{MOD_DATE,jdbcType=VARCHAR},");
			map.put("MOD_DATE", holidaysDO.getModDate());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getTimestamp())) {// 修改日期
			sqlField.append(" TIMESTAMP,"); // 时间戳
			sqlVaule.append("#{TIMESTAMP,jdbcType=VARCHAR},");
			map.put("TIMESTAMP", holidaysDO.getTimestamp());
		}

		if (!StringTool.isNullOrEmpty(holidaysDO.getStat())) {// 状态
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", holidaysDO.getStat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(holidaysDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", holidaysDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", holidaysDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(holidaysDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", holidaysDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "holidaysDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, holidaysDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateHolidays(HolidaysDO uptHolidaysDO, String date) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE DATE=#{WHERE_DATE,jdbcType=VARCHAR} ");// 日期
		map.put("WHERE_DATE", date);
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getCrtTime())) { // 创建时间
			sqlUpdate.append(", CRT_TIME=#{CRT_TIME,jdbcType=VARCHAR}");
			map.put("CRT_TIME", uptHolidaysDO.getCrtTime());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getLegaNo())) { // 法人号
			sqlUpdate.append(", LEGA_NO=#{LEGA_NO,jdbcType=VARCHAR}");
			map.put("LEGA_NO", uptHolidaysDO.getLegaNo());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getNationCode())) { // 国家代码
			sqlUpdate.append(", NATION_CODE=#{NATION_CODE,jdbcType=VARCHAR}");
			map.put("NATION_CODE", uptHolidaysDO.getNationCode());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getBrch())) { // 机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptHolidaysDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getCurr())) { // 币种
			sqlUpdate.append(", CURR=#{CURR,jdbcType=VARCHAR}");
			map.put("CURR", uptHolidaysDO.getCurr());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getFlg())) { // 对公对私标志
			sqlUpdate.append(", FLG=#{FLG,jdbcType=VARCHAR}");
			map.put("FLG", uptHolidaysDO.getFlg());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getEfftDate())) { // 生效日期
			sqlUpdate.append(", EFFT_DATE=#{EFFT_DATE,jdbcType=VARCHAR}");
			map.put("EFFT_DATE", uptHolidaysDO.getEfftDate());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getRmrk())) { // 备注
			sqlUpdate.append(", RMRK=#{RMRK,jdbcType=VARCHAR}");
			map.put("RMRK", uptHolidaysDO.getRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getModTlrNo())) { // 修改柜员号
			sqlUpdate.append(", MOD_TLR_NO=#{MOD_TLR_NO,jdbcType=VARCHAR}");
			map.put("MOD_TLR_NO", uptHolidaysDO.getModTlrNo());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getModBrch())) { // 修改机构
			sqlUpdate.append(", MOD_BRCH=#{MOD_BRCH,jdbcType=VARCHAR}");
			map.put("MOD_BRCH", uptHolidaysDO.getModBrch());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getModDate())) { // 修改日期
			sqlUpdate.append(", MOD_DATE=#{MOD_DATE,jdbcType=VARCHAR}");
			map.put("MOD_DATE", uptHolidaysDO.getModDate());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getTimestamp())) {// 时间戳
			sqlUpdate.append(", TIMESTAMP=#{TIMESTAMP,jdbcType=VARCHAR}");
			map.put("TIMESTAMP", uptHolidaysDO.getTimestamp());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getStat())) { // 状态
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptHolidaysDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptHolidaysDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptHolidaysDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptHolidaysDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptHolidaysDO.getLongRmrk());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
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
	public List<HolidaysDO> listHolidaysDO(String strDate, String endDate) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append("WHERE 1=1");
		if (!StringTool.isNullOrEmpty(strDate)) {
			sqlWhere.append(" AND DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 日期
			map.put("WHERE_STR_DATE", strDate);
		}
		if (!StringTool.isNullOrEmpty(endDate)) {
			sqlWhere.append(" AND DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 日期
			map.put("WHERE_END_DATE", endDate);
		}
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<HolidaysDO> holidaysDOList = new ArrayList<HolidaysDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return holidaysDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			holidaysDOList.add(new HolidaysDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return holidaysDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteHolidaysDO(String date) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE DATE=#{WHERE_DATE,jdbcType=VARCHAR} ");// 日期
		map.put("WHERE_DATE", date);

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<HolidaysDO> holidaysDOList = new ArrayList<HolidaysDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/**
	 * T+1清算模式，根据输入日期获取开始清算的日期
	 * 
	 * @param date
	 * @return
	 */
	public HolidaysDO getStrClrHolidays(String date) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE DATE<#{WHERE_DATE,jdbcType=VARCHAR} AND ( EFFT_DATE IS NULL OR EFFT_DATE ='')");// 日期
		map.put("WHERE_DATE", date);

		String sql = String.format("SELECT * FROM %s WHERE DATE = (SELECT MAX(DATE) AS DATE FROM %s %s )", TABLE_NAME,
				TABLE_NAME, sqlWhere);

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
		List<HolidaysDO> holidaysDOList = new ArrayList<HolidaysDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return null;
		} else {
			HolidaysDO holidaysDO = new HolidaysDO((Map<String, Object>) resList.get(1));
			return holidaysDO;
		}
	}

	/**
	 * 判断传入日期是否为工作日
	 * 
	 * @param date
	 * @return true:工作日；false：节假日
	 */
	public boolean chkIsWorkDay(String date) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE DATE=#{WHERE_DATE,jdbcType=VARCHAR} ");// 日期
		map.put("WHERE_DATE", date);

		String sql = String.format("SELECT * FROM %s %s ", TABLE_NAME, sqlWhere);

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
		int rec = (int) resList.get(0);
		if (rec == 0) {

		} else {
			HolidaysDO holidaysDO = new HolidaysDO((Map<String, Object>) resList.get(1));
			if (StringTool.isNullOrEmpty(holidaysDO.getEfftDate())) {
				return true;
			}
		}
		return false;
	}

	public int cleanHolData(String date) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE DATE>#{WHERE_DATE,jdbcType=VARCHAR} ");// 日期
		map.put("WHERE_DATE", date);
		sqlWhere.append(" AND DATE!=#{WHERE_DATE1,jdbcType=VARCHAR}");
		map.put("WHERE_DATE1", "yyyyMMdd");
		String sql = "DELETE FROM " + TABLE_NAME + sqlWhere;

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<HolidaysDO> holidaysDOList = new ArrayList<HolidaysDO>();
		int rec = (int) resList.get(0);
		return rec;
	}
}
