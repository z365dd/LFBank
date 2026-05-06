package com.adtec.starring_abf.busi.mlpp.pub.chk.service;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkErrDealReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkErrDealResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.dao.ErrDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.qry.entity.ErrDtlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: ChkErrService.java<br>
 * 功能说明: 差错服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2022年3月10日上午9:39:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2022年3月10日 yangjqa 创建<br>
 */
public class ChkErrDealService {
	// 单例模式
	private static ChkErrDealService inst = null;

	public static final String PROC_TP_NO_PROC = "1"; // 手工处理
	public static final String PROC_TP_REVS = "2"; // 冲正
	public static final String PROC_TP_REDO = "3"; // 补账

	public static final String ERR_PROC_TP_NO_PROC = "4"; // 手工处理
	public static final String STAT_INIT = "00"; // 未处理
	public static final String STAT_SUCC = "01"; // 处理成功
	public static final String STAT_FAIL = "02"; // 处理失败
	public static final String STAT_TIME_OUT = "03"; // 处理异常

	// 构造方法访问权限为protected, 允许从这个类继承
	protected ChkErrDealService() {
	}

	public static synchronized ChkErrDealService getInstance() {
		if (inst == null) {
			inst = new ChkErrDealService();
		}
		return inst;
	}

	/**
	 * 对账差错处理流程
	 * 
	 * @param gpmChkDealErrReqLISTDTO 单笔差错
	 * @param chkParticipator         差错处理参与方：02-三方对账 01-两方对账
	 * 
	 */
	public MLppChkErrDealResDTO dealErrFlow(MLppChkErrDealReqDTO reqDTO) throws Exception {
		String logFile = PubUtil.getLogFile();
		MLppChkErrDealResDTO resDTO = new MLppChkErrDealResDTO();

		// 获取原差错流水信息.
		ErrDtlDao instance = ErrDtlDao.getInstance();
		ErrDtlDO errDtlDO = instance.getErrDtlDO(reqDTO.getClrDate(), reqDTO.getOrigPlatDate(),
				reqDTO.getOrigPlatSeq());
		if (errDtlDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原差错信息不存在");
		}

		// 已线下手工处理，直接改状态。
		if (PROC_TP_NO_PROC.equals(reqDTO.getProcTp())) {
			CLog.info(logFile, "%s", () -> "上送差错类型为手工处理，准备进行检查");
			// 根据数据库差错类型再次判断是否允许此种操作。
			if (ERR_PROC_TP_NO_PROC.equals(errDtlDO.getErrProcTp())) {
				errDtlDO.setStat(STAT_SUCC);
				errDtlDO.setBrch(AppHeadUtil.getBrch());
				errDtlDO.setTlrNo(AppHeadUtil.getTlrNo());
				errDtlDO.setRetCode(CommUtil.SUCCESS_CODE);
				errDtlDO.setRetMsg("已人工处理");
				instance.updateErrDtl(errDtlDO);
			} else {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "差错类型与本次操作类型不符");
			}
		} else {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "暂未支持");
		}

		return resDTO;
	}

	/**
	 * 两方对账的差错处理
	 * 
	 * @param chkErrBookDO
	 */
