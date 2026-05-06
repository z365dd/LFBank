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
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineCtrlDao
 * 功能说明: 脱机缴费控制表
 */
public class OfflineCtrlDao {

	public static final String TABLE_NAME = "T_MLPP_OFFLINE_CTRL";

	private static OfflineCtrlDao inst = null;

	public static synchronized OfflineCtrlDao getInstance() {

		if (inst == null) {
			inst = new OfflineCtrlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public OfflineCtrlDO getOfflineCtrlDO(OfflineCtrlDO whereOfflineCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineCtrlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineCtrlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单日期
		map.put("WHERE_OWE_MONTH", whereOfflineCtrlDO.getOweMonth());

		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getFileName())) {
			sqlWhere.append(" AND FILE_NAME=#{WHERE_FILE_NAME,jdbcType=VARCHAR} ");// 账单日期
			map.put("WHERE_FILE_NAME", whereOfflineCtrlDO.getFileName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getLockStat())) {
			if(ChkTaskDO.LOCK_NO.equals(whereOfflineCtrlDO.getLockStat())){
				sqlWhere.append(" AND (LOCK_STAT IS NULL OR LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR}) ");// 账单日期
				map.put("WHERE_LOCK_STAT", whereOfflineCtrlDO.getLockStat());
			}else{
				sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 账单日期
				map.put("WHERE_LOCK_STAT", whereOfflineCtrlDO.getLockStat());
			}
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		OfflineCtrlDO offlineCtrlDO = new OfflineCtrlDO((Map<String, Object>) resList.get(1));
		return offlineCtrlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertOfflineCtrl(OfflineCtrlDO offlineCtrlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (StringTool.isNullOrEmpty(offlineCtrlDO.getCrtDate())) {
			offlineCtrlDO.setCrtDate(DateTool.getNowDate());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", offlineCtrlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", offlineCtrlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getBusiTp())) {// 业务类型
			sqlField.append(" BUSI_TP,");
			sqlVaule.append("#{BUSI_TP,jdbcType=VARCHAR},");
			map.put("BUSI_TP", offlineCtrlDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getCrtDate())) {// 创建日期
			sqlField.append(" CRT_DATE,");
			sqlVaule.append("#{CRT_DATE,jdbcType=VARCHAR},");
			map.put("CRT_DATE", offlineCtrlDO.getCrtDate());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getProjName())) {// 收费名称
			sqlField.append(" PROJ_NAME,");
			sqlVaule.append("#{PROJ_NAME,jdbcType=VARCHAR},");
			map.put("PROJ_NAME", offlineCtrlDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getProjDesc())) {// 收费描述
			sqlField.append(" PROJ_DESC,");
			sqlVaule.append("#{PROJ_DESC,jdbcType=VARCHAR},");
			map.put("PROJ_DESC", offlineCtrlDO.getProjDesc());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getProjTp())) {// 01-按月收取02-按年收取03-一次性收取
			sqlField.append(" PROJ_TP,");
			sqlVaule.append("#{PROJ_TP,jdbcType=VARCHAR},");
			map.put("PROJ_TP", offlineCtrlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getOweMonth())) {// 账单日期
			sqlField.append(" OWE_MONTH,");
			sqlVaule.append("#{OWE_MONTH,jdbcType=VARCHAR},");
			map.put("OWE_MONTH", offlineCtrlDO.getOweMonth());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getFileName())) {// 文件名称
			sqlField.append(" FILE_NAME,");
			sqlVaule.append("#{FILE_NAME,jdbcType=VARCHAR},");
			map.put("FILE_NAME", offlineCtrlDO.getFileName());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getStat())) {// 00-待处理01-已导入02-导入失败02-已作废03-已过期99-导入处理中
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", offlineCtrlDO.getStat());
		}
		sqlField.append(" TOT_NUM,"); // 总数量
		sqlVaule.append("#{TOT_NUM,jdbcType=LONG},");
		map.put("TOT_NUM", offlineCtrlDO.getTotNum());
		sqlField.append(" TOT_AMT,"); // 总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", offlineCtrlDO.getTotAmt());
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getStrDate())) {// 开始日期
			sqlField.append(" STR_DATE,");
			sqlVaule.append("#{STR_DATE,jdbcType=VARCHAR},");
			map.put("STR_DATE", offlineCtrlDO.getStrDate());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getEndDate())) {// 结束日期
			sqlField.append(" END_DATE,");
			sqlVaule.append("#{END_DATE,jdbcType=VARCHAR},");
			map.put("END_DATE", offlineCtrlDO.getEndDate());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getTlrNo())) {// 柜员号
			sqlField.append(" TLR_NO,");
			sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
			map.put("TLR_NO", offlineCtrlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getBrch())) {// 机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", offlineCtrlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getLockStat())) {// N-未锁定Y-锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", offlineCtrlDO.getLockStat());
		}
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", offlineCtrlDO.getProcNum());
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", offlineCtrlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", offlineCtrlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", offlineCtrlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", offlineCtrlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", offlineCtrlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineCtrlDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", offlineCtrlDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "offlineCtrlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, offlineCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateOfflineCtrl(OfflineCtrlDO uptOfflineCtrlDO, OfflineCtrlDO whereOfflineCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineCtrlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineCtrlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单日期
		map.put("WHERE_OWE_MONTH", whereOfflineCtrlDO.getOweMonth());
		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getLockStat())) {
			if(ChkTaskDO.LOCK_NO.equals(whereOfflineCtrlDO.getLockStat())){
				sqlWhere.append(" AND (LOCK_STAT IS NULL OR LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR}) ");// 账单日期
				map.put("WHERE_LOCK_STAT", whereOfflineCtrlDO.getLockStat());
			}else{
				sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 账单日期
				map.put("WHERE_LOCK_STAT", whereOfflineCtrlDO.getLockStat());
			}
		}
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptOfflineCtrlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getBusiTp())) { // 业务类型
			sqlUpdate.append(", BUSI_TP=#{BUSI_TP,jdbcType=VARCHAR}");
			map.put("BUSI_TP", uptOfflineCtrlDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getCrtDate())) { // 创建日期
			sqlUpdate.append(", CRT_DATE=#{CRT_DATE,jdbcType=VARCHAR}");
			map.put("CRT_DATE", uptOfflineCtrlDO.getCrtDate());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getProjDesc())) { // 收费描述
			sqlUpdate.append(", PROJ_DESC=#{PROJ_DESC,jdbcType=VARCHAR}");
			map.put("PROJ_DESC", uptOfflineCtrlDO.getProjDesc());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getProjTp())) { // 01-按月收取02-按年收取03-一次性收取
			sqlUpdate.append(", PROJ_TP=#{PROJ_TP,jdbcType=VARCHAR}");
			map.put("PROJ_TP", uptOfflineCtrlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getFileName())) { // 文件名称
			sqlUpdate.append(", FILE_NAME=#{FILE_NAME,jdbcType=VARCHAR}");
			map.put("FILE_NAME", uptOfflineCtrlDO.getFileName());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getStat())) { // 00-待处理01-已导入02-导入失败02-已作废03-已过期99-导入处理中
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptOfflineCtrlDO.getStat());
		}
		if (uptOfflineCtrlDO.getTotNum() > 0) {// 总数量
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptOfflineCtrlDO.getTotNum());
		}
		if (uptOfflineCtrlDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptOfflineCtrlDO.getTotAmt());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getStrDate())) { // 开始日期
			sqlUpdate.append(", STR_DATE=#{STR_DATE,jdbcType=VARCHAR}");
			map.put("STR_DATE", uptOfflineCtrlDO.getStrDate());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getEndDate())) { // 结束日期
			sqlUpdate.append(", END_DATE=#{END_DATE,jdbcType=VARCHAR}");
			map.put("END_DATE", uptOfflineCtrlDO.getEndDate());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getTlrNo())) { // 柜员号
			sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
			map.put("TLR_NO", uptOfflineCtrlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getBrch())) { // 机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptOfflineCtrlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getLockStat())) { // N-未锁定Y-锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptOfflineCtrlDO.getLockStat());
		}
		if (uptOfflineCtrlDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptOfflineCtrlDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptOfflineCtrlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptOfflineCtrlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptOfflineCtrlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptOfflineCtrlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptOfflineCtrlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineCtrlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptOfflineCtrlDO.getDac());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptOfflineCtrlDO.toString());
			TrcLog.info(logFile, whereOfflineCtrlDO.toString());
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
	public List<OfflineCtrlDO> listOfflineCtrlDO(OfflineCtrlDO whereOfflineCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineCtrlDO.getBusiNo());
		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineCtrlDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单日期
			map.put("WHERE_OWE_MONTH", whereOfflineCtrlDO.getOweMonth());
		}
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineCtrlDO> offlineCtrlDOList = new ArrayList<OfflineCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineCtrlDOList.add(new OfflineCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineCtrlDOList;
	}

	/**
	 * 翻页查询
	 * 
	 * @param whereOfflineCtrlDO
	 * @param page               页码，
	 * @param size               每页条数
	 * @return
	 */
	public List<OfflineCtrlDO> listOfflineCtrlDOPage(OfflineCtrlDO whereOfflineCtrlDO, int page, int size) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineCtrlDO.getBusiNo());
		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineCtrlDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineCtrlDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单日期
			map.put("WHERE_OWE_MONTH", whereOfflineCtrlDO.getOweMonth());
		}
		sqlWhere.append(" ORDER BY LAST_UPT_TIME DESC");
		int max = page * size;
		int min = max - size + 1;
		String sql = String.format("SELECT * FROM %s %s ", TABLE_NAME, sqlWhere.toString());

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMapOnPage(sql, map, min, max);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineCtrlDO> offlineCtrlDOList = new ArrayList<OfflineCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineCtrlDOList.add(new OfflineCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineCtrlDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteOfflineCtrlDO(OfflineCtrlDO whereOfflineCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineCtrlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineCtrlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单日期
		map.put("WHERE_OWE_MONTH", whereOfflineCtrlDO.getOweMonth());
		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineCtrlDO> offlineCtrlDOList = new ArrayList<OfflineCtrlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
