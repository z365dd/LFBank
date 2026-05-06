package com.adtec.starring_abf.busi.mlpp.pub.exp.service;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdQryRstReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdQryRstResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.exp.entity.ExpBookDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.dct.service.DctService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.DctBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.DctBookDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;

public class MLppTranExpProcService {
	// 单例模式
	private static MLppTranExpProcService inst = null;

	private MLppTranExpProcService() {
	}

	public static synchronized MLppTranExpProcService getInstance() {
		if (inst == null) {
			inst = new MLppTranExpProcService();
		}
		return inst;
	}

	/**
	 * 联机异常处理逻辑
	 * 
	 * @param expBookDO
	 */
	public void tranExpProcDeal(ExpBookDO expBookDO) {
		String logFile = PubUtil.getLogFile();
		BookDO bookDO = BookDao.getInstance().getBookDOByPlatIdx(expBookDO.getPlatDate(), expBookDO.getPlatSeq());
		if (bookDO == null) {
			return;
		}

		try {
			/**
			 * 如果是往账三方超时
			 */
			if (expBookDO.getOthStat().equals(BookDOConst.OTH_STAT_TIMEOUT)
					&& BookDOConst.SR_FLAG_SEND.equals(expBookDO.getRecvSndFlg())) {
				TrcLog.info(logFile, "准备调用三方进行查询");
				String busiTp = ParaBusiBaseDO.getRelatSys(expBookDO.getBusiNo());
				if(busiTp.equals(BookDOConst.BUSI_YKT)){
					return;
				}
				// 调用三方查询
				tranExpQryOcpStat(expBookDO, bookDO);
			}

			// 经查询三方状态为成功或者超时的话直接退出.此处不会出现。
			if (BookDOConst.TRAN_STAT_SUCC.equals(bookDO.getTranStat())
					|| BookDOConst.OTH_STAT_TIMEOUT.equals(bookDO.getOthStat())) {
				return;
			}

			// 三方状态为失败或者初始, 交易状态非成功的记录需要冲正.因为请求清泉自来水超时的缴费交易交易状态设置的是成功。日终推对账文件，三方少的话三方自行补账。
			if ((BookDOConst.OTH_STAT_FAIL.equals(expBookDO.getOthStat())
					|| (BookDOConst.OTH_STAT_INIT.equals(expBookDO.getOthStat())))) {
				// 核心冲
				TrcLog.info(logFile, "准备调用核心冲正");
				// 核心冲正异常直接抛错。
				doFactTranAcctRvs(bookDO, expBookDO);
			}

			if (BookDOConst.DCT_FLG_Y.equals(expBookDO.getDctFlg())
					&& (BookDOConst.DCT_STAT_TIMEOUT.equals(expBookDO.getDctStat())
							|| BookDOConst.DCT_STAT_SUCC.equals(expBookDO.getDctStat()))) {
				try {
					// 营销平台冲正
					TrcLog.info(logFile, "准备调用营销冲正");
					doDctRevs(bookDO, expBookDO);
				} catch (Exception e) {
					bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
					throw e;
				}
			}
			bookDO.setTranStat(BookDOConst.HOST_STAT_REVS);
			expBookDO.setTranStat(BookDOConst.HOST_STAT_REVS);
			expBookDO.setRetMsg("异常处理完毕");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		} finally {
			// 统一在此更新数据库原交易状态
			BookDO whereBookDO = new BookDO();
			whereBookDO.setPlatDate(bookDO.getPlatDate());
			whereBookDO.setPlatSeq(bookDO.getPlatSeq());
			BookDao.getInstance().updateBook(bookDO, whereBookDO);
			// 异常表统一在外层进行更新了。
//			ExpBookDao.getInstance().updateExpBook(expBookDO);
		}
	}

