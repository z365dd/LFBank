package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : BookDO
 * 功能说明: 登记簿流水表
 */
public class BookDO {

	public static final String TABLE_NAME = "T_MLPP_BOOK";

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String reqDate;// 请求日期
	private String reqSeq;// 请求流水
	private String reqTime;// 请求时间
	private String respDate;// 响应日期
	private String respSeq;// 响应流水
	private String tranTp;// 交易类型
	private String tranCode;// 交易代码
	private String tranStat;// 交易状态
	private String reqHostDate;// 请求主机日期
	private String reqHostSeq;// 请求主机流水
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String hostStat;// 核心状态
	private String dctFlg;// 优惠标志
	private String dctDate;// 优惠日期
	private String dctSeq;// 优惠流水
	private String dctStat;// 优惠状态
	private String othDate;// 第三方日期
	private String othSeq;// 第三方流水
	private String othStat;// 第三方状态
	private String seqTp;// 流水类型
	private String chnlNo;// 渠道号
	private String legaNo;// 法人号
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String entrNo;// 单位编号
	private String entrName;// 单位名称
	private String subEntrNo;// 子单位编号
	private String subEntrName;// 子单位名称
	private String belongBrch;// 所属机构
	private String termNo;// 终端号
	private String tlrNo;// 柜员号
	private String brch;// 机构
	private String openCustBrch;// 开户机构
	private String authTlrNo;// 授权柜员号
	private String authBrch;// 授权机构
	private String insptTlrNo;// 复核柜员号
	private String insptBrch;// 复核机构
	private String recvSndFlg;// 来往标志
	private double amt;// 金额
	private double lateFeeAmt;// 滞纳金金额
	private double feeAmt;// 手续费金额
	private double dctAmt;// 优惠金额
	private double totAmt;// 总金额
	private double prctlAmt;// 实际金额
	private String rfndStat;// 退汇状态
	private double rfndAmt;// 退款金额
	private String payTp;// 支付类型
	private String custNo;// 客户号
	private String openId;// 小惠开户id
	private String custName;// 客户名称
	private String curr;// 币种
	private String cashRemFlg;// 钞汇标志
	private String payAcct;// 付款账号
	private String payAcctName;// 付款账户名称
	private String payeeAcct;// 收款账号
	private String payeeAcctName;// 收款账户名称
	private String wdrMeth;// 支取方式
	private String vchTp;// 凭证类型
	private String vchNo;// 凭证号
	private String vchDate;// 凭证日期
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String sumCode;// 摘要代码
	private String sumDesc;// 摘要描述
	private String prtStat;// 打印状态
	private String payNo;// 缴费号
	private String name;// 名称
	private String oweMonth;// 欠费月份
	private String addr;// 地址
	private String ctctPhoneNo;// 联系手机号
	private String billNo;// 支票号
	private String payDate;// 缴费日期
	private String revsDate;// 冲正日期
	private String revsSeq;// 冲正流水
	private String revsDesc;// 冲正描述
	private String revsRetCode;// 冲正返回代码
	private String revsRetMsg;// 冲正返回信息
	private String chkFlg;// 对账标志
	private String chkNo;// 对账编号
	private String clrDate;// 清算日期
	private String chkStat;// 对账状态
	private String errTp;// 差错类型
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private long procNum;// 处理数量
	private String lockStat;// 锁定状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC

	private String msgClob;

