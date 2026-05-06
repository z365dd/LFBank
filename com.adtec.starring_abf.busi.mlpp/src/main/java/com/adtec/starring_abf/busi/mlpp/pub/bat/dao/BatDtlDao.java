package com.adtec.starring_abf.busi.mlpp.pub.bat.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : RevcDtlDao
 * 功能说明: 批量代收明细模板表
 */
public class BatDtlDao {

	private static final String TABLE_NAME = "T_MLPP_BAT_DTL";

	private static BatDtlDao inst = null;

	public static synchronized BatDtlDao getInstance() {

		if (inst == null) {
			inst = new BatDtlDao();
		}
		return inst;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertBatDtl(BatDtlDO batDtlDO) {
		String logFile = PubUtil.getLogFile();
		try {
			ElemUtil.delete(TABLE_NAME);
			batDtlDO.toDataPool(0);
			IBaseDos dos = DBUtil.getIBaseDos();
			dos.insert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateBatDtl(BatDtlDO uptBatDtlDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_PLAT_DATE", uptBatDtlDO.getPlatDate());
		sqlWhere.append(" AND BAT_NO=#{WHERE_BAT_NO,jdbcType=VARCHAR} ");// 批次号
		map.put("WHERE_BAT_NO", uptBatDtlDO.getBatNo());
		sqlWhere.append(" AND SER=#{WHERE_SER,jdbcType=LONG} ");// 序号
		map.put("WHERE_SER", uptBatDtlDO.getSer());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getStat())) { // 00-初始化10-成功20-失败
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptBatDtlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getOthSeq())) { // 存放第三方序号
			sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
			map.put("OTH_SEQ", uptBatDtlDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayAcct())) { // 付款账号
			sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
			map.put("PAY_ACCT", uptBatDtlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayAcctName())) { // 付款账户名称
			sqlUpdate.append(", PAY_ACCT_NAME=#{PAY_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAY_ACCT_NAME", uptBatDtlDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayBank())) { // 付款行号
			sqlUpdate.append(", PAY_BANK=#{PAY_BANK,jdbcType=VARCHAR}");
			map.put("PAY_BANK", uptBatDtlDO.getPayBank());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayOpenBank())) { // 缴费开行号
			sqlUpdate.append(", PAY_OPEN_BANK=#{PAY_OPEN_BANK,jdbcType=VARCHAR}");
			map.put("PAY_OPEN_BANK", uptBatDtlDO.getPayOpenBank());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayAcctTp())) { // 付款账户类型
			sqlUpdate.append(", PAY_ACCT_TP=#{PAY_ACCT_TP,jdbcType=VARCHAR}");
			map.put("PAY_ACCT_TP", uptBatDtlDO.getPayAcctTp());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayeeAcct())) { // 收款账号
			sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT", uptBatDtlDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayeeAcctName())) { // 收款账户名称
			sqlUpdate.append(", PAYEE_ACCT_NAME=#{PAYEE_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT_NAME", uptBatDtlDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayeeBank())) { // 收款行号
			sqlUpdate.append(", PAYEE_BANK=#{PAYEE_BANK,jdbcType=VARCHAR}");
			map.put("PAYEE_BANK", uptBatDtlDO.getPayeeBank());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayeeOpenBank())) { // 收款开行号
			sqlUpdate.append(", PAYEE_OPEN_BANK=#{PAYEE_OPEN_BANK,jdbcType=VARCHAR}");
			map.put("PAYEE_OPEN_BANK", uptBatDtlDO.getPayeeOpenBank());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getPayeeAcctTp())) { // 收款账户类型
			sqlUpdate.append(", PAYEE_ACCT_TP=#{PAYEE_ACCT_TP,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT_TP", uptBatDtlDO.getPayeeAcctTp());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getProtNo())) { // 协议书号
			sqlUpdate.append(", PROT_NO=#{PROT_NO,jdbcType=VARCHAR}");
			map.put("PROT_NO", uptBatDtlDO.getProtNo());
		}
		if (uptBatDtlDO.getTranAmt() > 0.001) {// 交易金额
			sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
			map.put("TRAN_AMT", uptBatDtlDO.getTranAmt());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getTranDesc())) { // 交易描述
			sqlUpdate.append(", TRAN_DESC=#{TRAN_DESC,jdbcType=VARCHAR}");
			map.put("TRAN_DESC", uptBatDtlDO.getTranDesc());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getCustName())) { // 交易描述
			sqlUpdate.append(", CUST_NAME=#{CUST_NAME,jdbcType=VARCHAR}");
			map.put("CUST_NAME", uptBatDtlDO.getCustName());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getAddr())) { // 交易描述
			sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
			map.put("ADDR", uptBatDtlDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getCustNo())) { // 交易描述
			sqlUpdate.append(", CUST_NO=#{CUST_NO,jdbcType=VARCHAR}");
			map.put("CUST_NO", uptBatDtlDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getRealPayAcct())) { // 实际付款账号
			sqlUpdate.append(", REAL_PAY_ACCT=#{REAL_PAY_ACCT,jdbcType=VARCHAR}");
			map.put("REAL_PAY_ACCT", uptBatDtlDO.getRealPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getRealPayAcctName())) { // 真实付款账户名称
			sqlUpdate.append(", REAL_PAY_ACCT_NAME=#{REAL_PAY_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("REAL_PAY_ACCT_NAME", uptBatDtlDO.getRealPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getRealPayeeAcct())) { // 实际收款账号
			sqlUpdate.append(", REAL_PAYEE_ACCT=#{REAL_PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("REAL_PAYEE_ACCT", uptBatDtlDO.getRealPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getRealPayeeAcctName())) { // 实际收款账号名称
			sqlUpdate.append(", REAL_PAYEE_ACCT_NAME=#{REAL_PAYEE_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("REAL_PAYEE_ACCT_NAME", uptBatDtlDO.getRealPayeeAcctName());
		}
		if (uptBatDtlDO.getRealAmt() > 0.001) {// 真实金额
			sqlUpdate.append(", REAL_AMT=#{REAL_AMT,jdbcType=DOUBLE}");
			map.put("REAL_AMT", uptBatDtlDO.getRealAmt());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getSumCode())) { // 摘要代码
			sqlUpdate.append(", SUM_CODE=#{SUM_CODE,jdbcType=VARCHAR}");
			map.put("SUM_CODE", uptBatDtlDO.getSumCode());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getSumDesc())) { // 摘要描述
			sqlUpdate.append(", SUM_DESC=#{SUM_DESC,jdbcType=VARCHAR}");
			map.put("SUM_DESC", uptBatDtlDO.getSumDesc());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getHostDate())) { // 核心日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptBatDtlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getHostSeq())) { // 核心流水
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptBatDtlDO.getHostSeq());
		}
		if (uptBatDtlDO.getPayAcctBal() > 0.001) {// 付款账号余额
			sqlUpdate.append(", PAY_ACCT_BAL=#{PAY_ACCT_BAL,jdbcType=DOUBLE}");
			map.put("PAY_ACCT_BAL", uptBatDtlDO.getPayAcctBal());
		}
		if (uptBatDtlDO.getPayeeAcctBal() > 0.001) {// 收款账号余额
			sqlUpdate.append(", PAYEE_ACCT_BAL=#{PAYEE_ACCT_BAL,jdbcType=DOUBLE}");
			map.put("PAYEE_ACCT_BAL", uptBatDtlDO.getPayeeAcctBal());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptBatDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptBatDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getMsgClob())) { // 报文CLOB
			sqlUpdate.append(", MSG_CLOB=#{MSG_CLOB,jdbcType=VARCHAR}");
			map.put("MSG_CLOB", uptBatDtlDO.getMsgClob());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptBatDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptBatDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptBatDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBatDtlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptBatDtlDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptBatDtlDO.toString());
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
	 * delete记录
	 */
	public void deleteBatDtlDO(String platDate, String batNo) {

		String logFile = PubUtil.getLogFile();
		String sql = "DELETE FROM " + TABLE_NAME + " WHERE PLAT_DATE='" + platDate + "' AND BAT_NO='" + batNo + "'";
		TrcLog.log(logFile, sql);

		try {
			DBUtil.executeDelete(sql);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}

	}

	/**
	 * 游标轮询方式获取
	 * 
	 * @param tabName
	 * @param batDtlDO
	 * @return
	 */
	public String listBatDtlForCursor(String tabName, BatDtlDO batDtlDO) {
		// 拼接sql
		StringBuffer sqlWhere = new StringBuffer();
		sqlWhere.append(" PLAT_DATE='" + batDtlDO.getPlatDate() + "' AND BAT_NO = '" + batDtlDO.getBatNo() + "' ");
		if (!StringTool.isNullOrEmpty(batDtlDO.getStat())) {
			sqlWhere.append("AND STAT = '" + batDtlDO.getStat() + "' ");
		}

		sqlWhere.append(" ORDER BY SER ASC ");
		String sql = String.format("SELECT * FROM " + tabName + " WHERE %s ", sqlWhere);

		// 执行sql
		return DBUtil.executeSelectCursor(sql, TABLE_NAME, TABLE_NAME);

	}

	/**
	 * 根据指定字段更新
	 * 
	 * @param tabName
	 * @param batDtlDO
	 */
	public int updateBatDtlForSpecifiedColumn(BatDtlDO batDtlDO) {
		String logFile = PubUtil.getLogFile();

		StringBuilder sqlUpt = new StringBuilder();
		sqlUpt.append("STAT='" + batDtlDO.getStat() + "'");

		if (!StringTool.isNullOrEmpty(batDtlDO.getRetCode())) {
			sqlUpt.append(",RET_CODE='" + batDtlDO.getRetCode() + "'");
		}
		if (!StringTool.isNullOrEmpty(batDtlDO.getRetMsg())) {
			sqlUpt.append(",RET_MSG='" + batDtlDO.getRetMsg() + "'");
		}
		if (!StringTool.isNullOrEmpty(batDtlDO.getLastUptTime())) {
			sqlUpt.append(",LAST_UPT_TIME='" + batDtlDO.getLastUptTime() + "'");
		}
		if (!StringTool.isNullOrEmpty(batDtlDO.getHostDate())) {
			sqlUpt.append(",HOST_DATE='" + batDtlDO.getHostDate() + "'");
		}
		if (!StringTool.isNullOrEmpty(batDtlDO.getHostSeq())) {
			sqlUpt.append(",HOST_SEQ='" + batDtlDO.getHostSeq() + "'");
		}
		if (!CommUtil.isZero(batDtlDO.getPayAcctBal())) {
			sqlUpt.append(",PAY_ACCT_BAL=" + batDtlDO.getPayAcctBal() + "");
		}
		if (!CommUtil.isZero(batDtlDO.getPayeeAcctBal())) {
			sqlUpt.append(",PAYEE_ACCT_BAL=" + batDtlDO.getPayeeAcctBal() + "");
		}
		String sqlWhere = String.format("PLAT_DATE='%s' AND BAT_NO='%s' AND SER='%s' AND PAY_ACCT='%s' ",
				batDtlDO.getPlatDate(), batDtlDO.getBatNo(), batDtlDO.getSer(), batDtlDO.getPayAcct());
		String sql = String.format("UPDATE " + TABLE_NAME + " SET %s WHERE %s ", sqlUpt, sqlWhere);

		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			return dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw new BaseException(CommUtil.ERROR_DB_OPER, e, "update");
		}
	}

	/**
	 * 统计批次成功失败情况
	 * 
	 * @param tabName
	 * @param batNo
	 * @return
	 * @throws Exception
	 */
	public List<Object> sumBatDtl(String platDate, String batNo) throws Exception {
		String logFile = PubUtil.getLogFile();

		String sql = String.format("SELECT SUM(CASE WHEN STAT='" + BatDtlDO.STAT_SUCC
				+ "' THEN 1 ELSE 0 END) SUCC_TOT_NUM, " + "SUM(CASE WHEN STAT='" + BatDtlDO.STAT_SUCC
				+ "' THEN TRAN_AMT ELSE 0.00 END) SUCC_TOT_AMT, " + "SUM(CASE WHEN STAT!='" + BatDtlDO.STAT_SUCC
				+ "' THEN 1 ELSE 0 END) FAIL_TOT_NUM, " + "SUM(CASE WHEN STAT!='" + BatDtlDO.STAT_SUCC
				+ "' THEN TRAN_AMT ELSE 0.00 END) FAIL_TOT_AMT FROM " + BatDtlDO.TABLE_NAME
				+ " WHERE PLAT_DATE='%s' AND BAT_NO='%s'", platDate, batNo);
		TrcLog.log(logFile, "sql[" + sql + "]");

		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, null);
		return mapList;
	}

}
