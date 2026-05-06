package com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookAuxDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookAuxDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemConfDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.book.service.BookBusiElemConfService;
import com.adtec.starring_abf.busi.gpm.pub.book.service.SvcJrnlService;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdChkNoteReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdChkReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdChkResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdPayResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdPayRevsReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdPayRevsResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdWriteBackReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto.OcpGpmTrdWriteBackResDTO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiPayDO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryTrdStatReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryTrdStatResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : OcpService_1_00_001<br>
 * 功能说明: 调用第三方服务实现类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: 开发时间: 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 
 */

public class OcpService {

	// 单例模式
	private static OcpService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected OcpService() {
	}

	public static synchronized OcpService getInstance() {
		if (inst == null) {
			inst = new OcpService();
		}
		return inst;
	}

	/**
	 * 调用第三方欠费信息查询服务(不记流水，不参与对账)
	 * @throws Exception 
	 */
	public void callOcpGpmTrdLoanQry() throws Exception {

		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "第三方欠费信息查询交易开始");

		GpmUtil.setThirdReqHead();
		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		// 调用服务中数据对象与柜面请求一致，不需要操作
		TrcLog.info(logFile, "第三方欠费信息查询交易开始");

		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdLoanQry");
	}

	/**
	 * 调用第三方预付款信息查询服务(不记流水，不参与对账)
	 * @throws Exception 
	 */
	public void callOcpGpmTrdYfkPayQry() throws Exception {

		GpmUtil.setThirdReqHead();
		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		// 调用服务中数据对象与柜面请求一致，不需要操作
		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdYfkPayQry");
	}

	/**
	 * 调用第三方订单信息查询服务
	 * @throws Exception 
	 */
	public void callOcpGpmTrdQryTranStat(GpmQryTrdStatReqDTO gpmQryTrdStatReq,
			GpmQryTrdStatResDTO gpmQryTrdStatRes) throws Exception {

		BookDao bookDao = BookDao.getInstance();
		BookDO bookDO = new BookDO();

		bookDO.setPlatSeq(gpmQryTrdStatReq.getOrigTranSeq());
		bookDO.setPlatDate(gpmQryTrdStatReq.getOrigTranDate());

		BookDO bookReqSeqDO = bookDao.getBookReqSeqDO(bookDO);

		if (bookReqSeqDO == null) {
			throw new BaseException("80004017", "原交易不存在");
		}

		if (StringTool.isNullOrEmpty(bookReqSeqDO.getReqOrdNo())) {
			throw new BaseException("80004017", "原交易订单号为空");
		}

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		CompSDO callReq = (CompSDO) req.getValue("OCPGPMQRYTRDSTAT_REQ");

		GpmUtil.setThirdReqHead();
		// 报文体赋值
		callReq.setValue("REQ_ORD_NO", bookReqSeqDO.getReqOrdNo());// 请求订单号
		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		// 调用服务中数据对象与柜面请求一致，不需要操作
		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmQryTrdStat");
	}

	/**
	 * 调用客户信息查询服务(不记流水，不参与对账)
	 * @throws Exception 
	 */
	public void callOcpGpmTrdCustInFo() throws Exception {

		GpmUtil.setThirdReqHead();
		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		// 调用服务中数据对象与柜面请求一致，不需要操作

		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdCustInFo");
	}

	/**
	 * 调用第三方记账服务
	 * @throws Exception 
	 */
	public void doOcpGpmTrdPay(BookDO bookDO) throws Exception {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "调用第三方记账服务开始");

		SvcJrnlService svcJrnlSvc = SvcJrnlService.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		SvcJrnlDO svcJrnlDO = svcJrnlSvc.insertSvcJrnl(bookDO, SvcJrnlDO.SVC_FLAG_THIRD);

		/*第三方流水号赋值到book表的oth_seq字段 xiaofang 20190311*/
		bookDO.setOthSeq(svcJrnlDO.getReqSeq());
		
		// 与主机通信前提交事务
		DBUtil.commit();

		// 调用第三方记账服务
		// 给第三方DTO赋值
		OcpGpmTrdPayReqDTO ocpGpmTrdPayReqDTO = new OcpGpmTrdPayReqDTO();
		OcpGpmTrdPayResDTO ocpGpmTrdPayResDTO = new OcpGpmTrdPayResDTO();
		ocpGpmTrdPayReqDTO.setPayNo(bookDO.getPayNo());
		ocpGpmTrdPayReqDTO.setPayTp(bookDO.getPayTp());
		ocpGpmTrdPayReqDTO.setMonth(bookDO.getOweMonth());
		ocpGpmTrdPayReqDTO.setAcct(bookDO.getTfOutAcct());
		ocpGpmTrdPayReqDTO.setAcctName(bookDO.getTfOutAcctName());
		ocpGpmTrdPayReqDTO.setAmt(bookDO.getAmt());
		ocpGpmTrdPayReqDTO.setLateFeeAmt(bookDO.getLateFeeAmt());
		ocpGpmTrdPayReqDTO.setTotAmt(bookDO.getTotAmt());
		ocpGpmTrdPayReqDTO.setCurr(bookDO.getCurr());
		ocpGpmTrdPayReqDTO.setReqOrdNo(bookDO.getReqOrdNo());
		ocpGpmTrdPayReqDTO.setBillNo(bookDO.getBillNo());
		ocpGpmTrdPayReqDTO.setBusiTp(bookDO.getBusiTp());
		ocpGpmTrdPayReqDTO.setExecEntrNo(bookDO.getExecEntrNo());
		ocpGpmTrdPayReqDTO.setMsgClob(this.msgClobMerge());
		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		try {
			callOcpGpmTrdPay(ocpGpmTrdPayReqDTO, ocpGpmTrdPayResDTO);
		} catch (Exception ex) {
			String errCode = CommUtil.trim((String) ElemUtil.get("__PLAT_FLOW[0].__ERR_CODE[0]"));
			String errMsg = CommUtil.trim((String) ElemUtil.get("__PLAT_FLOW[0].__ERR_MSG[0]"));
			TrcLog.info(logFile, "调用第三方记账服务OcpGpmTrdPay失败");
			// 调用第三方服务明确失败才为交易终止，其他情况交易不终止

			// 根据错误码判断 29999998-超时 失败抛出错误码29999999
			if (errCode.equals("29999998")) {
				svcJrnlDO.setRetCode(errCode);
				svcJrnlDO.setRetMsg(errMsg);
				svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_OVERTIME); // 超时
				bookDO.setStat(BookDO.TRAN_STAT_OVERTIME); // 超时
				bookDO.setOthStat(BookDO.TRAN_STAT_OVERTIME);
				bookDO.setRetCode(errCode);
				bookDO.setRetMsg(errMsg);
			} else {

				String txStat = SysHeadResUtil.getTranStat();
				if (txStat.trim().equals("T")) {
					svcJrnlDO.setRetCode(errCode);
					svcJrnlDO.setRetMsg(errMsg);
					svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_OVERTIME); // 失败
					bookDO.setOthStat(BookDO.TRAN_STAT_OVERTIME);
					bookDO.setStat(BookDO.TRAN_STAT_OVERTIME); // 失败
					bookDO.setRetCode(errCode);
					bookDO.setRetMsg(errMsg);
				} else {
					svcJrnlDO.setRetCode(errCode);
					svcJrnlDO.setRetMsg(errMsg);
					svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_FAIL); // 失败
					bookDO.setOthStat(BookDO.TRAN_STAT_FAIL);
					bookDO.setStat(BookDO.TRAN_STAT_FAIL); // 失败
					bookDO.setRetCode(errCode);
					bookDO.setRetMsg(errMsg);
				}

			}

			// 更新操作流水表
			TrcLog.info(logFile, "catch更新流水表");
			svcJrnlDao.updateSvcJrnl(svcJrnlDO);
			DBUtil.commit();
			throw ex;
		}

		// 获取响应CLOB动态字段中的PUB部分装载进map

		BookBusiElemConfService bookBusiconfService = BookBusiElemConfService.getInstance();
		bookBusiconfService.bookBusiElemConfDeal(ocpGpmTrdPayResDTO.getMsgClob(),
				BookBusiElemConfDO.RES_FLAG_S);

		// 更新服务流水
		svcJrnlDO.setRetCode(SvcJrnlDO.RET_CODE_SUCC);
		svcJrnlDO.setRetMsg(SvcJrnlDO.RET_MSG_SUCC);
		svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_SUCC);
		if (StringTool.isNullOrEmpty(ocpGpmTrdPayResDTO.getRespDate())){
			svcJrnlDO.setRespDate(bookDO.getRespDate());
		}else{
			svcJrnlDO.setRespDate(ocpGpmTrdPayResDTO.getRespDate()); // 响应日期
		}	
		svcJrnlDO.setRespSeq(ocpGpmTrdPayResDTO.getRespSeq()); // 响应流水

		svcJrnlDao.updateSvcJrnl(svcJrnlDO);
		DBUtil.commit();
		bookDO.setRetCode(SvcJrnlDO.RET_CODE_SUCC);
		bookDO.setRetMsg(SvcJrnlDO.RET_MSG_SUCC);
		if(!BookDO.TRAN_STAT_ASYN_NOTE.equals(bookDO.getStat())){
			bookDO.setStat(BookDO.TRAN_STAT_SUCC);
		}
		bookDO.setOthDate(svcJrnlDO.getRespDate());
