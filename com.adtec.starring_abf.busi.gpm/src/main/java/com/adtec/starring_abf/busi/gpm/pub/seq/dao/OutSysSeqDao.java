package com.adtec.starring_abf.busi.gpm.pub.seq.dao;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.seq.entity.OutSysSeqDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class OutSysSeqDao {
	public static final String TABLE_NAME = "T_GPM_OUT_SYS_SEQ";
	// 单例模式
	private static OutSysSeqDao inst = null;

	public static synchronized OutSysSeqDao getInstance() {
		if (inst == null) {
			inst = new OutSysSeqDao();
		}
		return inst;
	}
	
	/**
	 * 获取外部系统流水号配置表DO
	 * @param outSys
	 * @param subOutSys
	 * @return
	 */
	public OutSysSeqDO getOutSysSeqDO(String outSys,String subOutSys)
	{
		String logFile = PubUtil.getLogFile();
		
		String sqlWhere = "";
		if(!StringTool.isNullOrEmpty(subOutSys))
		{
			sqlWhere += "and sub_out_sys = '"+subOutSys+"'";
		}
		String sql = String.format("select * from %s where comp_no = '%s' and out_sys = '%s' ", 
				TABLE_NAME,
				GpmUtil.getModlNo(),outSys,
				sqlWhere);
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
		OutSysSeqDO outSysSeqDO = new OutSysSeqDO(0);
		return outSysSeqDO;
	}
}
