package com.adtec.starring_abf.busi.gpm.pub.day.dao;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : DayClrTabDao_1_00_001<br>
 * 功能说明: 日终参数配置表数据库操作类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月3日 下午15:59:10<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-07-03     梁举仁                         创建<br>
 */

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayClrTabDO;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class DayClrTabDao {
	
	public static final String TABLE_NAME = "T_GPM_DAY_CLR_TAB";  //表名
	
	// 单例模式
	private static DayClrTabDao inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected DayClrTabDao() {
	
	}

	// 获取实例
	public static synchronized DayClrTabDao getInstance() {
		if (inst == null) {
			inst = new DayClrTabDao();
		}
		return inst;
	}
	
	/**
	 * 获取日终处理步骤表对象DO列表
	 * @return List<DayClrTabDO_1_00_001>
	 */
	public List<DayClrTabDO> listEndPara(){
		
		String logFile = PubUtil.getLogFile();
		
		List<DayClrTabDO> list = new ArrayList<DayClrTabDO>();
		
		String sql = "SELECT * FROM " + TABLE_NAME;
		
		TrcLog.log(logFile, "sql=["+sql+"]");
		
		int rec = 0;
		IBaseDos dos = DBUtil.getIBaseDos();
		rec = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
		if ( rec <= 0 ) {
			TrcLog.error(logFile, "查询无记录");
		}
		
		for (int i=0; i<rec; i++) {
			DayClrTabDO tempDO = new DayClrTabDO(i);
			list.add(tempDO);
		}
		
		return list;
	}
}
