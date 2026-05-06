package com.adtec.starring_abf.busi.gpm.web.mng;

import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjInfoDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjInfoDO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmMngQryEntrProList_1_00_001<br>
 * 功能说明: 缴费项目管理-缴费项目列表查询<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月28日 上午10:58:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180628		     杨晨	           创建
 */

public class GpmMngQryEntrProList extends PubFuncDefault{
	
	@Override
	public void handle() throws Exception {
		
		ProjDao projDao = ProjDao.getInstance();
		ProjDO projDO = new ProjDO();
		ProjInfoDao projInfoDao = ProjInfoDao.getInstance();
	
		//从平台请求数据对象，获取业务编号、当前层级、上层项目号
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqCompSDO = ElemUtil.getRootSDO(inElemName);
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		projDO.setBusiNo(CommUtil.trim((String) reqCompSDO.getValue("BUSI_NO")));            // 业务编号
		projDO.setCurLvlSer((long) reqCompSDO.getValue("CUR_LVL_SER"));                      //当前层级序号
		projDO.setUpLvlProjNo(CommUtil.trim((String) reqCompSDO.getValue("UP_LVL_PROJ_NO")));//上层项目号
		
		//调用缴费项目明细表Dao，获取指定层级下缴费项目列表
		if(projDO.getCurLvlSer() == ProjDO.LVL_SER_0){
			projDO.setCurLvlSer(ProjDO.LVL_SER_1); //默认为1，获取1层下项目
		}	
		List<ProjDO> projDOList = projDao.listProjForLvlQry(projDO);
		
		//构建缴费项明细DO列表到平台响应数据对象
		ProjInfoDO projInfoDO = projInfoDao.getProjInfoDO(projDO.getBusiNo());
		if(projDO.getCurLvlSer() != -1 && projInfoDO.getLvlNum() > projDO.getCurLvlSer()){ //是否有下一层标志
			res.setValue("FLG", ProjDO.LVL_FLAG_Y); 
		}else{
			res.setValue("FLG", ProjDO.LVL_FLAG_N);
		}	
		FieldSDO listFieldSDO = new FieldSDO(res.getDataElement().getItemList().get("LIST"));
		res.getItemList().put("LIST", listFieldSDO);
		List<Object> listFieldSDOList = listFieldSDO.get();	
		for(ProjDO prDO:projDOList){
			CompSDO sdoGpmMngQryEntrProList = new CompSDO("GPMMNGQRYENTRPROLIST_RES_LIST");
			listFieldSDOList.add(sdoGpmMngQryEntrProList);
			sdoGpmMngQryEntrProList.setValue("PROJ_NO", prDO.getProjNo());     //项目号
			sdoGpmMngQryEntrProList.setValue("PROJ_NAME", prDO.getProjName()); //项目名称
			sdoGpmMngQryEntrProList.setValue("AMT", prDO.getProjAmt());        //金额
			sdoGpmMngQryEntrProList.setValue("UP_LVL_PROJ_NO", prDO.getUpLvlProjNo());     //上级项目编号
		}
	}
}