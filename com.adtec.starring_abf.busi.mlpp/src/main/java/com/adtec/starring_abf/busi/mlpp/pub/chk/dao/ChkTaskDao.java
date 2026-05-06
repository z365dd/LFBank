package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/*
 * 系统名称: 金融交易云
 * 类名称  : ChkTaskDao
 * 功能说明: 对账任务表
 */
public class ChkTaskDao {

	private static final String TABLE_NAME = "T_MLPP_CHK_TASK";

	private static ChkTaskDao inst = null;

	public static synchronized ChkTaskDao getInstance() {

		if (inst == null) {
			inst = new ChkTaskDao();
		}
		return inst;
	}



	/*
	 * list获取待处理的对账任务
	 */
	public List<ChkTaskDO> listSendFileTask(String taskNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_CHK_STAT", ChkTaskDO.STAT_SUCC);
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_LOCK_STAT", ChkTaskDO.LOCK_NO);
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_TASK_NO", taskNo);

		// 加上个日期吧，暂定15天以内的对账任务。
		String nowDate = DateTool.getNowDate();
		String date = CommUtil.addDay(nowDate, -26);
		sqlWhere.append(" AND CHK_DATE>=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_CHK_DATE", date);

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChkTaskDO> chkTaskDOList = new ArrayList<ChkTaskDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return chkTaskDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			chkTaskDOList.add(new ChkTaskDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return chkTaskDOList;
	}


	/*
	 * get获取表记录
	 */
	public List<ChkTaskDO> getChkTaskDO(ChkTaskDO whereChkTaskDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereChkTaskDO.getChkDate());
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");// LOAD_HOST_FILE
		// 核心对账LOAD_DCT_FILE
		// 营销对账LOAD_POS_FILE
		// pos对账CHK_DTL
		// 流水勾对CHK_ALL
		// 对账总控
		map.put("WHERE_TASK_NO", whereChkTaskDO.getTaskNo());
		// 业务编号
		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 对账日期
			map.put("WHERE_BUSI_NO", whereChkTaskDO.getBusiNo());
		}
		// 对账状态
		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getChkStat())) {
			sqlWhere.append(" AND CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 对账日期
			map.put("WHERE_CHK_STAT", whereChkTaskDO.getChkStat());
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
		TrcLog.info(logFile,"sql==="+sql);
		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChkTaskDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		int rec = (int) resList.get(0);
		List<ChkTaskDO> chkList = new ArrayList<ChkTaskDO>(rec);
		for (int i = 0; i < rec; i++) {
			ChkTaskDO chkTaskDO = new ChkTaskDO((Map<String, Object>) resList.get(i + 1));
			chkList.add(chkTaskDO);
		}
		return chkList;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertChkTask(ChkTaskDO chkTaskDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(chkTaskDO.getChkDate())) {// 对账日期
			sqlField.append(" CHK_DATE,");
			sqlVaule.append("#{CHK_DATE,jdbcType=VARCHAR},");
			map.put("CHK_DATE", chkTaskDO.getChkDate());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", chkTaskDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", chkTaskDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getTaskNo())) {// LOAD_HOST_FILE
			// 核心对账LOAD_DCT_FILE
			// 营销对账LOAD_POS_FILE
			// pos对账CHK_DTL
			// 流水勾对CHK_ALL
			// 对账总控
			sqlField.append(" TASK_NO,");
			sqlVaule.append("#{TASK_NO,jdbcType=VARCHAR},");
			map.put("TASK_NO", chkTaskDO.getTaskNo());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getCondExpr())) {// 依赖的前置任务
			sqlField.append(" COND_EXPR,");
			sqlVaule.append("#{COND_EXPR,jdbcType=VARCHAR},");
			map.put("COND_EXPR", chkTaskDO.getCondExpr());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getJobDesc())) {// 作业描述
			sqlField.append(" JOB_DESC,");
			sqlVaule.append("#{JOB_DESC,jdbcType=VARCHAR},");
			map.put("JOB_DESC", chkTaskDO.getJobDesc());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getChkStat())) {// 00待处理01对账成功02对账失败03正在处理
			sqlField.append(" CHK_STAT,");
			sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
			map.put("CHK_STAT", chkTaskDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getLockStat())) {// N-未锁定Y-锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", chkTaskDO.getLockStat());
		}
		sqlField.append(" TOT_NUM,"); // 总数量
		sqlVaule.append("#{TOT_NUM,jdbcType=LONG},");
		map.put("TOT_NUM", chkTaskDO.getTotNum());
		sqlField.append(" TOT_AMT,"); // 总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", chkTaskDO.getTotAmt());
		sqlField.append(" ERR_NUM,"); // 差错笔数
		sqlVaule.append("#{ERR_NUM,jdbcType=LONG},");
		map.put("ERR_NUM", chkTaskDO.getErrNum());
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", chkTaskDO.getProcNum());
		if (!StringTool.isNullOrEmpty(chkTaskDO.getStrTime())) {// 开始时间
			sqlField.append(" STR_TIME,");
			sqlVaule.append("#{STR_TIME,jdbcType=VARCHAR},");
			map.put("STR_TIME", chkTaskDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getEndTime())) {// 结束时间
			sqlField.append(" END_TIME,");
			sqlVaule.append("#{END_TIME,jdbcType=VARCHAR},");
			map.put("END_TIME", chkTaskDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", chkTaskDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", chkTaskDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getFileName())) {// 文件名称
			sqlField.append(" FILE_NAME,");
			sqlVaule.append("#{FILE_NAME,jdbcType=VARCHAR},");
			map.put("FILE_NAME", chkTaskDO.getFileName());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(chkTaskDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", chkTaskDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", chkTaskDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", chkTaskDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(chkTaskDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", chkTaskDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "chkTaskDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, chkTaskDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateChkTask(ChkTaskDO uptChkTaskDO, ChkTaskDO whereChkTaskDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereChkTaskDO.getChkDate());
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_TASK_NO", whereChkTaskDO.getTaskNo());

		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getLockStat())) {
			sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");
			map.put("WHERE_LOCK_STAT", whereChkTaskDO.getLockStat());
		}

		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_BUSI_NO", whereChkTaskDO.getBusiNo());

		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptChkTaskDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptChkTaskDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getCondExpr())) { // 依赖的前置任务
			sqlUpdate.append(", COND_EXPR=#{COND_EXPR,jdbcType=VARCHAR}");
			map.put("COND_EXPR", uptChkTaskDO.getCondExpr());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getJobDesc())) { // 作业描述
			sqlUpdate.append(", JOB_DESC=#{JOB_DESC,jdbcType=VARCHAR}");
			map.put("JOB_DESC", uptChkTaskDO.getJobDesc());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getChkStat())) { // 00待处理01对账成功02对账失败03正在处理
			sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
			map.put("CHK_STAT", uptChkTaskDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getLockStat())) { // N-未锁定Y-锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptChkTaskDO.getLockStat());
		}
		if (uptChkTaskDO.getTotNum() > 0) {// 总数量
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptChkTaskDO.getTotNum());
		}
		if (uptChkTaskDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptChkTaskDO.getTotAmt());
		}
		if (uptChkTaskDO.getErrNum() > 0) {// 差错笔数
			sqlUpdate.append(", ERR_NUM=#{ERR_NUM,jdbcType=LONG}");
			map.put("ERR_NUM", uptChkTaskDO.getErrNum());
		}
		if (uptChkTaskDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptChkTaskDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getStrTime())) { // 开始时间
			sqlUpdate.append(", STR_TIME=#{STR_TIME,jdbcType=VARCHAR}");
			map.put("STR_TIME", uptChkTaskDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getEndTime())) { // 结束时间
			sqlUpdate.append(", END_TIME=#{END_TIME,jdbcType=VARCHAR}");
			map.put("END_TIME", uptChkTaskDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptChkTaskDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptChkTaskDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getFileName())) { // 文件名称
			sqlUpdate.append(", FILE_NAME=#{FILE_NAME,jdbcType=VARCHAR}");
			map.put("FILE_NAME", uptChkTaskDO.getFileName());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptChkTaskDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptChkTaskDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptChkTaskDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChkTaskDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptChkTaskDO.getDac());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptChkTaskDO.toString());
			TrcLog.info(logFile, whereChkTaskDO.toString());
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
	public int deleteChkTaskDO(ChkTaskDO whereChkTaskDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_CHK_STAT", whereChkTaskDO.getChkStat());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChkTaskDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChkTaskDO> chkTaskDOList = new ArrayList<ChkTaskDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/**
	 *
	 * @param chkTaskDo
	 * @param origLockStat
	 * @param lockStat
	 * @param stat
	 * @return
	 */
	public int updateChkTaskForLockStat(ChkTaskDO chkTaskDo, String origLockStat, String lockStat, String stat,
										String busiNo) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(
				" AND CHK_DATE='%s' AND TASK_NO='%s' AND LOCK_STAT='%s' AND CHK_STAT='%s' AND BUSI_NO='%s'",
				chkTaskDo.getChkDate(), chkTaskDo.getTaskNo(), origLockStat, stat, busiNo);

		String sql = String.format(
				"UPDATE %s SET " + "CHK_STAT='%s',LOCK_STAT = '%s', RET_CODE = '%s',RET_MSG='%s',LAST_UPT_TIME='%s' "
						+ " WHERE 1=1 %s  ",
				TABLE_NAME, chkTaskDo.getChkStat(), lockStat, chkTaskDo.getRetCode(), chkTaskDo.getRetMsg(),
				chkTaskDo.getLastUptTime(), sqlWhere);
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

	/*
	 * list获取待处理的对账任务
	 */
	public List<ChkTaskDO> listWaitDealChkTask(String taskNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_STAT!=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_CHK_STAT", ChkTaskDO.STAT_SUCC);
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_LOCK_STAT", ChkTaskDO.LOCK_NO);
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_TASK_NO", taskNo);

		// 加上个日期吧，暂定1个月以内的对账任务。
		String nowDate = DateTool.getNowDate();
		String date = CommUtil.addDay(nowDate, -26);
		sqlWhere.append(" AND CHK_DATE>=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_CHK_DATE", date);

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChkTaskDO> chkTaskDOList = new ArrayList<ChkTaskDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return chkTaskDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			chkTaskDOList.add(new ChkTaskDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return chkTaskDOList;
	}

	/*
	 * list获取对账信息记录
	 */
	public List<ChkTaskDO> qryChkTaskInfoList(ChkTaskDO chkTaskDo, String startDate, String endDate, int strIndex,
											  int endIndex) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE 1=1");
		sqlWhere.append(" AND CHK_DATE >= " + startDate);// 00待处理01对账成功02对账失败03正在处理
		sqlWhere.append(" AND CHK_DATE <= " + endDate);// 00待处理01对账成功02对账失败03正在处理
		if (!StringTool.isNullOrEmpty(chkTaskDo.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理

		}
		if (!StringTool.isNullOrEmpty(chkTaskDo.getChkStat())) {
			sqlWhere.append(" AND CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		}
		sqlWhere.append(" ORDER BY CHK_DATE desc," + "( CASE WHEN CHK_STAT = '" + ChkTaskDO.STAT_FAIL + "' THEN 0 "
				+ "WHEN CHK_STAT = '" + ChkTaskDO.STAT_DOING + "' THEN 1 " + "WHEN CHK_STAT = '" + ChkTaskDO.STAT_INIT
				+ "' THEN 2 " + "WHEN CHK_STAT = '" + ChkTaskDO.STAT_SUCC + "' THEN 3 " + "ELSE 4 " + "END ) ASC");
		chkTaskDo.toDataPool(0);
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
//		List<Object> resList = null;
		int rec;
		try {
			rec = JDBCExecuter.getInstance().selectListOnPage(sql, TABLE_NAME, TABLE_NAME, strIndex, endIndex);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
		List<ChkTaskDO> chkTaskDOList = new ArrayList<ChkTaskDO>();
//		int rec = (int) resList.get(0);
//		if (rec == 0) {
//			return chkTaskDOList;
//		}
		for (int iNum = 0; iNum < rec; iNum++) {
			ChkTaskDO chkTaskDO = new ChkTaskDO(iNum);
			chkTaskDOList.add(chkTaskDO);
		}
		return chkTaskDOList;
	}

	/*
	 * 主要用于检测前置依赖条件是否完成。
	 */
	public int chkTaskDealBefore(String chkDate, String cond, String busiNo) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();

		sqlWhere.append(" WHERE CHK_DATE='").append(chkDate).append("'");
		if (!StringTool.isNullOrEmpty(busiNo)) {
			sqlWhere.append(" AND BUSI_NO='").append(busiNo).append("' ");
		}
		sqlWhere.append(" AND TASK_NO LIKE '").append(cond).append("%%' AND CHK_STAT!='").append(ChkTaskDO.STAT_SUCC)
				.append("'");

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
		ElemUtil.delete(TABLE_NAME);

		try {
			return DBUtil.executeSelect(sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
	}

	/*
	 * list获取表记录
	 */
	public Map<String, Object> getTotNum(ChkTaskDO whereChkTaskDO, String startDate, String endDate) {

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
			map.put("WHERE_BUSI_NO", whereChkTaskDO.getBusiNo());
		}
		sqlWhere.append(" AND (CHK_DATE>='" + startDate + "' AND CHK_DATE<='" + endDate + "') ");
		map.put("", startDate);
		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getChkStat())) {
			sqlWhere.append(" AND CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 退汇状态
			map.put("WHERE_CHK_STAT", whereChkTaskDO.getChkStat());
		}
		String sql = String.format("select count(1) AS TOT_NUM " + "from " + TABLE_NAME + " where 1=1 %s ", sqlWhere);

		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, map);
		Map<String, Object> tmpMap = (Map<String, Object>) mapList.get(1);
		return tmpMap;

	}

	/*
	 * 获取待告警的任务
	 */
	public List<ChkTaskDO> getWarnChkTaskDO(ChkTaskDO whereChkTaskDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereChkTaskDO.getChkDate());
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");// LOAD_HOST_FILE
		// 核心对账LOAD_DCT_FILE
		// 营销对账LOAD_POS_FILE
		// pos对账CHK_DTL
		// 流水勾对CHK_ALL
		// 对账总控
		map.put("WHERE_TASK_NO", whereChkTaskDO.getTaskNo());
		// 业务编号
		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 对账日期
			map.put("WHERE_BUSI_NO", whereChkTaskDO.getBusiNo());
		}
		// 对账状态
		if (!StringTool.isNullOrEmpty(whereChkTaskDO.getChkStat())) {
			sqlWhere.append(" AND CHK_STAT!=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 对账日期
			map.put("WHERE_CHK_STAT", whereChkTaskDO.getChkStat());
		}

		sqlWhere.append(" ORDER BY BUSI_NO");
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChkTaskDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		int rec = (int) resList.get(0);
		List<ChkTaskDO> chkList = new ArrayList<ChkTaskDO>(rec);
		for (int i = 0; i < rec; i++) {
			ChkTaskDO chkTaskDO = new ChkTaskDO((Map<String, Object>) resList.get(i + 1));
			chkList.add(chkTaskDO);
		}
		return chkList;
	}

	/**
	 * 检查日期区间对账任务是否全部处理完成。
	 *
	 * @param whereChkTaskDO
	 * @param startDate
	 * @param endDate
	 * @return
	 */
	public boolean checkTaskAllSucc(ChkTaskDO whereChkTaskDO, String startDate, String endDate) {
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereChkTaskDO.getBusiNo());
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");// LOAD_HOST_FILE
		map.put("WHERE_TASK_NO", whereChkTaskDO.getTaskNo());

		sqlWhere.append(" AND CHK_DATE>=#{WHERE_CHK_STR_DATE,jdbcType=VARCHAR} ");// 开始日期
		map.put("WHERE_CHK_STR_DATE", startDate);
		sqlWhere.append(" AND CHK_DATE<=#{WHERE_CHK_END_DATE,jdbcType=VARCHAR} ");// 结束日期
		map.put("WHERE_CHK_END_DATE", endDate);

		sqlWhere.append(" AND CHK_STAT!=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 退汇状态
		map.put("WHERE_CHK_STAT", ChkTaskDO.STAT_SUCC);

		String sql = String.format("SELECT COUNT(1) AS TOT_NUM " + "from " + TABLE_NAME + " where 1=1 %s ", sqlWhere);
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, map);
		Map<String, Object> tmpMap = (Map<String, Object>) mapList.get(1);
		Object object = tmpMap.get("TOT_NUM");
		if (object != null) {
			long totNum = Long.parseLong("" + object);
			if (totNum == 0) {
				return true;
			}
		}
		return false;

	}

	/**
	 * 获取相同业务种类编号的核心对账任务。
	 * @param whereChkTaskDO
	 * @return
	 */
	public List<ChkTaskDO> listChkTaskBusiKd(ChkTaskDO whereChkTaskDO, boolean fileFlg) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereChkTaskDO.getChkDate());
		sqlWhere.append(" AND TASK_NO=#{WHERE_TASK_NO,jdbcType=VARCHAR} ");// LOAD_HOST_FILE
		map.put("WHERE_TASK_NO", "LOAD_HOST_FILE");

		// dac保存了业务种类编号
		sqlWhere.append(" AND DAC=#{WHERE_DAC,jdbcType=VARCHAR} ");// LOAD_HOST_FILE
		map.put("WHERE_DAC", whereChkTaskDO.getDac());

		if(fileFlg) {
			sqlWhere.append(" AND FILE_NAME IS NOT NULL ");// LOAD_HOST_FILE
		}

		sqlWhere.append(" AND SHORT_RMRK IS NOT NULL AND MID_RMRK IS NOT NULL ORDER BY LAST_UPT_TIME DESC");
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChkTaskDO> chkTaskDOList = new ArrayList<ChkTaskDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return chkTaskDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			chkTaskDOList.add(new ChkTaskDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return chkTaskDOList;
	}
}
