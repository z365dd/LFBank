package com.adtec.starring_abf.busi.mlpp.pub.buscard.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkConst;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : JrnlDao
 * 功能说明: 公交卡交易流水表
 */
public class BusCardJrnlDao {

	private static final String TABLE_NAME = "T_BUSCARD_JRNL";

	private static BusCardJrnlDao inst = null;

	public static synchronized BusCardJrnlDao getInstance() {

		if (inst == null) {
			inst = new BusCardJrnlDao();
		}
		return inst;
	}

	/**
	 * 根据平台日期和平台流水获取记录
	 * 
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public BusCardJrnlDO getJrnlDO(String platDate, String platSeq) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", platDate);
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", platSeq);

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
		BusCardJrnlDO jrnlDO = new BusCardJrnlDO((Map<String, Object>) resList.get(1));
		return jrnlDO;
	}

	/**
	 * 根据渠道日期和流水获取交易信息
	 * 
	 * @param reqDate
	 * @param reqSeq
	 * @return
	 */
	public BusCardJrnlDO getJrnlDOByChnlSeq(String reqDate, String reqSeq) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE REQ_DATE=#{WHERE_REQ_DATE,jdbcType=VARCHAR} ");// 渠道日期
		map.put("WHERE_REQ_DATE", reqDate);
		sqlWhere.append(" AND REQ_SEQ=#{WHERE_REQ_SEQ,jdbcType=VARCHAR} ");// 渠道流水
		map.put("WHERE_REQ_SEQ", reqSeq);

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
		BusCardJrnlDO jrnlDO = new BusCardJrnlDO((Map<String, Object>) resList.get(1));
		return jrnlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertJrnl(BusCardJrnlDO jrnlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(jrnlDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", jrnlDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", jrnlDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getAppId())) {// 应用标识号
			sqlField.append(" APP_ID,");
			sqlVaule.append("#{APP_ID,jdbcType=VARCHAR},");
			map.put("APP_ID", jrnlDO.getAppId());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getTranTp())) {// 01-激活02-圈存03-冲正04-退卡
			sqlField.append(" TRAN_TP,");
			sqlVaule.append("#{TRAN_TP,jdbcType=VARCHAR},");
			map.put("TRAN_TP", jrnlDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", jrnlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getReqDate())) {// 请求日期
			sqlField.append(" REQ_DATE,");
			sqlVaule.append("#{REQ_DATE,jdbcType=VARCHAR},");
			map.put("REQ_DATE", jrnlDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getReqSeq())) {// 请求流水
			sqlField.append(" REQ_SEQ,");
			sqlVaule.append("#{REQ_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_SEQ", jrnlDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getReqTime())) {// 请求时间
			sqlField.append(" REQ_TIME,");
			sqlVaule.append("#{REQ_TIME,jdbcType=VARCHAR},");
			map.put("REQ_TIME", jrnlDO.getReqTime());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getTranStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" TRAN_STAT,");
			sqlVaule.append("#{TRAN_STAT,jdbcType=VARCHAR},");
			map.put("TRAN_STAT", jrnlDO.getTranStat());
		}
		sqlField.append(" TRAN_AMT,"); // 交易金额
		sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
		map.put("TRAN_AMT", jrnlDO.getTranAmt());
		if (!StringTool.isNullOrEmpty(jrnlDO.getConfmStat())) {// 00-未确认10-已确认针对交易类型为01、02、03的交易是否收到渠道发起的确认交易。
			sqlField.append(" CONFM_STAT,");
			sqlVaule.append("#{CONFM_STAT,jdbcType=VARCHAR},");
			map.put("CONFM_STAT", jrnlDO.getConfmStat());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getPayAcct())) {// 付款账号
			sqlField.append(" PAY_ACCT,");
			sqlVaule.append("#{PAY_ACCT,jdbcType=VARCHAR},");
			map.put("PAY_ACCT", jrnlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getPayAcctName())) {// 付款账户名称
			sqlField.append(" PAY_ACCT_NAME,");
			sqlVaule.append("#{PAY_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("PAY_ACCT_NAME", jrnlDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getPayeeAcct())) {// 收款账号
			sqlField.append(" PAYEE_ACCT,");
			sqlVaule.append("#{PAYEE_ACCT,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT", jrnlDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getPayeeAcctName())) {// 收款账户名称
			sqlField.append(" PAYEE_ACCT_NAME,");
			sqlVaule.append("#{PAYEE_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT_NAME", jrnlDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getOthSys())) {// 第三方系统
			sqlField.append(" OTH_SYS,");
			sqlVaule.append("#{OTH_SYS,jdbcType=VARCHAR},");
			map.put("OTH_SYS", jrnlDO.getOthSys());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", jrnlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", jrnlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getReqHostDate())) {// 请求主机日期
			sqlField.append(" REQ_HOST_DATE,");
			sqlVaule.append("#{REQ_HOST_DATE,jdbcType=VARCHAR},");
			map.put("REQ_HOST_DATE", jrnlDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getReqHostSeq())) {// 请求主机流水
			sqlField.append(" REQ_HOST_SEQ,");
			sqlVaule.append("#{REQ_HOST_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_HOST_SEQ", jrnlDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getHostStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" HOST_STAT,");
			sqlVaule.append("#{HOST_STAT,jdbcType=VARCHAR},");
			map.put("HOST_STAT", jrnlDO.getHostStat());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getOthDate())) {// 第三方日期
			sqlField.append(" OTH_DATE,");
			sqlVaule.append("#{OTH_DATE,jdbcType=VARCHAR},");
			map.put("OTH_DATE", jrnlDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getOthSeq())) {// 第三方流水
			sqlField.append(" OTH_SEQ,");
			sqlVaule.append("#{OTH_SEQ,jdbcType=VARCHAR},");
			map.put("OTH_SEQ", jrnlDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getOthStat())) {// 第三方状态
			sqlField.append(" OTH_STAT,");
			sqlVaule.append("#{OTH_STAT,jdbcType=VARCHAR},");
			map.put("OTH_STAT", jrnlDO.getOthStat());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getOrigReqDate())) {// 原请求日期
			sqlField.append(" ORIG_REQ_DATE,");
			sqlVaule.append("#{ORIG_REQ_DATE,jdbcType=VARCHAR},");
			map.put("ORIG_REQ_DATE", jrnlDO.getOrigReqDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getOrigReqSeq())) {// 原请求流水
			sqlField.append(" ORIG_REQ_SEQ,");
			sqlVaule.append("#{ORIG_REQ_SEQ,jdbcType=VARCHAR},");
			map.put("ORIG_REQ_SEQ", jrnlDO.getOrigReqSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getConfmDate())) {// 渠道发起确认交易的日期
			sqlField.append(" CONFM_DATE,");
			sqlVaule.append("#{CONFM_DATE,jdbcType=VARCHAR},");
			map.put("CONFM_DATE", jrnlDO.getConfmDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getConfmSeq())) {// 渠道发起确认交易的流水
			sqlField.append(" CONFM_SEQ,");
			sqlVaule.append("#{CONFM_SEQ,jdbcType=VARCHAR},");
			map.put("CONFM_SEQ", jrnlDO.getConfmSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getHostDate())) {// 核心记账的日期
			sqlField.append(" HOST_DATE,");
			sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
			map.put("HOST_DATE", jrnlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getHostSeq())) {// 核心记账的流水
			sqlField.append(" HOST_SEQ,");
			sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
			map.put("HOST_SEQ", jrnlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getCertNo())) {// 证件号码
			sqlField.append(" CERT_NO,");
			sqlVaule.append("#{CERT_NO,jdbcType=VARCHAR},");
			map.put("CERT_NO", jrnlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getCertTp())) {// 证件类型
			sqlField.append(" CERT_TP,");
			sqlVaule.append("#{CERT_TP,jdbcType=VARCHAR},");
			map.put("CERT_TP", jrnlDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getPhoneNo())) {// 手机号码
			sqlField.append(" PHONE_NO,");
			sqlVaule.append("#{PHONE_NO,jdbcType=VARCHAR},");
			map.put("PHONE_NO", jrnlDO.getPhoneNo());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getBrch())) {// 机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", jrnlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getTlrNo())) {// 柜员号
			sqlField.append(" TLR_NO,");
			sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
			map.put("TLR_NO", jrnlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getTermNo())) {// 终端号
			sqlField.append(" TERM_NO,");
			sqlVaule.append("#{TERM_NO,jdbcType=VARCHAR},");
			map.put("TERM_NO", jrnlDO.getTermNo());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", jrnlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", jrnlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getChkStat())) {// 对账状态
			sqlField.append(" CHK_STAT,");
			sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
			map.put("CHK_STAT", jrnlDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getClrStat())) {// 清算状态
			sqlField.append(" CLR_STAT,");
			sqlVaule.append("#{CLR_STAT,jdbcType=VARCHAR},");
			map.put("CLR_STAT", jrnlDO.getClrStat());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getLockStat())) {// 锁定状态
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", jrnlDO.getLockStat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(jrnlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", jrnlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", jrnlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(jrnlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", jrnlDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "jrnlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, jrnlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateJrnl(BusCardJrnlDO uptJrnlDO, BusCardJrnlDO whereJrnlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereJrnlDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereJrnlDO.getPlatSeq());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptJrnlDO.getAppId())) { // 应用标识号
			sqlUpdate.append(", APP_ID=#{APP_ID,jdbcType=VARCHAR}");
			map.put("APP_ID", uptJrnlDO.getAppId());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getTranTp())) { // 01-激活02-圈存03-冲正04-退卡
			sqlUpdate.append(", TRAN_TP=#{TRAN_TP,jdbcType=VARCHAR}");
			map.put("TRAN_TP", uptJrnlDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptJrnlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getReqTime())) { // 请求时间
			sqlUpdate.append(", REQ_TIME=#{REQ_TIME,jdbcType=VARCHAR}");
			map.put("REQ_TIME", uptJrnlDO.getReqTime());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getTranStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", TRAN_STAT=#{TRAN_STAT,jdbcType=VARCHAR}");
			map.put("TRAN_STAT", uptJrnlDO.getTranStat());
		}
		if (uptJrnlDO.getTranAmt() > 0.001) {// 交易金额
			sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
			map.put("TRAN_AMT", uptJrnlDO.getTranAmt());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getConfmStat())) { // 00-未确认10-已确认针对交易类型为01、02、03的交易是否收到渠道发起的确认交易。
			sqlUpdate.append(", CONFM_STAT=#{CONFM_STAT,jdbcType=VARCHAR}");
			map.put("CONFM_STAT", uptJrnlDO.getConfmStat());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getPayAcct())) { // 付款账号
			sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
			map.put("PAY_ACCT", uptJrnlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getPayAcctName())) { // 付款账户名称
			sqlUpdate.append(", PAY_ACCT_NAME=#{PAY_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAY_ACCT_NAME", uptJrnlDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getPayeeAcct())) { // 收款账号
			sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT", uptJrnlDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getPayeeAcctName())) { // 收款账户名称
			sqlUpdate.append(", PAYEE_ACCT_NAME=#{PAYEE_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT_NAME", uptJrnlDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getOthSys())) { // 第三方系统
			sqlUpdate.append(", OTH_SYS=#{OTH_SYS,jdbcType=VARCHAR}");
			map.put("OTH_SYS", uptJrnlDO.getOthSys());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptJrnlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptJrnlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getReqHostDate())) { // 请求主机日期
			sqlUpdate.append(", REQ_HOST_DATE=#{REQ_HOST_DATE,jdbcType=VARCHAR}");
			map.put("REQ_HOST_DATE", uptJrnlDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getReqHostSeq())) { // 请求主机流水
			sqlUpdate.append(", REQ_HOST_SEQ=#{REQ_HOST_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_HOST_SEQ", uptJrnlDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getHostStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", HOST_STAT=#{HOST_STAT,jdbcType=VARCHAR}");
			map.put("HOST_STAT", uptJrnlDO.getHostStat());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getOthDate())) { // 第三方日期
			sqlUpdate.append(", OTH_DATE=#{OTH_DATE,jdbcType=VARCHAR}");
			map.put("OTH_DATE", uptJrnlDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getOthSeq())) { // 第三方流水
			sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
			map.put("OTH_SEQ", uptJrnlDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getOthStat())) { // 第三方状态
			sqlUpdate.append(", OTH_STAT=#{OTH_STAT,jdbcType=VARCHAR}");
			map.put("OTH_STAT", uptJrnlDO.getOthStat());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getOrigReqDate())) { // 原请求日期
			sqlUpdate.append(", ORIG_REQ_DATE=#{ORIG_REQ_DATE,jdbcType=VARCHAR}");
			map.put("ORIG_REQ_DATE", uptJrnlDO.getOrigReqDate());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getOrigReqSeq())) { // 原请求流水
			sqlUpdate.append(", ORIG_REQ_SEQ=#{ORIG_REQ_SEQ,jdbcType=VARCHAR}");
			map.put("ORIG_REQ_SEQ", uptJrnlDO.getOrigReqSeq());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getConfmDate())) { // 渠道发起确认交易的日期
			sqlUpdate.append(", CONFM_DATE=#{CONFM_DATE,jdbcType=VARCHAR}");
			map.put("CONFM_DATE", uptJrnlDO.getConfmDate());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getConfmSeq())) { // 渠道发起确认交易的流水
			sqlUpdate.append(", CONFM_SEQ=#{CONFM_SEQ,jdbcType=VARCHAR}");
			map.put("CONFM_SEQ", uptJrnlDO.getConfmSeq());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getHostDate())) { // 核心记账的日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptJrnlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getHostSeq())) { // 核心记账的流水
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptJrnlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getCertNo())) { // 证件号码
			sqlUpdate.append(", CERT_NO=#{CERT_NO,jdbcType=VARCHAR}");
			map.put("CERT_NO", uptJrnlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getCertTp())) { // 证件类型
			sqlUpdate.append(", CERT_TP=#{CERT_TP,jdbcType=VARCHAR}");
			map.put("CERT_TP", uptJrnlDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getPhoneNo())) { // 手机号码
			sqlUpdate.append(", PHONE_NO=#{PHONE_NO,jdbcType=VARCHAR}");
			map.put("PHONE_NO", uptJrnlDO.getPhoneNo());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getBrch())) { // 机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptJrnlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getTlrNo())) { // 柜员号
			sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
			map.put("TLR_NO", uptJrnlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getTermNo())) { // 终端号
			sqlUpdate.append(", TERM_NO=#{TERM_NO,jdbcType=VARCHAR}");
			map.put("TERM_NO", uptJrnlDO.getTermNo());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptJrnlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptJrnlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getChkStat())) { // 对账状态
			sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
			map.put("CHK_STAT", uptJrnlDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getClrStat())) { // 清算状态
			sqlUpdate.append(", CLR_STAT=#{CLR_STAT,jdbcType=VARCHAR}");
			map.put("CLR_STAT", uptJrnlDO.getClrStat());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getLockStat())) { // 锁定状态
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptJrnlDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptJrnlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptJrnlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptJrnlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptJrnlDO.getLongRmrk());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptJrnlDO.toString());
			TrcLog.info(logFile, whereJrnlDO.toString());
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
	 * list所有记录
	 * 
	 * @param whereJrnlDO
	 * @param strDate
	 * @param endDate
	 * @return
	 */
	public List<BusCardJrnlDO> listJrnlDO(BusCardJrnlDO whereJrnlDO, String strDate, String endDate) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");

		if (!StringTool.isNullOrEmpty(strDate)) {
			sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_STR_DATE", strDate);
		}
		if (!StringTool.isNullOrEmpty(endDate)) {
			sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_END_DATE", endDate);
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getAppId())) {
			sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
			map.put("WHERE_APP_ID", whereJrnlDO.getAppId());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getOthSys())) {
			sqlWhere.append(" AND OTH_SYS=#{WHERE_OTH_SYS,jdbcType=VARCHAR} ");
			map.put("WHERE_OTH_SYS", whereJrnlDO.getOthSys());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_BUSI_NO", whereJrnlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getPayAcct())) {
			sqlWhere.append(
					" AND ( PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} OR PAYEE_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ) ");
			map.put("WHERE_PAY_ACCT", whereJrnlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getTranTp())) {
			sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_TRAN_TP", whereJrnlDO.getTranTp());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getTranStat())) {
			sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
			map.put("WHERE_TRAN_STAT", whereJrnlDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getConfmStat())) {
			sqlWhere.append(" AND CONFM_STAT=#{WHERE_CONFM_STAT,jdbcType=VARCHAR} ");// 00-未确认10-已确认针对交易类型为01、02、03的交易是否收到渠道发起的确认交易。
			map.put("WHERE_CONFM_STAT", whereJrnlDO.getConfmStat());
		}
		sqlWhere.append(" ORDER BY REQ_TIME DESC ");

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereJrnlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardJrnlDO> jrnlDOList = new ArrayList<BusCardJrnlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return jrnlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			jrnlDOList.add(new BusCardJrnlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return jrnlDOList;
	}

	/**
	 * 翻页查询获取流水
	 * 
	 * @param whereJrnlDO
	 * @param pagNum
	 * @param reqRecNum
	 * @return
	 */
	public List<BusCardJrnlDO> listJrnlDOPage(BusCardJrnlDO whereJrnlDO, String strDate, String endDate, int pagNum, int reqRecNum) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");

		if (!StringTool.isNullOrEmpty(strDate)) {
			sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_STR_DATE", strDate);
		}
		if (!StringTool.isNullOrEmpty(endDate)) {
			sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_END_DATE", endDate);
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getAppId())) {
			sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
			map.put("WHERE_APP_ID", whereJrnlDO.getAppId());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getOthSys())) {
			sqlWhere.append(" AND OTH_SYS=#{WHERE_OTH_SYS,jdbcType=VARCHAR} ");
			map.put("WHERE_OTH_SYS", whereJrnlDO.getOthSys());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_BUSI_NO", whereJrnlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getPayAcct())) {
			sqlWhere.append(
					" AND ( PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} OR PAYEE_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ) ");
			map.put("WHERE_PAY_ACCT", whereJrnlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getTranTp())) {
			sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_TRAN_TP", whereJrnlDO.getTranTp());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getTranStat())) {
			sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
			map.put("WHERE_TRAN_STAT", whereJrnlDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getConfmStat())) {
			sqlWhere.append(" AND CONFM_STAT=#{WHERE_CONFM_STAT,jdbcType=VARCHAR} ");// 00-未确认10-已确认针对交易类型为01、02、03的交易是否收到渠道发起的确认交易。
			map.put("WHERE_CONFM_STAT", whereJrnlDO.getConfmStat());
		}
		sqlWhere.append(" ORDER BY REQ_TIME DESC ");

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			TrcLog.info(logFile, "reqRecNum为[" + reqRecNum + "]");
			int start = (pagNum - 1) * reqRecNum + 1;
			int end = start + reqRecNum - 1;
			resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
		} catch (Exception e) {
			TrcLog.info(logFile, whereJrnlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardJrnlDO> jrnlDOList = new ArrayList<BusCardJrnlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return jrnlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			jrnlDOList.add(new BusCardJrnlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return jrnlDOList;
	}

	/**
	 * 获取汇总信息
	 * 
	 * @param whereJrnlDO
	 * @return
	 */
	public Map<String, Object> countTotal(BusCardJrnlDO whereJrnlDO, String strDate, String endDate) {
		String logFile = PubUtil.getLogFile();
		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(strDate)) {
			sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_STR_DATE", strDate);
		}
		if (!StringTool.isNullOrEmpty(endDate)) {
			sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_END_DATE", endDate);
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getAppId())) {
			sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
			map.put("WHERE_APP_ID", whereJrnlDO.getAppId());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getOthSys())) {
			sqlWhere.append(" AND OTH_SYS=#{WHERE_OTH_SYS,jdbcType=VARCHAR} ");
			map.put("WHERE_OTH_SYS", whereJrnlDO.getOthSys());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_BUSI_NO", whereJrnlDO.getBusiNo());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getPayAcct())) {
			sqlWhere.append(
					" AND ( PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} OR PAYEE_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ) ");
			map.put("WHERE_PAY_ACCT", whereJrnlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getTranTp())) {
			sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_TRAN_TP", whereJrnlDO.getTranTp());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getTranStat())) {
			sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
			map.put("WHERE_TRAN_STAT", whereJrnlDO.getTranStat());
		}
		if (!StringTool.isNullOrEmpty(whereJrnlDO.getConfmStat())) {
			sqlWhere.append(" AND CONFM_STAT=#{WHERE_CONFM_STAT,jdbcType=VARCHAR} ");// 00-未确认10-已确认针对交易类型为01、02、03的交易是否收到渠道发起的确认交易。
			map.put("WHERE_CONFM_STAT", whereJrnlDO.getConfmStat());
		}
		List<Object> resList = null;
		String sql = String.format(
				"SELECT COUNT(*) AS TOT_NUM, SUM(TRAN_AMT) AS TOT_AMT, SUM(CASE WHEN TRAN_STAT ='01' THEN TRAN_AMT ELSE 0 END) AS SUCC_TOT_AMT ,"
						+ "SUM(CASE WHEN TRAN_STAT ='01' THEN 1 ELSE 0 END) AS SUCC_TOT_NUM ,"
						+ "SUM(CASE WHEN TRAN_STAT !='01' THEN TRAN_AMT ELSE 0 END) AS FAIL_TOT_AMT ,"
						+ "SUM(CASE WHEN TRAN_STAT !='01' THEN 1 ELSE 0 END) AS FAIL_TOT_NUM  FROM %s %s ",
				TABLE_NAME, sqlWhere.toString());
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return null;
		}
		Map<String, Object> object = (Map<String, Object>) resList.get(1);
		return object;
	}

	/**
	 * 删除记录
	 * 
	 * @param whereJrnlDO
	 * @return
	 */
	public int deleteJrnlDO(BusCardJrnlDO whereJrnlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereJrnlDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereJrnlDO.getPlatSeq());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereJrnlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardJrnlDO> jrnlDOList = new ArrayList<BusCardJrnlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/**
	 * 关联核心对账明细表获取差错流水。
	 * 
	 * @param whereJrnlDO
	 * @return
	 */
	public List<BusCardJrnlDO> listErrJrnlDO(BusCardJrnlDO whereJrnlDO) {
		String logFile = PubUtil.getLogFile();
		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getPlatDate())) {
			sqlWhere.append(" AND PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_PLAT_DATE", whereJrnlDO.getPlatDate());
		}

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_BUSI_NO", whereJrnlDO.getBusiNo());
		}
		sqlWhere.append(" AND TRAN_STAT!=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
		map.put("WHERE_TRAN_STAT", BusCardJrnlDO.STAT_SUCC);

		sqlWhere.append(" AND (REQ_HOST_DATE, REQ_HOST_SEQ) IN "
				+ "(SELECT REQ_DATE,REQ_SEQ FROM T_MLPP_HOST_DTL WHERE CHK_DATE =#{WHERE_CHK_DATE,jdbcType=VARCHAR} "
				+ " AND DATA=#{WHERE_BUSI_NO,jdbcType=VARCHAR} AND CHK_STAT =#{WHERE_CHK_STAT,jdbcType=VARCHAR} )");
		map.put("WHERE_CHK_STAT", ChkConst.CHK_STAT_MORE_ZERO);
		map.put("WHERE_CHK_DATE", whereJrnlDO.getPlatDate());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereJrnlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardJrnlDO> jrnlDOList = new ArrayList<BusCardJrnlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return jrnlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			jrnlDOList.add(new BusCardJrnlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return jrnlDOList;
	}

	/**
	 * 检查截止到当前日期是否存在未确认的流水
	 * 
	 * @param clrdate
	 * @param busiNo
	 * @return
	 */
	public boolean chkExistNotConfmJrnl(String clrdate, String busiNo) {
		String logFile = PubUtil.getLogFile();
		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		sqlWhere.append(" AND PLAT_DATE<=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
		map.put("WHERE_STR_DATE", clrdate);
		if (!StringTool.isNullOrEmpty(busiNo)) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_BUSI_NO", busiNo);
		}
		sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
		map.put("WHERE_TRAN_STAT", BusCardJrnlDO.STAT_SUCC);

		sqlWhere.append(" AND CONFM_STAT=#{CONFM_STAT,jdbcType=VARCHAR}");
		map.put("CONFM_STAT", BusCardJrnlDO.CONFM_NO);

		String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM %s %s ", TABLE_NAME, sqlWhere.toString());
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
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return true;
		}
		Map<String, Object> object = (Map<String, Object>) resList.get(1);
		int totNum = (int) object.get("TOT_NUM");
		if (totNum > 0) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 汇总统计信息
	 * 
	 * @param whereJrnlDO
	 * @return
	 */
	public List<Map<String, Object>> countGroupTotal(BusCardJrnlDO whereJrnlDO) {
		String logFile = PubUtil.getLogFile();
		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		sqlWhere.append(" AND PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");
		map.put("WHERE_PLAT_DATE", whereJrnlDO.getPlatDate());

		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_BUSI_NO", whereJrnlDO.getBusiNo());

		sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
		map.put("WHERE_TRAN_STAT", whereJrnlDO.getTranStat());

		sqlWhere.append(" AND CONFM_STAT=#{CONFM_STAT,jdbcType=VARCHAR}");
		map.put("CONFM_STAT", whereJrnlDO.getConfmStat());

		if (!StringTool.isNullOrEmpty(whereJrnlDO.getConfmDate())) {
			sqlWhere.append(" AND CONFM_DATE=#{CONFM_DATE,jdbcType=VARCHAR}");
			map.put("CONFM_DATE", whereJrnlDO.getConfmDate());
		}
		sqlWhere.append(" GROUP BY TRAN_TP ");

		List<Map<String, Object>> lists = new ArrayList<>();
		List<Object> resList = null;
		String sql = String.format("SELECT COUNT(*) AS TOT_NUM, SUM(TRAN_AMT) AS TOT_AMT, TRAN_TP  FROM %s %s ",
				TABLE_NAME, sqlWhere.toString());
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return lists;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			Map<String, Object> object = (Map<String, Object>) resList.get(iNum + 1);
			lists.add(object);
		}
		return lists;
	}

	/**
	 * 统计所有待清算的流水数据，包括plat_date等于清算日期和确认日期等于清算日期的交易。
	 * 
	 * @param whereJrnlDO
	 * @return
	 */
	public List<Map<String, Object>> countAllClrTotal(BusCardJrnlDO whereJrnlDO) {
		String logFile = PubUtil.getLogFile();
		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE 1=1 ");
		sqlWhere.append(" AND ( PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} OR CONFM_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} )");
		map.put("WHERE_PLAT_DATE", whereJrnlDO.getPlatDate());

		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_BUSI_NO", whereJrnlDO.getBusiNo());

		sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 00-预记01-成功02-失败03-超时04-已冲正
		map.put("WHERE_TRAN_STAT", BusCardJrnlDO.STAT_SUCC);

		sqlWhere.append(" AND CONFM_STAT=#{CONFM_STAT,jdbcType=VARCHAR}");
		map.put("CONFM_STAT", BusCardJrnlDO.CONFM_SUCC_YES);

		sqlWhere.append(" AND TRAN_AMT>0");

		sqlWhere.append(" GROUP BY TRAN_TP ");

		List<Map<String, Object>> lists = new ArrayList<>();
		List<Object> resList = null;
		String sql = String.format("SELECT COUNT(*) AS TOT_NUM, SUM(TRAN_AMT) AS TOT_AMT, TRAN_TP  FROM %s %s ",
				TABLE_NAME, sqlWhere.toString());
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return lists;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			Map<String, Object> object = (Map<String, Object>) resList.get(iNum + 1);
			lists.add(object);
		}
		return lists;
	}
}
