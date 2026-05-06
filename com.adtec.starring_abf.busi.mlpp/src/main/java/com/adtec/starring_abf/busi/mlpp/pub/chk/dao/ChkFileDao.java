package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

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
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkFileDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import org.springframework.beans.BeanUtils;

/*
 * 系统名称: 金融交易云
 * 类名称 : ChkFileDao
 * 功能说明: 对账文件控制表
 */
public class ChkFileDao {

	private static final String TABLE_NAME = "T_MLPP_CHK_FILE";

	private static ChkFileDao inst = null;

	public static synchronized ChkFileDao getInstance() {

		if (inst == null) {
			inst = new ChkFileDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ChkFileDO getChkFileDO(ChkFileDO whereChkFileDO) {
		String logFile = PubUtil.getLogFile();
		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereChkFileDO.getChkDate());
		sqlWhere.append(" AND SYS=#{WHERE_SYS,jdbcType=VARCHAR} ");// HOST-核心POS-收单YXPT-营销平台
		map.put("WHERE_SYS", whereChkFileDO.getSys());

		sqlWhere.append(" AND BUSI_KD=#{WHERE_BUSI_KD,jdbcType=VARCHAR} ");// 如果是下载核心对账文件则为对应的业务种类编号，其他系统可以为空。
		map.put("WHERE_BUSI_KD", whereChkFileDO.getBusiKd());

		if (!StringTool.isNullOrEmpty(whereChkFileDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 如果是下载核心对账文件则为对应的业务种类编号，其他系统可以为空。
			map.put("WHERE_STAT", whereChkFileDO.getStat());
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChkFileDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		ChkFileDO chkFileDO = new ChkFileDO((Map<String, Object>) resList.get(1));
		return chkFileDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertChkFile(ChkFileDO chkFileDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuilder sqlField = new StringBuilder();// 表字段
		StringBuilder sqlVaule = new StringBuilder();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(chkFileDO.getChkDate())) {// 对账日期
			sqlField.append(" CHK_DATE,");
			sqlVaule.append("#{CHK_DATE,jdbcType=VARCHAR},");
			map.put("CHK_DATE", chkFileDO.getChkDate());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getSys())) {// HOST-核心POS-收单YXPT-营销平台
			sqlField.append(" SYS,");
			sqlVaule.append("#{SYS,jdbcType=VARCHAR},");
			map.put("SYS", chkFileDO.getSys());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getBusiKd())) {// 如果是下载核心对账文件则为对应的业务种类编号，其他系统可以为空。
			sqlField.append(" BUSI_KD,");
			sqlVaule.append("#{BUSI_KD,jdbcType=VARCHAR},");
			map.put("BUSI_KD", chkFileDO.getBusiKd());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getStat())) {// 00待处理01对账成功02对账失败03正在处理
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", chkFileDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getLockStat())) {// N-未锁定Y-锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", chkFileDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getHostDate())) {// 核心日期
			sqlField.append(" HOST_DATE,");
			sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
			map.put("HOST_DATE", chkFileDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getHostSeq())) {// 核心委托号
			sqlField.append(" HOST_SEQ,");
			sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
			map.put("HOST_SEQ", chkFileDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getIp())) {// 文件保存的服务器ip
			sqlField.append(" IP,");
			sqlVaule.append("#{IP,jdbcType=VARCHAR},");
			map.put("IP", chkFileDO.getIp());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getFileName())) {// 文件名称
			sqlField.append(" FILE_NAME,");
			sqlVaule.append("#{FILE_NAME,jdbcType=VARCHAR},");
			map.put("FILE_NAME", chkFileDO.getFileName());
		}
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", chkFileDO.getProcNum());

		if (!StringTool.isNullOrEmpty(chkFileDO.getStrTime())) {// 开始时间
			sqlField.append(" STR_TIME,");
			sqlVaule.append("#{STR_TIME,jdbcType=VARCHAR},");
			map.put("STR_TIME", chkFileDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getEndTime())) {// 结束时间
			sqlField.append(" END_TIME,");
			sqlVaule.append("#{END_TIME,jdbcType=VARCHAR},");
			map.put("END_TIME", chkFileDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", chkFileDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", chkFileDO.getRetMsg());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(chkFileDO.getShortRmrk())) {// 存放核心返回的委托号
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", chkFileDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", chkFileDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(chkFileDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", chkFileDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "chkFileDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, chkFileDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateChkFile(ChkFileDO uptChkFileDO, ChkFileDO whereChkFileDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		StringBuilder sqlUpdate = new StringBuilder();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereChkFileDO.getChkDate());
		sqlWhere.append(" AND SYS=#{WHERE_SYS,jdbcType=VARCHAR} ");// HOST-核心POS-收单YXPT-营销平台
		map.put("WHERE_SYS", whereChkFileDO.getSys());
		sqlWhere.append(" AND BUSI_KD=#{WHERE_BUSI_KD,jdbcType=VARCHAR} ");// 如果是下载核心对账文件则为对应的业务种类编号，其他系统可以为空。
		map.put("WHERE_BUSI_KD", whereChkFileDO.getBusiKd());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptChkFileDO.getStat())) { // 00待处理01对账成功02对账失败03正在处理
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptChkFileDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getLockStat())) { // N-未锁定Y-锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptChkFileDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getHostDate())) { // 核心日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptChkFileDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getHostSeq())) { // 核心委托号
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptChkFileDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getIp())) { // 文件保存的服务器ip
			sqlUpdate.append(", IP=#{IP,jdbcType=VARCHAR}");
			map.put("IP", uptChkFileDO.getIp());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getFileName())) { // 文件名称
			sqlUpdate.append(", FILE_NAME=#{FILE_NAME,jdbcType=VARCHAR}");
			map.put("FILE_NAME", uptChkFileDO.getFileName());
		}
		if (uptChkFileDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptChkFileDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getStrTime())) { // 开始时间
			sqlUpdate.append(", STR_TIME=#{STR_TIME,jdbcType=VARCHAR}");
			map.put("STR_TIME", uptChkFileDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getEndTime())) { // 结束时间
			sqlUpdate.append(", END_TIME=#{END_TIME,jdbcType=VARCHAR}");
			map.put("END_TIME", uptChkFileDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptChkFileDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptChkFileDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getShortRmrk())) { // 存放核心返回的委托号
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptChkFileDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptChkFileDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChkFileDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptChkFileDO.getLongRmrk());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptChkFileDO.toString());
			TrcLog.info(logFile, whereChkFileDO.toString());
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

	/**
	 * 锁定任务表
	 *
	 * @param chkFileDo
	 * @param origLockStat
	 * @param lockStat
	 * @param stat
	 * @return
	 */
	public int updateChkTaskForLockStat(ChkFileDO chkFileDo, String origLockStat, String lockStat, String stat) {
		String logFile = PubUtil.getLogFile();

        String sqlWhere = String.format(" CHK_DATE = '%s' AND SYS='%s' AND BUSI_KD= '%s' AND LOCK_STAT='%s' AND STAT='%s'",
                chkFileDo.getChkDate(), chkFileDo.getSys(), chkFileDo.getBusiKd(), origLockStat, stat);

		String sql = String.format(
				"UPDATE %s SET STAT='%s',LOCK_STAT = '%s', RET_CODE = '%s',RET_MSG='%s',LAST_UPT_TIME='%s' "
						+ " WHERE %s  ",
				TABLE_NAME, chkFileDo.getStat(), lockStat, chkFileDo.getRetCode(), chkFileDo.getRetMsg(),
				chkFileDo.getLastUptTime(), sqlWhere);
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

	public boolean getAndLockFileTask(ChkFileDO chkFileDO) {
		try {
			ChkFileDO chkFileDO2 = getChkFileDO(chkFileDO);

			int rec = 0;
			if (chkFileDO2 == null) {
				chkFileDO.setStat(ChkFileDO.STAT_INIT);
				chkFileDO.setLockStat(ChkFileDO.LOCK_YES);
				insertChkFile(chkFileDO);
				return true;
			} else {
				//赋值属性
				BeanUtils.copyProperties(chkFileDO,chkFileDO2);
				if (!ChkFileDO.STAT_SUCC.equals(chkFileDO2.getStat())) {
					rec = updateChkTaskForLockStat(chkFileDO, ChkFileDO.LOCK_NO, ChkFileDO.LOCK_YES,
							ChkFileDO.STAT_INIT);
					if (rec == 1) {
						chkFileDO.setLockStat(ChkFileDO.LOCK_YES);
						return true;
					} else {
						return false;
					}
				} else {
					chkFileDO.setHostDate(chkFileDO2.getHostDate());
					chkFileDO.setHostSeq(chkFileDO2.getHostSeq());
					// 如果是已经处理完成的，就不用锁了。
					chkFileDO.setStat(ChkFileDO.STAT_SUCC);
					return true;
				}
			}
		} catch (Exception e) {
			return false;
		}
	}
}
