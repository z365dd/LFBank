package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjModResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import org.springframework.util.CollectionUtils;

public class MLppOfflineProjModService {
	// 单例模式
	private static MLppOfflineProjModService inst = null;

	private MLppOfflineProjModService() {
	}

	public static synchronized MLppOfflineProjModService getInstance() {
		if (inst == null) {
			inst = new MLppOfflineProjModService();
		}
		return inst;
	}

	public MLppOfflineProjModResDTO offlineProjMod(MLppOfflineProjModReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppOfflineProjModResDTO resDTO = new MLppOfflineProjModResDTO();
		try {
			OfflineProjDao instance = OfflineProjDao.getInstance();
			OfflineProjDO whereOfflineProjDO = new OfflineProjDO();
			whereOfflineProjDO.setBusiNo(reqDTO.getBusiNo());
			whereOfflineProjDO.setProjName(reqDTO.getProjName());
			OfflineProjDO offlineProjDO = instance.getOfflineProjDO(whereOfflineProjDO);

			if (OfflineProjDao.OPER_INST.equals(reqDTO.getOperTp())) {
				if (offlineProjDO != null) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "收费项目[" + reqDTO.getProjName() + "]已存在");
				}
				offlineProjDO = new OfflineProjDO();
				offlineProjDO.setBusiNo(reqDTO.getBusiNo());
				offlineProjDO.setBusiName(reqDTO.getBusiName());
				offlineProjDO.setProjDesc(reqDTO.getProjDesc());
				offlineProjDO.setProjName(reqDTO.getProjName());
				offlineProjDO.setProjTp(reqDTO.getProjTp());
				offlineProjDO.setCrtDate(PubUtil.getPlatDate());
				offlineProjDO.setStat("01");
				offlineProjDO.setOweMonth(reqDTO.getOweMonth());
				offlineProjDO.setAmt(reqDTO.getAmt());
				instance.insertOfflineProj(offlineProjDO);
			} else if (OfflineProjDao.OPER_DEL.equals(reqDTO.getOperTp())) {
				// 检查是否存在明细，如果存在明细记录，不允许删除。
				OfflineDtlDO whereDtlDO = new OfflineDtlDO();
				whereDtlDO.setBusiNo(reqDTO.getBusiNo());
				whereDtlDO.setProjName(reqDTO.getProjName());
				AppHeadUtil.setReqRecNum(10);
				AppHeadUtil.setStrRecSer(1);
				List<Map<String, Object>> countOfflineDtl = OfflineDtlDao.getInstance().countOfflineDtl(whereDtlDO);
				if(!CollectionUtils.isEmpty(countOfflineDtl)){
					Object object = countOfflineDtl.get(0).get("TOT_NUM");
					if (object != null) {
						long totNum = (long) object;
						if (totNum > 0) {
							throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "已存在明细记录，不能删除");
						}
					}
				}
				instance.deleteOfflineProjDO(whereOfflineProjDO);
			} else {
				// 检查是否存在明细，如果存在明细记录，不允许修改
				OfflineDtlDO whereDtlDO = new OfflineDtlDO();
				whereDtlDO.setBusiNo(reqDTO.getBusiNo());
				//根据原名称查询
				whereDtlDO.setProjName(reqDTO.getMidRmrk());
				AppHeadUtil.setReqRecNum(10);
				AppHeadUtil.setStrRecSer(1);
				List<Map<String, Object>> countOfflineDtl = OfflineDtlDao.getInstance().countOfflineDtl(whereDtlDO);
				if(!CollectionUtils.isEmpty(countOfflineDtl)){
					Object object = countOfflineDtl.get(0).get("TOT_NUM");
					if (object != null) {
						long totNum = (long) object;
						if (totNum > 0) {
							throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "已存在明细记录，不能修改");
						}
					}
				}
				OfflineProjDO offlineProjDO1 = new OfflineProjDO();
				offlineProjDO1.setBusiNo(reqDTO.getBusiNo());
				offlineProjDO1.setProjName(reqDTO.getMidRmrk());
				TrcLog.info(logFile,"原项目名称" + offlineProjDO1.getProjName());
				whereOfflineProjDO.setProjName(reqDTO.getProjName());
				whereOfflineProjDO.setProjDesc(reqDTO.getProjDesc());
				instance.updateOfflineProj(offlineProjDO1,whereOfflineProjDO);
			}

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

}
