package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkConst;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.DctChkDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : DctChkDtlDao
 * 功能说明: 营销对账明细表
 */
public class DctChkDtlDao {

	private static final String TABLE_NAME = "T_MLPP_DCT_CHK_DTL";

	private static DctChkDtlDao inst = null;

	public static synchronized DctChkDtlDao getInstance() {

		if (inst == null) {
			inst = new DctChkDtlDao();
		}
		return inst;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertDctChkDtl(DctChkDtlDO dctChkDtlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "(";

		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getChkDate())) {// 对账日期
			sqlField.append(" CHK_DATE,");
			sqlVaule.append("#{CHK_DATE,jdbcType=VARCHAR},");
			map.put("CHK_DATE", dctChkDtlDO.getChkDate());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getChkStat())) {// 对账日期
			sqlField.append(" CHK_STAT,");
			sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
			map.put("CHK_STAT", dctChkDtlDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", dctChkDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getUserNo())) {// 用户号
			sqlField.append(" USER_NO,");
			sqlVaule.append("#{USER_NO,jdbcType=VARCHAR},");
			map.put("USER_NO", dctChkDtlDO.getUserNo());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getOrdNo())) {// 订单号
			sqlField.append(" ORD_NO,");
			sqlVaule.append("#{ORD_NO,jdbcType=VARCHAR},");
			map.put("ORD_NO", dctChkDtlDO.getOrdNo());
		}
		sqlField.append(" TRAN_AMT,"); // 交易金额
		sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
		map.put("TRAN_AMT", dctChkDtlDO.getTranAmt());
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getTranTp())) {// 1-核销，2-冲正
			sqlField.append(" TRAN_TP,");
			sqlVaule.append("#{TRAN_TP,jdbcType=VARCHAR},");
			map.put("TRAN_TP", dctChkDtlDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getStat())) {// 0-处理中，1-成功，2-失败
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", dctChkDtlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getUserName())) {// 用户名称
			sqlField.append(" USER_NAME,");
			sqlVaule.append("#{USER_NAME,jdbcType=VARCHAR},");
			map.put("USER_NAME", dctChkDtlDO.getUserName());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getTranDate())) {// 交易日期
			sqlField.append(" TRAN_DATE,");
			sqlVaule.append("#{TRAN_DATE,jdbcType=VARCHAR},");
			map.put("TRAN_DATE", dctChkDtlDO.getTranDate());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getTranTime())) {// 交易时间
			sqlField.append(" TRAN_TIME,");
			sqlVaule.append("#{TRAN_TIME,jdbcType=VARCHAR},");
			map.put("TRAN_TIME", dctChkDtlDO.getTranTime());
		} else {
			sqlField.append(" TRAN_TIME,");
			sqlVaule.append("#{TRAN_TIME,jdbcType=VARCHAR},");
			map.put("TRAN_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctId())) {// 用户获取的权益唯一id
			sqlField.append(" DCT_ID,");
			sqlVaule.append("#{DCT_ID,jdbcType=VARCHAR},");
			map.put("DCT_ID", dctChkDtlDO.getDctId());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctRelId())) {// 优惠关联信息编号
			sqlField.append(" DCT_REL_ID,");
			sqlVaule.append("#{DCT_REL_ID,jdbcType=VARCHAR},");
			map.put("DCT_REL_ID", dctChkDtlDO.getDctRelId());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctName())) {// 优惠名称
			sqlField.append(" DCT_NAME,");
			sqlVaule.append("#{DCT_NAME,jdbcType=VARCHAR},");
			map.put("DCT_NAME", dctChkDtlDO.getDctName());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctTp())) {// 10-商户支付支付优惠活动,11-本行卡支付优惠活动,20-优惠券,30-通用体验金,40-专属体验金
			sqlField.append(" DCT_TP,");
			sqlVaule.append("#{DCT_TP,jdbcType=VARCHAR},");
			map.put("DCT_TP", dctChkDtlDO.getDctTp());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctSubTp())) {// 优惠子类型
			sqlField.append(" DCT_SUB_TP,");
			sqlVaule.append("#{DCT_SUB_TP,jdbcType=VARCHAR},");
			map.put("DCT_SUB_TP", dctChkDtlDO.getDctSubTp());
		}
		sqlField.append(" DCT_NUM,"); // 红包优惠金额、卡券使用数量、活动数量存1
		sqlVaule.append("#{DCT_NUM,jdbcType=DOUBLE},");
		map.put("DCT_NUM", dctChkDtlDO.getDctNum());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", dctChkDtlDO.getDctAmt());
		sqlField.append(" DCT_QTA,"); // 优惠额度
		sqlVaule.append("#{DCT_QTA,jdbcType=DOUBLE},");
		map.put("DCT_QTA", dctChkDtlDO.getDctQta());

		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctPrizId())) {// 奖励id
			sqlField.append(" DCT_PRIZ_ID,");
			sqlVaule.append("#{DCT_PRIZ_ID,jdbcType=VARCHAR},");
			map.put("DCT_PRIZ_ID", dctChkDtlDO.getDctPrizId());
		}

		sqlField.append(" DCT_BANK_AMT,"); // 银行补贴金额
		sqlVaule.append("#{DCT_BANK_AMT,jdbcType=DOUBLE},");
		map.put("DCT_BANK_AMT", dctChkDtlDO.getDctBankAmt());
		sqlField.append(" DCT_MERT_AMT,"); // 商户补贴金额
		sqlVaule.append("#{DCT_MERT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_MERT_AMT", dctChkDtlDO.getDctMertAmt());

		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctBankPart())) {
			sqlField.append(" DCT_BANK_PART,");
			sqlVaule.append("#{DCT_BANK_PART,jdbcType=VARCHAR},");
			map.put("DCT_BANK_PART", dctChkDtlDO.getDctBankPart());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctMertPart())) {
			sqlField.append(" DCT_MERT_PART,");
			sqlVaule.append("#{DCT_MERT_PART,jdbcType=VARCHAR},");
			map.put("DCT_MERT_PART", dctChkDtlDO.getDctMertPart());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDctShareTp())) {
			sqlField.append(" DCT_SHARE_TP,");
			sqlVaule.append("#{DCT_SHARE_TP,jdbcType=VARCHAR},");
			map.put("DCT_SHARE_TP", dctChkDtlDO.getDctShareTp());
		}

		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getBusiNo())) {
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", dctChkDtlDO.getBusiNo());
		}

		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", dctChkDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", dctChkDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", dctChkDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(dctChkDtlDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", dctChkDtlDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "dctChkDtlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, dctChkDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateDctChkDtl(DctChkDtlDO uptDctChkDtlDO, DctChkDtlDO whereDctChkDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE ORD_NO=#{WHERE_ORD_NO,jdbcType=VARCHAR} ");// 订单号
		map.put("WHERE_ORD_NO", whereDctChkDtlDO.getOrdNo());
		sqlWhere.append(" AND TRAN_DATE=#{WHERE_TRAN_DATE,jdbcType=VARCHAR} ");// 交易日期
		map.put("WHERE_TRAN_DATE", whereDctChkDtlDO.getTranDate());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getChkDate())) { // 对账日期
			sqlUpdate.append(", CHK_DATE=#{CHK_DATE,jdbcType=VARCHAR}");
			map.put("CHK_DATE", uptDctChkDtlDO.getChkDate());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getChkStat())) { // 对账日期
			sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
			map.put("CHK_STAT", uptDctChkDtlDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptDctChkDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getUserNo())) { // 用户号
			sqlUpdate.append(", USER_NO=#{USER_NO,jdbcType=VARCHAR}");
			map.put("USER_NO", uptDctChkDtlDO.getUserNo());
		}
		if (uptDctChkDtlDO.getTranAmt() > 0.001) {// 交易金额
			sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
			map.put("TRAN_AMT", uptDctChkDtlDO.getTranAmt());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getTranTp())) { // 1-核销，2-冲正
			sqlUpdate.append(", TRAN_TP=#{TRAN_TP,jdbcType=VARCHAR}");
			map.put("TRAN_TP", uptDctChkDtlDO.getTranTp());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getStat())) { // 0-处理中，1-成功，2-失败
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptDctChkDtlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getUserName())) { // 用户名称
			sqlUpdate.append(", USER_NAME=#{USER_NAME,jdbcType=VARCHAR}");
			map.put("USER_NAME", uptDctChkDtlDO.getUserName());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getTranTime())) { // 交易时间
			sqlUpdate.append(", TRAN_TIME=#{TRAN_TIME,jdbcType=VARCHAR}");
			map.put("TRAN_TIME", uptDctChkDtlDO.getTranTime());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getDctRelId())) { // 优惠关联信息编号
			sqlUpdate.append(", DCT_REL_ID=#{DCT_REL_ID,jdbcType=VARCHAR}");
			map.put("DCT_REL_ID", uptDctChkDtlDO.getDctRelId());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getDctName())) { // 优惠名称
			sqlUpdate.append(", DCT_NAME=#{DCT_NAME,jdbcType=VARCHAR}");
			map.put("DCT_NAME", uptDctChkDtlDO.getDctName());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getDctTp())) { // 10-商户支付支付优惠活动,11-本行卡支付优惠活动,20-优惠券,30-通用体验金,40-专属体验金
			sqlUpdate.append(", DCT_TP=#{DCT_TP,jdbcType=VARCHAR}");
			map.put("DCT_TP", uptDctChkDtlDO.getDctTp());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getDctSubTp())) { // 优惠子类型
			sqlUpdate.append(", DCT_SUB_TP=#{DCT_SUB_TP,jdbcType=VARCHAR}");
			map.put("DCT_SUB_TP", uptDctChkDtlDO.getDctSubTp());
		}
		if (uptDctChkDtlDO.getDctNum() > 0.001) {// 红包优惠金额、卡券使用数量、活动数量存1
			sqlUpdate.append(", DCT_NUM=#{DCT_NUM,jdbcType=DOUBLE}");
			map.put("DCT_NUM", uptDctChkDtlDO.getDctNum());
		}
		if (uptDctChkDtlDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptDctChkDtlDO.getDctAmt());
		}
		if (uptDctChkDtlDO.getDctQta() > 0.001) {// 优惠额度
			sqlUpdate.append(", DCT_QTA=#{DCT_QTA,jdbcType=DOUBLE}");
			map.put("DCT_QTA", uptDctChkDtlDO.getDctQta());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getDctPrizId())) { // 奖励id
			sqlUpdate.append(", DCT_PRIZ_ID=#{DCT_PRIZ_ID,jdbcType=VARCHAR}");
			map.put("DCT_PRIZ_ID", uptDctChkDtlDO.getDctPrizId());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptDctChkDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptDctChkDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptDctChkDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptDctChkDtlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptDctChkDtlDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptDctChkDtlDO.toString());
			TrcLog.info(logFile, whereDctChkDtlDO.toString());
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
	public List<DctChkDtlDO> listDctChkDtlDO(DctChkDtlDO whereDctChkDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 1-核销，2-冲正
		map.put("WHERE_CHK_DATE", whereDctChkDtlDO.getChkDate());

		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getChkStat())) {
			sqlWhere.append(" AND CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 1-核销，2-冲正
			map.put("WHERE_CHK_STAT", whereDctChkDtlDO.getChkStat());
		}

		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 0-处理中，1-成功，2-失败
			map.put("WHERE_STAT", whereDctChkDtlDO.getStat());
		}

		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getDctId())) {
			sqlWhere.append(" AND DCT_ID=#{WHERE_DCT_ID,jdbcType=VARCHAR} ");// 0-处理中，1-成功，2-失败
			map.put("WHERE_DCT_ID", whereDctChkDtlDO.getDctId());
		}

		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getOrdNo())) {
			sqlWhere.append(" AND ORD_NO=#{WHERE_ORD_NO,jdbcType=VARCHAR} ");// 0-处理中，1-成功，2-失败
			map.put("WHERE_ORD_NO", whereDctChkDtlDO.getOrdNo());
		}

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereDctChkDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<DctChkDtlDO> dctChkDtlDOList = new ArrayList<DctChkDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return dctChkDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			dctChkDtlDOList.add(new DctChkDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return dctChkDtlDOList;
	}

	/*
	 * list获取表记录
	 */
	public List<String> listDistinctDctChkDtlDO(DctChkDtlDO whereDctChkDtlDO, String busiNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");// 1-核销，2-冲正
		map.put("WHERE_CHK_DATE", whereDctChkDtlDO.getChkDate());
		sqlWhere.append(" AND CHK_STAT!=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 1-核销，2-冲正
		map.put("WHERE_CHK_STAT", ChkConst.CHK_STAT_NOT_EFFECT);

//		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getChkStat())) {
//			sqlWhere.append(" AND CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");// 1-核销，2-冲正
//			map.put("WHERE_CHK_STAT", whereDctChkDtlDO.getChkStat());
//		}
//
//		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getStat())) {
//			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 0-处理中，1-成功，2-失败
//			map.put("WHERE_STAT", whereDctChkDtlDO.getStat());
//		}
//
//		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getDctId())) {
//			sqlWhere.append(" AND DCT_ID=#{WHERE_DCT_ID,jdbcType=VARCHAR} ");// 0-处理中，1-成功，2-失败
//			map.put("WHERE_DCT_ID", whereDctChkDtlDO.getDctId());
//		}
//
//		if (!StringTool.isNullOrEmpty(whereDctChkDtlDO.getOrdNo())) {
//			sqlWhere.append(" AND ORD_NO=#{WHERE_ORD_NO,jdbcType=VARCHAR} ");// 0-处理中，1-成功，2-失败
//			map.put("WHERE_ORD_NO", whereDctChkDtlDO.getOrdNo());
//		}

//		if (!StringTool.isNullOrEmpty(busiNo)) {
//			sqlWhere.append(" AND (ORD_NO, DCT_ID) IN (SELECT ORD_NO, DCT_ID FROM T_MLPP_DCT_BOOK WHERE PLAT_DATE='")
//					.append(whereDctChkDtlDO.getChkDate()).append("' AND BUSI_NO='").append(busiNo).append("' AND PLAT_SEQ NOT IN ("
//							+ "SELECT PLAT_SEQ FROM T_MLPP_BOOK WHERE PLAT_DATE=#{WHERE_MLPP_PLAT_DATE,jdbcType=VARCHAR} AND TRAN_STAT ={WHERE_MLPP_TRAN_STAT,jdbcType=VARCHAR} AND BUSI_NO={WHERE_MLPP_BUSI_NO,jdbcType=VARCHAR}))");
//			map.put("WHERE_MLPP_PLAT_DATE", whereDctChkDtlDO.getChkDate());
//			map.put("WHERE_MLPP_BUSI_NO", busiNo);
//			map.put("WHERE_MLPP_TRAN_STAT", BookDOConst.TRAN_STAT_SUCC);
//		}
		
		if (!StringTool.isNullOrEmpty(busiNo)) {
			sqlWhere.append(" AND (ORD_NO, DCT_ID) IN (SELECT ORD_NO, DCT_ID FROM T_MLPP_DCT_BOOK WHERE PLAT_DATE='")
					.append(whereDctChkDtlDO.getChkDate()).append("' AND BUSI_NO='").append(busiNo).append("' AND PLAT_SEQ NOT IN (SELECT PLAT_SEQ FROM T_MLPP_BOOK WHERE PLAT_DATE='").append(whereDctChkDtlDO.getChkDate()).append("' AND TRAN_STAT ='01' AND BUSI_NO='").append(busiNo).append("'))");
		}

		String sql = String.format("SELECT DISTINCT ORD_NO FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			TrcLog.info(logFile, "%s", sql);
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereDctChkDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<String> ordNoList = new ArrayList<String>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return ordNoList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			Map<String, Object> rstMap = (Map<String, Object>) resList.get(iNum + 1);
			ordNoList.add((String) rstMap.get("ORD_NO"));
		}
		return ordNoList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteDctChkDtlDO(String chkDate, String busiNo) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");
		map.put("WHERE_CHK_DATE", chkDate);
		if(!StringTool.isNullOrEmpty(busiNo)){
			sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_BUSI_NO", busiNo);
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
		int rec = (int) resList.get(0);
		return rec;
	}
}
