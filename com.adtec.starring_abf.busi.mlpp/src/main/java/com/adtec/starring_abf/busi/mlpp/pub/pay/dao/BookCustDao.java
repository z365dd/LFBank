package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookCustDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import java.util.HashMap;
import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : BookCustDao
 * 功能说明: 客户缴费记录表
 */
public class BookCustDao {

	private static final String TABLE_NAME = "T_MLPP_BOOK_CUST";

	private static BookCustDao inst = null;

	public static synchronized BookCustDao getInstance() {

		if (inst == null) {
			inst = new BookCustDao();
		}
		return inst;
	}

	/**
	 * 根据商户类型、商户号查询所有商户信息
	 * @param busiTp
	 * @param custNo
	 * @param busiNo
	 * @param payNo
	 * @return
	 */
	public List<BookCustDO> getCustPayList(String busiTp, String custNo, String openId, String busiNo, String payNo) {
		String logFile = PubUtil.getLogFile();
		List<BookCustDO> list = new ArrayList<BookCustDO>();

		StringBuilder sb = new StringBuilder();
		sb.append(
				"SELECT A.BUSI_NO, A.BUSI_NAME, A.BUSI_TP,A.CUST_NO, A.PAY_NO,A.CUST_NAME, A.ADDR, A.PLAT_DATE, A.ACCT,A.SIGN_PAT, B.SIGN_STAT, B.SIGN_DATE, B.ACCT AS SIGN_ACCT, B.ACCT_NAME "
						+ " FROM T_MLPP_BOOK_CUST A LEFT JOIN T_FSIGN_CUST_SIGN B ON A.ACCT=B.ACCT AND A.PAY_NO||'_'||A.ACCT=B.SIGN_PROT_NO WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(busiTp)) {
			sb.append(" AND A.BUSI_TP ='").append(busiTp).append("'");
		}
        //如果客户号和开户id都上送 根据这两个条件并列查询
        if(!StringTool.isNullOrEmpty(custNo) && !StringTool.isNullOrEmpty(openId)){
            sb.append(" AND (A.CUST_NO='").append(custNo).append("' OR A.CUST_NO='").append(openId).append("')");
        }else{
            custNo = StringTool.isNullOrEmpty(custNo) ? openId : custNo;
            if (!StringTool.isNullOrEmpty(custNo)) {
                sb.append(" AND A.CUST_NO='").append(custNo).append("'");
            }
        }


		if (!StringTool.isNullOrEmpty(busiNo)) {
			sb.append(" AND A.BUSI_NO='").append(busiNo).append("'");
		}

		if (!StringTool.isNullOrEmpty(payNo)) {
			sb.append(" AND A.PAY_NO='").append(payNo).append("'");
		}

		sb.append(" ORDER BY A.LAST_UPT_TIME DESC");
		String sql = sb.toString();
		int rec = 0;
		try {
			rec = DBUtil.executeSelect(sql, TABLE_NAME);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}

		for (int i = 0; i < rec; i++) {
			list.add(new BookCustDO(i));
		}
		return list;
	}

	public List<BookCustDO> getCustPayListNew(String busiTp, String custNo, String busiNo, String payNo) {
		String logFile = PubUtil.getLogFile();
		List<BookCustDO> list = new ArrayList<BookCustDO>();

		StringBuilder sb = new StringBuilder();
		sb.append(
				"SELECT A.BUSI_NO, A.BUSI_NAME, A.BUSI_TP,A.CUST_NO, A.PAY_NO,A.CUST_NAME, A.ADDR, A.PLAT_DATE, A.ACCT,A.SIGN_PAT "
						+ " FROM T_MLPP_BOOK_CUST A  WHERE 1=1 ");
		if (!StringTool.isNullOrEmpty(busiTp)) {
			sb.append(" AND A.BUSI_TP ='").append(busiTp).append("'");
		}
		if (!StringTool.isNullOrEmpty(custNo)) {
			sb.append(" AND A.CUST_NO='").append(custNo).append("'");
		}

		if (!StringTool.isNullOrEmpty(busiNo)) {
			sb.append(" AND A.BUSI_NO='").append(busiNo).append("'");
		}

		if (!StringTool.isNullOrEmpty(payNo)) {
			sb.append(" AND A.PAY_NO='").append(payNo).append("'");
		}

		sb.append(" ORDER BY A.BUSI_NO DESC, A.PLAT_DATE DESC,A.LAST_UPT_TIME DESC");
		String sql = sb.toString();
		int rec = 0;
		try {
			rec = DBUtil.executeSelect(sql, TABLE_NAME);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}

		for (int i = 0; i < rec; i++) {
			list.add(new BookCustDO(i));
		}
		return list;
	}

