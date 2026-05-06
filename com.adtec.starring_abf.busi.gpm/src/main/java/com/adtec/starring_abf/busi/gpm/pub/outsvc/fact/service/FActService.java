package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.service;


import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemConfDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.book.service.BookBusiElemConfService;
import com.adtec.starring_abf.busi.gpm.pub.book.service.SvcJrnlService;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactTranAcctRvsResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiPayDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiTechDO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankAcctReqDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadResUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class FActService {
	// 单例模式
	private static FActService inst = null;

	public static synchronized FActService getInstance() {
		if (inst == null) {
			inst = new FActService();
		}
		return inst;
	}

	/**
	 * call记账组件转账服务处理
	 * @throws Exception 
	 */
	public void doFactTranAcctSingle(BookDO bookDO) throws Exception {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "FActService_1_00_001.doFactTranAcctSingle()开始...");
		// 登记主机记账流水
		SvcJrnlService svcJrnlSvc = SvcJrnlService.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		SvcJrnlDO svcJrnlDO = svcJrnlSvc.insertSvcJrnl(bookDO, SvcJrnlDO.SVC_FLAG_HOST);

		// 与主机通信前提交事务
		DBUtil.commit();
		
		// 设置调用核心日期和调用核心流水
		bookDO.setReqHostDate(svcJrnlDO.getReqDate());
		bookDO.setReqHostSeq(svcJrnlDO.getReqSeq());
		AppHeadUtil.setReqDate(svcJrnlDO.getReqDate());
	    AppHeadUtil.setReqSeq(svcJrnlDO.getReqSeq());
		// 取输入数据对象
		CompSDO factPayReq = ElemUtil.getInSdo();
		TrcLog.info(logFile, "输入对象为:["+factPayReq.getElementName()+"]");

		// 调用记账服务
		// 对记账组件DTO赋值
		FactTranAcctSingleReqDTO factTranAcctSingleReqDTO = new FactTranAcctSingleReqDTO();
		FactTranAcctSingleResDTO factTranAcctSingleResDTO = new FactTranAcctSingleResDTO();
		if (BookDO.PAY_FLAG_RCV.equals(bookDO.getAgentPayeePayFlg())) {
			factTranAcctSingleReqDTO.setDeAcct(bookDO.getTfOutAcct());// 借方账号账户
			factTranAcctSingleReqDTO.setDeAcctName(bookDO.getTfOutAcctName());// 借方账户户名
			factTranAcctSingleReqDTO.setCrAcct(bookDO.getTfInAcct());// 贷方账号
			factTranAcctSingleReqDTO.setCrAcctName(bookDO.getTfInAcctName());// 贷方账号户名
			if(GpmUtil.isKeyExist(factPayReq, "ACCT_NAME")){
				factTranAcctSingleReqDTO.setDeAcctName((String)factPayReq.getValue("ACCT_NAME"));// 借方账户户名

			}
		} else if (BookDO.PAY_FLAG_REFUND.equals(bookDO.getAgentPayeePayFlg())) {
			factTranAcctSingleReqDTO.setDeAcct(bookDO.getTfInAcct());// 借方账号账户
			factTranAcctSingleReqDTO.setDeAcctName(bookDO.getTfInAcctName());// 借方账户户名
			factTranAcctSingleReqDTO.setCrAcct(bookDO.getTfOutAcct());// 贷方账号
			factTranAcctSingleReqDTO.setCrAcctName(bookDO.getTfOutAcctName());// 贷方账号户名
			if(GpmUtil.isKeyExist(factPayReq, "ACCT_NAME")){
				factTranAcctSingleReqDTO.setCrAcctName((String)factPayReq.getValue("ACCT_NAME"));// 借方账户户名
			}
		} else {
			throw new BaseException("80001004", "借贷方向不确定，不允许发起交易");
		}
		// 缴费类型 0-现金 1-转账
		if("0".equals(bookDO.getPayTp())){
			factTranAcctSingleReqDTO.setPayTp("0");
		}
		else{
			factTranAcctSingleReqDTO.setPayTp("1");
		}

		factTranAcctSingleReqDTO.setDeCurr(bookDO.getCurr());// 币种
		factTranAcctSingleReqDTO.setDeCashRemFlg(bookDO.getCashRemFlg());// 钞汇标志
		factTranAcctSingleReqDTO.setDeVchTp(bookDO.getVchTp());// 凭证类型
		factTranAcctSingleReqDTO.setDeVchDate(bookDO.getVchDate());
		factTranAcctSingleReqDTO.setDeVchNo(bookDO.getVchNo());
		factTranAcctSingleReqDTO.setDeCertNo(bookDO.getCertNo());
		factTranAcctSingleReqDTO.setDeCertTp(bookDO.getCertTp());
		factTranAcctSingleReqDTO.setWdrMeth(bookDO.getWdrMeth());
		if (GpmUtil.isKeyExist(factPayReq, "PAY_PWD")) {
			factTranAcctSingleReqDTO.setPayPwd(CommUtil.trim((String) factPayReq.getValue("PAY_PWD")));
		}
		
		factTranAcctSingleReqDTO.setTranAmt(bookDO.getTotAmt());
		factTranAcctSingleReqDTO.setSumCode(bookDO.getSumCode());
		factTranAcctSingleReqDTO.setSumDesc(bookDO.getSumDesc());
		factTranAcctSingleReqDTO.setClrDate(bookDO.getClrDate());
		factTranAcctSingleReqDTO.setChkFlg(bookDO.getChkFlg());
		factTranAcctSingleReqDTO.setChkNo(bookDO.getChkNo());
		AppHeadUtil.setChkNo(bookDO.getChkNo());
		factTranAcctSingleReqDTO.setChkDefDimVal(bookDO.getChkNo());
		if(GpmUtil.isKeyExist(factPayReq, "MSG_CLOB")){			
			factTranAcctSingleReqDTO.setClob((String)factPayReq.getValue("MSG_CLOB"));
		}
		
		if ( StringTool.isNullOrEmpty(factTranAcctSingleReqDTO.getDeCurr()) ) {
			factTranAcctSingleReqDTO.setDeCurr(ParaBusiTechDO.getCurr());
		}
		
		// 清理返回状态
		CompSDO outRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) outRes.getValue("SYS_HEAD");
		CompSDO txRetRes = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		txRetRes.setValue("RET_MSG", "", 0);
		txRetRes.setValue("RET_CODE", "", 0);

		try {
			callFactTranAcctSingle(factTranAcctSingleReqDTO, factTranAcctSingleResDTO);
		} catch (Exception ex) {
			String errCode = CommUtil.trim((String) ElemUtil.get("__PLAT_FLOW[0].__ERR_CODE[0]"));
			String errMsg = CommUtil.trim((String) ElemUtil.get("__PLAT_FLOW[0].__ERR_MSG[0]"));
			// 根据错误码判断 29999998-超时 失败抛出错误码29999999
			if (errCode.equals("29999998")) {
				svcJrnlDO.setRetCode(errCode);
				svcJrnlDO.setRetMsg(errMsg);
				svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_OVERTIME); // 超时
				bookDO.setStat(BookDO.TRAN_STAT_OVERTIME); // 超时
				bookDO.setHostStat(BookDO.TRAN_STAT_OVERTIME); // 超时
				bookDO.setRetCode(errCode);
				bookDO.setRetMsg(errMsg);
			} else {
				String txStat = SysHeadResUtil.getTranStat();
				if (txStat.trim().equals("T")) {
					svcJrnlDO.setRetCode(errCode);
					svcJrnlDO.setRetMsg(errMsg);
					svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_OVERTIME); // 失败
					bookDO.setStat(BookDO.TRAN_STAT_OVERTIME); // 失败
					bookDO.setHostStat(BookDO.TRAN_STAT_OVERTIME);
					bookDO.setRetCode(errCode);
					bookDO.setRetMsg(errMsg);
				} else {
					
					svcJrnlDO.setRetCode(errCode);
					svcJrnlDO.setRetMsg(errMsg);
					svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_FAIL); // 失败
					bookDO.setStat(BookDO.TRAN_STAT_FAIL); // 失败
					bookDO.setHostStat(BookDO.TRAN_STAT_FAIL);
					bookDO.setRetCode(errCode);
					bookDO.setRetMsg(errMsg);
				}
			}
			svcJrnlDao.updateSvcJrnl(svcJrnlDO);
			DBUtil.commit();
			throw ex;
		}
		TrcLog.info(PubUtil.getLogFile(), "factTranAcctSingleResDTO=" + factTranAcctSingleResDTO.getHostDate());

		// 获取响应CLOB动态字段中的PUB部分装载进map
		BookBusiElemConfService bookBusiconfService = BookBusiElemConfService.getInstance();
		bookBusiconfService.bookBusiElemConfDeal(factTranAcctSingleResDTO.getMsgClob(),
				BookBusiElemConfDO.RES_FLAG_S);

		// 更新服务流水
		svcJrnlDO.setRetCode(SvcJrnlDO.RET_CODE_SUCC);
		svcJrnlDO.setRetMsg(SvcJrnlDO.RET_MSG_SUCC);
		svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_SUCC);
		if (StringTool.isNullOrEmpty(factTranAcctSingleResDTO.getHostDate()))
			svcJrnlDO.setRespDate(bookDO.getRespDate());
		else
			svcJrnlDO.setRespDate(factTranAcctSingleResDTO.getHostDate()); // 响应日期
		svcJrnlDO.setRespSeq(factTranAcctSingleResDTO.getHostSeq()); // 响应流水
		svcJrnlDao.updateSvcJrnl(svcJrnlDO);
		DBUtil.commit();
		bookDO.setRetCode(SvcJrnlDO.RET_CODE_SUCC);
		bookDO.setRetMsg(SvcJrnlDO.RET_MSG_SUCC);
		if(!BookDO.TRAN_STAT_ASYN_NOTE.equals(bookDO.getStat())){
			bookDO.setStat(BookDO.TRAN_STAT_SUCC);
		}
		bookDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
		bookDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());
		bookDO.setHostStat(BookDO.TRAN_STAT_SUCC);
		TrcLog.info(logFile, "FActService_1_00_001.doFactTranAcctSingle()结束...");
	}

	/**
	 * call记账组件转账服务
	 */
	public void callFactTranAcctSingle(FactTranAcctSingleReqDTO factTranAcctSingleReqDTO,
			FactTranAcctSingleResDTO factTranAcctSingleResDTO) {
		factTranAcctSingleReqDTO.toDataPool();
		try {
			// 是否需要自动冲正
			if (ParaBusiPayDO.isBankAutoRevs())
				PubUtil.dtaCall("GPM_OUTPUT", "TFActTranAcctSingle");
			else
				PubUtil.dtaCall("GPM_OUTPUT", "FActTranAcctSingle");
		} catch (Exception ex) {
			throw ex;
		}
		// 将返回信息赋值给DTO
		factTranAcctSingleResDTO.setHostDate(AppHeadResUtil.getHostDate());
		factTranAcctSingleResDTO.setHostSeq(AppHeadResUtil.getHostSeq());
		TrcLog.info(PubUtil.getLogFile(), "factTranAcctSingleRes=" + factTranAcctSingleResDTO.toString());
	}

	/**
	 * 调用记账组件冲正服务
	 */
	public void doFactTranAcctRvs(BookDO bookDO) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "FAstService.doFactTranAcctRvs()开始...");

		SvcJrnlDao jrnlServ = SvcJrnlDao.getInstance();

		// 获取服务流水
		SvcJrnlDO svcJrnlDO = jrnlServ.getSvcJrnlByPlatDO(bookDO.getPlatDate(), bookDO.getPlatSeq(), "FAct");

		if (svcJrnlDO == null) {
			throw new BaseException("80001004", "服务调用流水表记录不存在");
		}
		if (svcJrnlDO.getTranStat().equals(SvcJrnlDO.TRAN_STAT_REVERSE)) { // 03-已冲正
			return; // 服务流水已冲正，无需再次冲正，直接返回
		}

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		FactTranAcctRvsReqDTO factTranAcctRvsReqDTO = new FactTranAcctRvsReqDTO();
		FactTranAcctRvsResDTO factTranAcctRvsResDTO = new FactTranAcctRvsResDTO();
		factTranAcctRvsReqDTO.setOrigTranDate(svcJrnlDO.getReqDate());
		factTranAcctRvsReqDTO.setOrigTranSeq(svcJrnlDO.getReqSeq());
		factTranAcctRvsReqDTO.setOrigChnlNo(bookDO.getChnlNo());
		factTranAcctRvsReqDTO.setEntrNo(bookDO.getEntrNo());
		factTranAcctRvsReqDTO.setBusiNo(bookDO.getBusiNo());
		
		if (GpmUtil.isKeyExist(req, "SUM_DESC")) {
			factTranAcctRvsReqDTO.setSumDesc((String) req.getValue("SUM_DESC"));
		}
		try {
			callFactTranAcctRvs(factTranAcctRvsReqDTO, factTranAcctRvsResDTO);
		} catch (Exception ex) {
			throw ex;
		}

		// 更新服务流水表为已冲正
		svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_REVERSE);
		bookDO.setHostStat(SvcJrnlDO.TRAN_STAT_REVERSE);
		bookDO.setHostDate(factTranAcctRvsResDTO.getHostDate());
		bookDO.setHostSeq(factTranAcctRvsResDTO.getHostSeq());
		jrnlServ.updateSvcJrnlTranStat(svcJrnlDO);
		DBUtil.commit();
		TrcLog.info(logFile, "FAstService.doFactTranAcctRvs()成功结束");
	}

	/**
	 * call记账组件冲正服务
	 */
	private void callFactTranAcctRvs(FactTranAcctRvsReqDTO factTranAcctRvsReqDTO,
			FactTranAcctRvsResDTO factTranAcctRvsResDTO) {

		factTranAcctRvsReqDTO.toDataPool();

		AppHeadUtil.setOrigTranDate(factTranAcctRvsReqDTO.getOrigTranDate());
		AppHeadUtil.setOrigTranSeq(factTranAcctRvsReqDTO.getOrigTranSeq());
		// 清理返回状态
		CompSDO starringRes = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
		CompSDO sysHead = (CompSDO) starringRes.getValue("SYS_HEAD");
		CompSDO sysHeadRet = (CompSDO) sysHead.getValue("TRAN_RET");
		sysHead.setValue("TRAN_STAT", "", 0);
		sysHeadRet.setValue("RET_MSG", "", 0);
		sysHeadRet.setValue("RET_CODE", "", 0);
		ElemUtil.put("STARRING_REQ[0].LOCAL_HEAD[0].BUSI_NO[0]", factTranAcctRvsReqDTO.getBusiNo());

		// 冲正超时、失败等情况，均当失败处理
		try {
			PubUtil.dtaCall("GPM_OUTPUT", "FActTranAcctRvs");
		} catch (Exception ex) {
			throw ex;
		}

		CompSDO res = ElemUtil.getRootSDO("GPM_OUTPUT_FACTTRANACCTRVS_RES");
		String hostDate = CommUtil.trim((String) res.getValue("HOST_DATE"));
		String hostTime = CommUtil.trim((String) res.getValue("HOST_TIME"));
		String hostSeq = CommUtil.trim((String) res.getValue("HOST_SEQ"));
		factTranAcctRvsResDTO.setHostDate(hostDate);
		factTranAcctRvsResDTO.setHostTime(hostTime);
		factTranAcctRvsResDTO.setHostSeq(hostSeq);
	}

	/**
	 * 银行账户信息查询
	 */

	public void callFactQryAcctInfo(FactQryAcctInfoReqDTO factQryAcctInfoReqDTO,
			FactQryAcctInfoResDTO factQryAcctInfoResDTO) {
		// 取输入输出数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		CompSDO factReq = (CompSDO) req.getValue("FACTQRYACCTINFO_REQ");


		// 报文体赋值
		factReq.setValue("ACCT", factQryAcctInfoReqDTO.getAcct()); // 帐号
		PubUtil.dtaCall("GPM_OUTPUT", "FActQryAcctInfo");
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO factRes = (CompSDO) res.getValue("FACTQRYACCTINFO_RES");

		// 返回报文体赋值
		factQryAcctInfoResDTO.setAcct((String) factRes.getValue("ACCT"));
		factQryAcctInfoResDTO.setAcctName((String) factRes.getValue("ACCT_NAME"));
		factQryAcctInfoResDTO.setProdCode((String) factRes.getValue("PROD_CODE"));
		factQryAcctInfoResDTO.setOpenAcctBrch((String) factRes.getValue("OPEN_ACCT_BRCH"));
		factQryAcctInfoResDTO.setOpenAcctDate((String) factRes.getValue("OPEN_ACCT_DATE"));
		factQryAcctInfoResDTO.setCurr((String) factRes.getValue("CURR"));
		factQryAcctInfoResDTO.setAcctTp((String) factRes.getValue("ACCT_TP"));
		factQryAcctInfoResDTO.setAcctStat((String) factRes.getValue("ACCT_STAT"));
		factQryAcctInfoResDTO.setWdrMeth((String) factRes.getValue("WDR_METH"));
		factQryAcctInfoResDTO.setVchTp((String) factRes.getValue("VCH_TP"));
		factQryAcctInfoResDTO.setVchNo((String) factRes.getValue("VCH_NO"));
		factQryAcctInfoResDTO.setVchStat((String) factRes.getValue("VCH_STAT"));
		if (factRes.getValue("BAL") != null) {
			factQryAcctInfoResDTO.setBal((double) factRes.getValue("BAL"));
		}
		if (factRes.getValue("VALID_BAL") != null) {
			factQryAcctInfoResDTO.setValidBal((double) factRes.getValue("VALID_BAL"));
		}
		factQryAcctInfoResDTO.setCustName((String) factRes.getValue("CUST_NAME"));
		factQryAcctInfoResDTO.setHomeTelNo((String) factRes.getValue("HOME_TEL_NO"));
		factQryAcctInfoResDTO.setEntrTelNo((String) factRes.getValue("ENTR_TEL_NO"));
		factQryAcctInfoResDTO.setCertTp((String) factRes.getValue("CERT_TP"));
		factQryAcctInfoResDTO.setCertNo((String) factRes.getValue("CERT_NO"));
	}

	/**
	 * 判断证件号，类型和名称是否一致
	 * 
	 * @param qryBankAcctReqDTO
	 * @param factQryAcctInfoResDTO
	 */
	public void checkInformation(GpmQryBankAcctReqDTO qryBankAcctReqDTO,
			FactQryAcctInfoResDTO factQryAcctInfoResDTO) {
		if (!StringTool.isNullOrEmpty(qryBankAcctReqDTO.getAcctName())) {
			if (!qryBankAcctReqDTO.getAcctName().equals(factQryAcctInfoResDTO.getAcctName())) {
				throw PubUtil.getBaseException("80004033", "账户名称不一致");
			}
		}
		if (!StringTool.isNullOrEmpty(qryBankAcctReqDTO.getCertTp())) {
			if (!qryBankAcctReqDTO.getCertTp().equals(factQryAcctInfoResDTO.getCertTp())) {
				throw PubUtil.getBaseException("80004033", "证件类型不一致");
			}
		}
		if (!StringTool.isNullOrEmpty(qryBankAcctReqDTO.getCertNo())) {
			if (!qryBankAcctReqDTO.getCertNo().equals(factQryAcctInfoResDTO.getCertNo())) {
				throw PubUtil.getBaseException("80004033", "证件号不一致");
			}
		}
	}


	/**
	 * call记账组件转账服务
	 * 
	 * @param bookDO
	 */
	public void callFactTranAcctSingle(BookDO bookDO) {

		FactTranAcctSingleReqDTO factTranAcctSingleReqDTO = new FactTranAcctSingleReqDTO();
		FactTranAcctSingleResDTO factTranAcctSingleResDTO = new FactTranAcctSingleResDTO();

		factTranAcctSingleReqDTO.setPayTp(bookDO.getPayTp()); // 缴费类型 0-现金 1-转账
		factTranAcctSingleReqDTO.setDeAcct(bookDO.getTfOutAcct());// 转出账户
		factTranAcctSingleReqDTO.setDeAcctName(bookDO.getTfOutAcctName());// 转出账户户名
		factTranAcctSingleReqDTO.setDeCurr(bookDO.getCurr());// 币种
		factTranAcctSingleReqDTO.setDeCashRemFlg(bookDO.getCashRemFlg());// 钞汇标志
		factTranAcctSingleReqDTO.setDeVchTp(bookDO.getVchTp());// 借方凭证类型
		factTranAcctSingleReqDTO.setDeVchDate(bookDO.getVchDate());
		factTranAcctSingleReqDTO.setDeVchNo(bookDO.getVchNo());
		factTranAcctSingleReqDTO.setDeCertNo(bookDO.getCertNo());
		factTranAcctSingleReqDTO.setDeCertTp(bookDO.getCertTp());
		factTranAcctSingleReqDTO.setWdrMeth(bookDO.getWdrMeth());
		// factTranAcctSingleReqDTO.setPayPwd((String)factPayReq.getValue("PAY_PWD"));
		factTranAcctSingleReqDTO.setCrAcct(bookDO.getTfInAcct());
		factTranAcctSingleReqDTO.setCrAcctName(bookDO.getTfInAcctName());
		factTranAcctSingleReqDTO.setTranAmt(bookDO.getTotAmt());
		factTranAcctSingleReqDTO.setSumCode(bookDO.getSumCode());
		factTranAcctSingleReqDTO.setSumDesc(bookDO.getSumDesc());
		factTranAcctSingleReqDTO.setClrDate(bookDO.getClrDate());
		factTranAcctSingleReqDTO.setChkFlg(bookDO.getChkFlg());
		this.callFactTranAcctSingle(factTranAcctSingleReqDTO, factTranAcctSingleResDTO);
		
		bookDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());
		bookDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
		ElemUtil.put("IN_STARRING_RES[0].APP_HEAD.HOST_DATE",factTranAcctSingleResDTO.getHostDate()); 
		ElemUtil.put("IN_STARRING_RES[0].APP_HEAD.HOST_SEQ",factTranAcctSingleResDTO.getHostSeq()); 
	}

	/**
	 * call记账组件转账服务，更新流水表信息
	 * 
	 * @param bookDO
	 * @param svcJrnlDO
	 */
	public void callFactTranAcctSingle(BookDO bookDO, SvcJrnlDO svcJrnlDO) {

		BookDao bookDao = BookDao.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		ElemUtil.put("STARRING_REQ[0].APP_HEAD.REQ_SEQ",bookDO.getPlatSeq());
		ElemUtil.put("STARRING_REQ[0].APP_HEAD.CHK_NO",bookDO.getChkNo());
		
		this.callFactTranAcctSingle(bookDO);

		// 更新登记簿信息
		bookDO.setErrTp(BookDO.ERR_TYPE_OK);
		bookDO.setStat(BookDO.TRAN_STAT_SUCC);
		bookDao.updateBook(bookDO);

		// 更新服务流水信息
		svcJrnlDO.setErrTp(SvcJrnlDO.ERR_TYPE_OK);
		svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_SUCC);
		svcJrnlDO.setAmt(bookDO.getAmt());
		svcJrnlDao.updateSvcJrnl(svcJrnlDO);
	}

	/**
	 * 调用记账组件冲正服务
	 */
	public void callFactTranAcctRvs(BookDO bookDO) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "HostService.callHostTranAcctRev()开始...");

		SvcJrnlDao jrnlServ = SvcJrnlDao.getInstance();

		// 获取服务流水
		SvcJrnlDO svcJrnlDO = jrnlServ.getSvcJrnlDO(bookDO.getRcvSndFlg(), bookDO.getReqSys(),
				bookDO.getReqDate(), bookDO.getReqSeq());

		if (svcJrnlDO.getTranStat().equals(SvcJrnlDO.TRAN_STAT_REVERSE)) { // 03-已冲正
			return; // 服务流水已冲正，无需再次冲正，直接返回
		}

		FactTranAcctRvsReqDTO factTranAcctRvsReqDTO = new FactTranAcctRvsReqDTO();
		FactTranAcctRvsResDTO factTranAcctRvsResDTO = new FactTranAcctRvsResDTO();
		factTranAcctRvsReqDTO.setOrigTranDate(svcJrnlDO.getPlatDate());
		factTranAcctRvsReqDTO.setOrigTranSeq(svcJrnlDO.getPlatSeq());
		try {
			callFactTranAcctRvs(factTranAcctRvsReqDTO, factTranAcctRvsResDTO);
		} catch (BaseException ex) {
			throw ex;
		}
	}
}
