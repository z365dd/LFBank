package com.adtec.starring_abf.busi.gpm.pub.proj.dao;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ProjInfoDao_1_00_001<br>
 * 功能说明: 缴费项目信息表数据库操作类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月27日 下午20:09:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180627		   杨晨	           创建
 */

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjInfoDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class ProjInfoDao {
	
	public static final String TABLE_NAME = "T_GPM_PROJ_INFO";
	// 单例模式
	private static ProjInfoDao inst = null;

	public static synchronized ProjInfoDao getInstance() {
		if (inst == null) {
			inst = new ProjInfoDao();
		}
		return inst;
	}
	
	
	/**
	 * 根据主键获取缴费项目信息表实例
	 * @param busiNo
	 * @return
	 */
	public ProjInfoDO getProjInfoDO(String busiNo)
	{
		String logFile = PubUtil.getLogFile();
		
		String sql = String.format("select * from %s where busi_no = '%s' ", TABLE_NAME, busiNo);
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
		ProjInfoDO ProjInfoDO = new ProjInfoDO(0);
		return ProjInfoDO;
	}
	
	
	/**
	 * 获取缴费项信息DO列表
	 * @param busiNo 业务编号
	 * @return
	 */
	public List<ProjInfoDO> listProjInfo(String busiNo)
	{
		String logFile = PubUtil.getLogFile();
		
		String sql = String.format("select * from %s ", TABLE_NAME);
		if(!StringTool.isNullOrEmpty(busiNo)){
			sql = sql+" where busi_no = '"+busiNo+"'";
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
		List<ProjInfoDO> projInfoDOList = new ArrayList<ProjInfoDO>();
		for(int i = 0;i<recNum;i++){
			projInfoDOList.add(new ProjInfoDO(i)); 
		}
		return projInfoDOList;
	}
	
	/**
	 * 生效缴费项信息
	 * @param projInfoDO
	 */
	public void mergeProjInfo(ProjInfoDO projInfoDO)
	{
		String logFile = PubUtil.getLogFile();
		
		//查询参数记录是否存在
		String sql = String.format("select * from %s where busi_no = '%s' ", 
					TABLE_NAME,
					projInfoDO.getBusiNo());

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
		
		if(recNum == 0){//无记录，则插入
			projInfoDO.toDataPool(0);
			try {
				dos.insert(TABLE_NAME, TABLE_NAME);
			} catch (Exception e) {
				String sqlStat = DBUtil.getSQLState(e);
				int sqlCode = DBUtil.getErrCode(e);
				TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
				e.printStackTrace();
				throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
			}
		}else{//存在记录，则更新
			sql = String.format("update %s set lvl_num = '%s', mod_brch = '%s', mod_tlr_no = '%s',"
					+ " mod_dt = '%s' where busi_no = '%s' ", TABLE_NAME, projInfoDO.getLvlNum(),
					projInfoDO.getRegBrch(), projInfoDO.getRegTlrNo(),projInfoDO.getRegDt(),
					projInfoDO.getBusiNo());
			try
			{
				recNum = dos.executeSql(Sql.UPDATE, sql, null);
			}catch(Exception e)
			{
				String sqlStat = DBUtil.getSQLState(e);
				int sqlCode = DBUtil.getErrCode(e);
				TrcLog.error(logFile,  "数据库操作失败:sqlState["+sqlStat+"]sqlcode["+sqlCode+"]" );
				e.printStackTrace();
				throw new BaseException("80001005", e);  //80001005-数据库操作异常，请联系系统技术人员处理。
			}
			
			if ( recNum != 1 ) {
				throw new BaseException("80001005","更新记录数非1条");
			}
		}
	}

}
