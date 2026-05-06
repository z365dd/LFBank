package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteListQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardWhiteDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardWhiteDO;

/**
 * 白名单列表查询
 */
public class MLppBusCardWhiteListQryService {
	// 单例模式
	private static MLppBusCardWhiteListQryService inst = null;

	private MLppBusCardWhiteListQryService() {
	}

	public static synchronized MLppBusCardWhiteListQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardWhiteListQryService();
		}
		return inst;
	}

	public MLppBusCardWhiteListQryResDTO whiteListQry(MLppBusCardWhiteListQryReqDTO reqDTO) {
		MLppBusCardWhiteListQryResDTO resDTO = new MLppBusCardWhiteListQryResDTO();

		try {
			BusCardWhiteDO whereWhiteDO = new BusCardWhiteDO();
			whereWhiteDO.setAcct(reqDTO.getAcct());
			whereWhiteDO.setCertNo(reqDTO.getCertNo());
			whereWhiteDO.setCustNo(reqDTO.getCustNo());
			whereWhiteDO.setStat(reqDTO.getStat());
			BusCardWhiteDao instance = BusCardWhiteDao.getInstance();
			Map<String, Object> countTotal = instance.countTotal(whereWhiteDO);
			Object object = countTotal.get("TOT_NUM");
			long totNum = 0L;
			if (object != null) {
				totNum = (long) object;
			}
			resDTO.setTotNum(totNum);
			if (totNum > 0) {
				List<BusCardWhiteDO> listWhiteDOPage = instance.listWhiteDOPage(whereWhiteDO);
				if (listWhiteDOPage.size() > 0) {
					resDTO.setRecNum(listWhiteDOPage.size());
					for (BusCardWhiteDO busCardWhiteDO : listWhiteDOPage) {
						MLppBusCardWhiteListQryResListDTO resListDTO = new MLppBusCardWhiteListQryResListDTO();
						resListDTO.setAcct(busCardWhiteDO.getAcct());
						resListDTO.setAcctName(busCardWhiteDO.getAcctName());
						resListDTO.setStat(busCardWhiteDO.getStat());
						resListDTO.setCertNo(busCardWhiteDO.getCertNo());
						resListDTO.setCertTp(busCardWhiteDO.getCertTp());
						resListDTO.setAppId(busCardWhiteDO.getAppId());
						resListDTO.setCustNo(busCardWhiteDO.getCustNo());

						resDTO.getMLppBusCardWhiteListQryResListDTOList().add(resListDTO);
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

}
