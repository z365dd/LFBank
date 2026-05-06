package com.adtec.starring_abf.busi.gpm.web.mng;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmMngSubmitEntrProTree_1_00_001<br>
 * 功能说明: 缴费项目管理-生效缴费项<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月27日 下午16:55:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180627		     杨晨	           创建
 */

import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjInfoDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjLvlDO;
import com.adtec.starring_abf.busi.gpm.pub.proj.service.ProjService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class GpmMngSubmitEntrProTree extends PubFuncDefault{
	
	@Override
	public void handle() throws Exception{
	
		ProjService projService = ProjService.getInstance();				
		
		//构建平台数据对象到缴费项目信息DO
		ProjInfoDO projInfoDO = projService.buildProjInfoDO();
		
		//新增交易判断是否已经存在缴费项
		if (projInfoDO.getFlag().equals(ProjInfoDO.FLAG_ADD)) {
			ProjDao projDao = ProjDao.getInstance();
			List<ProjDO> projDOList = projDao.listProj(projInfoDO.getBusiNo());
			if (projDOList.size()>0) {
				throw new BaseException("20000009", "该业务编号下已存在缴费项，请点击修改进行编辑");
			}
		}
		
		//构建平台数据对象到缴费项目层级DO列表
		List<ProjLvlDO> projLvlDOList = projService.buildProjLvlDOList();
		
		//构建平台数据对象到缴费项目明细DO列表
		List<ProjDO> projDOList =projService.buildProjDOList();
		
		//调用缴费项目表service，生效缴费项
		projService.submitProj(projInfoDO, projLvlDOList, projDOList);
	}
}
