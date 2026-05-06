package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookElemConfDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : BookElemConfDao
 * 功能说明: 登记簿业务要素提取配置表
 */
public class BookElemConfDao {

	private static final String TABLE_NAME = "T_MLPP_BOOK_ELEM_CONF";

	private static BookElemConfDao inst = null;

	public static synchronized BookElemConfDao getInstance() {

		if (inst == null) {
			inst = new BookElemConfDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public BookElemConfDO getBookElemConfDO(BookElemConfDO whereBookElemConfDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBookElemConfDO.getBusiNo());
		sqlWhere.append(" AND  TRAN_CODE=#{WHERE_TRAN_CODE,jdbcType=VARCHAR} ");// 交易代码
		map.put("WHERE_TRAN_CODE", whereBookElemConfDO.getTranCode());
		sqlWhere.append(" AND  ELEM_KEY=#{WHERE_ELEM_KEY,jdbcType=VARCHAR} ");// CLOB动态字段中字段名
		map.put("WHERE_ELEM_KEY", whereBookElemConfDO.getElemKey());

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookElemConfDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		BookElemConfDO bookElemConfDO = new BookElemConfDO((Map<String, Object>) resList.get(1));
		return bookElemConfDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertBookElemConf(BookElemConfDO bookElemConfDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(bookElemConfDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", bookElemConfDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", bookElemConfDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getTranCode())) {// 交易代码
			sqlField.append(" TRAN_CODE,");
			sqlVaule.append("#{TRAN_CODE,jdbcType=VARCHAR},");
			map.put("TRAN_CODE", bookElemConfDO.getTranCode());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getElemKey())) {// CLOB动态字段中字段名
			sqlField.append(" ELEM_KEY,");
			sqlVaule.append("#{ELEM_KEY,jdbcType=VARCHAR},");
			map.put("ELEM_KEY", bookElemConfDO.getElemKey());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getElemName())) {// 元素名称
			sqlField.append(" ELEM_NAME,");
			sqlVaule.append("#{ELEM_NAME,jdbcType=VARCHAR},");
			map.put("ELEM_NAME", bookElemConfDO.getElemName());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getRecvSndFlg())) {// Q:请求S:响应
			sqlField.append(" RECV_SND_FLG,");
			sqlVaule.append("#{RECV_SND_FLG,jdbcType=VARCHAR},");
			map.put("RECV_SND_FLG", bookElemConfDO.getRecvSndFlg());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getFlg())) {// 非空项校验Y:校验非空N:不校验
			sqlField.append(" FLG,");
			sqlVaule.append("#{FLG,jdbcType=VARCHAR},");
			map.put("FLG", bookElemConfDO.getFlg());
		}
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", bookElemConfDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", bookElemConfDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", bookElemConfDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(bookElemConfDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", bookElemConfDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "bookElemConfDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		// TrcLog.log(logFile, "sql=[" + sql + "]");
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, bookElemConfDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
		}
	}

	/*
	 * 更新表记录
	 */
	public int updateBookElemConf(BookElemConfDO uptBookElemConfDO, BookElemConfDO whereBookElemConfDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereBookElemConfDO.getBusiNo());
		sqlWhere.append(" AND  TRAN_CODE=#{WHERE_TRAN_CODE,jdbcType=VARCHAR} ");// 交易代码
		map.put("WHERE_TRAN_CODE", whereBookElemConfDO.getTranCode());
		sqlWhere.append(" AND  ELEM_KEY=#{WHERE_ELEM_KEY,jdbcType=VARCHAR} ");// CLOB动态字段中字段名
		map.put("WHERE_ELEM_KEY", whereBookElemConfDO.getElemKey());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptBookElemConfDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getElemName())) { // 元素名称
			sqlUpdate.append(", ELEM_NAME=#{ELEM_NAME,jdbcType=VARCHAR}");
			map.put("ELEM_NAME", uptBookElemConfDO.getElemName());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getRecvSndFlg())) { // Q:请求S:响应
			sqlUpdate.append(", RECV_SND_FLG=#{RECV_SND_FLG,jdbcType=VARCHAR}");
			map.put("RECV_SND_FLG", uptBookElemConfDO.getRecvSndFlg());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getFlg())) { // 非空项校验Y:校验非空N:不校验
			sqlUpdate.append(", FLG=#{FLG,jdbcType=VARCHAR}");
			map.put("FLG", uptBookElemConfDO.getFlg());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptBookElemConfDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptBookElemConfDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptBookElemConfDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptBookElemConfDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptBookElemConfDO.getDac());
		}
		String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptBookElemConfDO.toString());
			TrcLog.info(logFile, whereBookElemConfDO.toString());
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
	public List<BookElemConfDO> listBookElemConfDO(BookElemConfDO whereBookElemConfDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookElemConfDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BookElemConfDO> bookElemConfDOList = new ArrayList<BookElemConfDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return bookElemConfDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			bookElemConfDOList.add(new BookElemConfDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return bookElemConfDOList;
	}
	
	/**
	 * 
	 * @param txCode
	 * @param busiNo
	 * @return
	 */
	public List<BookElemConfDO> ListBookBusiElemConf(String txCode, String busiNo, String flag) {
		
		List<BookElemConfDO> list = new ArrayList<BookElemConfDO>();
		TrcLog.info(PubUtil.getLogFile(),  "数据为。。。。txcode.." +txCode+"....业务编号。。。"+busiNo+"......标志。。。"+flag);
		String temp = "";
		if(!StringTool.isNullOrEmpty(txCode)){
			temp = String.format(" and TRAN_CODE = '"+txCode+"'");
		}
		if(!StringTool.isNullOrEmpty(busiNo)){
			temp = String.format(temp + " and BUSI_NO = '"+busiNo+"'");
		}
		
		String sql = String
				.format("select * from " + TABLE_NAME + " where RECV_SND_FLG = '" + flag + "'" + temp);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		if (recNum <= 0) {
			TrcLog.info(PubUtil.getLogFile(), "获取表" + TABLE_NAME + "记录不存在");
		}
		// 将查询出的数据放入list中
		for (int i = 0; i < recNum; i++) {
			list.add(new BookElemConfDO(i));
		}
		return list;
	}

	/*
	 * list获取表记录
	 */
	public int deleteBookElemConfDO(BookElemConfDO whereBookElemConfDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereBookElemConfDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<BookElemConfDO> bookElemConfDOList = new ArrayList<BookElemConfDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

}
