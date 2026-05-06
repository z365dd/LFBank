package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.List;

import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardWhiteDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardWhiteDO;

/**
 * 激活白名单查询
 */
public class MLppBusCardWhiteQryService {
	// 单例模式
	private static MLppBusCardWhiteQryService inst = null;

	private MLppBusCardWhiteQryService() {
	}

	public static synchronized MLppBusCardWhiteQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardWhiteQryService();
		}
		return inst;
	}

	public MLppBusCardWhiteQryResDTO qryAcctIsWhite(MLppBusCardWhiteQryReqDTO reqDTO) {
		MLppBusCardWhiteQryResDTO resDTO = new MLppBusCardWhiteQryResDTO();

		BusCardWhiteDao instance = BusCardWhiteDao.getInstance();
		BusCardWhiteDO whereWhiteDO = new BusCardWhiteDO();
		whereWhiteDO.setCustNo(reqDTO.getCustNo());
		whereWhiteDO.setCertNo(reqDTO.getCertNo());
		List<BusCardWhiteDO> listWhiteDO = instance.listWhiteDO(whereWhiteDO);
		if (listWhiteDO == null || listWhiteDO.size() == 0) {
			resDTO.setFlg("N");
		} else {
			resDTO.setFlg("Y");
		}

		return resDTO;
	}
}
