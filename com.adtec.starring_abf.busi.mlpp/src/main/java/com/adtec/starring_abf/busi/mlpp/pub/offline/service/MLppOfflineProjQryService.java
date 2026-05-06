package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;

public class MLppOfflineProjQryService {
	// 单例模式
	private static MLppOfflineProjQryService inst = null;

	private MLppOfflineProjQryService() {
	}

	public static synchronized MLppOfflineProjQryService getInstance() {
		if (inst == null) {
			inst = new MLppOfflineProjQryService();
		}
		return inst;
	}

	public MLppOfflineProjQryResDTO qryProjPage(MLppOfflineProjQryReqDTO reqDTO) {
		MLppOfflineProjQryResDTO resDTO = new MLppOfflineProjQryResDTO();
		try {
			OfflineProjDao instance = OfflineProjDao.getInstance();
			OfflineProjDO whereOfflineProjDO = new OfflineProjDO();
			whereOfflineProjDO.setBusiNo(reqDTO.getBusiNo());
			whereOfflineProjDO.setProjName(reqDTO.getProjName());
			Map<String, Object> map = instance.getTotDtlNum(whereOfflineProjDO);
			long totNum = 0;
			if (map.get("TOT_NUM") != null) {
				totNum = Long.parseLong("" + map.get("TOT_NUM"));
			}
			resDTO.setTotNum(totNum);
			List<MLppOfflineProjQryResListDTO> lists = new ArrayList<MLppOfflineProjQryResListDTO>();
			if (totNum > 0) {
				// 根据分页查询对应的明细条数
				long page = (long) AppHeadUtil.getStrRecSer();
				long size = (long) AppHeadUtil.getReqRecNum();
				List<OfflineProjDO> listProjs = instance.listOfflineProjDOPage(whereOfflineProjDO, page, size);
				for (OfflineProjDO list : listProjs) {
					MLppOfflineProjQryResListDTO resList = new MLppOfflineProjQryResListDTO();
					resList.setProjDesc(list.getProjDesc());
					resList.setProjName(list.getProjName());
					resList.setProjTp(list.getProjTp());
					resList.setCrtDate(list.getCrtDate());
					resList.setStat(list.getStat());
					resList.setBusiNo(list.getBusiNo());
					resList.setBusiName(list.getBusiName());
					resList.setAmt(list.getAmt());
					resList.setOweMonth(list.getOweMonth());
					lists.add(resList);
				}

			}
			resDTO.setRecNum(lists.size());
			resDTO.setMLppOfflineProjQryResListDTOList(lists);

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

}
