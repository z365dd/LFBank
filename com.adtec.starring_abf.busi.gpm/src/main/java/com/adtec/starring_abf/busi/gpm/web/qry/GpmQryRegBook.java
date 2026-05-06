package com.adtec.starring_abf.busi.gpm.web.qry;

import com.adtec.starring_abf.busi.gpm.pub.book.service.BookService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryRegBookReqDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmQryRegBook_1_00_001<br>
 * 功能说明: 补登缴费资料<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月02日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20180702		梁举仁		创建
 */

public class GpmQryRegBook extends PubFuncDefault{
	public void handle() throws Exception {
		
		//构建平台请求数据对象到补登缴费资料服务DTO
		BookService bookService = BookService.getInstance();
		GpmQryRegBookReqDTO qryRegBookReqDTO = new GpmQryRegBookReqDTO();
		
		//处理补登缴费资料
		bookService.gpmQryRegBook( qryRegBookReqDTO);

	}
}
