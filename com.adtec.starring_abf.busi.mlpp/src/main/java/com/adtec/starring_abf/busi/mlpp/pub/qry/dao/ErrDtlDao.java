package com.adtec.starring_abf.busi.mlpp.pub.qry.dao;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.qry.entity.ErrDtlDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : ErrDtlDao
 * 功能说明: 差错明细表
 */
public class ErrDtlDao {

	private static final String TABLE_NAME = "T_MLPP_ERR_DTL";

	private static ErrDtlDao inst = null;

	public static synchronized ErrDtlDao getInstance() {

		if (inst == null) {
			inst = new ErrDtlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public ErrDtlDO getErrDtlDO(String clrDate, String origPlatDate, String origPlatSeq) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR}");
		map.put("WHERE_CLR_DATE", clrDate);
		sqlWhere.append(" AND ORIG_PLAT_DATE=#{WHERE_ORIG_PLAT_DATE,jdbcType=VARCHAR}");
		map.put("WHERE_ORIG_PLAT_DATE", origPlatDate);
		sqlWhere.append(" AND ORIG_PLAT_SEQ=#{WHERE_ORIG_PLAT_SEQ,jdbcType=VARCHAR}");
		map.put("WHERE_ORIG_PLAT_SEQ", origPlatSeq);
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
		ErrDtlDO errDtlDO = new ErrDtlDO((Map<String, Object>) resList.get(1));
		return errDtlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertErrDtl(ErrDtlDO errDtlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(errDtlDO.getClrDate())) {// 清算日期
			sqlField.append(" CLR_DATE,");
			sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
			map.put("CLR_DATE", errDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", errDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", errDtlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getOrigPlatDate())) {// 原平台日期
			sqlField.append(" ORIG_PLAT_DATE,");
			sqlVaule.append("#{ORIG_PLAT_DATE,jdbcType=VARCHAR},");
			map.put("ORIG_PLAT_DATE", errDtlDO.getOrigPlatDate());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getOrigPlatSeq())) {// 原平台流水
			sqlField.append(" ORIG_PLAT_SEQ,");
			sqlVaule.append("#{ORIG_PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("ORIG_PLAT_SEQ", errDtlDO.getOrigPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTabName())) {// 差错来源表
			sqlField.append(" TAB_NAME,");
			sqlVaule.append("#{TAB_NAME,jdbcType=VARCHAR},");
			map.put("TAB_NAME", errDtlDO.getTabName());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getRoundNo())) {// 0-无多场次（日终场次）其他-自定义日间场次
			sqlField.append(" ROUND_NO,");
			sqlVaule.append("#{ROUND_NO,jdbcType=VARCHAR},");
			map.put("ROUND_NO", errDtlDO.getRoundNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getStat())) {// 00-未调账01-已调账02-调账失败03-调账超时
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", errDtlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getErrDesc())) {// 差错描述
			sqlField.append(" ERR_DESC,");
			sqlVaule.append("#{ERR_DESC,jdbcType=VARCHAR},");
			map.put("ERR_DESC", errDtlDO.getErrDesc());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getErrGrpStat())) {// 差错组状态
			sqlField.append(" ERR_GRP_STAT,");
			sqlVaule.append("#{ERR_GRP_STAT,jdbcType=VARCHAR},");
			map.put("ERR_GRP_STAT", errDtlDO.getErrGrpStat());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getErrTp())) {// 默认00000，
																// 错。1代表有，2代表无。如12000代表本地有核心无。21000代表本地无核心有。10002代表本地有营销无。第一位代表本地，第二位核心，第3位三方，第4位收单，第5位营销
			sqlField.append(" ERR_TP,");
			sqlVaule.append("#{ERR_TP,jdbcType=VARCHAR},");
			map.put("ERR_TP", errDtlDO.getErrTp());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getErrProcTp())) {// 1-改模型状态为成功2-补核心账3-冲核心账4-人工处理5-改模型状态为失败6-补来帐7-补往帐9-不处理
			sqlField.append(" ERR_PROC_TP,");
			sqlVaule.append("#{ERR_PROC_TP,jdbcType=VARCHAR},");
			map.put("ERR_PROC_TP", errDtlDO.getErrProcTp());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", errDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getPayNo())) {// 缴费号
			sqlField.append(" PAY_NO,");
			sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
			map.put("PAY_NO", errDtlDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getName())) {// 三方客户名称
			sqlField.append(" NAME,");
			sqlVaule.append("#{NAME,jdbcType=VARCHAR},");
			map.put("NAME", errDtlDO.getName());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getOweMonth())) {// 欠费月份
			sqlField.append(" OWE_MONTH,");
			sqlVaule.append("#{OWE_MONTH,jdbcType=VARCHAR},");
			map.put("OWE_MONTH", errDtlDO.getOweMonth());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getAddr())) {// 地址
			sqlField.append(" ADDR,");
			sqlVaule.append("#{ADDR,jdbcType=VARCHAR},");
			map.put("ADDR", errDtlDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getPayTp())) {// 支付类型
			sqlField.append(" PAY_TP,");
			sqlVaule.append("#{PAY_TP,jdbcType=VARCHAR},");
			map.put("PAY_TP", errDtlDO.getPayTp());
		}
		sqlField.append(" AMT,"); // 金额
		sqlVaule.append("#{AMT,jdbcType=DOUBLE},");
		map.put("AMT", errDtlDO.getAmt());
		if (!StringTool.isNullOrEmpty(errDtlDO.getAcct())) {// 支付账号
			sqlField.append(" ACCT,");
			sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
			map.put("ACCT", errDtlDO.getAcct());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getPayBillNo())) {// 缴费账单编号
			sqlField.append(" PAY_BILL_NO,");
			sqlVaule.append("#{PAY_BILL_NO,jdbcType=VARCHAR},");
			map.put("PAY_BILL_NO", errDtlDO.getPayBillNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTfOutAcct())) {// 转出账号
			sqlField.append(" TF_OUT_ACCT,");
			sqlVaule.append("#{TF_OUT_ACCT,jdbcType=VARCHAR},");
			map.put("TF_OUT_ACCT", errDtlDO.getTfOutAcct());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTfOutAcctName())) {// 转出账户名称
			sqlField.append(" TF_OUT_ACCT_NAME,");
			sqlVaule.append("#{TF_OUT_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("TF_OUT_ACCT_NAME", errDtlDO.getTfOutAcctName());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTfOutBank())) {// 转出行号
			sqlField.append(" TF_OUT_BANK,");
			sqlVaule.append("#{TF_OUT_BANK,jdbcType=VARCHAR},");
			map.put("TF_OUT_BANK", errDtlDO.getTfOutBank());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTfInAcct())) {// 转入账号
			sqlField.append(" TF_IN_ACCT,");
			sqlVaule.append("#{TF_IN_ACCT,jdbcType=VARCHAR},");
			map.put("TF_IN_ACCT", errDtlDO.getTfInAcct());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTfInAcctName())) {// 转入账户名称
			sqlField.append(" TF_IN_ACCT_NAME,");
			sqlVaule.append("#{TF_IN_ACCT_NAME,jdbcType=VARCHAR},");
			map.put("TF_IN_ACCT_NAME", errDtlDO.getTfInAcctName());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTfInBank())) {// 转入行号
			sqlField.append(" TF_IN_BANK,");
			sqlVaule.append("#{TF_IN_BANK,jdbcType=VARCHAR},");
			map.put("TF_IN_BANK", errDtlDO.getTfInBank());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getReqHostDate())) {// 调账请求核心日期
			sqlField.append(" REQ_HOST_DATE,");
			sqlVaule.append("#{REQ_HOST_DATE,jdbcType=VARCHAR},");
			map.put("REQ_HOST_DATE", errDtlDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getReqHostSeq())) {// 调账请求核心流水
			sqlField.append(" REQ_HOST_SEQ,");
			sqlVaule.append("#{REQ_HOST_SEQ,jdbcType=VARCHAR},");
			map.put("REQ_HOST_SEQ", errDtlDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getOthDate())) {// 调账请求三方日期
			sqlField.append(" OTH_DATE,");
			sqlVaule.append("#{OTH_DATE,jdbcType=VARCHAR},");
			map.put("OTH_DATE", errDtlDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getOthSeq())) {// 调账请求三方流水
			sqlField.append(" OTH_SEQ,");
			sqlVaule.append("#{OTH_SEQ,jdbcType=VARCHAR},");
			map.put("OTH_SEQ", errDtlDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getTlrNo())) {// 调账柜员
			sqlField.append(" TLR_NO,");
			sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
			map.put("TLR_NO", errDtlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getBrch())) {// 调账机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", errDtlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getRuleId())) {// 规则ID
			sqlField.append(" RULE_ID,");
			sqlVaule.append("#{RULE_ID,jdbcType=VARCHAR},");
			map.put("RULE_ID", errDtlDO.getRuleId());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getLockStat())) {// Y-锁定N-未锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", errDtlDO.getLockStat());
		}
		sqlField.append(" PROC_NUM,"); // 每次锁定记录时增加1更新下一步状态时，重置为0
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", errDtlDO.getProcNum());
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(errDtlDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", errDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", errDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getCompNo())) {// 通过组件号获取模型对应差错处理服务名配置
			sqlField.append(" COMP_NO,");
			sqlVaule.append("#{COMP_NO,jdbcType=VARCHAR},");
			map.put("COMP_NO", errDtlDO.getCompNo());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", errDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", errDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", errDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(errDtlDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", errDtlDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "errDtlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, errDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateErrDtl(ErrDtlDO uptErrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		sqlWhere.append(" WHERE CLR_DATE=#{WHERE_CLR_DATE,jdbcType=VARCHAR}");
		map.put("WHERE_CLR_DATE", uptErrDtlDO.getClrDate());
		sqlWhere.append(" AND ORIG_PLAT_DATE=#{WHERE_ORIG_PLAT_DATE,jdbcType=VARCHAR}");
		map.put("WHERE_ORIG_PLAT_DATE", uptErrDtlDO.getOrigPlatDate());
		sqlWhere.append(" AND ORIG_PLAT_SEQ=#{WHERE_ORIG_PLAT_SEQ,jdbcType=VARCHAR}");
		map.put("WHERE_ORIG_PLAT_SEQ", uptErrDtlDO.getOrigPlatSeq());

		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getClrDate())) { // 清算日期
			sqlUpdate.append(", CLR_DATE=#{CLR_DATE,jdbcType=VARCHAR}");
			map.put("CLR_DATE", uptErrDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getBusiNo())) { // 业务编号
			sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
			map.put("BUSI_NO", uptErrDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptErrDtlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getOrigPlatDate())) { // 原平台日期
			sqlUpdate.append(", ORIG_PLAT_DATE=#{ORIG_PLAT_DATE,jdbcType=VARCHAR}");
			map.put("ORIG_PLAT_DATE", uptErrDtlDO.getOrigPlatDate());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getOrigPlatSeq())) { // 原平台流水
			sqlUpdate.append(", ORIG_PLAT_SEQ=#{ORIG_PLAT_SEQ,jdbcType=VARCHAR}");
			map.put("ORIG_PLAT_SEQ", uptErrDtlDO.getOrigPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTabName())) { // 差错来源表
			sqlUpdate.append(", TAB_NAME=#{TAB_NAME,jdbcType=VARCHAR}");
			map.put("TAB_NAME", uptErrDtlDO.getTabName());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getRoundNo())) { // 0-无多场次（日终场次）其他-自定义日间场次
			sqlUpdate.append(", ROUND_NO=#{ROUND_NO,jdbcType=VARCHAR}");
			map.put("ROUND_NO", uptErrDtlDO.getRoundNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getStat())) { // 00-未调账01-已调账02-调账失败03-调账超时
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptErrDtlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getErrDesc())) { // 差错描述
			sqlUpdate.append(", ERR_DESC=#{ERR_DESC,jdbcType=VARCHAR}");
			map.put("ERR_DESC", uptErrDtlDO.getErrDesc());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getErrGrpStat())) { // 差错组状态
			sqlUpdate.append(", ERR_GRP_STAT=#{ERR_GRP_STAT,jdbcType=VARCHAR}");
			map.put("ERR_GRP_STAT", uptErrDtlDO.getErrGrpStat());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getErrTp())) { // 默认00000，
																	// 错。1代表有，2代表无。如12000代表本地有核心无。21000代表本地无核心有。10002代表本地有营销无。第一位代表本地，第二位核心，第3位三方，第4位收单，第5位营销
			sqlUpdate.append(", ERR_TP=#{ERR_TP,jdbcType=VARCHAR}");
			map.put("ERR_TP", uptErrDtlDO.getErrTp());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getErrProcTp())) { // 1-改模型状态为成功2-补核心账3-冲核心账4-人工处理5-改模型状态为失败6-补来帐7-补往帐9-不处理
			sqlUpdate.append(", ERR_PROC_TP=#{ERR_PROC_TP,jdbcType=VARCHAR}");
			map.put("ERR_PROC_TP", uptErrDtlDO.getErrProcTp());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptErrDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getPayNo())) { // 缴费号
			sqlUpdate.append(", PAY_NO=#{PAY_NO,jdbcType=VARCHAR}");
			map.put("PAY_NO", uptErrDtlDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getName())) { // 三方客户名称
			sqlUpdate.append(", NAME=#{NAME,jdbcType=VARCHAR}");
			map.put("NAME", uptErrDtlDO.getName());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getOweMonth())) { // 欠费月份
			sqlUpdate.append(", OWE_MONTH=#{OWE_MONTH,jdbcType=VARCHAR}");
			map.put("OWE_MONTH", uptErrDtlDO.getOweMonth());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getAddr())) { // 地址
			sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
			map.put("ADDR", uptErrDtlDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getPayTp())) { // 支付类型
			sqlUpdate.append(", PAY_TP=#{PAY_TP,jdbcType=VARCHAR}");
			map.put("PAY_TP", uptErrDtlDO.getPayTp());
		}
		if (uptErrDtlDO.getAmt() > 0.001) {// 金额
			sqlUpdate.append(", AMT=#{AMT,jdbcType=DOUBLE}");
			map.put("AMT", uptErrDtlDO.getAmt());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getAcct())) { // 支付账号
			sqlUpdate.append(", ACCT=#{ACCT,jdbcType=VARCHAR}");
			map.put("ACCT", uptErrDtlDO.getAcct());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getPayBillNo())) { // 缴费账单编号
			sqlUpdate.append(", PAY_BILL_NO=#{PAY_BILL_NO,jdbcType=VARCHAR}");
			map.put("PAY_BILL_NO", uptErrDtlDO.getPayBillNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTfOutAcct())) { // 转出账号
			sqlUpdate.append(", TF_OUT_ACCT=#{TF_OUT_ACCT,jdbcType=VARCHAR}");
			map.put("TF_OUT_ACCT", uptErrDtlDO.getTfOutAcct());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTfOutAcctName())) { // 转出账户名称
			sqlUpdate.append(", TF_OUT_ACCT_NAME=#{TF_OUT_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("TF_OUT_ACCT_NAME", uptErrDtlDO.getTfOutAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTfOutBank())) { // 转出行号
			sqlUpdate.append(", TF_OUT_BANK=#{TF_OUT_BANK,jdbcType=VARCHAR}");
			map.put("TF_OUT_BANK", uptErrDtlDO.getTfOutBank());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTfInAcct())) { // 转入账号
			sqlUpdate.append(", TF_IN_ACCT=#{TF_IN_ACCT,jdbcType=VARCHAR}");
			map.put("TF_IN_ACCT", uptErrDtlDO.getTfInAcct());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTfInAcctName())) { // 转入账户名称
			sqlUpdate.append(", TF_IN_ACCT_NAME=#{TF_IN_ACCT_NAME,jdbcType=VARCHAR}");
			map.put("TF_IN_ACCT_NAME", uptErrDtlDO.getTfInAcctName());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTfInBank())) { // 转入行号
			sqlUpdate.append(", TF_IN_BANK=#{TF_IN_BANK,jdbcType=VARCHAR}");
			map.put("TF_IN_BANK", uptErrDtlDO.getTfInBank());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getReqHostDate())) { // 调账请求核心日期
			sqlUpdate.append(", REQ_HOST_DATE=#{REQ_HOST_DATE,jdbcType=VARCHAR}");
			map.put("REQ_HOST_DATE", uptErrDtlDO.getReqHostDate());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getReqHostSeq())) { // 调账请求核心流水
			sqlUpdate.append(", REQ_HOST_SEQ=#{REQ_HOST_SEQ,jdbcType=VARCHAR}");
			map.put("REQ_HOST_SEQ", uptErrDtlDO.getReqHostSeq());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getOthDate())) { // 调账请求三方日期
			sqlUpdate.append(", OTH_DATE=#{OTH_DATE,jdbcType=VARCHAR}");
			map.put("OTH_DATE", uptErrDtlDO.getOthDate());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getOthSeq())) { // 调账请求三方流水
			sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
			map.put("OTH_SEQ", uptErrDtlDO.getOthSeq());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getTlrNo())) { // 调账柜员
			sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
			map.put("TLR_NO", uptErrDtlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getBrch())) { // 调账机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptErrDtlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getRuleId())) { // 规则ID
			sqlUpdate.append(", RULE_ID=#{RULE_ID,jdbcType=VARCHAR}");
			map.put("RULE_ID", uptErrDtlDO.getRuleId());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getLockStat())) { // Y-锁定N-未锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptErrDtlDO.getLockStat());
		}
		if (uptErrDtlDO.getProcNum() > 0) {// 每次锁定记录时增加1更新下一步状态时，重置为0
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptErrDtlDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptErrDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptErrDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getCompNo())) { // 通过组件号获取模型对应差错处理服务名配置
			sqlUpdate.append(", COMP_NO=#{COMP_NO,jdbcType=VARCHAR}");
			map.put("COMP_NO", uptErrDtlDO.getCompNo());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptErrDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptErrDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptErrDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptErrDtlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptErrDtlDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptErrDtlDO.toString());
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
	public List<ErrDtlDO> getErrDtlList(ErrDtlDO whereErrDtlDO, String strDate, String endDate, int strIndex,
										int pageSize, String busiNoList) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		String busiNo = whereErrDtlDO.getBusiNo();

		//全部查询时需要判断busiNos个数
		if(StringTool.isNullOrEmpty(busiNo)){
			//按照busiNos查询
			if(!StringTool.isNullOrEmpty(busiNoList)){
				String[] busiNos = busiNoList.split(";");
				sqlWhere.append(" WHERE BUSI_NO IN (");
				int i = 0;
				for (String item : busiNos) {
					sqlWhere.append("#{WHERE_BUSI_NO").append(++i).append(",jdbcType=VARCHAR},");
					map.put("WHERE_BUSI_NO" + i, item);
				}
				sqlWhere.deleteCharAt(sqlWhere.length() - 1);
				sqlWhere.append(")");
			}else{
				sqlWhere.append(" WHERE 1=1");
			}
		}else{
			sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR}");
			map.put("WHERE_BUSI_NO", busiNo);
		}

		sqlWhere.append(" AND CLR_DATE >=#{WHERE_START_DATE,jdbcType=VARCHAR} ");// 开始时间
		map.put("WHERE_START_DATE", strDate);
		sqlWhere.append(" AND CLR_DATE <=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 结束时间
		map.put("WHERE_END_DATE", endDate);
		if (!StringTool.isNullOrEmpty(whereErrDtlDO.getStat()) && !"AA".equals(whereErrDtlDO.getStat())) {
			sqlWhere.append(" AND  STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// AA-全部00-未调账01-已调账02-调账失败03-调账超时
			map.put("WHERE_STAT", whereErrDtlDO.getStat());
		}
		// 分页处理
		sqlWhere.append(" limit ").append(strIndex).append(",").append(pageSize);
		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereErrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ErrDtlDO> errDtlDOList = new ArrayList<ErrDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return errDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			errDtlDOList.add(new ErrDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return errDtlDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteErrDtlDO(ErrDtlDO whereErrDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereErrDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<ErrDtlDO> errDtlDOList = new ArrayList<ErrDtlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	public Map<String, Object> countErrDtlList(ErrDtlDO whereErrDtlDO, String strDate, String endDate, String busiNoList) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();
		String busiNo = whereErrDtlDO.getBusiNo();

		//全部查询时需要判断busiNos个数
		if(StringTool.isNullOrEmpty(busiNo)){
			//按照busiNos查询
			if(!StringTool.isNullOrEmpty(busiNoList)){
				String[] busiNos = busiNoList.split(";");
				sqlWhere.append(" WHERE BUSI_NO IN (");
				int i = 0;
				for (String item : busiNos) {
					sqlWhere.append("#{WHERE_BUSI_NO").append(++i).append(",jdbcType=VARCHAR},");
					map.put("WHERE_BUSI_NO" + i, item);
				}
				sqlWhere.deleteCharAt(sqlWhere.length() - 1);
				sqlWhere.append(")");
			}else{
				sqlWhere.append(" WHERE 1=1");
			}
		}else{
			sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR}");
			map.put("WHERE_BUSI_NO", busiNo);
		}

		sqlWhere.append(" AND CLR_DATE >=#{WHERE_START_DATE,jdbcType=VARCHAR} ");// 开始时间
		map.put("WHERE_START_DATE", strDate);
		sqlWhere.append(" AND CLR_DATE <=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 结束时间
		map.put("WHERE_END_DATE", endDate);
		if (!StringTool.isNullOrEmpty(whereErrDtlDO.getStat()) && !"AA".equals(whereErrDtlDO.getStat())) {
			sqlWhere.append(" AND  STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// AA-全部00-未调账01-已调账02-调账失败03-调账超时
			map.put("WHERE_STAT", whereErrDtlDO.getStat());
		}


		String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM %s %s ", TABLE_NAME, sqlWhere.toString());

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereErrDtlDO.toString());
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
}
