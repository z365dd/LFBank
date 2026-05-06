package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayBatQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflinePayBatQryService {
	// 单例模式
	private static MLppOfflinePayBatQryService inst = null;

	private MLppOfflinePayBatQryService() {
	}

	public static synchronized MLppOfflinePayBatQryService getInstance() {
		if (inst == null) {
			inst = new MLppOfflinePayBatQryService();
		}
		return inst;
	}

	public MLppOfflinePayBatQryResDTO offLinePayBatQryPage(MLppOfflinePayBatQryReqDTO reqDTO) {
		MLppOfflinePayBatQryResDTO resDTO = new MLppOfflinePayBatQryResDTO();
		String logFile = PubUtil.getLogFile();
		OfflineCtrlDao instance = OfflineCtrlDao.getInstance();

//		try {
//			OfflineCtrlDO whereOfflineCtrlDO = new OfflineCtrlDO();
//			whereOfflineCtrlDO.setBusiNo(reqDTO.getBusiNo());
//			whereOfflineCtrlDO.setBatNo(reqDTO.getBatNo());
//			whereOfflineCtrlDO.setStat(reqDTO.getStat());
//			// 获取总条数
//			Map<String, Object> countOfflineCtrl = instance.countOfflineCtrl(whereOfflineCtrlDO);
//			Object object = countOfflineCtrl.get("TOT_NUM");
//			long totNum = Long.parseLong(object + "");
//			resDTO.setTotNum(totNum);
//			// 默认本次记录数0.如果有列表再重新修改。
//			resDTO.setRecNum(0);
//			List<MLppOfflinePayBatQryResListDTO> resLists = new ArrayList<MLppOfflinePayBatQryResListDTO>();
//			if (totNum > 0) {
//				// 根据分页查询对应的明细条数
//				long page = (long) AppHeadUtil.getStrRecSer();
//				long size = (long) AppHeadUtil.getReqRecNum();
//				TrcLog.info(logFile, "page=" + page + ",size=" + size);
//				List<OfflineCtrlDO> lists = instance.listOfflineCtrlDOPage(whereOfflineCtrlDO, page, size);
//				resDTO.setRecNum(lists.size());
//				for (OfflineCtrlDO list : lists) {
//					MLppOfflinePayBatQryResListDTO resList = new MLppOfflinePayBatQryResListDTO();
//					resList.setBatNo(list.getBatNo());
//					resList.setBusiName(list.getBusiName());
//					resList.setBatNo(list.getBatNo());
//					resList.setBatName(list.getBatName());
//					resList.setCrtDate(list.getBatDate());
//					resList.setStat(list.getStat());
//					resList.setBusiKd(list.getBusiKd());
//					resList.setTranTp(list.getBusiTp());
//					resList.setStrDate(list.getStrDate());
//					resList.setEndDate(list.getEndDate());
//					resList.setTotAmt(list.getTotAmt());
//					resList.setTotNum(list.getTotNum());
//					resList.setSuccTotAmt(list.getSuccTotAmt());
//					resList.setSuccTotNum(list.getSuccTotNum());
//					resList.setFailTotAmt(list.getFailTotAmt());
//					resList.setFailTotNum(list.getFailTotNum());
//					resLists.add(resList);
//				}
//			}
//			resDTO.setMLppOfflinePayBatQryResListDTOList(resLists);
//
//		} catch (Exception e) {
//			e.printStackTrace(BaseLog.getExpOut());
//			throw e;
//		}
		return resDTO;
	}
}
