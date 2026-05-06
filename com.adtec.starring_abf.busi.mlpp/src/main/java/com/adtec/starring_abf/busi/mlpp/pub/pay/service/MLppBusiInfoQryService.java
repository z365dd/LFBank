package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBusiInfoQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBusiInfoQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBusiInfoQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BusiInfoDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BusiInfoDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.TimeCtrlDO;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusiInfoQryService {
	// 单例模式
	private static MLppBusiInfoQryService inst = null;

	private MLppBusiInfoQryService() {
	}

	public static synchronized MLppBusiInfoQryService getInstance() {
		if (inst == null) {
			inst = new MLppBusiInfoQryService();
		}
		return inst;
	}

	/**
	 * 查询商户信息
	 * 
	 * @param reqDTO
	 * @return
	 */
	public MLppBusiInfoQryResDTO qryBusiInfo(MLppBusiInfoQryReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppBusiInfoQryResDTO resDTO = new MLppBusiInfoQryResDTO();
		long rec = BusiInfoDao.getInstance().getTotBusiInfo(reqDTO.getMertNo(), reqDTO.getMertTp());
		CLog.info(logFile, "符合条件总记录数:%ld", () -> (rec));
		resDTO.setTotNum(rec);
		if (rec > 0) {
			List<BusiInfoDO> busiInfoList = BusiInfoDao.getInstance().getBusiInfo(reqDTO.getMertNo(),
					reqDTO.getMertTp(), reqDTO.getPagetNum(), reqDTO.getReqRecNum());
			List<MLppBusiInfoQryResListDTO> list = new ArrayList<MLppBusiInfoQryResListDTO>(busiInfoList.size());
			for (int i = 0; i < busiInfoList.size(); i++) {
				MLppBusiInfoQryResListDTO resList = new MLppBusiInfoQryResListDTO();
				resList.setCity(busiInfoList.get(i).getCity());
				resList.setEndTime(busiInfoList.get(i).getEndTime());
				resList.setStrTime(busiInfoList.get(i).getStrTime());
				resList.setMertTp(busiInfoList.get(i).getMertTp());
				resList.setMertNo(busiInfoList.get(i).getBusiNo());
				resList.setMertName(busiInfoList.get(i).getMertName());
				resList.setMertAddr(busiInfoList.get(i).getMertAddr());
				resList.setRuleTp(busiInfoList.get(i).getRuleTp());
				resList.setSignFlg(busiInfoList.get(i).getSignFlg().equals("01") ? "Y" : "N");
				// 城市的值从地址取
				int idx1 = busiInfoList.get(i).getMertAddr().indexOf("-");
				if (-1 != idx1) {
					int idx2 = busiInfoList.get(i).getMertAddr().indexOf("市");
					String city = busiInfoList.get(i).getMertAddr().substring(idx1 + 1, idx2);
					resList.setCity(city);
				}

				/**
				 * 判断交易是否能够执行
				 */
				String payFlg = "Y";
				
				if(!StringTool.isNullOrEmpty(resList.getRuleTp())) {
					String format = "";
					if (TimeCtrlDO.RULE_TIME.equals(busiInfoList.get(i).getRuleTp())) {
						format = "HH:mm";
					} else if (TimeCtrlDO.RULE_DATE.equals(busiInfoList.get(i).getRuleTp())) {
						format = "dd";
					} else if (TimeCtrlDO.RULE_DATE_TIME.equals(busiInfoList.get(i).getRuleTp())) {
						format = "yyyy-MM-dd HH:mm";
					}
					String nowDateTime = DateTool.getNowDateByFmt(format);
					// 时间或者日期模式，不涉及跨日问题。
					if (busiInfoList.get(i).getEndTime().compareTo(busiInfoList.get(i).getStrTime()) >= 0) {
						if (nowDateTime.compareTo(busiInfoList.get(i).getStrTime()) >= 0
								&& nowDateTime.compareTo(busiInfoList.get(i).getEndTime()) <= 0) {
							payFlg = "N";
						}
					} else {
						if (nowDateTime.compareTo(busiInfoList.get(i).getStrTime()) >= 0
								|| nowDateTime.compareTo(busiInfoList.get(i).getEndTime()) <= 0) {
							payFlg = "N";
						}
					}
				}
				resList.setPayFlg(payFlg);
				list.add(resList);
			}
			resDTO.setList(list);
			resDTO.setRecNum(list.size());
		} else {
			resDTO.setRecNum(0);
			resDTO.setList(null);
		}

		return resDTO;
	}

}
