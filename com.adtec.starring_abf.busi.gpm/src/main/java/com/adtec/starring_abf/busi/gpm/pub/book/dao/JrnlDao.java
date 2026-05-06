package com.adtec.starring_abf.busi.gpm.pub.book.dao;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.JrnlDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : JrnlDao_1_00_001<br>
 * 功能说明: 操作流水表Dao<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月26日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180626 		梁举仁	          创建
 */

public class JrnlDao {

	public static final String TABLE_NAME = "T_GPM_JRNL";
	// 单例模式
	private static JrnlDao inst = null;

	public static synchronized JrnlDao getInstance() {
		if (inst == null) {
			inst = new JrnlDao();
		}
		return inst;
	}
	
	/**
	 * 登记操作流水表
	 * @param jrnlDO
	 */
	public void insertJrnl(JrnlDO jrnlDO)
	{
		String logFile = PubUtil.getLogFile();
		
		jrnlDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		try
		{
			dos.insert(TABLE_NAME, TABLE_NAME);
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
	 * @param jrnlDO
	 */
	public void updateJrnl(JrnlDO jrnlDO)
	{
		String logFile = PubUtil.getLogFile();
		String sql = String.format("update %s set stat = '%s', ret_msg = '%s', ret_code = '%s' "
				+ " where plat_date = '%s' and plat_seq = '%s'",
				TABLE_NAME, jrnlDO.getStat(), jrnlDO.getRetMsg(), jrnlDO.getRetCode(), jrnlDO.getPlatDate(),
				jrnlDO.getPlatSeq());
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum = 0;
		try {
			recNum = dos.executeSql(Sql.UPDATE, sql, TABLE_NAME);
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
	
}
