package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrCtrlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ClrCtrlDao
 * 功能说明: 清算任务表
 */
public class ClrCtrlDao {

	private static final String TABLE_NAME = "T_MLPP_CLR_CTRL";

	private static ClrCtrlDao inst = null;

	public static synchronized ClrCtrlDao getInstance() {

		if (inst == null) {
			inst = new ClrCtrlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ClrCtrlDO getClrCtrlDO(ClrCtrlDO whereClrCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereClrCtrlDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereClrCtrlDO.getBusiNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		ClrCtrlDO clrCtrlDO = new ClrCtrlDO((Map<String, Object>) resList.get(1));
		return clrCtrlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertClrCtrl(ClrCtrlDO clrCtrlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(clrCtrlDO.getClrDate())) {// 清算日期
			sqlField.append(" CLR_DATE,");
			sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
			map.put("CLR_DATE", clrCtrlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", clrCtrlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", clrCtrlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getStat())) {// 0-未清算1-清算成功2-清算失败3-清算超时
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", clrCtrlDO.getStat());
		}
		sqlField.append(" TOT_NUM,"); // 缴费总笔数
		sqlVaule.append("#{TOT_NUM,jdbcType=LONG},");
		map.put("TOT_NUM", clrCtrlDO.getTotNum());
		sqlField.append(" TOT_AMT,"); // 缴费总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", clrCtrlDO.getTotAmt());
		sqlField.append(" CLR_AMT,"); // 清算金额
		sqlVaule.append("#{CLR_AMT,jdbcType=DOUBLE},");
		map.put("CLR_AMT", clrCtrlDO.getClrAmt());
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", clrCtrlDO.getFeeAmt());
		sqlField.append(" PRCTL_AMT,"); // 实际金额
		sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
		map.put("PRCTL_AMT", clrCtrlDO.getPrctlAmt());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", clrCtrlDO.getDctAmt());
		sqlField.append(" DCT_BANK_AMT,"); // 本行承担金额
		sqlVaule.append("#{DCT_BANK_AMT,jdbcType=DOUBLE},");
		map.put("DCT_BANK_AMT", clrCtrlDO.getDctBankAmt());
		sqlField.append(" DCT_MERT_AMT,"); // 商户补贴金额
		sqlVaule.append("#{DCT_MERT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_MERT_AMT", clrCtrlDO.getDctMertAmt());
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getDctBankAcct())) {// 机构承担核销账号
			sqlField.append(" DCT_BANK_ACCT,");
			sqlVaule.append("#{DCT_BANK_ACCT,jdbcType=VARCHAR},");
			map.put("DCT_BANK_ACCT", clrCtrlDO.getDctBankAcct());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getDctBankAcctName())) {// 银行内部账号名称
			sqlField.append(" DCT_BANK_ACCT_NAME,");
			sqlVaule.append("#{DCT_BANK_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("DCT_BANK_ACCT_NAME", clrCtrlDO.getDctBankAcctName());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", clrCtrlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getReqDate())) {// 请求日期
			sqlField.append(" REQ_DATE,");
			sqlVaule.append("#{REQ_DATE,jdbcType=VARCHAR},");
			map.put("REQ_DATE", clrCtrlDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getReqSeq())) {// 请求流水
			sqlField.append(" REQ_SEQ,");
			sqlVaule.append("#{REQ_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_SEQ", clrCtrlDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getHostDate())) {// 核心日期
			sqlField.append(" HOST_DATE,");
			sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
			map.put("HOST_DATE", clrCtrlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getHostSeq())) {// 核心流水
			sqlField.append(" HOST_SEQ,");
			sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
			map.put("HOST_SEQ", clrCtrlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getEntrAcct())) {// 单位账号
			sqlField.append(" ENTR_ACCT,");
			sqlVaule.append("#{ENTR_ACCT,jdbcType=VARCHAR},");
			map.put("ENTR_ACCT", clrCtrlDO.getEntrAcct());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getEntrAcctName())) {// 单位账户名称
			sqlField.append(" ENTR_ACCT_NAME,");
			sqlVaule.append("#{ENTR_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("ENTR_ACCT_NAME", clrCtrlDO.getEntrAcctName());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getIntrmAcct())) {// 过渡账户
			sqlField.append(" INTRM_ACCT,");
			sqlVaule.append("#{INTRM_ACCT,jdbcType=VARCHAR},");
			map.put("INTRM_ACCT", clrCtrlDO.getIntrmAcct());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getIntrmAcctName())) {// 过渡账户名称
			sqlField.append(" INTRM_ACCT_NAME,");
			sqlVaule.append("#{INTRM_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("INTRM_ACCT_NAME", clrCtrlDO.getIntrmAcctName());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getLockStat())) {// 锁定状态
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", clrCtrlDO.getLockStat());
		}
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", clrCtrlDO.getProcNum());
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", clrCtrlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", clrCtrlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getRegTime())) {// 登记时间
			sqlField.append(" REG_TIME,");
			sqlVaule.append("#{REG_TIME,jdbcType=VARCHAR},");
			map.put("REG_TIME", clrCtrlDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getLastUptTime())) {// 修改时间
			sqlField.append(" LAST_UPT_TIME,");
			sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
			map.put("LAST_UPT_TIME", clrCtrlDO.getLastUptTime());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", clrCtrlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", clrCtrlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", clrCtrlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", clrCtrlDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getStrDate())) {// 本次清算账务开始日期
			sqlField.append(" STR_DATE,");
			sqlVaule.append("#{STR_DATE,jdbcType=VARCHAR},");
			map.put("STR_DATE", clrCtrlDO.getStrDate());
		}
		if (!StringTool.isNullOrEmpty(clrCtrlDO.getEndDate())) {// 本次清算账户结束日期
			sqlField.append(" END_DATE,");
			sqlVaule.append("#{END_DATE,jdbcType=VARCHAR},");
			map.put("END_DATE", clrCtrlDO.getEndDate());
		}
		sqlField.append(" RFND_AMT,"); // 退款金额
		sqlVaule.append("#{RFND_AMT,jdbcType=DOUBLE},");
		map.put("RFND_AMT", clrCtrlDO.getRfndAmt());
		sqlField.append(" RFND_NUM,"); // 退款数量
		sqlVaule.append("#{RFND_NUM,jdbcType=LONG},");
		map.put("RFND_NUM", clrCtrlDO.getRfndNum());
		sqlField.append(" OTH_AMT,"); // 收单码牌交易金额
		sqlVaule.append("#{OTH_AMT,jdbcType=DOUBLE},");
		map.put("OTH_AMT", clrCtrlDO.getOthAmt());
		sqlField.append(" OTH_NUM,"); // 收单码牌交易笔数
		sqlVaule.append("#{OTH_NUM,jdbcType=LONG},");
		map.put("OTH_NUM", clrCtrlDO.getOthNum());
		sqlField.append(" MUAL_AMT,"); // 收单码牌交易笔数
		sqlVaule.append("#{MUAL_AMT,jdbcType=DOUBLE},");
		map.put("MUAL_AMT", clrCtrlDO.getMualAmt());
		sqlField.append(" MUAL_NUM,"); // 收单码牌交易笔数
		sqlVaule.append("#{MUAL_NUM,jdbcType=LONG},");
		map.put("MUAL_NUM", clrCtrlDO.getMualNum());

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "clrCtrlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, clrCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateClrCtrl(ClrCtrlDO uptClrCtrlDO, ClrCtrlDO whereClrCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereClrCtrlDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereClrCtrlDO.getBusiNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptClrCtrlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getStat())) { // 0-未清算1-清算成功2-清算失败3-清算超时
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptClrCtrlDO.getStat());
		}
		if (uptClrCtrlDO.getTotNum() > 0) {// 缴费总笔数
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptClrCtrlDO.getTotNum());
		}
		if (uptClrCtrlDO.getTotAmt() > 0.001) {// 缴费总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptClrCtrlDO.getTotAmt());
		}
		if (uptClrCtrlDO.getClrAmt() > 0.001) {// 清算金额
			sqlUpdate.append(", CLR_AMT=#{CLR_AMT,jdbcType=DOUBLE}");
			map.put("CLR_AMT", uptClrCtrlDO.getClrAmt());
		}
		if (uptClrCtrlDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptClrCtrlDO.getFeeAmt());
		}
		if (uptClrCtrlDO.getPrctlAmt() > 0.001) {// 实际金额
			sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
			map.put("PRCTL_AMT", uptClrCtrlDO.getPrctlAmt());
		}
		if (uptClrCtrlDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptClrCtrlDO.getDctAmt());
		}
		if (uptClrCtrlDO.getDctBankAmt() > 0.001) {// 本行承担金额
			sqlUpdate.append(", DCT_BANK_AMT=#{DCT_BANK_AMT,jdbcType=DOUBLE}");
			map.put("DCT_BANK_AMT", uptClrCtrlDO.getDctBankAmt());
		}
		if (uptClrCtrlDO.getDctMertAmt() > 0.001) {// 商户补贴金额
			sqlUpdate.append(", DCT_MERT_AMT=#{DCT_MERT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_MERT_AMT", uptClrCtrlDO.getDctMertAmt());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getDctBankAcct())) { // 机构承担核销账号
			sqlUpdate.append(", DCT_BANK_ACCT=#{DCT_BANK_ACCT,jdbcType=VARCHAR}");
			map.put("DCT_BANK_ACCT", uptClrCtrlDO.getDctBankAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getDctBankAcctName())) { // 银行内部账号名称
			sqlUpdate.append(", DCT_BANK_ACCT_NAME=#{DCT_BANK_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("DCT_BANK_ACCT_NAME", uptClrCtrlDO.getDctBankAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptClrCtrlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getReqDate())) { // 请求日期
			sqlUpdate.append(", REQ_DATE=#{REQ_DATE,jdbcType=VARCHAR}");
			map.put("REQ_DATE", uptClrCtrlDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getReqSeq())) { // 请求流水
			sqlUpdate.append(", REQ_SEQ=#{REQ_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_SEQ", uptClrCtrlDO.getReqSeq());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getHostDate())) { // 核心日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptClrCtrlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getHostSeq())) { // 核心流水
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptClrCtrlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getEntrAcct())) { // 单位账号
			sqlUpdate.append(", ENTR_ACCT=#{ENTR_ACCT,jdbcType=VARCHAR}");
			map.put("ENTR_ACCT", uptClrCtrlDO.getEntrAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getEntrAcctName())) { // 单位账户名称
			sqlUpdate.append(", ENTR_ACCT_NAME=#{ENTR_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("ENTR_ACCT_NAME", uptClrCtrlDO.getEntrAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getIntrmAcct())) { // 过渡账户
			sqlUpdate.append(", INTRM_ACCT=#{INTRM_ACCT,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT", uptClrCtrlDO.getIntrmAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getIntrmAcctName())) { // 过渡账户名称
			sqlUpdate.append(", INTRM_ACCT_NAME=#{INTRM_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("INTRM_ACCT_NAME", uptClrCtrlDO.getIntrmAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getLockStat())) { // 锁定状态
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptClrCtrlDO.getLockStat());
		}
		if (uptClrCtrlDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptClrCtrlDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptClrCtrlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptClrCtrlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getRegTime())) { // 登记时间
			sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
			map.put("REG_TIME", uptClrCtrlDO.getRegTime());
		}
