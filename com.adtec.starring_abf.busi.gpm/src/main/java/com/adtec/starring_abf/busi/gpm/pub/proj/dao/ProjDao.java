package com.adtec.starring_abf.busi.gpm.pub.proj.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ProjDao_1_00_001<br>
 * 功能说明: 缴费项目明细表数据库操作类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月28日 上午08:22:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180628		   杨晨	           创建
 */

public class ProjDao {

	public static final String TABLE_NAME = "T_GPM_PROJ";
	// 单例模式
	private static ProjDao inst = null;

	public static synchronized ProjDao getInstance() {
		if (inst == null) {
			inst = new ProjDao();
		}
		return inst;
	}
	
	/**
	 * 新增缴费项明细表记录
	 * @param ProjDO
	 * @throws Exception 
	 */
	public void insertProj(ProjDO ProjDO) throws Exception
	{
		String logFile = PubUtil.getLogFile();
		
		ProjDO.toDataPool(0);
		IBaseDos dos = DBUtil.getIBaseDos();
		try
		{
			dos.insert(TABLE_NAME, TABLE_NAME);
		}catch(Exception e)
		{
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			String errMsg = DBUtil.getErrMsg(e);
			if ( DBUtil.isInsertRept(sqlCode) ) 
				errMsg = "：数据出现重复!";
			
			e.printStackTrace();
			throw new BaseException("80001003", e, errMsg);  //80001005-数据库操作异常，请联系系统技术人员处理。
		}
	}
	
	/**
	 * 删除缴费项明细表记录
	 * @param busiNo
	 */
	public void deleteProj(String busiNo) {
		
		IBaseDos dos = GpmUtil.getIBaseDos();
		
		String sql = String.format("delete from  %s where busi_no = '%s' ", TABLE_NAME, busiNo);
		
		dos.executeSql(Sql.DELETE, sql, null);
	}
	
	/**
	 * 获取缴费项目DO列表
	 * @param busiNo 业务编号
	 * @return
	 */
	public List<ProjDO> listProj(String busiNo)
	{
		String logFile = PubUtil.getLogFile();
		
		String sql = String.format("select * from %s where busi_no = '%s' ", TABLE_NAME, busiNo);
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
		}
		
		 //将查询出的数据放入list中
		List<ProjDO> projDOList = new ArrayList<ProjDO>();
		for(int i = 0;i<recNum;i++){
			projDOList.add(new ProjDO(i)); 
		}
		return projDOList;
	}
	
	/**
	 * 查询指定层级下缴费项目列表
	 * @param  projDO (业务编号、当前层级序号、上层项目号)
	 * @return
	 */
	public List<ProjDO> listProjForLvlQry(ProjDO projDO)
	{
		String logFile = PubUtil.getLogFile();
		
		String sql = String.format("select * from %s where busi_no = '%s'  ", 
				TABLE_NAME, projDO.getBusiNo());
		
		if ( projDO.getCurLvlSer() != -1 ) {
			sql = sql + "and cur_lvl_ser = " +projDO.getCurLvlSer() ;
		}
		
		if(!StringTool.isNullOrEmpty(projDO.getUpLvlProjNo())){
			sql = sql+" and up_lvl_proj_no = '"+projDO.getUpLvlProjNo()+"'";
		}
		
		IBaseDos dos = DBUtil.getIBaseDos();
		int recNum;
		try {
			recNum = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		} catch (Exception e) {
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
			e.printStackTrace();
			throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
		}
		
		 //将查询出的数据放入list中
		List<ProjDO> projDOList = new ArrayList<ProjDO>();
		for(int i = 0;i<recNum;i++){
			projDOList.add(new ProjDO(i)); 
		}
		return projDOList;
	}
}
