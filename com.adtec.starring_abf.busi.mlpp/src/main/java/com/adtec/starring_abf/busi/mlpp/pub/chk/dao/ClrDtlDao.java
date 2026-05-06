package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/*
 * 系统名称: 金融交易云
 * 类名称  : ClrlDtlDao
 * 功能说明: 清算明细表
 */
public class ClrDtlDao {

	private static final String TABLE_NAME = "T_MLPP_CLR_DTL";

	private static ClrDtlDao inst = null;

	public static synchronized ClrDtlDao getInstance() {

		if (inst == null) {
			inst = new ClrDtlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ClrDtlDO getClrDtlDO(ClrDtlDO whereClrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereClrDtlDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
		map.put("WHERE_BUSI_NO", whereClrDtlDO.getBusiNo());
		sqlWhere.append(" AND  TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");// 1-银行承担优惠清算2-商户清算
		map.put("WHERE_TRAN_TP", whereClrDtlDO.getTranTp());
		sqlWhere.append(" AND  SER=#{WHERE_SER,jdbcType=LONG} ");// 渠道汇总表进行关联对应渠道维度明细
		map.put("WHERE_SER", whereClrDtlDO.getSer());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		ClrDtlDO ClrDtlDO = new ClrDtlDO((Map<String, Object>) resList.get(1));
		return ClrDtlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertClrlDtl(ClrDtlDO ClrDtlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(ClrDtlDO.getClrDate())) {// 清算日期
			sqlField.append(" CLR_DATE,");
			sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
			map.put("CLR_DATE", ClrDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", ClrDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", ClrDtlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getTranTp())) {// 1-银行承担优惠清算2-商户清算
			sqlField.append(" TRAN_TP,");
			sqlVaule.append("#{TRAN_TP,jdbcType=VARCHAR},");
			map.put("TRAN_TP", ClrDtlDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getRuleTp())) {// 0-全部清算1-无手续费渠道交易2-有手续费渠道清算3-按渠道清算
			sqlField.append(" RULE_TP,");
			sqlVaule.append("#{RULE_TP,jdbcType=VARCHAR},");
			map.put("RULE_TP", ClrDtlDO.getRuleTp());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getRuleName())) {// 规则名称
			sqlField.append(" RULE_NAME,");
			sqlVaule.append("#{RULE_NAME,jdbcType=VARCHAR},");
			map.put("RULE_NAME", ClrDtlDO.getRuleName());
		}
		sqlField.append(" SER,"); // 渠道汇总表进行关联对应渠道维度明细
		sqlVaule.append("#{SER,jdbcType=LONG},");
		map.put("SER", ClrDtlDO.getSer());
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getChnlNo())) {// 如果是按渠道清算的话，保存该笔交易清算的渠道
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", ClrDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getReqDate())) {// 请求核心记账日期
			sqlField.append(" REQ_DATE,");
			sqlVaule.append("#{REQ_DATE,jdbcType=VARCHAR},");
			map.put("REQ_DATE", ClrDtlDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getReqSeq())) {// 请求核心记账流水
			sqlField.append(" REQ_SEQ,");
			sqlVaule.append("#{REQ_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_SEQ", ClrDtlDO.getReqSeq());
		}
		sqlField.append(" TRAN_AMT,"); // 核心记账金额；如果类型为银行承担优惠清算，交易金额等于机构承担核销账号如果类型为商户清算，交易金额为清算金额
		sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
		map.put("TRAN_AMT", ClrDtlDO.getTranAmt());
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getPayAcct())) {// 付款账号
			sqlField.append(" PAY_ACCT,");
			sqlVaule.append("#{PAY_ACCT,jdbcType=VARCHAR},");
			map.put("PAY_ACCT", ClrDtlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getPayAcctName())) {// 付款账户名称
			sqlField.append(" PAY_ACCT_NAME,");
			sqlVaule.append("#{PAY_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("PAY_ACCT_NAME", ClrDtlDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getPayeeAcct())) {// 收款账号
			sqlField.append(" PAYEE_ACCT,");
			sqlVaule.append("#{PAYEE_ACCT,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT", ClrDtlDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getPayeeAcctName())) {// 收款账户名称
			sqlField.append(" PAYEE_ACCT_NAME,");
			sqlVaule.append("#{PAYEE_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("PAYEE_ACCT_NAME", ClrDtlDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getHostDate())) {// 核心日期
			sqlField.append(" HOST_DATE,");
			sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
			map.put("HOST_DATE", ClrDtlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getHostSeq())) {// 核心流水
			sqlField.append(" HOST_SEQ,");
			sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
			map.put("HOST_SEQ", ClrDtlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", ClrDtlDO.getStat());
		}
		sqlField.append(" TOT_NUM,"); // 缴费总笔数
		sqlVaule.append("#{TOT_NUM,jdbcType=LONG},");
		map.put("TOT_NUM", ClrDtlDO.getTotNum());
		sqlField.append(" TOT_AMT,"); // 缴费总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", ClrDtlDO.getTotAmt());
		sqlField.append(" CLR_AMT,"); // 清算金额
		sqlVaule.append("#{CLR_AMT,jdbcType=DOUBLE},");
		map.put("CLR_AMT", ClrDtlDO.getClrAmt());
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", ClrDtlDO.getFeeAmt());
		sqlField.append(" PRCTL_AMT,"); // 实际金额
		sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
		map.put("PRCTL_AMT", ClrDtlDO.getPrctlAmt());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", ClrDtlDO.getDctAmt());
		sqlField.append(" DCT_BANK_AMT,"); // 本行承担金额
		sqlVaule.append("#{DCT_BANK_AMT,jdbcType=DOUBLE},");
		map.put("DCT_BANK_AMT", ClrDtlDO.getDctBankAmt());
		sqlField.append(" DCT_MERT_AMT,"); // 商户补贴金额
		sqlVaule.append("#{DCT_MERT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_MERT_AMT", ClrDtlDO.getDctMertAmt());
		sqlField.append(" BAT_AMT,"); // 批量扣款金额
		sqlVaule.append("#{BAT_AMT,jdbcType=DOUBLE},");
		map.put("BAT_AMT", ClrDtlDO.getBatAmt());

		if (!StringTool.isNullOrEmpty(ClrDtlDO.getDctBankAcct())) {// 机构承担核销账号
			sqlField.append(" DCT_BANK_ACCT,");
			sqlVaule.append("#{DCT_BANK_ACCT,jdbcType=VARCHAR},");
			map.put("DCT_BANK_ACCT", ClrDtlDO.getDctBankAcct());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getDctBankAcctName())) {// 银行内部账号名称
			sqlField.append(" DCT_BANK_ACCT_NAME,");
			sqlVaule.append("#{DCT_BANK_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("DCT_BANK_ACCT_NAME", ClrDtlDO.getDctBankAcctName());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getLockStat())) {// 锁定状态
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", ClrDtlDO.getLockStat());
		}
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", ClrDtlDO.getProcNum());
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", ClrDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", ClrDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getRegTime())) {// 登记时间
			sqlField.append(" REG_TIME,");
			sqlVaule.append("#{REG_TIME,jdbcType=VARCHAR},");
			map.put("REG_TIME", ClrDtlDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getLastUptTime())) {// 修改时间
			sqlField.append(" LAST_UPT_TIME,");
			sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
			map.put("LAST_UPT_TIME", ClrDtlDO.getLastUptTime());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", ClrDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", ClrDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", ClrDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(ClrDtlDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", ClrDtlDO.getDac());
		}
		sqlField.append(" RFND_AMT,"); // 退款金额
		sqlVaule.append("#{RFND_AMT,jdbcType=DOUBLE},");
		map.put("RFND_AMT", ClrDtlDO.getRfndAmt());
		sqlField.append(" RFND_NUM,"); // 退款数量
		sqlVaule.append("#{RFND_NUM,jdbcType=LONG},");
		map.put("RFND_NUM", ClrDtlDO.getRfndNum());
		sqlField.append(" OTH_AMT,"); // 退款数量
		sqlVaule.append("#{OTH_AMT,jdbcType=DOUBLE},");
		map.put("OTH_AMT", ClrDtlDO.getOthAmt());
		sqlField.append(" OTH_NUM,"); // 收单码牌交易笔数
		sqlVaule.append("#{OTH_NUM,jdbcType=LONG},");
		map.put("OTH_NUM", ClrDtlDO.getOthNum());
		sqlField.append(" MUAL_AMT,"); // 退款数量
		sqlVaule.append("#{MUAL_AMT,jdbcType=DOUBLE},");
		map.put("MUAL_AMT", ClrDtlDO.getMualAmt());
		sqlField.append(" MUAL_NUM,"); // 收单码牌交易笔数
		sqlVaule.append("#{MUAL_NUM,jdbcType=LONG},");
		map.put("MUAL_NUM", ClrDtlDO.getMualNum());
		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "ClrDtlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, ClrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateClrlDtl(ClrDtlDO uptClrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", uptClrDtlDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", uptClrDtlDO.getBusiNo());
		sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");// 1-银行承担优惠清算2-商户清算
		map.put("WHERE_TRAN_TP", uptClrDtlDO.getTranTp());
		sqlWhere.append(" AND SER=#{WHERE_SER,jdbcType=LONG} ");// 渠道汇总表进行关联对应渠道维度明细
		map.put("WHERE_SER", uptClrDtlDO.getSer());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptClrDtlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getRuleTp())) { // 0-全部清算1-无手续费渠道交易2-有手续费渠道清算3-按渠道清算
			sqlUpdate.append(", RULE_TP=#{RULE_TP,jdbcType=VARCHAR}");
			map.put("RULE_TP", uptClrDtlDO.getRuleTp());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getRuleName())) { // 规则名称
			sqlUpdate.append(", RULE_NAME=#{RULE_NAME,jdbcType=VARCHAR}");
			map.put("RULE_NAME", uptClrDtlDO.getRuleName());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getChnlNo())) { // 如果是按渠道清算的话，保存该笔交易清算的渠道
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptClrDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getReqDate())) { // 请求核心记账日期
			sqlUpdate.append(", REQ_DATE=#{REQ_DATE,jdbcType=VARCHAR}");
			map.put("REQ_DATE", uptClrDtlDO.getReqDate());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getReqSeq())) { // 请求核心记账流水
			sqlUpdate.append(", REQ_SEQ=#{REQ_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_SEQ", uptClrDtlDO.getReqSeq());
		}
		if (uptClrDtlDO.getTranAmt() > 0.001) {// 核心记账金额；如果类型为银行承担优惠清算，交易金额等于机构承担核销账号如果类型为商户清算，交易金额为清算金额
			sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
			map.put("TRAN_AMT", uptClrDtlDO.getTranAmt());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getPayAcct())) { // 付款账号
			sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
			map.put("PAY_ACCT", uptClrDtlDO.getPayAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getPayAcctName())) { // 付款账户名称
			sqlUpdate.append(", PAY_ACCT_NAME=#{PAY_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAY_ACCT_NAME", uptClrDtlDO.getPayAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getPayeeAcct())) { // 收款账号
			sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT", uptClrDtlDO.getPayeeAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getPayeeAcctName())) { // 收款账户名称
			sqlUpdate.append(", PAYEE_ACCT_NAME=#{PAYEE_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("PAYEE_ACCT_NAME", uptClrDtlDO.getPayeeAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getHostDate())) { // 核心日期
			sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
			map.put("HOST_DATE", uptClrDtlDO.getHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getHostSeq())) { // 核心流水
			sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
			map.put("HOST_SEQ", uptClrDtlDO.getHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptClrDtlDO.getStat());
		}
		if (uptClrDtlDO.getTotNum() > 0) {// 缴费总笔数
			sqlUpdate.append(", TOT_NUM=#{TOT_NUM,jdbcType=LONG}");
			map.put("TOT_NUM", uptClrDtlDO.getTotNum());
		}
		if (uptClrDtlDO.getTotAmt() > 0.001) {// 缴费总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptClrDtlDO.getTotAmt());
		}
		if (uptClrDtlDO.getClrAmt() > 0.001) {// 清算金额
			sqlUpdate.append(", CLR_AMT=#{CLR_AMT,jdbcType=DOUBLE}");
			map.put("CLR_AMT", uptClrDtlDO.getClrAmt());
		}
		if (uptClrDtlDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptClrDtlDO.getFeeAmt());
		}
		if (uptClrDtlDO.getPrctlAmt() > 0.001) {// 实际金额
			sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
			map.put("PRCTL_AMT", uptClrDtlDO.getPrctlAmt());
		}
		if (uptClrDtlDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptClrDtlDO.getDctAmt());
		}
		if (uptClrDtlDO.getDctBankAmt() > 0.001) {// 本行承担金额
			sqlUpdate.append(", DCT_BANK_AMT=#{DCT_BANK_AMT,jdbcType=DOUBLE}");
			map.put("DCT_BANK_AMT", uptClrDtlDO.getDctBankAmt());
		}
		if (uptClrDtlDO.getDctMertAmt() > 0.001) {// 商户补贴金额
			sqlUpdate.append(", DCT_MERT_AMT=#{DCT_MERT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_MERT_AMT", uptClrDtlDO.getDctMertAmt());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getDctBankAcct())) { // 机构承担核销账号
			sqlUpdate.append(", DCT_BANK_ACCT=#{DCT_BANK_ACCT,jdbcType=VARCHAR}");
			map.put("DCT_BANK_ACCT", uptClrDtlDO.getDctBankAcct());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getDctBankAcctName())) { // 银行内部账号名称
			sqlUpdate.append(", DCT_BANK_ACCT_NAME=#{DCT_BANK_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("DCT_BANK_ACCT_NAME", uptClrDtlDO.getDctBankAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getLockStat())) { // 锁定状态
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptClrDtlDO.getLockStat());
		}
		if (uptClrDtlDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptClrDtlDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptClrDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptClrDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getRegTime())) { // 登记时间
			sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
			map.put("REG_TIME", uptClrDtlDO.getRegTime());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptClrDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptClrDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptClrDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptClrDtlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptClrDtlDO.getDac());
		}
		if (uptClrDtlDO.getRfndAmt() > 0.001) {// 退款金额
			sqlUpdate.append(", RFND_AMT=#{RFND_AMT,jdbcType=DOUBLE}");
			map.put("RFND_AMT", uptClrDtlDO.getRfndAmt());
		}
		if (uptClrDtlDO.getRfndNum() > 0) {// 退款数量
			sqlUpdate.append(", RFND_NUM=#{RFND_NUM,jdbcType=LONG}");
			map.put("RFND_NUM", uptClrDtlDO.getRfndNum());
		}
		if (uptClrDtlDO.getOthAmt() > 0.001) {// 收单码牌交易金额
			sqlUpdate.append(", OTH_AMT=#{OTH_AMT,jdbcType=DOUBLE}");
			map.put("OTH_AMT", uptClrDtlDO.getOthAmt());
		}
		if (uptClrDtlDO.getOthNum() > 0) {// 收单码牌交易笔数
			sqlUpdate.append(", OTH_NUM=#{OTH_NUM,jdbcType=LONG}");
			map.put("OTH_NUM", uptClrDtlDO.getOthNum());
		}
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

	/*
	 * list 根据PAY_ACCT获取表记录
	 */
	public List<ClrDtlDO> listClrDtlDO(ClrDtlDO whereClrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");// 付款账号
		map.put("WHERE_PAY_ACCT", whereClrDtlDO.getPayAcct());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrDtlDO> ClrDtlDOList = new ArrayList<ClrDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return ClrDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			ClrDtlDOList.add(new ClrDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return ClrDtlDOList;
	}

	/*
	 * 获取汇总数据
	 */
	public Map<String, Object> countTotData(ClrDtlDO whereClrDtlDO) {

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		if (!StringTool.isNullOrEmpty(whereClrDtlDO.getClrDate())) {
			sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");//
			map.put("WHERE_CLR_DATE", whereClrDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(whereClrDtlDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//
			map.put("WHERE_BUSI_NO", whereClrDtlDO.getBusiNo());
		}
		String sql = String.format("select count(1) AS NUM," + "sum(tot_num) AS TOT_NUM," + "sum(tot_amt) AS TOT_AMT, "
				+ "sum(clr_amt) AS CLR_AMT, " + "sum(fee_amt) AS FEE_AMT, " + "sum(dct_bank_amt) AS DCT_BANK_AMT, "
				+ "sum(dct_mert_amt) AS DCT_MERT_AMT, " + "from " + TABLE_NAME + " where 1=1 %s ", sqlWhere);
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, map);
		Map<String, Object> tmpMap = (Map<String, Object>) mapList.get(1);
		return tmpMap;

	}

	/*
	 * list 根据CLR_DATE CLR_DATE获取表记录
	 */
	public List<ClrDtlDO> qrylistClrDtlDO(ClrDtlDO whereClrDtlDO, int strIndex, int endIndex) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		if (!StringTool.isNullOrEmpty(whereClrDtlDO.getClrDate())) {
			sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");//
			map.put("WHERE_CLR_DATE", whereClrDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(whereClrDtlDO.getBusiNo())) {
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//
			map.put("WHERE_BUSI_NO", whereClrDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(whereClrDtlDO.getTranTp())) {
			sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");//
			map.put("WHERE_TRAN_TP", whereClrDtlDO.getTranTp());
		}
		
		String limit = "limit " + strIndex + "," + endIndex;
		// 分页
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere + limit);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrDtlDO> ClrDtlDOList = new ArrayList<ClrDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return ClrDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			ClrDtlDOList.add(new ClrDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return ClrDtlDOList;
	}

	/**
	 * 获取待处理的清算记录
	 * 
	 * @param whereClrDtlDO
	 * @return
	 */
	public List<ClrDtlDO> listWaitDealClrDtlDO(ClrDtlDO whereClrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereClrDtlDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereClrDtlDO.getBusiNo());
		sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");// 交易类型
		map.put("WHERE_TRAN_TP", whereClrDtlDO.getTranTp());
		sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 状态
		map.put("WHERE_STAT", whereClrDtlDO.getStat());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrDtlDO> ClrDtlDOList = new ArrayList<ClrDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return ClrDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			ClrDtlDOList.add(new ClrDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return ClrDtlDOList;
	}

	/**
	 * 获取所有非成功状态的明细
	 * 
	 * @param whereClrDtlDO
	 * @return
	 */
	public List<ClrDtlDO> listAllWaitDealClrDtlDO(String clrDate, String busiNo, String tranTp,String toBankTp) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", clrDate);
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", busiNo);
		if(StringTool.isNullOrEmpty(toBankTp)){
			sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");// 交易类型
			map.put("WHERE_TRAN_TP", tranTp);
		}else{
			sqlWhere.append(" AND (TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} OR TRAN_TP=#{WHERE_TRAN_TO_BANK_TP,jdbcType=VARCHAR})");// 交易类型
			map.put("WHERE_TRAN_TP", tranTp);
			map.put("WHERE_TRAN_TO_BANK_TP", toBankTp);

		}
		sqlWhere.append(" AND STAT!=#{WHERE_STAT,jdbcType=VARCHAR} ");// 状态
		map.put("WHERE_STAT", ClrDtlDO.STAT_SUCC);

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
		List<ClrDtlDO> ClrDtlDOList = new ArrayList<ClrDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return ClrDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			ClrDtlDOList.add(new ClrDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return ClrDtlDOList;
	}

	/**
	 * 获取处理非成功的清算记录
	 * 
	 * @param whereClrDtlDO
	 * @return
	 */
	public List<ClrDtlDO> listNotSuccClrDtlDO(ClrDtlDO whereClrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR} ");// 清算日期
		map.put("WHERE_CLR_DATE", whereClrDtlDO.getClrDate());
		sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereClrDtlDO.getBusiNo());
		sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");// 交易类型
		map.put("WHERE_TRAN_TP", whereClrDtlDO.getTranTp());
		sqlWhere.append(" AND STAT!=#{WHERE_STAT,jdbcType=VARCHAR} ");// 非成功状态
		map.put("WHERE_STAT", ClrDtlDO.STAT_SUCC);

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereClrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ClrDtlDO> ClrDtlDOList = new ArrayList<ClrDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return ClrDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			ClrDtlDOList.add(new ClrDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return ClrDtlDOList;
	}

}
