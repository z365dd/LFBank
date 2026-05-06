package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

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
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.TimeCtrlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : TimeCtrlDao
 * 功能说明: 缴费时间控制表
 */
public class TimeCtrlDao {

	private static final String TABLE_NAME = "T_MLPP_TIME_CTRL";
	private static final String TABLE_NAME_WHERE = "T_MLPP_TIME_CTRL_WHERE";

	private static TimeCtrlDao inst = null;

	public static synchronized TimeCtrlDao getInstance() {

		if (inst == null) {
			inst = new TimeCtrlDao();
		}
		return inst;
	}

	public TimeCtrlDO getTimeCtrlDO(String busiNo) {
		String logFile = PubUtil.getLogFile();

		String sql = "SELECT * FROM " + TABLE_NAME + " WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ";
		Map<String, Object> map = new HashMap<>();
		map.put("WHERE_BUSI_NO", busiNo);
		List<Object> resList = null;
//		IBaseDos dos = DBUtil.getIBaseDos();
		int rec;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, TABLE_NAME);
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		TimeCtrlDO timeCtrlDO = new TimeCtrlDO((Map<String, Object>) resList.get(1));
		return timeCtrlDO;
	}

	/*
	 * get获取表记录
	 */
	public TimeCtrlDO getTimeCtrlDO(TimeCtrlDO whereTimeCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR}");// 业务编号
		map.put("WHERE_BUSI_NO", whereTimeCtrlDO.getBusiNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereTimeCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((Integer) resList.get(0) == 0) {
			return null;
		}
		TimeCtrlDO timeCtrlDO = new TimeCtrlDO((Map<String, Object>) resList.get(1));
		return timeCtrlDO;

	}

	/*
	 * 单笔新增表记录
	 */
	public void insertTimeCtrl(TimeCtrlDO timeCtrlDO) {

		String logFile = PubUtil.getLogFile();

		// Map<String, Object> map = new HashMap();
		// StringBuffer sqlField = new StringBuffer();// 表字段
		// StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		// String sql = "INSERT INTO " + TABLE_NAME + "( ";
		//
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getBusiNo())) {// 业务编号
		// sqlField.append(" BUSI_NO,");
		// sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
		// map.put("BUSI_NO", timeCtrlDO.getBusiNo());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getBusiName())) {// 业务名称
		// sqlField.append(" BUSI_NAME,");
		// sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
		// map.put("BUSI_NAME", timeCtrlDO.getBusiName());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getBusiTp())) {// 业务类型
		// sqlField.append(" BUSI_TP,");
		// sqlVaule.append("#{BUSI_TP,jdbcType=VARCHAR},");
		// map.put("BUSI_TP", timeCtrlDO.getBusiTp());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getRuleTp())) {//
		// 1-固定时间（如：23：00至1：00）2-固定日期（倒如每月的27日至31日，没有31日的系统默认到月末）3-指定日期时间（例如2023年3月1日12：00至2023年10月1日12：00）三种规则只能选一个
		// sqlField.append(" RULE_TP,");
		// sqlVaule.append("#{RULE_TP,jdbcType=VARCHAR},");
		// map.put("RULE_TP", timeCtrlDO.getRuleTp());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getStrTime())) {// 开始时间
		// sqlField.append(" STR_TIME,");
		// sqlVaule.append("#{STR_TIME,jdbcType=VARCHAR},");
		// map.put("STR_TIME", timeCtrlDO.getStrTime());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getEndTime())) {// 结束时间
		// sqlField.append(" END_TIME,");
		// sqlVaule.append("#{END_TIME,jdbcType=VARCHAR},");
		// map.put("END_TIME", timeCtrlDO.getEndTime());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getRuleNo())) {// 规则编号
		// sqlField.append(" RULE_NO,");
		// sqlVaule.append("#{RULE_NO,jdbcType=VARCHAR},");
		// map.put("RULE_NO", timeCtrlDO.getRuleNo());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getStat())) {// 状态
		// sqlField.append(" STAT,");
		// sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
		// map.put("STAT", timeCtrlDO.getStat());
		// }
		// sqlField.append(" LAST_UPT_TIME,");
		// sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		// map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getShortRmrk())) {// 短备注
		// sqlField.append(" SHORT_RMRK,");
		// sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
		// map.put("SHORT_RMRK", timeCtrlDO.getShortRmrk());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getMidRmrk())) {// 中备注
		// sqlField.append(" MID_RMRK,");
		// sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
		// map.put("MID_RMRK", timeCtrlDO.getMidRmrk());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getLongRmrk())) {// 长备注
		// sqlField.append(" LONG_RMRK,");
		// sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
		// map.put("LONG_RMRK", timeCtrlDO.getLongRmrk());
		// }
		// if (!StringTool.isNullOrEmpty(timeCtrlDO.getDac())) {// DAC
		// sqlField.append(" DAC,");
		// sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
		// map.put("DAC", timeCtrlDO.getDac());
		// }
		//
		// if (sqlField.length() == 0) {
		// throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER,
		// "timeCtrlDO不能全为空");
		// }
		// sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES
		// ("
		// + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// // TrcLog.log(logFile, "sql=[" + sql + "]");
		// try {
		// DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		// } catch (Exception e) {
		// TrcLog.info(logFile, timeCtrlDO.toString());
		// String sqlStat = DBUtil.getSQLState(e);
		// int sqlCode = DBUtil.getErrCode(e);
		// TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" +
		// sqlCode + "]");
		// throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e,
		// TABLE_NAME);
		// }
		timeCtrlDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.insert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, TABLE_NAME);
		}
	}

	public int updateTimeCtrl(TimeCtrlDO uptTimeCtrlDO, String busiNo, String ruleNo) {
		String logFile = PubUtil.getLogFile();
		uptTimeCtrlDO.toDataPool(0);
		ElemUtil.put(TABLE_NAME_WHERE + "[0].BUSI_NO", busiNo);
		ElemUtil.put(TABLE_NAME_WHERE + "[0].RULE_NO", ruleNo);
		int rec = 0;
		try {
			IBaseDos dos = DBUtil.getIBaseDos();
			rec = dos.update(TABLE_NAME, TABLE_NAME, TABLE_NAME_WHERE);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState=[" + sqlStat + "], sqlcode=[" + sqlCode + "]......");
			e.printStackTrace();
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, TABLE_NAME);
		}

		return rec;

	}

	/*
	 * 更新表记录
	 */
	public int updateTimeCtrl(TimeCtrlDO uptTimeCtrlDO, TimeCtrlDO whereTimeCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereTimeCtrlDO.getBusiNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptTimeCtrlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getBusiTp())) { // 业务类型
			sqlUpdate.append(", BUSI_TP=#{BUSI_TP,jdbcType=VARCHAR}");
			map.put("BUSI_TP", uptTimeCtrlDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getRuleTp())) { // 1-固定时间（如：23：00至1：00）2-固定日期（倒如每月的27日至31日，没有31日的系统默认到月末）3-指定日期时间（例如2023年3月1日12：00至2023年10月1日12：00）三种规则只能选一个
			sqlUpdate.append(", RULE_TP=#{RULE_TP,jdbcType=VARCHAR}");
			map.put("RULE_TP", uptTimeCtrlDO.getRuleTp());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getStrTime())) { // 开始时间
			sqlUpdate.append(", STR_TIME=#{STR_TIME,jdbcType=VARCHAR}");
			map.put("STR_TIME", uptTimeCtrlDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getEndTime())) { // 结束时间
			sqlUpdate.append(", END_TIME=#{END_TIME,jdbcType=VARCHAR}");
			map.put("END_TIME", uptTimeCtrlDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getRuleNo())) { // 规则编号
			sqlUpdate.append(", RULE_NO=#{RULE_NO,jdbcType=VARCHAR}");
			map.put("RULE_NO", uptTimeCtrlDO.getRuleNo());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getStat())) { // 状态
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptTimeCtrlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptTimeCtrlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptTimeCtrlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptTimeCtrlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTimeCtrlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptTimeCtrlDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptTimeCtrlDO.toString());
			TrcLog.info(logFile, whereTimeCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_UPDATE, e, TABLE_NAME + "更新失败");
		}
		int iRet = (Integer) resList.get(0);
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
	public List<TimeCtrlDO> listTimeCtrlDO(TimeCtrlDO whereTimeCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap();

		sqlWhere.append(" WHERE  RULE_TP=#{WHERE_RULE_TP,jdbcType=VARCHAR} ");// 1-固定时间（如：23：00至1：00）2-固定日期（倒如每月的27日至31日，没有31日的系统默认到月末）3-指定日期时间（例如2023年3月1日12：00至2023年10月1日12：00）三种规则只能选一个
		map.put("WHERE_RULE_TP", whereTimeCtrlDO.getRuleTp());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereTimeCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<TimeCtrlDO> timeCtrlDOList = new ArrayList<TimeCtrlDO>();
		int rec = (Integer) resList.get(0);
		if (rec == 0) {
			return timeCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			timeCtrlDOList.add(new TimeCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return timeCtrlDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteTimeCtrlDO(String busiNo, String ruleNo) {

		String logFile = PubUtil.getLogFile();
		IBaseDos dos = DBUtil.getIBaseDos();
		String sql = String.format("DELETE %s WHERE BUSI_NO='%s' AND RULE_NO = '%s' ", TABLE_NAME, busiNo, ruleNo);
		try {
			return dos.executeSql(Sql.DELETE, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState=[" + sqlStat + "], sqlcode=[" + sqlCode + "]......");
			e.printStackTrace();
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "控制规则删除失败");
		}

	}

}
