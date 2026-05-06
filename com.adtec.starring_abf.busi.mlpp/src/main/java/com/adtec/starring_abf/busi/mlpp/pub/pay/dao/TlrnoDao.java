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
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.TlrnoDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : TlrnoDao
 * 功能说明: 虚拟柜员表
 */
public class TlrnoDao {

	private static final String TABLE_NAME = "T_MLPP_TLRNO";
	private static final String STAT_NOT_LOCK = "N";
	private static final String STAT_LOCK = "Y";

	private static TlrnoDao inst = null;

	public static synchronized TlrnoDao getInstance() {

		if (inst == null) {
			inst = new TlrnoDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public TlrnoDO getTlrnoDO(String tleNo) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");// 柜员号
		map.put("WHERE_TLR_NO", tleNo);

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
		TlrnoDO tlrnoDO = new TlrnoDO((Map<String, Object>) resList.get(1));
		return tlrnoDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertTlrno(TlrnoDO tlrnoDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(tlrnoDO.getTlrNo())) {// 柜员号
			sqlField.append(" TLR_NO,");
			sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
			map.put("TLR_NO", tlrnoDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(tlrnoDO.getLockStat())) {// Y-已锁定N-未锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", tlrnoDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(tlrnoDO.getIp())) {// IP
			sqlField.append(" IP,");
			sqlVaule.append("#{IP,jdbcType=VARCHAR},");
			map.put("IP", tlrnoDO.getIp());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(tlrnoDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", tlrnoDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(tlrnoDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", tlrnoDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(tlrnoDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", tlrnoDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "tlrnoDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, tlrnoDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateTlrno(TlrnoDO uptTlrnoDO, TlrnoDO whereTlrnoDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");// 柜员号
		map.put("WHERE_TLR_NO", whereTlrnoDO.getTlrNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptTlrnoDO.getLockStat())) { // Y-已锁定N-未锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptTlrnoDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(uptTlrnoDO.getIp())) { // IP
			sqlUpdate.append(", IP=#{IP,jdbcType=VARCHAR}");
			map.put("IP", uptTlrnoDO.getIp());
		}
		if (!StringTool.isNullOrEmpty(uptTlrnoDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptTlrnoDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTlrnoDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptTlrnoDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTlrnoDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptTlrnoDO.getLongRmrk());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptTlrnoDO.toString());
			TrcLog.info(logFile, whereTlrnoDO.toString());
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
	public List<TlrnoDO> listTlrnoDO(TlrnoDO whereTlrnoDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// Y-已锁定N-未锁定
		map.put("WHERE_LOCK_STAT", whereTlrnoDO.getLockStat());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereTlrnoDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<TlrnoDO> tlrnoDOList = new ArrayList<TlrnoDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return tlrnoDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			tlrnoDOList.add(new TlrnoDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return tlrnoDOList;
	}

	/*
	 * 获取虚拟柜员并锁定。
	 * 使用完成后一定要调用释放虚拟柜员releaseTlrno方法。
	 */
	public String getAndLockTlrno() {
		// 先根据平台流水获取本次应该使用的柜员号。
		String tlrNo = LppsUtils.getTlrNo();
		if (updateLockTlrno(tlrNo, STAT_NOT_LOCK, STAT_LOCK)) {
			return tlrNo;
		} else {
			TlrnoDO whereTlrNo = new TlrnoDO();
			whereTlrNo.setLockStat(STAT_NOT_LOCK);
			List<TlrnoDO> lists = listTlrnoDO(whereTlrNo);
			for (TlrnoDO tlrnoDO : lists) {
				if (updateLockTlrno(tlrnoDO.getTlrNo(), STAT_NOT_LOCK, STAT_LOCK)) {
					return tlrnoDO.getTlrNo();
				}
			}
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "获取虚拟柜员号失败");
		}
	}

	/*
	 * 释放虚拟柜员
	 */
	public void releaseTlrno(String tlrNo) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");// 柜员号
		map.put("WHERE_TLR_NO", tlrNo);
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 柜员号
		map.put("WHERE_LOCK_STAT", STAT_LOCK);
		sqlUpdate.append(" SET LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
		map.put("LOCK_STAT", STAT_NOT_LOCK);
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(", LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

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
//			throw PubUtil.getBaseException(CommUtil.ERROR_DB_UPDATE, "释放虚拟柜员号失败");
		}
	}

	/*
	 * 锁定柜员号
	 */
	public boolean updateLockTlrno(String tlrNo, String origStat, String dstStat) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");// 柜员号
		map.put("WHERE_TLR_NO", tlrNo);
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 柜员号
		map.put("WHERE_LOCK_STAT", origStat);
		sqlUpdate.append(" SET LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
		map.put("LOCK_STAT", dstStat);
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(", LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		sqlUpdate.append(", IP=#{IP,jdbcType=VARCHAR}");
		map.put("IP", PubUtil.getLocalIp());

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
			return false;
		}
		int iRet = (int) resList.get(0);
		if (iRet == 1) {
			return true;
		} else {
			return false;
		}
	}

}
