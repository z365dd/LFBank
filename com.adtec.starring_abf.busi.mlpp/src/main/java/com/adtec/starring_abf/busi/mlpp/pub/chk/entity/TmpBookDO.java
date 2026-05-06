package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : TmpBookDO
 * 功能说明: 登记簿临时表
 */
public class TmpBookDO {

	public static final String TABLE_NAME = "T_MLPP_TMP_BOOK";

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String reqDate;// 请求日期
	private String reqSeq;// 请求流水
	private String seqTp;

	private String tranStat;// 交易状态
	private String chnlNo;// 渠道
	private String reqHostDate;// 请求主机日期
	private String reqHostSeq;// 请求主机流水
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水
	private String hostStat;// 核心状态
	private String othDate;// 第三方日期
	private String othSeq;// 第三方流水
	private String othStat;// 第三方状态
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private double feeAmt;// 手续费金额
	private double dctAmt;// 优惠金额
	private double totAmt;// 总金额
	private double prctlAmt;// 实际金额
	private String payAcct;// 付款账号
	private String payeeAcct;// 收款账号
	private String payNo;// 缴费号
	private String chkNo;// 对账编号
	private String chkStat;// 对账状态
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注

	/*
	 * 初始化
	 */
	public TmpBookDO() {
		chnlNo = "";
		platDate = "";
		platSeq = "";
		reqDate = "";
		reqSeq = "";
		tranStat = "";
		seqTp="";
		reqHostDate = "";
		reqHostSeq = "";
		hostDate = "";
		hostSeq = "";
		hostStat = "";
		othDate = "";
		othSeq = "";
		othStat = "";
		busiNo = "";
		busiName = "";
		feeAmt = 0.00;
		dctAmt = 0.00;
		totAmt = 0.00;
		prctlAmt = 0.00;
		payAcct = "";
		payeeAcct = "";
		payNo = "";
		chkNo = "";
		chkStat = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public TmpBookDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		reqDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_DATE");
		reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
		tranStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_STAT");
		seqTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SEQ_TP");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		reqHostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE");
		reqHostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ");
		hostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_DATE");
		hostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_SEQ");
		hostStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].HOST_STAT");
		othDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_DATE");
		othSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SEQ");
		othStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_STAT");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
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
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
		chkNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_NO");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
	}

	/*
	 * 从map构造实例
	 */
	public TmpBookDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		reqDate = (String) map.get("REQ_DATE");
		reqSeq = (String) map.get("REQ_SEQ");
		tranStat = (String) map.get("TRAN_STAT");
		seqTp = (String) map.get("SEQ_TP");
		chnlNo = (String) map.get("CHNL_NO");
		reqHostDate = (String) map.get("REQ_HOST_DATE");
		reqHostSeq = (String) map.get("REQ_HOST_SEQ");
		hostDate = (String) map.get("HOST_DATE");
		hostSeq = (String) map.get("HOST_SEQ");
		hostStat = (String) map.get("HOST_STAT");
		othDate = (String) map.get("OTH_DATE");
		othSeq = (String) map.get("OTH_SEQ");
		othStat = (String) map.get("OTH_STAT");
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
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
		payAcct = (String) map.get("PAY_ACCT");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		payNo = (String) map.get("PAY_NO");
		chkNo = (String) map.get("CHK_NO");
		chkStat = (String) map.get("CHK_STAT");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_DATE", CommUtil.trim(reqDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_STAT", CommUtil.trim(tranStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SEQ_TP", CommUtil.trim(seqTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE", CommUtil.trim(reqHostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ", CommUtil.trim(reqHostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].HOST_STAT", CommUtil.trim(hostStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_DATE", CommUtil.trim(othDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_STAT", CommUtil.trim(othStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRCTL_AMT", prctlAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_NO", CommUtil.trim(chkNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
	}



	@Override
	public String toString() {
		return "TmpBookDO [platDate=" + platDate + ", platSeq=" + platSeq + ", reqDate=" + reqDate + ", reqSeq="
				+ reqSeq + ", seqTp=" + seqTp + ", tranStat=" + tranStat + ", chnlNo=" + chnlNo + ", reqHostDate="
				+ reqHostDate + ", reqHostSeq=" + reqHostSeq + ", hostDate=" + hostDate + ", hostSeq=" + hostSeq
				+ ", hostStat=" + hostStat + ", othDate=" + othDate + ", othSeq=" + othSeq + ", othStat=" + othStat
				+ ", busiNo=" + busiNo + ", busiName=" + busiName + ", feeAmt=" + feeAmt + ", dctAmt=" + dctAmt
				+ ", totAmt=" + totAmt + ", prctlAmt=" + prctlAmt + ", payAcct=" + payAcct + ", payeeAcct=" + payeeAcct
				+ ", payNo=" + payNo + ", chkNo=" + chkNo + ", chkStat=" + chkStat + ", shortRmrk=" + shortRmrk
				+ ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + "]";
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

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getChkNo() {
		return chkNo;
	}

	public void setChkNo(String chkNo) {
		this.chkNo = chkNo;
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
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
}
