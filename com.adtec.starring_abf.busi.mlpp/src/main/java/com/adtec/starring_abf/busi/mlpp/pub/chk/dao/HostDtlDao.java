package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.HostDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : HostDtlDao
 * 功能说明: 核心对账明细表
 */
public class HostDtlDao {

	private static final String TABLE_NAME = "T_MLPP_HOST_DTL";

	private static HostDtlDao inst = null;

	public static synchronized HostDtlDao getInstance() {

		if (inst == null) {
			inst = new HostDtlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public HostDtlDO getHostDtlDO(HostDtlDO whereHostDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  REQ_DATE=#{WHERE_REQ_DATE,jdbcType=VARCHAR} ");// 请求日期
		map.put("WHERE_REQ_DATE", whereHostDtlDO.getReqDate());
		sqlWhere.append(" AND  REQ_SEQ=#{WHERE_REQ_SEQ,jdbcType=VARCHAR} ");// 请求流水
		map.put("WHERE_REQ_SEQ", whereHostDtlDO.getReqSeq());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereHostDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		HostDtlDO hostDtlDO = new HostDtlDO((Map<String, Object>) resList.get(1));
		return hostDtlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertHostDtl(HostDtlDO hostDtlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(hostDtlDO.getChkDate())) {// 对账日期
			sqlField.append(" CHK_DATE,");
			sqlVaule.append("#{CHK_DATE,jdbcType=VARCHAR},");
			map.put("CHK_DATE", hostDtlDO.getChkDate());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getChkStat())) {// 对账状态
			sqlField.append(" CHK_STAT,");
			sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
			map.put("CHK_STAT", hostDtlDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getBatNo())) {// 批次号
			sqlField.append(" BAT_NO,");
			sqlVaule.append("#{BAT_NO,jdbcType=VARCHAR},");
			map.put("BAT_NO", hostDtlDO.getBatNo());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getTranCode())) {// 交易代码
			sqlField.append(" TRAN_CODE,");
			sqlVaule.append("#{TRAN_CODE,jdbcType=VARCHAR},");
			map.put("TRAN_CODE", hostDtlDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getAgtBusiNo())) {// 代理业务号
			sqlField.append(" AGT_BUSI_NO,");
			sqlVaule.append("#{AGT_BUSI_NO,jdbcType=VARCHAR},");
			map.put("AGT_BUSI_NO", hostDtlDO.getAgtBusiNo());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", hostDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getEntrNo())) {// 单位编号
			sqlField.append(" ENTR_NO,");
			sqlVaule.append("#{ENTR_NO,jdbcType=VARCHAR},");
			map.put("ENTR_NO", hostDtlDO.getEntrNo());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getEntrName())) {// 单位名称
			sqlField.append(" ENTR_NAME,");
			sqlVaule.append("#{ENTR_NAME,jdbcType=VARCHAR},");
			map.put("ENTR_NAME", hostDtlDO.getEntrName());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getCurr())) {// 币种
			sqlField.append(" CURR,");
			sqlVaule.append("#{CURR,jdbcType=VARCHAR},");
			map.put("CURR", hostDtlDO.getCurr());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getCashRemFlg())) {// 钞汇标志
			sqlField.append(" CASH_REM_FLG,");
			sqlVaule.append("#{CASH_REM_FLG,jdbcType=VARCHAR},");
			map.put("CASH_REM_FLG", hostDtlDO.getCashRemFlg());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", hostDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getHostDate())) {// 核心日期
			sqlField.append(" HOST_DATE,");
			sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
			map.put("HOST_DATE", hostDtlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getHostSeq())) {// 核心流水
			sqlField.append(" HOST_SEQ,");
			sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
			map.put("HOST_SEQ", hostDtlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getReqDate())) {// 请求日期
			sqlField.append(" REQ_DATE,");
			sqlVaule.append("#{REQ_DATE,jdbcType=VARCHAR},");
			map.put("REQ_DATE", hostDtlDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getReqSeq())) {// 请求流水
			sqlField.append(" REQ_SEQ,");
			sqlVaule.append("#{REQ_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_SEQ", hostDtlDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getBrch())) {// 机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", hostDtlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getOpenCustBrch())) {// 开客户机构
			sqlField.append(" OPEN_CUST_BRCH,");
			sqlVaule.append("#{OPEN_CUST_BRCH,jdbcType=VARCHAR},");
			map.put("OPEN_CUST_BRCH", hostDtlDO.getOpenCustBrch());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getRecvPayFlg())) {// 收付标志
			sqlField.append(" RECV_PAY_FLG,");
			sqlVaule.append("#{RECV_PAY_FLG,jdbcType=VARCHAR},");
			map.put("RECV_PAY_FLG", hostDtlDO.getRecvPayFlg());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getPayAcct())) {// 付款账号
			sqlField.append(" PAY_ACCT,");
			sqlVaule.append("#{PAY_ACCT,jdbcType=VARCHAR},");
			map.put("PAY_ACCT", hostDtlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getPayeeAcct())) {// 收款账号
			sqlField.append(" PAYEE_ACCT,");
			sqlVaule.append("#{PAYEE_ACCT,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT", hostDtlDO.getPayeeAcct());
		}
		sqlField.append(" TRAN_AMT,"); // 交易金额
		sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
		map.put("TRAN_AMT", hostDtlDO.getTranAmt());
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", hostDtlDO.getFeeAmt());
		if (!StringTool.isNullOrEmpty(hostDtlDO.getFrzNo())) {// 摘要代码
			sqlField.append(" FRZ_NO,");
			sqlVaule.append("#{FRZ_NO,jdbcType=VARCHAR},");
			map.put("FRZ_NO", hostDtlDO.getFrzNo());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getSumCode())) {// 摘要代码
			sqlField.append(" SUM_CODE,");
			sqlVaule.append("#{SUM_CODE,jdbcType=VARCHAR},");
			map.put("SUM_CODE", hostDtlDO.getSumCode());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getData())) {// 数据
			sqlField.append(" DATA,");
			sqlVaule.append("#{DATA,jdbcType=VARCHAR},");
			map.put("DATA", hostDtlDO.getData());
		}
		if (!StringTool.isNullOrEmpty(hostDtlDO.getSys())) {// 系统
			sqlField.append(" SYS,");
			sqlVaule.append("#{SYS,jdbcType=VARCHAR},");
			map.put("SYS", hostDtlDO.getSys());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "hostDtlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, hostDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateHostDtl(HostDtlDO uptHostDtlDO, HostDtlDO whereHostDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  REQ_DATE=#{WHERE_REQ_DATE,jdbcType=VARCHAR} ");// 请求日期
		map.put("WHERE_REQ_DATE", whereHostDtlDO.getReqDate());
		sqlWhere.append(" AND  REQ_SEQ=#{WHERE_REQ_SEQ,jdbcType=VARCHAR} ");// 请求流水
		map.put("WHERE_REQ_SEQ", whereHostDtlDO.getReqSeq());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getChkDate())) { // 对账日期
			sqlUpdate.append(", CHK_DATE=#{CHK_DATE,jdbcType=VARCHAR}");
			map.put("CHK_DATE", uptHostDtlDO.getChkDate());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getBatNo())) { // 批次号
			sqlUpdate.append(", BAT_NO=#{BAT_NO,jdbcType=VARCHAR}");
			map.put("BAT_NO", uptHostDtlDO.getBatNo());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getTranCode())) { // 交易代码
			sqlUpdate.append(", TRAN_CODE=#{TRAN_CODE,jdbcType=VARCHAR}");
			map.put("TRAN_CODE", uptHostDtlDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getAgtBusiNo())) { // 代理业务号
			sqlUpdate.append(", AGT_BUSI_NO=#{AGT_BUSI_NO,jdbcType=VARCHAR}");
			map.put("AGT_BUSI_NO", uptHostDtlDO.getAgtBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptHostDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getEntrNo())) { // 单位编号
			sqlUpdate.append(", ENTR_NO=#{ENTR_NO,jdbcType=VARCHAR}");
			map.put("ENTR_NO", uptHostDtlDO.getEntrNo());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getEntrName())) { // 单位名称
			sqlUpdate.append(", ENTR_NAME=#{ENTR_NAME,jdbcType=VARCHAR}");
			map.put("ENTR_NAME", uptHostDtlDO.getEntrName());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getCurr())) { // 币种
			sqlUpdate.append(", CURR=#{CURR,jdbcType=VARCHAR}");
			map.put("CURR", uptHostDtlDO.getCurr());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getCashRemFlg())) { // 钞汇标志
			sqlUpdate.append(", CASH_REM_FLG=#{CASH_REM_FLG,jdbcType=VARCHAR}");
			map.put("CASH_REM_FLG", uptHostDtlDO.getCashRemFlg());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptHostDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getHostDate())) { // 核心日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptHostDtlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getHostSeq())) { // 核心流水
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptHostDtlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getBrch())) { // 机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptHostDtlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getOpenCustBrch())) { // 开客户机构
			sqlUpdate.append(", OPEN_CUST_BRCH=#{OPEN_CUST_BRCH,jdbcType=VARCHAR}");
			map.put("OPEN_CUST_BRCH", uptHostDtlDO.getOpenCustBrch());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getRecvPayFlg())) { // 收付标志
			sqlUpdate.append(", RECV_PAY_FLG=#{RECV_PAY_FLG,jdbcType=VARCHAR}");
			map.put("RECV_PAY_FLG", uptHostDtlDO.getRecvPayFlg());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getPayAcct())) { // 付款账号
			sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
			map.put("PAY_ACCT", uptHostDtlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getPayeeAcct())) { // 收款账号
			sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT", uptHostDtlDO.getPayeeAcct());
		}
		if (uptHostDtlDO.getTranAmt() > 0.001) {// 交易金额
			sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
			map.put("TRAN_AMT", uptHostDtlDO.getTranAmt());
		}
		if (uptHostDtlDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptHostDtlDO.getFeeAmt());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getFrzNo())) { // 摘要代码
			sqlUpdate.append(", FRZ_NO=#{FRZ_NO,jdbcType=VARCHAR}");
			map.put("FRZ_NO", uptHostDtlDO.getFrzNo());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getSumCode())) { // 摘要代码
			sqlUpdate.append(", SUM_CODE=#{SUM_CODE,jdbcType=VARCHAR}");
			map.put("SUM_CODE", uptHostDtlDO.getSumCode());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getData())) { // 数据
			sqlUpdate.append(", DATA=#{DATA,jdbcType=VARCHAR}");
			map.put("DATA", uptHostDtlDO.getData());
		}
		if (!StringTool.isNullOrEmpty(uptHostDtlDO.getSys())) { // 系统
			sqlUpdate.append(", SYS=#{SYS,jdbcType=VARCHAR}");
			map.put("SYS", uptHostDtlDO.getSys());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptHostDtlDO.toString());
			TrcLog.info(logFile, whereHostDtlDO.toString());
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
	public List<HostDtlDO> listHostDtlDO(HostDtlDO whereHostDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereHostDtlDO.getChkDate());
		sqlWhere.append(" AND  DATA=#{WHERE_DATA,jdbcType=VARCHAR} ");// 数据
		map.put("WHERE_DATA", whereHostDtlDO.getData());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereHostDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<HostDtlDO> hostDtlDOList = new ArrayList<HostDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return hostDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			hostDtlDOList.add(new HostDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return hostDtlDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteHostDtlDO(HostDtlDO whereHostDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", whereHostDtlDO.getChkDate());
		sqlWhere.append(" AND  DATA=#{WHERE_DATA,jdbcType=VARCHAR} ");// 数据
		map.put("WHERE_DATA", whereHostDtlDO.getData());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereHostDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<HostDtlDO> hostDtlDOList = new ArrayList<HostDtlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/*
	 * list获取表记录
	 */
	public int deleteHostDtlDO(String chkDate, String busiNo, String busiKdNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 对账日期
		map.put("WHERE_CHK_DATE", chkDate);

		if (!StringTool.isNullOrEmpty(busiNo)) {
			sqlWhere.append(" AND DATA=#{WHERE_DATA,jdbcType=VARCHAR} ");// 对账日期
			map.put("WHERE_DATA", busiNo);
		}

		if (!StringTool.isNullOrEmpty(busiKdNo)) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务种类编号
			map.put("WHERE_BUSI_NO", busiKdNo);
		}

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
		List<HostDtlDO> hostDtlDOList = new ArrayList<HostDtlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
