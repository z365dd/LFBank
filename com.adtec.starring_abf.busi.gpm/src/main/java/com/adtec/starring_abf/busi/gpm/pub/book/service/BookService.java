package com.adtec.starring_abf.busi.gpm.pub.book.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCTool;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookAuxDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookBusiElemDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookAuxDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemConfDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.service.FActService;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.dto.FileDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.service.FileService;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiPayDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiTechDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.gpm.pub.pay.PayService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayComnRevsReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayFactPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOnlinePayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOrderPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayRefundReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPaySglPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayYskPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankStatByOrdNoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankStatByOrdNoResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookDtlReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookDtlResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookListReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookListResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookListResLISTDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBookSingleReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryDelBookReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryDelBookResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryRegBookReqDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.AuthUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.FileTransUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : BookService_1_00_001<br>
 * 功能说明: 新增登记簿流水表记录<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月28日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180628 梁举仁 创建
 */

public class BookService {

	// 单例模式
	private static BookService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected BookService() {
	}

	public static synchronized BookService getInstance() {
		if (inst == null) {
			inst = new BookService();
		}
		return inst;
	}

	/**
	 * 
	 * @return
	 * @throws Exception
	 */
	public BookDO initBookDO() throws Exception {
		String logFile = PubUtil.getLogFile();

		// 取输入数据对象
		CompSDO req = ElemUtil.getInSdo();

		// 实例化DO
		BookDO bookDO = new BookDO();

		String date = PubUtil.getPlatDate();
		bookDO.setCurr(ParaBusiTechDO.getCurr());
		// 摘要码
		bookDO.setSumCode(ParaBusiPayDO.getSumCode());
		// 摘要信息
		bookDO.setSumDesc(ParaBusiPayDO.getSumDesc());
		// 获取响应流水
		String respSeq =(String) PubUtil.getLocalMap().get("RESP_SEQ");

		bookDO.setPlatDate(date); // 平台日期
		bookDO.setRespDate(date);
		bookDO.setClrDate(date);
		bookDO.setPlatSeq((String) PubUtil.getLocalMap().get("PLAT_SEQ")); // 平台流水

		// 系统日期
		String dateTime = DateTool.getCurDateTimeNoSeparator();
		bookDO.setSysDt(dateTime);
		bookDO.setTntNo(PubUtil.getRentNo()); // 租户号
		bookDO.setNodeNo(PubUtil.getNodeNo()); // 节点号
		bookDO.setWholeSeq(SysHeadUtil.getGlobalSeq()); // 内部全局流水号

		String subEntrNo = CommUtil.trim(LocalHeadUtil.getClrBrch());//子单位编号
		ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO(subEntrNo);
		if (paraEntrDO != null) {
			bookDO.setTfInAcct(paraEntrDO.getEntrAcct());// 转入账户
			bookDO.setTfInAcctName(paraEntrDO.getEntrAcctName());// 转入账号名称
		}

		// 根据业务参数决定业务是否连接第三方
		boolean isOnline = ParaBusiBaseDO.isOnline();
		if (isOnline) {
			String reqSys = ParaBusiTechDO.getOutSys();
			if ( StringTool.isNullOrEmpty(reqSys) ) {
				throw new BaseException("20000009","产品参数Tech.ThirdChnl未配置");
			}
			bookDO.setReqSys(reqSys);// 第三方系统号
		}else {
			String reqSys = CommUtil.trim(SysHeadUtil.getChnlNo());
			if ( StringTool.isNullOrEmpty(reqSys) ) {
				throw new BaseException("20000009","发起渠道号为空");
			}
			bookDO.setReqSys(reqSys);// 渠道号
		}

		bookDO.setReqDate(SysHeadUtil.getChnlDate()); // 请求方日期
		bookDO.setReqSeq(SysHeadUtil.getChnlSeq()); // 请求方流水
		bookDO.setReqPlatSeq(DtaInfo.getInstance().getSeqNo()); //平台日志流水号
		bookDO.setReqTime(DateTool.getCurTime()); // 请求方时间
		bookDO.setRespSeq(respSeq); // 响应流水
		bookDO.setChnlNo(CommUtil.trim(SysHeadUtil.getChnlNo())); // 发起渠道编号
		bookDO.setLegaNo(LocalHeadUtil.getTntNo()); // 租户
		bookDO.setTranCode(PubUtil.getLocalSvcCode()); // 交易码
		bookDO.setBusiNo(CommUtil.trim(LocalHeadUtil.getBusiNo())); // 业务编号
		bookDO.setBusiName(ParaBusiBaseDO.getBusiName()); // 业务名称
		bookDO.setEntrNo(CommUtil.trim(ParaBusiBaseDO.getMainEntrNo())); // 代理单位编号
		bookDO.setEntrName(ParaBusiBaseDO.getMainEntrName()); // 代理单位名称
		if(ParaEntrDO.CLR_DIM_TP_MERT_MULTI.equals(paraEntrDO.getClrDimTp())) {//多商户
			bookDO.setSubEntrNo(CommUtil.trim(LocalHeadUtil.getClrBrch())); // 代理子单位编号
			bookDO.setSubEntrName(""); // 代理子单位名称
		}
		bookDO.setTermNo(CommUtil.trim(AppHeadUtil.getTermNo()));// 终端号
		bookDO.setTlrNo(AppHeadUtil.getTlrNo()); // 柜员
		bookDO.setBrch(AppHeadUtil.getBrch()); // 机构
		bookDO.setAuthTlrNo(AuthUtil.getAuthTlrNo()); // 授权柜员
		bookDO.setAuthBrch(AuthUtil.getAuthBrch());// 授权机构

		if ("GpmPaySglPay".equals(bookDO.getTranCode()))
			bookDO.setRcvSndFlg(BookDO.SR_FLAG_RECV);// 往来标志"0-往帐 1-来帐"
		else
			bookDO.setRcvSndFlg(BookDO.SR_FLAG_SEND);// 往来标志"0-往帐 1-来帐"

		bookDO.setSeqTp(BookDO.SEQ_TYPE_NORMAL);// 流水类型"00-正常流水 01-补录流水
															// 02-无效补录流水"

		if (!"GpmPayOnlinePay".equals(bookDO.getTranCode())) {
			bookDO.setStat(BookDO.TRAN_STAT_READY);
		}

		if (ParaBusiBaseDO.isNeedChk()){
			bookDO.setChkFlg(BookDO.CHK_FLG_Y);// 对账标志
			String hostChkNo = PubUtil.getHostChkNo(bookDO.getBusiNo());
			bookDO.setChkNo(hostChkNo);
		}
		else{
			bookDO.setChkFlg(BookDO.CHK_FLG_N);// 对账标志
		}

		/* 对账状态 00-未对账 01-已对账 初始状态为00 */
		bookDO.setChkStat(BookDO.CHK_STAT_TODO);
		bookDO.setErrTp(BookDO.ERR_TYPE_OK);// 差错类型00-正常 01-差错 初始状态为00
		bookDO.setPrtStat(BookDO.HAND_TYPE_TODO);

		// 获取请求CLOB动态字段中的PUB部分装载进map
		String clobCompSDO = (String) req.getValue("MSG_CLOB");
		BookBusiElemConfService bookBusiconfService = BookBusiElemConfService.getInstance();
		bookBusiconfService.bookBusiElemConfDeal(clobCompSDO, BookBusiElemConfDO.REQ_FLAG_Q);
		bookDO.setPayDate(date);
		return bookDO;

	}

