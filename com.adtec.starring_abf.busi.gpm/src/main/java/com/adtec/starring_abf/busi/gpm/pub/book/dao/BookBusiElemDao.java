package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : BookBusiElemDao_1_00_001<br>
 * 功能说明: 登记簿Dao<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月16日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180716 梁举仁 创建
 */

public class BookBusiElemDao {

	public static final String TABLE_NAME = "T_GPM_BOOK_BUSI_ELEM";
	// 单例模式
	private static BookBusiElemDao inst = null;

	public static synchronized BookBusiElemDao getInstance() {
		if (inst == null) {
			inst = new BookBusiElemDao();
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
	public BookBusiElemDO getBookBusiElemDO(BookBusiElemDO bookBusiElemDO) {
		String logFile = PubUtil.getLogFile();
		String sql = "";
		sql = String.format("select * from %s where plat_date = '%s' and plat_seq = '%s' and elem_key = '%s'",
				TABLE_NAME, bookBusiElemDO.getPlatDate(), bookBusiElemDO.getPlatSeq(), bookBusiElemDO.getElemKey());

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
		BookBusiElemDO bookBusiElemDONew = new BookBusiElemDO(0);
		return bookBusiElemDONew;
	}

	/**
	 * 
	 * @param bookBusiElemDO
	 * @return
	 */
	public List<BookBusiElemDO> listBookBusiElemDO(BookBusiElemDO bookBusiElemDO) {

		String logFile = PubUtil.getLogFile();
		String sql = "";
		String temp = "";
		if (!StringTool.isNullOrEmpty(bookBusiElemDO.getPlatDate())) {
			temp += String.format(" and plat_date = '" + bookBusiElemDO.getPlatDate() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookBusiElemDO.getPlatSeq())) {
			temp += String.format(" and plat_seq = '" + bookBusiElemDO.getPlatSeq() + "'");
		}
		if (!StringTool.isNullOrEmpty(bookBusiElemDO.getElemKey())) {
			temp += String.format(" and elem_key = '" + bookBusiElemDO.getElemKey() + "'");
		}
		sql = String.format("select * from " + TABLE_NAME + " where 1=1" + temp);
		
		int recNum = 0;
		IBaseDos dos = DBUtil.getIBaseDos();
		recNum = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		if (recNum <= 0) {
			
		}
		List<BookBusiElemDO> list = new ArrayList<>();
		// 返回list赋值
		for (int i = 0; i < recNum; i++) {
			BookBusiElemDO recvDtlTmpDO = new BookBusiElemDO(i);
			list.add(recvDtlTmpDO);
		}
		return list;
	}

	/**
	 * 登记登记簿
	 * 
	 * @param bookBusiElemDO
	 */
	public void insertBookBusiElem(BookBusiElemDO bookBusiElemDO) {
		String logFile = PubUtil.getLogFile();

		bookBusiElemDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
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
	 * 更新登记簿流水表记录(根据主键)
	 * 
	 * @param bookBusiElemDO
	 */
	public void updateBookBusiElem(BookBusiElemDO bookBusiElemDO) {

		String logFile = PubUtil.getLogFile();

		ElemUtil.delete("T_GPM_BOOK_BUSI_ELEM_WHERE");
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_WHERE[0].PLAT_DATE", bookBusiElemDO.getPlatDate());
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_WHERE[0].PLAT_SEQ", bookBusiElemDO.getPlatSeq());
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_WHERE[0].ELEM_KEY", bookBusiElemDO.getElemKey());

		// 构造数据对象用于更新
		bookBusiElemDO.toDataPool(0);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.update(TABLE_NAME, TABLE_NAME, "T_GPM_BOOK_BUSI_ELEM_WHERE");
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
}
