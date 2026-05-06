package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardStatQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardStatQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 交易状态查询
 */
public class MLppBusCardStatQryService {
	// 单例模式
	private static MLppBusCardStatQryService inst = null;

	private MLppBusCardStatQryService() {
	}

	public static synchronized MLppBusCardStatQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardStatQryService();
		}
		return inst;
	}

	public MLppBusCardStatQryResDTO qryBusCardStat(MLppBusCardStatQryReqDTO reqDTO) {
		MLppBusCardStatQryResDTO resDTO = new MLppBusCardStatQryResDTO();

		BusCardJrnlDO origJrnlDO = BusCardJrnlDao.getInstance().getJrnlDOByChnlSeq(reqDTO.getOrigReqDate(),
				reqDTO.getOrigReqSeq());
		if (origJrnlDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易信息不存在");
		}
		if (BusCardJrnlDO.TRAN_TP_RTN.equals(origJrnlDO.getTranTp())) {
			resDTO.setAcct(origJrnlDO.getPayeeAcct());
			resDTO.setAcctName(origJrnlDO.getPayeeAcctName());
		} else {
			resDTO.setAcct(origJrnlDO.getPayAcct());
			resDTO.setAcctName(origJrnlDO.getPayAcctName());
		}
		resDTO.setAppId(origJrnlDO.getAppId());
		resDTO.setTranTp(origJrnlDO.getTranTp());
		resDTO.setCertNo(origJrnlDO.getCertNo());
		resDTO.setCertTp(origJrnlDO.getCertTp());
		resDTO.setConfmStat(origJrnlDO.getConfmStat());
		resDTO.setTranAmt(origJrnlDO.getTranAmt());
		resDTO.setChnlNo(origJrnlDO.getChnlNo());
		resDTO.setHostDate(origJrnlDO.getHostDate());
		resDTO.setHostSeq(origJrnlDO.getHostSeq());
		resDTO.setStat(origJrnlDO.getTranStat());

		return resDTO;
	}
}
