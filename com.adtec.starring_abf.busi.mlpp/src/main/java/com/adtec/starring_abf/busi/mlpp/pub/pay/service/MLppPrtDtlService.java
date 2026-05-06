package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPrtDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPrtDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppRePrintReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppRePrintResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;

public class MLppPrtDtlService {
	// 单例模式
	private static MLppPrtDtlService inst = null;

	private MLppPrtDtlService() {
	}

	public static synchronized MLppPrtDtlService getInstance() {
		if (inst == null) {
			inst = new MLppPrtDtlService();
		}
		return inst;
	}

	public MLppPrtDtlResDTO dealMLppPrtDtl(MLppPrtDtlReqDTO reqDTO) {

		BookDO bookDO = BookDao.getInstance().getBookDOByChnlSeq(reqDTO.getOrigReqSeq(), reqDTO.getOrigReqDate(), reqDTO.getAcct());

		if (bookDO == null) {
			throw new BaseException(CommUtil.ERROR_CHECK, "原记录不存在");
		}

		if (!BookDOConst.TRAN_STAT_SUCC.equals(bookDO.getTranStat())) {
			throw new BaseException(CommUtil.ERROR_CHECK, "原交易状态异常");
		}

		OcpLppRePrintReqDTO ocpReq = new OcpLppRePrintReqDTO();
		ocpReq.setOrigReqDate(bookDO.getOthDate());
		ocpReq.setOrigReqSeq(bookDO.getOthSeq());
		ocpReq.setPayNo(reqDTO.getPayNo());

		OcpLppRePrintResDTO ocpRes = OcpService.getInstance().callOcpRePrint(ocpReq, DateTool.getNowDate(),
				SeqUtil.getChnlSeq(bookDO.getBusiNo()));
		MLppPrtDtlResDTO resDTO = new MLppPrtDtlResDTO();
		resDTO.setPayNo(ocpRes.getPayNo());
		resDTO.setCustAddr(ocpRes.getCustAddr());
		resDTO.setCustName(ocpRes.getCustName());
		resDTO.setMsgClob(ocpRes.getMsgClob());

		return resDTO;

	}
}