	/*
	 * 初始化
	 */
	public BookDO() {

		platDate = "";
		platSeq = "";
		reqDate = "";
		reqSeq = "";
		reqTime = "";
		respDate = "";
		respSeq = "";
		tranTp = "";
		tranCode = "";
		tranStat = "";
		reqHostDate = "";
		reqHostSeq = "";
		hostDate = "";
		hostSeq = "";
		hostStat = "";
		dctFlg = "";
		dctDate = "";
		dctSeq = "";
		dctStat = "";
		othDate = "";
		othSeq = "";
		othStat = "";
		seqTp = "";
		chnlNo = "";
		legaNo = "";
		busiNo = "";
		busiName = "";
		entrNo = "";
		entrName = "";
		subEntrNo = "";
		subEntrName = "";
		belongBrch = "";
		termNo = "";
		tlrNo = "";
		brch = "";
		openCustBrch = "";
		authTlrNo = "";
		authBrch = "";
		insptTlrNo = "";
		insptBrch = "";
		recvSndFlg = "";
		amt = 0.00;
		lateFeeAmt = 0.00;
		feeAmt = 0.00;
		dctAmt = 0.00;
		totAmt = 0.00;
		prctlAmt = 0.00;
		rfndStat = "";
		rfndAmt = 0.00;
		payTp = "";
		custNo = "";
		custName = "";
		curr = "";
		cashRemFlg = "";
		payAcct = "";
		payAcctName = "";
		payeeAcct = "";
		payeeAcctName = "";
		wdrMeth = "";
		vchTp = "";
		vchNo = "";
		vchDate = "";
		certTp = "";
		certNo = "";
		sumCode = "";
		sumDesc = "";
		prtStat = "";
		payNo = "";
		name = "";
		oweMonth = "";
		addr = "";
		ctctPhoneNo = "";
		billNo = "";
		payDate = "";
		revsDate = "";
		revsSeq = "";
		revsDesc = "";
		revsRetCode = "";
		revsRetMsg = "";
		chkFlg = "";
		chkNo = "";
		clrDate = "";
		chkStat = "";
		errTp = "";
		retCode = "";
		retMsg = "";
		procNum = 0;
		lockStat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		openId = "";
		msgClob = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public BookDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		reqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
		reqTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_TIME");
		respDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RESP_DATE");
		respSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RESP_SEQ");
		tranTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_TP");
		tranCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_CODE");
		tranStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_STAT");
		reqHostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE");
		reqHostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		hostStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_STAT");
		dctFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_FLG");
		dctDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_DATE");
		dctSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_SEQ");
		dctStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_STAT");
		othDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_DATE");
		othSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SEQ");
		othStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_STAT");
		seqTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SEQ_TP");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		legaNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LEGA_NO");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		entrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_NO");
		entrName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_NAME");
		subEntrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUB_ENTR_NO");
		subEntrName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUB_ENTR_NAME");
		belongBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BELONG_BRCH");
		termNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TERM_NO");
		tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
		openCustBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH");
		authTlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].AUTH_TLR_NO");
		authBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].AUTH_BRCH");
		insptTlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSPT_TLR_NO");
		insptBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSPT_BRCH");
		recvSndFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RECV_SND_FLG");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT")) {
			amt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].LATE_FEE_AMT")) {
			lateFeeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].LATE_FEE_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
			feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT")) {
			prctlAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT");
		}
		rfndStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RFND_STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT")) {
			rfndAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT");
		}
		payTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_TP");
		custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
		openId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPEN_ID");
		custName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NAME");
		curr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CURR");
		cashRemFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CASH_REM_FLG");
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		payeeAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME");
		wdrMeth = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].WDR_METH");
		vchTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].VCH_TP");
		vchNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].VCH_NO");
		vchDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].VCH_DATE");
		certTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_TP");
		certNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_NO");
		sumCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_CODE");
		sumDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_DESC");
		prtStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PRT_STAT");
		payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
		name = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NAME");
		oweMonth = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OWE_MONTH");
		addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
		ctctPhoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CTCT_PHONE_NO");
		billNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BILL_NO");
		payDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_DATE");
		revsDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_DATE");
		revsSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_SEQ");
		revsDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_DESC");
		revsRetCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_RET_CODE");
		revsRetMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_RET_MSG");
		chkFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_FLG");
		chkNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_NO");
		clrDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_DATE");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		errTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_TP");
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public BookDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		reqDate = (String) map.get("REQ_DATE");
		reqSeq = (String) map.get("REQ_SEQ");
		reqTime = (String) map.get("REQ_TIME");
		respDate = (String) map.get("RESP_DATE");
		respSeq = (String) map.get("RESP_SEQ");
		tranTp = (String) map.get("TRAN_TP");
		tranCode = (String) map.get("TRAN_CODE");
		tranStat = (String) map.get("TRAN_STAT");
		reqHostDate = (String) map.get("REQ_HOST_DATE");
		reqHostSeq = (String) map.get("REQ_HOST_SEQ");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		hostStat = (String) map.get("HOST_STAT");
		dctFlg = (String) map.get("DCT_FLG");
		dctDate = (String) map.get("DCT_DATE");
		dctSeq = (String) map.get("DCT_SEQ");
		dctStat = (String) map.get("DCT_STAT");
		othDate = (String) map.get("OTH_DATE");
		othSeq = (String) map.get("OTH_SEQ");
		othStat = (String) map.get("OTH_STAT");
		seqTp = (String) map.get("SEQ_TP");
		chnlNo = (String) map.get("CHNL_NO");
		legaNo = (String) map.get("LEGA_NO");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		entrNo = (String) map.get("ENTR_NO");
		entrName = (String) map.get("ENTR_NAME");
		subEntrNo = (String) map.get("SUB_ENTR_NO");
		subEntrName = (String) map.get("SUB_ENTR_NAME");
		belongBrch = (String) map.get("BELONG_BRCH");
		termNo = (String) map.get("TERM_NO");
		tlrNo = (String) map.get("TLR_NO");
		brch = (String) map.get("BRCH");
		openCustBrch = (String) map.get("OPEN_CUST_BRCH");
		authTlrNo = (String) map.get("AUTH_TLR_NO");
		authBrch = (String) map.get("AUTH_BRCH");
		insptTlrNo = (String) map.get("INSPT_TLR_NO");
		insptBrch = (String) map.get("INSPT_BRCH");
		recvSndFlg = (String) map.get("RECV_SND_FLG");
		if (map.get("AMT") != null) {
			amt = Double.parseDouble(map.get("AMT").toString());
		}
		if (map.get("LATE_FEE_AMT") != null) {
			lateFeeAmt = Double.parseDouble(map.get("LATE_FEE_AMT").toString());
		}
		if (map.get("FEE_AMT") != null) {
			feeAmt = Double.parseDouble(map.get("FEE_AMT").toString());
		}
		if (map.get("DCT_AMT") != null) {
			dctAmt = Double.parseDouble(map.get("DCT_AMT").toString());
		}
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("PRCTL_AMT") != null) {
			prctlAmt = Double.parseDouble(map.get("PRCTL_AMT").toString());
		}
		rfndStat = (String) map.get("RFND_STAT");
		if (map.get("RFND_AMT") != null) {
			rfndAmt = Double.parseDouble(map.get("RFND_AMT").toString());
		}
		payTp = (String) map.get("PAY_TP");
		custNo = (String) map.get("CUST_NO");
		openId = (String) map.get("OPEN_ID");
		custName = (String) map.get("CUST_NAME");
		curr = (String) map.get("CURR");
		cashRemFlg = (String) map.get("CASH_REM_FLG");
		payAcct = (String) map.get("PAY_ACCT");
		payAcctName = (String) map.get("PAY_ACCT_NAME");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		payeeAcctName = (String) map.get("PAYEE_ACCT_NAME");
		wdrMeth = (String) map.get("WDR_METH");
		vchTp = (String) map.get("VCH_TP");
		vchNo = (String) map.get("VCH_NO");
		vchDate = (String) map.get("VCH_DATE");
		certTp = (String) map.get("CERT_TP");
		certNo = (String) map.get("CERT_NO");
		sumCode = (String) map.get("SUM_CODE");
		sumDesc = (String) map.get("SUM_DESC");
		prtStat = (String) map.get("PRT_STAT");
		payNo = (String) map.get("PAY_NO");
		name = (String) map.get("NAME");
		oweMonth = (String) map.get("OWE_MONTH");
		addr = (String) map.get("ADDR");
		ctctPhoneNo = (String) map.get("CTCT_PHONE_NO");
		billNo = (String) map.get("BILL_NO");
		payDate = (String) map.get("PAY_DATE");
		revsDate = (String) map.get("REVS_DATE");
		revsSeq = (String) map.get("REVS_SEQ");
		revsDesc = (String) map.get("REVS_DESC");
		revsRetCode = (String) map.get("REVS_RET_CODE");
		revsRetMsg = (String) map.get("REVS_RET_MSG");
		chkFlg = (String) map.get("CHK_FLG");
		chkNo = (String) map.get("CHK_NO");
		clrDate = (String) map.get("CLR_DATE");
		chkStat = (String) map.get("CHK_STAT");
		errTp = (String) map.get("ERR_TP");
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		lockStat = (String) map.get("LOCK_STAT");
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_TIME", CommUtil.trim(reqTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RESP_DATE", CommUtil.trim(respDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RESP_SEQ", CommUtil.trim(respSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_TP", CommUtil.trim(tranTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_CODE", CommUtil.trim(tranCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_STAT", CommUtil.trim(tranStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE", CommUtil.trim(reqHostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ", CommUtil.trim(reqHostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_STAT", CommUtil.trim(hostStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_FLG", CommUtil.trim(dctFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_DATE", CommUtil.trim(dctDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_SEQ", CommUtil.trim(dctSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_STAT", CommUtil.trim(dctStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_DATE", CommUtil.trim(othDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_STAT", CommUtil.trim(othStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SEQ_TP", CommUtil.trim(seqTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LEGA_NO", CommUtil.trim(legaNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_NO", CommUtil.trim(entrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_NAME", CommUtil.trim(entrName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUB_ENTR_NO", CommUtil.trim(subEntrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUB_ENTR_NAME", CommUtil.trim(subEntrName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BELONG_BRCH", CommUtil.trim(belongBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TERM_NO", CommUtil.trim(termNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH", CommUtil.trim(openCustBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].AUTH_TLR_NO", CommUtil.trim(authTlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].AUTH_BRCH", CommUtil.trim(authBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INSPT_TLR_NO", CommUtil.trim(insptTlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].INSPT_BRCH", CommUtil.trim(insptBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RECV_SND_FLG", CommUtil.trim(recvSndFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].AMT", amt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LATE_FEE_AMT", lateFeeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRCTL_AMT", prctlAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_STAT", CommUtil.trim(rfndStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_AMT", rfndAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_TP", CommUtil.trim(payTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OPEN_ID", CommUtil.trim(openId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NAME", CommUtil.trim(custName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CURR", CommUtil.trim(curr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CASH_REM_FLG", CommUtil.trim(cashRemFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME", CommUtil.trim(payAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME", CommUtil.trim(payeeAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].WDR_METH", CommUtil.trim(wdrMeth));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].VCH_TP", CommUtil.trim(vchTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].VCH_NO", CommUtil.trim(vchNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].VCH_DATE", CommUtil.trim(vchDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_TP", CommUtil.trim(certTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_NO", CommUtil.trim(certNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_CODE", CommUtil.trim(sumCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_DESC", CommUtil.trim(sumDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRT_STAT", CommUtil.trim(prtStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NAME", CommUtil.trim(name));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OWE_MONTH", CommUtil.trim(oweMonth));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CTCT_PHONE_NO", CommUtil.trim(ctctPhoneNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BILL_NO", CommUtil.trim(billNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_DATE", CommUtil.trim(payDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_DATE", CommUtil.trim(revsDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_SEQ", CommUtil.trim(revsSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_DESC", CommUtil.trim(revsDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_RET_CODE", CommUtil.trim(revsRetCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_RET_MSG", CommUtil.trim(revsRetMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_FLG", CommUtil.trim(chkFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_NO", CommUtil.trim(chkNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_TP", CommUtil.trim(errTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "BookDO [platDate=" + platDate + ",platSeq=" + platSeq + ",reqDate=" + reqDate + ",reqSeq=" + reqSeq
				+ ",reqTime=" + reqTime + ",respDate=" + respDate + ",respSeq=" + respSeq + ",tranTp=" + tranTp
				+ ",tranCode=" + tranCode + ",tranStat=" + tranStat + ",reqHostDate=" + reqHostDate + ",reqHostSeq="
				+ reqHostSeq + ",hostDate=" + hostDate + ",hostSeq=" + hostSeq + ",hostStat=" + hostStat + ",dctFlg="
				+ dctFlg + ",dctDate=" + dctDate + ",dctSeq=" + dctSeq + ",dctStat=" + dctStat + ",othDate=" + othDate
				+ ",othSeq=" + othSeq + ",othStat=" + othStat + ",seqTp=" + seqTp + ",chnlNo=" + chnlNo + ",legaNo="
				+ legaNo + ",busiNo=" + busiNo + ",busiName=" + busiName + ",entrNo=" + entrNo + ",entrName=" + entrName
				+ ",subEntrNo=" + subEntrNo + ",subEntrName=" + subEntrName + ",belongBrch=" + belongBrch + ",termNo="
				+ termNo + ",tlrNo=" + tlrNo + ",brch=" + brch + ",authTlrNo=" + authTlrNo + ",authBrch=" + authBrch
				+ ",insptTlrNo=" + insptTlrNo + ",insptBrch=" + insptBrch + ",recvSndFlg=" + recvSndFlg + ",amt=" + amt
				+ ",lateFeeAmt=" + lateFeeAmt + ",feeAmt=" + feeAmt + ",dctAmt=" + dctAmt + ",totAmt=" + totAmt
				+ ",prctlAmt=" + prctlAmt + ",rfndStat=" + rfndStat + ",rfndAmt=" + rfndAmt + ",payTp=" + payTp
				+ ",custNo=" + custNo + ",custName=" + custName + ",curr=" + curr + ",cashRemFlg=" + cashRemFlg
				+ ",payAcct=" + payAcct + ",payAcctName=" + payAcctName + ",payeeAcct=" + payeeAcct + ",payeeAcctName="
				+ payeeAcctName + ",wdrMeth=" + wdrMeth + ",vchTp=" + vchTp + ",vchNo=" + vchNo + ",vchDate=" + vchDate
				+ ",certTp=" + certTp + ",certNo=" + certNo + ",sumCode=" + sumCode + ",sumDesc=" + sumDesc
				+ ",prtStat=" + prtStat + ",payNo=" + payNo + ",oweMonth=" + oweMonth + ",addr=" + addr
				+ ",ctctPhoneNo=" + ctctPhoneNo + ",billNo=" + billNo + ",payDate=" + payDate + ",revsDate=" + revsDate
				+ ",revsSeq=" + revsSeq + ",revsDesc=" + revsDesc + ",revsRetCode=" + revsRetCode + ",revsRetMsg="
				+ revsRetMsg + ",chkFlg=" + chkFlg + ",chkNo=" + chkNo + ",clrDate=" + clrDate + ",chkStat=" + chkStat
				+ ",errTp=" + errTp + ",retCode=" + retCode + ",retMsg=" + retMsg + ",procNum=" + procNum + ",lockStat="
				+ lockStat + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk
				+ ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
	}

	public String getOpenCustBrch() {
		return openCustBrch;
	}

	public void setOpenCustBrch(String openCustBrch) {
		this.openCustBrch = openCustBrch;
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

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	public String getTranStat() {
		return tranStat;
	}

	public void setTranStat(String tranStat) {
		this.tranStat = tranStat;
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

	public String getDctFlg() {
		return dctFlg;
	}

	public void setDctFlg(String dctFlg) {
		this.dctFlg = dctFlg;
	}

	public String getDctDate() {
		return dctDate;
	}

	public void setDctDate(String dctDate) {
		this.dctDate = dctDate;
	}

	public String getDctSeq() {
		return dctSeq;
	}

	public void setDctSeq(String dctSeq) {
		this.dctSeq = dctSeq;
	}

	public String getDctStat() {
		return dctStat;
	}

	public void setDctStat(String dctStat) {
		this.dctStat = dctStat;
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

	public String getSeqTp() {
		return seqTp;
	}

	public void setSeqTp(String seqTp) {
		this.seqTp = seqTp;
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

	public String getBelongBrch() {
		return belongBrch;
	}

	public void setBelongBrch(String belongBrch) {
		this.belongBrch = belongBrch;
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

	public String getInsptBrch() {
		return insptBrch;
	}

	public void setInsptBrch(String insptBrch) {
		this.insptBrch = insptBrch;
	}

	public String getRecvSndFlg() {
		return recvSndFlg;
	}

	public void setRecvSndFlg(String recvSndFlg) {
		this.recvSndFlg = recvSndFlg;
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

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public double getPrctlAmt() {
		return prctlAmt;
	}

	public void setPrctlAmt(double prctlAmt) {
		this.prctlAmt = prctlAmt;
	}

	public String getRfndStat() {
		return rfndStat;
	}

	public void setRfndStat(String rfndStat) {
		this.rfndStat = rfndStat;
	}

	public double getRfndAmt() {
		return rfndAmt;
	}

	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getOpenId() {
		return openId;
	}

	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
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

	public String getPayAcct() {
		return payAcct;
	}

	public void setPayAcct(String payAcct) {
		this.payAcct = payAcct;
	}

	public String getPayAcctName() {
		return payAcctName;
	}

	public void setPayAcctName(String payAcctName) {
		this.payAcctName = payAcctName;
	}

	public String getPayeeAcct() {
		return payeeAcct;
	}

	public void setPayeeAcct(String payeeAcct) {
		this.payeeAcct = payeeAcct;
	}

	public String getPayeeAcctName() {
		return payeeAcctName;
	}

	public void setPayeeAcctName(String payeeAcctName) {
		this.payeeAcctName = payeeAcctName;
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

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCtctPhoneNo() {
		return ctctPhoneNo;
	}

	public void setCtctPhoneNo(String ctctPhoneNo) {
		this.ctctPhoneNo = ctctPhoneNo;
	}

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getPayDate() {
		return payDate;
	}

	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}

	public String getRevsDate() {
		return revsDate;
	}

	public void setRevsDate(String revsDate) {
		this.revsDate = revsDate;
	}

	public String getRevsSeq() {
		return revsSeq;
	}

	public void setRevsSeq(String revsSeq) {
		this.revsSeq = revsSeq;
	}

	public String getRevsDesc() {
		return revsDesc;
	}

	public void setRevsDesc(String revsDesc) {
		this.revsDesc = revsDesc;
	}

	public String getRevsRetCode() {
		return revsRetCode;
	}

	public void setRevsRetCode(String revsRetCode) {
		this.revsRetCode = revsRetCode;
	}

	public String getRevsRetMsg() {
		return revsRetMsg;
	}

	public void setRevsRetMsg(String revsRetMsg) {
		this.revsRetMsg = revsRetMsg;
	}

	public String getChkFlg() {
		return chkFlg;
	}

	public void setChkFlg(String chkFlg) {
		this.chkFlg = chkFlg;
	}

	public String getChkNo() {
		return chkNo;
	}

	public void setChkNo(String chkNo) {
		this.chkNo = chkNo;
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

	public long getProcNum() {
		return procNum;
	}

	public void setProcNum(long procNum) {
		this.procNum = procNum;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
	}

	public String getLastUptTime() {
		return lastUptTime;
	}

	public void setLastUptTime(String lastUptTime) {
		this.lastUptTime = lastUptTime;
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

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