//	private void dealOneErrTwo(MLppChkDealErrReqLISTDTO chkDealErrReqLISTDTO) throws Exception {
//		String logFile = PubUtil.getLogFile();
//
//		String errProcTp = chkDealErrReqLISTDTO.getErrProcTp();
//		if ("4".equals(errProcTp) || "9".equals(errProcTp)) {
//			return;
//		}
//		// 差错处理返回的是平台日期平台流水 此为核心流水
//		// 获取服务流水
//		BookDO whereBookDO = new BookDO();
//		whereBookDO.setPlatDate(chkDealErrReqLISTDTO.getPlatDate());
//		whereBookDO.setPlatSeq(chkDealErrReqLISTDTO.getPlatSeq());
//		BookDO bookDO = BookDao.getInstance().getBookDO(whereBookDO);
//		if (bookDO == null) {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "记录不存在");
//		}
//
//		CLog.info(logFile, "errProcTp[%s]", () -> errProcTp);
//		// "1"-改模型状态为成功"2"-补核心账"3"-冲核心账"4"-人工处理"5"-改模型状态为失败 "9"-不处理
//		if ("1".equals(errProcTp)) {
//			throw new BaseException(CommUtil.ERROR_CHECK, "暂不支持改模型状态为成功");
//		} else if ("2".equals(errProcTp)) {
//			throw new BaseException(CommUtil.ERROR_CHECK, "暂不支持补核心账务");
//		} else if ("3".equals(errProcTp)) {// 冲核心
//			FActTranAcctRvsReqDTO reqDTO = new FActTranAcctRvsReqDTO();
//			reqDTO.setSumDesc("自动差错处理冲正账务");
//			try {
//				HostService.getInstance().callFActTranAcctRvs(reqDTO, bookDO.getReqHostDate(), bookDO.getReqHostSeq());
//				bookDO.setHostStat(BookDOConst.HOST_STAT_REVS);
//			} catch (BaseException e) {
//				bookDO.setRetCode(e.getErrorCode());
//				bookDO.setRetMsg(e.getErrorDesc());
//				throw e;
//			}
//
//			// 获取优惠明细
//			DctBookDO whereDctBookDO = new DctBookDO();
//			whereDctBookDO.setPlatDate(bookDO.getPlatDate());
//			whereDctBookDO.setPlatSeq(bookDO.getPlatSeq());
//			List<DctBookDO> dctBookDOList = DctBookDao.getInstance().listDctBookDO(whereDctBookDO);
//
//			// 请求核心
//			DctRevsReqDTO dctRevsReqDTO = new DctRevsReqDTO();
//			dctRevsReqDTO.setChnlNo(bookDO.getChnlNo());
//			dctRevsReqDTO.setCustNo(bookDO.getCustNo());
//			dctRevsReqDTO.setPhoneNo(bookDO.getCtctPhoneNo());
//			dctRevsReqDTO.setCard(bookDO.getPayAcct());
//			dctRevsReqDTO.setBusiNo(bookDO.getBusiNo());
//			dctRevsReqDTO.setTotAmt(bookDO.getTotAmt());
//			dctRevsReqDTO.setPrctlAmt(bookDO.getPrctlAmt());
//			dctRevsReqDTO.setDctAmt(bookDO.getDctAmt());
//			dctRevsReqDTO.setOrdNo(bookDO.getPlatSeq());
//			dctRevsReqDTO.setPayMeth("");
//			List<DctRevsReqDctListDTO> dctRevsReqDctListDTOList = new ArrayList<DctRevsReqDctListDTO>();
//			if (dctBookDOList != null) {
//				for (int k = 0; k < dctBookDOList.size(); k++) {
//					DctRevsReqDctListDTO dctRevsReqDctListDTO = new DctRevsReqDctListDTO();
//					dctRevsReqDctListDTO.setDctId(dctBookDOList.get(k).getDctId());
//					dctRevsReqDctListDTO.setDctName(dctBookDOList.get(k).getDctName());
//					dctRevsReqDctListDTO.setDctTp(dctBookDOList.get(k).getDctTp());
//					dctRevsReqDctListDTO.setDctSubTp(dctBookDOList.get(k).getDctSubTp());
//					dctRevsReqDctListDTO.setDctQta(dctBookDOList.get(k).getDctQta());
//					dctRevsReqDctListDTO.setDctAmt(dctBookDOList.get(k).getDctAmt());
//					dctRevsReqDctListDTOList.add(dctRevsReqDctListDTO);
//				}
//			}
//			dctRevsReqDTO.setDctRevsReqDctListDTOList(dctRevsReqDctListDTOList);
//
//			try {
//				DctService.getInstance().callDctRevs(dctRevsReqDTO, PubUtil.getPlatDate(),
//						(String) PubUtil.getLocalMap().get("PLAT_SEQ"));
//				bookDO.setDctStat(BookDOConst.DCT_STAT_REVS);
//			} catch (BaseException e) {
//				bookDO.setRetCode(e.getErrorCode());
//				bookDO.setRetMsg(e.getErrorDesc());
//				throw e;
//			}
//			bookDO.setTranStat(BookDOConst.TRAN_STAT_REVS);
//			bookDO.setRevsDesc("自动冲正账务");
//			BookDao.getInstance().updateBook(bookDO, whereBookDO);
//			DBUtil.commit();
//		} else if ("5".equals(errProcTp)) {
//			BookDO uptBookDO = new BookDO();
//			uptBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
//			BookDao.getInstance().updateBook(uptBookDO, whereBookDO);
//
//			DBUtil.commit();
//
//		} else {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "暂不支持该差错类型");
//		}
//	}

}
