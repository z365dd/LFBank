package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.chk.entity.ChkBookDO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayResLISTDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayStatsReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayStatsResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayStatsResLISTDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookListReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryDelBookReqDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : BookDao_1_00_001<br>
 * 功能说明: 登记簿Dao<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月26日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180626 梁举仁 创建
 */

public class BookDao {

	public static final String TABLE_NAME = "T_GPM_BOOK";
	public static final String V_TABLE_NAME = "V_GPM_BOOK";
	// 单例模式
	private static BookDao inst = null;

	public static synchronized BookDao getInstance() {
		if (inst == null) {
			inst = new BookDao();
		}
		return inst;
	}

	/**
	 * 根据主键获取登记簿DO实例
	 * 
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public BookDO getBookDO(String platDate, String platSeq) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format("select * from %s where 1=1", V_TABLE_NAME);
		String temp = "";
		if (!StringTool.isNullOrEmpty(platDate)) {
			temp += String.format(" and plat_date = '" + platDate + "'");
		}
		if (!StringTool.isNullOrEmpty(platSeq)) {
			temp += String.format(" and plat_seq = '" + platSeq + "'");
		}

		sql = String.format(sql + temp);
		TrcLog.log(logFile, "数据库语句" + sql);
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookDO bookDO = new BookDO(0);
		return bookDO;
	}

	/**
	 * 根据主键获取登记簿DO实例
	 * 
	 * @param reqDate
	 * @param reqSeq
	 * @param chnlNo
	 * @return
	 */
	public BookDO getBookDO(String reqDate, String reqSeq, String chnlNo) {
		String logFile = PubUtil.getLogFile();
		String sql = String.format("select * from %s where 1=1", V_TABLE_NAME);
		String temp = "";
		if (!StringTool.isNullOrEmpty(reqDate)) {
			temp += String.format(" and req_date = '" + reqDate + "'");
		}
		if (!StringTool.isNullOrEmpty(reqSeq)) {
			temp += String.format(" and req_seq = '" + reqSeq + "'");
		}
		if (!StringTool.isNullOrEmpty(chnlNo)) {
			temp += String.format(" and chnl_no = '" + chnlNo + "'");
		}

		sql = String.format(sql + temp);
		TrcLog.log(logFile, "数据库语句" + sql);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookDO bookDO = new BookDO(0);
		return bookDO;
	}

	/**
	 * 根据主键获取登记簿DO实例
	 * 
	 * @param respDate
	 * @param respSeq
	 * @return
	 */

	public BookDO getRespBookDO(String respDate, String respSeq, String chnlNo) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format("select * from %s where 1=1", V_TABLE_NAME);
		String temp = "";

		if (!StringTool.isNullOrEmpty(respSeq)) {
			temp += String.format(" and resp_seq = '" + respSeq + "'");
		}
		if (!StringTool.isNullOrEmpty(respDate)) {
			temp += String.format(" and resp_date = '" + respDate + "'");
		}
		if (!StringTool.isNullOrEmpty(chnlNo)) {
			temp += String.format(" and chnl_no = '" + chnlNo + "'");
		}
		sql = String.format(sql + temp);
		TrcLog.log(logFile, "数据库语句" + sql);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookDO bookDO = new BookDO(0);

