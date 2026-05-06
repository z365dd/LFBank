package com.adtec.starring_abf.busi.gpm.pub.day.dao;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : DayCtrDao_1_00_001<br>
 * 功能说明: 日终处理步骤表数据库操作类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月03日 下午15:50:10<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                       修改人员        修改说明 <br>
 * ==========     =======  ===========================================<br>
 * 2018-07-03     梁举仁            创建<br>
 */

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayCtrDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class DayCtrDao {
	
	public static final String TABLE_NAME = "T_GPM_DAY_CTR";  //表名
	public static final String CLR_TABLE_STEP_NO = "00001";  //表清理步骤号
	
	// 单例模式
	private static DayCtrDao inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected DayCtrDao() {
	
	}

	// 获取实例
	public static synchronized DayCtrDao getInstance() {
		if (inst == null) {
			inst = new DayCtrDao();
		}
		return inst;
	}
	
	/**
	 * 日终处理步骤表详细查询
	 * @param stepNo 步骤号
	 * @return DayCtrDO_1_00_001
	 */
	public DayCtrDO getEndStepDO(String stepNo){
		
		String logFile = PubUtil.getLogFile();
		
		String sql = "SELECT * FROM " + TABLE_NAME + " WHERE STEP_NO='"+stepNo+"'";
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int rec = dos.executeSql(Sql.SELECT, sql, TABLE_NAME);
		if (rec <= 0) {
			TrcLog.info(logFile, TABLE_NAME+"数据不存在, 步骤号["+stepNo+"]");
			return null;
		}
		
		return new DayCtrDO(0);
		
	}
	
	/**
	 * 获取日终处理步骤表对象DO列表
	 * @param flg 有效标志
	 * @return List<DayCtrDO_1_00_001>
	 */
	public List<DayCtrDO> listEndStep(String flg){
		
		String logFile = PubUtil.getLogFile();
		
		List<DayCtrDO> list = new ArrayList<DayCtrDO>();
		
		String sqlWhere = " 1=1 ";
		
		if ( !StringTool.isNullOrEmpty(flg) ) {
			sqlWhere += " AND FLG='"+flg+"' ";
		}
		
		String sql = "SELECT * FROM " + TABLE_NAME + " WHERE " + sqlWhere + " ORDER BY CLR_DATE,STEP_NO";
		
		TrcLog.log(logFile, "sql=["+sql+"]");
		
		int rec = 0;
		IBaseDos dos = DBUtil.getIBaseDos();
		rec = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		if ( rec <= 0 ) {
			TrcLog.error(logFile, "查询无记录");
		}
		
		for (int i=0; i<rec; i++) {
			DayCtrDO tempDO = new DayCtrDO(i);
			list.add(tempDO);
		}
		
		return list;
	}
	
	/**
	 * 修改日终处理步骤表明细
	 * @param tempDO BankParaDO数据对象
	 */
	public void updateEndStep(DayCtrDO tempDO){
		
		String logFile = PubUtil.getLogFile();
		
		String stepNo = tempDO.getStepNo();	//步骤号
		String sqlWhere = "where 1=1 ";
		
		if ( !StringTool.isNullOrEmpty(stepNo) ) {
			sqlWhere += "AND STEP_NO='"+stepNo+"' ";
		}
		
		String sql = "UPDATE " + TABLE_NAME + " SET CLR_DATE='" + tempDO.getDate() + "',"
				+ "STEP_NAME='" + tempDO.getStepName() + "',PROC_STAT='" + tempDO.getProcStat() + "',"
				+ "NOTE_STAT='" + tempDO.getNoteStat() + "',RET_MSG='" + tempDO.getRetMsg() + "',"
				+ "STR_DATE='" + tempDO.getStrDate() + "',STR_TIME='" + tempDO.getStrTime() + "',"
				+ "END_DATE='" + tempDO.getEndDate() + "',END_TIME='" + tempDO.getEndTime() + "',"
				+ "FLG='" + tempDO.getFlg() + "' " + sqlWhere;
		TrcLog.log(logFile, "sql=["+sql+"]");
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int rec = 0;
		try {
			rec = dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80004018",e,"");
		}
		
		if ( rec <= 0 ) {
			TrcLog.error(logFile, "更新数据库记录失败");
			throw new BaseException("80004030");
		}
	}
	
	/**
	 * 修改日终处理步骤表状态
	 * @param stepNo 步骤号
	 * @param srcStat 源状态
	 * @param dstStat 目的状态
	 */
	public void updateEndStepProcStat(String stepNo, String srcStat, String dstStat){
		
		String logFile = PubUtil.getLogFile();
		
		String sqlWhere = "where 1=1 ";
		
		if ( !StringTool.isNullOrEmpty(stepNo) ) {
			sqlWhere += "AND STEP_NO='"+stepNo+"' ";
		}
		if ( !StringTool.isNullOrEmpty(srcStat) ) {
			sqlWhere += "AND PROC_STAT='"+srcStat+"' ";
		}
		
		String sql = "UPDATE " + TABLE_NAME + " SET PROC_STAT='" + dstStat + "' " + sqlWhere;
		TrcLog.log(logFile, "sql=["+sql+"]");
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int rec = 0;
		try {
			rec = dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80004018",e,"");
		}
		
		if ( rec <= 0 ) {
			TrcLog.error(logFile, "更新数据库记录失败");
			throw new BaseException("80004030");
		}
	}
	
	/**
	 * 修改日终处理步骤表通知状态
	 * @param stepNo 步骤号
	 * @param srcStat 源状态
	 * @param dstStat 目的状态
	 */
	public void updateEndStepNoteStat(String stepNo, String srcStat, String dstStat){
		
		String logFile = PubUtil.getLogFile();
		
		String sqlWhere = "where 1=1 ";
		
		if ( !StringTool.isNullOrEmpty(stepNo) ) {
			sqlWhere += "AND STEP_NO='"+stepNo+"' ";
		}
		if ( !StringTool.isNullOrEmpty(srcStat) ) {
			sqlWhere += "AND NOTE_STAT='"+srcStat+"' ";
		}
		
		String sql = "UPDATE " + TABLE_NAME + " SET NOTE_STAT='" + dstStat + "' " + sqlWhere;
		TrcLog.log(logFile, "sql=["+sql+"]");
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int rec = 0;
		try {
			rec = dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80004018",e,"");
		}
		
		if ( rec <= 0 ) {
			TrcLog.error(logFile, "更新数据库记录失败");
			throw new BaseException("80004030");
		}
	}
	/**
	 * 源表数据插入目标表数据
	 * @param srcTab
	 * @param dstTab
	 * @param sqlWhere
	 * @throws Exception
	 */
	public void insertSrcToDst(String srcTab, String dstTab, String sqlWhere) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		String sqlInsert = "INSERT INTO " + dstTab + " SELECT * FROM " + srcTab + "" + " WHERE 1=1 AND " + sqlWhere;

		TrcLog.log(logFile, "sqlInsert=" + sqlInsert + "");

		IBaseDos dos = DBUtil.getIBaseDos();

		try {
			dos.executeSql(Sql.INSERT, sqlInsert, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80004018", e, "数据迁移失败");
		}
		
	}
	/**
	 * 删除表数据
	 * @param tabName
	 * @param sqlWhere
	 * @throws Exception
	 */
	public void deleteTabData(String tabName, String sqlWhere) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		String sqlDel = "DELETE FROM " + tabName + " WHERE " + sqlWhere;
		TrcLog.log(logFile, "sqlDel=" + sqlDel + "");

		IBaseDos dos = DBUtil.getIBaseDos();

		try {
			dos.executeSql(Sql.DELETE, sqlDel, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80004018", e, "数据清理失败");
		}
		
	}
	/**
	 * 删除表数据
	 * @param tabName
	 * @param sqlWhere
	 * @throws Exception
	 */
	public void truncateTabData(String tabName, String sqlWhere) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		String sqlDel = "TRUNCATE TABLE " + tabName ;
		TrcLog.log(logFile, "sqlDel=" + sqlDel + "");

		IBaseDos dos = DBUtil.getIBaseDos();

		try {
			dos.executeSql(Sql.UPDATE, sqlDel, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace();
			throw new BaseException("80004018", e, "数据清理失败");
		}
		
	}
	/**
	 * 修改表
	 * @param tabName
	 * @throws Exception
	 */
	public void alterTab(String sql) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		IBaseDos dos = DBUtil.getIBaseDos();
		
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			if ( 14312 == sqlCode ) {//已存在分区，直接返回成功
				return;
			}
			
			throw new BaseException("30070001",e,"");
		}
		
	}
	/**
	 * 整理表空间
	 * @param tabName
	 * @throws Exception
	 */
	public void procTabSpace(String tabName) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		String sql = "alter table "+tabName+" enable row movement;";
		IBaseDos dos = DBUtil.getIBaseDos();
		
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			throw new BaseException("30070001",e,"");
		}
		
		sql = "alter table "+tabName+" shrink space cascade;";
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			throw new BaseException("30070001",e,"");
		}
		
		sql = "alter table "+tabName+" disable row movement;";
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			throw new BaseException("30070001",e,"");
		}
	}
	/**
	 * 创建临时表
	 * @param tabName
	 * @throws Exception
	 */
	public void createJrnlTab(String tabName, String tabTmpl) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		String data = ParaBusiBaseDO.getTablespaceData();
		String index = ParaBusiBaseDO.getTablespaceIndex();
		
		//以模版表建立临时表
		String sql = "create table "+tabName+" tablespace " +data+ "  as select * from "+tabTmpl+" where 1=2 ";
		TrcLog.log(logFile, "sql["+sql+"]");
		IBaseDos dos = DBUtil.getIBaseDos();
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("30070001",e,"create "+tabName);
		}
		
		//为临时表创建索引
		String sqlFirstIndex = "create unique index U1_"+tabName+" on "+tabName
				              +" (PLAT_DATE ASC,PLAT_SEQ ASC) tablespace " + index;
		TrcLog.log(logFile, "sqlFirstIndex["+sqlFirstIndex+"]");
		try {
			dos.executeSql(Sql.UPDATE, sqlFirstIndex, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("30070001",e,"create unique index "+tabName);
		}
		
		String sqlSecIndex = "create unique index U2_"+tabName+" on "+tabName
	              +" (REQ_DATE ASC,REQ_SEQ ASC,CHNL_NO ASC) tablespace " + index;
		TrcLog.log(logFile, "sqlSecIndex["+sqlSecIndex+"]");
		try {
			dos.executeSql(Sql.UPDATE, sqlSecIndex, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("30070001",e,"create unique index "+tabName);
		}
		
		String sqlThirdIndex = "create index I1_"+tabName+" on "+tabName
	              +" (WHOLE_SEQ ASC) tablespace " + index;
		TrcLog.log(logFile, "sqlThirdIndex["+sqlThirdIndex+"]");
		try {
			dos.executeSql(Sql.UPDATE, sqlThirdIndex, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("30070001",e,"create unique index "+tabName);
		}
	}
	/**
	 * 删除表
	 * @param tabName
	 * @throws Exception
	 */
	public void dropTab(String tabName) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		
		String sql = "DROP TABLE " + tabName;
		
		IBaseDos dos = DBUtil.getIBaseDos();
		
		try {
			dos.executeSql(Sql.UPDATE, sql, null);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("30070001",e,"drop "+tabName);
		}
		
	}
}
