package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardAcctQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardAcctQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardAcctQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;

/**
 * 公交卡账户查询
 */
public class MLppBusCardAcctQryService {
	// 单例模式
	private static MLppBusCardAcctQryService inst = null;

	private MLppBusCardAcctQryService() {
	}

	public static synchronized MLppBusCardAcctQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardAcctQryService();
		}
		return inst;
	}

	public MLppBusCardAcctQryResDTO cardListQry(MLppBusCardAcctQryReqDTO reqDTO) {
		MLppBusCardAcctQryResDTO resDTO = new MLppBusCardAcctQryResDTO();
		BusCardAcctDao instance = BusCardAcctDao.getInstance();

		try {
			BusCardAcctDO whereBusCardAcctDO = new BusCardAcctDO();
			whereBusCardAcctDO.setAcct(reqDTO.getAcct());
			whereBusCardAcctDO.setAppId(reqDTO.getAppId());
			whereBusCardAcctDO.setCardKd(reqDTO.getCardKd());
			whereBusCardAcctDO.setStat(reqDTO.getStat());
			whereBusCardAcctDO.setShortRmrk(reqDTO.getStrDate());
			whereBusCardAcctDO.setMidRmrk(reqDTO.getEndDate());

			Map<String, Object> countTotal = instance.countTotal(whereBusCardAcctDO);
			Object object = countTotal.get("TOT_NUM");
			long totNum = 0L;
			if (object != null) {
				totNum = (Long) object;
			}
			resDTO.setTotNum(totNum);
			if (totNum > 0) {
				List<BusCardAcctDO> listBusCardAcctDOPage = instance.listBusCardAcctDOPage(whereBusCardAcctDO);

				if (listBusCardAcctDOPage.size() > 0) {
					resDTO.setRecNum(listBusCardAcctDOPage.size());
					for (BusCardAcctDO busCardAcctDO : listBusCardAcctDOPage) {
						MLppBusCardAcctQryResListDTO resListDTO = new MLppBusCardAcctQryResListDTO();
						resListDTO.setAcct(busCardAcctDO.getAcct());
						resListDTO.setAppId(busCardAcctDO.getAppId());
						resListDTO.setAcctName(busCardAcctDO.getAcctName());
						resListDTO.setCertNo(busCardAcctDO.getCertNo());
						resListDTO.setCertTp(busCardAcctDO.getCertTp());
						resListDTO.setCustNo(busCardAcctDO.getCustNo());
						resListDTO.setPhoneNo(busCardAcctDO.getPhoneNo());
						resListDTO.setStat(busCardAcctDO.getStat());
						resListDTO.setEfftDate(busCardAcctDO.getEfftDate());
						resListDTO.setDepotAmt(busCardAcctDO.getDepotAmt());
						resListDTO.setCardKd(busCardAcctDO.getCardKd());
						resListDTO.setRegDate(busCardAcctDO.getRegDate());
						resListDTO.setRfndTp(busCardAcctDO.getRfndTp());
						resListDTO.setRfndAmt(busCardAcctDO.getRfndAmt());
						resListDTO.setRfndDate(busCardAcctDO.getRfndDate());
						resListDTO.setRfndSeq(busCardAcctDO.getRfndSeq());
						resListDTO.setSignStat(busCardAcctDO.getSignStat());
						resListDTO.setSignProtNo(busCardAcctDO.getSignProtNo());
						resListDTO.setBrch(busCardAcctDO.getBrch());
						resListDTO.setTlrNo(busCardAcctDO.getTlrNo());
//						resListDTO.setRegTime();
						resListDTO.setReqSeq("");
						resListDTO.setOthSeq("");

						resDTO.getMLppBusCardAcctQryResListDTOList().add(resListDTO);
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