		return bookDO;
	}
	public BookDO getHostSeqBookDO(String hostDate, String hostSeq) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format("select * from %s where 1=1", V_TABLE_NAME);
		String temp = "";

		if (!StringTool.isNullOrEmpty(hostSeq)) {
			temp += String.format(" and HOST_SEQ = '" + hostSeq + "'");
		}
		if (!StringTool.isNullOrEmpty(hostDate)) {
			temp += String.format(" and HOST_DATE = '" + hostDate + "'");
		}

		sql = String.format(sql + temp);
		TrcLog.log(logFile, "数据库语句" + sql);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookDO bookDO = new BookDO(0);

		return bookDO;
	}
	/**
	 * 获取对账登记DO实例（根据主键）
	 * 
	 * @param signCustDO
	 * @return
	 */
	public BookDO getBookDO(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();

		String sql = String.format("select * from %s where 1=1", V_TABLE_NAME);
		String sqlWhere = "";
		if (!StringTool.isNullOrEmpty(bookDO.getPlatDate())) {
			sqlWhere += String.format(" and plat_date = '" + bookDO.getPlatDate() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookDO.getPlatSeq())) {
			sqlWhere += String.format(" and plat_seq = '" + bookDO.getPlatSeq() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookDO.getReqDate())) {
			sqlWhere += String.format(" and req_date = '" + bookDO.getReqDate() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookDO.getReqSeq())) {
			sqlWhere += String.format(" and req_seq = '" + bookDO.getReqSeq() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookDO.getChnlNo())) {
			sqlWhere += String.format(" and chnl_no = '" + bookDO.getChnlNo() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookDO.getRespSeq())) {
			sqlWhere += String.format(" and resp_seq = '" + bookDO.getRespSeq() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookDO.getRespDate())) {
			sqlWhere += String.format(" and resp_date = '" + bookDO.getRespDate() + "'");
		}

		sql = String.format(sql + sqlWhere);
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookDO qryBookDO = new BookDO(0);
		return qryBookDO;
	}

	/**
	 * 登记登记簿
	 * 
	 * @param bookDO
	 * @throws Exception 
	 */
	@SuppressWarnings("unused")
	public void insertBook(BookDO bookDO) throws Exception {
		String logFile = PubUtil.getLogFile();

		bookDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.insert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
//			e.printStackTrace();
			if ( DBUtil.isInsertRept(sqlCode) ) {
				throw new BaseException(CommUtil.ERROR_CHECK,"记录数据重复");
			}
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
	}

	/**
	 * 更新登记簿流水表记录(根据主键)
	 * 
	 * @param bookDO
	 */
	public void updateBook(BookDO bookDO) {

		String logFile = PubUtil.getLogFile();
		ElemUtil.delete("T_GPM_BOOK_WHERE");
		ElemUtil.put("T_GPM_BOOK_WHERE[0].PLAT_DATE", bookDO.getPlatDate());
		ElemUtil.put("T_GPM_BOOK_WHERE[0].PLAT_SEQ", bookDO.getPlatSeq());
		// 构造数据对象用于更新
		bookDO.toDataPool(0);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.update(TABLE_NAME, TABLE_NAME, "T_GPM_BOOK_WHERE");
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}

		if (recNum != 1) {
			throw new BaseException("80001005", "更新记录总数有误");
		}
	}

	/**
	 * 获取内部服务配置表DO列表
	 * 
	 * @param platDate
	 * @param platSeq
	 * @param reqDate
	 * @param reqSeq
	 * @param chnlNo
	 * @return List<BookDO_1_00_001>
	 */
	public String listbook(String sql) {

		String logFile = PubUtil.getLogFile();

		TrcLog.log(logFile, "sql=[" + sql + "]");

		DtaInfo dtaInfo = DtaInfo.getInstance();
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		// 服务名+表明
		String sqlName = dtaInfo.getSvcName() + TABLE_NAME;
		boolean toSDO = false;
		try {
			/*
			 * 拼接sql，条件由外部自定 /*SELECT = 1;UPDATE = 2;INSERT = 3;DELETE = 4;
			 * SELLIST = 5;SQL = 6;SELSIZE = 7;CREATE = 8; SELECTONPAGE= 9;
			 * 当传入此标志进行分页查询
			 */
			jdbcInst.jdbcExecuteBySQL(sqlName, sql, 5, TABLE_NAME, TABLE_NAME, toSDO);
		} catch (Exception e) {
			TrcLog.error(logFile, "查询T_GPM_BOOK:sql=[" + sql + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_BOOK执行失败");
		}

		return sqlName;
	}

	/**
	 * 缴费统计
	 * 
	 * @param mmngQryPayStatsReqDTO
	 * @param mmngQryPayStatsResDTO
	 */
	public GpmMmngQryPayStatsResDTO qryPayMmnStats(GpmMmngQryPayStatsReqDTO mmngQryPayStatsReqDTO,
			GpmMmngQryPayStatsResDTO mmngQryPayStatsResDTO) {

		String logFile = PubUtil.getLogFile();

		String sql = getMmngSql(mmngQryPayStatsReqDTO.getBusiNo(), mmngQryPayStatsReqDTO.getStrDate(),
				mmngQryPayStatsReqDTO.getEndDate(), mmngQryPayStatsReqDTO.getStatsIp());

		TrcLog.info(logFile, sql);

		ElemUtil.delete("T_GPM_BOOK_RS");

		IBaseDos dos = GpmUtil.getIBaseDos();
		int rec;
		try {
			rec = dos.executeSql(Sql.SELLIST, sql, "T_GPM_BOOK_RS");
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}

		if (rec <= 0) {
			throw PubUtil.getBaseException("80001014"); // 80001014查无记录
		}

		List<GpmMmngQryPayStatsResLISTDTO> listRes = new ArrayList<GpmMmngQryPayStatsResLISTDTO>();
		GpmMmngQryPayStatsResLISTDTO mmngQryPayStatsResLISTDTO = null;
		for (int i = 0; i < rec; i++) {
			mmngQryPayStatsResLISTDTO = new GpmMmngQryPayStatsResLISTDTO();
			mmngQryPayStatsResLISTDTO.setBusiName((String) ElemUtil.trimElem("T_GPM_BOOK_RS[" + i + "].BUSI_NAME"));// 业务名称
			mmngQryPayStatsResLISTDTO.setFailTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_RS[" + i + "].FAIL_TOT_NUM"));// 失败总笔数
			mmngQryPayStatsResLISTDTO
					.setStatsIpName((String) ElemUtil.trimElem("T_GPM_BOOK_RS[" + i + "].STATS_TP_NAME"));// 统计类型名称
			mmngQryPayStatsResLISTDTO.setSuccAmt((double) ElemUtil.trimElem("T_GPM_BOOK_RS[" + i + "].SUCC_AMT"));// 成功金额
			mmngQryPayStatsResLISTDTO.setSuccTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_RS[" + i + "].SUCC_TOT_NUM"));// 成功总笔数
			mmngQryPayStatsResLISTDTO.setTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_RS[" + i + "].TOT_NUM"));// 总笔数
			listRes.add(mmngQryPayStatsResLISTDTO);
		}
		mmngQryPayStatsResDTO.setListRes(listRes);
		return mmngQryPayStatsResDTO;
	}

	/**
	 * 缴费统计sql
	 * 
	 * @param busiNo
	 * @param strDate
	 * @param endDate
	 * @param statsIp
	 * @return
	 */
	private String getMmngSql(String busiNo, String strDate, String endDate, String statsIp) {
		String sql = "";
		String caseSql = "count(*) TOTAL," + "case  when b.stat = '00' then   count(*)  else   0 end SUCC,  "
				+ "case  when b.stat != '00' then   count(*)  else   0 end FAIL,    "
				+ "case  when b.stat = '00' then   sum(amt)  else  0 end SUCC_AMT   ";

		String sumSql = " sum(rs.total) TOT_NUM,sum(rs.succ) SUCC_TOT_NUM,sum(rs.fail) FAIL_TOT_NUM,sum(rs.SUCC_AMT) SUCC_AMT";

		String whereSql = "where b.plat_date between '" + strDate + "' and '" + endDate + "'";
		if (!busiNo.equals("")) {
			whereSql += " and b.busi_no = '" + busiNo + "'";
		}

		if (statsIp.equals("01")) { // 业务
			sql = "select rs.busi_name,rs.busi_name STATS_TP_NAME," + sumSql + " from (select b.busi_name," + caseSql
					+ " from V_GPM_BOOK b " + whereSql + "  group by b.busi_name, stat) rs  group by rs.busi_name";
		} else if (statsIp.equals("02")) {// 业务+月份
			sql = "select rs.busi_name,  mouth STATS_TP_NAME," + sumSql + " from (select b.busi_name,b.mouth," + caseSql
					+ " from (select busi_name, pay_date, stat,  amt, substr(pay_date, 5, 2) mouth from V_GPM_BOOK b "
					+ whereSql + ") b " + " group by b.busi_name, stat, b.mouth) rs  group by rs.busi_name, rs.mouth";
		} else if (statsIp.equals("03")) {// 业务+日期
			sql = "select rs.busi_name,pay_date STATS_TP_NAME," + sumSql + " from (select b.busi_name,b.pay_date,"
					+ caseSql + " from V_GPM_BOOK b " + whereSql
					+ " group by b.busi_name, stat, b.pay_date) rs  group by rs.busi_name, rs.pay_date";
		} else if (statsIp.equals("04")) {// 业务+渠道
			sql = "select rs.busi_name,chnl_no STATS_TP_NAME," + sumSql + "  from (select b.busi_name,chnl_no,"
					+ caseSql + " from V_GPM_BOOK b " + whereSql
					+ "  group by b.busi_name, stat, chnl_no) rs  group by rs.busi_name, rs.chnl_no";
		}

		return sql;

	}

	/**
	 * 缴费查询
	 * 
	 * @param mmngQryPayReqDTO
	 * @param mmngQryPayResDTO
	 * @return
	 */

	public GpmMmngQryPayResDTO queryMmngPay(GpmMmngQryPayReqDTO mmngQryPayReqDTO,
			GpmMmngQryPayResDTO mmngQryPayResDTO) {
		String logFile = PubUtil.getLogFile();
		String sqlWhere = "";
		if (!StringTool.isNullOrEmpty(mmngQryPayReqDTO.getStat())) {
			sqlWhere += " AND STAT='" + mmngQryPayReqDTO.getStat() + "' ";
		}
		String sql = String.format("select * from " + V_TABLE_NAME + " WHERE PLAT_DATE BETWEEN '"
				+ mmngQryPayReqDTO.getStrDate() + "' AND '" + "" + mmngQryPayReqDTO.getEndDate() + "' AND busi_no = '"
				+ mmngQryPayReqDTO.getBusiNo() + "' " + sqlWhere + " " + "ORDER BY PLAT_DATE desc,PLAT_SEQ desc");

		int rec = 0;
		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			rec = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}

		if (rec <= 0) {
			throw PubUtil.getBaseException("80001014"); // 80001014查无记录
		}
		List<GpmMmngQryPayResLISTDTO> listRes = new ArrayList<GpmMmngQryPayResLISTDTO>();
		GpmMmngQryPayResLISTDTO mmngQryPayResLISTDTO = null;

		for (int i = 0; i < rec; i++) {
			mmngQryPayResLISTDTO = new GpmMmngQryPayResLISTDTO();
			mmngQryPayResLISTDTO.setBusiName((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].BUSI_NAME"));
			mmngQryPayResLISTDTO.setTranDate((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].PLAT_DATE"));// 交易日期
			mmngQryPayResLISTDTO.setTranSeq((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].PLAT_SEQ"));// 交易流水号
			mmngQryPayResLISTDTO.setIfOutAcct((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].TF_OUT_ACCT"));
			mmngQryPayResLISTDTO.setPayNo((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].PAY_NO"));
			mmngQryPayResLISTDTO.setTotAmt((double) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].TOT_AMT"));
			mmngQryPayResLISTDTO.setStat((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].STAT"));
			mmngQryPayResLISTDTO.setMidRmrk((String) ElemUtil.trimElem("T_GPM_BOOK[" + i + "].MID_RMRK"));
			listRes.add(mmngQryPayResLISTDTO);
		}
		mmngQryPayResDTO.setListRes(listRes);
		return mmngQryPayResDTO;
	}

	/**
	 * 根据流水号查询
	 * 
	 * @param bookDO
	 * @return
	 */
	public BookDO getBookReqSeqDO(BookDO bookDO) {

		ElemUtil.delete("V_GPM_BOOK");
		String logFile = PubUtil.getLogFile();
		String sql = "";
		if (!StringTool.isNullOrEmpty(bookDO.getPlatDate())) {
			sql = "SELECT * FROM " + V_TABLE_NAME + " WHERE PLAT_SEQ='" + bookDO.getPlatSeq() + "' " + "AND PLAT_DATE='"
					+ bookDO.getPlatDate() + "'";
		} else {
			sql = "SELECT * FROM " + V_TABLE_NAME + " WHERE PLAT_SEQ='" + bookDO.getPlatSeq() + "'";
		}

		IBaseDos dos = GpmUtil.getIBaseDos();
		int rec;
		try {
			rec = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (rec <= 0) {
			TrcLog.info(logFile, "T_GPM_BOOK记录不存在，流水号[" + bookDO.getPlatSeq() + "]");
			return null;
		}
		BookDO bookReqDO = new BookDO(0);
		return bookReqDO;
	}

	/**
	 * 根据流水号查询
	 * 
	 * @param bookDO
	 * @return
	 */
	public BookDO getBookReqPlatSeqDO(String reqPlatSeq) {

		ElemUtil.delete("V_GPM_BOOK");
		String logFile = PubUtil.getLogFile();
		String sql = "";
		if (!StringTool.isNullOrEmpty(reqPlatSeq)) {
			sql = String.format("SELECT * FROM " + V_TABLE_NAME + " WHERE WHOLE_SEQ='" + reqPlatSeq + "'");
		} else {
			return null;
		}
		TrcLog.info(logFile, "sql=[" + sql + "]");

		IBaseDos dos = GpmUtil.getIBaseDos();
		int rec;
		try {
			rec = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (rec <= 0) {
			TrcLog.info(logFile, "T_GPM_BOOK记录不存在，流水号[" + reqPlatSeq + "]");
			return null;
		}
		BookDO bookReqDO = new BookDO(0);
		return bookReqDO;
	}

	/**
	 * 整表更新差错标志 (关联服务调用流水表)
	 */
	public void updateBookForChkErr(String clrDate) {
		String logFile = PubUtil.getLogFile();

		String sql = String.format(
				"update %s b set err_tp = '%s' where clr_date = '%s' "
						+ " and exists(select 1 from T_GPM_SVC_JRNL j where clr_date = '%s' and err_tp='%s'"
						+ " and j.plat_date = b.plat_date and j.plat_seq = b.plat_seq)",
				TABLE_NAME, BookDO.ERR_TYPE_ERR, clrDate, clrDate, SvcJrnlDO.ERR_TYPE_ERR);

		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "update " + TABLE_NAME);
		}
	}

	/**
	 * 根据订单号获取DO实例
	 * 
	 * @param reqOrdNo
	 * @param entrNo
	 * @param payNo
	 * @return
	 */
	public BookDO getOrderNoBook(String reqOrdNo, String busiNo, String payNo) {
		String logFile = PubUtil.getLogFile();
		String temp = "";
		if (!StringTool.isNullOrEmpty(reqOrdNo)) {
			temp = String.format(" and req_ord_no = '" + reqOrdNo + "'");
		}
		if (!StringTool.isNullOrEmpty(payNo)) {
			temp += String.format(" and pay_no = '" + payNo + "'");
		}
		String sql = String.format("select * from " + V_TABLE_NAME + " where " + "busi_no = '" + busiNo
				+ "'" + temp);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookDO bookDO = new BookDO(0);
		return bookDO;
	}
	/**
	 * 获取一次性缴费号已缴费信息
	 * 
	 * @param reqOrdNo
	 * @param entrNo
	 * @param payNo
	 * @param flg  是否一次性 
	 * @return
	 */
	public BookDO getTempPayNoHavePayInfo(String busiNo, String payNo, boolean flg) {
		String logFile = PubUtil.getLogFile();
		
		StringBuilder sqlWhere = new StringBuilder();

		sqlWhere.append(" BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR} ");
		sqlWhere.append(" AND PAY_NO=#{PAY_NO,jdbcType=VARCHAR} ");
		if ( flg ) {
			sqlWhere.append(" AND HOST_STAT in ('"+BookDO.HOST_STAT_SUCC+"','"+BookDO.HOST_STAT_TIMEOUT+"','"+BookDO.HOST_STAT_WAIT+"') ");
		} else {
			sqlWhere.append(" AND ((HOST_STAT='"+BookDO.HOST_STAT_SUCC+"' AND OTH_STAT!='"+BookDO.OTH_STAT_SUCC+"' )");
			sqlWhere.append(" OR HOST_STAT='"+BookDO.HOST_STAT_TIMEOUT+"' OR HOST_STAT='"+BookDO.HOST_STAT_WAIT+"' )");
		}

		String sql = String.format("select * from " + V_TABLE_NAME + " where " +sqlWhere.toString());

		BookDO bookDo = new BookDO();
		bookDo.setPayNo(payNo);
		bookDo.setBusiNo(busiNo);
		bookDo.toDataPool(0);
		int recNum;
		try {
			recNum = DBUtil.selectListOnPage(sql, TABLE_NAME, TABLE_NAME, 1, 1);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}

		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		return new BookDO(0);
	}
	/**
	 * 获取登记簿明细
	 */
	public String listBook(GpmQryBookListReqDTO qryListReqDTO) {

		String logFile = PubUtil.getLogFile();
		CompSDO gpmPub = ElemUtil.getRootSDO("GPM_PUB");
		if (StringTool.isNullOrEmpty(qryListReqDTO.getStrDate())
				|| StringTool.isNullOrEmpty(qryListReqDTO.getEndDate())) {
			throw new BaseException("80001004", "必输项不能为空[开始日期][结束日期]");
		}

		StringBuffer stringBuffer = new StringBuffer();
		String sql = "select * from " + V_TABLE_NAME + " where";
		stringBuffer.append(" PLAT_DATE between '" + qryListReqDTO.getStrDate() + "' " + "and '"
				+ qryListReqDTO.getEndDate() + "'");
		
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getSeqTp())) {
			if ("AA".equals(qryListReqDTO.getSeqTp())) {
				stringBuffer.append(" ");
			} else {
				stringBuffer.append(" and SEQ_TP='" + qryListReqDTO.getSeqTp() + "'");
			}
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getTranStat())) {
			if ("AA".equals(qryListReqDTO.getTranStat())) {
				stringBuffer.append(" ");
			} else {
				stringBuffer.append(" and STAT='" + qryListReqDTO.getTranStat() + "'");
			}
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getPrtStat())) {
			if ("AA".equals(qryListReqDTO.getPrtStat())) {
				stringBuffer.append(" ");
			} else {
				stringBuffer.append(" and PRT_STAT='" + qryListReqDTO.getPrtStat() + "'");
			}
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getExecEntrNo())) {
			stringBuffer.append(" and EXEC_ENTR_NO = '" + qryListReqDTO.getExecEntrNo() + "'");
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getChnlNo())) {
			stringBuffer.append(" and CHNL_NO = '" + qryListReqDTO.getChnlNo() + "'");
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getOrigRespDate())) {
			stringBuffer.append(" and RESP_DATE = '" + qryListReqDTO.getOrigRespDate() + "'");
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getOrigRespSeq())) {
			stringBuffer.append(" and RESP_SEQ = '" + qryListReqDTO.getOrigRespSeq() + "'");
		}
