package com.adtec.starring_abf.busi.gpm.pub.book.entity;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : SvcJrnlDO_1_00_001<br>
 * 功能说明: 服务调用DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月27日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180627 		梁举仁	          创建
 */


import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class SvcJrnlDO {
	
	// 交易状态
	public static final String TRAN_STAT_READY = "00"; // 预计流水
	public static final String TRAN_STAT_SUCC = "01"; // 成功
	public static final String TRAN_STAT_FAIL = "02"; // 失败
	public static final String TRAN_STAT_OVERTIME = "03"; // 超时
	public static final String TRAN_STAT_REVERSE = "04"; // 已冲正
	public static final String TRAN_STAT_ASYN_NOTE = "11";//缴费结果待确认（用于异步缴费）
		
	// 服务流水标志
	public static final String SVC_FLAG_HOST = "00"; // 记账组件
	public static final String SVC_FLAG_THIRD = "01"; // 第三方
	
	//交易成功
	public static final String RET_CODE_SUCC = "00000000";
	public static final String RET_MSG_SUCC = "交易成功";
	
	// 差错标识
	public static final String ERR_TYPE_OK = "00"; // 正常
	public static final String ERR_TYPE_ERR = "01"; // 差错
	
	// 对账标志
	public static final String CHK_FLG_Y = "Y"; // Y-参与对账
	public static final String CHK_FLG_N = "N"; // N-不参与对账
	
	// 请求系统号
	public static final String REQ_SYS_FACT = "FAct"; //主机
	
	private String platDate;
	private String platSeq;
	private String sndRcvFlg;
	private String reqSys;
	private String reqDate;
	private String reqSeq;
	private String reqOrdNo;
	private String tranCode;
	private String svcTp;
	private String tranStat;
	private String respDate;
	private String respSeq;
	private String retCode;
	private String retMsg;
	private String chkFlg;
	private String clrDate;
	private String chkNo;
	private String errTp;
	private String payTp;
	private double amt;
	private String tfOutAcct;
	private String tfOutAcctName;
	private String tfInAcct;
	private String tfInAcctName;
	private String sumCode;
	private String sumDesc;
	private String revsDate;
	private String revsSeq;
	private String revsRetCode;
	private String revsRetMsg;
	private String tabName;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;
	public SvcJrnlDO(){
		platDate = "";
		platSeq = "";
		sndRcvFlg = "";
		reqSys = "";
		reqDate = "";
		reqSeq = "";
		reqOrdNo = "";
		tranCode = "";
		svcTp = "";
		tranStat = "";
		respDate = "";
		respSeq = "";
		retCode = "";
		retMsg = "";
		chkFlg = "";
		clrDate = "";
		chkNo = "";
		errTp = "";
		payTp = "";
		amt = 0.00;
		tfOutAcct = "";
		tfOutAcctName = "";
		tfInAcct = "";
		tfInAcctName = "";
		sumCode = "";
		sumDesc = "";
		revsDate = "";
		revsSeq = "";
		revsRetCode = "";
		revsRetMsg = "";
		tabName = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}
	
	/**
	 * 从数据库表数据对象构造实例
	 * @param idx
	 */
	public SvcJrnlDO(int idx){
		
		platDate=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].PLAT_DATE");
		platSeq=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].PLAT_SEQ");
		sndRcvFlg=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].RECV_SND_FLG");
		reqSys=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REQ_SYS");
		reqDate=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REQ_DATE");
		reqSeq=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REQ_SEQ");
		reqOrdNo=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REQ_ORD_NO");
		tranCode=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TRAN_CODE");
		svcTp=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].SVC_TP");
		tranStat=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TRAN_STAT");
		respDate=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].RESP_DATE");
		respSeq=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].RESP_SEQ");
		retCode=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].RET_CODE");
		retMsg=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].RET_MSG");
		chkFlg=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].CHK_FLG");
		clrDate=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].CLR_DATE");
		chkNo=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].CHK_NO");
		errTp=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].ERR_TP");
		payTp=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].PAY_TP");
		amt=ElemUtil.get("T_GPM_SVC_JRNL["+idx+"].AMT")==null?0.00:(double)ElemUtil.get("T_GPM_SVC_JRNL["+idx+"].AMT");
		tfOutAcct=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TF_OUT_ACCT");
		tfOutAcctName=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TF_OUT_ACCT_NAME");
		tfInAcct=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TF_IN_ACCT");
		tfInAcctName=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TF_IN_ACCT_NAME");
		sumCode=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].SUM_CODE");
		sumDesc=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].SUM_DESC");
		revsDate=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REVS_DATE");
		revsSeq=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REVS_SEQ");
		revsRetCode=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REVS_RET_CODE");
		revsRetMsg=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].REVS_RET_MSG");
		tabName=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].TAB_NAME");
		shortRmrk=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].SHORT_RMRK");
		midRmrk=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].MID_RMRK");
		longRmrk=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].LONG_RMRK");
		dac=(String)ElemUtil.trimElem("T_GPM_SVC_JRNL["+idx+"].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	
	public void toDataPool(int idx){
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].PLAT_DATE",CommUtil.trim(platDate));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].PLAT_SEQ",CommUtil.trim(platSeq));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].RECV_SND_FLG",CommUtil.trim(sndRcvFlg));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REQ_SYS",CommUtil.trim(reqSys));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REQ_DATE",CommUtil.trim(reqDate));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REQ_SEQ",CommUtil.trim(reqSeq));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REQ_ORD_NO",CommUtil.trim(reqOrdNo));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TRAN_CODE",CommUtil.trim(tranCode));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].SVC_TP",CommUtil.trim(svcTp));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TRAN_STAT",CommUtil.trim(tranStat));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].RESP_DATE",CommUtil.trim(respDate));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].RESP_SEQ",CommUtil.trim(respSeq));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].RET_CODE",CommUtil.trim(retCode));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].RET_MSG",CommUtil.trim(retMsg));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].CHK_FLG",CommUtil.trim(chkFlg));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].CLR_DATE",CommUtil.trim(clrDate));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].CHK_NO",CommUtil.trim(chkNo));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].ERR_TP",CommUtil.trim(errTp));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].PAY_TP",CommUtil.trim(payTp));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].AMT",amt);
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TF_OUT_ACCT",CommUtil.trim(tfOutAcct));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TF_OUT_ACCT_NAME",CommUtil.trim(tfOutAcctName));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TF_IN_ACCT",CommUtil.trim(tfInAcct));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TF_IN_ACCT_NAME",CommUtil.trim(tfInAcctName));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].SUM_CODE",CommUtil.trim(sumCode));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].SUM_DESC",CommUtil.trim(sumDesc));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REVS_DATE",CommUtil.trim(revsDate));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REVS_SEQ",CommUtil.trim(revsSeq));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REVS_RET_CODE",CommUtil.trim(revsRetCode));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].REVS_RET_MSG",CommUtil.trim(revsRetMsg));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].TAB_NAME",CommUtil.trim(tabName));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].SHORT_RMRK",CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].MID_RMRK",CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].LONG_RMRK",CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_SVC_JRNL["+idx+"].DAC",CommUtil.trim(dac));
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

	public String getSndRcvFlg() {
		return sndRcvFlg;
	}

	public void setSndRcvFlg(String sndRcvFlg) {
		this.sndRcvFlg = sndRcvFlg;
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

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
	}

	public String getSvcTp() {
		return svcTp;
	}

	public void setSvcTp(String svcTp) {
		this.svcTp = svcTp;
	}

	public String getTranStat() {
		return tranStat;
	}

	public void setTranStat(String tranStat) {
		this.tranStat = tranStat;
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

	public String getChkNo() {
		return clrDate;
	}

	public void setChkNo(String chkNo) {
		this.chkNo = chkNo;
	}
	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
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

	public String getTabName() {
		return tabName;
	}

	public void setTabName(String tabName) {
		this.tabName = tabName;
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
		return "SvcJrnlDO_1_00_001 [platDate=" + platDate + ", platSeq=" + platSeq + ", sndRcvFlg=" + sndRcvFlg
				+ ", reqSys=" + reqSys + ", reqDate=" + reqDate + ", reqSeq=" + reqSeq + ", reqOrdNo=" + reqOrdNo
				+ ", tranCode=" + tranCode + ", svcTp=" + svcTp + ", tranStat=" + tranStat + ", respDate=" + respDate
				+ ", respSeq=" + respSeq + ", retCode=" + retCode + ", retMsg=" + retMsg + ", chkFlg=" + chkFlg
				+ ", clrDate=" + clrDate + ", errTp=" + errTp + ", payTp=" + payTp + ", amt=" + amt + ", tfOutAcct="
				+ tfOutAcct + ", tfOutAcctName=" + tfOutAcctName + ", tfInAcct=" + tfInAcct + ", tfInAcctName="
				+ tfInAcctName + ", sumCode=" + sumCode + ", sumDesc=" + sumDesc + ", revsDate=" + revsDate
				+ ", revsSeq=" + revsSeq + ", revsRetCode=" + revsRetCode + ", revsRetMsg=" + revsRetMsg + ", tabName="
				+ tabName + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac="
				+ dac + "]";
	}
}
