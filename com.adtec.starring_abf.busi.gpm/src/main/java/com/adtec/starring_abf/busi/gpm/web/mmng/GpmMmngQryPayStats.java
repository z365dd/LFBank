package com.adtec.starring_abf.busi.gpm.web.mmng;

import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayStatsReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmMmngQryPayStatsResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class GpmMmngQryPayStats extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		
		GpmMmngQryPayStatsReqDTO mmngQryPayStatsReqDTO = new GpmMmngQryPayStatsReqDTO();
		GpmMmngQryPayStatsResDTO mmngQryPayStatsResDTO = new GpmMmngQryPayStatsResDTO();

		// 缴费统计
		BookDao bookDao = BookDao.getInstance();
		bookDao.qryPayMmnStats(mmngQryPayStatsReqDTO, mmngQryPayStatsResDTO);
		// 赋值返回报文
		mmngQryPayStatsResDTO.toDataPool();
	}
}