/*		if (!StringTool.isNullOrEmpty(qryListReqDTO.getAcct())) {
			stringBuffer.append(" and (TF_OUT_ACCT='" + qryListReqDTO.getAcct() + "' or TF_IN_ACCT='"
					+ qryListReqDTO.getAcct() + "')");
		}*/
		//修改查询时不查询清算账户 2019年12月18日
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getAcct())) {
			stringBuffer.append(" and TF_OUT_ACCT='" + qryListReqDTO.getAcct()+ "'");
		}
		if (!StringTool.isNullOrEmpty(qryListReqDTO.getPayNo())) {
			stringBuffer.append(" and PAY_NO='" + qryListReqDTO.getPayNo() + "'");
		}

		if (Double.doubleToLongBits(qryListReqDTO.getMaxAmt()) != 0) {
			stringBuffer.append(" and TOT_AMT <= " + qryListReqDTO.getMaxAmt() + "");
		}

		if (Double.doubleToLongBits(qryListReqDTO.getMinAmt()) != 0) {
			stringBuffer.append(" and TOT_AMT >=" + qryListReqDTO.getMinAmt() + "");
		}

		if (!StringTool.isNullOrEmpty(qryListReqDTO.getBrch())) {
			stringBuffer.append(" and BRCH='" + qryListReqDTO.getBrch() + "'");
		}

		if (!StringTool.isNullOrEmpty(qryListReqDTO.getTlrNo())) {
			stringBuffer.append(" and TLR_NO='" + qryListReqDTO.getTlrNo() + "'");
		}
		if (!StringTool.isNullOrEmpty((String) gpmPub.getValue("BUSI_NO"))) {
			stringBuffer.append(" and BUSI_NO='" + (String) gpmPub.getValue("BUSI_NO") + "'");
		}
		TrcLog.log(logFile, "sql=[" + sql + stringBuffer.toString() + "]");

		sql += stringBuffer.toString();
		sql +=" order by req_time desc";
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		//服务名+表明
		String sqlName = dtaInfo.getSvcName()+TABLE_NAME;
		boolean toSDO = false;
		try {
			/*
			 * 拼接sql，条件由外部自定 /*SELECT = 1;UPDATE = 2;INSERT = 3;DELETE = 4;
			 * SELLIST = 5;SQL = 6;SELSIZE = 7;CREATE = 8; SELECTONPAGE= 9;
			 * 当传入此标志进行分页查询
			 */
			jdbcInst.jdbcExecuteBySQL(sqlName, sql, 5, TABLE_NAME, TABLE_NAME, toSDO);
		} catch (Exception e) {
			TrcLog.error(logFile, "查询T_GPM_BOOK:sql=[" + stringBuffer.toString() + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_BOOK执行失败");
		}

		String sqltot = String.format("select count(*) TOT_NUM, "
				+ "sum(case when stat = '01' then 1 else 0 end) SUCC_TOT_NUM, "
				+ "sum(case when stat = '01' then tot_amt else 0 end) SUCC_TOT_AMT, "
				+ "sum(case when stat in('02','03') then 1 else 0 end) FAIL_TOT_NUM, "
				+ "sum(case when stat in('02','03') then tot_amt else 0 end) FAIL_TOT_AMT, "
				+ "sum(case when stat = '04' then 1 else 0 end) REVS_TOT_NUM, "
				+ "sum(case when stat = '04' then tot_amt else 0 end) REVS_TOT_AMT " + "from V_GPM_BOOK where %s order by plat_seq desc",
				stringBuffer.toString());

		TrcLog.log(logFile, "sqltot=[" + sqltot + "]");
		try {

			String totSqlName = dtaInfo.getSvcName() + "T_GPM_BOOK_STATS_LIST";
			toSDO = true;
			jdbcInst.jdbcExecuteBySQL(totSqlName, sqltot, 1, "T_GPM_BOOK_STATS_LIST", "T_GPM_BOOK_STATS_LIST", toSDO);
		} catch (Exception e) {
			TrcLog.error(logFile, "查询T_GPM_BOOK:sqltot=[" + sqltot + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_BOOK执行失败");
		}
		return sqlName;
	}

	/**
	 * 更新登记簿交易状态
	 */
	public void updateBookStat(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		String sql = String.format(
				"update %s set stat = '%s', host_stat = '%s', oth_stat = '%s' "
						+ "where plat_date = '%s' and plat_seq = '%s' ",
				TABLE_NAME, bookDO.getStat(), bookDO.getHostStat(), bookDO.getOthStat(), bookDO.getPlatDate(),
				bookDO.getPlatSeq());

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw PubUtil.getBaseException("80001003", e, "update " + TABLE_NAME);
		}

		if (recNum != 1) {
			throw PubUtil.getBaseException("80001003", TABLE_NAME);
		}
	}

	/**
	 * 更新登记簿交易状态
	 */
	public void updateBookErrTp(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		String sql = String.format("update %s set err_tp = '%s' where plat_date = '%s' and plat_seq = '%s'", TABLE_NAME,
				bookDO.getErrTp(), bookDO.getPlatDate(), bookDO.getPlatSeq());

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw PubUtil.getBaseException("80001003", e, "update " + TABLE_NAME);
		}

		if (recNum != 1) {
			throw PubUtil.getBaseException("80001003", TABLE_NAME);
		}
	}

	/**
	 * 获取对账清单列表
	 * 
	 * @param bookDO
	 * @return
	 */
	public String listBook(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		String sqlWhereExpr = "1=1 ";

		if (!StringTool.isNullOrEmpty(bookDO.getClrDate())) {// 对账日期
			sqlWhereExpr = sqlWhereExpr + String.format("and clr_date = '%s' ", bookDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(bookDO.getBusiNo())) {// 业务编号
			sqlWhereExpr = sqlWhereExpr + String.format("and busi_no = '%s' ", bookDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(bookDO.getStat())) {// 状态
			sqlWhereExpr = sqlWhereExpr + String.format("and stat = '%s' ", bookDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(bookDO.getChkFlg())) {// 对账标志
			sqlWhereExpr = sqlWhereExpr + String.format("and chk_flg = '%s' ", bookDO.getChkFlg());
		}
		if (!StringTool.isNullOrEmpty(bookDO.getChkStat())) {// 对账状态
			sqlWhereExpr = sqlWhereExpr + String.format("and chk_stat = '%s' ", bookDO.getChkStat());
		}
		if (!StringTool.isNullOrEmpty(bookDO.getErrTp())) {// 差错类型
			sqlWhereExpr = sqlWhereExpr + String.format("and err_tp = '%s' ", bookDO.getErrTp());
		}
		String sql = String.format("select * from %s where %s ", V_TABLE_NAME, sqlWhereExpr);
		DtaInfo dtaInfo = DtaInfo.getInstance();
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		// 服务名+表明
		String sqlName = dtaInfo.getSvcName() + TABLE_NAME;
		boolean toSDO = false;
		try {
			/*
			 * 拼接sql，条件由外部自定 /*SELECT = 1;UPDATE = 2;INSERT = 3;DELETE = 4;
			 * SELLIST = 5;SQL = 6;SELSIZE = 7;CREATE = 8; SELECTONPAGE= 9;
			 * 当传入此标志进行分页查询
			 */
			jdbcInst.jdbcExecuteBySQL(sqlName, sql, 5, TABLE_NAME, TABLE_NAME, toSDO);
		} catch (Exception e) {
			TrcLog.error(logFile, "查询T_GPM_BOOK:sql=[" + sql + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_BOOK执行失败");
		}
		return sqlName;
	}

	/**
	 * 
	 * @param gpmQryDelBookReq
	 * @return
	 */
	public String qryDelBook(GpmQryDelBookReqDTO gpmQryDelBookReq) {
		String logFile = PubUtil.getLogFile();
		CompSDO fpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");

		// 拿到对象下的属性值
		String bizNo = (String) fpmPub.getValue("BUSI_NO"); // 业务编号
		String orgnTxnSeq = gpmQryDelBookReq.getOrigTranSeq(); // 原交易流水号
		String orgnTxnDt = gpmQryDelBookReq.getOrigTranDate(); // 原交易日期

		int ret = 0;
		String sql = "";
		IBaseDos dos = GpmUtil.getIBaseDos();
		String tableName = "";

		try {
			// 程序修改前，这里是查v_gpm_book，现在改为先查T_GPM_BOOK，如果没有记录，再查T_GPM_BOOK_HIST
			sql = "select * from T_GPM_BOOK where ";
			sql += "resp_date='" + orgnTxnDt + "' and resp_seq='" + orgnTxnSeq + "' and busi_no='" + bizNo
					 + "' and tot_amt='" + gpmQryDelBookReq.getTotAmt() + "'";
			ret = dos.executeSql(Sql.SELECT, sql, "T_GPM_BOOK");
			tableName = "T_GPM_BOOK";
			if (ret <= 0) {
				sql = "select * from T_GPM_BOOK_HIST where ";
				sql += "resp_date='" + orgnTxnDt + "' and resp_seq='" + orgnTxnSeq + "' and busi_no='" + bizNo
						 + "' and tot_amt='" + gpmQryDelBookReq.getTotAmt() + "'";
				ret = dos.executeSql(Sql.SELECT, sql, "T_GPM_BOOK");
				tableName = "T_GPM_BOOK_HIST";
			}
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(PubUtil.getLogFile(), "sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw PubUtil.getBaseException("80001005", e);
		}

		if (ret <= 0) {
			TrcLog.error(logFile, "80001022-记录不存在");
			throw PubUtil.getBaseException("80001022"); // 80001022查询无记录
		}
		if (ret != 1) {
			TrcLog.error(logFile, "登记薄流水表T_GPM_BOOK查询数据异常");
			throw PubUtil.getBaseException("80001003", "登记薄流水表T_GPM_BOOK查询数据异常");
		}

		return tableName;
	}

	/**
	 * 
	 * @param bookDO
	 */
	public void updateQryDelBook(BookDO bookDO, String tableName) {
		String logFile = PubUtil.getLogFile();
		String update = "update ";
		String fld = " set seq_tp='" + bookDO.getSeqTp() + "' ";
		String sqlWhere = "where resp_date='" + bookDO.getRespDate() + "' and resp_seq='" + bookDO.getRespSeq()
				+ "' and busi_no='" + bookDO.getBusiNo() + "'";

		boolean result = bookDO.getTotAmt() != 0.00;
		if (result) {
			sqlWhere += " and tot_amt=" + bookDO.getTotAmt();
		}

		int ret1 = 0;
		IBaseDos dos1 = GpmUtil.getIBaseDos();
		try {
			if ("T_GPM_BOOK".equals(tableName)) {
				String tabName = "T_GPM_BOOK";
				String sql1 = update + tabName + fld + sqlWhere;
				ret1 = dos1.executeSql(Sql.UPDATE, sql1, null);
			}
			if ("T_GPM_BOOK_HIST".equals(tableName)) {
				String tabName = "T_GPM_BOOK_HIST";
				String sql1 = update + tabName + fld + sqlWhere;
				ret1 = dos1.executeSql(Sql.UPDATE, sql1, null);
			}
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(PubUtil.getLogFile(), "sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw PubUtil.getBaseException("80001005", e);
		}

		if (ret1 != 1) {
			TrcLog.error(logFile, "更新登记薄流水表T_GPM_BOOK失败");
			throw PubUtil.getBaseException("", "更新登记薄流水表T_GPM_BOOK失败");
		}
	}

	/**
	 * 获取登记簿对账结果集
	 * 
	 * @param busiNo
	 *            业务编号
	 * @param clrDate
	 *            清算日期
	 * @return
	 */
	public String listBook(String busiNo, String clrDate) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format(
				"select * from %s where busi_no = '%s' and clr_date = '%s' and err_tp = '%s'",
				V_TABLE_NAME, busiNo, clrDate, BookDO.ERR_TYPE_OK);

		DtaInfo dtaInfo = DtaInfo.getInstance();
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		// 服务名+表明
		String sqlName = dtaInfo.getSvcName() + TABLE_NAME;
		boolean toSDO = false;
		try {
			/*
			 * 拼接sql，条件由外部自定 /*SELECT = 1;UPDATE = 2;INSERT = 3;DELETE = 4;
			 * SELLIST = 5;SQL = 6;SELSIZE = 7;CREATE = 8; SELECTONPAGE= 9;
			 * 当传入此标志进行分页查询
			 */
			jdbcInst.jdbcExecuteBySQL(sqlName, sql, 5, TABLE_NAME, TABLE_NAME, toSDO);
		} catch (Exception e) {
			TrcLog.error(logFile, "查询T_GPM_BOOK:sql=[" + sql + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_BOOK执行失败");
		}
		return sqlName;
	}

	/**
	 * 对账结束后统计汇总信息
	 */
	public void sumBookForChk(ChkBookDO chkBookDO) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format(
				"select count(*) TOT_NUM, sum(tot_amt) TOT_AMT, "
						+ "sum(case when stat = '%s' and err_tp = '%s' then 1 else 0 end) SUCC_TOT_NUM, "
						+ "sum(case when stat = '%s' and err_tp = '%s' then tot_amt else 0 end) SUCC_TOT_AMT, "
						+ "sum(case when stat != '%s' or err_tp = '%s' then 1 else 0 end) FAIL_TOT_NUM, "
						+ "sum(case when stat != '%s' or err_tp = '%s' then tot_amt else 0 end) FAIL_TOT_AMT "
						+ "from V_GPM_BOOK where busi_no = '%s' and clr_date = '%s' ",
				BookDO.TRAN_STAT_SUCC, BookDO.ERR_TYPE_OK, BookDO.TRAN_STAT_SUCC,
				BookDO.ERR_TYPE_OK, BookDO.TRAN_STAT_SUCC, BookDO.ERR_TYPE_ERR,
				BookDO.TRAN_STAT_SUCC, BookDO.ERR_TYPE_ERR, chkBookDO.getBusiNo(),
				chkBookDO.getClrDate());
		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.executeSql(Sql.SELLIST, sql, "T_GPM_BOOK_STATS");
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "查询T_GPM_BOOK:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_BOOK执行失败");
		}
		chkBookDO.setTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_STATS[" + 0 + "].TOT_NUM"));
		if (chkBookDO.getTotNum() > 0) {
			chkBookDO.setTotAmt((double) ElemUtil.trimElem("T_GPM_BOOK_STATS[" + 0 + "].TOT_AMT"));
			chkBookDO.setSuccTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_STATS[" + 0 + "].SUCC_TOT_NUM"));
			chkBookDO.setSuccTotAmt((double) ElemUtil.trimElem("T_GPM_BOOK_STATS[" + 0 + "].SUCC_TOT_AMT"));
			chkBookDO.setFailTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_STATS[" + 0 + "].FAIL_TOT_NUM"));
			chkBookDO.setFailTotAmt((double) ElemUtil.trimElem("T_GPM_BOOK_STATS[" + 0 + "].FAIL_TOT_AMT"));
		}
	}

	/**
	 * 整表更新对账状态为已对账
	 */
	public void updateBookForChkStat(String busiNo, String clrDate) {
		String logFile = PubUtil.getLogFile();

		String sql = String.format("update %s set chk_stat = '%s' where busi_no = '%s' and clr_date = '%s' ",
				TABLE_NAME, BookDO.CHK_STAT_DONE, busiNo, clrDate);

		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "update " + TABLE_NAME);
		}
	}
	/**
	 * 
	 * @param respSql
	 * @param respDate
	 * @param chnlNo
	 */
	public void updateBookSingleChk(String oneExpd,String respSql, String respDate,String chnlNo) {
		String logFile = PubUtil.getLogFile();

		String sql = String.format("update %s set ONE_EXPD_RMRK = '%s' where RESP_SEQ = '%s' and RESP_DATE= '%s' and CHNL_NO='%s'",
				TABLE_NAME,oneExpd, respSql, respDate, chnlNo);

		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "update " + TABLE_NAME);
		}
	}
	
	/**
	 * 更新核心交易状态
	 */
	public void updateBookHostStat(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		String sql = String.format("update %s set host_stat = '%s' where plat_date = '%s' and plat_seq = '%s'", TABLE_NAME,
				bookDO.getHostStat(), bookDO.getPlatDate(), bookDO.getPlatSeq());

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw PubUtil.getBaseException("80001003", e, "update " + TABLE_NAME);
		}

		if (recNum != 1) {
			throw PubUtil.getBaseException("80001003", TABLE_NAME);
		}
	}
	
	/**
	 * 根据请求订单号查询
	 * @param busiNo
	 * @param entrNo
	 * @param reqOrdNo
	 * @return
	 */
	public int getReqOrdNoDO(String busiNo,  String reqOrdNo,String stat) {
		String logFile = PubUtil.getLogFile();
		String sql = String.format("select * from %s where 1=1", V_TABLE_NAME);
		String temp = "";
		if (!StringTool.isNullOrEmpty(busiNo)) {
			temp += String.format(" and BUSI_NO = '" + busiNo + "'");
		}
		if (!StringTool.isNullOrEmpty(reqOrdNo)) {
			temp += String.format(" and REQ_ORD_NO = '" + reqOrdNo + "'");
		}
		if (!StringTool.isNullOrEmpty(stat)) {
			temp += String.format(" and STAT = '" + stat + "'");
		}
		sql = String.format(sql + temp);
		TrcLog.log(logFile, "数据库语句" + sql);
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
		return recNum;
	}
}
