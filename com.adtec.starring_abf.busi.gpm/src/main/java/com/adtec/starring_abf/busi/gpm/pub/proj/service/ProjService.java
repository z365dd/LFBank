package com.adtec.starring_abf.busi.gpm.pub.proj.service;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ProjService_1_00_001<br>
 * 功能说明: 缴费项目表工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月28日 上午08:42:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180628		    杨晨		  创建
 */

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjInfoDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjLvlDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjInfoDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjLvlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class ProjService {
	
	// 单例模式
	private static ProjService inst = null;

	public static synchronized ProjService getInstance() {
		if (inst == null) {
			inst = new ProjService();
		}
		return inst;
	}

	/**
	 * 构造平台数据对象到DO实例
	 * @return projInfoDO
	 */
	public ProjInfoDO buildProjInfoDO() {

		String logFile = PubUtil.getLogFile(); // 日志文件名	
		ProjInfoDO projInfoDO = new ProjInfoDO();
		//Map<String, Object> localMap = PubUtil.getLocalMap();
		//ParaBusiBaseDO_1_00_001 paraBusiBaseDO = new ParaBusiBaseDO_1_00_001();
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqCompSDO = ElemUtil.getRootSDO(inElemName);
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");
		String busiNo = CommUtil.trim((String) reqCompSDO.getValue("BUSI_NO")); 
		String flag = CommUtil.trim((String) reqCompSDO.getValue("FLG")); 
		
		projInfoDO.setBusiNo(busiNo);  //业务编号
		projInfoDO.setBusiName(ParaBusiBaseDO.getBusiName());         //业务名称
		projInfoDO.setLvlNum((long) reqCompSDO.getValue("LVL_NUM"));  //层级数量
		projInfoDO.setRegBrch((String)gpmPub.getValue("BRCH"));       //机构号
		projInfoDO.setRegTlrNo((String)gpmPub.getValue("TLR_NO"));    //柜员号
		projInfoDO.setRegDt((String)gpmPub.getValue("SYS_DT"));       //系统日期时间
		projInfoDO.setFlag(flag);      //新增/修改标志    0-新增  1-修改

		return projInfoDO;
	}
	
	/**
	 * 构建平台请求数据对象到DO列表
	 * @return projLvlDOList
	 */
	public List<ProjLvlDO> buildProjLvlDOList() {

		String logFile = PubUtil.getLogFile(); // 日志文件名
		
		//Map<String, Object> localMap = PubUtil.getLocalMap();
		//ParaBusiBaseDO_1_00_001 paraBusiBaseDO = new ParaBusiBaseDO_1_00_001();
		
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqCompSDO = ElemUtil.getRootSDO(inElemName);
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		String busiNo = CommUtil.trim((String) reqCompSDO.getValue("BUSI_NO"));  //业务编号
		String busiName = ParaBusiBaseDO.getBusiName();//业务名称
		List<Object> compSDOList = ElemUtil.getCompList(reqCompSDO, "LVL_LIST");

		List<ProjLvlDO> projLvlDOList = new ArrayList<ProjLvlDO>();
		for (Object obj : compSDOList) {
			CompSDO comp = (CompSDO) obj;
			ProjLvlDO dao = new ProjLvlDO();
			dao.setBusiNo(busiNo);
			dao.setBusiName(busiName);
			dao.setLvlSer((long) comp.getValue("LVL_SER"));   // 层级序号
			dao.setLvlName(CommUtil.trim((String) comp.getValue("LVL_NAME"))); // 层级名称
			projLvlDOList.add(dao);
		}

		return projLvlDOList;
	}
	
	/**
	 * 构建平台请求数据对象到DO列表
	 * @return projDOList
	 */
	public List<ProjDO> buildProjDOList() {

		String logFile = PubUtil.getLogFile(); // 日志文件名
		
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqCompSDO = ElemUtil.getRootSDO(inElemName);
		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		String busiNo = CommUtil.trim((String) reqCompSDO.getValue("BUSI_NO"));  //业务编号
		List<Object> compSDOList = ElemUtil.getCompList(reqCompSDO, "LIST");
		
		List<ProjDO> projDOList = new ArrayList<ProjDO>();
		for (Object obj : compSDOList) {
			CompSDO comp = (CompSDO) obj;
			ProjDO dao = new ProjDO();
			dao.setBusiNo(busiNo);
			dao.setCurLvlSer((long) comp.getValue("LVL_SER"));                           //当前层级序号
			dao.setUpLvlProjNo(CommUtil.trim((String) comp.getValue("UP_LVL_PROJ_NO"))); //上层项目号
			dao.setProjNo(CommUtil.trim((String) comp.getValue("PROJ_NO")));             //项目号
			dao.setProjName(CommUtil.trim((String) comp.getValue("PROJ_NAME")));         //项目名称
			dao.setProjAmt((double) comp.getValue("AMT")); //金额
			dao.setStat(ProjDO.STAT_OPEN);        //状态			
			projDOList.add(dao);
		}

		return projDOList;
	}
	
	/**
	 * 生效缴费项
	 * @param projInfoDO    缴费项信息DO
	 * @param projLvlDOList 缴费项层级DO列表
	 * @param ProjDOList    缴费项明细DO列表
	 * @throws Exception 
	 */
	public void submitProj(ProjInfoDO projInfoDO, List<ProjLvlDO> projLvlDOList, 
			List<ProjDO> projDOList) throws Exception{
		
		ProjInfoDao projInfoDao = ProjInfoDao.getInstance();
		ProjLvlDao projLvlDao =  ProjLvlDao.getInstance();
		ProjDao projDao = ProjDao.getInstance();
		
		//生效缴费项信息
		projInfoDao.mergeProjInfo(projInfoDO);
		
		//删除缴费项层级记录，并循环新增缴费项层级列表
		projLvlDao.deleteProjLvl(projInfoDO.getBusiNo());
		for(ProjLvlDO projLvlDO: projLvlDOList){
			projLvlDao.insertProjLvl(projLvlDO);
		}

		//删除缴费项明细记录，并循环新增缴费项明细列表
		projDao.deleteProj(projInfoDO.getBusiNo());
		for(ProjDO projDO: projDOList){
			projDao.insertProj(projDO);
		}
	}
}
