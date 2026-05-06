package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlModReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlModReqListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlModResDTO;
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
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.util.CollectionUtils;

/**
 * 非联网缴费信息维护
 *
 * @author sunlu8719
 *
 */
public class MLppOfflinePayDtlModService {
	// 单例模式
	private static MLppOfflinePayDtlModService inst = null;

	private MLppOfflinePayDtlModService() {
	}

	public static synchronized MLppOfflinePayDtlModService getInstance() {
		if (inst == null) {
			inst = new MLppOfflinePayDtlModService();
		}
		return inst;
	}

	public MLppOfflinePayDtlModResDTO offlinePayDtlMod(MLppOfflinePayDtlModReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		MLppOfflinePayDtlModResDTO resDTO = new MLppOfflinePayDtlModResDTO();
		OfflineDtlDao instance = OfflineDtlDao.getInstance();
		try {
			// 查询明细信息
			OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
			whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
			whereOfflineDtlDO.setProjName(reqDTO.getProjName());
			whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
			TrcLog.info(logFile,"序号为：%s",reqDTO.getSubSer());
			whereOfflineDtlDO.setSubSer(reqDTO.getSubSer());
			OfflineDtlDO offlineDtlDO = null;
			if (OfflineDtlDao.OPER_DEL.equals(reqDTO.getOperTp())
					|| OfflineDtlDao.OPER_UPT.equals(reqDTO.getOperTp())) {
				offlineDtlDO = instance.getOfflineDtlDOSer(whereOfflineDtlDO);
				if (offlineDtlDO == null) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费明细信息不存在");
				}
			}

			// 新增
			if (OfflineDtlDao.OPER_INST.equals(reqDTO.getOperTp())) {
				if (reqDTO.getMLppOfflinePayDtlModReqListDTOList().size() == 0) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "新增缴费明细记录为空");
				}

