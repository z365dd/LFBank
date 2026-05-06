package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.OthNoticeDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OthNoticeDao
 * 功能说明: 三方任务通知表
 */
public class OthNoticeDao {

	private static final String TABLE_NAME = "T_MLPP_OTH_NOTICE";

	private static OthNoticeDao inst = null;

	public static synchronized OthNoticeDao getInstance() {

		if (inst == null) {
			inst = new OthNoticeDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public OthNoticeDO getOthNoticeDO(OthNoticeDO whereOthNoticeDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereOthNoticeDO.getChkDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOthNoticeDO.getBusiNo());
		sqlWhere.append(" AND TASK_TP=#{WHERE_TASK_TP,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_TASK_TP", whereOthNoticeDO.getTaskTp());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOthNoticeDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		OthNoticeDO OthNoticeDO = new OthNoticeDO((Map<String, Object>) resList.get(1));
		return OthNoticeDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertOthNotice(OthNoticeDO OthNoticeDO) {
		String logFile = PubUtil.getLogFile();

		if (StringTool.isNullOrEmpty(OthNoticeDO.getLastUptTime())) {
			OthNoticeDO.setLastUptTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		}
		try {
			ElemUtil.delete(TABLE_NAME);
			OthNoticeDO.toDataPool(0);
			DBUtil.executeInsert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			TrcLog.info(logFile, OthNoticeDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateOthNotice(OthNoticeDO uptOthNoticeDO, OthNoticeDO whereOthNoticeDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereOthNoticeDO.getChkDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOthNoticeDO.getBusiNo());
		sqlWhere.append(" AND TASK_TP=#{WHERE_TASK_TP,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_TASK_TP", whereOthNoticeDO.getTaskTp());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptOthNoticeDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getStat())) { // 0-未通知1-已通知
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptOthNoticeDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getTaskTp())) { // 0-未通知1-已通知
			sqlUpdate.append(", TASK_TP=#{TASK_TP,jdbcType=VARCHAR}");
			map.put("TASK_TP", uptOthNoticeDO.getTaskTp());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getFileName())) { // 0-未通知1-已通知
			sqlUpdate.append(", FILE_NAME=#{FILE_NAME,jdbcType=VARCHAR}");
			map.put("FILE_NAME", uptOthNoticeDO.getFileName());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getLockStat())) { // N-未锁定Y-锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptOthNoticeDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getReqDate())) { // 请求日期
			sqlUpdate.append(", REQ_DATE=#{REQ_DATE,jdbcType=VARCHAR}");
			map.put("REQ_DATE", uptOthNoticeDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getReqSeq())) { // 请求流水
			sqlUpdate.append(", REQ_SEQ=#{REQ_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_SEQ", uptOthNoticeDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getSys())) { // 存放第三方渠道号
			sqlUpdate.append(", SYS=#{SYS,jdbcType=VARCHAR}");
			map.put("SYS", uptOthNoticeDO.getSys());
		}
		if (uptOthNoticeDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptOthNoticeDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptOthNoticeDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptOthNoticeDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptOthNoticeDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptOthNoticeDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptOthNoticeDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOthNoticeDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptOthNoticeDO.getDac());
		}

		sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
		map.put("TOT_NUM", uptOthNoticeDO.getTotNum());

		sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
		map.put("TOT_AMT", uptOthNoticeDO.getTotAmt());

		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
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
	public List<OthNoticeDO> listOthNoticeDO(OthNoticeDO whereOthNoticeDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(whereOthNoticeDO.getChkDate())) {
			sqlWhere.append(" AND CHK_DATE='").append(whereOthNoticeDO.getChkDate()).append("'");
		}
		if (!StringTool.isNullOrEmpty(whereOthNoticeDO.getStat())) {
			sqlWhere.append(" AND STAT='").append(whereOthNoticeDO.getStat()).append("'");
		}
		if (!StringTool.isNullOrEmpty(whereOthNoticeDO.getTaskTp())) {
			sqlWhere.append(" AND TASK_TP='").append(whereOthNoticeDO.getTaskTp()).append("'");
		}
		if (!StringTool.isNullOrEmpty(whereOthNoticeDO.getLockStat())) {
			sqlWhere.append(" AND LOCK_STAT='").append(whereOthNoticeDO.getLockStat()).append("'");
		}

		if (!StringTool.isNullOrEmpty(whereOthNoticeDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO='").append(whereOthNoticeDO.getBusiNo()).append("'");
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere.toString());
		int rec = 0;
		try {
			rec = DBUtil.executeSelect(sql, OthNoticeDao.TABLE_NAME);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOthNoticeDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OthNoticeDO> OthNoticeDOList = new ArrayList<OthNoticeDO>();
		if (rec == 0) {
			return OthNoticeDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			OthNoticeDOList.add(new OthNoticeDO(iNum));
		}
		return OthNoticeDOList;
	}

	public int updateNoticeForLockStat(OthNoticeDO OthNoticeDO, String origLockStat, String lockStat) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(
				" AND CHK_DATE='%s' AND BUSI_NO='%s' AND TASK_TP='%s' AND LOCK_STAT='%s' AND STAT='%s'",
				OthNoticeDO.getChkDate(), OthNoticeDO.getBusiNo(), OthNoticeDO.getTaskTp(), origLockStat,
				OthNoticeDO.getStat());

		String sql = String.format("UPDATE %s SET "
				+ "STAT='%s',LOCK_STAT = '%s',PROC_NUM = %d, RET_CODE = '%s',RET_MSG='%s',LAST_UPT_TIME='%s', ip='%s' "
				+ " WHERE 1=1 %s  ", TABLE_NAME, OthNoticeDO.getStat(), lockStat, OthNoticeDO.getProcNum(),
				OthNoticeDO.getRetCode(), OthNoticeDO.getRetMsg(), OthNoticeDO.getLastUptTime(), PubUtil.getLocalIp(),
				sqlWhere);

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

	public List<OthNoticeDO> getAllBusiOthNoticeDO(String chkDate, String busiNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", chkDate);
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", busiNo);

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
		List<OthNoticeDO> lists = new ArrayList<OthNoticeDO>();
		if ((int) resList.get(0) == 0) {
			return lists;
		}
		for (int i = 0; i < (int) resList.get(0); i++) {
			OthNoticeDO OthNoticeDO = new OthNoticeDO((Map<String, Object>) resList.get(i + 1));
			lists.add(OthNoticeDO);
		}
		return lists;
	}

}
