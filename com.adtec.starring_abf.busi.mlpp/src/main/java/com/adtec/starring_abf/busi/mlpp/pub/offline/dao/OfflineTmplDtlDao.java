package com.adtec.starring_abf.busi.mlpp.pub.offline.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineTmplDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineTmplDtlDao
 * 功能说明: 脱机缴费模板明细表
 */
public class OfflineTmplDtlDao {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_TMPL_DTL";

	private static OfflineTmplDtlDao inst = null;

	public static synchronized OfflineTmplDtlDao getInstance() {

		if (inst == null) {
			inst = new OfflineTmplDtlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public OfflineTmplDtlDO getOfflineTmplDtlDO(OfflineTmplDtlDO whereOfflineTmplDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineTmplDtlDO.getBusiNo());
		sqlWhere.append(" AND KEY_NO=#{WHERE_KEY_NO,jdbcType=VARCHAR} ");
		map.put("WHERE_KEY_NO", whereOfflineTmplDtlDO.getKeyNo());
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineTmplDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		OfflineTmplDtlDO offlineTmplDtlDO = new OfflineTmplDtlDO((Map<String, Object>) resList.get(1));
		return offlineTmplDtlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertOfflineTmplDtl(OfflineTmplDtlDO offlineTmplDtlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", offlineTmplDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", offlineTmplDtlDO.getBusiName());
		}
		sqlField.append(" SER,"); // 序号
		sqlVaule.append("#{SER,jdbcType=LONG},");
		map.put("SER", offlineTmplDtlDO.getSer());
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getKeyNo())) {// 代缴学费：NAMEPHONE_NOTOT_AMTCERT_NOSTU_CLASSSTU_IDMAJOROWE_MONTH
			sqlField.append(" KEY_NO,");
			sqlVaule.append("#{KEY_NO,jdbcType=VARCHAR},");
			map.put("KEY_NO", offlineTmplDtlDO.getKeyNo());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getKeyDesc())) {// 名称手机号码总金额证件号码班级学号专业账单周期
			sqlField.append(" KEY_DESC,");
			sqlVaule.append("#{KEY_DESC,jdbcType=VARCHAR},");
			map.put("KEY_DESC", offlineTmplDtlDO.getKeyDesc());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getDefaVal())) {// 数据样例
			sqlField.append(" DEFA_VAL,");
			sqlVaule.append("#{DEFA_VAL,jdbcType=VARCHAR},");
			map.put("DEFA_VAL", offlineTmplDtlDO.getDefaVal());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", offlineTmplDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", offlineTmplDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", offlineTmplDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getExcelStat())) {// excel模板是否启用
			sqlField.append(" EXCEL_STAT,");
			sqlVaule.append("#{EXCEL_STAT,jdbcType=VARCHAR},");
			map.put("EXCEL_STAT", offlineTmplDtlDO.getExcelStat());
		}
		if (!StringTool.isNullOrEmpty(offlineTmplDtlDO.getQueryStat())) {// 查询模板是否启用
			sqlField.append(" QUERY_STAT,");
			sqlVaule.append("#{QUERY_STAT,jdbcType=VARCHAR},");
			map.put("QUERY_STAT", offlineTmplDtlDO.getQueryStat());
		}
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, offlineTmplDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateOfflineTmplDtl(OfflineTmplDtlDO uptOfflineTmplDtlDO, OfflineTmplDtlDO whereOfflineTmplDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineTmplDtlDO.getBusiNo());
		sqlWhere.append(" AND KEY_NO=#{WHERE_KEY_NO,jdbcType=VARCHAR} ");// 代缴学费：NAMEPHONE_NOTOT_AMTCERT_NOSTU_CLASSSTU_IDMAJOROWE_MONTH
		map.put("WHERE_KEY_NO", whereOfflineTmplDtlDO.getKeyNo());

		if (uptOfflineTmplDtlDO.getSer() > 0) {// 序号
			sqlUpdate.append(", SER=#{SER,jdbcType=LONG}");
			map.put("SER", uptOfflineTmplDtlDO.getSer());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineTmplDtlDO.getKeyNo())) { // 代缴学费：NAMEPHONE_NOTOT_AMTCERT_NOSTU_CLASSSTU_IDMAJOROWE_MONTH
			sqlUpdate.append(", KEY_NO=#{KEY_NO,jdbcType=VARCHAR}");
			map.put("KEY_NO", uptOfflineTmplDtlDO.getKeyNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineTmplDtlDO.getKeyDesc())) { // 名称手机号码总金额证件号码班级学号专业账单周期
			sqlUpdate.append(", KEY_DESC=#{KEY_DESC,jdbcType=VARCHAR}");
			map.put("KEY_DESC", uptOfflineTmplDtlDO.getKeyDesc());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineTmplDtlDO.getDefaVal())) { // 数据样例
			sqlUpdate.append(", DEFA_VAL=#{DEFA_VAL,jdbcType=VARCHAR}");
			map.put("DEFA_VAL", uptOfflineTmplDtlDO.getDefaVal());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineTmplDtlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptOfflineTmplDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineTmplDtlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptOfflineTmplDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineTmplDtlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptOfflineTmplDtlDO.getLongRmrk());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptOfflineTmplDtlDO.toString());
			TrcLog.info(logFile, whereOfflineTmplDtlDO.toString());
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
	public List<OfflineTmplDtlDO> listOfflineTmplDtlDO(String busiNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", busiNo);

		sqlWhere.append(" AND EXCEL_STAT=#{WHERE_EXCEL_STAT,jdbcType=VARCHAR} ");
		map.put("WHERE_EXCEL_STAT", "Y");

		sqlWhere.append(" ORDER BY SER ASC");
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
		List<OfflineTmplDtlDO> offlineTmplDtlDOList = new ArrayList<OfflineTmplDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineTmplDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineTmplDtlDOList.add(new OfflineTmplDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineTmplDtlDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteOfflineTmplDtlDO(OfflineTmplDtlDO whereOfflineTmplDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineTmplDtlDO.getBusiNo());
		sqlWhere.append(" AND KEY_NO=#{WHERE_KEY_NO,jdbcType=VARCHAR} ");// 代缴学费：NAMEPHONE_NOTOT_AMTCERT_NOSTU_CLASSSTU_IDMAJOROWE_MONTH
		map.put("WHERE_KEY_NO", whereOfflineTmplDtlDO.getKeyNo());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineTmplDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineTmplDtlDO> offlineTmplDtlDOList = new ArrayList<OfflineTmplDtlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
