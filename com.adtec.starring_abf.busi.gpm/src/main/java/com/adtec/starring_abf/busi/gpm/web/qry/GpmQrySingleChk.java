package com.adtec.starring_abf.busi.gpm.web.qry;

import com.adtec.starring_abf.busi.gpm.pub.book.service.BookService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookSingleReqDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
/**
 * 系统名称:  中间业务云平台<br>
 * 模块名称:  通用缴费模型<br>
 * 类名称     :  GpmQrySingleChk_1_00_001<br>
 * 功能说明:  单笔对账<br>
 * 软件版权:  北京先进数通信息技术股份公司<br>
 * 开发人员:  zhuwk@adtec.com.cn <br>
 * 开发时间:  2018年12月12日 14:27:00<br>
 * 系统版本:  V1.00.001<br>
 * 修改记录:  <br>
 * 修改日期                  	    修改人员          	修改说明 <br>
 * ==========    =======    ===========================================<br>
 * 20181212		    朱文凯	      	 创建
 * 
 */
public class GpmQrySingleChk extends PubFuncDefault{
	public void handle() throws Exception{
	//根据数据对象赋值到本地缴费流水详细查询服务的DTO中
	BookService QryDtlService =BookService.getInstance();
	GpmQryBookSingleReqDTO qryDtlReqDTO = new GpmQryBookSingleReqDTO();
	
	QryDtlService.gpmQrySingleChk(qryDtlReqDTO);
	}
}