	/**
	 * 核心冲正
	 * 
	 * @param bookDO
	 */
	private void doFactTranAcctRvs(BookDO bookDO, ExpBookDO expBookDO) {
		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "行内冲正服务调用开始...");
		// 冲正处理
		if (!BookDOConst.HOST_STAT_REVS.equals(bookDO.getHostStat())
				&& !BookDOConst.HOST_STAT_FAIL.equals(bookDO.getHostStat())) {
			// 请求核心
			FActTranAcctRvsReqDTO fActTranAcctRvsReqDTO = new FActTranAcctRvsReqDTO();
			fActTranAcctRvsReqDTO.setSumDesc(bookDO.getRevsDesc());
			fActTranAcctRvsReqDTO.setPayTp(bookDO.getPayTp());
			fActTranAcctRvsReqDTO.setOrigTranDate(bookDO.getReqHostDate());
			fActTranAcctRvsReqDTO.setOrigTranSeq(bookDO.getReqHostSeq());
			fActTranAcctRvsReqDTO.setFlg("0");// 是否隔日冲正。0--允许1--不允许
			String revsDate = PubUtil.getPlatDate();
			String revsSeq = LppsUtils.getLfBankSeq();
			// 如果原交易是现金缴费，自动冲正的话需要特殊处理.机构号、柜员号、请求ip、终端号都要使用与原交易一致。
			if (BookDOConst.PAY_TYPE_CASH.equals(bookDO.getPayTp())) {
				AppHeadUtil.setBrch(bookDO.getBrch());
				AppHeadUtil.setTlrNo(bookDO.getTlrNo());
				AppHeadUtil.setTermNo(bookDO.getTermNo());
				SysHeadUtil.setReqIP(bookDO.getShortRmrk());
				SysHeadUtil.setChnlNo(bookDO.getChnlNo());
			} else {
//				AppHeadUtil.setTermNo("");
//				SysHeadUtil.setReqIP("");
				AppHeadUtil.setBrch(bookDO.getBrch());
				AppHeadUtil.setTlrNo(bookDO.getTlrNo());
				AppHeadUtil.setTermNo(bookDO.getTermNo());
				SysHeadUtil.setReqIP(bookDO.getShortRmrk());
				SysHeadUtil.setChnlNo(bookDO.getChnlNo());
			}
			try {
				HostService.getInstance().callFActTranAcctRvs(fActTranAcctRvsReqDTO, revsDate, revsSeq);
				bookDO.setHostStat(BookDOConst.HOST_STAT_REVS);
				expBookDO.setHostStat(BookDOConst.HOST_STAT_REVS);
			} catch (BaseException e) {
				expBookDO.setRetCode(e.getErrorCode());
				expBookDO.setRetMsg(e.getErrorDesc());
				throw e;
			}
		} else {
			return;
		}

