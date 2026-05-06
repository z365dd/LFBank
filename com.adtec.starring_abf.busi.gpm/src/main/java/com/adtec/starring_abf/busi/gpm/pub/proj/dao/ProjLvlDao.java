package com.adtec.starring_abf.busi.gpm.pub.proj.dao;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjLvlDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class ProjLvlDao {
		
	public static final String TABLE_NAME = "T_GPM_PROJ_LVL";
	// 单例模式
	private static ProjLvlDao inst = null;

	public static synchronized ProjLvlDao getInstance() {
		if (inst == null) {
			inst = new ProjLvlDao();
		}
		return inst;
	}

	/**
	 * 新增缴费项层级表记录
	 * @param ProjLvlDO
	 */
	public void insertProjLvl(ProjLvlDO ProjLvlDO)
	{
		String logFile = PubUtil.getLogFile();
		
		ProjLvlDO.toDataPool(0);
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
	 * 删除缴费项层级表记录
	 * @param busiNo
	 */
	public void deleteProjLvl(String busiNo) {
		
		IBaseDos dos = GpmUtil.getIBaseDos();
		
		String sql = String.format("delete from  %s where busi_no = '%s' ", TABLE_NAME, busiNo);
		
		dos.executeSql(Sql.DELETE, sql, null);
	}
}