				// 获取最大的子序号
				long subSer = instance.getOfflineMaxSer(whereOfflineDtlDO);
				// 为了区分是文件导入还是单笔添加，暂定规则100w以下为文件导入，单笔新增从100w开始递增。
				if (subSer < OfflineDtlDO.MAX_FILE_NUM) {
					subSer = OfflineDtlDO.MAX_FILE_NUM;
				} else {
					subSer++;
				}
				try {
					for (int i = 0; i < reqDTO.getMLppOfflinePayDtlModReqListDTOList().size(); i++) {
						MLppOfflinePayDtlModReqListDTO payList = reqDTO.getMLppOfflinePayDtlModReqListDTOList().get(i);
						offlineDtlDO = new OfflineDtlDO();
						offlineDtlDO.setBusiNo(reqDTO.getBusiNo());
						offlineDtlDO.setBusiName(reqDTO.getBusiName());
//						offlineDtlDO.setBusiTp(reqDTO.getBusiTp());
						offlineDtlDO.setCrtDate(PubUtil.getPlatDate());
						offlineDtlDO.setProjName(reqDTO.getProjName());

						offlineDtlDO.setSubSer(subSer++);
						offlineDtlDO.setStat(OfflineDtlDO.STAT_WAIT_PAY);
//						if (StringTool.isNullOrEmpty(payList.getPayNo())) {
//							throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号不能为空");
//						}
						offlineDtlDO.setPayNo(payList.getPayNo());
						// 检查批次内缴费号是否已存在。
//						if (instance.getOfflineDtlDOByPayNo(offlineDtlDO) != null) {
//							throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次已存在相同的缴费号");
//						}

						if (!StringTool.isNullOrEmpty(payList.getName())) {
							offlineDtlDO.setName(payList.getName());
						}
						if (!StringTool.isNullOrEmpty(payList.getPhoneNo())) {
							offlineDtlDO.setPhoneNo(payList.getPhoneNo());
						}
						if (!StringTool.isNullOrEmpty(payList.getOweMonth())) {
							offlineDtlDO.setOweMonth(payList.getOweMonth());
						} else {
							offlineDtlDO.setOweMonth(reqDTO.getOweMonth());
						}

						if (!StringTool.isNullOrEmpty(payList.getAddr())) {
							offlineDtlDO.setAddr(payList.getAddr());
						}
						if (!StringTool.isNullOrEmpty(payList.getCommunity())) {
							offlineDtlDO.setCommunity(payList.getCommunity());
						}
						if (!StringTool.isNullOrEmpty(payList.getBuidNo())) {
							offlineDtlDO.setBuidNo(payList.getBuidNo());
						}
						if (!StringTool.isNullOrEmpty(payList.getUnitNo())) {
							offlineDtlDO.setUnitNo(payList.getUnitNo());
						}
						if (!StringTool.isNullOrEmpty(payList.getRoomNo())) {
							offlineDtlDO.setRoomNo(payList.getRoomNo());
						}

						offlineDtlDO.setTotArea(payList.getTotArea());
						offlineDtlDO.setUnitPrice(payList.getUnitPrice());
						offlineDtlDO.setUseNum(payList.getUseNum());

						offlineDtlDO.setTotAmt(payList.getTotAmt());
						offlineDtlDO.setDctAmt(payList.getDctAmt());
						offlineDtlDO.setDctQta(payList.getDctQta());
						offlineDtlDO.setPrctlAmt(payList.getPrctlAmt());
						if (new BigDecimal(payList.getPrctlAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)
								.compareTo(BigDecimal.ZERO) == 0) {
							throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费金额不合法");
						}
						offlineDtlDO.setFeeAmt(payList.getFeeAmt());
						offlineDtlDO.setLateFeeAmt(payList.getLateFeeAmt());
						if (!StringTool.isNullOrEmpty(payList.getCertTp())) {
							offlineDtlDO.setCertTp(payList.getCertTp());
						}
						if (!StringTool.isNullOrEmpty(payList.getCertNo())) {
							offlineDtlDO.setCertNo(payList.getCertNo());
						}
						if (!StringTool.isNullOrEmpty(payList.getStuId())) {
							offlineDtlDO.setStuId(payList.getStuId());
						}
						if (!StringTool.isNullOrEmpty(payList.getStuClass())) {
							offlineDtlDO.setStuClass(payList.getStuClass());
						}
						if (!StringTool.isNullOrEmpty(payList.getCollege())) {
							offlineDtlDO.setCollege(payList.getCollege());
						}
						if (!StringTool.isNullOrEmpty(payList.getSchool())) {
							offlineDtlDO.setSchool(payList.getSchool());
						}
						if (!StringTool.isNullOrEmpty(payList.getMajor())) {
							offlineDtlDO.setMajor(payList.getMajor());
						}
						if (!StringTool.isNullOrEmpty(payList.getPhoneNo())) {
							offlineDtlDO.setMajor(payList.getPhoneNo());
						}

						instance.insertOfflineDtl(offlineDtlDO);
						// 新增完后更新批次表的总笔数和总金额。
//						offlineCtrlDO.setTotNum(offlineCtrlDO.getTotNum() + 1);
//						offlineCtrlDO.setTotAmt(LppsUtils.add(offlineCtrlDO.getTotAmt(), offlineDtlDO.getTotAmt()));
//						OfflineCtrlDao.getInstance().updateOfflineCtrl(offlineCtrlDO, whereOfflineCtrlDO);
						TrcLog.info(logFile, "明细新增完成...");
					}
				} catch (Exception e) {
					DBUtil.rollback();
					e.printStackTrace(BaseLog.getExpOut());
					throw e;
				} finally {
					DBUtil.commit();
				}

			} else if (OfflineDtlDao.OPER_UPT.equals(reqDTO.getOperTp())) {
				if(null != offlineDtlDO){

					if (!OfflineDtlDO.STAT_WAIT_PAY.equals(offlineDtlDO.getStat())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费明细非待缴费状态，不能修改");
					}
					offlineDtlDO = new OfflineDtlDO();
					String operStat = reqDTO.getOperStat();
					if (!StringTool.isNullOrEmpty(operStat)) {
						if(operStat.equals(OfflineDtlDO.OPER_STAT_ERR_ADD)){
							String posSeq = reqDTO.getShortRmrk();
							PosDtlDO wherePosDtlDO = new PosDtlDO();
							wherePosDtlDO.setBusiNo(reqDTO.getBusiNo());
							wherePosDtlDO.setPosSeq(posSeq);
							PosDtlDO posDtlDO = PosDtlDao.getInstance().getPosDtlDO(wherePosDtlDO);
							//进行缴费账单明细收单差错补录
							dealPayDtls(posDtlDO);
						}else if(!operStat.equals(OfflineDtlDO.OPER_STAT_DEFAULT)){
							// 只更新状态
							offlineDtlDO.setOperStat(reqDTO.getOperStat());
							//更新平台日期  清算的时候汇总差错补录明细
							offlineDtlDO.setPlatDate(PubUtil.getPlatDate());
							offlineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
						}

					}
					// 更新
					MLppOfflinePayDtlModReqListDTO payList = reqDTO.getMLppOfflinePayDtlModReqListDTOList().get(0);
					offlineDtlDO.setSubSer(payList.getSubSer());
					if (!StringTool.isNullOrEmpty(payList.getPayNo())) {
						offlineDtlDO.setPayNo(payList.getPayNo());
					}
					if (!StringTool.isNullOrEmpty(payList.getPhoneNo())) {
						offlineDtlDO.setPhoneNo(payList.getPhoneNo());
					}
					if (!StringTool.isNullOrEmpty(payList.getName())) {
						offlineDtlDO.setName(payList.getName());
					}
					if (!StringTool.isNullOrEmpty(payList.getOweMonth())) {
						offlineDtlDO.setOweMonth(payList.getOweMonth());
					}
					if (!StringTool.isNullOrEmpty(payList.getAddr())) {
						offlineDtlDO.setAddr(payList.getAddr());
					}
					if (!StringTool.isNullOrEmpty(payList.getCommunity())) {
						offlineDtlDO.setCommunity(payList.getCommunity());
					}
					if (!StringTool.isNullOrEmpty(payList.getBuidNo())) {
						offlineDtlDO.setBuidNo(payList.getBuidNo());
					}
					if (!StringTool.isNullOrEmpty(payList.getUnitNo())) {
						offlineDtlDO.setUnitNo(payList.getUnitNo());
					}
					if (!StringTool.isNullOrEmpty(payList.getRoomNo())) {
						offlineDtlDO.setRoomNo(payList.getRoomNo());
					}
					if (!StringTool.isNullOrEmpty(payList.getProjName())) {
						offlineDtlDO.setProjName(payList.getProjName());
					}
					offlineDtlDO.setTotArea(payList.getTotArea());
					offlineDtlDO.setUnitPrice(payList.getUnitPrice());
					offlineDtlDO.setUseNum(payList.getUseNum());
					offlineDtlDO.setTotAmt(payList.getTotAmt());
					offlineDtlDO.setDctAmt(payList.getDctAmt());
					if(LppsUtils.compareAmt(offlineDtlDO.getTotAmt(),offlineDtlDO.getDctAmt()) <=0){
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费金额应大于优惠金额");
					}
					offlineDtlDO.setDctQta(payList.getDctQta());
					offlineDtlDO.setPrctlAmt(payList.getPrctlAmt());
					offlineDtlDO.setFeeAmt(payList.getFeeAmt());
					offlineDtlDO.setLateFeeAmt(payList.getLateFeeAmt());
					if (!StringTool.isNullOrEmpty(payList.getCertTp())) {
						offlineDtlDO.setCertTp(payList.getCertTp());
					}
					if (!StringTool.isNullOrEmpty(payList.getCertNo())) {
						offlineDtlDO.setCertNo(payList.getCertNo());
					}
					if (!StringTool.isNullOrEmpty(payList.getStuId())) {
						offlineDtlDO.setStuId(payList.getStuId());
					}
					if (!StringTool.isNullOrEmpty(payList.getStuClass())) {
						offlineDtlDO.setStuClass(payList.getStuClass());
					}
					if (!StringTool.isNullOrEmpty(payList.getCollege())) {
						offlineDtlDO.setCollege(payList.getCollege());
					}
					if (!StringTool.isNullOrEmpty(payList.getSchool())) {
						offlineDtlDO.setSchool(payList.getSchool());
					}
					if (!StringTool.isNullOrEmpty(payList.getMajor())) {
						offlineDtlDO.setMajor(payList.getMajor());
					}
					if (!StringTool.isNullOrEmpty(payList.getPhoneNo())) {
						offlineDtlDO.setPhoneNo(payList.getPhoneNo());
					}
					whereOfflineDtlDO.setSubSer(payList.getSubSer());

					instance.updateOfflineDtl(offlineDtlDO, whereOfflineDtlDO);
					TrcLog.info(logFile, "明细更新完成...");
				}


			} else if (OfflineDtlDao.OPER_DEL.equals(reqDTO.getOperTp())) {
				if(null != offlineDtlDO){
					// 删除
					if (!OfflineDtlDO.STAT_WAIT_PAY.equals(offlineDtlDO.getStat())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费明细非待缴费状态，不能删除");
					}
					instance.deleteOfflineDtlDO(whereOfflineDtlDO);
					TrcLog.info(logFile, "明细删除完成...");
				}

			}

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}

		return resDTO;
	}

	/**
	 * 根据收单流水补录缴费账单明细
	 * @param posDtlDO
	 */
	private void dealPayDtls(PosDtlDO posDtlDO) {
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
		//将手续费记录到差错补录的流水中
		if(!CollectionUtils.isEmpty(dtlListsDos)){
			dtlListsDos.get(0).setFeeAmt(posDtlDO.getFeeAmt());
		}
		for (OfflineDtlDO dtlListsDo : dtlListsDos) {
			OfflineDtlDao instance = OfflineDtlDao.getInstance();
			// 更新操作状态
			dtlListsDo.setOperStat(OfflineDtlDO.OPER_STAT_ERR_ADD);
			//更新平台日期  清算的时候汇总差错补录明细
			dtlListsDo.setPlatDate(PubUtil.getPlatDate());
			dtlListsDo.setStat(OfflineDtlDO.STAT_PAY_SUCC);
			instance.updateOfflineDtl(dtlListsDo, dtlListsDo);
		}
	}
}
