package com.adtec.starring_abf.busi.mlpp.pub.para.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.MlppParaDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ParaDao
 * 功能说明: 生活缴费参数表
 */
public class MlppParaDao {

	private static final String TABLE_NAME = "T_MLPP_PARA";

	private static MlppParaDao inst = null;

	public static synchronized MlppParaDao getInstance() {

		if (inst == null) {
			inst = new MlppParaDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public MlppParaDO getMlppParaDO(MlppParaDO whereMlppParaDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		// 为了兼容达梦和mysql， mysql不让用key做为列名,需要加上反引号。
		String dbType = DBUtil.getDbType();
		if (dbType.contains("MYSQL")) {
			sqlWhere.append(" WHERE `KEY`=#{WHERE_KEY,jdbcType=VARCHAR} ");// 键
		} else {
			sqlWhere.append(" WHERE KEY=#{WHERE_KEY,jdbcType=VARCHAR} ");// 键
		}
		map.put("WHERE_KEY", whereMlppParaDO.getKey());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereMlppParaDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		MlppParaDO MlppParaDO = new MlppParaDO((Map<String, Object>) resList.get(1));
		return MlppParaDO;
	}

	/**
	 * 根据key获取参数
	 * 
	 * @param key
	 * @return
	 */
	public MlppParaDO getMlppParaDO(String key) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		// 为了兼容达梦和mysql， mysql不让用key做为列名,需要加上反引号。
		String dbType = DBUtil.getDbType();
		if (dbType.contains("MYSQL")) {
			sqlWhere.append(" WHERE `KEY`=#{WHERE_KEY,jdbcType=VARCHAR} ");// 键
		} else {
			sqlWhere.append(" WHERE KEY=#{WHERE_KEY,jdbcType=VARCHAR} ");// 键
		}
		map.put("WHERE_KEY", key);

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
		MlppParaDO MlppParaDO = new MlppParaDO((Map<String, Object>) resList.get(1));
		return MlppParaDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertPara(MlppParaDO MlppParaDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(MlppParaDO.getKey())) {// 键
			sqlField.append(" KEY,");
			sqlVaule.append("#{KEY,jdbcType=VARCHAR},");
			map.put("KEY", MlppParaDO.getKey());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getParaVal())) {// 参数值以英文逗号分开。
			sqlField.append(" PARA_VAL,");
			sqlVaule.append("#{PARA_VAL,jdbcType=VARCHAR},");
			map.put("PARA_VAL", MlppParaDO.getParaVal());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getParaDesc())) {// 参数值以英文逗号分开。
			sqlField.append(" PARA_DESC,");
			sqlVaule.append("#{PARA_DESC,jdbcType=VARCHAR},");
			map.put("PARA_DESC", MlppParaDO.getParaDesc());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getParaTp())) {// 类别类型
			sqlField.append(" PARA_TP,");
			sqlVaule.append("#{PARA_TP,jdbcType=VARCHAR},");
			map.put("PARA_TP", MlppParaDO.getParaTp());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", MlppParaDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", MlppParaDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getStat())) {// 1-有效；0-无效；
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", MlppParaDO.getStat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(MlppParaDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", MlppParaDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", MlppParaDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", MlppParaDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(MlppParaDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", MlppParaDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "MlppParaDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, MlppParaDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updatePara(MlppParaDO uptMlppParaDO, MlppParaDO whereMlppParaDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE KEY=#{WHERE_KEY,jdbcType=VARCHAR} ");// 键
		map.put("WHERE_KEY", whereMlppParaDO.getKey());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getParaVal())) { // 参数值以英文逗号分开。
			sqlUpdate.append(", PARA_VAL=#{PARA_VAL,jdbcType=VARCHAR}");
			map.put("PARA_VAL", uptMlppParaDO.getParaVal());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getParaDesc())) { // 参数值以英文逗号分开。
			sqlUpdate.append(", PARA_DESC=#{PARA_DESC,jdbcType=VARCHAR}");
			map.put("PARA_DESC", uptMlppParaDO.getParaDesc());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getParaTp())) { // 类别类型
			sqlUpdate.append(", PARA_TP=#{PARA_TP,jdbcType=VARCHAR}");
			map.put("PARA_TP", uptMlppParaDO.getParaTp());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptMlppParaDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptMlppParaDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getStat())) { // 1-有效；0-无效；
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptMlppParaDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptMlppParaDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptMlppParaDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptMlppParaDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptMlppParaDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptMlppParaDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptMlppParaDO.toString());
			TrcLog.info(logFile, whereMlppParaDO.toString());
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
//	public List<MlppParaDO> listMlppParaDO(MlppParaDO whereMlppParaDO) {
//
//		String logFile = PubUtil.getLogFile();
//
//		StringBuffer sqlWhere = new StringBuffer();
//		Map<String, Object> map = new HashMap<>();
//
//		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
//
//		List<Object> resList = null;
//		try {
//			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
//		} catch (Exception e) {
//			TrcLog.info(logFile, whereMlppParaDO.toString());
//			String sqlStat = DBUtil.getSQLState(e);
//			int sqlCode = DBUtil.getErrCode(e);
//			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
//			e.printStackTrace(BaseLog.getExpOut());
//			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
//		}
//		List<MlppParaDO> MlppParaDOList = new ArrayList<MlppParaDO>();
//		int rec = (int) resList.get(0);
//		if (rec == 0) {
//			return MlppParaDOList;
//		}
//		for (int iNum = 0; iNum < rec; iNum++) {
//			MlppParaDOList.add(new MlppParaDO((Map<String, Object>) resList.get(iNum + 1)));
//		}
//		return MlppParaDOList;
//	}

	/*
	 * list获取表记录
	 */
	public int deleteMlppParaDO(MlppParaDO whereMlppParaDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE KEY=#{WHERE_KEY,jdbcType=VARCHAR} ");// 键
		map.put("WHERE_KEY", whereMlppParaDO.getKey());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereMlppParaDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<MlppParaDO> MlppParaDOList = new ArrayList<MlppParaDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
