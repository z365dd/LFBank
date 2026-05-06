package com.adtec.starring_abf.busi.mlpp.pub.exp.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : ExpBookDO
 * 功能说明: 异常任务登记表
 */
public class ExpBookDO {

	private static final String TABLE_NAME = "T_MLPP_EXP_BOOK";

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String regTime;// 登记时间
	private String tabName;// 表名称
	private String tranTp;// 交易类型
	private String tranCode;// 交易代码
	private String tranStat;// 交易状态
	private String reqHostDate;// 请求主机日期
	private String reqHostSeq;// 请求主机流水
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
	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String recvSndFlg;// 来往标志
	private String custNo;// 客户号
	private String payAcct;// 付款账号
	private String payAcctName;// 付款账户名称
	private String payeeAcct;// 收款账号
	private String payeeAcctName;// 收款账户名称
	private String payNo;// 缴费号
	private String revsDate;// 冲正日期
	private String revsSeq;// 冲正流水
	private String revsDesc;// 冲正描述
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private long procNum;// 处理数量
	private String lockStat;// 锁定状态
	private String lastUptTime;// 最后更新时间
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注

	/*
	 * 初始化
	 */
	public ExpBookDO() {

		platDate = "";
		platSeq = "";
		regTime = "";
		tabName = "";
		tranTp = "";
		tranCode = "";
		tranStat = "";
		reqHostDate = "";
		reqHostSeq = "";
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
		busiNo = "";
		busiName = "";
		recvSndFlg = "";
		custNo = "";
		payAcct = "";
		payAcctName = "";
		payeeAcct = "";
		payeeAcctName = "";
		payNo = "";
		revsDate = "";
		revsSeq = "";
		revsDesc = "";
		retCode = "";
		retMsg = "";
		procNum = 0;
		lockStat = "";
		lastUptTime = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public ExpBookDO(int idx) {
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		regTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_TIME");
		tabName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TAB_NAME");
		tranTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_TP");
		tranCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_CODE");
		tranStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_STAT");
		reqHostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE");
		reqHostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ");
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
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		recvSndFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RECV_SND_FLG");
		custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
		payAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT");
		payAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME");
		payeeAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT");
		payeeAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME");
		payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
		revsDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_DATE");
		revsSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_SEQ");
		revsDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REVS_DESC");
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
	}

	/*
	 * 从map构造实例
	 */
	public ExpBookDO(Map<String, Object> map) {
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		regTime = (String) map.get("REG_TIME");
		tabName = (String) map.get("TAB_NAME");
		tranTp = (String) map.get("TRAN_TP");
		tranCode = (String) map.get("TRAN_CODE");
		tranStat = (String) map.get("TRAN_STAT");
		reqHostDate = (String) map.get("REQ_HOST_DATE");
		reqHostSeq = (String) map.get("REQ_HOST_SEQ");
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
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		recvSndFlg = (String) map.get("RECV_SND_FLG");
		custNo = (String) map.get("CUST_NO");
		payAcct = (String) map.get("PAY_ACCT");
		payAcctName = (String) map.get("PAY_ACCT_NAME");
		payeeAcct = (String) map.get("PAYEE_ACCT");
		payeeAcctName = (String) map.get("PAYEE_ACCT_NAME");
		payNo = (String) map.get("PAY_NO");
		revsDate = (String) map.get("REVS_DATE");
		revsSeq = (String) map.get("REVS_SEQ");
		revsDesc = (String) map.get("REVS_DESC");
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
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_TIME", CommUtil.trim(regTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TAB_NAME", CommUtil.trim(tabName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_TP", CommUtil.trim(tranTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_CODE", CommUtil.trim(tranCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_STAT", CommUtil.trim(tranStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE", CommUtil.trim(reqHostDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ", CommUtil.trim(reqHostSeq));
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
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RECV_SND_FLG", CommUtil.trim(recvSndFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT", CommUtil.trim(payAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_ACCT_NAME", CommUtil.trim(payAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT", CommUtil.trim(payeeAcct));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAYEE_ACCT_NAME", CommUtil.trim(payeeAcctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_DATE", CommUtil.trim(revsDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_SEQ", CommUtil.trim(revsSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].REVS_DESC", CommUtil.trim(revsDesc));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
	}

	/*
	 * toString
	 */
	@Override
	public String toString() {
		return "ExpBookDO [platDate=" + platDate + ",platSeq=" + platSeq + ",regTime=" + regTime + ",tabName=" + tabName
				+ ",tranTp=" + tranTp + ",tranCode=" + tranCode + ",tranStat=" + tranStat + ",reqHostDate="
				+ reqHostDate + ",reqHostSeq=" + reqHostSeq + ",hostStat=" + hostStat + ",dctFlg=" + dctFlg
				+ ",dctDate=" + dctDate + ",dctSeq=" + dctSeq + ",dctStat=" + dctStat + ",othDate=" + othDate
				+ ",othSeq=" + othSeq + ",othStat=" + othStat + ",seqTp=" + seqTp + ",chnlNo=" + chnlNo + ",busiNo="
				+ busiNo + ",busiName=" + busiName + ",recvSndFlg=" + recvSndFlg + ",custNo=" + custNo + ",payAcct="
				+ payAcct + ",payAcctName=" + payAcctName + ",payeeAcct=" + payeeAcct + ",payeeAcctName="
				+ payeeAcctName + ",payNo=" + payNo + ",revsDate=" + revsDate + ",revsSeq=" + revsSeq + ",revsDesc="
				+ revsDesc + ",retCode=" + retCode + ",retMsg=" + retMsg + ",procNum=" + procNum + ",lockStat="
				+ lockStat + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk
				+ ",longRmrk=" + longRmrk + "]";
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

	public String getRegTime() {
		return regTime;
	}

	public void setRegTime(String regTime) {
		this.regTime = regTime;
	}

	public String getTabName() {
		return tabName;
	}

	public void setTabName(String tabName) {
		this.tabName = tabName;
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

	public String getRecvSndFlg() {
		return recvSndFlg;
	}

	public void setRecvSndFlg(String recvSndFlg) {
		this.recvSndFlg = recvSndFlg;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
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

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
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
}
