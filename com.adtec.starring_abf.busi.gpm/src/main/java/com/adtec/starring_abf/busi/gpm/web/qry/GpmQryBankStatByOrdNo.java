package com.adtec.starring_abf.busi.gpm.web.qry;

import com.adtec.starring_abf.busi.gpm.pub.book.service.BookService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankStatByOrdNoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankStatByOrdNoResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class GpmQryBankStatByOrdNo extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		
		GpmQryBankStatByOrdNoReqDTO qryBankStatByOrdNoReqDTO = new GpmQryBankStatByOrdNoReqDTO();
		GpmQryBankStatByOrdNoResDTO qryBankStatByOrdNoResDTO = new GpmQryBankStatByOrdNoResDTO();
		
		// 交易订单执行情况
		BookService bookService = BookService.getInstance();
		bookService.gpmQryBankStatByOrdNo(qryBankStatByOrdNoReqDTO, qryBankStatByOrdNoResDTO);
		
		//从实体DTO赋值到返回的数据对象
		qryBankStatByOrdNoResDTO.toDataPool();
	}
}
