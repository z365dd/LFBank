package com.adtec.starring_abf.busi.mlpp.pub.exp.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.exp.entity.ExpBookDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.jdbc.JDBCExecuter;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ExpBookDao
 * 功能说明: 异常任务登记表
 */
public class ExpBookDao {

	private static final String TABLE_NAME = "T_MLPP_EXP_BOOK";

	private static ExpBookDao inst = null;

	public static synchronized ExpBookDao getInstance() {

		if (inst == null) {
			inst = new ExpBookDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ExpBookDO getExpBookDO(ExpBookDO whereExpBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereExpBookDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereExpBookDO.getPlatSeq());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereExpBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		ExpBookDO expBookDO = new ExpBookDO((Map<String, Object>) resList.get(1));
		return expBookDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertExpBook(ExpBookDO expBookDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(expBookDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", expBookDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", expBookDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRegTime())) {// 登记时间
			sqlField.append(" REG_TIME,");
			sqlVaule.append("#{REG_TIME,jdbcType=VARCHAR},");
			map.put("REG_TIME", expBookDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getTabName())) {// 数据来源哪个表
			sqlField.append(" TAB_NAME,");
			sqlVaule.append("#{TAB_NAME,jdbcType=VARCHAR},");
			map.put("TAB_NAME", expBookDO.getTabName());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getTranTp())) {// 01-欠费缴费
			sqlField.append(" TRAN_TP,");
			sqlVaule.append("#{TRAN_TP,jdbcType=VARCHAR},");
			map.put("TRAN_TP", expBookDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getTranCode())) {// 交易代码
			sqlField.append(" TRAN_CODE,");
			sqlVaule.append("#{TRAN_CODE,jdbcType=VARCHAR},");
			map.put("TRAN_CODE", expBookDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getTranStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" TRAN_STAT,");
			sqlVaule.append("#{TRAN_STAT,jdbcType=VARCHAR},");
			map.put("TRAN_STAT", expBookDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getReqHostDate())) {// 请求主机日期
			sqlField.append(" REQ_HOST_DATE,");
			sqlVaule.append("#{REQ_HOST_DATE,jdbcType=VARCHAR},");
			map.put("REQ_HOST_DATE", expBookDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getReqHostSeq())) {// 请求主机流水
			sqlField.append(" REQ_HOST_SEQ,");
			sqlVaule.append("#{REQ_HOST_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_HOST_SEQ", expBookDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getHostStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" HOST_STAT,");
			sqlVaule.append("#{HOST_STAT,jdbcType=VARCHAR},");
			map.put("HOST_STAT", expBookDO.getHostStat());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getDctFlg())) {// N-无优惠Y-有优惠
			sqlField.append(" DCT_FLG,");
			sqlVaule.append("#{DCT_FLG,jdbcType=VARCHAR},");
			map.put("DCT_FLG", expBookDO.getDctFlg());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getDctDate())) {// 优惠日期
			sqlField.append(" DCT_DATE,");
			sqlVaule.append("#{DCT_DATE,jdbcType=VARCHAR},");
			map.put("DCT_DATE", expBookDO.getDctDate());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getDctSeq())) {// 优惠流水
			sqlField.append(" DCT_SEQ,");
			sqlVaule.append("#{DCT_SEQ,jdbcType=VARCHAR},");
			map.put("DCT_SEQ", expBookDO.getDctSeq());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getDctStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" DCT_STAT,");
			sqlVaule.append("#{DCT_STAT,jdbcType=VARCHAR},");
			map.put("DCT_STAT", expBookDO.getDctStat());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getOthDate())) {// 第三方日期
			sqlField.append(" OTH_DATE,");
			sqlVaule.append("#{OTH_DATE,jdbcType=VARCHAR},");
			map.put("OTH_DATE", expBookDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getOthSeq())) {// 第三方流水
			sqlField.append(" OTH_SEQ,");
			sqlVaule.append("#{OTH_SEQ,jdbcType=VARCHAR},");
			map.put("OTH_SEQ", expBookDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getOthStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" OTH_STAT,");
			sqlVaule.append("#{OTH_STAT,jdbcType=VARCHAR},");
			map.put("OTH_STAT", expBookDO.getOthStat());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getSeqTp())) {// 00-正常流水01-补录流水
			sqlField.append(" SEQ_TP,");
			sqlVaule.append("#{SEQ_TP,jdbcType=VARCHAR},");
			map.put("SEQ_TP", expBookDO.getSeqTp());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", expBookDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", expBookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", expBookDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRecvSndFlg())) {// 0-往帐1-来帐
			sqlField.append(" RECV_SND_FLG,");
			sqlVaule.append("#{RECV_SND_FLG,jdbcType=VARCHAR},");
			map.put("RECV_SND_FLG", expBookDO.getRecvSndFlg());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getCustNo())) {// 核心客户号
			sqlField.append(" CUST_NO,");
			sqlVaule.append("#{CUST_NO,jdbcType=VARCHAR},");
			map.put("CUST_NO", expBookDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getPayAcct())) {// 付款账号
			sqlField.append(" PAY_ACCT,");
			sqlVaule.append("#{PAY_ACCT,jdbcType=VARCHAR},");
			map.put("PAY_ACCT", expBookDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getPayAcctName())) {// 付款账户名称
			sqlField.append(" PAY_ACCT_NAME,");
			sqlVaule.append("#{PAY_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("PAY_ACCT_NAME", expBookDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getPayeeAcct())) {// 收款账号
			sqlField.append(" PAYEE_ACCT,");
			sqlVaule.append("#{PAYEE_ACCT,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT", expBookDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getPayeeAcctName())) {// 收款账户名称
			sqlField.append(" PAYEE_ACCT_NAME,");
			sqlVaule.append("#{PAYEE_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT_NAME", expBookDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getPayNo())) {// 缴费号
			sqlField.append(" PAY_NO,");
			sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
			map.put("PAY_NO", expBookDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRevsDate())) {// 冲正日期
			sqlField.append(" REVS_DATE,");
			sqlVaule.append("#{REVS_DATE,jdbcType=VARCHAR},");
			map.put("REVS_DATE", expBookDO.getRevsDate());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRevsSeq())) {// 冲正流水
			sqlField.append(" REVS_SEQ,");
			sqlVaule.append("#{REVS_SEQ,jdbcType=VARCHAR},");
			map.put("REVS_SEQ", expBookDO.getRevsSeq());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRevsDesc())) {// 冲正描述
			sqlField.append(" REVS_DESC,");
			sqlVaule.append("#{REVS_DESC,jdbcType=VARCHAR},");
			map.put("REVS_DESC", expBookDO.getRevsDesc());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", expBookDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", expBookDO.getRetMsg());
		}
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", expBookDO.getProcNum());
		if (!StringTool.isNullOrEmpty(expBookDO.getLockStat())) {// Y-锁定N-不锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", expBookDO.getLockStat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(expBookDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", expBookDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", expBookDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(expBookDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", expBookDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "expBookDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, expBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateExpBook(ExpBookDO uptExpBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", uptExpBookDO.getPlatDate());
		sqlWhere.append(" AND  PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", uptExpBookDO.getPlatSeq());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRegTime())) { // 登记时间
			sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
			map.put("REG_TIME", uptExpBookDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getTabName())) { // 数据来源哪个表
			sqlUpdate.append(", TAB_NAME=#{TAB_NAME,jdbcType=VARCHAR}");
			map.put("TAB_NAME", uptExpBookDO.getTabName());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getTranTp())) { // 01-欠费缴费
			sqlUpdate.append(", TRAN_TP=#{TRAN_TP,jdbcType=VARCHAR}");
			map.put("TRAN_TP", uptExpBookDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getTranCode())) { // 交易代码
			sqlUpdate.append(", TRAN_CODE=#{TRAN_CODE,jdbcType=VARCHAR}");
			map.put("TRAN_CODE", uptExpBookDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getTranStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", TRAN_STAT=#{TRAN_STAT,jdbcType=VARCHAR}");
			map.put("TRAN_STAT", uptExpBookDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getReqHostDate())) { // 请求主机日期
			sqlUpdate.append(", REQ_HOST_DATE=#{REQ_HOST_DATE,jdbcType=VARCHAR}");
			map.put("REQ_HOST_DATE", uptExpBookDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getReqHostSeq())) { // 请求主机流水
			sqlUpdate.append(", REQ_HOST_SEQ=#{REQ_HOST_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_HOST_SEQ", uptExpBookDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getHostStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", HOST_STAT=#{HOST_STAT,jdbcType=VARCHAR}");
			map.put("HOST_STAT", uptExpBookDO.getHostStat());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getDctFlg())) { // N-无优惠Y-有优惠
			sqlUpdate.append(", DCT_FLG=#{DCT_FLG,jdbcType=VARCHAR}");
			map.put("DCT_FLG", uptExpBookDO.getDctFlg());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getDctDate())) { // 优惠日期
			sqlUpdate.append(", DCT_DATE=#{DCT_DATE,jdbcType=VARCHAR}");
			map.put("DCT_DATE", uptExpBookDO.getDctDate());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getDctSeq())) { // 优惠流水
			sqlUpdate.append(", DCT_SEQ=#{DCT_SEQ,jdbcType=VARCHAR}");
			map.put("DCT_SEQ", uptExpBookDO.getDctSeq());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getDctStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", DCT_STAT=#{DCT_STAT,jdbcType=VARCHAR}");
			map.put("DCT_STAT", uptExpBookDO.getDctStat());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getOthDate())) { // 第三方日期
			sqlUpdate.append(", OTH_DATE=#{OTH_DATE,jdbcType=VARCHAR}");
			map.put("OTH_DATE", uptExpBookDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getOthSeq())) { // 第三方流水
			sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
			map.put("OTH_SEQ", uptExpBookDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getOthStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", OTH_STAT=#{OTH_STAT,jdbcType=VARCHAR}");
			map.put("OTH_STAT", uptExpBookDO.getOthStat());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getSeqTp())) { // 00-正常流水01-补录流水
			sqlUpdate.append(", SEQ_TP=#{SEQ_TP,jdbcType=VARCHAR}");
			map.put("SEQ_TP", uptExpBookDO.getSeqTp());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptExpBookDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptExpBookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptExpBookDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRecvSndFlg())) { // 0-往帐1-来帐
			sqlUpdate.append(", RECV_SND_FLG=#{RECV_SND_FLG,jdbcType=VARCHAR}");
			map.put("RECV_SND_FLG", uptExpBookDO.getRecvSndFlg());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getCustNo())) { // 核心客户号
			sqlUpdate.append(", CUST_NO=#{CUST_NO,jdbcType=VARCHAR}");
			map.put("CUST_NO", uptExpBookDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getPayAcct())) { // 付款账号
			sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
			map.put("PAY_ACCT", uptExpBookDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getPayAcctName())) { // 付款账户名称
			sqlUpdate.append(", PAY_ACCT_NAME=#{PAY_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAY_ACCT_NAME", uptExpBookDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getPayeeAcct())) { // 收款账号
			sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT", uptExpBookDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getPayeeAcctName())) { // 收款账户名称
			sqlUpdate.append(", PAYEE_ACCT_NAME=#{PAYEE_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT_NAME", uptExpBookDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getPayNo())) { // 缴费号
			sqlUpdate.append(", PAY_NO=#{PAY_NO,jdbcType=VARCHAR}");
			map.put("PAY_NO", uptExpBookDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRevsDate())) { // 冲正日期
			sqlUpdate.append(", REVS_DATE=#{REVS_DATE,jdbcType=VARCHAR}");
			map.put("REVS_DATE", uptExpBookDO.getRevsDate());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRevsSeq())) { // 冲正流水
			sqlUpdate.append(", REVS_SEQ=#{REVS_SEQ,jdbcType=VARCHAR}");
			map.put("REVS_SEQ", uptExpBookDO.getRevsSeq());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRevsDesc())) { // 冲正描述
			sqlUpdate.append(", REVS_DESC=#{REVS_DESC,jdbcType=VARCHAR}");
			map.put("REVS_DESC", uptExpBookDO.getRevsDesc());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptExpBookDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptExpBookDO.getRetMsg());
		}
		if (uptExpBookDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptExpBookDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getLockStat())) { // Y-锁定N-不锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptExpBookDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptExpBookDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptExpBookDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptExpBookDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptExpBookDO.getLongRmrk());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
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
	public List<ExpBookDO> listExpBookDO(ExpBookDO whereExpBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereExpBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ExpBookDO> expBookDOList = new ArrayList<ExpBookDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return expBookDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			expBookDOList.add(new ExpBookDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return expBookDOList;
	}

	/**
	 * 锁定异常任务进行处理
	 * 
	 * @param expBookDO
	 * @param origLockStat
	 * @param lockStat
	 * @return
	 */
	public int updateExpBookForLockStat(ExpBookDO expBookDO, String origLockStat, String lockStat) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(" AND PLAT_DATE='%s' AND PLAT_SEQ='%s' AND LOCK_STAT='%s' ",
				expBookDO.getPlatDate(), expBookDO.getPlatSeq(), origLockStat);

		String sql = String.format(
				"UPDATE %s SET " + "LOCK_STAT = '%s',PROC_NUM = %d, RET_CODE = '%s',RET_MSG='%s',LAST_UPT_TIME='%s' "
						+ " WHERE 1=1 %s  ",
				TABLE_NAME, lockStat, expBookDO.getProcNum(), expBookDO.getRetCode(), expBookDO.getRetMsg(),
				expBookDO.getLastUptTime(), sqlWhere);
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

	/**
	 * 获取待自动处理的DO列表
	 * 
	 * @param maxRecNum
	 * @param maxProcNum
	 * @return
	 */
	public List<ExpBookDO> listExpBookForDeal(int maxRecNum, int maxProcNum) {
		String logFile = PubUtil.getLogFile();
		String nowDate = DateTool.getNowDate();
		// 默认最多处理前一期到今天的异常（防止出现 23：59发生的异常无法处理的问题）
		String strDate = CommUtil.addDay(nowDate, -1);

		// 获取三方超时，核心超时，营销超时，营销成功（如果在异常表说明营销肯定需要处理)、核心成功并且交易状态为非成功
		String sql = String.format("SELECT * FROM " + TABLE_NAME
				+ " WHERE PLAT_DATE >='%s' AND PROC_NUM< %d AND ( HOST_STAT ='03' OR OTH_STAT='03' OR DCT_STAT IN('03','01') OR (HOST_STAT='01' AND TRAN_STAT!='01') )  ORDER BY REG_TIME ",
				strDate, maxProcNum);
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

		List<ExpBookDO> expDoList = new ArrayList<ExpBookDO>();
		for (int i = 0; i < rec; i++) {
			expDoList.add(new ExpBookDO(i));
		}
		return expDoList;
	}

}