	/*
	 * get获取表记录
	 */
	public BookCustDO getBookCustDO(BookCustDO whereBookCustDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBookCustDO.getBusiNo());
		sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 核心客户号
		map.put("WHERE_CUST_NO", whereBookCustDO.getCustNo());
		sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
		map.put("WHERE_PAY_NO", whereBookCustDO.getPayNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookCustDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		BookCustDO bookCustDO = new BookCustDO((Map<String, Object>) resList.get(1));
		return bookCustDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertBookCust(BookCustDO bookCustDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(bookCustDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", bookCustDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", bookCustDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getBusiTp())) {// 业务类型
			sqlField.append(" BUSI_TP,");
			sqlVaule.append("#{BUSI_TP,jdbcType=VARCHAR},");
			map.put("BUSI_TP", bookCustDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getTranCode())) {// 交易代码
			sqlField.append(" TRAN_CODE,");
			sqlVaule.append("#{TRAN_CODE,jdbcType=VARCHAR},");
			map.put("TRAN_CODE", bookCustDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getCustNo())) {// 核心客户号
			sqlField.append(" CUST_NO,");
			sqlVaule.append("#{CUST_NO,jdbcType=VARCHAR},");
			map.put("CUST_NO", bookCustDO.getCustNo());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getPayNo())) {// 缴费号
			sqlField.append(" PAY_NO,");
			sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
			map.put("PAY_NO", bookCustDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getCustName())) {// 客户名称
			sqlField.append(" CUST_NAME,");
			sqlVaule.append("#{CUST_NAME,jdbcType=VARCHAR},");
			map.put("CUST_NAME", bookCustDO.getCustName());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getAddr())) {// 地址
			sqlField.append(" ADDR,");
			sqlVaule.append("#{ADDR,jdbcType=VARCHAR},");
			map.put("ADDR", bookCustDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", bookCustDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", bookCustDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getAcct())) {// 账号
			sqlField.append(" ACCT,");
			sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
			map.put("ACCT", bookCustDO.getAcct());
		}
		sqlField.append(" TOT_AMT,"); // 总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", bookCustDO.getTotAmt());
		sqlField.append(" PRCTL_AMT,"); // 实际金额
		sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
		map.put("PRCTL_AMT", bookCustDO.getPrctlAmt());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", bookCustDO.getDctAmt());
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", bookCustDO.getFeeAmt());
		if (!StringTool.isNullOrEmpty(bookCustDO.getPayTime())) {// 支付时间
			sqlField.append(" PAY_TIME,");
			sqlVaule.append("#{PAY_TIME,jdbcType=VARCHAR},");
			map.put("PAY_TIME", bookCustDO.getPayTime());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getSignStat())) {// 签约状态
			sqlField.append(" SIGN_STAT,");
			sqlVaule.append("#{SIGN_STAT,jdbcType=VARCHAR},");
			map.put("SIGN_STAT", bookCustDO.getSignStat());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getSignPat())) {// 签约
			sqlField.append(" SIGN_PAT,");
			sqlVaule.append("#{SIGN_PAT,jdbcType=VARCHAR},");
			map.put("SIGN_PAT", bookCustDO.getSignPat());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(bookCustDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", bookCustDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", bookCustDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", bookCustDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookCustDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", bookCustDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "bookCustDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, bookCustDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateBookCust(BookCustDO uptBookCustDO, BookCustDO whereBookCustDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBookCustDO.getBusiNo());
		sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 核心客户号
		map.put("WHERE_CUST_NO", whereBookCustDO.getCustNo());
		sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
		map.put("WHERE_PAY_NO", whereBookCustDO.getPayNo());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptBookCustDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptBookCustDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getBusiTp())) { // 业务类型
			sqlUpdate.append(", BUSI_TP=#{BUSI_TP,jdbcType=VARCHAR}");
			map.put("BUSI_TP", uptBookCustDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getTranCode())) { // 交易代码
			sqlUpdate.append(", TRAN_CODE=#{TRAN_CODE,jdbcType=VARCHAR}");
			map.put("TRAN_CODE", uptBookCustDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getCustName())) { // 客户名称
			sqlUpdate.append(", CUST_NAME=#{CUST_NAME,jdbcType=VARCHAR}");
			map.put("CUST_NAME", uptBookCustDO.getCustName());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getAddr())) { // 地址
			sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
			map.put("ADDR", uptBookCustDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getAcct())) { // 账号
			sqlUpdate.append(", ACCT=#{ACCT,jdbcType=VARCHAR}");
			map.put("ACCT", uptBookCustDO.getAcct());
		}
		if (uptBookCustDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptBookCustDO.getTotAmt());
		}
		if (uptBookCustDO.getPrctlAmt() > 0.001) {// 实际金额
			sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
			map.put("PRCTL_AMT", uptBookCustDO.getPrctlAmt());
		}
		if (uptBookCustDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptBookCustDO.getDctAmt());
		}
		if (uptBookCustDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptBookCustDO.getFeeAmt());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getPayTime())) { // 支付时间
			sqlUpdate.append(", PAY_TIME=#{PAY_TIME,jdbcType=VARCHAR}");
			map.put("PAY_TIME", uptBookCustDO.getPayTime());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getSignStat())) { // 签约状态
			sqlUpdate.append(", SIGN_STAT=#{SIGN_STAT,jdbcType=VARCHAR}");
			map.put("SIGN_STAT", uptBookCustDO.getSignStat());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getSignPat())) { // 签约状态
			sqlUpdate.append(", SIGN_PAT=#{SIGN_PAT,jdbcType=VARCHAR}");
			map.put("SIGN_PAT", uptBookCustDO.getSignPat());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptBookCustDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptBookCustDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptBookCustDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookCustDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptBookCustDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptBookCustDO.toString());
			TrcLog.info(logFile, whereBookCustDO.toString());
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
	public List<BookCustDO> listBookCustDO(BookCustDO whereBookCustDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereBookCustDO.getPlatDate());
		sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
		map.put("WHERE_ACCT", whereBookCustDO.getAcct());
		sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 账号
		map.put("WHERE_PAY_NO", whereBookCustDO.getPayNo());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookCustDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BookCustDO> bookCustDOList = new ArrayList<BookCustDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return bookCustDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			bookCustDOList.add(new BookCustDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return bookCustDOList;
	}

	/*
	 * list获取表记录
	 */
	public int deleteBookCustDO(BookCustDO whereBookCustDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
		map.put("WHERE_PLAT_DATE", whereBookCustDO.getPlatDate());
		sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
		map.put("WHERE_ACCT", whereBookCustDO.getAcct());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookCustDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BookCustDO> bookCustDOList = new ArrayList<BookCustDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
