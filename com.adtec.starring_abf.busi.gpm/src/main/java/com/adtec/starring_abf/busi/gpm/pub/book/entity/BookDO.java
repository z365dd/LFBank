package com.adtec.starring_abf.busi.gpm.pub.book.entity;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : BookDO_1_00_001<br>
 * 功能说明: 登记簿DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月26日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180626 		梁举仁	          创建
 */

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class BookDO {

	// 交易状态
	public static final String TRAN_STAT_READY = "00"; // 预计流水
	public static final String TRAN_STAT_SUCC = "01"; // 成功
	public static final String TRAN_STAT_FAIL = "02"; // 失败
	public static final String TRAN_STAT_OVERTIME = "03"; // 超时
	public static final String TRAN_STAT_REVERSE = "04"; // 已冲正
	public static final String FACT_STAT_SUCC = "S"; //记账成功
	public static final String TRAN_STAT_ASYN_NOTE = "11";// 缴费结果待确认（用于异步缴费）

	// 对账状态
	public static final String CHK_STAT_TODO = "00"; // 未对账
	public static final String CHK_STAT_DONE = "01"; // 已对账
	public static final String CHK_FLG_Y = "Y"; // 参与对账
	public static final String CHK_FLG_N = "N"; // 不参与对账

	// 差错标识
	public static final String ERR_TYPE_OK = "00"; // 正常
	public static final String ERR_TYPE_ERR = "01"; // 差错

	// 交易状态
	public static final String SEQ_TYPE_NORMAL = "00"; // 正常流水
	public static final String SEQ_TYPE_ADDED = "01"; // 补录流水
	public static final String SEQ_TYPE_DISABLED = "02"; // 无效流水

	// 缴费类型
	public static final String PAY_TYPE_CASH = "0"; // 现金
	public static final String PAY_TYPE_BOOK = "1"; // 存折
	public static final String PAY_TYPE_CARD = "2"; // 卡
	public static final String PAY_TYPE_BILL = "3"; // 支票
	public static final String PAY_TYPE_INSIDE = "4"; // 内部帐

	// 代收付标志
	public static final String PAY_FLAG_RCV = "C"; // 代收(贷)
	public static final String PAY_FLAG_REFUND = "D"; // 退款(借)

	// 往来标志
	public static final String SR_FLAG_SEND = "0"; // 往帐
	public static final String SR_FLAG_RECV = "1"; // 来帐
	
	public static final String HOST_STAT_SUCC = "01";//成功
	public static final String HOST_STAT_TIMEOUT = "03";//超时
	public static final String HOST_STAT_WAIT = "11";//待确认
	
	public static final String OTH_STAT_SUCC = "01";//成功

	// 打印标志
	public static final String HAND_TYPE_TODO = "00"; // 未打印
	public static final String HAND_TYPE_DONE = "01"; // 已打印

	// 冲正要素检查
	public static final String CHK_OLD_PAY_NO = "01";
	public static final String CHK_OLD_ACCT_NO = "02";
	public static final String CHK_OLD_TOT_AMT = "03";
	public static final String CHK_OLD_TRAN_BRCH = "04";
	public static final String CHK_OLD_TRAN_TELLER = "05";

	// 行内渠道
	public static final String INNER_CHNL_NO = "0";
	
	// 柜台渠道
	public static final String TERM_CHNL_NO = "000001";

	// 写卡状态
	public static final String RECV_CARD_NOTE_SUCC = "0";// 成功

	// 接受异步通知
	public static final String RECV_ASYN_NOTE_SUCC = "0";// 成功

	// 补登操作类型
	public static final String REG_BOOK_OPER_TP_ADD = "00";// 新增
	public static final String REG_BOOK_OPER_TP_MOD = "01";// 修改

	// 交易类型
	public static final String TRAN_TP_OTHER = "00"; // 其他
	public static final String TRAN_TP_PAY = "01";// 欠费缴费
	public static final String TRAN_TP_YFK = "02";// 预付款
	public static final String TRAN_TP_YSK = "03";// 营收款
	public static final String TRAN_TP_NOLINK = "04";// 非联网缴费
	public static final String TRAN_TP_YBTZ = "05";// 缴费异步通知
	public static final String TRAN_TP_SGLPAY = "11";// 单笔代扣
	public static final String TRAN_TP_BACK = "12";// 退款

	// 冲正标识
	public static final String PAY_REVS_PLAT_FLG = "1";// 按原请求方流水
	public static final String PAY_REVS_RESP_FLG = "2";// 按银行响应流水
	public static final String PAY_REVS_HOST_FLG = "3";//按核心流水

	// 冲正类型
	public static final String PAY_REVS_BUSI_TP = "01";// 欠费缴费冲正
	public static final String YFK_REVS_BUSI_TP = "02";// 预付款冲正

	// 记账顺序
	public static final String PAY_BEFORE_HOST = "01";// 先上核心
	public static final String PAY_BEFORE_OTH = "02";// 先上第三方

	private String platDate;
	private String platSeq;
	private String tntNo;
	private String nodeNo;
	private String sysDt;
	private String wholeSeq;
	private String reqSys;
	private String reqDate;
	private String reqSeq;
	private String reqPlatSeq;
	private String reqOrdNo;
	private String reqTime;
	private String respDate;
	private String respSeq;
	private String hostDate;
	private String hostSeq;
	private String hostStat;
	private String othDate;
	private String othSeq;
	private String othStat;
	private String respOrdNo;
	private String chnlNo;
	private String legaNo;
	private String tranCode;
	private String busiTp;
	private String busiNo;
	private String busiName;
	private String entrNo;
	private String entrName;
	private String subEntrNo;
	private String subEntrName;
	private String termNo;
	private String tlrNo;
	private String brch;
	private String authTlrNo;
	private String authBrch;
	private String insptTlrNo;
	private String reptBrch;
	private String tranTp;
	private String payTpName;
	private String agentPayeePayFlg;
	private String rcvSndFlg;
	private String seqTp;
	private String stat;
	private String retCode;
	private String retMsg;
	private String chkFlg;
	private String clrDate;
	private String chkNo;
	private String reqHostDate;
	private String reqHostSeq;
	private String chkStat;
	private String errTp;
	private double amt;
	private double lateFeeAmt;
	private double feeAmt;
	private double totAmt;
	private String payTp;
	private String curr;
	private String cashRemFlg;
	private String tfOutAcct;
	private String tfOutAcctName;
	private String tfOutBank;
	private String tfInAcct;
	private String tfInAcctName;
	private String tfInBank;
	private String wdrMeth;
	private String vchTp;
	private String vchNo;
	private String vchDate;
	private String certTp;
	private String certNo;
	private String sumCode;
	private String prtStat;
	private String payNo;
	private String oweMonth;
	private long feeProjNum;
	private String agentName;
	private String rcptNo;
	private String billNo;
	private String custNo;
	private String custName;
	private String martngPerName;
	private String ctctPhoneNo;
	private String execEntrNo;
	private String execEntrName;
	private String addr;
	private String postEcd;
	private String emailAddr;
	private String sumDesc;
	private String payDate;
	private String oneExpdRmrk;
	private String twoExpdRmrk;
	private String threeExpdRmrk;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;

	public BookDO() {
		platDate = "";
		platSeq = "";
		tntNo = "";
		nodeNo = "";
		sysDt = "";
		wholeSeq = "";
		reqSys = "";
		reqDate = "";
		reqSeq = "";
		reqPlatSeq = "";
		reqOrdNo = "";
		reqTime = "";
		respDate = "";
		respSeq = "";
		hostDate = "";
		hostSeq = "";
		hostStat = "";
		othDate = "";
		othSeq = "";
		othStat = "";
		respOrdNo = "";
		chnlNo = "";
		legaNo = "";
		tranCode = "";
		busiTp = "";
		busiNo = "";
		busiName = "";
		entrNo = "";
		entrName = "";
		subEntrNo = "";
		subEntrName = "";
		termNo = "";
		tlrNo = "";
		brch = "";
		authTlrNo = "";
		authBrch = "";
		insptTlrNo = "";
		reptBrch = "";
		tranTp = "";
		payTpName = "";
		agentPayeePayFlg = "";
		rcvSndFlg = "";
		seqTp = "";
		stat = "";
		retCode = "";
		retMsg = "";
		chkFlg = "";
		clrDate = "";
		chkNo = "";
		reqHostDate = "";
		reqHostSeq = "";
		chkStat = "";
		errTp = "";
		amt = 0.00;
		lateFeeAmt = 0.00;
		feeAmt = 0.00;
		totAmt = 0.00;
		payTp = "";
		curr = "";
		cashRemFlg = "";
		tfOutAcct = "";
		tfOutAcctName = "";
		tfOutBank = "";
		tfInAcct = "";
		tfInAcctName = "";
		tfInBank = "";
		wdrMeth = "";
		vchTp = "";
		vchNo = "";
		vchDate = "";
		certTp = "";
		certNo = "";
		sumCode = "";
		prtStat = "";
		payNo = "";
		oweMonth = "";
		feeProjNum = 0;
		agentName = "";
		rcptNo = "";
		billNo = "";
		custNo = "";
		custName = "";
		martngPerName = "";
		ctctPhoneNo = "";
		execEntrNo = "";
		execEntrName = "";
		addr = "";
		postEcd = "";
		emailAddr = "";
		sumDesc = "";
		payDate = "";
		oneExpdRmrk = "";
		twoExpdRmrk = "";
		threeExpdRmrk = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}

	/**
	 * 从数据库表数据对象构造实例
	 * 
	 * @param idx
	 */
	public BookDO(int idx) {
		platDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PLAT_SEQ");
		tntNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TNT_NO");
		nodeNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].NODE_NO");
		sysDt = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SYS_DT");
		wholeSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].WHOLE_SEQ");
		reqSys = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_SYS");
		reqDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_SEQ");
		reqPlatSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_PLAT_SEQ");
		reqOrdNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_ORD_NO");
		reqTime = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_TIME");
		respDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].RESP_DATE");
		respSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].RESP_SEQ");
		hostDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].HOST_SEQ");
		hostStat = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].HOST_STAT");
		othDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].OTH_DATE");
		othSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].OTH_SEQ");
		othStat = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].OTH_STAT");
		chnlNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CHNL_NO");
		legaNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].LEGA_NO");
		tranCode = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TRAN_CODE");
		busiTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].BUSI_TP");
		busiNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].BUSI_NAME");
		entrNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].ENTR_NO");
		entrName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].ENTR_NAME");
		subEntrNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SUB_ENTR_NO");
		subEntrName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SUB_ENTR_NAME");
		termNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TERM_NO");
		tlrNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TLR_NO");
		brch = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].BRCH");
		authTlrNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].AUTH_TLR_NO");
		authBrch = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].AUTH_BRCH");
		insptTlrNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].INSPT_TLR_NO");
		reptBrch = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REPT_BRCH");
		tranTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TRAN_TP");
		payTpName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PAY_TP_NAME");
		agentPayeePayFlg = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].AGENT_PAYEE_PAY_FLG");
		rcvSndFlg = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].RECV_SND_FLG");
		seqTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SEQ_TP");
		stat = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].STAT");
		retCode = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].RET_MSG");
		chkFlg = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CHK_FLG");
		clrDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CLR_DATE");
		chkNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CHK_NO");
		reqHostDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_HOST_DATE");
		reqHostSeq = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].REQ_HOST_SEQ");
		chkStat = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CHK_STAT");
		errTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].ERR_TP");
		amt = ElemUtil.get("T_GPM_BOOK[" + idx + "].AMT")==null?0.00:(double) ElemUtil.get("T_GPM_BOOK[" + idx + "].AMT");
		lateFeeAmt = ElemUtil.get("T_GPM_BOOK[" + idx + "].LATE_FEE_AMT")==null?0.00:(double) ElemUtil.get("T_GPM_BOOK[" + idx + "].LATE_FEE_AMT");
		feeAmt = ElemUtil.get("T_GPM_BOOK[" + idx + "].FEE_AMT")==null?0.00:(double) ElemUtil.get("T_GPM_BOOK[" + idx + "].FEE_AMT");
		totAmt = ElemUtil.get("T_GPM_BOOK[" + idx + "].TOT_AMT")==null?0.00:(double) ElemUtil.get("T_GPM_BOOK[" + idx + "].TOT_AMT");
		payTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PAY_TP");
		curr = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CURR");
		cashRemFlg = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CASH_REM_FLG");
		tfOutAcct = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TF_OUT_ACCT");
		tfOutAcctName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TF_OUT_ACCT_NAME");
		tfOutBank = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TF_OUT_BANK");
		tfInAcct = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TF_IN_ACCT");
		tfInAcctName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TF_IN_ACCT_NAME");
		tfInBank = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TF_IN_BANK");
		wdrMeth = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].WDR_METH");
		vchTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].VCH_TP");
		vchNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].VCH_NO");
		vchDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].VCH_DATE");
		certTp = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CERT_TP");
		certNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CERT_NO");
		sumCode = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SUM_CODE");
		prtStat = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PRT_STAT");
		payNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PAY_NO");
		oweMonth = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].OWE_MONTH");
		feeProjNum = ElemUtil.get("T_GPM_BOOK[" + idx + "].FEE_PROJ_NUM")==null?0:(long) ElemUtil.get("T_GPM_BOOK[" + idx + "].FEE_PROJ_NUM");
		agentName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].AGENT_NAME");
		rcptNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].RCPT_NO");
		billNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].BILL_NO");
		custNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CUST_NO");
		custName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CUST_NAME");
		martngPerName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].MARTNG_PER_NAME");
		ctctPhoneNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].CTCT_PHONE_NO");
		execEntrNo = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].EXEC_ENTR_NO");
		execEntrName = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].EXEC_ENTR_NAME");
		addr = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].ADDR");
		postEcd = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].POST_ECD");
		emailAddr = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].EMAIL_ADDR");
		sumDesc = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SUM_DESC");
		payDate = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].PAY_DATE");
		oneExpdRmrk = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].ONE_EXPD_RMRK");
		twoExpdRmrk = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].TWO_EXPD_RMRK");
		threeExpdRmrk = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].THREE_EXPD_RMRK");
		shortRmrk = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem("T_GPM_BOOK[" + idx + "].DAC");

	}

	/**
	 * 从数据库表DO构建到数据库数据对象
	 * 
	 * @param idx
	 */
	public void toDataPool(int idx) {
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TNT_NO", CommUtil.trim(tntNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].NODE_NO", CommUtil.trim(nodeNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SYS_DT", CommUtil.trim(sysDt));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].WHOLE_SEQ", CommUtil.trim(wholeSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_SYS", CommUtil.trim(reqSys));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_PLAT_SEQ", CommUtil.trim(reqPlatSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_ORD_NO", CommUtil.trim(reqOrdNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_TIME", CommUtil.trim(reqTime));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].RESP_DATE", CommUtil.trim(respDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].RESP_SEQ", CommUtil.trim(respSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].HOST_STAT", CommUtil.trim(hostStat));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].OTH_DATE", CommUtil.trim(othDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].OTH_STAT", CommUtil.trim(othStat));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].LEGA_NO", CommUtil.trim(legaNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TRAN_CODE", CommUtil.trim(tranCode));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].BUSI_TP", CommUtil.trim(busiTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].ENTR_NO", CommUtil.trim(entrNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].ENTR_NAME", CommUtil.trim(entrName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SUB_ENTR_NO", CommUtil.trim(subEntrNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SUB_ENTR_NAME", CommUtil.trim(subEntrName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TERM_NO", CommUtil.trim(termNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].AUTH_TLR_NO", CommUtil.trim(authTlrNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].AUTH_BRCH", CommUtil.trim(authBrch));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].INSPT_TLR_NO", CommUtil.trim(insptTlrNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REPT_BRCH", CommUtil.trim(reptBrch));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TRAN_TP", CommUtil.trim(tranTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PAY_TP_NAME", CommUtil.trim(payTpName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].AGENT_PAYEE_PAY_FLG", CommUtil.trim(agentPayeePayFlg));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].RECV_SND_FLG", CommUtil.trim(rcvSndFlg));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SEQ_TP", CommUtil.trim(seqTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CHK_FLG", CommUtil.trim(chkFlg));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CHK_NO", CommUtil.trim(chkNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_HOST_DATE", CommUtil.trim(reqHostDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].REQ_HOST_SEQ", CommUtil.trim(reqHostSeq));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].ERR_TP", CommUtil.trim(errTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].AMT", amt);
		ElemUtil.put("T_GPM_BOOK[" + idx + "].LATE_FEE_AMT", lateFeeAmt);
		ElemUtil.put("T_GPM_BOOK[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PAY_TP", CommUtil.trim(payTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CURR", CommUtil.trim(curr));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CASH_REM_FLG", CommUtil.trim(cashRemFlg));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TF_OUT_ACCT", CommUtil.trim(tfOutAcct));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TF_OUT_ACCT_NAME", CommUtil.trim(tfOutAcctName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TF_OUT_BANK", CommUtil.trim(tfOutBank));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TF_IN_ACCT", CommUtil.trim(tfInAcct));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TF_IN_ACCT_NAME", CommUtil.trim(tfInAcctName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TF_IN_BANK", CommUtil.trim(tfInBank));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].WDR_METH", CommUtil.trim(wdrMeth));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].VCH_TP", CommUtil.trim(vchTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].VCH_NO", CommUtil.trim(vchNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].VCH_DATE", CommUtil.trim(vchDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CERT_TP", CommUtil.trim(certTp));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CERT_NO", CommUtil.trim(certNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SUM_CODE", CommUtil.trim(sumCode));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PRT_STAT", CommUtil.trim(prtStat));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].OWE_MONTH", CommUtil.trim(oweMonth));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].FEE_PROJ_NUM", feeProjNum);
		ElemUtil.put("T_GPM_BOOK[" + idx + "].AGENT_NAME", CommUtil.trim(agentName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].RCPT_NO", CommUtil.trim(rcptNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].BILL_NO", CommUtil.trim(billNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CUST_NAME", CommUtil.trim(custName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].MARTNG_PER_NAME", CommUtil.trim(martngPerName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].CTCT_PHONE_NO", CommUtil.trim(ctctPhoneNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].EXEC_ENTR_NO", CommUtil.trim(execEntrNo));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].EXEC_ENTR_NAME", CommUtil.trim(execEntrName));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].ADDR", CommUtil.trim(addr));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].POST_ECD", CommUtil.trim(postEcd));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].EMAIL_ADDR", CommUtil.trim(emailAddr));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SUM_DESC", CommUtil.trim(sumDesc));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].PAY_DATE", CommUtil.trim(payDate));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].ONE_EXPD_RMRK", CommUtil.trim(oneExpdRmrk));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].TWO_EXPD_RMRK", CommUtil.trim(twoExpdRmrk));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].THREE_EXPD_RMRK", CommUtil.trim(threeExpdRmrk));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_BOOK[" + idx + "].DAC", CommUtil.trim(dac));
	}

	public String getSubEntrNo() {
		return subEntrNo;
	}

	public void setSubEntrNo(String subEntrNo) {
		this.subEntrNo = subEntrNo;
	}

	public String getSubEntrName() {
		return subEntrName;
	}

	public void setSubEntrName(String subEntrName) {
		this.subEntrName = subEntrName;
	}

	public String getReqPlatSeq() {
		return reqPlatSeq;
	}

	public void setReqPlatSeq(String reqPlatSeq) {
		this.reqPlatSeq = reqPlatSeq;
	}

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getHostSeq() {
		return hostSeq;
	}

	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

	public String getHostStat() {
		return hostStat;
	}

	public void setHostStat(String hostStat) {
		this.hostStat = hostStat;
	}

	public String getOthDate() {
		return othDate;
	}

	public void setOthDate(String othDate) {
		this.othDate = othDate;
	}

	public String getOthSeq() {
		return othSeq;
	}

	public void setOthSeq(String othSeq) {
		this.othSeq = othSeq;
	}

	public String getOthStat() {
		return othStat;
	}

	public void setOthStat(String othStat) {
		this.othStat = othStat;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getPlatSeq() {
		return platSeq;
	}

	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}

	public String getTntNo() {
		return tntNo;
	}

	public void setTntNo(String tntNo) {
		this.tntNo = tntNo;
	}

	public String getNodeNo() {
		return nodeNo;
	}

	public void setNodeNo(String nodeNo) {
		this.nodeNo = nodeNo;
	}

	public String getSysDt() {
		return sysDt;
	}

	public void setSysDt(String sysDt) {
		this.sysDt = sysDt;
	}

	public String getWholeSeq() {
		return wholeSeq;
	}

	public void setWholeSeq(String wholeSeq) {
		this.wholeSeq = wholeSeq;
	}

	public String getReqSys() {
		return reqSys;
	}

	public void setReqSys(String reqSys) {
		this.reqSys = reqSys;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqSeq() {
		return reqSeq;
	}

	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
	}

	public String getReqOrdNo() {
		return reqOrdNo;
	}

	public void setReqOrdNo(String reqOrdNo) {
		this.reqOrdNo = reqOrdNo;
	}

	public String getReqTime() {
		return reqTime;
	}

	public void setReqTime(String reqTime) {
		this.reqTime = reqTime;
	}

	public String getRespDate() {
		return respDate;
	}

	public void setRespDate(String respDate) {
		this.respDate = respDate;
	}

	public String getRespSeq() {
		return respSeq;
	}

	public void setRespSeq(String respSeq) {
		this.respSeq = respSeq;
	}

	public String getRespOrdNo() {
		return respOrdNo;
	}

	public void setRespOrdNo(String respOrdNo) {
		this.respOrdNo = respOrdNo;
	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getLegaNo() {
		return legaNo;
	}

	public void setLegaNo(String legaNo) {
		this.legaNo = legaNo;
	}

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}

	public String getEntrNo() {
		return entrNo;
	}

	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}

	public String getEntrName() {
		return entrName;
	}

	public void setEntrName(String entrName) {
		this.entrName = entrName;
	}

	public String getTermNo() {
		return termNo;
	}

	public void setTermNo(String termNo) {
		this.termNo = termNo;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getAuthTlrNo() {
		return authTlrNo;
	}

	public void setAuthTlrNo(String authTlrNo) {
		this.authTlrNo = authTlrNo;
	}

	public String getAuthBrch() {
		return authBrch;
	}

	public void setAuthBrch(String authBrch) {
		this.authBrch = authBrch;
	}

	public String getInsptTlrNo() {
		return insptTlrNo;
	}

	public void setInsptTlrNo(String insptTlrNo) {
		this.insptTlrNo = insptTlrNo;
	}

	public String getReptBrch() {
		return reptBrch;
	}

	public void setReptBrch(String reptBrch) {
		this.reptBrch = reptBrch;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getPayTpName() {
		return payTpName;
	}

	public void setPayTpName(String payTpName) {
		this.payTpName = payTpName;
	}

	public String getAgentPayeePayFlg() {
		return agentPayeePayFlg;
	}

	public void setAgentPayeePayFlg(String agentPayeePayFlg) {
		this.agentPayeePayFlg = agentPayeePayFlg;
	}

	public String getRcvSndFlg() {
		return rcvSndFlg;
	}

	public void setRcvSndFlg(String rcvSndFlg) {
		this.rcvSndFlg = rcvSndFlg;
	}

	public String getSeqTp() {
		return seqTp;
	}

	public void setSeqTp(String seqTp) {
		this.seqTp = seqTp;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getRetCode() {
		return retCode;
	}

	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}

	public String getRetMsg() {
		return retMsg;
	}

	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}

	public String getChkFlg() {
		return chkFlg;
	}

	public void setChkFlg(String chkFlg) {
		this.chkFlg = chkFlg;
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public double getLateFeeAmt() {
		return lateFeeAmt;
	}

	public void setLateFeeAmt(double lateFeeAmt) {
		this.lateFeeAmt = lateFeeAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getCurr() {
		return curr;
	}

	public void setCurr(String curr) {
		this.curr = curr;
	}

	public String getCashRemFlg() {
		return cashRemFlg;
	}

	public void setCashRemFlg(String cashRemFlg) {
		this.cashRemFlg = cashRemFlg;
	}

	public String getTfOutAcct() {
		return tfOutAcct;
	}

	public void setTfOutAcct(String tfOutAcct) {
		this.tfOutAcct = tfOutAcct;
	}

	public String getTfOutAcctName() {
		return tfOutAcctName;
	}

	public void setTfOutAcctName(String tfOutAcctName) {
		this.tfOutAcctName = tfOutAcctName;
	}

	public String getTfOutBank() {
		return tfOutBank;
	}

	public void setTfOutBank(String tfOutBank) {
		this.tfOutBank = tfOutBank;
	}

	public String getTfInAcct() {
		return tfInAcct;
	}

	public void setTfInAcct(String tfInAcct) {
		this.tfInAcct = tfInAcct;
	}

	public String getTfInAcctName() {
		return tfInAcctName;
	}

	public void setTfInAcctName(String tfInAcctName) {
		this.tfInAcctName = tfInAcctName;
	}

	public String getTfInBank() {
		return tfInBank;
	}

	public void setTfInBank(String tfInBank) {
		this.tfInBank = tfInBank;
	}

	public String getWdrMeth() {
		return wdrMeth;
	}

	public void setWdrMeth(String wdrMeth) {
		this.wdrMeth = wdrMeth;
	}

	public String getVchTp() {
		return vchTp;
	}

	public void setVchTp(String vchTp) {
		this.vchTp = vchTp;
	}

	public String getVchNo() {
		return vchNo;
	}

	public void setVchNo(String vchNo) {
		this.vchNo = vchNo;
	}

	public String getVchDate() {
		return vchDate;
	}

	public void setVchDate(String vchDate) {
		this.vchDate = vchDate;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getSumCode() {
		return sumCode;
	}

	public void setSumCode(String sumCode) {
		this.sumCode = sumCode;
	}

	public String getPrtStat() {
		return prtStat;
	}

	public void setPrtStat(String prtStat) {
		this.prtStat = prtStat;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public long getFeeProjNum() {
		return feeProjNum;
	}

	public void setFeeProjNum(long feeProjNum) {
		this.feeProjNum = feeProjNum;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getRcptNo() {
		return rcptNo;
	}

	public void setRcptNo(String rcptNo) {
		this.rcptNo = rcptNo;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getMartngPerName() {
		return martngPerName;
	}

	public void setMartngPerName(String martngPerName) {
		this.martngPerName = martngPerName;
	}

	public String getCtctPhoneNo() {
		return ctctPhoneNo;
	}

	public void setCtctPhoneNo(String ctctPhoneNo) {
		this.ctctPhoneNo = ctctPhoneNo;
	}

	public String getExecEntrNo() {
		return execEntrNo;
	}

	public void setExecEntrNo(String execEntrNo) {
		this.execEntrNo = execEntrNo;
	}

	public String getExecEntrName() {
		return execEntrName;
	}

	public void setExecEntrName(String execEntrName) {
		this.execEntrName = execEntrName;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getPostEcd() {
		return postEcd;
	}

	public void setPostEcd(String postEcd) {
		this.postEcd = postEcd;
	}

	public String getEmailAddr() {
		return emailAddr;
	}

	public void setEmailAddr(String emailAddr) {
		this.emailAddr = emailAddr;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}

	public String getOneExpdRmrk() {
		return oneExpdRmrk;
	}

	public void setOneExpdRmrk(String oneExpdRmrk) {
		this.oneExpdRmrk = oneExpdRmrk;
	}

	public String getTwoExpdRmrk() {
		return twoExpdRmrk;
	}

	public void setTwoExpdRmrk(String twoExpdRmrk) {
		this.twoExpdRmrk = twoExpdRmrk;
	}

	public String getThreeExpdRmrk() {
		return threeExpdRmrk;
	}

	public void setThreeExpdRmrk(String threeExpdRmrk) {
		this.threeExpdRmrk = threeExpdRmrk;
	}

	public String getShortRmrk() {
		return shortRmrk;
	}

	public void setShortRmrk(String shortRmrk) {
		this.shortRmrk = shortRmrk;
	}

	public String getMidRmrk() {
		return midRmrk;
	}

	public void setMidRmrk(String midRmrk) {
		this.midRmrk = midRmrk;
	}

	public String getLongRmrk() {
		return longRmrk;
	}

	public void setLongRmrk(String longRmrk) {
		this.longRmrk = longRmrk;
	}

	public String getDac() {
		return dac;
	}

	public void setDac(String dac) {
		this.dac = dac;
	}

	public String getChkNo() {
		return chkNo;
	}

	public void setChkNo(String chkNo) {
		this.chkNo = chkNo;
	}

	public String getReqHostDate() {
		return reqHostDate;
	}

	public void setReqHostDate(String reqHostDate) {
		this.reqHostDate = reqHostDate;
	}

	public String getReqHostSeq() {
		return reqHostSeq;
	}

	public void setReqHostSeq(String reqHostSeq) {
		this.reqHostSeq = reqHostSeq;
	}

	@Override
	public String toString() {
		return "BookDO_1_00_001 [platDate=" + platDate + ", platSeq=" + platSeq + ", tntNo=" + tntNo + ", nodeNo="
				+ nodeNo + ", sysDt=" + sysDt + ", wholeSeq=" + wholeSeq + ", reqSys=" + reqSys + ", reqDate=" + reqDate
				+ ", reqSeq=" + reqSeq + ", reqPlatSeq=" + reqPlatSeq + ", reqOrdNo=" + reqOrdNo + ", reqTime="
				+ reqTime + ", respDate=" + respDate + ", respSeq=" + respSeq + ", hostDate=" + hostDate + ", hostSeq="
				+ hostSeq + ", hostStat=" + hostStat + ", othDate=" + othDate + ", othSeq=" + othSeq + ", othStat="
				+ othStat + ", respOrdNo=" + respOrdNo + ", chnlNo=" + chnlNo + ", legaNo=" + legaNo + ", tranCode="
				+ tranCode + ", busiTp=" + busiTp + ", busiNo=" + busiNo + ", busiName=" + busiName + ", entrNo="
				+ entrNo + ", entrName=" + entrName + ", subEntrNo=" + subEntrNo + ", subEntrName=" + subEntrName
				+ ", termNo=" + termNo + ", tlrNo=" + tlrNo + ", brch=" + brch + ", authTlrNo=" + authTlrNo
				+ ", authBrch=" + authBrch + ", insptTlrNo=" + insptTlrNo + ", reptBrch=" + reptBrch + ", tranTp="
				+ tranTp + ", payTpName=" + payTpName + ", agentPayeePayFlg=" + agentPayeePayFlg + ", rcvSndFlg="
				+ rcvSndFlg + ", seqTp=" + seqTp + ", stat=" + stat + ", retCode=" + retCode + ", retMsg=" + retMsg
				+ ", chkFlg=" + chkFlg + ", clrDate=" + clrDate + ", chkNo=" + chkNo + ", reqHostDate=" + reqHostDate
				+ ", reqHostSeq=" + reqHostSeq + ", chkStat=" + chkStat + ", errTp=" + errTp + ", amt=" + amt
				+ ", lateFeeAmt=" + lateFeeAmt + ", feeAmt=" + feeAmt + ", totAmt=" + totAmt + ", payTp=" + payTp
				+ ", curr=" + curr + ", cashRemFlg=" + cashRemFlg + ", tfOutAcct=" + tfOutAcct + ", tfOutAcctName="
				+ tfOutAcctName + ", tfOutBank=" + tfOutBank + ", tfInAcct=" + tfInAcct + ", tfInAcctName="
				+ tfInAcctName + ", tfInBank=" + tfInBank + ", wdrMeth=" + wdrMeth + ", vchTp=" + vchTp + ", vchNo="
				+ vchNo + ", vchDate=" + vchDate + ", certTp=" + certTp + ", certNo=" + certNo + ", sumCode=" + sumCode
				+ ", prtStat=" + prtStat + ", payNo=" + payNo + ", oweMonth=" + oweMonth + ", feeProjNum=" + feeProjNum
				+ ", agentName=" + agentName + ", rcptNo=" + rcptNo + ", billNo=" + billNo + ", custNo=" + custNo
				+ ", custName=" + custName + ", martngPerName=" + martngPerName + ", ctctPhoneNo=" + ctctPhoneNo
				+ ", execEntrNo=" + execEntrNo + ", execEntrName=" + execEntrName + ", addr=" + addr + ", postEcd="
				+ postEcd + ", emailAddr=" + emailAddr + ", sumDesc=" + sumDesc + ", payDate=" + payDate
				+ ", oneExpdRmrk=" + oneExpdRmrk + ", twoExpdRmrk=" + twoExpdRmrk + ", threeExpdRmrk=" + threeExpdRmrk
				+ ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}




}
