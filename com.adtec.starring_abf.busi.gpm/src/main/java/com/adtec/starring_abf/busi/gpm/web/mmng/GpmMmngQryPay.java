package com.adtec.starring_abf.busi.gpm.web.mmng;

import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class GpmMmngQryPay extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		
		GpmMmngQryPayReqDTO mmngQryPayReqDTO = new GpmMmngQryPayReqDTO();
		GpmMmngQryPayResDTO mmngQryPayResDTO = new GpmMmngQryPayResDTO();
		
		// 缴费查询
		BookDao bookDao = BookDao.getInstance();
		bookDao.queryMmngPay(mmngQryPayReqDTO, mmngQryPayResDTO);
		// 赋值返回报文
		mmngQryPayResDTO.toDataPool();
	}
}
