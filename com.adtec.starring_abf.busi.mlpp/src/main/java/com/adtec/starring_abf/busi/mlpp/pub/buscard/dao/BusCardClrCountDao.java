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
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardClrCountDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ClrCountDao
 * 功能说明: 公交卡汇总清算统计表
 */
public class BusCardClrCountDao {

	private static final String TABLE_NAME = "T_BUSCARD_CLR_COUNT";

	private static BusCardClrCountDao inst = null;

	public static synchronized BusCardClrCountDao getInstance() {

		if (inst == null) {
			inst = new BusCardClrCountDao();
		}
		return inst;
	}

	public BusCardClrCountDO getBusCardClrCountDO(BusCardClrCountDO whereBusCardClrCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereBusCardClrCountDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBusCardClrCountDO.getBusiNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBusCardClrCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		BusCardClrCountDO BusCardClrCountDO = new BusCardClrCountDO((Map<String, Object>) resList.get(1));
		return BusCardClrCountDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertClrCount(BusCardClrCountDO BusCardClrCountDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuilder sqlField = new StringBuilder();// 表字段
		StringBuilder sqlVaule = new StringBuilder();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(BusCardClrCountDO.getClrDate())) {// 清算日期
			sqlField.append(" CLR_DATE,");
			sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
			map.put("CLR_DATE", BusCardClrCountDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(BusCardClrCountDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", BusCardClrCountDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(BusCardClrCountDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", BusCardClrCountDO.getBusiName());
		}
		sqlField.append(" TOT_NUM,"); // 总数量
		sqlVaule.append("#{TOT_NUM,jdbcType=LONG},");
		map.put("TOT_NUM", BusCardClrCountDO.getTotNum());
		sqlField.append(" TOT_AMT,"); // 总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", BusCardClrCountDO.getTotAmt());
		sqlField.append(" FEE_TOT_AMT,"); // 激活手续费总金额
		sqlVaule.append("#{FEE_TOT_AMT,jdbcType=DOUBLE},");
		map.put("FEE_TOT_AMT", BusCardClrCountDO.getFeeTotAmt());
		sqlField.append(" FEE_TOT_NUM,"); // 激活手续费总笔数
		sqlVaule.append("#{FEE_TOT_NUM,jdbcType=LONG},");
		map.put("FEE_TOT_NUM", BusCardClrCountDO.getFeeTotNum());
		sqlField.append(" CRFLD_TOT_AMT,"); // 圈存总金额
		sqlVaule.append("#{CRFLD_TOT_AMT,jdbcType=DOUBLE},");
		map.put("CRFLD_TOT_AMT", BusCardClrCountDO.getCrfldTotAmt());
		sqlField.append(" CRFLD_TOT_NUM,"); // 圈存总笔数
		sqlVaule.append("#{CRFLD_TOT_NUM,jdbcType=LONG},");
		map.put("CRFLD_TOT_NUM", BusCardClrCountDO.getCrfldTotNum());
		sqlField.append(" RFND_TOT_AMT,"); // 退款总金额
		sqlVaule.append("#{RFND_TOT_AMT,jdbcType=DOUBLE},");
		map.put("RFND_TOT_AMT", BusCardClrCountDO.getRfndTotAmt());
		sqlField.append(" RFND_TOT_NUM,"); // 退款总笔数
		sqlVaule.append("#{RFND_TOT_NUM,jdbcType=LONG},");
		map.put("RFND_TOT_NUM", BusCardClrCountDO.getRfndTotNum());
		sqlField.append(" NETG_AMT,"); // 轧差金额
		sqlVaule.append("#{NETG_AMT,jdbcType=DOUBLE},");
		map.put("NETG_AMT", BusCardClrCountDO.getNetgAmt());
		sqlField.append(" CLR_AMT,"); // 清算金额
		sqlVaule.append("#{CLR_AMT,jdbcType=DOUBLE},");
		map.put("CLR_AMT", BusCardClrCountDO.getClrAmt());
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(BusCardClrCountDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", BusCardClrCountDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(BusCardClrCountDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", BusCardClrCountDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(BusCardClrCountDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", BusCardClrCountDO.getLongRmrk());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "BusCardClrCountDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, BusCardClrCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateClrCount(BusCardClrCountDO uptBusCardClrCountDO, BusCardClrCountDO whereBusCardClrCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		StringBuilder sqlUpdate = new StringBuilder();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereBusCardClrCountDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBusCardClrCountDO.getBusiNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptBusCardClrCountDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptBusCardClrCountDO.getBusiName());
		}
		if (uptBusCardClrCountDO.getTotNum() > 0) {// 总数量
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptBusCardClrCountDO.getTotNum());
		}
		if (uptBusCardClrCountDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptBusCardClrCountDO.getTotAmt());
		}
		if (uptBusCardClrCountDO.getFeeTotAmt() > 0.001) {// 激活手续费总金额
			sqlUpdate.append(", FEE_TOT_AMT=#{FEE_TOT_AMT,jdbcType=DOUBLE}");
			map.put("FEE_TOT_AMT", uptBusCardClrCountDO.getFeeTotAmt());
		}
		if (uptBusCardClrCountDO.getFeeTotNum() > 0) {// 激活手续费总笔数
			sqlUpdate.append(", FEE_TOT_NUM=#{FEE_TOT_NUM,jdbcType=LONG}");
			map.put("FEE_TOT_NUM", uptBusCardClrCountDO.getFeeTotNum());
		}
		if (uptBusCardClrCountDO.getCrfldTotAmt() > 0.001) {// 圈存总金额
			sqlUpdate.append(", CRFLD_TOT_AMT=#{CRFLD_TOT_AMT,jdbcType=DOUBLE}");
			map.put("CRFLD_TOT_AMT", uptBusCardClrCountDO.getCrfldTotAmt());
		}
		if (uptBusCardClrCountDO.getCrfldTotNum() > 0) {// 圈存总笔数
			sqlUpdate.append(", CRFLD_TOT_NUM=#{CRFLD_TOT_NUM,jdbcType=LONG}");
			map.put("CRFLD_TOT_NUM", uptBusCardClrCountDO.getCrfldTotNum());
		}
		if (uptBusCardClrCountDO.getRfndTotAmt() > 0.001) {// 退款总金额
			sqlUpdate.append(", RFND_TOT_AMT=#{RFND_TOT_AMT,jdbcType=DOUBLE}");
			map.put("RFND_TOT_AMT", uptBusCardClrCountDO.getRfndTotAmt());
		}
		if (uptBusCardClrCountDO.getRfndTotNum() > 0) {// 退款总笔数
			sqlUpdate.append(", RFND_TOT_NUM=#{RFND_TOT_NUM,jdbcType=LONG}");
			map.put("RFND_TOT_NUM", uptBusCardClrCountDO.getRfndTotNum());
		}
		if (uptBusCardClrCountDO.getNetgAmt() > 0.001) {// 轧差金额
			sqlUpdate.append(", NETG_AMT=#{NETG_AMT,jdbcType=DOUBLE}");
			map.put("NETG_AMT", uptBusCardClrCountDO.getNetgAmt());
		}
		if (uptBusCardClrCountDO.getClrAmt() > 0.001) {// 清算金额
			sqlUpdate.append(", CLR_AMT=#{CLR_AMT,jdbcType=DOUBLE}");
			map.put("CLR_AMT", uptBusCardClrCountDO.getClrAmt());
		}
		if (!StringTool.isNullOrEmpty(uptBusCardClrCountDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptBusCardClrCountDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBusCardClrCountDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptBusCardClrCountDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBusCardClrCountDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptBusCardClrCountDO.getLongRmrk());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptBusCardClrCountDO.toString());
			TrcLog.info(logFile, whereBusCardClrCountDO.toString());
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
	 * 翻页查询
	 * 
	 * @param whereBusCardClrCountDO
	 * @return
	 */
	public List<BusCardClrCountDO> listBusCardClrCountDOPage(BusCardClrCountDO whereBusCardClrCountDO, String strDate,
			String endDate) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(strDate)) {
			sqlWhere.append(" AND CLR_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 清算日期
			map.put("WHERE_STR_DATE", strDate);
		}
		if (!StringTool.isNullOrEmpty(endDate)) {
			sqlWhere.append(" AND CLR_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 清算日期
			map.put("WHERE_END_DATE", endDate);
		}
		if (!StringTool.isNullOrEmpty(whereBusCardClrCountDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
			map.put("WHERE_BUSI_NO", whereBusCardClrCountDO.getBusiNo());
		}
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			int reqRecNum = (int) AppHeadUtil.getReqRecNum();
			int strRecSer = (int) AppHeadUtil.getStrRecSer();
			int start = (strRecSer - 1) * reqRecNum + 1;
			int end = start + reqRecNum - 1;
			resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBusCardClrCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardClrCountDO> BusCardClrCountDOList = new ArrayList<BusCardClrCountDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return BusCardClrCountDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			BusCardClrCountDOList.add(new BusCardClrCountDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return BusCardClrCountDOList;
	}

	/**
	 * 查询总记录数
	 * 
	 * @param whereBusCardClrCountDO
	 * @param strDate
	 * @param endDate
	 * @return
	 */
	public Map<String, Object> getCount(BusCardClrCountDO whereBusCardClrCountDO, String strDate, String endDate) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(strDate)) {
			sqlWhere.append(" AND CLR_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 清算日期
			map.put("WHERE_STR_DATE", strDate);
		}
		if (!StringTool.isNullOrEmpty(endDate)) {
			sqlWhere.append(" AND CLR_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 清算日期
			map.put("WHERE_END_DATE", endDate);
		}
		if (!StringTool.isNullOrEmpty(whereBusCardClrCountDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
			map.put("WHERE_BUSI_NO", whereBusCardClrCountDO.getBusiNo());
		}
		String sql = String.format("SELECT COUNT(*) AS TOT_NUM  FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBusCardClrCountDO.toString());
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

	/*
	 * list获取表记录
	 */
	public int deleteBusCardClrCountDO(BusCardClrCountDO whereBusCardClrCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereBusCardClrCountDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBusCardClrCountDO.getBusiNo());
		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBusCardClrCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BusCardClrCountDO> BusCardClrCountDOList = new ArrayList<BusCardClrCountDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
