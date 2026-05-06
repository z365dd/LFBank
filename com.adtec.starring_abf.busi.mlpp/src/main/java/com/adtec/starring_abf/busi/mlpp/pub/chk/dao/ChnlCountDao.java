package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChnlCountDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ChnlCountDao
 * 功能说明: 渠道汇总表
 */
public class ChnlCountDao {

	private static final String TABLE_NAME = "T_MLPP_CHNL_COUNT";

	private static ChnlCountDao inst = null;

	public static synchronized ChnlCountDao getInstance() {

		if (inst == null) {
			inst = new ChnlCountDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ChnlCountDO getChnlCountDO(ChnlCountDO whereChnlCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereChnlCountDO.getClrDate());
		sqlWhere.append(" AND  SER=#{WHERE_SER,jdbcType=LONG} ");// 渠道汇总表进行关联对应渠道维度明细
		map.put("WHERE_SER", whereChnlCountDO.getSer());
		sqlWhere.append(" AND  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereChnlCountDO.getBusiNo());
		sqlWhere.append(" AND  CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");// 如果是按渠道清算的话，保存该笔交易清算的渠道
		map.put("WHERE_CHNL_NO", whereChnlCountDO.getChnlNo());
		sqlWhere.append(" AND  PAY_TP=#{WHERE_PAY_TP,jdbcType=VARCHAR} ");// 0-现金1-转账2-微信3-支付宝4-pos5-本行卡支付（小惠发起）
		map.put("WHERE_PAY_TP", whereChnlCountDO.getPayTp());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChnlCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		ChnlCountDO chnlCountDO = new ChnlCountDO((Map<String, Object>) resList.get(1));
		return chnlCountDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertChnlCount(ChnlCountDO chnlCountDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(chnlCountDO.getClrDate())) {// 清算日期
			sqlField.append(" CLR_DATE,");
			sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
			map.put("CLR_DATE", chnlCountDO.getClrDate());
		}
		sqlField.append(" SER,"); // 渠道汇总表进行关联对应渠道维度明细
		sqlVaule.append("#{SER,jdbcType=LONG},");
		map.put("SER", chnlCountDO.getSer());
		if (!StringTool.isNullOrEmpty(chnlCountDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", chnlCountDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", chnlCountDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getChnlNo())) {// 如果是按渠道清算的话，保存该笔交易清算的渠道
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", chnlCountDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getPayTp())) {// 0-现金1-转账2-微信3-支付宝4-pos5-本行卡支付（小惠发起）
			sqlField.append(" PAY_TP,");
			sqlVaule.append("#{PAY_TP,jdbcType=VARCHAR},");
			map.put("PAY_TP", chnlCountDO.getPayTp());
		}
		sqlField.append(" TOT_NUM,"); // 缴费总笔数
		sqlVaule.append("#{TOT_NUM,jdbcType=LONG},");
		map.put("TOT_NUM", chnlCountDO.getTotNum());
		sqlField.append(" TOT_AMT,"); // 缴费总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", chnlCountDO.getTotAmt());
		sqlField.append(" CLR_AMT,"); // 清算金额
		sqlVaule.append("#{CLR_AMT,jdbcType=DOUBLE},");
		map.put("CLR_AMT", chnlCountDO.getClrAmt());
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", chnlCountDO.getFeeAmt());
		sqlField.append(" PRCTL_AMT,"); // 实际金额
		sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
		map.put("PRCTL_AMT", chnlCountDO.getPrctlAmt());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", chnlCountDO.getDctAmt());
		sqlField.append(" DCT_BANK_AMT,"); // 本行承担金额
		sqlVaule.append("#{DCT_BANK_AMT,jdbcType=DOUBLE},");
		map.put("DCT_BANK_AMT", chnlCountDO.getDctBankAmt());
		sqlField.append(" DCT_MERT_AMT,"); // 商户补贴金额
		sqlVaule.append("#{DCT_MERT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_MERT_AMT", chnlCountDO.getDctMertAmt());
		if (!StringTool.isNullOrEmpty(chnlCountDO.getRegTime())) {// 登记时间
			sqlField.append(" REG_TIME,");
			sqlVaule.append("#{REG_TIME,jdbcType=VARCHAR},");
			map.put("REG_TIME", chnlCountDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", chnlCountDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", chnlCountDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", chnlCountDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(chnlCountDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", chnlCountDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "chnlCountDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, chnlCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateChnlCount(ChnlCountDO uptChnlCountDO, ChnlCountDO whereChnlCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereChnlCountDO.getClrDate());
		sqlWhere.append(" AND  SER=#{WHERE_SER,jdbcType=LONG} ");// 渠道汇总表进行关联对应渠道维度明细
		map.put("WHERE_SER", whereChnlCountDO.getSer());
		sqlWhere.append(" AND  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereChnlCountDO.getBusiNo());
		sqlWhere.append(" AND  CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");// 如果是按渠道清算的话，保存该笔交易清算的渠道
		map.put("WHERE_CHNL_NO", whereChnlCountDO.getChnlNo());
		sqlWhere.append(" AND  PAY_TP=#{WHERE_PAY_TP,jdbcType=VARCHAR} ");// 0-现金1-转账2-微信3-支付宝4-pos5-本行卡支付（小惠发起）
		map.put("WHERE_PAY_TP", whereChnlCountDO.getPayTp());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptChnlCountDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptChnlCountDO.getBusiName());
		}
		if (uptChnlCountDO.getTotNum() > 0) {// 缴费总笔数
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptChnlCountDO.getTotNum());
		}
		if (uptChnlCountDO.getTotAmt() > 0.001) {// 缴费总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptChnlCountDO.getTotAmt());
		}
		if (uptChnlCountDO.getClrAmt() > 0.001) {// 清算金额
			sqlUpdate.append(", CLR_AMT=#{CLR_AMT,jdbcType=DOUBLE}");
			map.put("CLR_AMT", uptChnlCountDO.getClrAmt());
		}
		if (uptChnlCountDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptChnlCountDO.getFeeAmt());
		}
		if (uptChnlCountDO.getPrctlAmt() > 0.001) {// 实际金额
			sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
			map.put("PRCTL_AMT", uptChnlCountDO.getPrctlAmt());
		}
		if (uptChnlCountDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptChnlCountDO.getDctAmt());
		}
		if (uptChnlCountDO.getDctBankAmt() > 0.001) {// 本行承担金额
			sqlUpdate.append(", DCT_BANK_AMT=#{DCT_BANK_AMT,jdbcType=DOUBLE}");
			map.put("DCT_BANK_AMT", uptChnlCountDO.getDctBankAmt());
		}
		if (uptChnlCountDO.getDctMertAmt() > 0.001) {// 商户补贴金额
			sqlUpdate.append(", DCT_MERT_AMT=#{DCT_MERT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_MERT_AMT", uptChnlCountDO.getDctMertAmt());
		}
		if (!StringTool.isNullOrEmpty(uptChnlCountDO.getRegTime())) { // 登记时间
			sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
			map.put("REG_TIME", uptChnlCountDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(uptChnlCountDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptChnlCountDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChnlCountDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptChnlCountDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChnlCountDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptChnlCountDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptChnlCountDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptChnlCountDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptChnlCountDO.toString());
			TrcLog.info(logFile, whereChnlCountDO.toString());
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
	public List<ChnlCountDO> listChnlCountDO(ChnlCountDO whereChnlCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChnlCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChnlCountDO> chnlCountDOList = new ArrayList<ChnlCountDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return chnlCountDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			chnlCountDOList.add(new ChnlCountDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return chnlCountDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteChnlCountDO(ChnlCountDO whereChnlCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChnlCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChnlCountDO> chnlCountDOList = new ArrayList<ChnlCountDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/*
	 * list获取表记录
	 */
	public List<ChnlCountDO> qryChnlCountInfoList(ChnlCountDO whereChnlCountDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE  CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereChnlCountDO.getClrDate());
		if(-1 != whereChnlCountDO.getSer()){
			sqlWhere.append(" AND  SER=#{WHERE_SER,jdbcType=LONG} ");// 渠道汇总表进行关联对应渠道维度明细
			map.put("WHERE_SER", whereChnlCountDO.getSer());
		}
		sqlWhere.append(" AND  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereChnlCountDO.getBusiNo());
		if(!StringTool.isNullOrEmpty(whereChnlCountDO.getChnlNo())){
			sqlWhere.append(" AND  CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");// 如果是按渠道清算的话，保存该笔交易清算的渠道
			map.put("WHERE_CHNL_NO", whereChnlCountDO.getChnlNo());
		}
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereChnlCountDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ChnlCountDO> chnlCountDOList = new ArrayList<ChnlCountDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return chnlCountDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			chnlCountDOList.add(new ChnlCountDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return chnlCountDOList;
	}
	
}