//		bookDO.setOthSeq(ocpGpmTrdPayResDTO.getRespSeq());
		bookDO.setOthStat(BookDO.TRAN_STAT_SUCC);
		TrcLog.info(logFile, "调用第三方记账服务结束");
	}

	/**
	 * call外联转账服务
	 */
	private void callOcpGpmTrdPay(OcpGpmTrdPayReqDTO ocpGpmTrdPayReqDTO,OcpGpmTrdPayResDTO ocpGpmTrdPayResDTO) {
		ocpGpmTrdPayReqDTO.toDataPool();
		try {
			// 是否需要自动冲正
			if (ParaBusiPayDO.isBankAutoRevs()) {
				PubUtil.dtaCall("GPM_OUTPUT", "TOcpGpmTrdPay");
			} else {
				PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdPay");
			}
		} catch (Exception ex) {
			throw ex;
		}
	}

	/**
	 * 调用第三方冲正服务
	 * @throws Exception 
	 */
	public void doOcpGpmTrdPayRevs(BookDO bookDO) throws Exception {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "调用第三方冲正服务开始");

		// 获取流水
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		SvcJrnlDO svcJrnlDO = svcJrnlDao.getSvcJrnlByPlatDO(bookDO.getPlatDate(), bookDO.getPlatSeq(),
				bookDO.getReqSys());

		String txStat = svcJrnlDO.getTranStat();

		// 已冲正
		if (SvcJrnlDO.TRAN_STAT_REVERSE.equals(txStat)) {
			return;
		}

		// call第三方冲正服务
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		OcpGpmTrdPayRevsReqDTO gpmTrdPayRevsReqDTO = new OcpGpmTrdPayRevsReqDTO();
		OcpGpmTrdPayRevsResDTO gpmTrdPayRevsResDTO = new OcpGpmTrdPayRevsResDTO();

		gpmTrdPayRevsReqDTO.setBusiTp(bookDO.getBusiTp());
		gpmTrdPayRevsReqDTO.setAcct(svcJrnlDO.getTfOutAcct());
		gpmTrdPayRevsReqDTO.setOrdNo(svcJrnlDO.getReqOrdNo());
		gpmTrdPayRevsReqDTO.setOrigReqDate(svcJrnlDO.getReqDate());
		gpmTrdPayRevsReqDTO.setOrigReqSeq(svcJrnlDO.getReqSeq());
		gpmTrdPayRevsReqDTO.setOrigRespDate(svcJrnlDO.getRespDate());
		gpmTrdPayRevsReqDTO.setOrigRespSeq(svcJrnlDO.getRespSeq());
		gpmTrdPayRevsReqDTO.setPayNo(bookDO.getPayNo());
		gpmTrdPayRevsReqDTO.setTotAmt(svcJrnlDO.getAmt());
		gpmTrdPayRevsReqDTO.setSumDesc((String) req.getValue("SUM_DESC"));
		// 将信息装载请求外联MSG_CLOB
