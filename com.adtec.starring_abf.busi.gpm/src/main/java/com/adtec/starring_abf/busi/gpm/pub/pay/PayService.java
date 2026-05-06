package com.adtec.starring_abf.busi.gpm.pub.pay;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.EPOper;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.exception.ErrInfo;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DrqMsgInfo;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookAuxDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.MarketingDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.PayInfoDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookAuxDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.MarketingDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.PayInfoDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.book.service.BookAuxService;
import com.adtec.starring_abf.busi.gpm.pub.book.service.BookService;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.service.FActService;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto.FSignVerifSignVerifyListReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto.FSignVerifSignVerifyReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto.FSignVerifSignVerifyResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.service.FSignService;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiPayDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiTechDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.gpm.pub.para.service.ParaBusiService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayComnRevsReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayComnRevsResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayFactPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayFactPayResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOnlinePayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOnlinePayResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOrderPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOrderPayResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayRecvAsynNoteReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayRecvCardNoteReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayRefundReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayRefundResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPaySglPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPaySglPayResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayYskPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayYskPayResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;


/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : PayService_1_00_001<br>
 * 功能说明: 缴费处理服务工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月25日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180625 梁举仁 创建
 */

public class PayService {

	private static PayService inst = null;

	// 单例控制
	public static synchronized PayService getInstance() {
		if (inst == null)
			inst = new PayService();
		return inst;
	}

	/**
	 * 欠费查询
	 * @throws Exception 
	 */
	public void gpmPayQryTrdLoan() throws Exception {
		OcpService ocpService_1_00_001 = OcpService.getInstance();
		ocpService_1_00_001.callOcpGpmTrdLoanQry();
	}

	/**
	 * 预付款查询
	 * @throws Exception 
	 */
	public void gpmPayQryTrdYfkPay() throws Exception {
		OcpService ocpService_1_00_001 = OcpService.getInstance();
		ocpService_1_00_001.callOcpGpmTrdYfkPayQry();
	}

	/**
	 * 联网缴费
	 * 
	 * @param payOnlineReqDTO
	 * @param payOnlineResDTO
	 * @throws Exception
	 */
	public void gpmPayOnlinePay(GpmPayOnlinePayReqDTO payOnlineReqDTO,
			GpmPayOnlinePayResDTO payOnlineResDTO) throws Exception {
		String logFile = PubUtil.getLogFile();
		BookDao bookDao = BookDao.getInstance();
		//缴费前处理
		BookDO bookDO = chkOnlineTranBefore(payOnlineReqDTO);
		
		// 记账处理
		try {
			CLog.debug(logFile, "bookDO的值为%s", ()->bookDO.toString());
			doOnlineTranAcct(ParaBusiTechDO.getAcctOrder(), bookDO);
		} catch (Exception ex) {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
			throw ex;
		}
		
		/* 返回响应信息并更新 */
		payOnlineResDTO.setRespTime(DateTool.getCurTime());
		payOnlineResDTO.setHostDate(bookDO.getHostDate());
		payOnlineResDTO.setHostSeq(bookDO.getHostSeq());
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 联网缴费交易前处理
	 * 
	 * @param payOnlineReqDTO
	 * @return
	 * @throws Exception
	 */
	private BookDO chkOnlineTranBefore(GpmPayOnlinePayReqDTO payOnlineReqDTO) throws Exception {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "联网缴费交易前处理开始");
		TrcLog.log(logFile, "payOnlineReqDTO:"+payOnlineReqDTO.toString());
		BookDO bookDO = new BookDO();
		BookDao bookDao = BookDao.getInstance();
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();
		
		if(!BookDO.TRAN_TP_PAY.equals(payOnlineReqDTO.getBusiTp()) && //欠费缴费
				!BookDO.TRAN_TP_YFK.equals(payOnlineReqDTO.getBusiTp())&& //预付款
				!BookDO.TRAN_TP_YBTZ.equals(payOnlineReqDTO.getBusiTp())){ //异步缴款通知
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"本服务不支持该业务类型["+payOnlineReqDTO.getBusiTp()+"]");
		}
		
		// 检查是否签到
		ParaBusiService paraBusiService = ParaBusiService.getInstance();
		paraBusiService.checkLoginStat();

