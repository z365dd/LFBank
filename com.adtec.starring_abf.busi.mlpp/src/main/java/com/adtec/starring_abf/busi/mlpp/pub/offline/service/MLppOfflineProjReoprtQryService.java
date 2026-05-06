package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjReoprtQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjReoprtQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineProjReoprtQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_pubfunc.util.DBUtil;

public class MLppOfflineProjReoprtQryService {
	// 单例模式
	private static MLppOfflineProjReoprtQryService inst = null;

	private MLppOfflineProjReoprtQryService() {
	}

	public static synchronized MLppOfflineProjReoprtQryService getInstance() {
		if (inst == null) {
			inst = new MLppOfflineProjReoprtQryService();
		}
		return inst;
	}

	public MLppOfflineProjReoprtQryResDTO qryProjReport(MLppOfflineProjReoprtQryReqDTO reqDTO) {
		MLppOfflineProjReoprtQryResDTO resDTO = new MLppOfflineProjReoprtQryResDTO();

		try {
			OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
			whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
			whereOfflineDtlDO.setProjName(reqDTO.getProjName());
			whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
			whereOfflineDtlDO.setStrDate(reqDTO.getStrDate());
			whereOfflineDtlDO.setEndDate(reqDTO.getEndDate());
			OfflineCtrlDao ctrlDao = OfflineCtrlDao.getInstance();
			// 统计汇总信息
			List<Map<String, Object>> countList = OfflineDtlDao.getInstance().countOfflineDtl(whereOfflineDtlDO);
			// 将总条数存在where对象中了。
			resDTO.setTotNum(whereOfflineDtlDO.getUseNum());
			resDTO.setRecNum(countList.size());
			List<MLppOfflineProjReoprtQryResListDTO> mLppOfflineProjReoprtQryResListDTOList = new ArrayList<MLppOfflineProjReoprtQryResListDTO>();
			if (countList.size() > 0) {
				for (Map<String, Object> coutReport : countList) {
					MLppOfflineProjReoprtQryResListDTO projReportList = new MLppOfflineProjReoprtQryResListDTO();
					projReportList.setBusiNo(reqDTO.getBusiNo());
					projReportList.setBusiName((String) coutReport.get("BUSI_NAME"));
					projReportList.setProjName((String) coutReport.get("PROJ_NAME"));
					projReportList.setProjTp((String) coutReport.get("PROJ_TP"));
					projReportList.setOweMonth((String) coutReport.get("OWE_MONTH"));
					projReportList.setFileName((String) coutReport.get("FILE_NAME"));
					//查询对应批次信息 如果没有 生成一条批次记录
					OfflineCtrlDO whereOfflineCtrlDO = new OfflineCtrlDO();
					whereOfflineCtrlDO.setBusiNo(projReportList.getBusiNo());
					whereOfflineCtrlDO.setProjName(projReportList.getProjName());
					whereOfflineCtrlDO.setOweMonth(projReportList.getOweMonth());
					OfflineCtrlDO offlineCtrlDO = ctrlDao.getOfflineCtrlDO(whereOfflineCtrlDO);
					if (offlineCtrlDO == null) {
						whereOfflineCtrlDO.setBusiName(projReportList.getBusiName());
						whereOfflineCtrlDO.setStrDate((String) coutReport.get("STR_DATE"));
						whereOfflineCtrlDO.setEndDate((String) coutReport.get("END_DATE"));
						whereOfflineCtrlDO.setCrtDate((String) coutReport.get("STR_DATE"));
						whereOfflineCtrlDO.setStat(OfflineCtrlDO.STAT_SUCC);
						whereOfflineCtrlDO.setProcNum(0);
						ctrlDao.insertOfflineCtrl(whereOfflineCtrlDO);
					}

					long totNum = 0L;
					if (coutReport.get("TOT_NUM") != null) {
						totNum = Long.parseLong("" + coutReport.get("TOT_NUM"));
					}
					projReportList.setTotNum(totNum);
					double totAmt = 0.00;
					if (coutReport.get("TOT_AMT") != null) {
						totAmt = Double.parseDouble("" + coutReport.get("TOT_AMT"));
					}
					projReportList.setTotAmt(totAmt);
					long succTotNum = 0L;
					if (coutReport.get("SUCC_TOT_NUM") != null) {
						succTotNum = Long.parseLong("" + coutReport.get("SUCC_TOT_NUM"));
					}
					projReportList.setSuccTotNum(succTotNum);
					double succTotAmt = 0.00;
					if (coutReport.get("SUCC_TOT_AMT") != null) {
						succTotAmt = Double.parseDouble("" + coutReport.get("SUCC_TOT_AMT"));
					}
					projReportList.setSuccTotAmt(succTotAmt);
					long failTotNum = 0L;
					if (coutReport.get("FAIL_TOT_NUM") != null) {
						failTotNum = Long.parseLong("" + coutReport.get("FAIL_TOT_NUM"));
					}
					projReportList.setFailTotNum(failTotNum);
					double failTotAmt = 0.00;
					if (coutReport.get("FAIL_TOT_AMT") != null) {
						failTotAmt = Double.parseDouble("" + coutReport.get("FAIL_TOT_AMT"));
					}
					projReportList.setFailTotAmt(failTotAmt);
					projReportList.setStrDate((String) coutReport.get("STR_DATE"));
					projReportList.setEndDate((String) coutReport.get("END_DATE"));
					mLppOfflineProjReoprtQryResListDTOList.add(projReportList);
				}
			}
			resDTO.setMLppOfflineProjReoprtQryResListDTOList(mLppOfflineProjReoprtQryResListDTOList);
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}
		return resDTO;

	}
}
