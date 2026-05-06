package com.adtec.starring_abf.busi.gpm.web.qry;

import com.adtec.starring_abf.busi.gpm.pub.book.service.BookService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookListReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookListResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 系统名称:  中间业务云平台<br>
 * 模块名称:  通用缴费模型<br>
 * 类名称     :  GpmQryBookList_1_00_001<br>
 * 功能说明:  本地缴费流水列表查询<br>
 * 软件版权:  北京先进数通信息技术股份公司<br>
 * 开发人员:  wangqiong@adtec.com.cn <br>
 * 开发时间:  2018年7月2日 10:27:00<br>
 * 系统版本:  V1.00.001<br>
 * 修改记录:  <br>
 * 修改日期                  	    修改人员          	修改说明 <br>
 * ==========    =======    ===========================================<br>
 * 20180702		    王琼	      	 创建
 * 20180913		    梁举仁	      	 修改
 */
public class GpmQryBookList extends PubFuncDefault{

	public void handle() throws Exception {
		
		//根据数据对象赋值到本地缴费流水详细查询服务的DTO中
		BookService QryDtlService =BookService.getInstance();
		GpmQryBookListReqDTO qryListReqDTO = new GpmQryBookListReqDTO();
		GpmQryBookListResDTO qryListResDTO = new GpmQryBookListResDTO();
	
		QryDtlService.gpmQryBookList(qryListReqDTO, qryListResDTO);
		
		//从实体DTO赋值到返回的数据对象
		qryListResDTO.toDataPool();
	}
}
