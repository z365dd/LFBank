package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemConfDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : BookBusiElemConfDao_1_00_001<br>
 * 功能说明: 登记簿Dao<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月16日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180716 		梁举仁	          创建
 */

public class BookBusiElemConfDao {
	
	public static final String TABLE_NAME = "T_GPM_BOOK_BUSI_ELEM_CONF";
	String logFile = PubUtil.getLogFile();
	// 单例模式
	private static BookBusiElemConfDao inst = null;

	public static synchronized BookBusiElemConfDao getInstance() {
		if (inst == null) {
			inst = new BookBusiElemConfDao();
		}
		return inst;
	}
	
	/**
	 * 根据主键获取登记簿DO实例
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public BookBusiElemConfDO getBookBusiElemConfDO(BookBusiElemConfDO bookBusiElemConfDO)
	{
		String sql = "";
		sql = String.format("select * from %s where busi_no = '%s' and tran_code = '%s' and elem_key = '%s'", 
			TABLE_NAME,
			bookBusiElemConfDO.getBusiNo(),
			bookBusiElemConfDO.getTranCode(),
			bookBusiElemConfDO.getElemKey());
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
		}
		if(recNum <= 0){
			TrcLog.info(logFile, "获取表记录不存在");
			return null;
		}
		BookBusiElemConfDO bookBusiElemConfDONew = new BookBusiElemConfDO(0);
		return bookBusiElemConfDONew;
	}
	
	/**
	 * 登记登记簿
	 * @param bookBusiElemConfDO
	 */
	public void insertBookBusiElemConf(BookBusiElemConfDO bookBusiElemConfDO)
	{		
		bookBusiElemConfDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try
		{
			recNum = dos.insert(TABLE_NAME, TABLE_NAME);
		}catch(Exception e)
		{
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
		}
	}
	
	/**
	 * 更新登记簿流水表记录(根据主键)
	 * @param bookBusiElemConfDO
	 */
	public void updateBookBusiElemConf(BookBusiElemConfDO bookBusiElemConfDO)
	{
		
		ElemUtil.delete("T_GPM_BOOK_BUSI_ELEM_CONF_WHERE");
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF_WHERE[0].BUSI_NO", bookBusiElemConfDO.getBusiNo());
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF_WHERE[0].TRAN_CODE", bookBusiElemConfDO.getTranCode());
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF_WHERE[0].ELEM_KEY", bookBusiElemConfDO.getElemKey());
				
		// 构造数据对象用于更新
		bookBusiElemConfDO.toDataPool(0);
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try
		{
			recNum = dos.update(TABLE_NAME, TABLE_NAME, "T_GPM_BOOK_BUSI_ELEM_CONF_WHERE");
		}catch(Exception e)
		{
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
		}
		
		if ( recNum != 1 ) {
			throw new BaseException("80001005","更新记录总数有误");
		}
	}
	
	/**
	 * 
	 * @param txCode
	 * @param busiNo
	 * @return
	 */
	public List<BookBusiElemConfDO> ListBookBusiElemConf(String txCode, String busiNo, String flag) {
		
		List<BookBusiElemConfDO> list = new ArrayList<BookBusiElemConfDO>();
		TrcLog.info(logFile,  "数据为。。。。txcode.." +txCode+"....业务编号。。。"+busiNo+"......标志。。。"+flag);
		String temp = "";
		if(!StringTool.isNullOrEmpty(txCode)){
			temp = String.format(" and TRAN_CODE = '"+txCode+"'");
		}
		if(!StringTool.isNullOrEmpty(busiNo)){
			temp = String.format(temp + " and BUSI_NO = '"+busiNo+"'");
		}
		
		String sql = String
				.format("select * from t_gpm_book_busi_elem_conf where RECV_SND_FLG = '" + flag + "'" + temp);

		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		if (recNum <= 0) {
			TrcLog.info(logFile, "获取表" + TABLE_NAME + "记录不存在");
		}
		// 将查询出的数据放入list中
		for (int i = 0; i < recNum; i++) {
			list.add(new BookBusiElemConfDO(i));
		}
		return list;
	}
}
