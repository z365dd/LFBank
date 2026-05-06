package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkConst;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.TmpBookDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : TmpBookDao
 * 功能说明: 登记簿临时表
 */
public class TmpBookDao {

	private static final String TABLE_NAME = "T_MLPP_TMP_BOOK";

	private static TmpBookDao inst = null;

	public static synchronized TmpBookDao getInstance() {

		if (inst == null) {
			inst = new TmpBookDao();
		}
		return inst;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertTmpBook(TmpBookDO tmpBookDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(tmpBookDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", tmpBookDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", tmpBookDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getReqDate())) {// 渠道日期
			sqlField.append(" REQ_DATE,");
			sqlVaule.append("#{REQ_DATE,jdbcType=VARCHAR},");
			map.put("REQ_DATE", tmpBookDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getReqSeq())) {// 渠道流水
			sqlField.append(" REQ_SEQ,");
			sqlVaule.append("#{REQ_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_SEQ", tmpBookDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getTranStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" TRAN_STAT,");
			sqlVaule.append("#{TRAN_STAT,jdbcType=VARCHAR},");
			map.put("TRAN_STAT", tmpBookDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getChnlNo())) {// 请求主机日期
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", tmpBookDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getReqHostDate())) {// 请求主机日期
			sqlField.append(" REQ_HOST_DATE,");
			sqlVaule.append("#{REQ_HOST_DATE,jdbcType=VARCHAR},");
			map.put("REQ_HOST_DATE", tmpBookDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getReqHostSeq())) {// 请求主机流水
			sqlField.append(" REQ_HOST_SEQ,");
			sqlVaule.append("#{REQ_HOST_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_HOST_SEQ", tmpBookDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getHostDate())) {// 核心日期
			sqlField.append(" HOST_DATE,");
			sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
			map.put("HOST_DATE", tmpBookDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getHostSeq())) {// 核心流水
			sqlField.append(" HOST_SEQ,");
			sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
			map.put("HOST_SEQ", tmpBookDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getHostStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" HOST_STAT,");
			sqlVaule.append("#{HOST_STAT,jdbcType=VARCHAR},");
			map.put("HOST_STAT", tmpBookDO.getHostStat());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getOthDate())) {// 第三方日期
			sqlField.append(" OTH_DATE,");
			sqlVaule.append("#{OTH_DATE,jdbcType=VARCHAR},");
			map.put("OTH_DATE", tmpBookDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getOthSeq())) {// 第三方流水
			sqlField.append(" OTH_SEQ,");
			sqlVaule.append("#{OTH_SEQ,jdbcType=VARCHAR},");
			map.put("OTH_SEQ", tmpBookDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getOthStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" OTH_STAT,");
			sqlVaule.append("#{OTH_STAT,jdbcType=VARCHAR},");
			map.put("OTH_STAT", tmpBookDO.getOthStat());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", tmpBookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", tmpBookDO.getBusiName());
		}
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", tmpBookDO.getFeeAmt());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", tmpBookDO.getDctAmt());
		sqlField.append(" TOT_AMT,"); // 总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", tmpBookDO.getTotAmt());
		sqlField.append(" PRCTL_AMT,"); // 实际金额
		sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
		map.put("PRCTL_AMT", tmpBookDO.getPrctlAmt());
		if (!StringTool.isNullOrEmpty(tmpBookDO.getPayAcct())) {// 付款账号
			sqlField.append(" PAY_ACCT,");
			sqlVaule.append("#{PAY_ACCT,jdbcType=VARCHAR},");
			map.put("PAY_ACCT", tmpBookDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getPayeeAcct())) {// 收款账号
			sqlField.append(" PAYEE_ACCT,");
			sqlVaule.append("#{PAYEE_ACCT,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT", tmpBookDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getPayNo())) {// 缴费号
			sqlField.append(" PAY_NO,");
			sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
			map.put("PAY_NO", tmpBookDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getChkNo())) {// 对账编号
			sqlField.append(" CHK_NO,");
			sqlVaule.append("#{CHK_NO,jdbcType=VARCHAR},");
			map.put("CHK_NO", tmpBookDO.getChkNo());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getChkStat())) {// 对账状态
			sqlField.append(" CHK_STAT,");
			sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
			map.put("CHK_STAT", tmpBookDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", tmpBookDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", tmpBookDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(tmpBookDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", tmpBookDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "tmpBookDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, tmpBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateTmpBook(TmpBookDO uptTmpBookDO, TmpBookDO whereTmpBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereTmpBookDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereTmpBookDO.getPlatSeq());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getReqDate())) { // 渠道日期
			sqlUpdate.append(", REQ_DATE=#{REQ_DATE,jdbcType=VARCHAR}");
			map.put("REQ_DATE", uptTmpBookDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getReqSeq())) { // 渠道流水
			sqlUpdate.append(", REQ_SEQ=#{REQ_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_SEQ", uptTmpBookDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getTranStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", TRAN_STAT=#{TRAN_STAT,jdbcType=VARCHAR}");
			map.put("TRAN_STAT", uptTmpBookDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getChnlNo())) {
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptTmpBookDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getReqHostDate())) { // 请求主机日期
			sqlUpdate.append(", REQ_HOST_DATE=#{REQ_HOST_DATE,jdbcType=VARCHAR}");
			map.put("REQ_HOST_DATE", uptTmpBookDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getReqHostSeq())) { // 请求主机流水
			sqlUpdate.append(", REQ_HOST_SEQ=#{REQ_HOST_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_HOST_SEQ", uptTmpBookDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getHostDate())) { // 核心日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptTmpBookDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getHostSeq())) { // 核心流水
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptTmpBookDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getHostStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", HOST_STAT=#{HOST_STAT,jdbcType=VARCHAR}");
			map.put("HOST_STAT", uptTmpBookDO.getHostStat());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getOthDate())) { // 第三方日期
			sqlUpdate.append(", OTH_DATE=#{OTH_DATE,jdbcType=VARCHAR}");
			map.put("OTH_DATE", uptTmpBookDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getOthSeq())) { // 第三方流水
			sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
			map.put("OTH_SEQ", uptTmpBookDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getOthStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", OTH_STAT=#{OTH_STAT,jdbcType=VARCHAR}");
			map.put("OTH_STAT", uptTmpBookDO.getOthStat());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptTmpBookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptTmpBookDO.getBusiName());
		}
		if (uptTmpBookDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptTmpBookDO.getFeeAmt());
		}
		if (uptTmpBookDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptTmpBookDO.getDctAmt());
		}
		if (uptTmpBookDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptTmpBookDO.getTotAmt());
		}
		if (uptTmpBookDO.getPrctlAmt() > 0.001) {// 实际金额
			sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
			map.put("PRCTL_AMT", uptTmpBookDO.getPrctlAmt());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getPayAcct())) { // 付款账号
			sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
			map.put("PAY_ACCT", uptTmpBookDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getPayeeAcct())) { // 收款账号
			sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT", uptTmpBookDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getPayNo())) { // 缴费号
			sqlUpdate.append(", PAY_NO=#{PAY_NO,jdbcType=VARCHAR}");
			map.put("PAY_NO", uptTmpBookDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getChkNo())) { // 对账编号
			sqlUpdate.append(", CHK_NO=#{CHK_NO,jdbcType=VARCHAR}");
			map.put("CHK_NO", uptTmpBookDO.getChkNo());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getChkStat())) { // 对账状态
			sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
			map.put("CHK_STAT", uptTmpBookDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptTmpBookDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptTmpBookDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptTmpBookDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptTmpBookDO.getLongRmrk());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptTmpBookDO.toString());
			TrcLog.info(logFile, whereTmpBookDO.toString());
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
	 * 清理数据
	 * 
	 * @param chkDate
	 * @return
	 */
	public int deleteTmpBookDO(ChkTaskDO chkTaskDo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLT_DATE,jdbcType=VARCHAR} ");// 对账状态
		map.put("WHERE_PLT_DATE", chkTaskDo.getChkDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 对账状态
		map.put("WHERE_BUSI_NO", chkTaskDo.getBusiNo());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		return rec;
	}

	/**
	 * 清理数据
	 *
	 * @param chkDate
	 * @return
	 */
	public int deleteTmpBookDO(ChkTaskDO chkTaskDo,String strDate,String endDate) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE>=#{WHERE_PLT_DATE,jdbcType=VARCHAR} ");// 对账状态
		map.put("WHERE_PLT_DATE", strDate);
		sqlWhere.append(" AND PLAT_DATE<=#{WHERE_PLT_DATE,jdbcType=VARCHAR} ");// 对账状态
		map.put("WHERE_PLT_DATE", endDate);
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 对账状态
		map.put("WHERE_BUSI_NO", chkTaskDo.getBusiNo());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		return rec;
	}

}
