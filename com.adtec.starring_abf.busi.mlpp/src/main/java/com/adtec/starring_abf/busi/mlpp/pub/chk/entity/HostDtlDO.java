package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : HostDtlDO
 * 功能说明: 核心对账明细表
 */
public class HostDtlDO {

	private static final String TABLE_NAME = "T_MLPP_HOST_DTL";
	
	public static final String CHK_STAT_INIT="00";
	public static final String CHK_STAT_EQUAL="11";
	public static final String CHK_STAT_MORE_ZERO="10";
	public static final String CHK_STAT_ZERO_MORE="01";

	private String chkDate;// 对账日期
	private String chkStat;// 对账日期
	private String batNo;// 批次号
	private String tranCode;// 交易代码
	private String agtBusiNo;// 代理业务号
	private String busiNo;// 业务编号
	private String entrNo;// 单位编号
	private String entrName;// 单位名称
	private String curr;// 币种
	private String cashRemFlg;// 钞汇标志
	private String chnlNo;// 渠道号
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String reqDate;// 请求日期
	private String reqSeq;// 请求流水
	private String brch;// 机构
	private String openCustBrch;// 开客户机构
	private String recvPayFlg;// 收付标志
	private String payAcct;// 付款账号
	private String payeeAcct;// 收款账号
	private double tranAmt;// 交易金额
	private double feeAmt;// 手续费金额

	private String frzNo;
	private String sumCode;// 摘要代码
	private String data;// 数据
	private String sys;// 系统

	/*
	 * 初始化
	 */
	public HostDtlDO() {

		chkDate = "";
		chkStat = "";
		batNo = "";
		tranCode = "";
		agtBusiNo = "";
		busiNo = "";
		entrNo = "";
		entrName = "";
		curr = "";
		cashRemFlg = "";
		chnlNo = "";
		hostDate = "";
		hostSeq = "";
		reqDate = "";
		reqSeq = "";
		brch = "";
		openCustBrch = "";
		recvPayFlg = "";
		payAcct = "";
		payeeAcct = "";
		tranAmt = 0.00;
		feeAmt = 0.00;
		sumCode = "";
		data = "";
		frzNo = "";
		sys = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public HostDtlDO(int idx) {
		chkDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_DATE");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		batNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BAT_NO");
		tranCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_CODE");
		agtBusiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].AGT_BUSI_NO");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		entrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_NO");
		entrName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENTR_NAME");
		curr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CURR");
		cashRemFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CASH_REM_FLG");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		reqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
		openCustBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH");
		recvPayFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RECV_PAY_FLG");
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT")) {
			tranAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
			feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
		}
		frzNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FRZ_NO");
		sumCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SUM_CODE");
		data = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DATA");
		sys = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SYS");
	}

	/*
	 * 从map构造实例
	 */
	public HostDtlDO(Map<String, Object> map) {
		chkDate = (String) map.get("CHK_DATE");
		chkDate = (String) map.get("CHK_STAT");
		batNo = (String) map.get("BAT_NO");
		tranCode = (String) map.get("TRAN_CODE");
		agtBusiNo = (String) map.get("AGT_BUSI_NO");
		busiNo = (String) map.get("BUSI_NO");
		entrNo = (String) map.get("ENTR_NO");
		entrName = (String) map.get("ENTR_NAME");
		curr = (String) map.get("CURR");
		cashRemFlg = (String) map.get("CASH_REM_FLG");
		chnlNo = (String) map.get("CHNL_NO");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		reqDate = (String) map.get("REQ_DATE");
		reqSeq = (String) map.get("REQ_SEQ");
		brch = (String) map.get("BRCH");
		openCustBrch = (String) map.get("OPEN_CUST_BRCH");
		recvPayFlg = (String) map.get("RECV_PAY_FLG");
		payAcct = (String) map.get("PAY_ACCT");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		if (map.get("TRAN_AMT") != null) {
			tranAmt = Double.parseDouble(map.get("TRAN_AMT").toString());
		}
		if (map.get("FEE_AMT") != null) {
			feeAmt = Double.parseDouble(map.get("FEE_AMT").toString());
		}
		frzNo = (String) map.get("FRZ_NO");
		sumCode = (String) map.get("SUM_CODE");
		data = (String) map.get("DATA");
		sys = (String) map.get("SYS");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_DATE", CommUtil.trim(chkDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BAT_NO", CommUtil.trim(batNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_CODE", CommUtil.trim(tranCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].AGT_BUSI_NO", CommUtil.trim(agtBusiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_NO", CommUtil.trim(entrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENTR_NAME", CommUtil.trim(entrName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CURR", CommUtil.trim(curr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CASH_REM_FLG", CommUtil.trim(cashRemFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH", CommUtil.trim(openCustBrch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RECV_PAY_FLG", CommUtil.trim(recvPayFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FRZ_NO", CommUtil.trim(frzNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUM_CODE", CommUtil.trim(sumCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DATA", CommUtil.trim(data));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SYS", CommUtil.trim(sys));
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public String getFrzNo() {
		return frzNo;
	}

	public void setFrzNo(String frzNo) {
		this.frzNo = frzNo;
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	public String getAgtBusiNo() {
		return agtBusiNo;
	}

	public void setAgtBusiNo(String agtBusiNo) {
		this.agtBusiNo = agtBusiNo;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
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

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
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

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getOpenCustBrch() {
		return openCustBrch;
	}

	public void setOpenCustBrch(String openCustBrch) {
		this.openCustBrch = openCustBrch;
	}

	public String getRecvPayFlg() {
		return recvPayFlg;
	}

	public void setRecvPayFlg(String recvPayFlg) {
		this.recvPayFlg = recvPayFlg;
	}

	public String getPayAcct() {
		return payAcct;
	}

	public void setPayAcct(String payAcct) {
		this.payAcct = payAcct;
	}

	public String getPayeeAcct() {
		return payeeAcct;
	}

	public void setPayeeAcct(String payeeAcct) {
		this.payeeAcct = payeeAcct;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public String getSumCode() {
		return sumCode;
	}

	public void setSumCode(String sumCode) {
		this.sumCode = sumCode;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getSys() {
		return sys;
	}

	public void setSys(String sys) {
		this.sys = sys;
	}
}