		// 第三方是否订单号全局唯一
		if ( !StringTool.isNullOrEmpty(payOnlineReqDTO.getReqOrdNo()) ) {//接口上送则进行校验唯一性
			bookDO = bookDao.getOrderNoBook(payOnlineReqDTO.getReqOrdNo(), LocalHeadUtil.getBusiNo(), payOnlineReqDTO.getPayNo());
			if (bookDO != null) {
				throw PubUtil.getBaseException("80001004", "该订单号非全局唯一" + payOnlineReqDTO.getReqOrdNo()); // 80001004检查项错
			}
		} else {
		
			if ( ParaBusiPayDO.isChkPayNoHavePay() ) {//判断缴费号是否已缴费(一次性缴费号)
				bookDO = bookDao.getTempPayNoHavePayInfo(LocalHeadUtil.getBusiNo(), payOnlineReqDTO.getPayNo(),true);
				if (bookDO != null) {
					String hostStat = bookDO.getHostStat();
					if ( BookDO.HOST_STAT_SUCC.equals(hostStat) ) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号已缴费，请勿重复缴费");
					}
					if ( BookDO.HOST_STAT_TIMEOUT.equals(hostStat) ) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号存在上一次缴费超时，待系统确认后再缴费");
					}
					if ( BookDO.HOST_STAT_WAIT.equals(hostStat) ) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号缴费结果待确认");
					}
					if( BookDO.TRAN_STAT_READY.equals(bookDO.getStat())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"缴费号缴费正在处理中");
					}
				}
			} else {//非一次性缴费号，即重复使用缴费号
				bookDO = bookDao.getTempPayNoHavePayInfo(LocalHeadUtil.getBusiNo(), payOnlineReqDTO.getPayNo(),false);
				if ( bookDO != null ) {
					String hostStat = bookDO.getHostStat();
					String othStat = bookDO.getOthStat();
					if ( BookDO.HOST_STAT_SUCC.equals(hostStat) && !BookDO.OTH_STAT_SUCC.equals(othStat) ) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号已扣款，第三方状态未明确，请勿重复缴费");
					}
					if ( BookDO.HOST_STAT_TIMEOUT.equals(hostStat) ) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号存在上一次缴费超时，待系统确认后再缴费");
					}
					if ( BookDO.HOST_STAT_WAIT.equals(hostStat) ) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号缴费结果待确认");
					}
					if( BookDO.TRAN_STAT_READY.equals(bookDO.getStat())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"缴费号缴费正在处理中");
					}
				}
			}
		}

		// 业务是否支持本缴费类型
		this.checkPayType(payOnlineReqDTO.getBusiTp());

		TrcLog.info(logFile, "登记簿公共赋值处理开始");
		// 登记簿公共赋值处理
		BookService bookService = BookService.getInstance();
		BookAuxService bookAuxService = BookAuxService.getInstance();
		bookDO = bookService.initBookDO();
		bookDO = bookService.initOnlineBookDO(bookDO, payOnlineReqDTO);// 联网缴费字段赋值
		BookAuxDO bookAuxDO = bookAuxService.initBookAuxDO();
		//设置转入账号名称
		String subEntrNo = LocalHeadUtil.getClrBrch();
		ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO(subEntrNo);
		if (paraEntrDO != null) {
			bookDO.setTfInAcctName(paraEntrDO.getEntrAcctName());
		}
		
		// 预计登记簿
		bookDao.insertBook(bookDO);
		bookAuxDao.insertBookAux(bookAuxDO);
		DBUtil.commit();
		TrcLog.info(logFile, "登记登记簿成功");

		return bookDO;
	}

	/**
	 * 联网缴费缴费顺序处理
	 * 
	 * @param acctOrder
	 * @param bookDO
	 * @throws Exception
	 */
	public void doOnlineTranAcct(String acctOrder, BookDO bookDO) throws Exception {
		try {

			bookDO.setStat(BookDO.TRAN_STAT_FAIL);
			FActService FctService = FActService.getInstance();
			OcpService ocpService = OcpService.getInstance();
			
			if (acctOrder.equals(BookDO.PAY_BEFORE_OTH)) {// 先上第三方在上核心
				ocpService.doOcpGpmTrdPay(bookDO);
				FctService.doFactTranAcctSingle(bookDO);
			} else {// 先上核心后上第三方
				FctService.doFactTranAcctSingle(bookDO);
				ocpService.doOcpGpmTrdPay(bookDO);
			}

		} catch (Exception ex) {
			throw ex;
		}
	}

	/**
	 * 处理代收营收款
	 * 
	 * @param
	 */
	public void gpmPayYskPay(GpmPayYskPayReqDTO payYskPayReqDTO, GpmPayYskPayResDTO payYskPayResDTO)
			throws Exception {

		BookDao bookDao = BookDao.getInstance();
		//营收款记账前处理
		BookDO bookDO = chkYskTranBefore(payYskPayReqDTO);

		// 记账处理
		try {
			FActService FactService = FActService.getInstance();
			FactService.doFactTranAcctSingle(bookDO);
		} catch (Exception ex) {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
			throw ex;
		}
		
		/* 返回响应信息并更新 */
		payYskPayResDTO.setRespTime(DateTool.getCurTime());
		payYskPayResDTO.setHostDate(bookDO.getHostDate());
		payYskPayResDTO.setHostSeq(bookDO.getHostSeq());
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 处理代收营收款交易前处理
	 * 
	 * @param payYskPayReqDTO
	 * @return
	 * @throws Exception
	 */
	private BookDO chkYskTranBefore(GpmPayYskPayReqDTO payYskPayReqDTO) throws Exception {
		String logFile = PubUtil.getLogFile();

		BookDO bookDO = new BookDO();

		if ( !BookDO.TRAN_TP_YSK.equals(payYskPayReqDTO.getBusiTp()) ) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务类型错误");
		}
		
		// 业务是否支持本缴费类型
		checkPayType(payYskPayReqDTO.getBusiTp());

		// 登记簿公共赋值处理
		BookService bookService = BookService.getInstance();
		BookAuxService bookAuxService = BookAuxService.getInstance();
		bookDO = bookService.initBookDO();
		bookDO = bookService.initYskBookDO(bookDO, payYskPayReqDTO);// 营收款字段赋值
		BookAuxDO bookAuxDO = bookAuxService.initBookAuxDO();
		TrcLog.info(logFile, "登记簿赋值处理成功");

		// 预计登记簿
		BookDao bookDao = BookDao.getInstance();
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();

		bookDao.insertBook(bookDO);
		bookAuxDao.insertBookAux(bookAuxDO);
		DBUtil.commit();
		TrcLog.info(logFile, "登记登记簿成功");

		return bookDO;
	}

	/**
	 * 处理非联网缴费
	 * 
	 * @param
	 */
	public void gpmPayFactPay(GpmPayFactPayReqDTO payFactPayReqDTO,
			GpmPayFactPayResDTO payFactPayResDTO) throws Exception {

		BookDao bookDao = BookDao.getInstance();
		//非联网缴费前处理
		BookDO bookDO = chkFactTranBefore(payFactPayReqDTO);

		// 记账处理
		try {
			FActService FactService = FActService.getInstance();
			FactService.doFactTranAcctSingle(bookDO);
		} catch (Exception ex) {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
			throw ex;
		}
		
		/* 返回响应信息并更新 */
		payFactPayResDTO.setRespTime(DateTool.getCurTime());
		payFactPayResDTO.setHostDate(bookDO.getHostDate());
		payFactPayResDTO.setHostSeq(bookDO.getHostSeq());
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 非联网缴费交易前处理
	 * 
	 * @param payFactPayReqDTO
	 * @return
	 * @throws Exception
	 */
	private BookDO chkFactTranBefore(GpmPayFactPayReqDTO payFactPayReqDTO) throws Exception {
		String logFile = PubUtil.getLogFile();
		BookDO bookDO = new BookDO();

		// 是否需要检查签约
		if ((BookDO.PAY_TYPE_CARD.equals(payFactPayReqDTO.getPayTp()) //卡
				|| BookDO.PAY_TYPE_BOOK.equals(payFactPayReqDTO.getPayTp()) //存折
				|| BookDO.PAY_TYPE_BILL.equals(payFactPayReqDTO.getPayTp()) ) //支票
				&& ParaBusiBaseDO.getChkCustSign()) {
			if (!this.isCustSignChk(payFactPayReqDTO.getAcct(), payFactPayReqDTO.getPayNo(),payFactPayReqDTO.getOthSignProtNo())) {
				TrcLog.error(logFile, "缴费账号签约状态异常" + payFactPayReqDTO.getAcct() + "");
				throw new BaseException("80001004", "缴费账号签约状态异常" + payFactPayReqDTO.getAcct() + "");
			}
		}

		// 业务是否支持本缴费类型
		checkPayType(payFactPayReqDTO.getBusiTp());

		// 登记簿公共赋值处理
		BookService bookService = BookService.getInstance();
		BookAuxService bookAuxService = BookAuxService.getInstance();
		bookDO = bookService.initBookDO();
		bookDO = bookService.initFactBookDO(bookDO, payFactPayReqDTO);// 非联网缴费字段赋值
		BookAuxDO bookAuxDO = bookAuxService.initBookAuxDO();
		TrcLog.info(logFile, "登记簿赋值处理成功");

		// 预计登记簿
		BookDao bookDao = BookDao.getInstance();
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();

		bookDao.insertBook(bookDO);
		bookAuxDao.insertBookAux(bookAuxDO);
		DBUtil.commit();
		TrcLog.info(logFile, "登记登记簿成功");

		return bookDO;
	}

	/**
	 * 处理退款
	 * 
	 * @param
	 */
	public void gpmPayRefund(GpmPayRefundReqDTO payRefundReqDTO, GpmPayRefundResDTO payRefundResDTO)
			throws Exception {

		// 检查原交易流水状态
		BookService bookService = BookService.getInstance();
		BookDao bookDao = BookDao.getInstance();
		//退款前处理
		BookDO bookDO = bookService.chkBookBackCond(payRefundReqDTO);

		// 退款金额用第三方上送金额,支持部分退款
		bookDO.setAmt(payRefundReqDTO.getTotAmt());

		// 记账处理
		try {
			FActService FactService = FActService.getInstance();
			FactService.doFactTranAcctSingle(bookDO);
		} catch (Exception ex) {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
			throw ex;
		}
		/* 返回响应信息 */
		payRefundResDTO.setRespTime(DateTool.getCurTime());
		// 支持多次退款，故需将原金额减去退款金额
		bookDO.setTotAmt(bookDO.getTotAmt() - payRefundReqDTO.getTotAmt());
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 处理异步结果通知
	 * 
	 * @param
	 */
	public void gpmPayRecvCardNote(GpmPayRecvCardNoteReqDTO payRecvCardNoteReqDTO) throws Exception {

		// 检查原交易流水状态
		OcpService ocpService = OcpService.getInstance();
		FActService factService = FActService.getInstance();
		BookDao bookDao = BookDao.getInstance();
		// 获取报文头渠道
		BookDO bookDO = bookDao.getRespBookDO(payRecvCardNoteReqDTO.getOrigTranDate(),
				payRecvCardNoteReqDTO.getOrigTranSeq(), SysHeadUtil.getChnlNo());
		if (bookDO == null) {
			throw new BaseException("80001004", "校验原交易是否存在失败");
		}
		// 检查原交易状态
		if (!BookDO.TRAN_STAT_ASYN_NOTE.equals(bookDO.getStat())) {
			throw new BaseException("80001004", "校验原交易状态失败");
		}

		// 根据终端上送的写卡状态进行处理
		bookDO.setStat(payRecvCardNoteReqDTO.getStat());
		if (payRecvCardNoteReqDTO.getStat().equals(BookDO.RECV_CARD_NOTE_SUCC)) {//成功
			ocpService.doOcpGpmTrdWriteBack(bookDO);//通知第三方
		} else {//失败
			// 上核心冲正,冲正成功则通知第三方
			try {
				factService.doFactTranAcctRvs(bookDO);
				ocpService.doOcpGpmTrdWriteBack(bookDO);
			} catch (Exception ex) {
				// 抛出异常，不做更新
				throw ex;
			}
		}
		/* 返回响应信息 */
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 处理接收异步结果通知
	 * 
	 * @param
	 */
	public void gpmPayRecvAsynNote(GpmPayRecvAsynNoteReqDTO payRecvAsynNoteReqDTO) throws Exception {
		// 检查原交易流水状态
		FActService factService = FActService.getInstance();
		BookDao bookDao = BookDao.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		SvcJrnlDO svcJrnlDO = new SvcJrnlDO();
		if (StringTool.isNullOrEmpty(payRecvAsynNoteReqDTO.getOrigTranDate())) {
			payRecvAsynNoteReqDTO.setOrigTranDate(payRecvAsynNoteReqDTO.getOrigTranSeq().substring(0, 8));
		}
		//获取报文头渠道
		BookDO bookDO = bookDao.getRespBookDO(payRecvAsynNoteReqDTO.getOrigTranDate(),
				payRecvAsynNoteReqDTO.getOrigTranSeq(), SysHeadUtil.getChnlNo());
		if (bookDO == null) {
			throw new BaseException("80001004", "校验原交易是否存在失败");
		}
		// 检查原交易状态
		if (!BookDO.TRAN_STAT_ASYN_NOTE.equals(bookDO.getStat())) {
			throw new BaseException("80001004", "校验原交易状态失败");
		}
		// 检查原缴费号与上送缴费号是否相符
		if (!StringTool.isNullOrEmpty(payRecvAsynNoteReqDTO.getPayNo())) {
			if (!payRecvAsynNoteReqDTO.getPayNo().equals(bookDO.getPayNo())) {
				throw new BaseException("80001004", "校验原缴费号失败");
			}
		}

		svcJrnlDO.setPlatDate(bookDO.getPayDate());
		svcJrnlDO.setPlatSeq(bookDO.getPlatSeq());

		// 根据终端上送的充值状态进行处理
		if (BookDO.RECV_ASYN_NOTE_SUCC.equals(payRecvAsynNoteReqDTO.getStat())) {//成功
			bookDO.setStat(BookDO.TRAN_STAT_SUCC);
			svcJrnlDO.setTranStat(BookDO.TRAN_STAT_SUCC);
			try {
				bookDao.updateBook(bookDO);
				svcJrnlDao.updateSvcJrnlStatByPlat(svcJrnlDO);
			} catch (Exception ex) {
				DBUtil.rollback();
				throw ex;
			}
			DBUtil.commit();
		} else {//失败，更新表中状态，根据参数决定是否进行冲正
			// 根据业务参数判断是否需要自动冲正
			if (ParaBusiPayDO.isBankAutoRevs()) {
				try {
					factService.doFactTranAcctRvs(bookDO);
					bookDao.updateBook(bookDO);
					DBUtil.commit();
				} catch (Exception ex) {
					try {
						bookDO.setStat(BookDO.TRAN_STAT_FAIL);
						bookDao.updateBook(bookDO);
					} catch (Exception ex1) {
						DBUtil.rollback();
						throw ex1;
					}
					DBUtil.commit();
					throw ex;
				}
			} else {
				bookDO.setStat(BookDO.TRAN_STAT_FAIL);
				svcJrnlDO.setTranStat(BookDO.TRAN_STAT_FAIL);
				try {
					bookDao.updateBook(bookDO);
					svcJrnlDao.updateSvcJrnlStatByPlat(svcJrnlDO);
				} catch (Exception ex) {
					DBUtil.rollback();
					throw ex;
				}
				DBUtil.commit();
			}
		}
	}

	/**
	 * 处理单笔代扣
	 * 
	 * @param
	 */
	public void gpmPaySglPay(GpmPaySglPayReqDTO paySglPayReqDTO, GpmPaySglPayResDTO paySglPayResDTO)
			throws Exception {
		String logFile = PubUtil.getLogFile();

		BookDao bookDao = BookDao.getInstance();
		//单笔代扣前处理
		BookDO bookDO = chkSglPayBefore(paySglPayReqDTO);
		

		TrcLog.error(logFile, "清算日期"+paySglPayReqDTO.getClrDate());
		if(!StringTool.isNullOrEmpty(paySglPayReqDTO.getClrDate())){
			bookDO.setClrDate(paySglPayReqDTO.getClrDate());
		}
		// 记账处理
		try {
			FActService FactService = FActService.getInstance();
			FactService.doFactTranAcctSingle(bookDO);

		} catch (BaseException ex) {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
			throw ex;
		}
		/* 返回响应信息 */
		paySglPayResDTO.setRespTime(DateTool.getCurTime());
		paySglPayResDTO.setHostDate(bookDO.getHostDate());
		paySglPayResDTO.setHostSeq(bookDO.getHostSeq());
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 单笔代扣交易前处理
	 * 
	 * @param paySglPayReqDTO
	 * @return
	 * @throws Exception
	 */
	private BookDO chkSglPayBefore(GpmPaySglPayReqDTO paySglPayReqDTO) throws Exception {
		String logFile = PubUtil.getLogFile();
		BookDO bookDO = new BookDO();
		BookDao bookDao = BookDao.getInstance();
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();
		
		//根据请求订单号查询book表
		if(!StringTool.isNullOrEmpty(paySglPayReqDTO.getReqOrdNo())){
			//缴费订单号每次交易必须唯一，即使上一笔失败了重发也要换订单号，有特殊需求由实施团队在此处进行修改
			bookDO = bookDao.getOrderNoBook(paySglPayReqDTO.getReqOrdNo(), LocalHeadUtil.getBusiNo(), paySglPayReqDTO.getPayNo());
			if (bookDO != null) {
				throw PubUtil.getBaseException("80001004", "该订单号非全局唯一" + paySglPayReqDTO.getReqOrdNo()); // 80001004检查项错
			}
		}

		// 是否需要检查签约
		if (ParaBusiBaseDO.getChkCustSign()) {
			if (!this.isCustSignChk(paySglPayReqDTO.getAcct(), paySglPayReqDTO.getPayNo(),paySglPayReqDTO.getOthSignProtNo())) {
				TrcLog.error(logFile, "缴费账号签约状态异常" + paySglPayReqDTO.getAcct() + "");
				throw new BaseException("80001004", "缴费账号签约状态异常" + paySglPayReqDTO.getAcct() + "");
			}
		}

		// 登记簿公共赋值处理
		BookService bookService = BookService.getInstance();
		BookAuxService bookAuxService = BookAuxService.getInstance();
		bookDO = bookService.initBookDO();
		bookService.initSglBookDO(paySglPayReqDTO, bookDO);// 单笔代扣字段赋值
		BookAuxDO bookAuxDO = bookAuxService.initBookAuxDO();
		TrcLog.info(logFile, "登记簿赋值处理成功");

		// 预计登记簿
		bookDao.insertBook(bookDO);
		bookAuxDao.insertBookAux(bookAuxDO);
		DBUtil.commit();
		TrcLog.info(logFile, "登记登记簿成功");

		return bookDO;
	}

	/**
	 * 处理通用缴费冲正
	 * 
	 * @param
	 */
	public void gpmPayComnRevs(GpmPayComnRevsReqDTO payComnRevsReqDTO,GpmPayComnRevsResDTO payComnRevsResDTO) throws Exception {

		// 检查原交易流水状态
		BookService bookService = BookService.getInstance();
		BookDao bookDao = BookDao.getInstance();

		//冲正前处理
		BookDO bookDO = bookService.chkOldRevsStat(payComnRevsReqDTO);

		// 冲正处理
		String tranTp = bookDO.getTranTp(); // 交易类型
		try {
			if (tranTp.equals(BookDO.TRAN_TP_PAY) || tranTp.equals(BookDO.TRAN_TP_YFK)) {//欠费缴费、预付款
				ParaBusiService paraBusiService = ParaBusiService.getInstance();
				paraBusiService.checkLoginStat();
				
				this.onlinePayRevs(bookDO);
			} else if (tranTp.equals(BookDO.TRAN_TP_YSK)) {//营收款
				ParaBusiService paraBusiService = ParaBusiService.getInstance();
				paraBusiService.checkLoginStat();
				
				this.factPayRevs(bookDO);
			} else if (tranTp.equals(BookDO.TRAN_TP_NOLINK)) {
				this.factPayRevs(bookDO);// 非联网缴费
			} else if (tranTp.equals(BookDO.TRAN_TP_SGLPAY)) {
				ParaBusiService paraBusiService = ParaBusiService.getInstance();
				paraBusiService.checkLoginStat();
				
				this.factPayRevs(bookDO);// 单笔代扣
			} else if (tranTp.equals("06")) {
				this.factPayRevs(bookDO);// 订单缴费
				this.dealOrderPayRevsAfter(bookDO);
			}
			else {
				throw new BaseException("80001045", "暂未支持此交易类型[" + tranTp + "]冲正"); // 80001045-冲正已拒绝
			}
	
			// 更新登记簿流水
			bookDO.setStat(BookDO.TRAN_STAT_REVERSE);
			payComnRevsResDTO.setHostDate(bookDO.getHostDate());
			payComnRevsResDTO.setHostSeq(bookDO.getHostSeq());
		} catch (Exception e) {
			throw e;
		}finally {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
		}
	}

	/**
	 * 缴费冲正
	 * @param payComnRevsResDTO 
	 * 
	 * @param dao
	 *            流水登记簿实例
	 * @return
	 * @throws Exception 
	 */
	private void onlinePayRevs(BookDO bookDO) throws Exception {
		String logFile = PubUtil.getLogFile();
		FActService factService = FActService.getInstance();
		OcpService ocpService = OcpService.getInstance();

		TrcLog.info(logFile, "通用缴费冲正服务调用开始...");
		// 冲正处理
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String chlNo = CommUtil.trim((String) gpmPub.getValue("CHNL_NO"));
		if (StringTool.isNullOrEmpty(chlNo)) {
			throw PubUtil.getBaseException("80001004", "发起方渠道不能为空。"); // 80001004检查项错
		}
		if (BookDO.INNER_CHNL_NO.equals(chlNo.substring(0, 1))) {
			// 行内渠道
			// 根据业务参数决定业务是否连接第三方
			boolean isOnline = ParaBusiBaseDO.isOnline();
			if (isOnline) {
				// 联网缴费上第三方冲正
				TrcLog.info(logFile, "进行联机冲正");

				// 根据技术参数决定银行和第三方记账顺序
				String order = ParaBusiTechDO.getRevsOrder();
				if (StringTool.isNullOrEmpty(order)) {
					order = ParaBusiTechDO.TECH_REVS_ORDER_THIRD;//默认先冲第三方，再冲银行
				}
				if (!ParaBusiTechDO.isYfkRvsFlag()) {
					if (BookDO.YFK_REVS_BUSI_TP.equals(bookDO.getBusiTp()))
						throw new BaseException("80001004", "银行与第三方冲正暂不支持该冲正类型[" + bookDO.getBusiTp() + "]。");
				}
				if (!BookDO.PAY_REVS_BUSI_TP.equals(bookDO.getBusiTp()) //欠费缴费冲正
						&& !BookDO.YFK_REVS_BUSI_TP.equals(bookDO.getBusiTp())) { //预付款冲正
					throw new BaseException("80001004", "银行与第三方冲正暂不支持该冲正类型[" + bookDO.getBusiTp() + "]。");
				}

				if (order.equals(ParaBusiTechDO.TECH_REVS_ORDER_HOST)) {
					TrcLog.info(logFile, "冲正顺序，先行内后第三方");
					try {
						// 调用冲正组件服务
						factService.doFactTranAcctRvs(bookDO);
					} catch (Exception e) {
						String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
						if(CommUtil.ERROR_TIME_OUT.equals(errCode)){
							bookDO.setStat(BookDO.TRAN_STAT_OVERTIME);
						}
						throw e;
					}
					
					try {
						// 调用第三方服务
						ocpService.doOcpGpmTrdPayRevs(bookDO);
					} catch (Exception e) {
						bookDO.setStat(BookDO.TRAN_STAT_OVERTIME);
						throw e;
					}
				} else if (order.equals(ParaBusiTechDO.TECH_REVS_ORDER_THIRD)) {
					TrcLog.info(logFile, "冲正顺序，先第三方后行内");
					try {
						// 调用第三方服务
						ocpService.doOcpGpmTrdPayRevs(bookDO);
					} catch (Exception e) {
						String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
						if(CommUtil.ERROR_TIME_OUT.equals(errCode)){
							bookDO.setStat(BookDO.TRAN_STAT_OVERTIME);
						}
						throw e;
					}
					try {
						// 调用冲正组件服务
						factService.doFactTranAcctRvs(bookDO);
					} catch (Exception e) {
						bookDO.setStat(BookDO.TRAN_STAT_OVERTIME);
						throw e;
					}
				}
			} else {
				// 直冲行内
				TrcLog.info(logFile, "非联网缴费冲正交易");
				try {
					factService.doFactTranAcctRvs(bookDO);
				} catch (Exception e) {
					String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
					if(CommUtil.ERROR_TIME_OUT.equals(errCode)){
						bookDO.setStat(BookDO.TRAN_STAT_OVERTIME);
					}
					throw e;
				}
			}

		} else {
			// 第三方渠道
			TrcLog.info(logFile, "第三方发起冲正交易");
			try {
				factService.doFactTranAcctRvs(bookDO);
			} catch (Exception e) {
				String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
				if(CommUtil.ERROR_TIME_OUT.equals(errCode)){
					bookDO.setStat(BookDO.TRAN_STAT_OVERTIME);
				}
				throw e;
			}
		}

		TrcLog.info(logFile, "通用缴费冲正服务调用成功结束");
	}

	/**
	 * 行内冲正
	 * @param dao
	 *            流水登记簿实例
	 * @return
	 */
	private void factPayRevs(BookDO bookDO) {
		String logFile = PubUtil.getLogFile();
		FActService factService = FActService.getInstance();

		TrcLog.info(logFile, "行内冲正服务调用开始...");
		// 冲正处理
		String chlNo = CommUtil.trim(SysHeadUtil.getChnlNo());
		if (StringTool.isNullOrEmpty(chlNo)) {
			throw PubUtil.getBaseException("80001004", "发起方渠道不能为空。"); // 80001004检查项错
		}
		else {
			// 调用冲正组件服务
			factService.doFactTranAcctRvs(bookDO);
		}

		TrcLog.info(logFile, "行内冲正服务调用成功结束");
	}

	/**
	 * 校验是否支持指定缴费类型
	 * 
	 * @param payType
	 *            缴费类型
	 */
	public void checkPayType(String payType) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "检查本业务支持缴费类型:" + payType);

		List<String> payTypeList = (List<String>) ParaBusiBaseDO.getPayType();
		if (!payTypeList.contains(payType)) {
			TrcLog.error(logFile, "本业务不支持此缴费方式" + payType);
			throw PubUtil.getBaseException("80001004", "本业务不支持此缴费方式");
		}
	}

	/**
	 * 校验是否支持该缴费方式
	 * 
	 * @param payTp
	 */
	public void checkPayMode(String payTp) {
		String logFile = PubUtil.getLogFile();
		Set<String> payMode = (Set<String>) ParaBusiPayDO.getPayMode();
		if (!payMode.contains(payTp)) {
			TrcLog.error(logFile, "本业务不支持此缴费类型[" + payTp + "]");
			throw PubUtil.getBaseException("80001004", "本业务不支持此缴费方式");
		}
	}

	/**
	 * 校验是否允许缴费的账户类型
	 * 
	 * @param payTp
	 */
	public void checkAcctTp(String acctTp) {
		String logFile = PubUtil.getLogFile();
		if (!StringTool.isNullOrEmpty(acctTp)) {
			Set<String> acctType = (Set<String>) ParaBusiPayDO.getAcctType();
			if (!acctType.contains(acctTp)) {
				TrcLog.error(logFile, "本业务不允许缴费的账户类型" + acctTp);
				throw PubUtil.getBaseException("80001004", "本业务不允许缴费的账户类型" + acctTp);
			}
		}
	}

	/**
	 * 校验是否允许缴费的账户状态
	 * 
	 * @param payTp
	 */
	public void checkAcctStat(String acctStat) {
		String logFile = PubUtil.getLogFile();
		if (StringTool.isNullOrEmpty(acctStat)) {
			return;
		}
		Set<String> acctType = (Set<String>) ParaBusiPayDO.getAcctStat();
		TrcLog.error(logFile, acctStat+"---------");
		TrcLog.error(logFile, acctType.toString());
		
		if (!acctType.contains(acctStat)) {
			if (acctStat.equals("00"))
				acctStat="冻结";
			else if(acctStat.equals("01"))
				acctStat="未激活";
			else if(acctStat.equals("02"))
				acctStat="冻结";
			else if(acctStat.equals("03"))
				acctStat="止存";
			else if(acctStat.equals("04"))
				acctStat="挂失";
			else if(acctStat.equals("05"))
				acctStat="待开户";
			else if(acctStat.equals("06"))
				acctStat="已开户";
			else if(acctStat.equals("07"))
				acctStat="待销户";
			else if(acctStat.equals("08"))
				acctStat="已销户";
			TrcLog.error(logFile, "本业务不允许缴费的账户状态" + acctStat);
			throw PubUtil.getBaseException("80001004", "本业务不允许缴费的账户状态" + acctStat);
		}
	}

	/**
	 * 冲正前处理
	 * 
	 * 
	 */
	public static void revsBeforeDeal(String flag) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "自动冲正开始 flag=[" + flag +"]");
		DtaInfo dtaInfo = DtaInfo.getInstance();
		String epStr = EPOper.epToJSON(dtaInfo.getTpId(), "UTF-8");
		TrcLog.log(PubUtil.getLogFile(), epStr);
		TrcLog.log(PubUtil.getLogFile(), (String) ElemUtil.get("__GDTA_FORMAT.__GDTA_SVCNAME"));
		CompSDO head = ElemUtil.getRootSDO("STARRING_REQ");
		BookDao bookDao = BookDao.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		CompSDO sysHead = (CompSDO) head.getValue("SYS_HEAD");

		String reqPlatSeq = (String) sysHead.getValue("GLOBAL_SEQ");
		TrcLog.info(logFile, "自动冲正开始" + reqPlatSeq);
		BookDO bookDO = bookDao.getBookReqPlatSeqDO(reqPlatSeq);
		if (bookDO == null) {
			throw new BaseException("80001014", "T_GPM_BOOK");
		}
		if ("0".equals(flag)) {

			SvcJrnlDO svcJrnlDO = svcJrnlDao.getSvcJrnlByPlatDO(bookDO.getPlatDate(), bookDO.getPlatSeq(),
					"FAct");
			if (svcJrnlDO == null) {
				TrcLog.error(logFile, "原缴费记录不存在" + reqPlatSeq);
				throw PubUtil.getBaseException("80001004", "原缴费记录不存在" + reqPlatSeq);
			}
			// 上记账组件冲正赋值
			CompSDO factRev = (CompSDO) ElemUtil.getRootSDO("GPM_OUTPUT_FACTTRANACCTRVS_REQ");
			factRev.setValue("ORIG_TRAN_DATE", svcJrnlDO.getReqDate());
			factRev.setValue("ORIG_TRAN_SEQ", svcJrnlDO.getReqSeq());
			AppHeadUtil.setOrigTranDate(svcJrnlDO.getReqDate());
			AppHeadUtil.setOrigTranSeq(svcJrnlDO.getReqSeq());
//			factRev.setValue("SUM_DESC", svcJrnlDO.getSumDesc());
//			factRev.setValue("ORIG_CHNL_NO", bookDO.getChnlNo());//新增原渠道号赋值
		} else if ("1".equals(flag)) {

			SvcJrnlDO svcJrnlDO = svcJrnlDao.getSvcJrnlByPlatDO(bookDO.getPlatDate(), bookDO.getPlatSeq(),
					bookDO.getReqSys());
			if (svcJrnlDO == null) {
				TrcLog.error(logFile, "原缴费记录不存在" + reqPlatSeq);
				throw PubUtil.getBaseException("80001004", "原缴费记录不存在" + reqPlatSeq);
			}
            AppHeadUtil.setReqSeq(SeqUtil.getPlatSeq());
            AppHeadUtil.setReqDate(PubUtil.getPlatDate());
			// 上外联冲正赋值
			CompSDO ocpRev = (CompSDO) ElemUtil.getRootSDO("OCPGPMTRDPAYREVS_REQ");
			ocpRev.setValue("BUSI_TP", bookDO.getBusiTp());
			ocpRev.setValue("ORIG_REQ_SEQ", svcJrnlDO.getReqSeq());
			ocpRev.setValue("ORIG_REQ_DATE", svcJrnlDO.getReqDate());
			ocpRev.setValue("PAY_NO", bookDO.getPayNo());
			ocpRev.setValue("ACCT", bookDO.getTfOutAcct());
			ocpRev.setValue("TOT_AMT", bookDO.getTotAmt());
			ocpRev.setValue("SUM_DESC", bookDO.getSumDesc());
			ocpRev.setValue("ORD_NO", bookDO.getOthSeq());
		} else {
			TrcLog.info(logFile, "无此自动冲正标志，不做处理");
		}
		TrcLog.info(logFile, "自动冲正赋值结束" + reqPlatSeq);
	}

	/**
	 * 冲正结果判断
	 */
	public static void revsEndDeal(String flag) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "自动冲正开始 flag=[" + flag +"]");
		long threadId = Thread.currentThread().getId();
		try {
			DtaInfo dtaInfo = DtaInfo.getInstance();
			String epStr = EPOper.epToJSON(dtaInfo.getTpId(), "UTF-8");
			TrcLog.log(PubUtil.getLogFile(), "**********[" + threadId + "]**********");
			TrcLog.log(PubUtil.getLogFile(), epStr);
			TrcLog.log(PubUtil.getLogFile(), (String) ElemUtil.get("__GDTA_FORMAT.__GDTA_SVCNAME"));
			TrcLog.log(PubUtil.getLogFile(), "**********[" + threadId + "]**********");
		} catch (Exception ex) {
			ex.printStackTrace();
		}

