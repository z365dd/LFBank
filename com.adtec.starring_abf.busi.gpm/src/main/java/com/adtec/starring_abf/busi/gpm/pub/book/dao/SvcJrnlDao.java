package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.chk.entity.ChkBookDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : SvcJrnlDao_1_00_001<br>
 * 功能说明: 服务调用Dao<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月27日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180627 		梁举仁	          创建
 */

public class SvcJrnlDao {

	public static final String TABLE_NAME = "T_GPM_SVC_JRNL";
	// 单例模式
	private static SvcJrnlDao inst = null;

	public static synchronized SvcJrnlDao getInstance() {
		if (inst == null) {
			inst = new SvcJrnlDao();
		}
		return inst;
	}

	/**
	 * 根据主键获取服务调用DO实例
	 * 
	 * @param sndRcvFlg
	 * @param reqSys
	 * @param reqDate
	 * @param reqSeq
	 * @return
	 */

	public SvcJrnlDO getSvcJrnlDO(String sndRcvFlg, String reqSys
			, String reqDate, String reqSeq) {
		String logFile = PubUtil.getLogFile();
		String sql = "";
		if (!StringTool.isNullOrEmpty(sndRcvFlg) && !StringTool.isNullOrEmpty(reqSys)
				&& !StringTool.isNullOrEmpty(reqDate) && !StringTool.isNullOrEmpty(reqSeq)) {
			sql = String.format(
					"select * from %s where RECV_SND_FLG = '%s' and req_sys = '%s' "
							+ "and req_date = '%s' and req_seq = '%s' ",
					TABLE_NAME, sndRcvFlg, reqSys, reqDate, reqSeq);
		} else{
			TrcLog.info(logFile, "入参的值不能为空");
			return null;
		}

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
		SvcJrnlDO SvcJrnlDO = new SvcJrnlDO(0);
		return SvcJrnlDO;
	}

	
	/**
	 * 根据主键获取服务调用DO实例
	 * 
	 * @param sndRcvFlg
	 * @param reqSys
	 * @param reqDate
	 * @param reqSeq
	 * @return
	 */

	public SvcJrnlDO getSvcJrnlByPlatDO(String platDate, String platSeq, String ReqSys) {
		String logFile = PubUtil.getLogFile();
		String sql = "";
		if(!StringTool.isNullOrEmpty(platDate) && !StringTool.isNullOrEmpty(platSeq)){
			sql = String.format("select * from "+TABLE_NAME+" where plat_date = '"+platDate+"' "
					+ " and plat_seq = '"+platSeq+"' and req_sys = '"+ReqSys+"'");
		}
		else {
			TrcLog.info(logFile, "入参的值不能为空");
			return null;
		}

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
		SvcJrnlDO SvcJrnlDO = new SvcJrnlDO(0);
		return SvcJrnlDO;
	}

	
	
