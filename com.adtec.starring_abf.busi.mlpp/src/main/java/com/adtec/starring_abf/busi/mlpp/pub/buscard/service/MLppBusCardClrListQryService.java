package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardClrListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardClrListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardClrListQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardClrCountDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardClrCountDO;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;

/**
 * 公交卡清算列表查询
 */
public class MLppBusCardClrListQryService {
	// 单例模式
	private static MLppBusCardClrListQryService inst = null;

	private MLppBusCardClrListQryService() {
	}

	public static synchronized MLppBusCardClrListQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardClrListQryService();
		}
		return inst;
	}

	public MLppBusCardClrListQryResDTO cardListQry(MLppBusCardClrListQryReqDTO reqDTO) {
		MLppBusCardClrListQryResDTO resDTO = new MLppBusCardClrListQryResDTO();
		BusCardClrCountDao instance = BusCardClrCountDao.getInstance();

		try {
			BusCardClrCountDO whereClrCountDO = new BusCardClrCountDO();
			whereClrCountDO.setBusiNo(LocalHeadUtil.getBusiNo());
			Map<String, Object> countTotal = instance.getCount(whereClrCountDO, reqDTO.getStrDate(),
					reqDTO.getEndDate());
			Object object = countTotal.get("TOT_NUM");
			long totNum = 0L;
			if (object != null) {
				totNum = (Long) object;
			}
			resDTO.setTotNum(totNum);
			if (totNum > 0) {
				List<BusCardClrCountDO> listBusCardClrCountDOPage = instance.listBusCardClrCountDOPage(whereClrCountDO,
						reqDTO.getStrDate(), reqDTO.getEndDate());

				if (listBusCardClrCountDOPage.size() > 0) {
					resDTO.setRecNum(listBusCardClrCountDOPage.size());
					for (BusCardClrCountDO clrCountlDO : listBusCardClrCountDOPage) {
						MLppBusCardClrListQryResListDTO resListDTO = new MLppBusCardClrListQryResListDTO();
						resListDTO.setBusiNo(clrCountlDO.getBusiNo());
						resListDTO.setBusiName(clrCountlDO.getBusiName());
						resListDTO.setClrDate(clrCountlDO.getClrDate());
						resListDTO.setFeeTotAmt(clrCountlDO.getFeeTotAmt());
						resListDTO.setFeeTotNum(clrCountlDO.getFeeTotNum());
						resListDTO.setCrfldTotAmt(clrCountlDO.getCrfldTotAmt());
						resListDTO.setCrfldTotNum(clrCountlDO.getCrfldTotNum());
						resListDTO.setRfndTotAmt(clrCountlDO.getRfndTotAmt());
						resListDTO.setRfndTotNum(clrCountlDO.getRfndTotNum());
						resListDTO.setNetgAmt(clrCountlDO.getNetgAmt());
						resListDTO.setClrAmt(clrCountlDO.getClrAmt());

						resDTO.getMLppBusCardClrListQryResListDTOList().add(resListDTO);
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
