package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrRulDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ClrRulDao
 * 功能说明: 清算规则表
 */
public class ClrRulDao {

	private static final String TABLE_NAME = "T_MLPP_CLR_RUL";

	private static ClrRulDao inst = null;

	public static synchronized ClrRulDao getInstance() {

		if (inst == null) {
			inst = new ClrRulDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ClrRulDO getClrRulDO(String busiNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", busiNo);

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
		ClrRulDO clrRulDO = new ClrRulDO((Map<String, Object>) resList.get(1));
		return clrRulDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertClrRul(ClrRulDO clrRulDO) {
		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(clrRulDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", clrRulDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", clrRulDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getChkTp())) {// 1-银行为准（默认）2-三方为准
			sqlField.append(" CHK_TP,");
			sqlVaule.append("#{CHK_TP,jdbcType=VARCHAR},");
			map.put("CHK_TP", clrRulDO.getChkTp());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getClrTp())) {// 0-全部清算2-手续费渠道清算3-按渠道清算
			sqlField.append(" CLR_TP,");
			sqlVaule.append("#{CLR_TP,jdbcType=VARCHAR},");
			map.put("CLR_TP", clrRulDO.getClrTp());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getRfndTp())) {// 1-单位账户直接退费2-内部户退费3-垫款户退费4-不允许退费
			sqlField.append(" RFND_TP,");
			sqlVaule.append("#{RFND_TP,jdbcType=VARCHAR},");
			map.put("RFND_TP", clrRulDO.getRfndTp());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getNoteTp())) {// 1-对账后通知三方2-对账后不通知三方
			sqlField.append(" NOTE_TP,");
			sqlVaule.append("#{NOTE_TP,jdbcType=VARCHAR},");
			map.put("NOTE_TP", clrRulDO.getNoteTp());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getEntrAcct())) {// 单位账号
			sqlField.append(" ENTR_ACCT,");
			sqlVaule.append("#{ENTR_ACCT,jdbcType=VARCHAR},");
			map.put("ENTR_ACCT", clrRulDO.getEntrAcct());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getEntrAcctName())) {// 单位账户名称
			sqlField.append(" ENTR_ACCT_NAME,");
			sqlVaule.append("#{ENTR_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("ENTR_ACCT_NAME", clrRulDO.getEntrAcctName());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getIntrmAcct())) {// 内部户
			sqlField.append(" INTRM_ACCT,");
			sqlVaule.append("#{INTRM_ACCT,jdbcType=VARCHAR},");
			map.put("INTRM_ACCT", clrRulDO.getIntrmAcct());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getIntrmAcctName())) {// 过渡账户名称
			sqlField.append(" INTRM_ACCT_NAME,");
			sqlVaule.append("#{INTRM_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("INTRM_ACCT_NAME", clrRulDO.getIntrmAcctName());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getTempAcct())) {// 垫款户
			sqlField.append(" TEMP_ACCT,");
			sqlVaule.append("#{TEMP_ACCT,jdbcType=VARCHAR},");
			map.put("TEMP_ACCT", clrRulDO.getTempAcct());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getTempAcctName())) {// 临时的账户名称
			sqlField.append(" TEMP_ACCT_NAME,");
			sqlVaule.append("#{TEMP_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("TEMP_ACCT_NAME", clrRulDO.getTempAcctName());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getBrch())) {// 机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", clrRulDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getTlrNo())) {// 柜员号
			sqlField.append(" TLR_NO,");
			sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
			map.put("TLR_NO", clrRulDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getRegTime())) {// 登记时间
			sqlField.append(" REG_TIME,");
			sqlVaule.append("#{REG_TIME,jdbcType=VARCHAR},");
			map.put("REG_TIME", clrRulDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", clrRulDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", clrRulDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", clrRulDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", clrRulDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(clrRulDO.getDayNoteTp())) {// DAC
			sqlField.append(" DAY_NOTE_TP,");
			sqlVaule.append("#{DAY_NOTE_TP,jdbcType=VARCHAR},");
			map.put("DAY_NOTE_TP", clrRulDO.getDayNoteTp());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "clrRulDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, clrRulDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateClrRul(ClrRulDO uptClrRulDO, ClrRulDO whereClrRulDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereClrRulDO.getBusiNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptClrRulDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptClrRulDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getChkTp())) { // 1-银行为准（默认）2-三方为准
			sqlUpdate.append(", CHK_TP=#{CHK_TP,jdbcType=VARCHAR}");
			map.put("CHK_TP", uptClrRulDO.getChkTp());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getClrTp())) { // 0-全部清算2-手续费渠道清算3-按渠道清算
			sqlUpdate.append(", CLR_TP=#{CLR_TP,jdbcType=VARCHAR}");
			map.put("CLR_TP", uptClrRulDO.getClrTp());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getRfndTp())) { // 1-单位账户直接退费2-内部户退费3-垫款户退费4-不允许退费
			sqlUpdate.append(", RFND_TP=#{RFND_TP,jdbcType=VARCHAR}");
			map.put("RFND_TP", uptClrRulDO.getRfndTp());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getNoteTp())) { // 1-对账后通知三方2-对账后不通知三方
			sqlUpdate.append(", NOTE_TP=#{NOTE_TP,jdbcType=VARCHAR}");
			map.put("NOTE_TP", uptClrRulDO.getNoteTp());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getEntrAcct())) { // 单位账号
			sqlUpdate.append(", ENTR_ACCT=#{ENTR_ACCT,jdbcType=VARCHAR}");
			map.put("ENTR_ACCT", uptClrRulDO.getEntrAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getEntrAcctName())) { // 单位账户名称
			sqlUpdate.append(", ENTR_ACCT_NAME=#{ENTR_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("ENTR_ACCT_NAME", uptClrRulDO.getEntrAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getIntrmAcct())) { // 内部户
			sqlUpdate.append(", INTRM_ACCT=#{INTRM_ACCT,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT", uptClrRulDO.getIntrmAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getIntrmAcctName())) { // 过渡账户名称
			sqlUpdate.append(", INTRM_ACCT_NAME=#{INTRM_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT_NAME", uptClrRulDO.getIntrmAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getTempAcct())) { // 垫款户
			sqlUpdate.append(", TEMP_ACCT=#{TEMP_ACCT,jdbcType=VARCHAR}");
			map.put("TEMP_ACCT", uptClrRulDO.getTempAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getTempAcctName())) { // 临时的账户名称
			sqlUpdate.append(", TEMP_ACCT_NAME=#{TEMP_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("TEMP_ACCT_NAME", uptClrRulDO.getTempAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getBrch())) { // 机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptClrRulDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getTlrNo())) { // 柜员号
			sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
			map.put("TLR_NO", uptClrRulDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getRegTime())) { // 登记时间
			sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
			map.put("REG_TIME", uptClrRulDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptClrRulDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptClrRulDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptClrRulDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptClrRulDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(uptClrRulDO.getDayNoteTp())) { // DAC
			sqlUpdate.append(", DAY_NOTE_TP=#{DAY_NOTE_TP,jdbcType=VARCHAR}");
			map.put("DAY_NOTE_TP", uptClrRulDO.getDayNoteTp());
		}

		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();

		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptClrRulDO.toString());
			TrcLog.info(logFile, whereClrRulDO.toString());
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
	public List<ClrRulDO> listClrRulDO(ClrRulDO whereClrRulDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrRulDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}

		List<ClrRulDO> clrRulDOList = new ArrayList<ClrRulDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return clrRulDOList;
		}

		for (int iNum = 0; iNum < rec; iNum++) {
			clrRulDOList.add(new ClrRulDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return clrRulDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteClrRulDO(ClrRulDO whereClrRulDO) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereClrRulDO.getBusiNo());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrRulDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "删除失败");
		}
		// List<ClrRulDO> clrRulDOList = new ArrayList<ClrRulDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
