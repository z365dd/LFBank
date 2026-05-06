package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.PayInfoDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : PayInfoDao
 * 功能说明: 缴费单表
 */
public class PayInfoDao {

	private static final String TABLE_NAME = "T_GPM_PAY_INFO";

	private static PayInfoDao inst = null;

	public static synchronized PayInfoDao getInstance() {

		if (inst == null) {
			inst = new PayInfoDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public PayInfoDO getPayInfoDO(PayInfoDO wherePayInfoDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", wherePayInfoDO.getBusiNo());
		sqlWhere.append(" AND  PROJ_NO=#{WHERE_PROJ_NO,jdbcType=VARCHAR} ");// 缴费项目编号
		map.put("WHERE_PROJ_NO", wherePayInfoDO.getProjNo());
		sqlWhere.append(" AND  PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号（证件号码、学号、手机号等）
		map.put("WHERE_PAY_NO", wherePayInfoDO.getPayNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, wherePayInfoDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		PayInfoDO payInfoDO = new PayInfoDO((Map<String, Object>) resList.get(1));
		return payInfoDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertPayInfo(PayInfoDO payInfoDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(payInfoDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", payInfoDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", payInfoDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getProjNo())) {// 缴费项目编号
			sqlField.append(" PROJ_NO,");
			sqlVaule.append("#{PROJ_NO,jdbcType=VARCHAR},");
			map.put("PROJ_NO", payInfoDO.getProjNo());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getProjName())) {// 缴费项目
			sqlField.append(" PROJ_NAME,");
			sqlVaule.append("#{PROJ_NAME,jdbcType=VARCHAR},");
			map.put("PROJ_NAME", payInfoDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getPayNo())) {// 缴费号（证件号码、学号、手机号等）
			sqlField.append(" PAY_NO,");
			sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
			map.put("PAY_NO", payInfoDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getCustName())) {// 缴费客户名称
			sqlField.append(" CUST_NAME,");
			sqlVaule.append("#{CUST_NAME,jdbcType=VARCHAR},");
			map.put("CUST_NAME", payInfoDO.getCustName());
		}
		sqlField.append(" AMT,"); // 缴费金额
		sqlVaule.append("#{AMT,jdbcType=DOUBLE},");
		map.put("AMT", payInfoDO.getAmt());
		if (!StringTool.isNullOrEmpty(payInfoDO.getAddr())) {// 缴费人地址
			sqlField.append(" ADDR,");
			sqlVaule.append("#{ADDR,jdbcType=VARCHAR},");
			map.put("ADDR", payInfoDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getRmrk())) {// 备注
			sqlField.append(" RMRK,");
			sqlVaule.append("#{RMRK,jdbcType=VARCHAR},");
			map.put("RMRK", payInfoDO.getRmrk());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getStat())) {// 状态（00-待缴，01-已缴）
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", payInfoDO.getStat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(payInfoDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", payInfoDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", payInfoDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", payInfoDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(payInfoDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", payInfoDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "payInfoDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, payInfoDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updatePayInfo(PayInfoDO uptPayInfoDO, PayInfoDO wherePayInfoDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", wherePayInfoDO.getBusiNo());
		sqlWhere.append(" AND  PROJ_NO=#{WHERE_PROJ_NO,jdbcType=VARCHAR} ");// 缴费项目编号
		map.put("WHERE_PROJ_NO", wherePayInfoDO.getProjNo());
		sqlWhere.append(" AND  PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号（证件号码、学号、手机号等）
		map.put("WHERE_PAY_NO", wherePayInfoDO.getPayNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptPayInfoDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getProjName())) { // 缴费项目
			sqlUpdate.append(", PROJ_NAME=#{PROJ_NAME,jdbcType=VARCHAR}");
			map.put("PROJ_NAME", uptPayInfoDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getCustName())) { // 缴费客户名称
			sqlUpdate.append(", CUST_NAME=#{CUST_NAME,jdbcType=VARCHAR}");
			map.put("CUST_NAME", uptPayInfoDO.getCustName());
		}
		if (uptPayInfoDO.getAmt() > 0.001) {// 缴费金额
			sqlUpdate.append(", AMT=#{AMT,jdbcType=DOUBLE}");
			map.put("AMT", uptPayInfoDO.getAmt());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getAddr())) { // 缴费人地址
			sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
			map.put("ADDR", uptPayInfoDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getRmrk())) { // 备注
			sqlUpdate.append(", RMRK=#{RMRK,jdbcType=VARCHAR}");
			map.put("RMRK", uptPayInfoDO.getRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getStat())) { // 状态（00-待缴，01-已缴）
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptPayInfoDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptPayInfoDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptPayInfoDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptPayInfoDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptPayInfoDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptPayInfoDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptPayInfoDO.toString());
			TrcLog.info(logFile, wherePayInfoDO.toString());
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
	public List<PayInfoDO> listPayInfoDO(PayInfoDO wherePayInfoDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, wherePayInfoDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<PayInfoDO> payInfoDOList = new ArrayList<PayInfoDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return payInfoDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			payInfoDOList.add(new PayInfoDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return payInfoDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deletePayInfoDO(PayInfoDO wherePayInfoDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, wherePayInfoDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<PayInfoDO> payInfoDOList = new ArrayList<PayInfoDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