//		String retStat = (String) ElemUtil.get("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT");
		TrcLog.info(PubUtil.getLogFile(), "冲正结果判断" + flag);
		if ("0".equals(flag)) {
			revsSuccDeal(flag);
		}
		else {
			revsSuccDeal(flag);
		}
	}

	/**
	 * 冲正成功后处理
	 * 
	 */
	private static void revsSuccDeal(String flag) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "冲正成功后处理开始 flag=[" + flag + "]");
		DBUtil.begin();
		try{
			SvcJrnlDO svcJrnlDO = new SvcJrnlDO(0);
			BookDO bookDO = new BookDO(0);
			BookDao bookDao = BookDao.getInstance();
			SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
			if (!StringTool.isNullOrEmpty(svcJrnlDO.getReqSeq())) {
				svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_REVERSE);
//				bookDO.setStat(SvcJrnlDO_1_00_001.TRAN_STAT_REVERSE);
				if ("0".equals(flag)) {
					bookDO.setHostStat(SvcJrnlDO.TRAN_STAT_REVERSE);
					bookDO.setStat(SvcJrnlDO.TRAN_STAT_REVERSE);
				} else if ("1".equals(flag)) {
					bookDO.setOthStat(SvcJrnlDO.TRAN_STAT_REVERSE);
					bookDO.setStat(SvcJrnlDO.TRAN_STAT_REVERSE);
				} else {
					TrcLog.info(logFile, "无此自动冲正标志，不做处理");
				}
				svcJrnlDao.updateSvcJrnl(svcJrnlDO);
				bookDao.updateBook(bookDO);
				DBUtil.commit();
			}			
		}finally {
			DBUtil.rollbackEnd();
		}
	}

	/**
	 * 校验是否签约
	 * 
	 * @param bookDO
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public boolean isCustSignChk(String acct,String payNo,String othSignProtNo) {
		String logFile = PubUtil.getLogFile();
		FSignVerifSignVerifyReqDTO fSignVerifSignVerifyReqDTO = new FSignVerifSignVerifyReqDTO();
		FSignVerifSignVerifyResDTO fSignVerifSignVerifyResDTO = null;
		
		//获取签约规则id
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
		String ruleRelatStr = busiNo+"00401";
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("RULE_RELAT"+ruleRelatStr) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			param.put("SVC_CODE","0");
			param.put("SCENE_NO","0");
			param.put("RULE_TP","401");//401-签约动作
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_RULE_RELAT);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的单位清算关系表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("RULE_RELAT"+ruleRelatStr, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("RULE_RELAT"+ruleRelatStr);
		}
		String ruleId = (String)map.get("RULE_ID");//规则编号
		
		List<FSignVerifSignVerifyListReqDTO> list = new ArrayList<FSignVerifSignVerifyListReqDTO>();
		FSignVerifSignVerifyListReqDTO req = new FSignVerifSignVerifyListReqDTO();
		req.setSignProtTpId(ruleId);//签约协议类型标识号   签约id
		//加个参数判断签约的缴费号是否拼接账号
		if ( ParaBusiPayDO.isSignChkWithAcctFlg() ) {
			req.setSignProtNo(payNo+acct);//签约协议号  缴费号+账号
		} else {
			req.setSignProtNo(payNo);//签约协议号  缴费号
		}
		req.setOthCustNo(payNo);//第三方客户号
		req.setAcct(acct);//账号
		req.setOthCustName("");//第三方客户名称
		req.setOthEnrtNo("");//第三方单位编号
		req.setAcctName("");//账户名称
		req.setCertTp("");//证件类型
		req.setCertNo("");//证件号码
		req.setSignCtrctNo("");//签约合同号
		
		list.add(req);
		fSignVerifSignVerifyReqDTO.setList(list);
		FSignService fSignService = FSignService.getInstance();;
		// 调度签约组件进行签约校验
		try {
			fSignVerifSignVerifyResDTO = fSignService
					.callFsignVerifSignVerify(fSignVerifSignVerifyReqDTO);
		} catch (BaseException e) {
			throw e;
		}

		String stat = fSignVerifSignVerifyResDTO.getList().get(0).getStat();
		TrcLog.info(PubUtil.getLogFile(), "签约状态：" + stat);
		if (FSignVerifSignVerifyResDTO.CUST_SIGN_TRAN_STAT.equals(stat)) {
			return true;
		} else {
			return false;
		}

	}

	/**
	 * 拼接一借一贷记账CLOB和外联记账CLOB
	 * 
	 * @return
	 */
	public String msgClobMerge() {

		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO req = ElemUtil.getRootSDO(outElemName);
		String hostClob = "";
		String othClob = "";
		if (GpmUtil.isKeyExist(req, "FACTTRANACCTSINGLE_RES")){
			CompSDO bodyReq = (CompSDO) req.getValue("FACTTRANACCTSINGLE_RES");
			hostClob = (String) bodyReq.getValue("MSG_CLOB");
			if(hostClob == null){
				hostClob = "";
			}
		}
		if (GpmUtil.isKeyExist(req, "OCPGPMTRDPAY_RES")){
			CompSDO bodyReq = (CompSDO) req.getValue("OCPGPMTRDPAY_RES");
			othClob = (String)bodyReq.getValue("MSG_CLOB");
			if(othClob == null){
				othClob = "";
			}
		}
		String msgClob = hostClob + "!@#" + othClob;

		return msgClob;
	}
	/**
	 * 自动冲正-接出点错误判断处理方法
	 * @return
	 */
    public static boolean errHandle() {
        String svcCode = (String) ElemUtil.get("__GDTA_FORMAT.__GDTA_SVCNAME");
        TrcLog.log("errHandle.log", svcCode);
        boolean flg = true;
        String retCode = SysHeadResUtil.getRetCode();
        String retMsg = SysHeadResUtil.getRetMsg();
        if (svcCode.contains("FActTranAcctSingle")) {
            if ("00000000".equals(retCode)) {
                ElemUtil.put("STARRING_RES[0].APP_HEAD[0].REVS_FLG[0]", "1");
                flg = false;
            } else {
                retCode = retCode + "@#" + "0";
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", retCode);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", retMsg);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", retCode);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", retMsg);
                DtaInfo instance = DtaInfo.getInstance();
                DrqMsgInfo drqInfo = instance.getDrqInfo();

                drqInfo.setRevsEndFlag(true);
                flg = true;
            }
        } else if (svcCode.contains("OcpGpmTrdPay")) {
            if ("29999998".equals(retCode) || "00000000".equals(retCode)) {
                ElemUtil.put("STARRING_RES[0].APP_HEAD[0].REVS_FLG[0]", "2");
                flg = false;
            } else {
                retCode = retCode + "@#" + "0";
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", retCode);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", retMsg);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", retCode);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", retMsg);
                DtaInfo instance = DtaInfo.getInstance();
                DrqMsgInfo drqInfo = instance.getDrqInfo();
                drqInfo.setRevsEndFlag(true);
                flg = true;
            }
            //冲正交易要根据响应码判断是否成功
        } else if (svcCode.contains("FActTranAcctRvs")) {
            if ("00000000".equals(retCode)) {
                flg = false;
            } else {
                flg = true;
            }
        }  else if (svcCode.contains("OcpGpmTrdPayRevs")) {
            if ("00000000".equals(retCode)) {
                flg = false;
            } else {
                flg = true;
            }
        }else {
            ElemUtil.put("STARRING_RES[0].APP_HEAD[0].REVS_FLG[0]", "0");
            // 取消非自动冲正交易码根据响应码做判定，根据平台异常信息判定
            ErrInfo[] errorInfo = BaseException.getErrRegInfo();
            if (errorInfo != null && errorInfo.length > 0) {
                flg = true;
            } else {
                flg = false;
            }
        }
        TrcLog.log("errHandle.log", "冲正标志：" + flg + "--revflag--" 
        + DtaInfo.getInstance().getDrqInfo().isRevsEndFlag() 
        +"errNo:"+DtaInfo.getInstance().getDrqInfo().getDrqErrNo()
        +"dstType:"+DtaInfo.getInstance().getDrqInfo().getDstType());
        return flg;
    }

    /**
     * 接入点-组件响应事件处理方法，处理由于自动冲正在接出点设置的错误信息导致接入点失败
     */
    public static void doRvsHandle() {
        String rvsFlg = (String) ElemUtil.get("STARRING_RES[0].APP_HEAD[0].REVS_FLG[0]");
        TrcLog.log("doRvsHandle.log", "冲正标志：" + rvsFlg);
        if (!StringTool.isNullOrEmpty(rvsFlg) && "2".equals(rvsFlg)) {
            DtaInfo instance = DtaInfo.getInstance();
            DrqMsgInfo drqInfo = instance.getDrqInfo();
            drqInfo.setDrqErrNo(0);
        }
    }
    
	/**
	 * 处理订单缴费
	 * 
	 * @param
	 */
	public void gpmPayOrderPay(GpmPayOrderPayReqDTO payOrderPayReqDTO, GpmPayOrderPayResDTO payOrderPayResDTO)
			throws Exception {

		BookDao bookDao = BookDao.getInstance();
		// 订单缴费前处理
		BookDO bookDO = chkOrderTranBefore(payOrderPayReqDTO);

		// 记账处理
		try {
			FActService FactService = FActService.getInstance();
			FactService.doFactTranAcctSingle(bookDO);
		} catch (Exception ex) {
			bookDao.updateBook(bookDO);
			DBUtil.commit();
			throw ex;
		}

		/* 返回响应信息并更新 */
		payOrderPayResDTO.setRespTime(DateTool.getCurTime());
		payOrderPayResDTO.setHostDate(bookDO.getHostDate());
		payOrderPayResDTO.setHostSeq(bookDO.getHostSeq());
		bookDao.updateBook(bookDO);
		DBUtil.commit();
	}

	/**
	 * 订单缴费交易前处理
	 * 
	 * @param payOrderPayReqDTO
	 * @return
	 * @throws Exception
	 */
	private BookDO chkOrderTranBefore(GpmPayOrderPayReqDTO payOrderPayReqDTO) throws Exception {
		String logFile = PubUtil.getLogFile();
		BookDO bookDO = new BookDO();

		// 业务是否支持本缴费类型
		checkPayType(payOrderPayReqDTO.getBusiTp());

		// 登记簿公共赋值处理
		BookService bookService = BookService.getInstance();
		BookAuxService bookAuxService = BookAuxService.getInstance();
		bookDO = bookService.initBookDO();
		bookDO = bookService.initOrderBookDO(bookDO, payOrderPayReqDTO);// 订单缴费字段赋值
		BookAuxDO bookAuxDO = bookAuxService.initBookAuxDO();
		TrcLog.info(logFile, "登记簿赋值处理成功");

		// 预计登记簿
		BookDao bookDao = BookDao.getInstance();
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();

		bookDao.insertBook(bookDO);
		bookAuxDao.insertBookAux(bookAuxDO);
		DBUtil.commit();
		TrcLog.info(logFile, "登记登记簿成功");

		return bookDO;
	}

	/**
	 * 订单缴费交易后处理
	 * 
	 * @param bookDO
	 * @return
	 * @throws Exception
	 */
	private void dealOrderPayRevsAfter(BookDO bookDO) throws Exception {
		// 获取附属表信息
		BookAuxDO origBookAuxDO = BookAuxDao.getInstance().getBookAuxDO(bookDO.getPlatDate(), bookDO.getPlatSeq());
		String msgClob = origBookAuxDO.getDataClob();
		JSONObject jsonObject =  JSON.parseObject(msgClob);
		List<Map<?, ?>> listJson = new ArrayList<Map<?, ?>>();
		listJson = (List<Map<?, ?>>) jsonObject.get("LIST");
		// 更新订单信息
		for (int k = 0; k < listJson.size(); k++) {
			String projNo = (String) listJson.get(k).get("PRO_NO");
			PayInfoDO wherePayInfoDO = new PayInfoDO();
			wherePayInfoDO.setBusiNo(bookDO.getBusiNo());
			wherePayInfoDO.setPayNo(bookDO.getPayNo());
			wherePayInfoDO.setProjNo(projNo);
			PayInfoDO uptPayInfoDO = new PayInfoDO();
			uptPayInfoDO.setStat(PayInfoDO.STAT_WAIT);
			PayInfoDao.getInstance().updatePayInfo(uptPayInfoDO, wherePayInfoDO);
		}

		// 更新营销活动表
		MarketingDO whereMarketingDO = new MarketingDO();
		whereMarketingDO.setRuleNo((String) jsonObject.get("RULE_NO"));
		MarketingDO origMarketingDO = MarketingDao.getInstance().getMarketingDO(whereMarketingDO);
		double endAmt = origMarketingDO.getEndAmt();
		double txAmt = bookDO.getTotAmt();
		BigDecimal amt1 = new BigDecimal(endAmt);
		BigDecimal amt2 = new BigDecimal(txAmt);
		BigDecimal totAmt = amt1.subtract(amt2);

		MarketingDO uptMarketingDO = new MarketingDO();
		uptMarketingDO.setEndAmt(totAmt.doubleValue());
		MarketingDao.getInstance().updateMarketing(uptMarketingDO, whereMarketingDO);

		DBUtil.commit();
	}
}