//		BookBusiElemDao_1_00_001 bookBusiElemDao = BookBusiElemDao_1_00_001.getInstance();
//		BookBusiElemDO_1_00_001 bookBusiElemDO = new BookBusiElemDO_1_00_001();
//		bookBusiElemDO.setPlatDate(bookDO.getPlatDate());
//		bookBusiElemDO.setPlatSeq(bookDO.getPlatSeq());
//		String sqlName = bookBusiElemDao.listBookBusiElemDO(bookBusiElemDO);
//		String strPub = "";
//		if (sqlName != null) {
//			Map<String, Object> mapPub = new HashMap<String, Object>();
//			ObjectMapper mapper = new ObjectMapper();
//			int i = 0;
//			while (JDBCTool.next(sqlName)) {
//				BookBusiElemDO_1_00_001 bookBusiElemNewDO = new BookBusiElemDO_1_00_001(i);
//				i++;
//				// 将内容写入clob中
//				// PUB部分
//				mapPub.put(bookBusiElemNewDO.getElemKey(), (String) bookBusiElemNewDO.getElemKv());
//				try {
//					strPub = mapper.writeValueAsString(mapPub);
//				} catch (JsonProcessingException e) {
//					e.printStackTrace();
//				}
//			}
//
//			strPub = CommUtil.encodeBase64(GpmUtil.toJsonPubDeal(strPub, "1").getBytes());
//		}
		String strPub = "";
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();
		BookAuxDO bookAuxDO = bookAuxDao.getBookAuxDO(bookDO.getPlatDate(), bookDO.getPlatSeq());
		if(!StringTool.isNullOrEmpty(bookAuxDO.getDataClob())){
			strPub = CommUtil.encodeBase64(bookAuxDO.getDataClob().getBytes());
		}
		gpmTrdPayRevsReqDTO.setMsgClob(strPub);
		callOcpGpmTrdPayRevs(gpmTrdPayRevsReqDTO, gpmTrdPayRevsResDTO);

		// 更新服务流水表为已冲正
		svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_REVERSE);
		bookDO.setOthStat(SvcJrnlDO.TRAN_STAT_REVERSE);
		svcJrnlDao.updateSvcJrnl(svcJrnlDO);
		DBUtil.commit();

		TrcLog.info(logFile, "调用第三方冲正服务结束");
	}

	/**
	 * call第三方冲正服务
	 * @throws Exception 
	 */
	public void callOcpGpmTrdPayRevs(OcpGpmTrdPayRevsReqDTO gpmTrdPayRevsReqDTO,
			OcpGpmTrdPayRevsResDTO gpmTrdPayRevsResDTO) throws Exception {

		String logFile = PubUtil.getLogFile();

		// 报文头赋值
		GpmUtil.setThirdReqHead();

		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");

		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		TrcLog.info(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");

		CompSDO mbcReq = (CompSDO) ElemUtil.getRootSDO("STARRING_REQ");
		CompSDO appHead = (CompSDO) mbcReq.getValue("APP_HEAD");
		appHead.setValue("ORIG_TRAN_SEQ", gpmTrdPayRevsReqDTO.getOrigReqSeq(), 0);
		appHead.setValue("ORIG_TRAN_DATE", gpmTrdPayRevsReqDTO.getOrigReqDate(), 0);

		gpmTrdPayRevsReqDTO.toDataPool();
		// 冲正超时、失败等情况，均当失败处理
		try {
			PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdPayRevs");
		} catch (BaseException ex) {
			throw ex;
		}
	}

	/**
	 * 异步结果通知
	 * 
	 * @throws Exception
	 */
	public void doOcpGpmTrdWriteBack(BookDO bookDO) throws Exception {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "调用第三方异步通知服务开始");

		// 获取流水
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		SvcJrnlDO svcJrnlDO = svcJrnlDao.getSvcJrnlDO(bookDO.getRcvSndFlg(), bookDO.getReqSys(),
				bookDO.getReqDate(), bookDO.getReqSeq());

		// call第三方异步通知服务
		OcpGpmTrdWriteBackReqDTO OcpGpmTrdWriteBackReqDTO = new OcpGpmTrdWriteBackReqDTO();
		OcpGpmTrdWriteBackResDTO OcpGpmTrdWriteBackResDTO = new OcpGpmTrdWriteBackResDTO();

		String strPub = "";
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();
		BookAuxDO bookAuxDO = bookAuxDao.getBookAuxDO(bookDO.getPlatDate(), bookDO.getPlatSeq());
		if(!StringTool.isNullOrEmpty(bookAuxDO.getDataClob())){
			strPub = CommUtil.encodeBase64(bookAuxDO.getDataClob().getBytes());
		}
		OcpGpmTrdWriteBackReqDTO.setMsgClob(strPub);
		OcpGpmTrdWriteBackReqDTO.setOrigPlatDate(bookDO.getReqDate());
		OcpGpmTrdWriteBackReqDTO.setOrigPlatDate(bookDO.getReqSeq());
		OcpGpmTrdWriteBackReqDTO.setPayNo(bookDO.getPayNo());
		OcpGpmTrdWriteBackReqDTO.setStat(bookDO.getStat());

		callOcpGpmTrdWriteBack(OcpGpmTrdWriteBackReqDTO, OcpGpmTrdWriteBackResDTO);

		// 更新服务流水表为反馈成功
		bookDO.setStat(SvcJrnlDO.TRAN_STAT_SUCC);
		svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_SUCC);
		svcJrnlDao.updateSvcJrnl(svcJrnlDO);
		DBUtil.commit();

		TrcLog.info(logFile, "调用第三方异步通知服务结束");
	}

	/**
	 * 调外联异步通知交易
	 * 
	 * @param OcpGpmTrdWriteBackReqDTO
	 * @param OcpGpmTrdWriteBackResDTO
	 * @throws Exception 
	 */
	private void callOcpGpmTrdWriteBack(OcpGpmTrdWriteBackReqDTO OcpGpmTrdWriteBackReqDTO,
			OcpGpmTrdWriteBackResDTO OcpGpmTrdWriteBackResDTO) throws Exception {

		GpmUtil.setThirdReqHead();
		OcpGpmTrdWriteBackReqDTO.toDataPool();
		// 清理返回状态
		CompSDO mbcRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) mbcRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);

		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdWriteBack");
	}


	/**
	 * 调用外联对账请求服务
	 * 
	 * @param ocpGpmTrdChkReqDTO
	 * @param ocpGpmTrdChkResDTO
	 * @throws Exception 
	 */
	public void callOcpGpmTrdChk(OcpGpmTrdChkReqDTO ocpGpmTrdChkReqDTO,
			OcpGpmTrdChkResDTO ocpGpmTrdChkResDTO) throws Exception {

		// 取输入输出数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		CompSDO ocpReq = (CompSDO) req.getValue("OCPGPMTRDCHK_REQ");
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO ocpRes = (CompSDO) res.getValue("OCPGPMTRDCHK_RES");

		// 报文头赋值
		GpmUtil.setThirdReqHead();

		// 报文体赋值
		ocpReq.setValue("CHK_DATE", ocpGpmTrdChkReqDTO.getChkDate()); // 对账日期
		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdChk");

		// 返回报文体赋值
		ocpGpmTrdChkResDTO.setOthChkFileName((String) ocpRes.getValue("OTH_CHK_FILE_NAME"));
	}

	/**
	 * 调用外联对账通知服务
	 * 
	 * @param ocpGpmTrdChkNoteReqDTO
	 * @throws Exception 
	 */
	public void callOcpGpmTrdChkNote(OcpGpmTrdChkNoteReqDTO ocpGpmTrdChkNoteReqDTO) throws Exception {

		// 取输入输出数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		CompSDO ocpReq = (CompSDO) req.getValue("OCPGPMTRDCHKNOTE_REQ");

		// 报文头赋值
		GpmUtil.setThirdReqHead();

		// 报文体赋值
		ocpReq.setValue("CHK_DATE", ocpGpmTrdChkNoteReqDTO.getChkDate()); // 对账日期
		ocpReq.setValue("TOT_NUM", ocpGpmTrdChkNoteReqDTO.getTotNum()); // 总笔数
		ocpReq.setValue("TOT_AMT", ocpGpmTrdChkNoteReqDTO.getTotAmt()); // 总金额
		ocpReq.setValue("LOCAL_CHK_FILE_NAME", ocpGpmTrdChkNoteReqDTO.getLocalChkFileName()); // 本地对账文件名

		PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdChkNote");
	}

	/**
	 * 拼接一借一贷记账返回CLOB和内联请求CLOB
	 * 
	 * @return
	 */
	public String msgClobMerge() {

		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		String hostClob = "";
		String othClob = "";
		if (GpmUtil.isKeyExist(res, "FACTTRANACCTSINGLE_RES")) {
			CompSDO bodyRes = (CompSDO) res.getValue("FACTTRANACCTSINGLE_RES");
			hostClob = (String) bodyRes.getValue("MSG_CLOB");
		}
		othClob = (String) req.getValue("MSG_CLOB");
		String msgClob = hostClob + "!@#" + othClob;

		return msgClob;
	}
}
