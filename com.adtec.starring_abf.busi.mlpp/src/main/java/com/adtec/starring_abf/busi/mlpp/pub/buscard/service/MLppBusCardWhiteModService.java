package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.List;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardWhiteModResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardWhiteDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardWhiteDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 公交卡白名单维护
 */
public class MLppBusCardWhiteModService {
	// 单例模式
	private static MLppBusCardWhiteModService inst = null;

	private MLppBusCardWhiteModService() {
	}

	public static synchronized MLppBusCardWhiteModService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardWhiteModService();
		}
		return inst;
	}

	public MLppBusCardWhiteModResDTO whiteAcctMod(MLppBusCardWhiteModReqDTO reqDTO) {
		MLppBusCardWhiteModResDTO resDTO = new MLppBusCardWhiteModResDTO();
		BusCardWhiteDao instance = BusCardWhiteDao.getInstance();
		BusCardWhiteDO whereWhiteDO = new BusCardWhiteDO();
		whereWhiteDO.setCustNo(reqDTO.getCustNo());
		whereWhiteDO.setCertNo(reqDTO.getCertNo());
		whereWhiteDO.setAcct(reqDTO.getAcct());
		List<BusCardWhiteDO> listWhiteDO = instance.listWhiteDO(whereWhiteDO);
		// 1-新增 2-修改 3-删除
		if ("1".equals(reqDTO.getOperTp())) {
			if (listWhiteDO.size() > 0) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该客户已存在白名单，请勿重复新增");
			}
			BusCardWhiteDO cardWhiteDO = new BusCardWhiteDO();
			cardWhiteDO.setAcct(reqDTO.getAcct());
			cardWhiteDO.setCertNo(reqDTO.getCertNo());
			cardWhiteDO.setCustNo(reqDTO.getCertNo());
			cardWhiteDO.setAcctName(reqDTO.getAcctName());
			cardWhiteDO.setAppId(reqDTO.getAppId());
			cardWhiteDO.setStat("Y");
			cardWhiteDO.setCertTp(reqDTO.getCertTp());
			cardWhiteDO.setCrtDate(DateTool.getNowDate());
			instance.insertWhite(cardWhiteDO);
		} else if ("2".equals(reqDTO.getOperTp())) {
			BusCardWhiteDO cardWhiteDO = new BusCardWhiteDO();
			cardWhiteDO.setAcct(reqDTO.getAcct());
			cardWhiteDO.setCertNo(reqDTO.getCertNo());
			cardWhiteDO.setCustNo(reqDTO.getCertNo());
			cardWhiteDO.setAcctName(reqDTO.getAcctName());
			cardWhiteDO.setAppId(reqDTO.getAppId());
			cardWhiteDO.setCertTp(reqDTO.getCertTp());
			instance.updateWhite(cardWhiteDO, whereWhiteDO);
		} else if ("3".equals(reqDTO.getOperTp())) {
			int num = instance.deleteWhiteDO(whereWhiteDO);
			if (num <= 0) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "删除白名单记录不存在");
			}
		} else {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "操作类型不合法");
		}

		return resDTO;
	}
}