	/**
	 * 
	 * @param bookDO
	 * @param payOnlineReqDTO
	 * @return
	 */
	public BookDO initOnlineBookDO(BookDO bookDO, GpmPayOnlinePayReqDTO payOnlineReqDTO) {
		String logFile = PubUtil.getLogFile();
		/* 交易类型00-其他01-欠费缴费02-预付款 03-营收款 04-非联网缴费11-单笔代扣12-退款 */
		bookDO.setTranTp(payOnlineReqDTO.getBusiTp());
		bookDO.setBusiTp(payOnlineReqDTO.getBusiTp());
		if (!BookDO.TRAN_TP_BACK.equals(bookDO.getTranTp())) {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_RCV);// 代收付标志"C-代收D-退款"
		} else {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_REFUND);
		}
		// 缴费类型名称
		/* 00-预记 01-成功 02-失败 03-超时 04-已冲正 11-缴费结果待确认（用于异步缴费） */
		if (StringTool.isNullOrEmpty(payOnlineReqDTO.getHaveMdmFlg()) || "N".equals(payOnlineReqDTO.getHaveMdmFlg())) {
			bookDO.setStat(BookDO.TRAN_STAT_READY);
		} else if ("Y".equals(payOnlineReqDTO.getHaveMdmFlg())) {//有介质
			bookDO.setStat(BookDO.TRAN_STAT_ASYN_NOTE);
		} else {
			throw PubUtil.getBaseException("80001004", "是否持有介质字段有误[" + payOnlineReqDTO.getHaveMdmFlg() + "]");
		}
		/* 对账状态 00-未对账 01-已对账 初始状态为00 */
		bookDO.setAmt(payOnlineReqDTO.getAmt());// 金额
		bookDO.setLateFeeAmt(payOnlineReqDTO.getLateFeeAmt());// 滞纳金
		bookDO.setFeeAmt(payOnlineReqDTO.getFeeAmt());// 手续费金额
		bookDO.setTotAmt(payOnlineReqDTO.getTotAmt());// 总金额

		// 检查银行客户信息
		TrcLog.info(logFile, "检查银行客户信息开始[" + payOnlineReqDTO.getAcct() + "]");
		FActService factService = FActService.getInstance();
		PayService payService = PayService.getInstance();
		if (ParaBusiPayDO.isChkPayerInfo()) {
			if (!StringTool.isNullOrEmpty(payOnlineReqDTO.getAcct())) {
				FactQryAcctInfoReqDTO factQryAcctInfoReqDTO = new FactQryAcctInfoReqDTO();
				FactQryAcctInfoResDTO factQryAcctInfoResDTO = new FactQryAcctInfoResDTO();
				factQryAcctInfoReqDTO.setAcct(payOnlineReqDTO.getAcct());
				factService.callFactQryAcctInfo(factQryAcctInfoReqDTO, factQryAcctInfoResDTO);

				// 是否检查账户余额足够缴费
//				if (ParaBusiPayDO.isChkAcctBal()) {
//					if (bookDO.getTotAmt() - factQryAcctInfoResDTO.getValidBal() > 0) {
//						throw PubUtil.getBaseException("80001004", "账户余额不足[" + bookDO.getTotAmt() + "]");
//					}
//				}

				// 是否校验缴费客户名称
				if (ParaBusiPayDO.isChkAcctName()) {
					if (StringTool.isNullOrEmpty(payOnlineReqDTO.getAcctName())) {
						throw PubUtil.getBaseException("80001004", "缴费户名不能为空");
					} else if (!payOnlineReqDTO.getAcctName().equals(factQryAcctInfoResDTO.getAcctName())) {
						throw PubUtil.getBaseException("80001004", "缴费户名不符[" + payOnlineReqDTO.getAcctName() + "]");
					}
				}

				// 允许缴费的账户类型
				String acctType = factQryAcctInfoResDTO.getAcctTp();
				if (!StringTool.isNullOrEmpty(acctType)) {
					payService.checkAcctTp(acctType);
				}

				// 允许缴费的账户状态
				String acctStat = factQryAcctInfoResDTO.getAcctStat();
				payService.checkAcctStat(acctStat);
			}
		}
		TrcLog.info(logFile, "检查银行客户信息结束[" + payOnlineReqDTO.getAcct() + "]");
		// 校验是否支持该缴费方式
		String payTp = payOnlineReqDTO.getPayTp();
		payService.checkPayMode(payTp);

		bookDO.setPayTp(payOnlineReqDTO.getPayTp());// 缴费类型0-现金1-存折2-卡3-支票4-内部帐
		bookDO.setCurr(payOnlineReqDTO.getCurr());// 币种
		bookDO.setCashRemFlg(payOnlineReqDTO.getCashRemFlg());// 钞汇标志
		bookDO.setTfOutAcct(payOnlineReqDTO.getAcct());// 转出账号
		bookDO.setTfOutAcctName(payOnlineReqDTO.getAcctName());// 转出户名
		bookDO.setWdrMeth(payOnlineReqDTO.getWdrMeth());// 支取方式
		bookDO.setVchTp(payOnlineReqDTO.getVchTp());
		bookDO.setVchNo(payOnlineReqDTO.getVchNo());
		bookDO.setVchDate(payOnlineReqDTO.getVchDate());
		bookDO.setCertTp(payOnlineReqDTO.getCertTp());
		bookDO.setCertNo(payOnlineReqDTO.getCertNo());
		bookDO.setPayNo(payOnlineReqDTO.getPayNo());
		bookDO.setOweMonth(payOnlineReqDTO.getMonth());
		bookDO.setRcptNo(payOnlineReqDTO.getRcptNo());
		bookDO.setBillNo(payOnlineReqDTO.getBillNo());
		bookDO.setCustName(payOnlineReqDTO.getCustName());
		bookDO.setExecEntrNo(payOnlineReqDTO.getExecEntrNo());
		bookDO.setCtctPhoneNo(payOnlineReqDTO.getCtctPhoneNo());

		return bookDO;
	}

	/**
	 * 
	 * @param bookDO
	 * @param payFactPayReqDTO
	 * @return
	 */
	public BookDO initFactBookDO(BookDO bookDO, GpmPayFactPayReqDTO payFactPayReqDTO) {

		/* 交易类型00-其他01-欠费缴费02-预付款 03-营收款 04-非联网缴费11-单笔代扣12-退款 */
		bookDO.setTranTp(payFactPayReqDTO.getBusiTp());
		bookDO.setBusiTp(payFactPayReqDTO.getBusiTp());
		if (!BookDO.TRAN_TP_BACK.equals(bookDO.getTranTp())) {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_RCV);// 代收付标志"C-代收D-退款"
		} else {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_REFUND);
		}

		bookDO.setAmt(payFactPayReqDTO.getAmt());// 金额
		bookDO.setLateFeeAmt(payFactPayReqDTO.getLateFeeAmt());// 滞纳金
		bookDO.setTotAmt(payFactPayReqDTO.getTotAmt());// 总金额
		bookDO.setCustName(payFactPayReqDTO.getCustName());
		// 检查银行客户信息
		FActService factService = FActService.getInstance();
		PayService payService = PayService.getInstance();
		if (ParaBusiPayDO.isChkPayerInfo()) {
			if (!StringTool.isNullOrEmpty(payFactPayReqDTO.getAcct())) {
				FactQryAcctInfoReqDTO factQryAcctInfoReqDTO = new FactQryAcctInfoReqDTO();
				FactQryAcctInfoResDTO factQryAcctInfoResDTO = new FactQryAcctInfoResDTO();
				factQryAcctInfoReqDTO.setAcct(payFactPayReqDTO.getAcct());
				factService.callFactQryAcctInfo(factQryAcctInfoReqDTO, factQryAcctInfoResDTO);

				// 是否校验缴费客户名称
				if (ParaBusiPayDO.isChkAcctName()) {
					if (StringTool.isNullOrEmpty(payFactPayReqDTO.getAcctName())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费户名不能为空");
					} else if (!payFactPayReqDTO.getAcctName().equals(factQryAcctInfoResDTO.getAcctName())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费户名不符[" + payFactPayReqDTO.getAcctName() + "]");
					}
				}

				// 允许缴费的账户类型
				String acctType = factQryAcctInfoResDTO.getAcctTp();
				payService.checkAcctTp(acctType);

				// 允许缴费的账户状态
				String acctStat = factQryAcctInfoResDTO.getAcctStat();
				payService.checkAcctStat(acctStat);
			}
		}
		// 校验是否支持该缴费方式
		String payTp = payFactPayReqDTO.getPayTp();
		payService.checkPayMode(payTp);

		bookDO.setPayTp(payFactPayReqDTO.getPayTp());// 缴费类型0-现金1-存折2-卡3-支票4-内部帐
		bookDO.setCurr(payFactPayReqDTO.getCurr());// 币种
		bookDO.setCashRemFlg(payFactPayReqDTO.getCashRemFlg());// 钞汇标志
		bookDO.setTfOutAcct(payFactPayReqDTO.getAcct());// 转出账号
		bookDO.setTfOutAcctName(payFactPayReqDTO.getAcctName());// 转出户名
		bookDO.setWdrMeth(payFactPayReqDTO.getWdrMeth());// 支取方式
		bookDO.setVchTp(payFactPayReqDTO.getVchTp());
		bookDO.setVchNo(payFactPayReqDTO.getVchNo());
		bookDO.setVchDate(payFactPayReqDTO.getVchDate());
		bookDO.setCertTp(payFactPayReqDTO.getCertTp());
		bookDO.setCertNo(payFactPayReqDTO.getCertNo());
		bookDO.setPayNo(payFactPayReqDTO.getPayNo());
		bookDO.setRcptNo(payFactPayReqDTO.getRcptNo());
		bookDO.setBillNo(payFactPayReqDTO.getBillNo());
		bookDO.setCtctPhoneNo(payFactPayReqDTO.getCtctPhoneNo());

		return bookDO;
	}

	/**
	 * 
	 * @param bookDO
	 * @param payYskPayReqDTO
	 * @return
	 */
	public BookDO initYskBookDO(BookDO bookDO, GpmPayYskPayReqDTO payYskPayReqDTO) {

		/* 交易类型00-其他01-欠费缴费02-预付款 03-营收款 04-非联网缴费11-单笔代扣12-退款 */
		bookDO.setTranTp(payYskPayReqDTO.getBusiTp());
		bookDO.setBusiTp(payYskPayReqDTO.getBusiTp());
		bookDO.setTotAmt(payYskPayReqDTO.getTotAmt());// 总金额
		bookDO.setAmt(payYskPayReqDTO.getTotAmt());

		if (!BookDO.TRAN_TP_BACK.equals(bookDO.getTranTp())) {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_RCV);// 代收付标志"C-代收D-退款"
		} else {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_REFUND);
		}

		// 检查银行客户信息
		FActService factService = FActService.getInstance();
		PayService payService = PayService.getInstance();
		if (ParaBusiPayDO.isChkPayerInfo()) {
			if (!StringTool.isNullOrEmpty(payYskPayReqDTO.getAcct())) {
				FactQryAcctInfoReqDTO factQryAcctInfoReqDTO = new FactQryAcctInfoReqDTO();
				FactQryAcctInfoResDTO factQryAcctInfoResDTO = new FactQryAcctInfoResDTO();
				factQryAcctInfoReqDTO.setAcct(payYskPayReqDTO.getAcct());
				factService.callFactQryAcctInfo(factQryAcctInfoReqDTO, factQryAcctInfoResDTO);

				// 是否校验缴费客户名称
				if (ParaBusiPayDO.isChkAcctName()) {
					if (StringTool.isNullOrEmpty(payYskPayReqDTO.getAcctName())) {
						throw PubUtil.getBaseException("80001004", "缴费户名不能为空");
					} else if (!payYskPayReqDTO.getAcctName().equals(factQryAcctInfoResDTO.getAcctName())) {
						throw PubUtil.getBaseException("80001004", "缴费户名不符[" + payYskPayReqDTO.getAcctName() + "]");
					}
				}

				// 允许缴费的账户类型
				String acctType = factQryAcctInfoResDTO.getAcctTp();
				payService.checkAcctTp(acctType);

				// 允许缴费的账户状态
				String acctStat = factQryAcctInfoResDTO.getAcctStat();
				payService.checkAcctStat(acctStat);
			}
		}

		// 校验是否支持该缴费方式
		String payTp = payYskPayReqDTO.getPayTp();
		payService.checkPayMode(payTp);

		bookDO.setPayTp(payYskPayReqDTO.getPayTp());// 缴费类型0-现金1-存折2-卡3-支票4-内部帐
		bookDO.setCurr(payYskPayReqDTO.getCurr());// 币种
		bookDO.setCashRemFlg(payYskPayReqDTO.getCashRemFlg());// 钞汇标志
		bookDO.setTfOutAcct(payYskPayReqDTO.getAcct());// 转出账号
		bookDO.setTfOutAcctName(payYskPayReqDTO.getAcctName());// 转出户名
		bookDO.setWdrMeth(payYskPayReqDTO.getWdrMeth());// 支取方式
		bookDO.setVchTp(payYskPayReqDTO.getVchTp());
		bookDO.setVchNo(payYskPayReqDTO.getVchNo());
		bookDO.setVchDate(payYskPayReqDTO.getVchDate());
		bookDO.setCertTp(payYskPayReqDTO.getCertTp());
		bookDO.setCertNo(payYskPayReqDTO.getCertNo());
		bookDO.setPrtStat("");
		bookDO.setPayNo(payYskPayReqDTO.getPayNo());
		bookDO.setRcptNo(payYskPayReqDTO.getRcptNo());
		bookDO.setBillNo(payYskPayReqDTO.getBillNo());
		bookDO.setCtctPhoneNo(payYskPayReqDTO.getCtctPhoneNo());
		bookDO.setPayDate(payYskPayReqDTO.getPayDate());

		return bookDO;
	}

	/**
	 * 
	 * @param paySglPayReqDTO
	 * @param bookDO
	 */
	public void initSglBookDO(GpmPaySglPayReqDTO paySglPayReqDTO, BookDO bookDO) {

		// 检查银行客户信息
		FActService factService = FActService.getInstance();
		PayService payService = PayService.getInstance();
		if (ParaBusiPayDO.isChkPayerInfo()) {
			if (!StringTool.isNullOrEmpty(paySglPayReqDTO.getAcct())) {
				FactQryAcctInfoReqDTO factQryAcctInfoReqDTO = new FactQryAcctInfoReqDTO();
				FactQryAcctInfoResDTO factQryAcctInfoResDTO = new FactQryAcctInfoResDTO();
				factQryAcctInfoReqDTO.setAcct(paySglPayReqDTO.getAcct());
				factService.callFactQryAcctInfo(factQryAcctInfoReqDTO, factQryAcctInfoResDTO);

				// 是否校验缴费客户名称
				if (ParaBusiPayDO.isChkAcctName()) {
					if (StringTool.isNullOrEmpty(paySglPayReqDTO.getAcctName())) {
						throw PubUtil.getBaseException("80001004", "缴费户名不能为空");
					} else if (!paySglPayReqDTO.getAcctName().equals(factQryAcctInfoResDTO.getAcctName())) {
						throw PubUtil.getBaseException("80001004", "缴费户名不符[" + paySglPayReqDTO.getAcctName() + "]");
					}
				}

				// 允许缴费的账户类型
				String acctType = factQryAcctInfoResDTO.getAcctTp();
				payService.checkAcctTp(acctType);

				// 允许缴费的账户状态
				String acctStat = factQryAcctInfoResDTO.getAcctStat();
				payService.checkAcctStat(acctStat);
			}
		}

		/* 交易类型00-其他01-欠费缴费02-预付款 03-营收款 04-非联网缴费11-单笔代扣12-退款 */
		bookDO.setTranTp(BookDO.TRAN_TP_SGLPAY);
		if (!BookDO.TRAN_TP_BACK.equals(bookDO.getTranTp())) {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_RCV);// 代收付标志"C-代收D-退款"
		} else {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_REFUND);
		}
		// 缴费类型 单笔代扣，默认为卡
		bookDO.setPayTp("2");
		bookDO.setAmt(paySglPayReqDTO.getAmt());// 总金额
		bookDO.setTotAmt(paySglPayReqDTO.getAmt());// 总金额
		bookDO.setTfOutAcct(paySglPayReqDTO.getAcct());// 转出账号
		bookDO.setTfOutAcctName(paySglPayReqDTO.getAcctName());// 转出户名
		bookDO.setPayNo(paySglPayReqDTO.getPayNo());// 缴费号
		bookDO.setReqOrdNo(paySglPayReqDTO.getReqOrdNo());// 请求订单号
		bookDO.setExecEntrNo(paySglPayReqDTO.getExecEntrNo());// 处理单位
	}

	/**
	 * 根据冲正参数配置项检查
	 * 
	 * @param payComnRevsReqDTO
	 * @param bookDO
	 *            流水登记簿实例
	 * @return
	 */
	public BookDO chkOldRevsStat(GpmPayComnRevsReqDTO payComnRevsReqDTO) {

		//报文中必须上送原渠道号，否则不管参数如何配置都只能原渠道进行冲正
		BookDao bookDao = BookDao.getInstance();
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		BookDO bookDO = new BookDO();

		// 不上送:默认取报文头渠道
  		if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigChnlNo())) {
			payComnRevsReqDTO.setOrigChnlNo(CommUtil.trim(SysHeadUtil.getChnlNo()));
		}

		String chlNo = SysHeadUtil.getChnlNo();
		// 是否允许跨行内渠道冲正
		if (!ParaBusiPayDO.isOthChlRevs()) {
			if (!BookDO.INNER_CHNL_NO.equals(chlNo.substring(0, 1))) {//非行内渠道，在不允许跨行内渠道冲正时不允许冲正
				throw PubUtil.getBaseException("80001004", "不允许跨行内渠道冲正");
			} //而行内渠道不管如何都可以进行冲正
		}

		if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigChnlNo())) {
			if(!ParaBusiPayDO.isOthChlRevs()){     // 如果不允许柜面跨渠道冲正，则赋值原渠道号
				payComnRevsReqDTO.setOrigChnlNo(chlNo);
			}
			else{
				if (!BookDO.TERM_CHNL_NO.equals(chlNo)) { // 如果允许柜面跨渠道冲正，但非柜面渠道，则赋值原渠道号
					payComnRevsReqDTO.setOrigChnlNo(chlNo);
				}
			}
		}
		
		// 通过标志/标识 选择冲正方式 1-按原请求方流水 2-按银行响应流水
		if (BookDO.PAY_REVS_PLAT_FLG.equals(payComnRevsReqDTO.getFlg())) {

			// 检查必输信息
			if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigReqSeq())) {
				throw PubUtil.getBaseException("80001004", "原请求流水号不能为空。");
			}
			if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigReqDate())) {
				throw new BaseException("80001004", "原请求日期不能为空。");
			}

			bookDO = bookDao.getBookDO(payComnRevsReqDTO.getOrigReqDate(), payComnRevsReqDTO.getOrigReqSeq(),
					payComnRevsReqDTO.getOrigChnlNo());
		} else if (BookDO.PAY_REVS_RESP_FLG.equals(payComnRevsReqDTO.getFlg())) {

			if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigRespSeq())) {
				throw new BaseException("80001004", "原响应流水号不能为空。");
			}
			if (BookDO.PAY_REVS_RESP_FLG.equals(payComnRevsReqDTO.getFlg())) {
				if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigRespDate())) {
					throw new BaseException("80001004", "原响应日期不能为空。");
				}
			}

			bookDO = bookDao.getRespBookDO(payComnRevsReqDTO.getOrigRespDate(), payComnRevsReqDTO.getOrigRespSeq(),
					payComnRevsReqDTO.getOrigChnlNo());
			
		} else if (BookDO.PAY_REVS_HOST_FLG.equals(payComnRevsReqDTO.getFlg())) {
			// 检查必输信息
			if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigReqSeq())) {
				throw PubUtil.getBaseException("80001004", "原请求流水号不能为空。");
			}
			if (StringTool.isNullOrEmpty(payComnRevsReqDTO.getOrigReqDate())) {
				throw new BaseException("80001004", "原请求日期不能为空。");
			}
			bookDO = bookDao.getHostSeqBookDO(payComnRevsReqDTO.getOrigReqDate(), payComnRevsReqDTO.getOrigReqSeq());
		} else {
			throw new BaseException("80001045", "暂未支持此冲正标识[" + payComnRevsReqDTO.getFlg() + "]冲正");
		}

		if (bookDO == null) {
			throw new BaseException("80001045", "冲正原记录不存在");
		}

		if (bookDO.getSeqTp().equals(BookDO.SEQ_TYPE_ADDED)) {
			throw new BaseException("80001045", "补录交易不能冲正"); // 80001045-冲正已拒绝
		}
		if (bookDO.getStat().equals(BookDO.TRAN_STAT_FAIL)) {
			throw new BaseException("80001045", "明确失败交易不能冲正"); // 80001045-冲正已拒绝
		}
		if (bookDO.getStat().equals(BookDO.TRAN_STAT_REVERSE)) {
			throw new BaseException("80001045", "已冲正交易不能再次冲正"); // 80001045-冲正已拒绝
		}

		// 隔日冲正检查
		if (!ParaBusiPayDO.isNextDayRevs()) {// 不允许隔日冲正
			String orgPlatDate = bookDO.getPlatDate();
			if (!orgPlatDate.equals(CommUtil.trim(PubUtil.getPlatDate()))) {
				throw new BaseException("80001045", "不支持隔日冲正"); // 80001045-冲正已拒绝
			}
		}

		// 冲正检查项
		Set<String> chkSet = ParaBusiPayDO.getChkRevs();
		Iterator<String> it = chkSet.iterator();
		while (it.hasNext()) {
			String chkFlag = it.next();
			if (chkFlag.equals(BookDO.CHK_OLD_PAY_NO)) {// 01-校验与原缴费号一致
				String pay_no = payComnRevsReqDTO.getPayNo(); // 原缴费号
				if (!StringTool.isNullOrEmpty(pay_no)) {
					if (!pay_no.equals(bookDO.getPayNo())) {
						throw new BaseException("80001045", "校验与原缴费号一致失败"); // 80001045-冲正已拒绝
					}
				}
			} else if (chkFlag.equals(BookDO.CHK_OLD_ACCT_NO)) {// 02-校验与原转出账/卡号一致
				String acct_no = payComnRevsReqDTO.getAcct(); // 原缴费账号/卡
				if (!StringTool.isNullOrEmpty(acct_no)) {
					if (!acct_no.equals(bookDO.getTfOutAcct())) {
						throw new BaseException("80001045", "校验与原转出账/卡号一致失败"); // 80001045-冲正已拒绝
					}
				}
			} else if (chkFlag.equals(BookDO.CHK_OLD_TOT_AMT)) {// 03-校验与原缴费金额一致
				double amt = payComnRevsReqDTO.getTotAmt(); // 原缴费金额
				if (Double.doubleToLongBits(amt) != Double.doubleToLongBits(0)) {// 金额非0时校验
					if (Double.doubleToLongBits(amt) != Double.doubleToLongBits(bookDO.getTotAmt())) {
						throw new BaseException("80001045", "校验与原缴费金额一致失败"); // 80001045-冲正已拒绝
					}
				}
			} else if (chkFlag.equals(BookDO.CHK_OLD_TRAN_BRCH)) {// 04-校验与原交易机构一致
				//冲正交易发起渠道为柜面，且原交易渠道不是柜面，不检查发起机构
				if(!bookDO.getChnlNo().equals(chlNo) && BookDO.TERM_CHNL_NO.equals(chlNo)){ 
					continue;
				}
				String brch = CommUtil.trim((String) gpmPub.getValue("BRCH")); // 原机构
				if (!StringTool.isNullOrEmpty(brch)) {
					if (!brch.equals(bookDO.getBrch())) {
						throw new BaseException("80001045", "校验与原交易机构一致失败"); // 80001045-冲正已拒绝
					}
				}
			} else if (chkFlag.equals(BookDO.CHK_OLD_TRAN_TELLER)) {// 校验与原交易柜面一致
				//冲正交易发起渠道为柜面，且原交易渠道不是柜面，不检查发起柜员
				if(!bookDO.getChnlNo().equals(chlNo) && BookDO.TERM_CHNL_NO.equals(chlNo)){ 
					continue;
				}
				String tellerNo = CommUtil.trim((String) gpmPub.getValue("TLR_NO")); // 原机构
				if (!StringTool.isNullOrEmpty(tellerNo)) {
					if (!tellerNo.equals(bookDO.getTlrNo())) {
						throw new BaseException("80001045", "校验与原交易柜员一致失败"); // 80001045-冲正已拒绝
					}
				}
			}
		}
		return bookDO;

	}

	/**
	 * 退款检查
	 * 
	 * @param payComnRevsReqDTO
	 * @param bookDO
	 *            流水登记簿实例
	 */
	public BookDO chkBookBackCond(GpmPayRefundReqDTO payRefundReqDTO) {

		BookDao bookDao = BookDao.getInstance();

		// 获取报文头渠道
		BookDO bookDO = bookDao.getRespBookDO(payRefundReqDTO.getOrigTranDate(),
				payRefundReqDTO.getOrigTranSeq(), SysHeadUtil.getChnlNo());
		if (bookDO == null) {
			throw new BaseException("80001004", "未找到原交易");
		}

		bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_REFUND);
		// 状态
		if (!BookDO.TRAN_STAT_SUCC.equals(bookDO.getStat())) {
			throw new BaseException("80001004", "校验原交易状态失败");
		}
		// 对账状态检查
		if (!BookDO.CHK_STAT_TODO.equals(bookDO.getChkStat())) {
			throw new BaseException("80001004", "原交易已对账，无法退款");
		}
		// 退款金额检查，支持部分退款
		if (payRefundReqDTO.getTotAmt() - bookDO.getTotAmt()  > 0.00005 ) {
			throw new BaseException("80001004", "校验原退款金额失败");
		}

		return bookDO;
	}

	/**
	 * 更新补登缴费信息资料
	 * 
	 * @throws Exception
	 */
	public void gpmQryRegBook(GpmQryRegBookReqDTO qryRegBookReqDTO) throws Exception {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "补登缴费信息资料开始...");

		BookService bookService = BookService.getInstance();
		BookAuxService bookAuxService = BookAuxService.getInstance();

		// 登记簿流水赋值
		BookDO bookDO = bookService.initRegBookDO(qryRegBookReqDTO);
		BookAuxDO bookAuxDO = bookAuxService.initBookAuxDO();

		switch (qryRegBookReqDTO.getOperTp()) {
		case BookDO.REG_BOOK_OPER_TP_ADD: // 00-新增
			bookService.regAddBook(bookDO, bookAuxDO);
			break;
		case BookDO.REG_BOOK_OPER_TP_MOD: // 01-修改
			bookService.regUptBook(qryRegBookReqDTO, bookDO, bookAuxDO);
			break;
		default:
			throw PubUtil.getBaseException("80001004", "不能识别的操作类型[" + qryRegBookReqDTO.getOperTp() + "]"); // 80001004检查项错
		}

		TrcLog.info(logFile, "补登缴费信息资料结束");
	}

	/**
	 * 更新补登缴费信息复制处理
	 * 
	 * @throws Exception
	 */
	public BookDO initRegBookDO(GpmQryRegBookReqDTO qryRegBookReqDTO) throws Exception {
		String logFile = PubUtil.getLogFile();
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();

		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输入数据对象[" + inElemName + "]");
		// 取通用缴费模型公共域
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");

		BookService bookService = BookService.getInstance();
		// 登记簿流水赋值
		BookDO bookDO = bookService.initBookDO();

		bookDO.setTranTp(qryRegBookReqDTO.getBusiTp());
		bookDO.setSumDesc(qryRegBookReqDTO.getSumDesc()); // 摘要描述
		bookDO.setAmt(qryRegBookReqDTO.getAmt()); // 缴费金额
		bookDO.setLateFeeAmt(qryRegBookReqDTO.getLateFeeAmt()); // 滞纳金
		bookDO.setFeeAmt(qryRegBookReqDTO.getFeeAmt()); // 手续费
		bookDO.setTotAmt(qryRegBookReqDTO.getTotAmt()); // 应缴金额（总金额）
		bookDO.setCurr(qryRegBookReqDTO.getCurr()); // 币种
		bookDO.setSeqTp(BookDO.SEQ_TYPE_ADDED); // 流水类型 00-补录流水
		bookDO.setPayNo(qryRegBookReqDTO.getPayNo()); // 缴费号
		bookDO.setRcptNo(qryRegBookReqDTO.getRcptNo()); // 收据号
		bookDO.setBillNo(qryRegBookReqDTO.getBillNo()); // 发票号码
		bookDO.setVchDate(qryRegBookReqDTO.getVchDate()); // 凭证日期
		if (qryRegBookReqDTO.getPayDate().isEmpty()) {
			bookDO.setPayDate((String) gpmPub.getValue("PLAT_DATE")); // 缴费日期
		} else {
			bookDO.setPayDate(qryRegBookReqDTO.getPayDate()); // 缴费日期
		}
		if (qryRegBookReqDTO.getClrDate().isEmpty()) {
			bookDO.setClrDate((String) gpmPub.getValue("PLAT_DATE")); // 清算日期
		} else {
			bookDO.setClrDate(qryRegBookReqDTO.getClrDate()); // 清算日期
		}
		bookDO.setRespDate((String) gpmPub.getValue("PLAT_DATE")); // 响应日期
		bookDO.setRespSeq((String) gpmPub.getValue("RESP_SEQ")); // 响应流水
		bookDO.setCtctPhoneNo(qryRegBookReqDTO.getCtctPhoneNo()); // 客户联系电话80
		bookDO.setExecEntrNo(qryRegBookReqDTO.getExecEntrNo()); // 标志/执收单位代码
		bookDO.setExecEntrName(qryRegBookReqDTO.getExecEntrName()); // 备注/执收单位名称
		bookDO.setAddr(qryRegBookReqDTO.getAddr()); // 地址
		bookDO.setPayTp(qryRegBookReqDTO.getPayTp()); // 缴费方式
		bookDO.setTfOutAcct(qryRegBookReqDTO.getAcct()); // 转出账户
		bookDO.setTfOutAcctName(qryRegBookReqDTO.getAcctName()); // 户名
		bookDO.setTfOutBank(qryRegBookReqDTO.getBank()); // 账户行号

		// 从线程共享MAP取出参数对象。
		String subEntrNo = CommUtil.trim((String)gpmPub.getValue("SUB_ENTR_NO"));//子单位编号
		ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO(subEntrNo);
		bookDO.setTfInAcct(paraEntrDO.getEntrAcct()); // 代理单位账户
		bookDO.setTfInAcctName(paraEntrDO.getEntrAcctName()); // 代理单位户名
		if (bookDO.getTfInAcct().isEmpty()) {
			throw PubUtil.getBaseException("20000000", "从参数设置中获取代理单位账号或过渡账号为空"); // 20000000通用系统错误
		}
		bookDO.setSumCode(qryRegBookReqDTO.getSumCode()); // 摘要码
		bookDO.setVchTp(qryRegBookReqDTO.getVchTp()); // 凭证类型
		bookDO.setVchNo(qryRegBookReqDTO.getVchNo()); // 凭证号码
		bookDO.setCertTp(qryRegBookReqDTO.getCertTp()); // 证件类型
		bookDO.setCertNo(qryRegBookReqDTO.getCertNo()); // 证件号码
		bookDO.setAgentPayeePayFlg(qryRegBookReqDTO.getAgentPayeePayFlg()); // 代收付标志
		bookDO.setWdrMeth(qryRegBookReqDTO.getWdrMeth()); // 支付方式
		bookDO.setCashRemFlg(qryRegBookReqDTO.getCashRemFlg()); // 钞汇标志
		bookDO.setCustName(qryRegBookReqDTO.getCustName()); // 客户名称
		bookDO.setMartngPerName(qryRegBookReqDTO.getMartngPerName()); // 单位经办人
		bookDO.setShortRmrk(qryRegBookReqDTO.getShortRmrk()); // 备注
		bookDO.setPrtStat(BookDO.HAND_TYPE_TODO); // 打印标志 01-已打印

		// 基本输入检查
		if (bookDO.getBusiNo().isEmpty()) {
			throw PubUtil.getBaseException("80001004", "业务编号必须输入"); // 80001004检查项错
		}
		if (bookDO.getAmt() < 1E-5) {
			throw PubUtil.getBaseException("80001004", "缴费金额必须输入且必须大于0.00"); // 80001004检查项错
		}
		if (bookDO.getTotAmt() < 1E-5) {
			throw PubUtil.getBaseException("80001004", "应缴金额（总金额）必须输入且必须大于0.00"); // 80001004检查项错
		}
		if (bookDO.getExecEntrNo().isEmpty()) {
			throw PubUtil.getBaseException("80001004", "缴费单位必须输入"); // 80001004检查项错
		}
		if (bookDO.getPayTp().isEmpty()) {
			throw PubUtil.getBaseException("80001004", "缴费方式必须输入"); // 80001004检查项错
		}
		if (qryRegBookReqDTO.getOrigTranSeq().isEmpty()) {
			throw PubUtil.getBaseException("80001004", "原交易流水必须输入"); // 80001004检查项错
		}

		TrcLog.log(logFile, "构造登记簿DO对象：" + bookDO);
		return bookDO;
	}

	/**
	 * 补登新增缴费信息资料
	 * @throws Exception 
	 */
	public void regAddBook(BookDO bookDO, BookAuxDO bookAuxDO) throws Exception {

		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "BookService.regAddBook()开始...");

		// 插入登记簿
		BookDao bookDao = BookDao.getInstance();
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();
		bookDao.insertBook(bookDO);
		bookAuxDao.insertBookAux(bookAuxDO);

		TrcLog.info(logFile, "BookService.regAddBook()成功结束");
	}

	/**
	 * 补登更新缴费信息资料
	 */
	public void regUptBook(GpmQryRegBookReqDTO qryRegBookReqDTO, BookDO bookDO,
			BookAuxDO bookAuxDO) {

		String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "BookService.regUptBook()开始...");

		// 更新操作的检查
		if (qryRegBookReqDTO.getOrigTranDate().isEmpty()) {
			String origTxWholeSeq = bookDO.getWholeSeq();
			String origTxDate = origTxWholeSeq.substring(0, 8);
			qryRegBookReqDTO.setOrigTranDate(origTxDate);
		}

		// 从登记簿查询
		ElemUtil.delete("T_GPM_BOOK_WHERE");
		ElemUtil.put("T_GPM_BOOK_WHERE[0].RESP_DATE", qryRegBookReqDTO.getOrigTranDate());
		ElemUtil.put("T_GPM_BOOK_WHERE[0].RESP_SEQ", qryRegBookReqDTO.getOrigTranSeq());
		String tabName = "T_GPM_BOOK";
		IBaseDos dos = GpmUtil.getIBaseDos();
		int rec = dos.selectOne(tabName, "T_GPM_BOOK", "T_GPM_BOOK_WHERE");
		if (rec <= 0) { // 如果没有找到记录，从登记簿历史表查询
			tabName = "T_GPM_BOOK_HIST";
			rec = dos.selectOne(tabName, "T_GPM_BOOK", "T_GPM_BOOK_WHERE");
		}
		if (rec <= 0) {
			throw PubUtil.getBaseException("20000000", "缴费流水信息不存在。"); // 20000000通用系统错误
		}
		BookDO oldBookDO = new BookDO(0);
		switch (oldBookDO.getSeqTp()) {
		case BookDO.SEQ_TYPE_NORMAL: // 00-正常流水
			// 正常，继续向下执行
			break;
		case BookDO.SEQ_TYPE_ADDED: // 01-补录流水
			// 正常，继续向下执行
			break;
		case BookDO.SEQ_TYPE_DISABLED: // 02-无效流水
			throw PubUtil.getBaseException("80001042"); // 80001042已删除流水不能再打印
		default:
			throw PubUtil.getBaseException("20000000", "不可识别的流水类型[" + oldBookDO.getSeqTp() + "]。"); // 20000000通用系统错误
		}
		bookDO.setPlatDate(oldBookDO.getPlatDate()); // 平台日期 不变
		bookDO.setPlatSeq(oldBookDO.getPlatSeq()); // 平台流水 不变
		bookDO.setRespDate(oldBookDO.getRespDate()); // 应答日期 不变
		bookDO.setRespSeq(oldBookDO.getRespSeq()); // 应答流水 不变

		// 更新登记簿
		BookDao bookDao = BookDao.getInstance();
		bookDao.updateBook(bookDO);

		// 从辅助登记簿查询
		ElemUtil.delete("T_GPM_BOOK_AUX_WHERE");
		ElemUtil.put("T_GPM_BOOK_AUX_WHERE[0].PLAT_DATE", bookDO.getPlatDate());
		ElemUtil.put("T_GPM_BOOK_AUX_WHERE[0].PLAT_SEQ", bookDO.getPlatSeq());
		tabName = "T_GPM_BOOK_AUX";
		rec = dos.selectOne(tabName, "T_GPM_BOOK_AUX", "T_GPM_BOOK_AUX_WHERE");
		if (rec <= 0) { // 如果没有找到记录，从辅助登记簿历史表查询
			tabName = "T_GPM_BOOK_AUX_HIST";
			rec = dos.selectOne(tabName, "T_GPM_BOOK_AUX", "T_GPM_BOOK_AUX_WHERE");
		}
		if (rec <= 0) {
			throw PubUtil.getBaseException("20000000", "缴费流水辅助信息不存在。"); // 20000000通用系统错误
		}
		bookAuxDO.setPlatDate(bookDO.getPlatDate()); // 平台日期 不变
		bookAuxDO.setPlatSeq(bookDO.getPlatSeq()); // 平台流水 不变

		// 更新辅助登记簿
		BookAuxDao bookAuxDao = BookAuxDao.getInstance();
		bookAuxDao.updateBookAux(bookAuxDO);

		TrcLog.info(logFile, "BookService.regUptBook()成功结束");
	}

	/**
	 * 删除补登缴费信息资料
	 */
	public void gpmQryDelBook(GpmQryDelBookReqDTO gpmQryDelBookReq,
			GpmQryDelBookResDTO gpmQryDelBookRes) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "流水状态检查开始......");

		CompSDO fpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");

		// 拿到对象下的属性值
		String orgnTxnSeq = gpmQryDelBookReq.getOrigTranSeq(); // 原交易流水号
		String orgnTxnDt = gpmQryDelBookReq.getOrigTranDate(); // 原交易日期

		// 基本输入检查
		if (StringTool.isNullOrEmpty(orgnTxnSeq)) {
			throw PubUtil.getBaseException("80001004", "[原交易日期]必须输入");
		}
		if (StringTool.isNullOrEmpty(orgnTxnDt)) {
			throw PubUtil.getBaseException("80001004", "[原交易流水号]必须输入");
		}
		BookDao bookDao = BookDao.getInstance();
		String tableName = bookDao.qryDelBook(gpmQryDelBookReq);
		BookDO bookDO = new BookDO(0);

		if (bookDO.getSeqTp() != null && BookDO.SEQ_TYPE_DISABLED.equals(bookDO.getSeqTp())) {
			throw PubUtil.getBaseException("80001004", "已删除流水不能删除");
		}
		if (bookDO.getSeqTp() != null && BookDO.SEQ_TYPE_NORMAL.equals(bookDO.getSeqTp())) {
			throw PubUtil.getBaseException("80001004", "正常流水不能删除");
		}
		if (bookDO.getBrch() != null && !fpmPub.getValue("BRCH").equals(bookDO.getBrch())) {
			TrcLog.info(logFile, "流水状态检查开始......" + bookDO.getBrch() + "...." + fpmPub.getValue("BRCH"));
			throw PubUtil.getBaseException("80001004", "非本机构柜员不能做更新操作");
		}

		// 补录已打印不能删除
		if (bookDO.getSeqTp() != null && BookDO.SEQ_TYPE_ADDED.equals(bookDO.getSeqTp())
				&& bookDO.getPrtStat() != null && BookDO.HAND_TYPE_DONE.equals(bookDO.getPrtStat())) {
			throw PubUtil.getBaseException("80001004", "补录已打印流水不能删除");
		}

		bookDO.setSeqTp(BookDO.SEQ_TYPE_DISABLED); // 更改状态

		// 更新流水登记簿
		bookDao.updateQryDelBook(bookDO, tableName);

		DBUtil.commit();

		// 返回值赋值
		gpmQryDelBookRes.setRespDate(bookDO.getRespDate());
		gpmQryDelBookRes.setRespSeq(bookDO.getRespSeq());
		gpmQryDelBookRes.setRespTime(DateTool.getCurTime());
	}

	/**
	 * 订单执行信息情况查询
	 * 
	 * @param qryBankStatByOrdNoReqDTO
	 * @param qryBankStatByOrdNoResDTO
	 */
	public void gpmQryBankStatByOrdNo(GpmQryBankStatByOrdNoReqDTO qryBankStatByOrdNoReqDTO,
			GpmQryBankStatByOrdNoResDTO qryBankStatByOrdNoResDTO) {

		BookDao bookDao = BookDao.getInstance();
		BookDO bookDO = new BookDO();
		CompSDO gpmPub = ElemUtil.getRootSDO("GPM_PUB");
		String busiNo = (String) gpmPub.getValue("BUSI_NO");
		bookDO = bookDao.getOrderNoBook(qryBankStatByOrdNoReqDTO.getOrdNo(), busiNo,qryBankStatByOrdNoReqDTO.getPayNo());
		if (bookDO == null) {
			throw PubUtil.getBaseException("80001004", "查询无记录");
		}
		// 返回报文
		qryBankStatByOrdNoResDTO.setRespOrdNo(bookDO.getRespOrdNo());
		if (bookDO.getStat().equals(GpmQryBankStatByOrdNoResDTO.TRANSACTION_SUCC_STAT)) {
			qryBankStatByOrdNoResDTO.setTranStat("00");
		} else if (bookDO.getStat().equals(GpmQryBankStatByOrdNoResDTO.TRANSACTION_FAIL_STAT)) {
			qryBankStatByOrdNoResDTO.setTranStat("01");
		} else {
			qryBankStatByOrdNoResDTO.setTranStat("02");
		}
		qryBankStatByOrdNoResDTO.setRetCode(bookDO.getRetCode());
		qryBankStatByOrdNoResDTO.setRetMsg(bookDO.getRetMsg());
	}
	/**
	 * 本地缴费流水列表查询处理
	 * 
	 * @param qryListReqDTO
	 * @param qryListResDTO
	 * @param sqlName
	 * @throws Exception
	 */
	public void gpmQryBookListProc(GpmQryBookListReqDTO qryListReqDTO, GpmQryBookListResDTO qryListResDTO, String sqlName) throws Exception {
		
		String logFile = PubUtil.getLogFile();
		
		if (ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].TOT_NUM").toString().equals("0")) {
			throw new BaseException("80001014", ",登记簿无记录");
		}
		// 汇总信息赋值
		qryListResDTO.setTotNum((long) (ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].TOT_NUM")));
		if (qryListResDTO.getTotNum() == 0) {
			qryListResDTO.setSuccTotNum(0);
			qryListResDTO.setSuccAmt(0);
			qryListResDTO.setFailTotNum(0);
			qryListResDTO.setFailAmt(0);
			qryListResDTO.setRevsTotNum(0);
			qryListResDTO.setRevsTotAmt(0);
		} else {
			qryListResDTO.setSuccTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].SUCC_TOT_NUM"));
			qryListResDTO.setSuccAmt((double) ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].SUCC_TOT_AMT"));
			qryListResDTO.setFailTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].FAIL_TOT_NUM"));
			qryListResDTO.setFailAmt((double) ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].FAIL_TOT_AMT"));
			qryListResDTO.setRevsTotNum((long) ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].REVS_TOT_NUM"));
			qryListResDTO.setRevsTotAmt((double) ElemUtil.trimElem("T_GPM_BOOK_STATS_LIST[0].REVS_TOT_AMT"));
		}
		TrcLog.info(logFile,
				" TotNum=[" + qryListResDTO.getTotNum() + "]," + "SuccTotNum=[" + qryListResDTO.getSuccTotNum() + "],"
						+ "SuccAmt=[" + qryListResDTO.getSuccAmt() + "]," + "FailTotNum=["
						+ qryListResDTO.getFailTotNum() + "]," + "FailAmt=[" + qryListResDTO.getFailAmt() + "],"
						+ "RevsTotNum=[" + qryListResDTO.getRevsTotNum() + "]," + "RevsTotAmt=["
						+ qryListResDTO.getRevsTotAmt() + "]");

		// 返回标志为文件时
		String respFileFlg = qryListReqDTO.getRespFileFlg();
		String fileSvrTp = qryListReqDTO.getFileSvrTp();
		if (GpmQryBookListReqDTO.RESP_FILE_FLG_Y.equals(respFileFlg)
				|| StringTool.isNullOrEmpty(respFileFlg)) {
			// 生产文件
			FileDTO fileDTO = fileQryBook(sqlName, qryListResDTO);

			// 发送文件到传输组件
			// 1-上传
			// 2-上传+推送
			// 3-上传+推送+转换
			if (GpmQryBookListReqDTO.FILE_SVR_TP_1.equals(fileSvrTp)||GpmQryBookListReqDTO.FILE_SVR_TP_2.equals(fileSvrTp)||GpmQryBookListReqDTO.FILE_SVR_TP_3.equals(fileSvrTp)) {
				FileTransUtil.uploadAndPushFile(fileDTO.getFileName(), fileSvrTp);
			}else{
				throw new BaseException("80001004", "不支持该文件传输标志");
			}

			// 返回文件名文件路径
			qryListResDTO.setFileName(fileDTO.getFileName()); // 文件名
			qryListResDTO.setFilePath(fileDTO.getRmtFilePath());// 文件路径
		}
		// 返回标志为报文时
		else if (GpmQryBookListReqDTO.RESP_FILE_FLG_N.equals(respFileFlg)) {
			qryListResDTO.getTotNum();
			qryListResDTO.getSuccTotNum();
			qryListResDTO.getSuccAmt();
			qryListResDTO.getFailTotNum();
			qryListResDTO.getFailAmt();
			qryListResDTO.getRevsTotNum();
			qryListResDTO.getRevsTotAmt();

			TrcLog.info(logFile,
					" TotNum=[" + qryListResDTO.getTotNum() + "]," + "SuccTotNum=[" + qryListResDTO.getSuccTotNum()
							+ "]," + "SuccAmt=[" + qryListResDTO.getSuccAmt() + "]," + "FailTotNum=["
							+ qryListResDTO.getFailTotNum() + "]," + "FailAmt=[" + qryListResDTO.getFailAmt() + "],"
							+ "RevsTotNum=[" + qryListResDTO.getRevsTotNum() + "]," + "RevsTotAmt=["
							+ qryListResDTO.getRevsTotAmt() + "]");
			// 循环体
			List<GpmQryBookListResLISTDTO> qryBookListResDTOList = new ArrayList<GpmQryBookListResLISTDTO>();
			int i = 0;
			while (JDBCTool.next(sqlName)) {
				BookDO bookDO = new BookDO(i);
				i++;
				GpmQryBookListResLISTDTO qryBookListResListDTO = new GpmQryBookListResLISTDTO();
				qryBookListResDTOList.add(qryBookListResListDTO);
				qryBookListResListDTO.setBusiNo(bookDO.getBusiNo());
				qryBookListResListDTO.setBusiName(bookDO.getBusiName());
				qryBookListResListDTO.setEntrNo(bookDO.getEntrNo());
				qryBookListResListDTO.setEntrName(bookDO.getEntrName());
				qryBookListResListDTO.setChnlNo(bookDO.getChnlNo());
				qryBookListResListDTO.setRespDate(bookDO.getRespDate());
				qryBookListResListDTO.setRespTime(bookDO.getReqTime());   //跟张伟军确认过
				qryBookListResListDTO.setRespSeq(bookDO.getRespSeq());
				qryBookListResListDTO.setTranStat(bookDO.getStat());
				qryBookListResListDTO.setPayTp(bookDO.getPayTp());
				qryBookListResListDTO.setPayNo(bookDO.getPayNo());
				qryBookListResListDTO.setCustName(bookDO.getCustName());
				qryBookListResListDTO.setAmt(bookDO.getAmt());
				qryBookListResListDTO.setTfOutAcct(bookDO.getTfOutAcct());
				qryBookListResListDTO.setTfOutAcctName(bookDO.getTfOutAcctName());
				qryBookListResListDTO.setTfInAcct(bookDO.getTfInAcct());
				qryBookListResListDTO.setTfInAcctName(bookDO.getTfInAcctName());
				qryBookListResListDTO.setBrch(bookDO.getBrch());
				qryBookListResListDTO.setTlrNo(bookDO.getTlrNo());
				qryBookListResListDTO.setPrctlAmt(bookDO.getTotAmt());
				qryBookListResListDTO.setExecEntrNo(bookDO.getExecEntrNo());
				qryBookListResListDTO.setTranTp(bookDO.getTranTp());
			}
			qryListResDTO.setListRes(qryBookListResDTOList);
		} else {
			throw new BaseException("80001004", "暂不支持该功能选项");
		}
		
	}
	/**
	 * 本地缴费流水列表查询
	 * 
	 * @param qryListReqDTO
	 * @param qryListResDTO
	 * @throws Exception
	 */
	public void gpmQryBookList(GpmQryBookListReqDTO qryListReqDTO, GpmQryBookListResDTO qryListResDTO)
			throws Exception {

//		String logFile = PubUtil.getLogFile();

		// 获取本地查询信息列表
		BookDao bookDao = BookDao.getInstance();
		String sqlName = bookDao.listBook(qryListReqDTO);
		
		gpmQryBookListProc(qryListReqDTO, qryListResDTO, sqlName);
		
	}

	// 本地缴费明细文件
	public FileDTO fileQryBook(String sqlName, GpmQryBookListResDTO qryListResDTO) throws Exception {

		final String MARK_SPLIT = "&#$"; // 标题、数据分隔符
		String logFile = PubUtil.getLogFile();

		// 产生文件名
		FileService fileServ = FileService.getInstance();
		BookBusiElemDao bookBusiElemDao = BookBusiElemDao.getInstance();
		BookBusiElemDO bookBusiElemDO = new BookBusiElemDO();
		File file = fileServ.getFile();
		TrcLog.info(logFile, "写文件：" + file);

		// 文件操作
		TrcLog.info(logFile,
				" TotNum=[" + qryListResDTO.getTotNum() + "]," + "SuccTotNum=[" + qryListResDTO.getSuccTotNum() + "],"
						+ "SuccAmt=[" + qryListResDTO.getSuccAmt() + "]," + "FailTotNum=["
						+ qryListResDTO.getFailTotNum() + "]," + "FailAmt=[" + qryListResDTO.getFailAmt() + "],"
						+ "RevsTotNum=[" + qryListResDTO.getRevsTotNum() + "]," + "RevsTotAmt=["
						+ qryListResDTO.getRevsTotAmt() + "]");
		BufferedWriter bw = null;
		int iSeq = 1;
		try {
			// 创建文件,全量返回
			bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));

			bw.write(qryListResDTO.getTotNum() + "");// 总笔数
			bw.write(MARK_SPLIT);

			bw.write(qryListResDTO.getSuccTotNum() + "");// 成功总笔数
			bw.write(MARK_SPLIT);

			bw.write(String.format("%.2f", qryListResDTO.getSuccAmt()) + "");// 成功金额
			bw.write(MARK_SPLIT);

			bw.write(qryListResDTO.getFailTotNum() + "");// 失败总笔数
			bw.write(MARK_SPLIT);

			bw.write(String.format("%.2f",qryListResDTO.getFailAmt()) + "");// 失败金额
			bw.write(MARK_SPLIT);

			bw.write(qryListResDTO.getRevsTotNum() + "");// 已冲正总笔数
			bw.write(MARK_SPLIT);

			bw.write(String.format("%.2f",qryListResDTO.getRevsTotAmt()) + "");// 已冲正总金额
			bw.write(MARK_SPLIT);
			bw.newLine();

			int i = 0;
			while (JDBCTool.next(sqlName)) {

				BookDO bookDO = new BookDO(i);
				i++;
				this.bookListToFile(bw, bookDO);
				// 将登记簿业务要素表内容拼接在登记簿后
				bookBusiElemDO.setPlatDate(bookDO.getPlatDate());
				bookBusiElemDO.setPlatSeq(bookDO.getPlatSeq());
				ObjectMapper mapper = new ObjectMapper();
				Map<String, Object> jsonMap = new HashMap<String, Object>();

				List<BookBusiElemDO> bookBusiElemList = bookBusiElemDao.listBookBusiElemDO(bookBusiElemDO);

				for (int j=0; j<bookBusiElemList.size(); j++) {
					BookBusiElemDO bookBusiElemNewDO = bookBusiElemList.get(j);
					jsonMap.put(bookBusiElemNewDO.getElemKey(), bookBusiElemNewDO.getElemKv());
				}

				String strPub = mapper.writeValueAsString(jsonMap);
				bw.write(GpmUtil.replaceBlank(strPub)); // 登记簿全字段
				TrcLog.info(logFile, "写文件：" + strPub);

				bw.write(MARK_SPLIT);
				bw.newLine();
				iSeq++;
			}
			bw.close();
			bw = null;
		} catch (IOException ex) {
			throw PubUtil.getBaseException("20000000", ex, "文件操作异常，" + ex); // 20000000通用系统错误
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (IOException ex) {
				throw PubUtil.getBaseException("20000000", ex, "文件操作异常，" + ex); // 20000000通用系统错误
			}
		}

		FileDTO fileDTO = new FileDTO();
		fileDTO.setFileName(file.getName());
		fileDTO.setSubFilePath(file.getParent());
		fileDTO.setTotNum(iSeq);

		return fileDTO;
	}

	private void bookListToFile(BufferedWriter bw, BookDO bookDO) throws Exception {

		final String MARK_SPLIT = "&#$";
		bw.write(bookDO.getPlatDate()); // 平台日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPlatSeq()); // 平台流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTntNo()); // 租户号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getNodeNo()); // 节点号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getSysDt()); // 系统日期时间
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getWholeSeq()); // 全局流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqSys()); // 请求系统号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqDate()); // 请求日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqSeq()); // 请求流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqPlatSeq()); // 请求平台流水
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqOrdNo()); // 请求订单号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqTime()); // 请求时间
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getRespDate()); // 响应日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getRespSeq()); // 响应流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getHostDate()); // 主机日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getHostSeq()); // 主机流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getHostStat()); // 主机状态
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getOthDate()); // 第三方日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getOthSeq()); // 第三方流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getOthStat()); // 第三方状态
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getChnlNo()); // 渠道号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getLegaNo()); // 法人号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTranCode()); // 交易码
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBusiTp()); // 业务类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBusiNo()); // 业务编号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBusiName()); // 业务名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getEntrNo()); // 单位编号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getEntrName()); // 单位名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTermNo()); // 终端号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTlrNo()); // 柜员号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBrch()); // 机构
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAuthTlrNo()); // 授权柜员
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAuthBrch()); // 授权机构
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getInsptTlrNo()); // 复核员
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReptBrch()); // 复核机构
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTranTp()); // 交易类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPayTpName()); // 缴费类型名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAgentPayeePayFlg()); // 代收付标志
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getRcvSndFlg()); // 往来标志
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getSeqTp()); // 流水类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getStat()); // 状态
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getRetCode()); // 返回码
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getRetMsg()); // 返回信息
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getChkFlg()); // 对账标志
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getClrDate()); // 清算日期、清理日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getChkStat()); // 对账状态
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getErrTp()); // 差错类型
		bw.write(MARK_SPLIT);
		bw.write(String.format("%.2f",bookDO.getAmt()) + ""); // 金额
		bw.write(MARK_SPLIT);
		bw.write(String.format("%.2f",bookDO.getLateFeeAmt()) + ""); // 滞纳金
		bw.write(MARK_SPLIT);
		bw.write(String.format("%.2f",bookDO.getFeeAmt()) + ""); // 手续费金额
		bw.write(MARK_SPLIT);
		bw.write(String.format("%.2f",bookDO.getTotAmt()) + ""); // 总金额
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPayTp()); // 缴费类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCurr()); // 币种
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCashRemFlg()); // 钞汇标志
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfOutAcct()); // 转出账户
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfOutAcctName()); // 转出账户名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfOutBank()); // 转出行号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfInAcct()); // 转入账户
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfInAcctName()); // 转入账户名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfInBank()); // 转入银行行号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getWdrMeth()); // 支取方式
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getVchTp()); // 凭证类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getVchNo()); // 凭证号码
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getVchDate()); // 凭证日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCertTp()); // 证件类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCertNo()); // 证件号码
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getSumCode()); // 摘要代码
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPrtStat()); // 打印状态
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPayNo()); // 缴费号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getOweMonth()); // 欠费月份
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getFeeProjNum() + ""); // 收费项条数
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAgentName()); // 代理人名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getRcptNo()); // 收据号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBillNo()); // 票据号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCustNo()); // 客户号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCustName()); // 客户名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getMartngPerName()); // 营销人员名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getCtctPhoneNo()); // 联系电话
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getExecEntrNo()); // 执行单位代码
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getExecEntrName()); // 执行单位名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAddr()); // 地址
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPostEcd()); // 邮编
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getEmailAddr()); // 邮箱地址
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getSumDesc()); // 摘要描述
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPayDate()); // 缴费日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getOneExpdRmrk()); // 扩展字段一
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTwoExpdRmrk()); // 扩展字段二
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getThreeExpdRmrk()); // 扩展字段三
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getShortRmrk()); // 短备注
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getMidRmrk()); // 中备注
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getLongRmrk()); // 长备注
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getDac()); // DAC
		bw.write(MARK_SPLIT);

	}

	/**
	 * 登记簿明细查询
	 * 
	 * @param qryDtlReqDTO
	 * @param qryDtlResDTO
	 * @throws Exception
	 */
	public void gpmQryBookDtl(GpmQryBookDtlReqDTO qryDtlReqDTO, GpmQryBookDtlResDTO qryDtlResDTO)
			throws Exception {

		String logFile = PubUtil.getLogFile();

		BookDao bookDao = BookDao.getInstance();
		TrcLog.info(logFile, "构造bookDao成功");
		BookDO bookDO = new BookDO();
		TrcLog.info(logFile,
				"ReqSeq=[" + qryDtlReqDTO.getRespSeq() + "]" + ",ChnlNo=[" + qryDtlReqDTO.getChnlNo() + "]");
		// 通过标志/标识 选择冲正方式 1-按原请求方流水 2-按银行响应流水
		if (BookDO.PAY_REVS_PLAT_FLG.equals(qryDtlReqDTO.getFlg())) {
			// 检查必输信息
			if (StringTool.isNullOrEmpty(qryDtlReqDTO.getOrigReqSeq())) {
				throw PubUtil.getBaseException("80001004", "原请求流水号不能为空。");
			}
			if (StringTool.isNullOrEmpty(qryDtlReqDTO.getOrigReqDate())) {
				throw new BaseException("80001004", "原请求日期不能为空。");
			}
			bookDO = bookDao.getBookDO(qryDtlReqDTO.getOrigReqDate(), qryDtlReqDTO.getOrigReqSeq(),
					qryDtlReqDTO.getChnlNo());
		} else {
			if (StringTool.isNullOrEmpty(qryDtlReqDTO.getRespSeq())) {
				throw new BaseException("80001004", "原响应流水号不能为空。");
			}
			bookDO = bookDao.getRespBookDO(qryDtlReqDTO.getRespDate(), qryDtlReqDTO.getRespSeq(),
					qryDtlReqDTO.getChnlNo());
		}
		if (bookDO == null) {
			throw new BaseException("80001014", "T_GPM_BOOK");
		}
		// 返回响应的数据元素
		qryDtlResDTO.setPlatDate(bookDO.getPlatDate());// 平台日期
		qryDtlResDTO.setPlatSeq(bookDO.getPlatSeq());// 平台流水号
		qryDtlResDTO.setTntNo(bookDO.getTntNo());// 租户号
		qryDtlResDTO.setNodeNo(bookDO.getNodeNo());// 节点号
		qryDtlResDTO.setSysDt(bookDO.getSysDt());// 系统日期时间
		qryDtlResDTO.setWholeSeq(bookDO.getWholeSeq());// 全局流水号
		qryDtlResDTO.setReqSys(bookDO.getReqSys());// 请求系统号
		qryDtlResDTO.setReqDate(bookDO.getReqDate());// 请求日期
		qryDtlResDTO.setReqSeq(bookDO.getReqSeq());// 请求流水号
		qryDtlResDTO.setReqPlatSeq(bookDO.getReqPlatSeq());// 请求平台流水
		qryDtlResDTO.setReqOrdNo(bookDO.getReqOrdNo());// 请求订单号
		qryDtlResDTO.setReqTime(bookDO.getReqTime());// 请求时间
		qryDtlResDTO.setRespDate(bookDO.getRespDate());// 响应日期
		qryDtlResDTO.setRespSeq(bookDO.getRespSeq());// 响应流水号
		qryDtlResDTO.setHostDate(bookDO.getHostDate());// 主机日期
		qryDtlResDTO.setHostSeq(bookDO.getHostSeq());// 主机流水号
		qryDtlResDTO.setHostStat(bookDO.getHostStat());// 主机状态
		qryDtlResDTO.setOthDate(bookDO.getOthDate());// 第三方日期
		qryDtlResDTO.setOthSeq(bookDO.getOthSeq());// 第三方流水号
		qryDtlResDTO.setOthStat(bookDO.getOthStat());// 第三方状态
		qryDtlResDTO.setChnlNo(bookDO.getChnlNo());// 渠道号
		qryDtlResDTO.setLegaNo(bookDO.getLegaNo());// 法人号
		qryDtlResDTO.setTranCode(bookDO.getTranCode());// 交易码
		qryDtlResDTO.setBusiTp(bookDO.getBusiTp());// 业务类型
		qryDtlResDTO.setBusiNo(bookDO.getBusiNo());// 业务编号
		qryDtlResDTO.setBusiName(bookDO.getBusiName());// 业务名称
		qryDtlResDTO.setEntrNo(bookDO.getEntrNo());// 单位编号
		qryDtlResDTO.setEntrName(bookDO.getEntrName());// 单位名称
		qryDtlResDTO.setTermNo(bookDO.getTermNo());// 终端号
		qryDtlResDTO.setTlrNo(bookDO.getTlrNo());// 柜员号
		qryDtlResDTO.setBrch(bookDO.getBrch());// 机构
		qryDtlResDTO.setAuthTlrNo(bookDO.getAuthTlrNo());// 授权柜员
		qryDtlResDTO.setAuthBrch(bookDO.getAuthBrch());// 授权机构
		qryDtlResDTO.setInsptTlrNo(bookDO.getInsptTlrNo());// 复核柜员
		qryDtlResDTO.setReptBrch(bookDO.getReptBrch());// 复核机构
		qryDtlResDTO.setTranTp(bookDO.getTranTp());// 交易类型
		qryDtlResDTO.setPayTpName(bookDO.getPayTpName());// 缴费类型名称
		qryDtlResDTO.setAgentPayeePayFlg(bookDO.getAgentPayeePayFlg());// 代收付标志
		qryDtlResDTO.setRecvSndFlg(bookDO.getRcvSndFlg());// 来往账标志
		qryDtlResDTO.setSeqTp(bookDO.getSeqTp());// 流水类型
		qryDtlResDTO.setStat(bookDO.getStat());// 状态
		qryDtlResDTO.setRetCode(bookDO.getRetCode());// 返回码
		qryDtlResDTO.setRetMsg(bookDO.getRetMsg());// 返回信息
		qryDtlResDTO.setChkFlg(bookDO.getChkFlg());// 对账标志
		qryDtlResDTO.setClrDate(bookDO.getClrDate());// 清算日期、清理日期
		qryDtlResDTO.setChkStat(bookDO.getChkStat());// 对账状态
		qryDtlResDTO.setErrTp(bookDO.getErrTp());// 差错类型
		qryDtlResDTO.setAmt(bookDO.getAmt());// 金额
		qryDtlResDTO.setLateFeeAmt(bookDO.getLateFeeAmt());// 滞纳金
		qryDtlResDTO.setFeeAmt(bookDO.getFeeAmt());// 手续费金额
		qryDtlResDTO.setTotAmt(bookDO.getTotAmt());// 总金额
		qryDtlResDTO.setPayTp(bookDO.getPayTp());// 缴费类型
		qryDtlResDTO.setCurr(bookDO.getCurr());// 币种
		qryDtlResDTO.setCashRemFlg(bookDO.getCashRemFlg());// 钞汇标志
		qryDtlResDTO.setTfOutAcct(bookDO.getTfOutAcct());// 转出账户
		qryDtlResDTO.setTfOutAcctName(bookDO.getTfOutAcctName());// 转出账户名称
		qryDtlResDTO.setTfOutBank(bookDO.getTfOutBank());// 转出行号
		qryDtlResDTO.setTfInAcct(bookDO.getTfInAcct());// 转入账户
		qryDtlResDTO.setTfInAcctName(bookDO.getTfInAcctName());// 转入账户名称
		qryDtlResDTO.setTfInBank(bookDO.getTfInBank());// 转入银行行号
		qryDtlResDTO.setWdrMeth(bookDO.getWdrMeth());// 支取方式
		qryDtlResDTO.setVchTp(bookDO.getVchTp());// 凭证类型
		qryDtlResDTO.setVchNo(bookDO.getVchNo());// 凭证号码
		qryDtlResDTO.setVchDate(bookDO.getVchDate());// 凭证日期
		qryDtlResDTO.setCertTp(bookDO.getCertTp());// 证件类型
		qryDtlResDTO.setCertNo(bookDO.getCertNo());// 证件号码
		qryDtlResDTO.setSumCode(bookDO.getSumCode());// 摘要代码
		qryDtlResDTO.setPrtStat(bookDO.getPrtStat());// 打印状态
		qryDtlResDTO.setPayNo(bookDO.getPayNo());// 缴费号
		qryDtlResDTO.setOweMonth(bookDO.getOweMonth());// 欠费月份
		qryDtlResDTO.setFeeProjNum(bookDO.getFeeProjNum());// 收费项条数
		qryDtlResDTO.setAgentName(bookDO.getAgentName());// 代理人名称
		qryDtlResDTO.setRcptNo(bookDO.getRcptNo());// 收据号
		qryDtlResDTO.setBillNo(bookDO.getBillNo());// 票据号
		qryDtlResDTO.setCustNo(bookDO.getCustNo());// 客户号
		qryDtlResDTO.setCustName(bookDO.getCustName());// 客户名称
		qryDtlResDTO.setMartngPerName(bookDO.getMartngPerName());// 营销人员名称
		qryDtlResDTO.setCtctPhoneNo(bookDO.getCtctPhoneNo());// 联系电话
		qryDtlResDTO.setExecEntrNo(bookDO.getExecEntrNo());// 执行单位代码
		qryDtlResDTO.setExecEntrName(bookDO.getExecEntrName());// 执行单位名称
		qryDtlResDTO.setAddr(bookDO.getAddr());// 地址
		qryDtlResDTO.setPostEcd(bookDO.getPostEcd());// 邮编
		qryDtlResDTO.setEmailAddr(bookDO.getEmailAddr());// 邮箱地址
		qryDtlResDTO.setSumDesc(bookDO.getSumDesc());// 摘要描述
		qryDtlResDTO.setPayDate(bookDO.getPayDate());// 缴费日期
		qryDtlResDTO.setOneExpdRmrk(bookDO.getOneExpdRmrk());// 扩展字段一
		qryDtlResDTO.setTwoExpdRmrk(bookDO.getTwoExpdRmrk());// 扩展字段二
		qryDtlResDTO.setThreeExpdRmrk(bookDO.getThreeExpdRmrk());// 扩展字段三
		qryDtlResDTO.setShortRmrk(bookDO.getShortRmrk());// 短备注
		qryDtlResDTO.setMidRmrk(bookDO.getMidRmrk());// 中备注
		qryDtlResDTO.setLongRmrk(bookDO.getLongRmrk());// 长备注
		qryDtlResDTO.setDac(bookDO.getDac());// DAC

		// 将登记簿业务要素表内容装载进clob中
		BookBusiElemDao bookBusiElemDao = BookBusiElemDao.getInstance();
		BookBusiElemDO bookBusiElemDO = new BookBusiElemDO();
		bookBusiElemDO.setPlatDate(bookDO.getPlatDate());
		bookBusiElemDO.setPlatSeq(bookDO.getPlatSeq());
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> jsonMap = new HashMap<String, Object>();
		List<BookBusiElemDO> bookBusiElemList = bookBusiElemDao.listBookBusiElemDO(bookBusiElemDO);
		for(int i=0; i<bookBusiElemList.size(); i++) {
			BookBusiElemDO bookBusiElemNewDO = bookBusiElemList.get(i);
			jsonMap.put(bookBusiElemNewDO.getElemKey(), bookBusiElemNewDO.getElemKv());
		}
		String strPub = mapper.writeValueAsString(jsonMap);
		strPub = CommUtil.encodeBase64(strPub.getBytes());
		
		BookAuxDO bookAuxDo = BookAuxDao.getInstance().getBookAuxDO(bookDO.getPlatDate(), bookDO.getPlatSeq());
		if ( bookAuxDo == null ) {
			throw new BaseException(CommUtil.ERROR_DB_NOFUND,"登记簿辅助表数据不存在");
		}
		
		qryDtlResDTO.setMsgClob(CommUtil.encodeBase64(bookAuxDo.getDataClob().getBytes())+"!@#"+strPub);

		TrcLog.info(logFile, "本地缴费单笔查询完成");
	}

	/**
	 * 单笔对账更新状态
	 * 
	 * @param qryDtlReqDTO
	 * 
	 */
	public void gpmQrySingleChk(GpmQryBookSingleReqDTO qryDtlReqDTO) {

		String logFile = PubUtil.getLogFile();
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		BookDao bookDao = BookDao.getInstance();
		// 根据业务参数决定业务是否连接第三方
		boolean isOnline = ParaBusiBaseDO.isOnline();
		
		TrcLog.info(logFile, "构造bookDao成功");

		TrcLog.info(logFile,
				"ReqSeq=[" + qryDtlReqDTO.getRespSeq() + "]" + ",ChnlNo=[" + qryDtlReqDTO.getChnlNo() + "]");

		BookDO bookDO = bookDao.getRespBookDO(qryDtlReqDTO.getRespDate(), qryDtlReqDTO.getRespSeq(),
				qryDtlReqDTO.getChnlNo());
		if (bookDO == null) {
			throw new BaseException("80001014", "T_GPM_BOOK");
		}
		String hostStat = bookDO.getHostStat();
		if(isOnline){
			if((BookDO.TRAN_STAT_SUCC).equals(hostStat)){
				//外联单笔对账
				PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdSingleChk");
			}else if((BookDO.TRAN_STAT_OVERTIME).equals(hostStat)){
				String platSeq = bookDO.getPlatSeq();//平台流水
				String platDate = bookDO.getPlatDate();//平台日期
				SvcJrnlDao svcJrnlDao=SvcJrnlDao.getInstance();
				SvcJrnlDO svcJrnlByPlatDO = svcJrnlDao.getSvcJrnlByPlatDO(platDate,platSeq,"FAct");
				if (svcJrnlByPlatDO == null) {
					throw new BaseException("80001014", "T_GPM_SVC_JRNL");
				}
				String reqSeq = svcJrnlByPlatDO.getReqSeq();//取去记账组件流水号
				String inElemName = svcLogic.getInElemName();
				CompSDO req = ElemUtil.getRootSDO(inElemName);
				CompSDO factQryTranReq =(CompSDO)req.getValue("FACTQRYTRANRSLT_REQ");
				factQryTranReq.setValue("ORIG_TRAN_DATE", platDate);//原交易日期
				factQryTranReq.setValue("ORIG_TRAN_SEQ", reqSeq);//原交易流水
				//行内记账结果查询
				PubUtil.dtaCall("GPM_OUTPUT", "FActQryTranRslt");
				String outElemName = svcLogic.getOutElemName();
				CompSDO res = ElemUtil.getRootSDO(outElemName);
				CompSDO factQryTranRes= (CompSDO)res.getValue("FACTQRYTRANRSLT_RES");
				String origTranStat = (String)factQryTranRes.getValue("ORIG_TRAN_STAT");//核心记账状态
				TrcLog.info(logFile, "核心记账状态为"+origTranStat);
				if((BookDO.FACT_STAT_SUCC).equals(origTranStat)){
					bookDO.setHostStat(BookDO.TRAN_STAT_SUCC);				
					bookDao.updateBookHostStat(bookDO);
					//外联单笔对账
					PubUtil.dtaCall("GPM_OUTPUT", "OcpGpmTrdSingleChk");
				}else{
					throw new BaseException("80006015", " 核心交易失败");
				}	
			}else{
				throw new BaseException("缴费失败");
			}
		}else{
			throw new BaseException("该交易未配置通知第三方");
		}
	}
	
	/**
	 * 
	 * @param bookDO
	 * @param payOrderPayReqDTO
	 * @return
	 */
	public BookDO initOrderBookDO(BookDO bookDO, GpmPayOrderPayReqDTO payOrderPayReqDTO) {

		/* 交易类型00-其他01-欠费缴费02-预付款 03-营收款 04-非联网缴费06-订单缴费11-单笔代扣12-退款 */
		bookDO.setTranTp(payOrderPayReqDTO.getBusiTp());
		bookDO.setBusiTp(payOrderPayReqDTO.getBusiTp());
		if (!BookDO.TRAN_TP_BACK.equals(bookDO.getTranTp())) {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_RCV);// 代收付标志"C-代收D-退款"
		} else {
			bookDO.setAgentPayeePayFlg(BookDO.PAY_FLAG_REFUND);
		}

		bookDO.setAmt(payOrderPayReqDTO.getAmt());// 金额
		bookDO.setLateFeeAmt(payOrderPayReqDTO.getLateFeeAmt());// 滞纳金
		bookDO.setTotAmt(payOrderPayReqDTO.getTotAmt());// 总金额
		bookDO.setCustName(payOrderPayReqDTO.getCustName());
		
		BigDecimal amt1 = new BigDecimal(payOrderPayReqDTO.getAmt());
		BigDecimal amt2 = new BigDecimal(payOrderPayReqDTO.getTotAmt());
		BigDecimal dctAmt = amt1.subtract(amt2);// 优惠金额
		bookDO.setFeeAmt(dctAmt.doubleValue());
		
		String msgClob = (String) payOrderPayReqDTO.getMsgClob();
		List<Map<?, ?>> listJson = new ArrayList<Map<?, ?>>();
		Map<String, Object> jsonInMap = null;
		if (!StringTool.isNullOrEmpty(msgClob)) {
			jsonInMap = (Map<String, Object>) GpmUtil.jsonToStringPubDeal(msgClob, "1");
			bookDO.setOneExpdRmrk((String)jsonInMap.get("RULE_NO"));
			bookDO.setTwoExpdRmrk((String)jsonInMap.get("RULE_TP"));
			bookDO.setThreeExpdRmrk((String)jsonInMap.get("RULE_NAME"));
		}
		
		// 检查银行客户信息
		FActService factService = FActService.getInstance();
		PayService payService = PayService.getInstance();
		if (ParaBusiPayDO.isChkPayerInfo()) {
			if (!StringTool.isNullOrEmpty(payOrderPayReqDTO.getAcct())) {
				FactQryAcctInfoReqDTO factQryAcctInfoReqDTO = new FactQryAcctInfoReqDTO();
				FactQryAcctInfoResDTO factQryAcctInfoResDTO = new FactQryAcctInfoResDTO();
				factQryAcctInfoReqDTO.setAcct(payOrderPayReqDTO.getAcct());
				factService.callFactQryAcctInfo(factQryAcctInfoReqDTO, factQryAcctInfoResDTO);

				// 是否校验缴费客户名称
				if (ParaBusiPayDO.isChkAcctName()) {
					if (StringTool.isNullOrEmpty(payOrderPayReqDTO.getAcctName())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费户名不能为空");
					} else if (!payOrderPayReqDTO.getAcctName().equals(factQryAcctInfoResDTO.getAcctName())) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费户名不符[" + payOrderPayReqDTO.getAcctName() + "]");
					}
				}

				// 允许缴费的账户类型
				String acctType = factQryAcctInfoResDTO.getAcctTp();
				payService.checkAcctTp(acctType);

				// 允许缴费的账户状态
				String acctStat = factQryAcctInfoResDTO.getAcctStat();
				payService.checkAcctStat(acctStat);
			}
		}
		// 校验是否支持该缴费方式
		String payTp = payOrderPayReqDTO.getPayTp();
		payService.checkPayMode(payTp);

		bookDO.setPayTp(payOrderPayReqDTO.getPayTp());// 缴费类型0-现金1-存折2-卡3-支票4-内部帐
		bookDO.setCurr(payOrderPayReqDTO.getCurr());// 币种
		bookDO.setCashRemFlg(payOrderPayReqDTO.getCashRemFlg());// 钞汇标志
		bookDO.setTfOutAcct(payOrderPayReqDTO.getAcct());// 转出账号
		bookDO.setTfOutAcctName(payOrderPayReqDTO.getAcctName());// 转出户名
		bookDO.setWdrMeth(payOrderPayReqDTO.getWdrMeth());// 支取方式
		bookDO.setVchTp(payOrderPayReqDTO.getVchTp());
		bookDO.setVchNo(payOrderPayReqDTO.getVchNo());
		bookDO.setVchDate(payOrderPayReqDTO.getVchDate());
		bookDO.setCertTp(payOrderPayReqDTO.getCertTp());
		bookDO.setCertNo(payOrderPayReqDTO.getCertNo());
		bookDO.setPayNo(payOrderPayReqDTO.getPayNo());
		bookDO.setRcptNo(payOrderPayReqDTO.getRcptNo());
		bookDO.setBillNo(payOrderPayReqDTO.getBillNo());
		bookDO.setCtctPhoneNo(payOrderPayReqDTO.getCtctPhoneNo());

		return bookDO;
	}
}
