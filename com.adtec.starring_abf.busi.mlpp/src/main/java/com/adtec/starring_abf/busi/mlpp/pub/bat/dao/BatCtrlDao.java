package com.adtec.starring_abf.busi.mlpp.pub.bat.dao;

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
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : BatCtrlPayeeDao
 * 功能说明: 批量代收控制表
 */
public class BatCtrlDao {

	private static final String TABLE_NAME = "T_MLPP_BAT_CTRL";

	private static BatCtrlDao inst = null;

	public static synchronized BatCtrlDao getInstance() {

		if (inst == null) {
			inst = new BatCtrlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public BatCtrlDO getbatCtrlDO(String plat_date, String busiNo, String taskTp, String clrTp) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");
		map.put("WHERE_PLAT_DATE", plat_date);
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_BUSI_NO", busiNo);
		sqlWhere.append(" AND TASK_TP=#{WHERE_TASK_TP,jdbcType=VARCHAR} ");
		map.put("WHERE_TASK_TP", taskTp);
		sqlWhere.append(" AND CLR_TP=#{WHERE_CLR_TP,jdbcType=VARCHAR} ");
		map.put("WHERE_CLR_TP", clrTp);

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
		BatCtrlDO batCtrlDO = new BatCtrlDO((Map<String, Object>) resList.get(1));
		return batCtrlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertBatCtrl(BatCtrlDO batCtrlDO) {
		String logFile = PubUtil.getLogFile();
		try {
			ElemUtil.delete(TABLE_NAME);
			batCtrlDO.toDataPool(0);
			IBaseDos dos = DBUtil.getIBaseDos();
			dos.insert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			TrcLog.info(logFile, batCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateBatCtrl(BatCtrlDO uptBatCtrlDO, BatCtrlDO whereBatCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_PLAT_DATE", whereBatCtrlDO.getPlatDate());
		sqlWhere.append(" AND BAT_NO=#{WHERE_BAT_NO,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_BAT_NO", whereBatCtrlDO.getBatNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getSubBatNo())) { // 子批次号
			sqlUpdate.append(", SUB_BAT_NO=#{SUB_BAT_NO,jdbcType=VARCHAR}");
			map.put("SUB_BAT_NO", uptBatCtrlDO.getSubBatNo());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getBusiNo())) { // 表名称
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptBatCtrlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getBusiName())) { // 表模板名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptBatCtrlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptBatCtrlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getChnlSeq())) { // 渠道流水
			sqlUpdate.append(", CHNL_SEQ=#{CHNL_SEQ,jdbcType=VARCHAR}");
			map.put("CHNL_SEQ", uptBatCtrlDO.getChnlSeq());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getChnlDate())) { // 渠道日期
			sqlUpdate.append(", CHNL_DATE=#{CHNL_DATE,jdbcType=VARCHAR}");
			map.put("CHNL_DATE", uptBatCtrlDO.getChnlDate());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getTaskTp())) { // 1-代收2-代付
			sqlUpdate.append(", TASK_TP=#{TASK_TP,jdbcType=VARCHAR}");
			map.put("TASK_TP", uptBatCtrlDO.getTaskTp());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getClrTp())) {
			sqlUpdate.append(", CLR_TP=#{CLR_TP,jdbcType=VARCHAR}");
			map.put("CLR_TP", uptBatCtrlDO.getClrTp());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getReqFileName())) { // 请求文件名称
			sqlUpdate.append(", REQ_FILE_NAME=#{REQ_FILE_NAME,jdbcType=VARCHAR}");
			map.put("REQ_FILE_NAME", uptBatCtrlDO.getReqFileName());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getResFileName())) { // 响应文件名称
			sqlUpdate.append(", RES_FILE_NAME=#{RES_FILE_NAME,jdbcType=VARCHAR}");
			map.put("RES_FILE_NAME", uptBatCtrlDO.getResFileName());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getReqHostFileName())) { // 请求核心文件名
			sqlUpdate.append(", REQ_HOST_FILE_NAME=#{REQ_HOST_FILE_NAME,jdbcType=VARCHAR}");
			map.put("REQ_HOST_FILE_NAME", uptBatCtrlDO.getReqHostFileName());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getResHostFileName())) { // 核心应答文件名
			sqlUpdate.append(", RES_HOST_FILE_NAME=#{RES_HOST_FILE_NAME,jdbcType=VARCHAR}");
			map.put("RES_HOST_FILE_NAME", uptBatCtrlDO.getResHostFileName());
		}

		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getStat())) { // 01-待明细拷入21-待批量提交22-待批量返盘31-待过账处理41-待迁移历史表90-成功91-失败
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptBatCtrlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getBatSeq())) { // 核心委托号
			sqlUpdate.append(", BAT_SEQ=#{BAT_SEQ,jdbcType=VARCHAR}");
			map.put("BAT_SEQ", uptBatCtrlDO.getBatSeq());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getNoteFlg())) { // 是否通知第三方0-否1-是2-已通知
			sqlUpdate.append(", NOTE_FLG=#{NOTE_FLG,jdbcType=VARCHAR}");
			map.put("NOTE_FLG", uptBatCtrlDO.getNoteFlg());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getEntrAcct())) { // 单位账号
			sqlUpdate.append(", ENTR_ACCT=#{ENTR_ACCT,jdbcType=VARCHAR}");
			map.put("ENTR_ACCT", uptBatCtrlDO.getEntrAcct());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getEntrAcctName())) { // 单位账户名称
			sqlUpdate.append(", ENTR_ACCT_NAME=#{ENTR_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("ENTR_ACCT_NAME", uptBatCtrlDO.getEntrAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getIntrmAcctFlg())) { // 过渡户标志Y-使用N-不使用
			sqlUpdate.append(", INTRM_ACCT_FLG=#{INTRM_ACCT_FLG,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT_FLG", uptBatCtrlDO.getIntrmAcctFlg());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getIntrmAcct())) { // 过渡账户
			sqlUpdate.append(", INTRM_ACCT=#{INTRM_ACCT,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT", uptBatCtrlDO.getIntrmAcct());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getIntrmAcctName())) { // 过渡账户名称
			sqlUpdate.append(", INTRM_ACCT_NAME=#{INTRM_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT_NAME", uptBatCtrlDO.getIntrmAcctName());
		}
		if (uptBatCtrlDO.getTotNum() > 0) {// 总数量
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptBatCtrlDO.getTotNum());
		}
		if (uptBatCtrlDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptBatCtrlDO.getTotAmt());
		}
		if (uptBatCtrlDO.getSuccTotNum() > 0) {// 成功总数量
			sqlUpdate.append(", SUCC_TOT_NUM=#{SUCC_TOT_NUM,jdbcType=LONG}");
			map.put("SUCC_TOT_NUM", uptBatCtrlDO.getSuccTotNum());
		}
		if (uptBatCtrlDO.getSuccTotAmt() > 0.001) {// 成功总金额
			sqlUpdate.append(", SUCC_TOT_AMT=#{SUCC_TOT_AMT,jdbcType=DOUBLE}");
			map.put("SUCC_TOT_AMT", uptBatCtrlDO.getSuccTotAmt());
		}
		if (uptBatCtrlDO.getFailTotNum() > 0) {// 失败的总数量
			sqlUpdate.append(", FAIL_TOT_NUM=#{FAIL_TOT_NUM,jdbcType=LONG}");
			map.put("FAIL_TOT_NUM", uptBatCtrlDO.getFailTotNum());
		}
		if (uptBatCtrlDO.getFailTotAmt() > 0.001) {// 失败总金额
			sqlUpdate.append(", FAIL_TOT_AMT=#{FAIL_TOT_AMT,jdbcType=DOUBLE}");
			map.put("FAIL_TOT_AMT", uptBatCtrlDO.getFailTotAmt());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getPostingDate())) { // 过账日期
			sqlUpdate.append(", POSTING_DATE=#{POSTING_DATE,jdbcType=VARCHAR}");
			map.put("POSTING_DATE", uptBatCtrlDO.getPostingDate());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getPostingSeq())) { // 过账流水
			sqlUpdate.append(", POSTING_SEQ=#{POSTING_SEQ,jdbcType=VARCHAR}");
			map.put("POSTING_SEQ", uptBatCtrlDO.getPostingSeq());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getPostingStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", POSTING_STAT=#{POSTING_STAT,jdbcType=VARCHAR}");
			map.put("POSTING_STAT", uptBatCtrlDO.getPostingStat());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getLockStat())) { // N-未锁定Y-锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptBatCtrlDO.getLockStat());
		}
		if (uptBatCtrlDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptBatCtrlDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptBatCtrlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptBatCtrlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptBatCtrlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptBatCtrlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptBatCtrlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptBatCtrlDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(uptBatCtrlDO.getFileEncoding())) { // DAC
			sqlUpdate.append(", FILE_ENCODING=#{FILE_ENCODING,jdbcType=VARCHAR}");
			map.put("FILE_ENCODING", uptBatCtrlDO.getFileEncoding());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptBatCtrlDO.toString());
			TrcLog.info(logFile, whereBatCtrlDO.toString());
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
	public List<BatCtrlDO> listbatCtrlDO(BatCtrlDO whereBatCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_PLAT_DATE", whereBatCtrlDO.getPlatDate());
		sqlWhere.append(" AND BAT_NO=#{WHERE_BAT_NO,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_BAT_NO", whereBatCtrlDO.getBatNo());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_BUSI_NO", whereBatCtrlDO.getBusiNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBatCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BatCtrlDO> batCtrlDOList = new ArrayList<BatCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return batCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			batCtrlDOList.add(new BatCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return batCtrlDOList;
	}

	/**
	 * 获取待自动处理的DO列表
	 * 
	 * @param maxRecNum
	 * @param maxProcNum
	 * @return
	 */
	public List<BatCtrlDO> listBatCtrlForDeal(int maxRecNum, int maxProcNum, String stat) {
		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		BatCtrlDO batCtrlDO = new BatCtrlDO();

		sqlWhere.append(String.format(" AND STAT ='%s' ", stat));
		// 如果是未提交核心之前的状态，则只下载当天的批次任务。
		if (BatConst.CTRL_STAT_INIT.equals(stat) || BatConst.STAT_WAIT_INSERT.equals(stat)
				|| BatConst.CTRL_STAT_WAIT_FBAT_SMT.equals(stat)) {
			sqlWhere.append(String.format(" AND PLAT_DATE ='%s' ", PubUtil.getPlatDate()));
		}
		batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
		sqlWhere.append(" AND LOCK_STAT = #{LOCK_STAT,jdbcType=VARCHAR} ");
		batCtrlDO.setProcNum(maxProcNum);
		sqlWhere.append(" AND PROC_NUM<#{PROC_NUM,jdbcType=LONG} ");
		sqlWhere.append(" ORDER BY LAST_UPT_TIME ASC,PROC_NUM DESC ");
		batCtrlDO.toDataPool(0);

		String sql = String.format("select * from " + TABLE_NAME + " where 1=1 %s ", sqlWhere);
		int rec;
		try {
			JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
			rec = jdbcInst.selectListOnPage(sql, TABLE_NAME, TABLE_NAME, 0, maxRecNum);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}

		List<BatCtrlDO> batCtrlDOList = new ArrayList<BatCtrlDO>();
		for (int i = 0; i < rec; i++) {
			batCtrlDOList.add(new BatCtrlDO(i));
		}
		return batCtrlDOList;
	}

	/**
	 * 获取待自动处理的DO列表
	 * 
	 * @param maxRecNum
	 * @param maxProcNum
	 * @return
	 */
	public List<BatCtrlDO> listBatCtrlForRsltNote(int maxRecNum, int maxProcNum) {
		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		BatCtrlDO batCtrlDO = new BatCtrlDO();

		sqlWhere.append(String.format(" AND NOTE_STAT in ('%s') ", BatConst.NOTE_FLG_YES));
		batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
		sqlWhere.append(" AND LOCK_STAT = #{LOCK_STAT,jdbcType=VARCHAR} ");
		batCtrlDO.setProcNum(maxProcNum);
		sqlWhere.append(" AND PROC_NUM<#{PROC_NUM,jdbcType=LONG} ");
		sqlWhere.append(" ORDER BY  LAST_UPT_TIME ASC,PROC_NUM DESC ");
		batCtrlDO.toDataPool(0);

		String sql = String.format("select * from " + TABLE_NAME + " where 1=1 %s ", sqlWhere);
		int rec;
		try {
			JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
			rec = jdbcInst.selectListOnPage(sql, TABLE_NAME, TABLE_NAME, 0, maxRecNum);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}

		List<BatCtrlDO> batCtrlDOList = new ArrayList<BatCtrlDO>();
		for (int i = 0; i < rec; i++) {
			batCtrlDOList.add(new BatCtrlDO(i));
		}
		return batCtrlDOList;
	}

	/**
	 * 更新锁定状态
	 * 
	 * @param batCtrlDO
	 * @param origLockStat
	 * @param lockStat
	 * @return
	 */
	public int updateBatCtrlForLockStat(BatCtrlDO batCtrlDO, String origLockStat, String lockStat, String stat) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(" AND PLAT_DATE='%s' AND BAT_NO='%s' AND LOCK_STAT='%s' AND STAT='%s'",
				batCtrlDO.getPlatDate(), batCtrlDO.getBatNo(), origLockStat, stat);

		String sql = String.format(
				"UPDATE %s SET "
						+ "STAT='%s',LOCK_STAT = '%s',PROC_NUM = %d, RET_CODE = '%s',RET_MSG='%s',LAST_UPT_TIME='%s' "
						+ " WHERE 1=1 %s  ",
				TABLE_NAME, batCtrlDO.getStat(), lockStat, batCtrlDO.getProcNum(), batCtrlDO.getRetCode(),
				batCtrlDO.getRetMsg(), batCtrlDO.getLastUptTime(), sqlWhere);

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
	 * 根据索引更新记录
	 */
	public void updateBatCtrl(BatCtrlDO batCtrlDO, String stat) {
		String logFile = PubUtil.getLogFile();
		String sqlWhere = String.format(" PLAT_DATE='%s' AND BAT_NO='%s' AND STAT='%s' ", batCtrlDO.getPlatDate(),
				batCtrlDO.getBatNo(), stat);

		ElemUtil.delete(TABLE_NAME);
		batCtrlDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.update(TABLE_NAME, TABLE_NAME, null, sqlWhere.toString());
			DBUtil.commit();
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/**
	 * 获取待自动处理的DO列表
	 * 
	 * @param maxRecNum
	 * @param maxProcNum
	 * @return
	 */
	public List<BatCtrlDO> listBatCtrlToDeal(int maxRecNum, String stat) {
		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		BatCtrlDO batCtrlDO = new BatCtrlDO();

		sqlWhere.append(String.format(" AND STAT ='%s' ", stat));
		// 如果是未提交核心之前的状态，则只下载当天的批次任务。
		if (BatConst.CTRL_STAT_INIT.equals(stat) || BatConst.STAT_WAIT_INSERT.equals(stat)
				|| BatConst.CTRL_STAT_WAIT_FBAT_SMT.equals(stat)) {
			sqlWhere.append(String.format(" AND PLAT_DATE ='%s' ", PubUtil.getPlatDate()));
		}

		batCtrlDO.setLockStat(BatConst.LOCK_STAT_NO);
		sqlWhere.append(" AND LOCK_STAT = #{LOCK_STAT,jdbcType=VARCHAR} ");
		sqlWhere.append(" ORDER BY LAST_UPT_TIME ASC,PROC_NUM DESC ");
		batCtrlDO.toDataPool(0);

		String sql = String.format("select * from " + TABLE_NAME + " where 1=1 %s ", sqlWhere);
		int rec;
		try {
			JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
			rec = jdbcInst.selectListOnPage(sql, TABLE_NAME, TABLE_NAME, 0, maxRecNum);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}

		List<BatCtrlDO> batCtrlDOList = new ArrayList<BatCtrlDO>();
		for (int i = 0; i < rec; i++) {
			batCtrlDOList.add(new BatCtrlDO(i));
		}
		return batCtrlDOList;
	}

	/*
	 * 获取日期区间指定的任务列表，清算方法使用
	 */
	public List<BatCtrlDO> getbatCtrlDOList(String strDate, String endDate, String busiNo, String taskTp,
			String clrTp) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
		map.put("WHERE_STR_DATE", strDate);
		sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
		map.put("WHERE_END_DATE", endDate);
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_BUSI_NO", busiNo);
		sqlWhere.append(" AND TASK_TP=#{WHERE_TASK_TP,jdbcType=VARCHAR} ");
		map.put("WHERE_TASK_TP", taskTp);
		sqlWhere.append(" AND CLR_TP=#{WHERE_CLR_TP,jdbcType=VARCHAR} ");
		map.put("WHERE_CLR_TP", clrTp);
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
		List<BatCtrlDO> batCtrlDOList = new ArrayList<BatCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return batCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			batCtrlDOList.add(new BatCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return batCtrlDOList;
	}
}