//		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getLastUptTime())) { // 修改时间
//			sqlUpdate.append(", LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
//			map.put("LAST_UPT_TIME", uptClrCtrlDO.getLastUptTime());
//		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptClrCtrlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptClrCtrlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptClrCtrlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptClrCtrlDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getStrDate())) { // 本次清算账务开始日期
			sqlUpdate.append(", STR_DATE=#{STR_DATE,jdbcType=VARCHAR}");
			map.put("STR_DATE", uptClrCtrlDO.getStrDate());
		}
		if (!StringTool.isNullOrEmpty(uptClrCtrlDO.getEndDate())) { // 本次清算账户结束日期
			sqlUpdate.append(", END_DATE=#{END_DATE,jdbcType=VARCHAR}");
			map.put("END_DATE", uptClrCtrlDO.getEndDate());
		}
		if (uptClrCtrlDO.getRfndAmt() > 0.001) {// 退款金额
			sqlUpdate.append(", RFND_AMT=#{RFND_AMT,jdbcType=DOUBLE}");
			map.put("RFND_AMT", uptClrCtrlDO.getRfndAmt());
		}
		if (uptClrCtrlDO.getRfndNum() > 0) {// 退款数量
			sqlUpdate.append(", RFND_NUM=#{RFND_NUM,jdbcType=LONG}");
			map.put("RFND_NUM", uptClrCtrlDO.getRfndNum());
		}
		if (uptClrCtrlDO.getOthAmt() > 0.001) {// 收单码牌交易金额
			sqlUpdate.append(", OTH_AMT=#{OTH_AMT,jdbcType=DOUBLE}");
			map.put("OTH_AMT", uptClrCtrlDO.getOthAmt());
		}
		if (uptClrCtrlDO.getOthNum() > 0) {// 收单码牌交易笔数
			sqlUpdate.append(", OTH_NUM=#{OTH_NUM,jdbcType=LONG}");
			map.put("OTH_NUM", uptClrCtrlDO.getOthNum());
		}
		if (uptClrCtrlDO.getMualAmt() > 0.001) {// 收单码牌交易笔数
			sqlUpdate.append(", MUAL_AMT=#{MUAL_AMT,jdbcType=DOUBLE}");
			map.put("MUAL_AMT", uptClrCtrlDO.getMualAmt());
		}
		if (uptClrCtrlDO.getMualNum() > 0) {// 收单码牌交易笔数
			sqlUpdate.append(", MUAL_NUM=#{MUAL_NUM,jdbcType=LONG}");
			map.put("MUAL_NUM", uptClrCtrlDO.getMualNum());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptClrCtrlDO.toString());
			TrcLog.info(logFile, whereClrCtrlDO.toString());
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
	public List<ClrCtrlDO> listClrCtrlDO(ClrCtrlDO whereClrCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 0-未清算1-清算成功2-清算失败3-清算超时
		map.put("WHERE_STAT", whereClrCtrlDO.getStat());
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 锁定状态
		map.put("WHERE_LOCK_STAT", whereClrCtrlDO.getLockStat());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrCtrlDO> clrCtrlDOList = new ArrayList<ClrCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return clrCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			clrCtrlDOList.add(new ClrCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return clrCtrlDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteClrCtrlDO(ClrCtrlDO whereClrCtrlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 0-未清算1-清算成功2-清算失败3-清算超时
		map.put("WHERE_STAT", whereClrCtrlDO.getStat());
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 锁定状态
		map.put("WHERE_LOCK_STAT", whereClrCtrlDO.getLockStat());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrCtrlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrCtrlDO> clrCtrlDOList = new ArrayList<ClrCtrlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/*
	 * list 查询清算任务表 核实是否清算成功
	 */
	public List<ClrCtrlDO> qryClrCtrlInfoList(ClrCtrlDO whereClrCtrlDO, String startDate, String endDate,String busiNoList) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE >=#{WHERE_START_DATE,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_START_DATE", startDate);
		sqlWhere.append(" AND CLR_DATE <=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_END_DATE", endDate);
		//清算成功
//		sqlWhere.append( " AND STAT = " + ClrCtrlDO.STAT_SUCC);
		String busiNo = whereClrCtrlDO.getBusiNo();
		//全部查询时需要判断busiNos个数
		if(StringTool.isNullOrEmpty(busiNo)){
			//按照busiNos查询
			if(!StringTool.isNullOrEmpty(busiNoList)){
				String[] busiNos = busiNoList.split(";");
				sqlWhere.append(" AND BUSI_NO IN (");
				int i = 0;
				for (String item : busiNos) {
					sqlWhere.append("#{WHERE_BUSI_NO").append(++i).append(",jdbcType=VARCHAR},");
					map.put("WHERE_BUSI_NO" + i, item);
				}
				sqlWhere.deleteCharAt(sqlWhere.length() - 1);
				sqlWhere.append(")");
			}
		}else{
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR}");
			map.put("WHERE_BUSI_NO", busiNo);
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrCtrlDO> clrCtlDOList = new ArrayList<ClrCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return clrCtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			clrCtlDOList.add(new ClrCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return clrCtlDOList;
	}

	/**
	 * 获取待处理的任务
	 * 
	 * @param stat
	 * @param lockStat
	 * @return
	 */
	public List<ClrCtrlDO> listWaitDealClrCtrlDO(String stat, String lockStat) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 0-未清算1-清算成功2-清算失败3-清算超时
		map.put("WHERE_STAT", stat);
		sqlWhere.append(" AND LOCK_STAT=#{WHERE_LOCK_STAT,jdbcType=VARCHAR} ");// 锁定状态
		map.put("WHERE_LOCK_STAT", lockStat);
		
		sqlWhere.append(" ORDER BY CLR_DATE ");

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
		List<ClrCtrlDO> clrCtrlDOList = new ArrayList<ClrCtrlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return clrCtrlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			clrCtrlDOList.add(new ClrCtrlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return clrCtrlDOList;
	}

	/**
	 * 更新锁定状态
	 * 
	 * @param clrCtrlDo
	 * @param origLockStat
	 * @param lockStat
	 * @param stat
	 * @return
	 */
	public int updateChkTaskForLockStat(ClrCtrlDO clrCtrlDo, String origLockStat, String lockStat, String stat) {
		String logFile = PubUtil.getLogFile();

		String sqlWhere = String.format(" AND CLR_DATE='%s' AND BUSI_NO= '%s' AND LOCK_STAT='%s' AND STAT='%s'",
				clrCtrlDo.getClrDate(), clrCtrlDo.getBusiNo(), origLockStat, stat);

		String sql = String.format(
				"UPDATE %s SET " + "STAT='%s',LOCK_STAT = '%s', RET_CODE = '%s',RET_MSG='%s',LAST_UPT_TIME='%s' "
						+ " WHERE 1=1 %s  ",
				TABLE_NAME, clrCtrlDo.getStat(), lockStat, clrCtrlDo.getRetCode(), clrCtrlDo.getRetMsg(),
				clrCtrlDo.getLastUptTime(), sqlWhere);
		TrcLog.log(logFile, "sql=[" + sql + "]");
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

}
