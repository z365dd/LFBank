package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatModResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflinePayBatModService {
	// 单例模式
	private static MLppOfflinePayBatModService inst = null;

	private MLppOfflinePayBatModService() {
	}

	public static synchronized MLppOfflinePayBatModService getInstance() {
		if (inst == null) {
			inst = new MLppOfflinePayBatModService();
		}
		return inst;
	}

	public MLppOfflinePayBatModResDTO offLinePayBatMod(MLppOfflinePayBatModReqDTO reqDTO) {
		MLppOfflinePayBatModResDTO resDTO = new MLppOfflinePayBatModResDTO();
		String logFile = PubUtil.getLogFile();

//		try {
//			OfflineCtrlDao instance = OfflineCtrlDao.getInstance();
//			OfflineCtrlDO whereOfflineCtrlDO = new OfflineCtrlDO();
//			whereOfflineCtrlDO.setBusiNo(reqDTO.getBusiNo());
//			whereOfflineCtrlDO.setBatNo(reqDTO.getBatNo());
//			// 检查批次信息是否存在
//			OfflineCtrlDO offlineCtrlDO = instance.getOfflineCtrlDO(whereOfflineCtrlDO);
//			if (offlineCtrlDO == null && !OfflineCtrlDao.OPER_INST.equals(reqDTO.getOperTp())) {
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次信息不存在");
//			}
//
//			// 新增
//			if (OfflineCtrlDao.OPER_INST.equals(reqDTO.getOperTp())) {
//				if (offlineCtrlDO != null) {
//					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次信息已存在");
//				}
//				
//				offlineCtrlDO = new OfflineCtrlDO();
//				offlineCtrlDO.setBusiNo(reqDTO.getBusiNo());
//				offlineCtrlDO.setBusiName(reqDTO.getBusiName());
//				offlineCtrlDO.setBatNo(reqDTO.getBatNo());
//				offlineCtrlDO.setBatDate(PubUtil.getPlatDate());
//				offlineCtrlDO.setBatName(reqDTO.getBatName());
//				offlineCtrlDO.setTranTp(reqDTO.getTranTp());
//				offlineCtrlDO.setStat(OfflineCtrlDO.STAT_INIT);
//				LocalHeadUtil.setBusiNo(reqDTO.getBusiNo());
//				ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
//				offlineCtrlDO.setEntrAcct(paraEntrDO.getEntrAcct());
//				offlineCtrlDO.setEntrAcctName(paraEntrDO.getEntrAcctName());
//				offlineCtrlDO.setIntrmAcct(paraEntrDO.getIntrmAcct());
//				offlineCtrlDO.setIntrmAcctName(paraEntrDO.getIntrmAcctName());
//				offlineCtrlDO.setStrDate(reqDTO.getStrDate());
//				offlineCtrlDO.setEndDate(reqDTO.getEndDate());
//
//				// 待补充清算类型等字段
//
//				instance.insertOfflineCtrl(offlineCtrlDO);
//				TrcLog.info(logFile, "新增批次完成");
//
//			} else if (OfflineCtrlDao.OPER_EFFECT.equals(reqDTO.getOperTp())) {
//				// 启用
//				if (!OfflineCtrlDO.STAT_INIT.equals(offlineCtrlDO.getStat())) {
//					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次状态不是待启用状态，不能启用");
//				}
//				offlineCtrlDO.setStat(OfflineCtrlDO.STAT_EFFECT);
//				instance.updateOfflineCtrl(offlineCtrlDO, whereOfflineCtrlDO);
//				TrcLog.info(logFile, "启用批次完成");
//			} else if (OfflineCtrlDao.OPER_UNEFFECT.equals(reqDTO.getOperTp())) {
//				// 作废
//				if (!OfflineCtrlDO.STAT_INIT.equals(offlineCtrlDO.getStat())) {
//					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次状态不是待启用状态，不能作废");
//				}
//				offlineCtrlDO.setStat(OfflineCtrlDO.STAT_CANCEL);
//				instance.updateOfflineCtrl(offlineCtrlDO, whereOfflineCtrlDO);
//				TrcLog.info(logFile, "作废批次完成");
//			} else if (OfflineCtrlDao.OPER_DELETE.equals(reqDTO.getOperTp())) {
//				// 删除
//				if (!OfflineCtrlDO.STAT_INIT.equals(offlineCtrlDO.getStat())
//						&& !OfflineCtrlDO.STAT_CANCEL.equals(offlineCtrlDO.getStat())) {
//					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次状态不是待启用或者作废状态，不能删除");
//				}
//				instance.deleteOfflineCtrlDO(whereOfflineCtrlDO);
//				// 删除明细
//				OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
//				whereOfflineDtlDO.setBusiNo(offlineCtrlDO.getBusiNo());
//				whereOfflineDtlDO.setBatNo(offlineCtrlDO.getBatNo());
//				OfflineDtlDao.getInstance().deleteOfflineDtlDO(whereOfflineDtlDO);
//
//				TrcLog.info(logFile, "删除批次批次完成");
//			} else {
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "操作类型错误");
//			}

//		} catch (Exception e) {
//			e.printStackTrace(BaseLog.getExpOut());
//			throw e;
//		}

		return resDTO;
	}

}