	/**
	 * 登记登记簿
	 * 
	 * @param svcJrnlDO
	 */
	public void insertSvcJrnl(SvcJrnlDO svcJrnlDO) {
		String logFile = PubUtil.getLogFile();

		svcJrnlDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		@SuppressWarnings("unused")
		int recNum = 0;
		try {
			recNum = dos.insert(TABLE_NAME, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
		}
	}

	/**
	 * 更新服务登记流水表记录(根据主键)
	 * 
	 * @param svcJrnlDO
	 */
	public void updateSvcJrnl(SvcJrnlDO svcJrnlDO) {

		String logFile = PubUtil.getLogFile();

		ElemUtil.delete("T_GPM_SVC_JRNL_WHERE");
		ElemUtil.put("T_GPM_SVC_JRNL_WHERE[0].RECV_SND_FLG", svcJrnlDO.getSndRcvFlg());
		ElemUtil.put("T_GPM_SVC_JRNL_WHERE[0].REQ_SYS", svcJrnlDO.getReqSys());
		ElemUtil.put("T_GPM_SVC_JRNL_WHERE[0].REQ_DATE", svcJrnlDO.getReqDate());
		ElemUtil.put("T_GPM_SVC_JRNL_WHERE[0].REQ_SEQ", svcJrnlDO.getReqSeq());

		// 构造数据对象用于更新
		svcJrnlDO.toDataPool(0);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.update(TABLE_NAME, TABLE_NAME, "T_GPM_SVC_JRNL_WHERE");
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
	 * 获取主机服务调用流水表实例list
	 * 
	 * @param clrDate
	 *            清算日期
	 * @return List<SvcJrnlDO_1_00_001>
	 */
	public String listSvcJrnlForHostChk(ChkBookDO chkBookDO) {
		String logFile = PubUtil.getLogFile();

		String sql = String.format(
				"select b.STAT TRAN_STAT,a.* from T_GPM_SVC_JRNL a,T_GPM_BOOK b where b.plat_date = a.plat_date "
						+ " and b.plat_seq = a.plat_seq and b.chk_flg = '%s' and b.busi_no = '%s' and a.req_sys = '%s'  "
						+ " and a.clr_date = '%s'  ",
						BookDO.CHK_FLG_Y, chkBookDO.getBusiNo(),
						SvcJrnlDO.REQ_SYS_FACT, chkBookDO.getClrDate());

		if (!"0".equals(chkBookDO.getChnlNo())&&!StringTool.isNullOrEmpty(chkBookDO.getChnlNo())) {
			sql = sql + String.format("and b.chnl_no = '%s' ", chkBookDO.getChnlNo());
		}
		if (!"0".equals(chkBookDO.getLegaNo())&&!StringTool.isNullOrEmpty(chkBookDO.getLegaNo())) {
			sql = sql + String.format("and b.lega_no = '%s' ", chkBookDO.getLegaNo());
		}

		TrcLog.log(logFile, "sql[%s]",sql);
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
			TrcLog.error(logFile, "查询T_GPM_SVC_JRNL:sql=[" + sql + "]");
			e.printStackTrace();
			throw new BaseException("80001003", e, "查询T_GPM_SVC_JRNL执行失败");
		}
		return sqlName;
	}

	/**
	 * 整表更新差错标志 (关联差错表)
	 */
	public void updateSvcJrnlForChkErr(String clrDate) {
		String logFile = PubUtil.getLogFile();

		String sql = String.format(
				"update %s t set err_tp = '%s' where clr_date = '%s' and "
						+ "exists(select 1 from T_GPM_CHK_ERR_BOOK where "
						+ " tran_date = t.req_date and tran_seq = t.req_seq and "
						+ " RECV_SND_FLG = t.RECV_SND_FLG and req_sys = t.req_sys)",
				TABLE_NAME, SvcJrnlDO.ERR_TYPE_ERR, clrDate);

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
	 * 获取对账分类编号列表
	 * @param chkBookDo
	 * @return
	 * @throws Exception
	 */
	public List<Object> getChkNoList(ChkBookDO chkBookDo) throws Exception {
		
		String logFile = PubUtil.getLogFile();

		String sql = String.format(
		"select distinct(a.chk_no) from T_GPM_SVC_JRNL a, T_GPM_BOOK b where a.req_sys = '%s' and a.chk_flg = '%s' "
				+ " and a.clr_date = '%s' and  b.plat_date = a.plat_date "
				+ " and b.plat_seq = a.plat_seq and b.chk_flg = '%s' and b.busi_no = '%s'",
		SvcJrnlDO.REQ_SYS_FACT, SvcJrnlDO.CHK_FLG_Y, chkBookDo.getClrDate(),
		BookDO.CHK_FLG_Y, chkBookDo.getBusiNo());

		if (!"0".equals(chkBookDo.getChnlNo())&&!StringTool.isNullOrEmpty(chkBookDo.getChnlNo())) {
			sql = sql + String.format("and b.chnl_no = '%s' ", chkBookDo.getChnlNo());
		}
		if (!"0".equals(chkBookDo.getLegaNo())&&!StringTool.isNullOrEmpty(chkBookDo.getLegaNo())) {
			sql = sql + String.format("and b.lega_no = '%s' ", chkBookDo.getLegaNo());
		}
		
		TrcLog.log(logFile, "sql["+sql+"]");
		JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
		List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, null);
		
		return mapList;
	}

	/**
	 * 更新服务流水表交易状态
	 */
	public void updateSvcJrnlTranStat(SvcJrnlDO svcJrnlDO) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format( "update %s set tran_stat = '%s' where RECV_SND_FLG = '%s' and req_sys = '%s' "
				+ " and req_date = '%s' and req_seq = '%s' ", TABLE_NAME, svcJrnlDO.getTranStat(), 
				svcJrnlDO.getSndRcvFlg(), svcJrnlDO.getReqSys(), svcJrnlDO.getReqDate(), svcJrnlDO.getReqSeq());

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
	 * 更新服务流水表差错标志
	 */
	public void updateSvcJrnlErrTp(SvcJrnlDO svcJrnlDO) {
		String logFile = PubUtil.getLogFile();
		String sql = String.format(
				"update %s set err_TP = '%s' where RECV_SND_FLG = '%s' and req_sys = '%s' "
						+ " and req_date = '%s' and req_seq = '%s' ",
				TABLE_NAME, svcJrnlDO.getErrTp(), svcJrnlDO.getSndRcvFlg(), svcJrnlDO.getReqSys(),
				svcJrnlDO.getReqDate(), svcJrnlDO.getReqSeq());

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
	 * 更新服务流水表交易状态
	 */
	public void updateSvcJrnlStatByPlat(SvcJrnlDO svcJrnlDO) {

		String logFile = PubUtil.getLogFile();
		String sql = String.format(
				"update %s set tran_stat = '%s' where plat_date = '%s' and plat_seq = '%s' ",
				TABLE_NAME, svcJrnlDO.getTranStat(), svcJrnlDO.getPlatDate(), svcJrnlDO.getPlatSeq());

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

		if (recNum < 0) {
			throw PubUtil.getBaseException("80001003", TABLE_NAME);
		}
	}
}
