package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.MarketingDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : MarketingDao
 * 功能说明: 营销活动信息表
 */
public class MarketingDao {

	private static final String TABLE_NAME = "T_GPM_MARKETING";

	private static MarketingDao inst = null;

	public static synchronized MarketingDao getInstance() {

		if (inst == null) {
			inst = new MarketingDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public MarketingDO getMarketingDO(MarketingDO whereMarketingDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE  1=1 ");
		if (!StringTool.isNullOrEmpty(whereMarketingDO.getId())) {
			sqlWhere.append(" AND  ID=#{WHERE_ID,jdbcType=VARCHAR} ");// ID
			map.put("WHERE_ID", whereMarketingDO.getId());
		}
		if (!StringTool.isNullOrEmpty(whereMarketingDO.getRuleNo())) {
			sqlWhere.append(" AND  RULE_NO=#{WHERE_RULE_NO,jdbcType=VARCHAR} ");// ID
			map.put("WHERE_RULE_NO", whereMarketingDO.getRuleNo());
		}
		

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereMarketingDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		MarketingDO marketingDO = new MarketingDO((Map<String, Object>) resList.get(1));
		return marketingDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertMarketing(MarketingDO marketingDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(marketingDO.getId())) {// ID
			sqlField.append(" ID,");
			sqlVaule.append("#{ID,jdbcType=VARCHAR},");
			map.put("ID", marketingDO.getId());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getRuleNo())) {// 规则编号
			sqlField.append(" RULE_NO,");
			sqlVaule.append("#{RULE_NO,jdbcType=VARCHAR},");
			map.put("RULE_NO", marketingDO.getRuleNo());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getRuleName())) {// 规则名称
			sqlField.append(" RULE_NAME,");
			sqlVaule.append("#{RULE_NAME,jdbcType=VARCHAR},");
			map.put("RULE_NAME", marketingDO.getRuleName());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getRuleTp())) {// 01-满减，02-折扣，03-红包
			sqlField.append(" RULE_TP,");
			sqlVaule.append("#{RULE_TP,jdbcType=VARCHAR},");
			map.put("RULE_TP", marketingDO.getRuleTp());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getRuleTpName())) {// 规则类型名称
			sqlField.append(" RULE_TP_NAME,");
			sqlVaule.append("#{RULE_TP_NAME,jdbcType=VARCHAR},");
			map.put("RULE_TP_NAME", marketingDO.getRuleTpName());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", marketingDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", marketingDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", marketingDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getStrTime())) {// 开始时间
			sqlField.append(" STR_TIME,");
			sqlVaule.append("#{STR_TIME,jdbcType=VARCHAR},");
			map.put("STR_TIME", marketingDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getEndTime())) {// 结束时间
			sqlField.append(" END_TIME,");
			sqlVaule.append("#{END_TIME,jdbcType=VARCHAR},");
			map.put("END_TIME", marketingDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getAcct())) {// 账号
			sqlField.append(" ACCT,");
			sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
			map.put("ACCT", marketingDO.getAcct());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getAcctName())) {// 账户名称
			sqlField.append(" ACCT_NAME,");
			sqlVaule.append("#{ACCT_NAME,jdbcType=VARCHAR},");
			map.put("ACCT_NAME", marketingDO.getAcctName());
		}
		sqlField.append(" DCT_TOT_AMT,"); // 活动总金额
		sqlVaule.append("#{DCT_TOT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_TOT_AMT", marketingDO.getDctTotAmt());
		if (!StringTool.isNullOrEmpty(marketingDO.getSpclFeeTp())) {// 费用分摊类型01-渠道，02-商户，03-渠道+商户
			sqlField.append(" SPCL_FEE_TP,");
			sqlVaule.append("#{SPCL_FEE_TP,jdbcType=VARCHAR},");
			map.put("SPCL_FEE_TP", marketingDO.getSpclFeeTp());
		}
		sqlField.append(" PAY_AMT,"); // 满减金额01-满减时满足的金额
		sqlVaule.append("#{PAY_AMT,jdbcType=DOUBLE},");
		map.put("PAY_AMT", marketingDO.getPayAmt());
		sqlField.append(" DCT_AMT,"); // 03-红包，01-满减时的满减金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", marketingDO.getDctAmt());
		sqlField.append(" DCT_RT,"); // 02-折扣时用
		sqlVaule.append("#{DCT_RT,jdbcType=DOUBLE},");
		map.put("DCT_RT", marketingDO.getDctRt());
		if (!StringTool.isNullOrEmpty(marketingDO.getStat())) {// 00-有效01-无效
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", marketingDO.getStat());
		}
		sqlField.append(" END_AMT,"); // 已消耗的活动总金额
		sqlVaule.append("#{END_AMT,jdbcType=DOUBLE},");
		map.put("END_AMT", marketingDO.getEndAmt());
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(marketingDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", marketingDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", marketingDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", marketingDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(marketingDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", marketingDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "marketingDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, marketingDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateMarketing(MarketingDO uptMarketingDO, MarketingDO whereMarketingDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  RULE_NO=#{WHERE_RULE_NO,jdbcType=VARCHAR} ");// ID
		map.put("WHERE_RULE_NO", whereMarketingDO.getRuleNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptMarketingDO.getRuleName())) { // 规则名称
			sqlUpdate.append(", RULE_NAME=#{RULE_NAME,jdbcType=VARCHAR}");
			map.put("RULE_NAME", uptMarketingDO.getRuleName());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getRuleTp())) { // 01-满减，02-折扣，03-红包
			sqlUpdate.append(", RULE_TP=#{RULE_TP,jdbcType=VARCHAR}");
			map.put("RULE_TP", uptMarketingDO.getRuleTp());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getRuleTpName())) { // 规则类型名称
			sqlUpdate.append(", RULE_TP_NAME=#{RULE_TP_NAME,jdbcType=VARCHAR}");
			map.put("RULE_TP_NAME", uptMarketingDO.getRuleTpName());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptMarketingDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptMarketingDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptMarketingDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getStrTime())) { // 开始时间
			sqlUpdate.append(", STR_TIME=#{STR_TIME,jdbcType=VARCHAR}");
			map.put("STR_TIME", uptMarketingDO.getStrTime());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getEndTime())) { // 结束时间
			sqlUpdate.append(", END_TIME=#{END_TIME,jdbcType=VARCHAR}");
			map.put("END_TIME", uptMarketingDO.getEndTime());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getAcct())) { // 账号
			sqlUpdate.append(", ACCT=#{ACCT,jdbcType=VARCHAR}");
			map.put("ACCT", uptMarketingDO.getAcct());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getAcctName())) { // 账户名称
			sqlUpdate.append(", ACCT_NAME=#{ACCT_NAME,jdbcType=VARCHAR}");
			map.put("ACCT_NAME", uptMarketingDO.getAcctName());
		}
		if (uptMarketingDO.getDctTotAmt() > 0.001) {// 活动总金额
			sqlUpdate.append(", DCT_TOT_AMT=#{DCT_TOT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_TOT_AMT", uptMarketingDO.getDctTotAmt());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getSpclFeeTp())) { // 费用分摊类型01-渠道，02-商户，03-渠道+商户
			sqlUpdate.append(", SPCL_FEE_TP=#{SPCL_FEE_TP,jdbcType=VARCHAR}");
			map.put("SPCL_FEE_TP", uptMarketingDO.getSpclFeeTp());
		}
		if (uptMarketingDO.getPayAmt() > 0.001) {// 满减金额01-满减时满足的金额
			sqlUpdate.append(", PAY_AMT=#{PAY_AMT,jdbcType=DOUBLE}");
			map.put("PAY_AMT", uptMarketingDO.getPayAmt());
		}
		if (uptMarketingDO.getDctAmt() > 0.001) {// 03-红包，01-满减时的满减金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptMarketingDO.getDctAmt());
		}
		if (uptMarketingDO.getDctRt() > 0.001) {// 02-折扣时用
			sqlUpdate.append(", DCT_RT=#{DCT_RT,jdbcType=DOUBLE}");
			map.put("DCT_RT", uptMarketingDO.getDctRt());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getStat())) { // 00-有效01-无效
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptMarketingDO.getStat());
		}
		if (uptMarketingDO.getEndAmt() > 0.001) {// 已消耗的活动总金额
			sqlUpdate.append(", END_AMT=#{END_AMT,jdbcType=DOUBLE}");
			map.put("END_AMT", uptMarketingDO.getEndAmt());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptMarketingDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptMarketingDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptMarketingDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptMarketingDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptMarketingDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptMarketingDO.toString());
			TrcLog.info(logFile, whereMarketingDO.toString());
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
	public List<MarketingDO> listMarketingDO(MarketingDO whereMarketingDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereMarketingDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<MarketingDO> marketingDOList = new ArrayList<MarketingDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return marketingDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			marketingDOList.add(new MarketingDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return marketingDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteMarketingDO(MarketingDO whereMarketingDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereMarketingDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<MarketingDO> marketingDOList = new ArrayList<MarketingDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
