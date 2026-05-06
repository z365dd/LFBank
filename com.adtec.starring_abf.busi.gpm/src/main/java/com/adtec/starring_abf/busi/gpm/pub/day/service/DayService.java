package com.adtec.starring_abf.busi.gpm.pub.day.service;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : DayService_1_00_001<br>
 * 功能说明: 日终处理服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月03日 下午16:05:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                      修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-07-03     梁举仁                         创建<br>
 */

import java.util.List;
import java.util.Map;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dataelem.DataElemItem;
import com.adtec.starring.struct.dataelem.DataElement;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.day.dao.DayClrTabDao;
import com.adtec.starring_abf.busi.gpm.pub.day.dao.DayCtrDao;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayClrTabDO;
import com.adtec.starring_abf.busi.gpm.pub.day.entity.DayCtrDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class DayService {
	
	// 单例模式
	private static DayService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected DayService() {
		
	}

	public static synchronized DayService getInstance() {
		if (inst == null) {
			inst = new DayService();
		}
		return inst;
	}
	
	/**
	 * 从接口数据对象构造日终步骤实例对象DO
	 * @return DayCtrDO_1_00_001 日终步骤实例对象DO
	 * @throws Exception
	 */
	public DayCtrDO buildEndStepDO() throws Exception {
		String logFile = PubUtil.getLogFile();
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]type["+svcLogic.getLogicType()+"]");
		
		DayCtrDO tempDO = new DayCtrDO();
		
		if ( isKeyExist(req, "STEP_NO") ){
			tempDO.setStepNo(CommUtil.trim((String)req.getValue("STEP_NO", 0)));
		}
		if ( isKeyExist(req, "TRAN_DATE") ){
			tempDO.setDate(CommUtil.trim((String)req.getValue("TRAN_DATE", 0)));
		}
		
		return tempDO;
	}
	
	/**
	 * 日终清理表
	 * @param stepNo 步骤号
	 * @throws Exception
	 */
	public void doDayClrTab(String stepNo) throws Exception  {
		
		String logFile = PubUtil.getLogFile();
		DayClrTabDao  dayClrTabDao = DayClrTabDao.getInstance();
		
		//获取日终清理表信息
		List<DayClrTabDO> list = dayClrTabDao.listEndPara();
		int flg = 0;
		String retMsg = "";
		for(DayClrTabDO endParaDO : list){
			String srcTable = endParaDO.getSrcTabName();		//源表名
			String dstTable = endParaDO.getDstTabName();	//数据移入表名
			String tabType = endParaDO.getTabTp();			//表类型
			String whereExpr = endParaDO.getWhereExpr();	//where表达式
			
			if ( DayClrTabDO.TAB_TP_NORMAL.equals(tabType) ) {//普通表
				try {
					//将源表数据插入目标表中
					DayCtrDao.getInstance().insertSrcToDst(srcTable, dstTable, whereExpr);
					//删除源表数据
					DayCtrDao.getInstance().deleteTabData(srcTable, whereExpr);
					
					
				} catch (Exception e) {
					DBUtil.rollback();
					flg = 1;
					retMsg = e.getMessage();
					TrcLog.error(logFile, "["+GpmUtil.getExceptionAllinformation(e)+"]");
					continue;
				}
				DBUtil.commit();
			} else {//分区表
				try {
					bakData(srcTable, dstTable, whereExpr);
				} catch (Exception e) {
					DBUtil.rollback();
					flg = 1;
					retMsg = e.getMessage();
					TrcLog.error(logFile, "["+GpmUtil.getExceptionAllinformation(e)+"]");
					continue;
				}
			}

		}
		if ( flg == 1 ) {
			throw new BaseException("20000000",retMsg);
		}
		
	}
	private void bakData(String srcTable, String dstTable, String whereExpr) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		TrcLog.log(logFile, "srcTable["+srcTable+"]dstTable["+dstTable+"]whereExpr["+whereExpr+"]");
		
		String clrDate = CommUtil.addDay(PubUtil.getPlatDate(), -1);
		if ( "T_GPM_JRNL".equals(srcTable.toUpperCase())) {
			bakJrnlData(srcTable, dstTable, clrDate, whereExpr);
		} else if ( "T_GPM_BOOK".equals(srcTable.toUpperCase()) ) {
			bakBookData(srcTable, dstTable, clrDate,whereExpr);
		} else if ( "T_GPM_BOOK_AUX".equals(srcTable.toUpperCase()) ) {
			bakBookAuxData(srcTable, dstTable, clrDate, whereExpr);
		} else if ( "T_GPM_SVC_JRNL".equals(srcTable.toUpperCase()) ) {
			bakSvcJrnlData(srcTable, dstTable, clrDate, whereExpr);
		} else {
			bakBookData(srcTable, dstTable, clrDate,whereExpr);
		}
		
	}
	/**
	 * 备份svcJrnl表数据
	 * @param srcTabName
	 * @param dstTabName
	 * @param clrDate
	 * @throws Exception
	 */
	public void bakSvcJrnlData(String srcTabName, String dstTabName, String clrDate, String sqlWhere) throws Exception {
		
		DayCtrDao dayCtr = DayCtrDao.getInstance();
		
//		Map<String,Object> localMap = PubUtil.getLocalMap();
//		ParaBusiBaseDO_1_00_001 busiBase = (ParaBusiBaseDO_1_00_001)localMap.get("ParaBusiBase");

//		//创建分区
//		String sql = "ALTER TABLE "+dstTabName+" ADD  PARTITION D_"+clrDate+"  VALUES ('"+clrDate+"') tablespace "+busiBase.getTablespaceData()+" ";
//		dayCtr.alterTab(sql);
		//将流水表数据插入到日期流水表中
		dayCtr.insertSrcToDst(srcTabName, dstTabName, sqlWhere);	
		//删除原表数据
		dayCtr.deleteTabData(srcTabName, sqlWhere);
		
//		sql = "ALTER INDEX U1_GPM_SVC_JRNL_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX I1_GPM_SVC_JRNL_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
		
		
		DBUtil.commit();
		
	}
	/**
	 * 备份bookAux表数据
	 * @param srcTabName
	 * @param dstTabName
	 * @param clrDate
	 * @throws Exception
	 */
	public void bakBookAuxData(String srcTabName, String dstTabName, String clrDate, String sqlWhere) throws Exception {
		
		DayCtrDao dayCtr = DayCtrDao.getInstance();
		
//		Map<String,Object> localMap = PubUtil.getLocalMap();
//		ParaBusiBaseDO_1_00_001 busiBase = (ParaBusiBaseDO_1_00_001)localMap.get("ParaBusiBase");

//		//创建分区
//		String sql = "ALTER TABLE "+dstTabName+" ADD  PARTITION D_"+clrDate+"  VALUES ('"+clrDate+"') tablespace "+busiBase.getTablespaceData()+" ";
//		dayCtr.alterTab(sql);
		//将流水表数据插入到日期流水表中
		dayCtr.insertSrcToDst(srcTabName, dstTabName, sqlWhere);	
		//删除原表数据
		dayCtr.deleteTabData(srcTabName, sqlWhere);
		
//		sql = "ALTER INDEX U1_GPM_BOOK_AUX_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
		
		
		DBUtil.commit();
		
	}
	/**
	 * 备份book表数据
	 * @param srcTabName
	 * @param dstTabName
	 * @param clrDate
	 * @throws Exception
	 */
	public void bakBookData(String srcTabName, String dstTabName, String clrDate, String sqlWhere) throws Exception {
		
		DayCtrDao dayCtr = DayCtrDao.getInstance();
		
//		Map<String,Object> localMap = PubUtil.getLocalMap();
//		ParaBusiBaseDO_1_00_001 busiBase = (ParaBusiBaseDO_1_00_001)localMap.get("ParaBusiBase");

//		//创建分区
//		String sql = "ALTER TABLE "+dstTabName+" ADD  PARTITION D_"+clrDate+"  VALUES ('"+clrDate+"') tablespace "+busiBase.getTablespaceData()+" ";
//		dayCtr.alterTab(sql);
		//将流水表数据插入到日期流水表中
		dayCtr.insertSrcToDst(srcTabName, dstTabName, sqlWhere);	
		//删除原表数据
		dayCtr.deleteTabData(srcTabName, sqlWhere);
		
//		sql = "ALTER INDEX U1_GPM_BOOK_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX U2_GPM_BOOK_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX I1_GPM_BOOK_HIST REBUILD  ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX I2_GPM_BOOK_HIST REBUILD  ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX I3_GPM_BOOK_HIST REBUILD  ONLINE ";
//		dayCtr.alterTab(sql);
		
		DBUtil.commit();
		
	}
	/**
	 * 备份jrnl表数据
	 * @param srcTabName
	 * @param dstTabName
	 * @throws Exception
	 */
	public void bakJrnlData(String srcTabName, String dstTabName, String clrDate, String sqlWhere) throws Exception {
		
		DayCtrDao dayCtr = DayCtrDao.getInstance();
//		//创建日期流水表
//		dayCtr.createJrnlTab(srcTabName+"_"+clrDate, dstTabName);
		//将流水表数据插入到日期流水表中
		dayCtr.insertSrcToDst(srcTabName, dstTabName, sqlWhere);
		//删除原表数据
		dayCtr.deleteTabData(srcTabName, sqlWhere);
		
//		Map<String,Object> localMap = PubUtil.getLocalMap();
//		ParaBusiBaseDO_1_00_001 busiBase = (ParaBusiBaseDO_1_00_001)localMap.get("ParaBusiBase");
//		//创建分区
//		String sql = "ALTER TABLE "+dstTabName+" ADD  PARTITION D_"+clrDate+"  VALUES ('"+clrDate+"') tablespace "+busiBase.getTablespaceData()+"";
//		dayCtr.alterTab(sql);
//		//将日期流水表数据导入分区表
//		sql = "ALTER TABLE "+dstTabName+"  EXCHANGE  PARTITION D_"+clrDate+"  WITH table "+srcTabName+"_"+clrDate+" without validation";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX U1_GPM_JRNL_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX U2_GPM_JRNL_HIST REBUILD ONLINE ";
//		dayCtr.alterTab(sql);
//		
//		sql = "ALTER INDEX I1_GPM_JRNL_HIST REBUILD  ONLINE ";
//		dayCtr.alterTab(sql);
		
		DBUtil.commit();
		
//		dayCtr.dropTab(srcTabName+"_"+clrDate);
	}
	/**
	 * 执行日终步骤
	 * @param stepNo 步骤号
	 * @throws Exception
	 */
	public void doDayEnd(String stepNo) throws Exception  {
		
		if(DayCtrDao.CLR_TABLE_STEP_NO.equals(stepNo)){
			this.doDayClrTab(stepNo);
		}
		
	}
	
	/**
	 * 调用日终日切组件，通知日终结果
	 * @param compNo 组件号
	 * @param tntNo 租户号
	 * @param stepNo 步骤号
	 * @param stat 处理状态
	 * @param rsltMsg 处理信息
	 * @param tranDate 交易日期
	 * @throws Exception
	 */
	public void callDay(String compNo, String tntNo, String stepNo, 
			String stat, String rsltMsg, String tranDate) throws Exception  {
		
		String logFile = PubUtil.getLogFile();
		
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		CompSDO reqBody = (CompSDO)req.getValue("TDAYENDPASV_REQ");
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]type["+svcLogic.getLogicType()+"]");
		
		reqBody.setValue("COMP_NO", compNo, 0);
		reqBody.setValue("TNT_NO", tntNo, 0);
		reqBody.setValue("STEP_NO", stepNo, 0);
		reqBody.setValue("STAT", stat, 0);
		reqBody.setValue("RSLT_MSG", rsltMsg, 0);
		reqBody.setValue("TRAN_DATE", tranDate, 0);
		
		PubUtil.dtaCall("GPM_OUTPUT", "TDayEndPasv");
		
	}
	
	/**
	 *  检查对象下的属性字段是否存在
	 * @param sdo 对象
	 * @param key 属性
	 * @return
	 */
	private boolean isKeyExist(CompSDO sdo, String key) {
		DataElement elem = sdo.getDataElement();
		Map<String, DataElemItem> items = elem.getItemList();
		DataElemItem item = items.get(key);
		if (item == null) {
			return false;
		} else {
			return true;
		}
	}
}
