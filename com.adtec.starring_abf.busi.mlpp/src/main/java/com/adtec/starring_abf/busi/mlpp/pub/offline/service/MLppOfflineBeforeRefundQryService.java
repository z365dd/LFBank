package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineBeforeRefundQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineBeforeRefundQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.PosDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.PosDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineBillDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineBillDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

public class MLppOfflineBeforeRefundQryService {
	// 单例模式
	private static MLppOfflineBeforeRefundQryService inst = null;

	private MLppOfflineBeforeRefundQryService() {
	}

	public static synchronized MLppOfflineBeforeRefundQryService getInstance() {
		if (inst == null) {
			inst = new MLppOfflineBeforeRefundQryService();
		}
		return inst;
	}

	public MLppOfflineBeforeRefundQryResDTO qryOfflinePayProjInfo(MLppOfflineBeforeRefundQryReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppOfflineBeforeRefundQryResDTO resDTO = new MLppOfflineBeforeRefundQryResDTO();
		List<OfflineDtlDO> listOfflineDtlDOs = new ArrayList<>();
		StringBuilder sb = new StringBuilder();
		if(OfflineDtlDO.OPER_STAT_ERR_ADD.equals(reqDTO.getMsgClob())){
			PosDtlDO wherePosDtlDO = new PosDtlDO();
			wherePosDtlDO.setBusiNo(reqDTO.getBusiNo());
			wherePosDtlDO.setPosSeq(reqDTO.getPlatSeq());
			PosDtlDO posDtlDO = PosDtlDao.getInstance().getPosDtlDO(wherePosDtlDO);
			if(null == posDtlDO){
				throw new BaseException(CommUtil.ERROR_CHECK, "没有查询到对应的收单流水信息,请核实");
			}
			listOfflineDtlDOs = getPayDtls(posDtlDO);
			sb.append("即将补录的明细如下：");
		}else{
			OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
			whereOfflineDtlDO.setPlatDate(reqDTO.getPlatDate());
			whereOfflineDtlDO.setPlatSeq(reqDTO.getPlatSeq());
			whereOfflineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
			whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
			listOfflineDtlDOs = OfflineDtlDao.getInstance().listOfflineDtlDO(whereOfflineDtlDO);
			if (listOfflineDtlDOs.size() == 0) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "不存在支付成功的明细列表");
			}
			if (listOfflineDtlDOs.size() > 1) {
				sb.append("本次为合并支付退费,");
			}
			sb.append("即将退费的明细如下：");
		}
		for (Iterator iterator = listOfflineDtlDOs.iterator(); iterator.hasNext();) {
			OfflineDtlDO offlineDtlDO = (OfflineDtlDO) iterator.next();
			sb.append("\n费用名称:").append(offlineDtlDO.getProjName()).append(",").append("金额:")
					.append(new BigDecimal(offlineDtlDO.getPrctlAmt()).setScale(2,BigDecimal.ROUND_HALF_UP));
		}
		resDTO.setRetMsg(sb.toString());
		return resDTO;
	}

	private List<OfflineDtlDO> getPayDtls(PosDtlDO posDtlDO) {

		String logFile = PubUtil.getLogFile();
		//根据收单对账信息的缴费账单编号获取对应的缴费账单
		String payBillNo = posDtlDO.getPayBillNo();
		OfflineBillDO whereBillDo = new OfflineBillDO();
		whereBillDo.setBusiNo(LocalHeadUtil.getBusiNo());
		whereBillDo.setPayBillNo(payBillNo);
		OfflineBillDO offlineBillDO = OfflineBillDao.getInstance().getOfflineBillDO(whereBillDo);
		if (null == offlineBillDO) {
			throw new BaseException(CommUtil.ERROR_CHECK, "没有查询到对应的缴费账单信息,请核实");
		}
		//解析账单明细
		String payBillSer = posDtlDO.getPayBillSer();
		String payBill = LppsUtils.gzipUncompress(offlineBillDO.getMsgClob());
		byte[] decode = Base64.getDecoder().decode(payBill);
		String data = new String(decode);
		TrcLog.info(logFile, "请求扩展数据[%s]", data);
		JSONObject parse = (JSONObject) JSON.parse(data);
		JSONArray list = parse.getJSONArray("list");
		JSONArray jsonArray = new JSONArray();
		if (StringTool.isNullOrEmpty(payBillSer)) {
			jsonArray = list;
		} else {
			String[] billNos = payBillSer.split("-");
			for (String billNo : billNos) {
				JSONObject jsonObject = list.getJSONObject(Integer.parseInt(billNo) - 1);
				jsonArray.add(jsonObject);
			}
		}
		String projTp = parse.getString("proj_tp");
		String stuId = parse.getString("stu_id");
		String name = parse.getString("name");
		String stuClass = parse.getString("stu_class");
		double totAmt = 0.00;
		List<OfflineDtlDO> dtlListsDos = new ArrayList<>();
		//获取待缴费账单明细
		for (int j = 0; j < jsonArray.size(); j++) {
			JSONObject object = (JSONObject) jsonArray.get(j);
			OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
			whereOfflineDtlDO.setBusiNo(object.getString("busi_no"));
			whereOfflineDtlDO.setProjName(object.getString("proj_name"));
			whereOfflineDtlDO.setProjTp(object.getString("proj_tp"));
			whereOfflineDtlDO.setOweMonth(object.getString("owe_month"));
			whereOfflineDtlDO.setSubSer(object.getInteger("sub_ser"));
			if (OfflineProjDO.PROJ_TP_MER_IMPORT.equals(projTp)) {
				OfflineDtlDO offlineDtlDO = OfflineDtlDao.getInstance().getOfflineDtlDOSer(whereOfflineDtlDO);
				offlineDtlDO.setStuId(stuId);
				offlineDtlDO.setName(name);
				offlineDtlDO.setStuClass(stuClass);
				dtlListsDos.add(offlineDtlDO);
				if (!OfflineDtlDO.STAT_WAIT_PAY.equals(offlineDtlDO.getStat())
						&& !OfflineDtlDO.STAT_RTN_ALL.equals(offlineDtlDO.getStat())) {
					//如果一条不是 待缴费 整个缴费账单就没有必要继续遍历了
					throw new BaseException(CommUtil.ERROR_CHECK, "查询缴费账单明细状态为已缴费,无法补录");
				}
				totAmt = LppsUtils.add(totAmt, LppsUtils.sub(offlineDtlDO.getTotAmt(), offlineDtlDO.getDctAmt()));
			}
		}
		if (LppsUtils.compareAmt(totAmt, posDtlDO.getTranAmt()) != 0) {
			throw new BaseException(CommUtil.ERROR_CHECK, "查询缴费账单明细金额与补录收单金额不一致,无法补录");
		}
		return dtlListsDos;
	}
}