		TrcLog.info(logFile, "行内冲正服务调用成功结束");
	}

	/**
	 * 营销平台冲正
	 * 
	 * @param bookDO
	 */
	private void doDctRevs(BookDO bookDO, ExpBookDO expBookDO) {
		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "优惠冲正服务调用开始...");

		// 获取优惠明细
		DctBookDO whereDctBookDO = new DctBookDO();
		whereDctBookDO.setPlatDate(bookDO.getPlatDate());
		whereDctBookDO.setPlatSeq(bookDO.getPlatSeq());
		List<DctBookDO> dctBookDOList = DctBookDao.getInstance().listDctBookDO(whereDctBookDO);

		// 请求核心
		DctRevsReqDTO dctRevsReqDTO = new DctRevsReqDTO();
		dctRevsReqDTO.setChnlNo(bookDO.getChnlNo());
		dctRevsReqDTO.setCustNo(bookDO.getCustNo());
		dctRevsReqDTO.setPhoneNo(bookDO.getCtctPhoneNo());
		dctRevsReqDTO.setCard(bookDO.getPayAcct());
		dctRevsReqDTO.setBusiNo(bookDO.getBusiNo());
		dctRevsReqDTO.setTotAmt(bookDO.getTotAmt());
		dctRevsReqDTO.setPrctlAmt(bookDO.getPrctlAmt());
		dctRevsReqDTO.setDctAmt(bookDO.getDctAmt());
		dctRevsReqDTO.setOrdNo(bookDO.getPlatDate() + bookDO.getPlatSeq());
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

		try {
			DctService.getInstance().callDctRevs(dctRevsReqDTO, PubUtil.getPlatDate(),
					(String) PubUtil.getLocalMap().get("PLAT_SEQ"));
			bookDO.setDctStat(BookDOConst.DCT_STAT_REVS);
			expBookDO.setDctStat(BookDOConst.DCT_STAT_REVS);
			// 更新优惠登记簿状态
			DctBookDao.getInstance().updateDctStat(bookDO.getPlatDate(), bookDO.getPlatSeq(),
					BookDOConst.DCT_STAT_REVS);
		} catch (BaseException e) {
			throw e;
		}

		TrcLog.info(logFile, "优惠冲正服务调用成功结束");
	}

	/**
	 * 查询三方交易状态
	 * 
	 * @param expBookDO
	 * @param bookDO
	 */
	public void tranExpQryOcpStat(ExpBookDO expBookDO, BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		OcpLppTrdQryRstReqDTO reqDTO = new OcpLppTrdQryRstReqDTO();
		reqDTO.setOrigReqDate(expBookDO.getOthDate());
		reqDTO.setOrigReqSeq(expBookDO.getOthSeq());
		try {
			LocalHeadUtil.setBusiNo(expBookDO.getBusiNo());
			OcpLppTrdQryRstResDTO resDTO = OcpService.getInstance().callOcpLppQryRst(reqDTO, DateTool.getNowDate(),
					SeqUtil.getChnlSeq(expBookDO.getBusiNo()));
			String stat = resDTO.getStat();
			TrcLog.info(logFile, "三方返回交易状态：" + stat);
			// 查询结果三方成功。
			if (CommUtil.TRAN_STAT_SUCC.equals(stat)) {
				expBookDO.setOthStat(BookDOConst.OTH_STAT_SUCC);
				bookDO.setOthStat(BookDOConst.OTH_STAT_SUCC);
				bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
				expBookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
				bookDO.setRetCode(CommUtil.SUCCESS_CODE);
				bookDO.setRetMsg("交易成功");
				return;
			} else if (CommUtil.TRAN_STAT_FAIL.equals(stat)) {
				expBookDO.setOthStat(BookDOConst.OTH_STAT_FAIL);
				bookDO.setOthStat(BookDOConst.OTH_STAT_FAIL);
				if ("QQWT".equals(PubUtil.getOthSysID(expBookDO.getBusiNo()))) {
//					try {
//						LocalHeadUtil.setBusiNo(expBookDO.getBusiNo());
//						// 重新补一下账
//						OcpLppTrdPayReqDTO ocpLppTrdPayReqDTO = new OcpLppTrdPayReqDTO();
//						ocpLppTrdPayReqDTO.setTranTp(bookDO.getTranTp());
//						ocpLppTrdPayReqDTO.setPayTp(bookDO.getPayTp());
//						ocpLppTrdPayReqDTO.setPayNo(bookDO.getPayNo());
//						ocpLppTrdPayReqDTO.setMonth(bookDO.getOweMonth());
//						ocpLppTrdPayReqDTO.setAcct(bookDO.getPayAcct());
//						ocpLppTrdPayReqDTO.setAcctName(bookDO.getPayAcctName());
//						ocpLppTrdPayReqDTO.setAmt(bookDO.getAmt());
//						ocpLppTrdPayReqDTO.setLateFeeAmt(bookDO.getLateFeeAmt());
//						ocpLppTrdPayReqDTO.setFeeAmt(bookDO.getFeeAmt());
//						ocpLppTrdPayReqDTO.setTotAmt(bookDO.getTotAmt());
//						ocpLppTrdPayReqDTO.setCurr(bookDO.getCurr());
//						ocpLppTrdPayReqDTO.setMsgClob(bookDO.getMsgClob());
//						OcpLppTrdPayResDTO othPayResDTO = OcpService.getInstance().callOcpLppTrdPay(ocpLppTrdPayReqDTO,
//								bookDO.getOthDate(), bookDO.getOthSeq());
//						expBookDO.setOthStat(BookDOConst.OTH_STAT_SUCC);
//						bookDO.setOthStat(BookDOConst.OTH_STAT_SUCC);
//						BookDO whereBookDO = new BookDO();
//						whereBookDO.setPlatDate(bookDO.getPlatDate());
//						whereBookDO.setPlatSeq(bookDO.getPlatSeq());
//						BookDao.getInstance().updateBook(bookDO, whereBookDO);
//						return;
//					} catch (BaseException bex) {
//						String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
//						if (CommUtil.ERROR_TIME_OUT.equals(bex.getErrorCode())
//								|| CommUtil.ERROR_TIME_OUT.equals(retCode)) {
//							bookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
//							bookDO.setOthStat(BookDOConst.OTH_STAT_TIMEOUT);
//						} else {
//							bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
//							bookDO.setOthStat(BookDOConst.OTH_STAT_FAIL);
//						}
//						bookDO.setRetCode(bex.getErrorCode());
//						bookDO.setRetMsg(bex.getErrorDesc());
//						expBookDO.setOthStat(bookDO.getOthStat());
//						expBookDO.setDctStat(bookDO.getTranStat());
//					}

					// 清泉自来水以行方数据为准，将三方状态更新为失败。后续日终推送银行流水，三方自行补账。
//					//统一在外层进行更新
//					BookDO whereBookDO = new BookDO();
//					whereBookDO.setPlatDate(bookDO.getPlatDate());
//					whereBookDO.setPlatSeq(bookDO.getPlatSeq());
//					BookDao.getInstance().updateBook(bookDO, whereBookDO);
//
//					ExpBookDao.getInstance().updateExpBook(expBookDO);
//					DBUtil.commit();
				} else {
					// 不支持补账的话需要冲正。待后续补充！！！！！！！！
				}

			} else {
				// 还是超时或者其他不处理.
				throw new BaseException(CommUtil.ERROR_NORMAL);
			}
		} catch (BaseException bex) {
			throw bex;
		}

	}

}
