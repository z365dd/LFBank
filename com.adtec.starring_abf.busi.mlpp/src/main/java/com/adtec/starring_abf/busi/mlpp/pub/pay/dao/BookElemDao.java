package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookElemDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : BookElemDao
 * 功能说明: 登记簿业务要素表
 */
public class BookElemDao {

	private static final String TABLE_NAME = "T_MLPP_BOOK_ELEM";

	private static BookElemDao inst = null;

	public static synchronized BookElemDao getInstance() {

		if (inst == null) {
			inst = new BookElemDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public BookElemDO getBookElemDO(BookElemDO whereBookElemDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereBookElemDO.getPlatDate());
		sqlWhere.append(" AND  PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereBookElemDO.getPlatSeq());
		sqlWhere.append(" AND  ELEM_KEY=#{WHERE_ELEM_KEY,jdbcType=VARCHAR} ");// 元素键
		map.put("WHERE_ELEM_KEY", whereBookElemDO.getElemKey());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookElemDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		BookElemDO bookElemDO = new BookElemDO((Map<String, Object>) resList.get(1));
		return bookElemDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertBookElem(BookElemDO bookElemDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(bookElemDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", bookElemDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", bookElemDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getElemKey())) {// 元素键
			sqlField.append(" ELEM_KEY,");
			sqlVaule.append("#{ELEM_KEY,jdbcType=VARCHAR},");
			map.put("ELEM_KEY", bookElemDO.getElemKey());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getElemName())) {// 元素名称
			sqlField.append(" ELEM_NAME,");
			sqlVaule.append("#{ELEM_NAME,jdbcType=VARCHAR},");
			map.put("ELEM_NAME", bookElemDO.getElemName());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getElemKv())) {// 元素键值
			sqlField.append(" ELEM_KV,");
			sqlVaule.append("#{ELEM_KV,jdbcType=VARCHAR},");
			map.put("ELEM_KV", bookElemDO.getElemKv());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(bookElemDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", bookElemDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", bookElemDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", bookElemDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookElemDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", bookElemDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "bookElemDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, bookElemDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateBookElem(BookElemDO uptBookElemDO, BookElemDO whereBookElemDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereBookElemDO.getPlatDate());
		sqlWhere.append(" AND  PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereBookElemDO.getPlatSeq());
		sqlWhere.append(" AND  ELEM_KEY=#{WHERE_ELEM_KEY,jdbcType=VARCHAR} ");// 元素键
		map.put("WHERE_ELEM_KEY", whereBookElemDO.getElemKey());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptBookElemDO.getElemName())) { // 元素名称
			sqlUpdate.append(", ELEM_NAME=#{ELEM_NAME,jdbcType=VARCHAR}");
			map.put("ELEM_NAME", uptBookElemDO.getElemName());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemDO.getElemKv())) { // 元素键值
			sqlUpdate.append(", ELEM_KV=#{ELEM_KV,jdbcType=VARCHAR}");
			map.put("ELEM_KV", uptBookElemDO.getElemKv());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptBookElemDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptBookElemDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptBookElemDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptBookElemDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptBookElemDO.toString());
			TrcLog.info(logFile, whereBookElemDO.toString());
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
	public List<BookElemDO> listBookElemDO(BookElemDO whereBookElemDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookElemDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BookElemDO> bookElemDOList = new ArrayList<BookElemDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return bookElemDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			bookElemDOList.add(new BookElemDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return bookElemDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteBookElemDO(BookElemDO whereBookElemDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookElemDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BookElemDO> bookElemDOList = new ArrayList<BookElemDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
