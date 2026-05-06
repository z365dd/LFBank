package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.DctBookDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : DctBookDao
 * 功能说明: 优惠信息登记簿
 */
public class DctBookDao {

	private static final String TABLE_NAME = "T_MLPP_DCT_BOOK";

	private static DctBookDao inst = null;

	public static synchronized DctBookDao getInstance() {

		if (inst == null) {
			inst = new DctBookDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public DctBookDO getDctBookDO(DctBookDO whereDctBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereDctBookDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereDctBookDO.getPlatSeq());
		sqlWhere.append(" AND SER=#{WHERE_SER,jdbcType=LONG} ");// 序号
		map.put("WHERE_SER", whereDctBookDO.getSer());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereDctBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		DctBookDO dctBookDO = new DctBookDO((Map<String, Object>) resList.get(1));
		return dctBookDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertDctBook(DctBookDO dctBookDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(dctBookDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", dctBookDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", dctBookDO.getPlatSeq());
		}
		sqlField.append(" SER,"); // 序号
		sqlVaule.append("#{SER,jdbcType=LONG},");
		map.put("SER", dctBookDO.getSer());
		if (!StringTool.isNullOrEmpty(dctBookDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", dctBookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", dctBookDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctStat())) {//
			sqlField.append(" DCT_STAT,");
			sqlVaule.append("#{DCT_STAT,jdbcType=VARCHAR},");
			map.put("DCT_STAT", dctBookDO.getDctStat());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getOrdNo())) {// 优惠编号
			sqlField.append(" ORD_NO,");
			sqlVaule.append("#{ORD_NO,jdbcType=VARCHAR},");
			map.put("ORD_NO", dctBookDO.getOrdNo());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctId())) {// 优惠编号
			sqlField.append(" DCT_ID,");
			sqlVaule.append("#{DCT_ID,jdbcType=VARCHAR},");
			map.put("DCT_ID", dctBookDO.getDctId());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctName())) {// 优惠名称
			sqlField.append(" DCT_NAME,");
			sqlVaule.append("#{DCT_NAME,jdbcType=VARCHAR},");
			map.put("DCT_NAME", dctBookDO.getDctName());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctTp())) {// 优惠类型
			sqlField.append(" DCT_TP,");
			sqlVaule.append("#{DCT_TP,jdbcType=VARCHAR},");
			map.put("DCT_TP", dctBookDO.getDctTp());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctSubTp())) {// 优惠子类型
			sqlField.append(" DCT_SUB_TP,");
			sqlVaule.append("#{DCT_SUB_TP,jdbcType=VARCHAR},");
			map.put("DCT_SUB_TP", dctBookDO.getDctSubTp());
		}
		sqlField.append(" DCT_QTA,"); // 优惠额度
		sqlVaule.append("#{DCT_QTA,jdbcType=DOUBLE},");
		map.put("DCT_QTA", dctBookDO.getDctQta());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", dctBookDO.getDctAmt());
		sqlField.append(" DCT_BANK_AMT,"); // 本行承担金额
		sqlVaule.append("#{DCT_BANK_AMT,jdbcType=DOUBLE},");
		map.put("DCT_BANK_AMT", dctBookDO.getDctBankAmt());
		sqlField.append(" DCT_MERT_AMT,"); // 商户补贴金额
		sqlVaule.append("#{DCT_MERT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_MERT_AMT", dctBookDO.getDctMertAmt());
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctFeeTp())) {// 手续费优惠方式
			sqlField.append(" DCT_FEE_TP,");
			sqlVaule.append("#{DCT_FEE_TP,jdbcType=VARCHAR},");
			map.put("DCT_FEE_TP", dctBookDO.getDctFeeTp());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctBankPart())) {// 本行占本分比
			sqlField.append(" DCT_BANK_PART,");
			sqlVaule.append("#{DCT_BANK_PART,jdbcType=VARCHAR},");
			map.put("DCT_BANK_PART", dctBookDO.getDctBankPart());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctMertPart())) {// 商户占半分比
			sqlField.append(" DCT_MERT_PART,");
			sqlVaule.append("#{DCT_MERT_PART,jdbcType=VARCHAR},");
			map.put("DCT_MERT_PART", dctBookDO.getDctMertPart());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctDesc())) {// 优惠描述
			sqlField.append(" DCT_DESC,");
			sqlVaule.append("#{DCT_DESC,jdbcType=VARCHAR},");
			map.put("DCT_DESC", dctBookDO.getDctDesc());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctBankAcct())) {// 机构承担核销账号
			sqlField.append(" DCT_BANK_ACCT,");
			sqlVaule.append("#{DCT_BANK_ACCT,jdbcType=VARCHAR},");
			map.put("DCT_BANK_ACCT", dctBookDO.getDctBankAcct());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctBankBrch())) {// 银行承担机构号
			sqlField.append(" DCT_BANK_BRCH,");
			sqlVaule.append("#{DCT_BANK_BRCH,jdbcType=VARCHAR},");
			map.put("DCT_BANK_BRCH", dctBookDO.getDctBankBrch());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctMertAcct())) {// 商户内部账号
			sqlField.append(" DCT_MERT_ACCT,");
			sqlVaule.append("#{DCT_MERT_ACCT,jdbcType=VARCHAR},");
			map.put("DCT_MERT_ACCT", dctBookDO.getDctMertAcct());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctBankAcctName())) {// 银行内部账号名称
			sqlField.append(" DCT_BANK_ACCT_NAME,");
			sqlVaule.append("#{DCT_BANK_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("DCT_BANK_ACCT_NAME", dctBookDO.getDctBankAcctName());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctMertBrch())) {// 商户开户机构
			sqlField.append(" DCT_MERT_BRCH,");
			sqlVaule.append("#{DCT_MERT_BRCH,jdbcType=VARCHAR},");
			map.put("DCT_MERT_BRCH", dctBookDO.getDctMertBrch());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctMertBrchName())) {// 商户开户机构名称
			sqlField.append(" DCT_MERT_BRCH_NAME,");
			sqlVaule.append("#{DCT_MERT_BRCH_NAME,jdbcType=VARCHAR},");
			map.put("DCT_MERT_BRCH_NAME", dctBookDO.getDctMertBrchName());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDctShareTp())) {// 分摊方式
			sqlField.append(" DCT_SHARE_TP,");
			sqlVaule.append("#{DCT_SHARE_TP,jdbcType=VARCHAR},");
			map.put("DCT_SHARE_TP", dctBookDO.getDctShareTp());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getChkStat())) {// 00-未对账01-已对账初始状态为00
			sqlField.append(" CHK_STAT,");
			sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
			map.put("CHK_STAT", dctBookDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getErrTp())) {// 00-正常01-差错初始状态为00
			sqlField.append(" ERR_TP,");
			sqlVaule.append("#{ERR_TP,jdbcType=VARCHAR},");
			map.put("ERR_TP", dctBookDO.getErrTp());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getLockStat())) {// Y-锁定N-不锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", dctBookDO.getLockStat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(dctBookDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", dctBookDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", dctBookDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", dctBookDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(dctBookDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", dctBookDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "dctBookDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, dctBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateDctBook(DctBookDO uptDctBookDO, DctBookDO whereDctBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereDctBookDO.getPlatDate());
		sqlWhere.append(" AND  PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", whereDctBookDO.getPlatSeq());
		sqlWhere.append(" AND  SER=#{WHERE_SER,jdbcType=LONG} ");// 序号
		map.put("WHERE_SER", whereDctBookDO.getSer());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptDctBookDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptDctBookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptDctBookDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctStat())) { // 业务名称
			sqlUpdate.append(", DCT_STAT=#{DCT_STAT,jdbcType=VARCHAR}");
			map.put("DCT_STAT", uptDctBookDO.getDctStat());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctId())) { // 优惠编号
			sqlUpdate.append(", DCT_ID=#{DCT_ID,jdbcType=VARCHAR}");
			map.put("DCT_ID", uptDctBookDO.getDctId());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getOrdNo())) { // 优惠编号
			sqlUpdate.append(", ORD_NO=#{ORD_NO,jdbcType=VARCHAR}");
			map.put("ORD_NO", uptDctBookDO.getOrdNo());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctName())) { // 优惠名称
			sqlUpdate.append(", DCT_NAME=#{DCT_NAME,jdbcType=VARCHAR}");
			map.put("DCT_NAME", uptDctBookDO.getDctName());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctTp())) { // 优惠类型
			sqlUpdate.append(", DCT_TP=#{DCT_TP,jdbcType=VARCHAR}");
			map.put("DCT_TP", uptDctBookDO.getDctTp());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctSubTp())) { // 优惠子类型
			sqlUpdate.append(", DCT_SUB_TP=#{DCT_SUB_TP,jdbcType=VARCHAR}");
			map.put("DCT_SUB_TP", uptDctBookDO.getDctSubTp());
		}
		if (uptDctBookDO.getDctQta() > 0.001) {// 优惠额度
			sqlUpdate.append(", DCT_QTA=#{DCT_QTA,jdbcType=DOUBLE}");
			map.put("DCT_QTA", uptDctBookDO.getDctQta());
		}
		if (uptDctBookDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptDctBookDO.getDctAmt());
		}
		if (uptDctBookDO.getDctBankAmt() > 0.001) {// 本行承担金额
			sqlUpdate.append(", DCT_BANK_AMT=#{DCT_BANK_AMT,jdbcType=DOUBLE}");
			map.put("DCT_BANK_AMT", uptDctBookDO.getDctBankAmt());
		}
		if (uptDctBookDO.getDctMertAmt() > 0.001) {// 商户补贴金额
			sqlUpdate.append(", DCT_MERT_AMT=#{DCT_MERT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_MERT_AMT", uptDctBookDO.getDctMertAmt());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctFeeTp())) { // 手续费优惠方式
			sqlUpdate.append(", DCT_FEE_TP=#{DCT_FEE_TP,jdbcType=VARCHAR}");
			map.put("DCT_FEE_TP", uptDctBookDO.getDctFeeTp());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctBankPart())) { // 本行占本分比
			sqlUpdate.append(", DCT_BANK_PART=#{DCT_BANK_PART,jdbcType=VARCHAR}");
			map.put("DCT_BANK_PART", uptDctBookDO.getDctBankPart());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctMertPart())) { // 商户占半分比
			sqlUpdate.append(", DCT_MERT_PART=#{DCT_MERT_PART,jdbcType=VARCHAR}");
			map.put("DCT_MERT_PART", uptDctBookDO.getDctMertPart());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctDesc())) { // 优惠描述
			sqlUpdate.append(", DCT_DESC=#{DCT_DESC,jdbcType=VARCHAR}");
			map.put("DCT_DESC", uptDctBookDO.getDctDesc());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctBankAcct())) { // 机构承担核销账号
			sqlUpdate.append(", DCT_BANK_ACCT=#{DCT_BANK_ACCT,jdbcType=VARCHAR}");
			map.put("DCT_BANK_ACCT", uptDctBookDO.getDctBankAcct());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctBankBrch())) { // 银行承担机构号
			sqlUpdate.append(", DCT_BANK_BRCH=#{DCT_BANK_BRCH,jdbcType=VARCHAR}");
			map.put("DCT_BANK_BRCH", uptDctBookDO.getDctBankBrch());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctMertAcct())) { // 商户内部账号
			sqlUpdate.append(", DCT_MERT_ACCT=#{DCT_MERT_ACCT,jdbcType=VARCHAR}");
			map.put("DCT_MERT_ACCT", uptDctBookDO.getDctMertAcct());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctBankAcctName())) { // 银行内部账号名称
			sqlUpdate.append(", DCT_BANK_ACCT_NAME=#{DCT_BANK_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("DCT_BANK_ACCT_NAME", uptDctBookDO.getDctBankAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctMertBrch())) { // 商户开户机构
			sqlUpdate.append(", DCT_MERT_BRCH=#{DCT_MERT_BRCH,jdbcType=VARCHAR}");
			map.put("DCT_MERT_BRCH", uptDctBookDO.getDctMertBrch());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctMertBrchName())) { // 商户开户机构名称
			sqlUpdate.append(", DCT_MERT_BRCH_NAME=#{DCT_MERT_BRCH_NAME,jdbcType=VARCHAR}");
			map.put("DCT_MERT_BRCH_NAME", uptDctBookDO.getDctMertBrchName());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDctShareTp())) { // 分摊方式
			sqlUpdate.append(", DCT_SHARE_TP=#{DCT_SHARE_TP,jdbcType=VARCHAR}");
			map.put("DCT_SHARE_TP", uptDctBookDO.getDctShareTp());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getChkStat())) { // 00-未对账01-已对账初始状态为00
			sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
			map.put("CHK_STAT", uptDctBookDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getErrTp())) { // 00-正常01-差错初始状态为00
			sqlUpdate.append(", ERR_TP=#{ERR_TP,jdbcType=VARCHAR}");
			map.put("ERR_TP", uptDctBookDO.getErrTp());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getLockStat())) { // Y-锁定N-不锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptDctBookDO.getLockStat());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptDctBookDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptDctBookDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptDctBookDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptDctBookDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptDctBookDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptDctBookDO.toString());
			TrcLog.info(logFile, whereDctBookDO.toString());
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
	public List<DctBookDO> listDctBookDO(DctBookDO whereDctBookDO) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_PLAT_DATE", whereDctBookDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_PLAT_SEQ", whereDctBookDO.getPlatSeq());
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereDctBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<DctBookDO> dctBookDOList = new ArrayList<DctBookDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return dctBookDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			dctBookDOList.add(new DctBookDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return dctBookDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteDctBookDO(DctBookDO whereDctBookDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_PLAT_DATE", whereDctBookDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_PLAT_SEQ", whereDctBookDO.getPlatSeq());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereDctBookDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<DctBookDO> dctBookDOList = new ArrayList<DctBookDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	public int updateDctStat(String platDate, String platSeq, String dctStat) {
		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuilder sqlWhere = new StringBuilder();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", platDate);
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
		map.put("WHERE_PLAT_SEQ", platSeq);
		String sqlUpdate = " SET DCT_STAT='" + dctStat + "' ";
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

}
