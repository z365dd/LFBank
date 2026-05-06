package com.adtec.starring_abf.busi.gpm.web.mng;

import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.proj.dao.ProjInfoDao;
import com.adtec.starring_abf.busi.gpm.pub.proj.entity.ProjInfoDO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmMngQryEntrProTreeList_1_00_001<br>
 * 功能说明: 缴费项目管理-列表查询<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月28日 上午10:23:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180628		     杨晨	           创建
 */

public class GpmMngQryEntrProTreeList extends PubFuncDefault{
	
	@Override
	public void handle() throws Exception {
	
		ProjInfoDao projInfoDao = ProjInfoDao.getInstance();
		
		//从平台请求数据对象，获取业务编号
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO reqCompSDO = ElemUtil.getRootSDO(inElemName);
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		String busiNo = CommUtil.trim((String) reqCompSDO.getValue("BUSI_NO"));// 业务编号
		
		//调用缴费项目信息表Dao，获取缴费项信息DO列表
		List<ProjInfoDO> projInfoDOList = projInfoDao.listProjInfo(busiNo);
		
		//构建缴费项信息DO列表到平台响应数据对象
		FieldSDO listFieldSDO = new FieldSDO(res.getDataElement().getItemList().get("LIST"));
		res.getItemList().put("LIST", listFieldSDO);
		List<Object> listFieldSDOList = listFieldSDO.get();	
		for(ProjInfoDO projInfoDO:projInfoDOList){
			CompSDO sdoGpmMngQryEntrProTreeList = new CompSDO("GPMMNGQRYENTRPROTREELIST_RES_LIST");
			listFieldSDOList.add(sdoGpmMngQryEntrProTreeList);
			sdoGpmMngQryEntrProTreeList.setValue("BUSI_NO", projInfoDO.getBusiNo());
			sdoGpmMngQryEntrProTreeList.setValue("BUSI_NAME", projInfoDO.getBusiName());
			sdoGpmMngQryEntrProTreeList.setValue("REG_BRCH", projInfoDO.getRegBrch());
			sdoGpmMngQryEntrProTreeList.setValue("REG_TLR_NO", projInfoDO.getRegTlrNo());
			sdoGpmMngQryEntrProTreeList.setValue("REG_DT", projInfoDO.getRegDt());
			sdoGpmMngQryEntrProTreeList.setValue("MOD_BRCH", projInfoDO.getModBrch());
			sdoGpmMngQryEntrProTreeList.setValue("MOD_TLR_NO", projInfoDO.getModTlrNo());
			sdoGpmMngQryEntrProTreeList.setValue("MOD_DT", projInfoDO.getModDt());
		}
	}
}