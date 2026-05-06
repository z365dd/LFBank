package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayComnRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayComnRevsResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.dct.service.DctService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.DctBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.DctBookDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppPayComnRevsService.java<br>
 * 功能说明: 通用冲正服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2023年8月10日上午9:39:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yangjqa 创建<br>
 */
public class MLppPayComnRevsService {
	// 单例模式
	private static MLppPayComnRevsService inst = null;

	private MLppPayComnRevsService() {
	}

	public static synchronized MLppPayComnRevsService getInstance() {
		if (inst == null) {
			inst = new MLppPayComnRevsService();
		}
		return inst;
	}

	/**
	 * 通用欠费查询
	 * 
	 * @param reqDTO
	 * @return resDTO
	 * @throws Exception
	 */
	public MLppPayComnRevsResDTO dealMLppPayComnRevs(MLppPayComnRevsReqDTO reqDTO) throws Exception {
		MLppPayComnRevsResDTO resDTO = new MLppPayComnRevsResDTO();
		String logFile = PubUtil.getLogFile();
		// 冲正前处理
		BookDO bookDO = chkOldRevsStat(reqDTO);
		bookDO.setRevsDesc(reqDTO.getRevsDesc());

		try {
			// 冲正处理
			String chlNo = SysHeadUtil.getChnlNo();
			if (StringTool.isNullOrEmpty(chlNo)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "发起方渠道不能为空。"); // 80001004检查项错
			}

			@SuppressWarnings("unchecked")
			Map<String, Object> chnlMap = (Map<String, Object>) PubUtil.getLocalMap().get("CHNL_MAP_" + chlNo);
			String chnlTp = (String) chnlMap.get("CHNL_TP");

			// 先判断渠道是否为行内渠道，如果是行内渠道则判断是否为柜面渠道（目前水费业务只能从柜面渠道发起冲正）
			if (MLppUtil.INNER_CHNL_TP.equals(chnlTp)) {
				// 判断是否隔日冲正
				if (!PubUtil.getPlatDate().equals(bookDO.getPlatDate())) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非当日不能发起缴费取消");
				}

				// 根据业务参数决定业务是否连接第三方
				boolean isOnline = ParaBusiBaseDO.isOnline();
				if (isOnline) {
					// 联网缴费上第三方冲正
					TrcLog.info(logFile, "进行联机冲正");

					if (!BookDOConst.TRAN_TP_PAY.equals(bookDO.getTranTp())) {
						throw new BaseException("80001004", "银行与第三方冲正暂不支持该冲正类型[" + bookDO.getTranTp() + "]。");
					}
					// 将渠道冲正日期和流水更新至数据库
					bookDO.setRevsDate(AppHeadUtil.getReqDate());
					bookDO.setRevsSeq(AppHeadUtil.getReqSeq());

					TrcLog.info(logFile, "冲正顺序，先第三方后行内");
					try {
						// 调用第三方服务
						doOcpGpmTrdPayRevs(bookDO);
						// 核心冲正
						doFactTranAcctRvs(bookDO);
						// 营销平台冲正
						doDctRevs(bookDO);
						TrcLog.info(logFile, "整个交易冲正完成");
						bookDO.setTranStat(BookDOConst.TRAN_STAT_REVS);
					} catch (Exception e) {
						// 因为营销冲正异常返回的只有一个固定的异常码，这里交易超时只能是三方超时或者核心超时。
						String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
						if (CommUtil.ERROR_TIME_OUT.equals(errCode)) {
							bookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
						}
						throw e;
					}

				} else {
//					// 直冲行内
//					TrcLog.info(logFile, "非联网缴费冲正交易");
//					try {
//						doFactTranAcctRvs(bookDO);
//					} catch (Exception e) {
//						String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
//						if (CommUtil.ERROR_TIME_OUT.equals(errCode)) {
//							bookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
//						}
//						throw e;
//					}
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "功能暂不支持");

				}
			} else {
				// 第三方渠道
				TrcLog.info(logFile, "第三方发起冲正交易");
				try {
					doFactTranAcctRvs(bookDO);
				} catch (Exception e) {
					String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
					if (CommUtil.ERROR_TIME_OUT.equals(errCode)) {
						bookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
					}
					throw e;
				}
			}

			bookDO.setTranStat(BookDOConst.TRAN_STAT_REVS);
			bookDO.setRetCode(CommUtil.SUCCESS_CODE);
			bookDO.setRetMsg("冲正成功");
			TrcLog.info(logFile, "通用缴费冲正服务调用成功结束");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());

			throw e;
		} finally {
			BookDO whereBookDO = new BookDO();
			whereBookDO.setPlatDate(bookDO.getPlatDate());
			whereBookDO.setPlatSeq(bookDO.getPlatSeq());
			BookDao.getInstance().updateBook(bookDO, whereBookDO);
			DBUtil.commit();
			// 返回报文赋值
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String outElemName = svcLogic.getOutElemName();
			CompSDO body = ElemUtil.getRootSDO(outElemName);

			body.setValue("ACCT", bookDO.getPayAcct());
			body.setValue("ACCT_NAME", bookDO.getPayAcctName());
			body.setValue("ORIG_REQ_DATE", bookDO.getReqDate());
			body.setValue("ORIG_REQ_SEQ", bookDO.getReqSeq());
			body.setValue("TOT_AMT", bookDO.getTotAmt());
			body.setValue("PRCTL_AMT", bookDO.getPrctlAmt());
			body.setValue("ADDR", bookDO.getAddr());
			body.setValue("CUST_NAME", bookDO.getName());
			body.setValue("PAY_NO", bookDO.getPayNo());
			body.setValue("BUSI_NAME", bookDO.getBusiName());
			body.setValue("BUSI_NO", bookDO.getBusiNo());
			// 获取单位参数，从单位参数表中获取单位类型。
			Map<String, Object> entrInfo = LppsUtils.getEntrInfo(bookDO.getEntrNo());
			body.setValue("BUSI_TP", entrInfo.get("SHORT_RMRK"));
		}

		return resDTO;
	}

	/**
	 * 根据冲正参数配置项检查
	 * 
	 * @param payComnRevsReqDTO
	 * @return
	 */
	public BookDO chkOldRevsStat(MLppPayComnRevsReqDTO payComnRevsReqDTO) {

		// 报文中必须上送原渠道号，否则不管参数如何配置都只能原渠道进行冲正
		BookDao bookDao = BookDao.getInstance();
		BookDO bookDO = new BookDO();

		if (!LppsUtils.GM_CHNL.equals(SysHeadUtil.getChnlNo())) { // 如果允许柜面跨渠道冲正，但非柜面渠道，则赋值原渠道号
			throw new BaseException(CommUtil.ERROR_CHECK, "非柜面不允许发起取消。");
		}

		// 检查必输信息
		if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigReqSeq())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水号不能为空。");
		}
		if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigReqDate())) {
			throw new BaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空。");
		}

		bookDO = bookDao.getBookDOByReqSeq(payComnRevsReqDTO.getOrigReqDate(), payComnRevsReqDTO.getOrigReqSeq(),
				payComnRevsReqDTO.getOrigChnlNo());

		if (bookDO == null) {
			throw new BaseException(CommUtil.ERROR_CHECK, "冲正原记录不存在");
		}

		if (bookDO.getSeqTp().equals(BookDOConst.SEQ_TYPE_ADDED)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "补录交易不能冲正"); // 80001045-冲正已拒绝
		}
		if (bookDO.getTranStat().equals(BookDOConst.TRAN_STAT_FAIL)
				&& (bookDO.getDctStat().equals(BookDOConst.DCT_STAT_FAIL)
						|| bookDO.getDctStat().equals(BookDOConst.DCT_STAT_INIT))) {
			throw new BaseException(CommUtil.ERROR_CHECK, "原失败交易,不能冲正"); // 80001045-冲正已拒绝
		}
		if (bookDO.getTranStat().equals(BookDOConst.TRAN_STAT_REVS)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "已冲正交易不能再次冲正"); // 80001045-冲正已拒绝
		}

		// 隔日冲正检查
		if (!ParaBusiDO.isNextDayRevs()) {// 不允许隔日冲正
			String orgPlatDate = bookDO.getPlatDate();
			if (!orgPlatDate.equals(CommUtil.trim(PubUtil.getPlatDate()))) {
				throw new BaseException("80001045", "不支持隔日冲正"); // 80001045-冲正已拒绝
			}
		}

		String payNo = payComnRevsReqDTO.getPayNo(); // 校验与原缴费号一致
		if (!StringTool.isNullOrEmpty(payNo)) {
			if (!payNo.equals(bookDO.getPayNo())) {
				throw new BaseException(CommUtil.ERROR_CHECK, "校验与原缴费号一致失败"); // 80001045-冲正已拒绝
			}
		}
		if (!StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigChnlNo())) {
			if (!payComnRevsReqDTO.getOrigChnlNo().equals(bookDO.getChnlNo())) {
				throw new BaseException(CommUtil.ERROR_CHECK, "校验与原渠道号一致失败"); // 80001045-冲正已拒绝
			}
		}

		return bookDO;
	}

	/**
	 * 
	 * @param bookDO
	 */
	private void doFactTranAcctRvs(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "核心冲正服务调用开始...");
		// 冲正处理
		if (BookDOConst.HOST_STAT_SUCC.equals(bookDO.getHostStat())
				|| BookDOConst.HOST_STAT_TIMEOUT.equals(bookDO.getHostStat())) {
			// 请求核心
			FActTranAcctRvsReqDTO fActTranAcctRvsReqDTO = new FActTranAcctRvsReqDTO();
			fActTranAcctRvsReqDTO.setSumDesc(bookDO.getRevsDesc());
			fActTranAcctRvsReqDTO.setPayTp(bookDO.getPayTp());
			fActTranAcctRvsReqDTO.setOrigTranDate(bookDO.getReqHostDate());
			fActTranAcctRvsReqDTO.setOrigTranSeq(bookDO.getReqHostSeq());
			fActTranAcctRvsReqDTO.setFlg("1");// 是否隔日冲正。0--允许1--不允许
			String revsDate = PubUtil.getPlatDate();
			String revsSeq = LppsUtils.getLfBankSeq();
			try {
				HostService.getInstance().callFActTranAcctRvs(fActTranAcctRvsReqDTO, revsDate, revsSeq);
				bookDO.setHostStat(BookDOConst.HOST_STAT_REVS);
			} catch (BaseException e) {
				bookDO.setRetCode(e.getErrorCode());
				bookDO.setRetMsg(e.getErrorDesc());
				throw e;
			}
		}

		TrcLog.info(logFile, "行内冲正服务调用成功结束");
	}

	/**
	 * 调用三方进行冲正
	 * 
	 * @param bookDO
	 */
	private void doOcpGpmTrdPayRevs(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		// 冲正处理
		if (BookDOConst.OTH_STAT_SUCC.equals(bookDO.getOthStat())
				|| BookDOConst.OTH_STAT_TIMEOUT.equals(bookDO.getOthStat())) {
			try {
				TrcLog.info(logFile, "三方冲正服务调用开始...");
				// 请求核心
				OcpLppTrdPayRevsReqDTO ocpLppTrdPayRevsReqDTO = new OcpLppTrdPayRevsReqDTO();
				ocpLppTrdPayRevsReqDTO.setTranTp(bookDO.getTranTp());
				ocpLppTrdPayRevsReqDTO.setAcct(bookDO.getPayAcct());
				ocpLppTrdPayRevsReqDTO.setOrigReqDate(bookDO.getOthDate());
				ocpLppTrdPayRevsReqDTO.setOrigReqSeq(bookDO.getOthSeq());
				ocpLppTrdPayRevsReqDTO.setPayNo(bookDO.getPayNo());
				ocpLppTrdPayRevsReqDTO.setTotAmt(bookDO.getTotAmt());
				ocpLppTrdPayRevsReqDTO.setRevsDesc(bookDO.getRevsDesc());

				OcpService.getInstance().callOcpLppTrdPayRevs(ocpLppTrdPayRevsReqDTO, PubUtil.getPlatDate(),
						LppsUtils.getPlatSeq());
				bookDO.setOthStat(BookDOConst.OTH_STAT_REVS);
				TrcLog.info(logFile, "三方冲正服务调用成功结束");
			} catch (BaseException e) {
				// 三方冲正是第一步，如果冲正失败不更新表
//				bookDO.setRetCode(e.getErrorCode());
//				bookDO.setRetMsg(e.getErrorDesc());
				throw e;
			}
		}
	}

	/**
	 * 调用营销平台进行冲正
	 * 
	 * @param bookDO
	 */
	private void doDctRevs(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "优惠冲正服务调用开始...");
		// 冲正处理
		if (BookDOConst.DCT_STAT_SUCC.equals(bookDO.getDctStat())
				|| BookDOConst.DCT_STAT_TIMEOUT.equals(bookDO.getDctStat())) {
			try {
				// 获取优惠明细
				DctBookDO whereDctBookDO = new DctBookDO();
				whereDctBookDO.setPlatDate(bookDO.getPlatDate());
				whereDctBookDO.setPlatSeq(bookDO.getPlatSeq());
				List<DctBookDO> dctBookDOList = DctBookDao.getInstance().listDctBookDO(whereDctBookDO);

				// 请求营销平台
				DctRevsReqDTO dctRevsReqDTO = new DctRevsReqDTO();
				dctRevsReqDTO.setChnlNo(bookDO.getChnlNo());
				dctRevsReqDTO.setCustNo(bookDO.getCustNo());
				dctRevsReqDTO.setPhoneNo(bookDO.getCtctPhoneNo());
				dctRevsReqDTO.setCard(bookDO.getPayAcct());
				dctRevsReqDTO.setBusiNo(bookDO.getBusiNo());
				dctRevsReqDTO.setTotAmt(bookDO.getTotAmt());
				dctRevsReqDTO.setPrctlAmt(bookDO.getPrctlAmt());
				dctRevsReqDTO.setDctAmt(bookDO.getDctAmt());
				dctRevsReqDTO.setOrdNo(dctBookDOList.get(0).getOrdNo());
				dctRevsReqDTO.setPayMeth("");
				dctRevsReqDTO.setUserName(bookDO.getPayAcctName());
				List<DctRevsReqDctListDTO> dctRevsReqDctListDTOList = new ArrayList<DctRevsReqDctListDTO>();
				if (dctBookDOList != null) {
					for (int k = 0; k < dctBookDOList.size(); k++) {
						DctRevsReqDctListDTO dctRevsReqDctListDTO = new DctRevsReqDctListDTO();
						dctRevsReqDctListDTO.setDctId(dctBookDOList.get(k).getDctId());
						dctRevsReqDctListDTO.setDctName(dctBookDOList.get(k).getDctName());
						dctRevsReqDctListDTO.setDctTp(dctBookDOList.get(k).getDctTp());
						dctRevsReqDctListDTO.setDctSubTp(dctBookDOList.get(k).getDctSubTp());
						dctRevsReqDctListDTO.setDctQta(dctBookDOList.get(k).getDctQta());
						dctRevsReqDctListDTO.setDctAmt(dctBookDOList.get(k).getDctAmt());
						dctRevsReqDctListDTOList.add(dctRevsReqDctListDTO);
					}
				}
				dctRevsReqDTO.setDctRevsReqDctListDTOList(dctRevsReqDctListDTOList);

				DctService.getInstance().callDctRevs(dctRevsReqDTO, PubUtil.getPlatDate(), LppsUtils.getLfBankSeq());
				bookDO.setDctStat(BookDOConst.DCT_STAT_REVS);
				// 更新优惠明细表对应状态
				DctBookDao.getInstance().updateDctStat(bookDO.getPlatDate(), bookDO.getPlatSeq(), bookDO.getDctStat());
			} catch (BaseException e) {
				// 优惠冲正是最后一步，如果冲正异常，返回固定的报错信息。核心冲正成功，优惠冲正异常。
				bookDO.setRetCode("81001001");
				bookDO.setRetMsg(e.getErrorDesc());
				// 优惠营销平台是最后一步，设置交易状态为失败.
				bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
				throw PubUtil.getBaseException("81001001", e.getErrorDesc());
			}
		}
		TrcLog.info(logFile, "优惠冲正服务调用成功结束");
	}

}
