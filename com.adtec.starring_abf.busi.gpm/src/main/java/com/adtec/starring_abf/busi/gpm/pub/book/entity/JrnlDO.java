package com.adtec.starring_abf.busi.gpm.pub.book.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class JrnlDO {

	public static final String TRAN_STAT_NOR = "01"; // 正常
	public static final String TRAN_STAT_ABNOR = "02"; // 异常

	public static final String TRAN_STAT_SUCC = "0";// 交易成功
	public static final String TRAN_STAT_FALSE = "1";// 交易失败

	public static final String TRAN_STAT_NORMAL = "01";// 交易成功
	public static final String TRAN_STAT_ABNORMAL = "02";// 交易异常

	public static final String TRAN_STAT_SUCC_MSG = "交易成功";
	public static final String TRAN_STAT_SUCC_CODE = "00000000";

	public static final String TRAN_STAT_FALSE_MSG = "交易失败";
	public static final String TRAN_STAT_FALSE_CODE = "99999999";

	private String platDate;
	private String platSeq;
	private String tntNo;
	private String nodeNo;
	private String sysDt;
	private String wholeSeq;
	private String reqSys;
	private String reqDate;
	private String reqSeq;
	private String reqOrdNo;
	private String reqTime;
	private String respDate;
	private String respSeq;
	private String respOrdNo;
	private String chnlNo;
	private String legaNo;
	private String tranCode;
	private String busiNo;
	private String busiName;
	private String entrNo;
	private String entrName;
	private String termNo;
	private String tlrNo;
	private String brch;
	private String authTlrNo;
	private String authBrch;
	private String insptTlrNo;
	private String reptBrch;
	private String stat;
	private String retCode;
	private String retMsg;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;

	public JrnlDO() {
		platDate = "";
		platSeq = "";
		tntNo = "";
		nodeNo = "";
		sysDt = "";
		wholeSeq = "";
		reqSys = "";
		reqDate = "";
		reqSeq = "";
		reqOrdNo = "";
		reqTime = "";
		respDate = "";
		respSeq = "";
		respOrdNo = "";
		chnlNo = "";
		legaNo = "";
		tranCode = "";
		busiNo = "";
		busiName = "";
		entrNo = "";
		entrName = "";
		termNo = "";
		tlrNo = "";
		brch = "";
		authTlrNo = "";
		authBrch = "";
		insptTlrNo = "";
		reptBrch = "";
		stat = "";
		retCode = "";
		retMsg = "";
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
	public JrnlDO(int idx) {

		platDate = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].PLAT_SEQ");
		tntNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].TNT_NO");
		nodeNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].NODE_NO");
		sysDt = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].SYS_DT");
		wholeSeq = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].WHOLE_SEQ");
		reqSys = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].REQ_SYS");
		reqDate = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].REQ_SEQ");
		reqOrdNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].REQ_ORD_NO");
		reqTime = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].REQ_TIME");
		respDate = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].RESP_DATE");
		respSeq = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].RESP_SEQ");
		respOrdNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].RESP_ORD_NO");
		chnlNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].CHNL_NO");
		legaNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].LEGA_NO");
		tranCode = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].TRAN_CODE");
		busiNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].BUSI_NAME");
		entrNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].ENTR_NO");
		entrName = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].ENTR_NAME");
		termNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].TERM_NO");
		tlrNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].TLR_NO");
		brch = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].BRCH");
		authTlrNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].AUTH_TLR_NO");
		authBrch = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].AUTH_BRCH");
		insptTlrNo = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].INSPT_TLR_NO");
		reptBrch = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].REPT_BRCH");
		stat = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].STAT");
		retCode = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].RET_MSG");
		shortRmrk = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem("T_GPM_JRNL[" + idx + "].DAC");
	}

	/**
	 * 从数据库表DO构建到数据库数据对象
	 * 
	 * @param idx
	 */
	public void toDataPool(int idx) {
		ElemUtil.put("T_GPM_JRNL[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].TNT_NO", CommUtil.trim(tntNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].NODE_NO", CommUtil.trim(nodeNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].SYS_DT", CommUtil.trim(sysDt));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].WHOLE_SEQ", CommUtil.trim(wholeSeq));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].REQ_SYS", CommUtil.trim(reqSys));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].REQ_ORD_NO", CommUtil.trim(reqOrdNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].REQ_TIME", CommUtil.trim(reqTime));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].RESP_DATE", CommUtil.trim(respDate));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].RESP_SEQ", CommUtil.trim(respSeq));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].RESP_ORD_NO", CommUtil.trim(respOrdNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].LEGA_NO", CommUtil.trim(legaNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].TRAN_CODE", CommUtil.trim(tranCode));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].ENTR_NO", CommUtil.trim(entrNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].ENTR_NAME", CommUtil.trim(entrName));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].TERM_NO", CommUtil.trim(termNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].AUTH_TLR_NO", CommUtil.trim(authTlrNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].AUTH_BRCH", CommUtil.trim(authBrch));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].INSPT_TLR_NO", CommUtil.trim(insptTlrNo));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].REPT_BRCH", CommUtil.trim(reptBrch));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_JRNL[" + idx + "].DAC", CommUtil.trim(dac));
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

	@Override
	public String toString() {
		return "JrnlDO_1_00_001 [platDate=" + platDate + ", platSeq=" + platSeq + ", tntNo=" + tntNo + ", nodeNo="
				+ nodeNo + ", sysDt=" + sysDt + ", wholeSeq=" + wholeSeq + ", reqSys=" + reqSys + ", reqDate=" + reqDate
				+ ", reqSeq=" + reqSeq + ", reqOrdNo=" + reqOrdNo + ", reqTime=" + reqTime + ", respDate=" + respDate
				+ ", respSeq=" + respSeq + ", respOrdNo=" + respOrdNo + ", chnlNo=" + chnlNo + ", legaNo=" + legaNo
				+ ", tranCode=" + tranCode + ", busiNo=" + busiNo + ", busiName=" + busiName + ", entrNo=" + entrNo
				+ ", entrName=" + entrName + ", termNo=" + termNo + ", tlrNo=" + tlrNo + ", brch=" + brch
				+ ", authTlrNo=" + authTlrNo + ", authBrch=" + authBrch + ", insptTlrNo=" + insptTlrNo + ", reptBrch="
				+ reptBrch + ", stat=" + stat + ", retCode=" + retCode + ", retMsg=" + retMsg + ", shortRmrk="
				+ shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}
}
