package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryBookDtlResDTO {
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
	private String chnlNo;
	private String legaNo;
	private String tranCode;
	private String busiTp;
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
	private String tranTp;
	private String payTpName;
	private String agentPayeePayFlg;
	private String recvSndFlg;
	private String seqTp;
	private String stat;
	private String retCode;
	private String retMsg;
	private String chkFlg;
	private String clrDate;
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
	private String msgClob;
	private String pageTmplNo;
	
	public static final String TRAN_TP_01 = "01"; // 缴费
	public static final String TRAN_TP_02 = "02"; // 预付款
	public static final String TRAN_TP_03 = "03"; // 营收款
	public static final String TRAN_TP_04 = "04"; // 非联网缴费
	
	
	public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
		ElemUtil.put(outElemName + "[0].PLAT_DATE", this.getPlatDate());// 平台日期
		ElemUtil.put(outElemName + "[0].PLAT_SEQ", this.getPlatSeq());// 平台流水号
		ElemUtil.put(outElemName + "[0].TNT_NO", this.getTntNo());// 租户号
		ElemUtil.put(outElemName + "[0].NODE_NO", this.getNodeNo());// 节点号
		ElemUtil.put(outElemName + "[0].SYS_DT", this.getSysDt());// 系统日期时间
		ElemUtil.put(outElemName + "[0].WHOLE_SEQ", this.getWholeSeq());// 全局流水号
		ElemUtil.put(outElemName + "[0].REQ_SYS", this.getReqSys());// 请求系统号
		ElemUtil.put(outElemName + "[0].REQ_DATE", this.getReqDate());// 请求日期
		ElemUtil.put(outElemName + "[0].REQ_SEQ", this.getReqSeq());// 请求流水号
		ElemUtil.put(outElemName + "[0].REQ_PLAT_SEQ", this.getReqPlatSeq());// 请求平台流水
		ElemUtil.put(outElemName + "[0].REQ_ORD_NO", this.getReqOrdNo());// 请求订单号
		ElemUtil.put(outElemName + "[0].REQ_TIME", this.getReqTime());// 请求时间
		ElemUtil.put(outElemName + "[0].RESP_DATE", this.getRespDate());// 响应日期
		ElemUtil.put(outElemName + "[0].RESP_SEQ", this.getRespSeq());// 响应流水号
		ElemUtil.put(outElemName + "[0].HOST_DATE", this.getHostDate());// 主机日期
		ElemUtil.put(outElemName + "[0].HOST_SEQ", this.getHostSeq());// 主机流水号
		ElemUtil.put(outElemName + "[0].HOST_STAT", this.getHostStat());// 主机状态
		ElemUtil.put(outElemName + "[0].OTH_DATE", this.getOthDate());// 第三方日期
		ElemUtil.put(outElemName + "[0].OTH_SEQ", this.getOthSeq());// 第三方流水号
		ElemUtil.put(outElemName + "[0].OTH_STAT", this.getOthStat());// 第三方状态
		ElemUtil.put(outElemName + "[0].CHNL_NO", this.getChnlNo());// 渠道号
		ElemUtil.put(outElemName + "[0].LEGA_NO", this.getLegaNo());// 法人号
		ElemUtil.put(outElemName + "[0].TRAN_CODE", this.getTranCode());// 交易码
		ElemUtil.put(outElemName + "[0].BUSI_TP", this.getBusiTp());// 业务类型
		ElemUtil.put(outElemName + "[0].BUSI_NO", this.getBusiNo());// 业务编号
		ElemUtil.put(outElemName + "[0].BUSI_NAME", this.getBusiName());// 业务名称
		ElemUtil.put(outElemName + "[0].ENTR_NO", this.getEntrNo());// 单位编号
		ElemUtil.put(outElemName + "[0].ENTR_NAME", this.getEntrName());// 单位名称
		ElemUtil.put(outElemName + "[0].TERM_NO", this.getTermNo());// 终端号
		ElemUtil.put(outElemName + "[0].TLR_NO", this.getTlrNo());// 柜员号
		ElemUtil.put(outElemName + "[0].BRCH", this.getBrch());// 机构
		ElemUtil.put(outElemName + "[0].AUTH_TLR_NO", this.getAuthTlrNo());// 授权柜员
		ElemUtil.put(outElemName + "[0].AUTH_BRCH", this.getAuthBrch());// 授权机构
		ElemUtil.put(outElemName + "[0].INSPT_TLR_NO", this.getInsptTlrNo());// 复核柜员
		ElemUtil.put(outElemName + "[0].REPT_BRCH", this.getReptBrch());// 复核机构
		ElemUtil.put(outElemName + "[0].TRAN_TP", this.getTranTp());// 交易类型
		ElemUtil.put(outElemName + "[0].PAY_TP_NAME", this.getPayTpName());// 缴费类型名称
		ElemUtil.put(outElemName + "[0].AGENT_PAYEE_PAY_FLG", this.getAgentPayeePayFlg());// 代收付标志
		ElemUtil.put(outElemName + "[0].RECV_SND_FLG", this.getRecvSndFlg());// 来往账标志
		ElemUtil.put(outElemName + "[0].SEQ_TP", this.getSeqTp());// 流水类型
		ElemUtil.put(outElemName + "[0].STAT", this.getStat());// 状态
		ElemUtil.put(outElemName + "[0].RET_CODE", this.getRetCode());// 返回码
		ElemUtil.put(outElemName + "[0].RET_MSG", this.getRetMsg());// 返回信息
		ElemUtil.put(outElemName + "[0].CHK_FLG", this.getChkFlg());// 对账标志
		ElemUtil.put(outElemName + "[0].CLR_DATE", this.getClrDate());// 清算日期、清理日期
		ElemUtil.put(outElemName + "[0].CHK_STAT", this.getChkStat());// 对账状态
		ElemUtil.put(outElemName + "[0].ERR_TP", this.getErrTp());// 差错类型
		ElemUtil.put(outElemName + "[0].AMT", this.getAmt());// 金额
		ElemUtil.put(outElemName + "[0].LATE_FEE_AMT", this.getLateFeeAmt());// 滞纳金
		ElemUtil.put(outElemName + "[0].FEE_AMT", this.getFeeAmt());// 手续费金额
		ElemUtil.put(outElemName + "[0].TOT_AMT", this.getTotAmt());// 总金额
		ElemUtil.put(outElemName + "[0].PAY_TP", this.getPayTp());// 缴费类型
		ElemUtil.put(outElemName + "[0].CURR", this.getCurr());// 币种
		ElemUtil.put(outElemName + "[0].CASH_REM_FLG", this.getCashRemFlg());// 钞汇标志
		ElemUtil.put(outElemName + "[0].TF_OUT_ACCT", this.getTfOutAcct());// 转出账户
		ElemUtil.put(outElemName + "[0].TF_OUT_ACCT_NAME", this.getTfOutAcctName());// 转出账户名称
		ElemUtil.put(outElemName + "[0].TF_OUT_BANK", this.getTfOutBank());// 转出行号
		ElemUtil.put(outElemName + "[0].TF_IN_ACCT", this.getTfInAcct());// 转入账户
		ElemUtil.put(outElemName + "[0].TF_IN_ACCT_NAME", this.getTfInAcctName());// 转入账户名称
		ElemUtil.put(outElemName + "[0].TF_IN_BANK", this.getTfInBank());// 转入银行行号
		ElemUtil.put(outElemName + "[0].WDR_METH", this.getWdrMeth());// 支取方式
		ElemUtil.put(outElemName + "[0].VCH_TP", this.getVchTp());// 凭证类型
		ElemUtil.put(outElemName + "[0].VCH_NO", this.getVchNo());// 凭证号码
		ElemUtil.put(outElemName + "[0].VCH_DATE", this.getVchDate());// 凭证日期
		ElemUtil.put(outElemName + "[0].CERT_TP", this.getCertTp());// 证件类型
		ElemUtil.put(outElemName + "[0].CERT_NO", this.getCertNo());// 证件号码
		ElemUtil.put(outElemName + "[0].SUM_CODE", this.getSumCode());// 摘要代码
		ElemUtil.put(outElemName + "[0].PRT_STAT", this.getPrtStat());// 打印状态
		ElemUtil.put(outElemName + "[0].PAY_NO", this.getPayNo());// 缴费号
		ElemUtil.put(outElemName + "[0].OWE_MONTH", this.getOweMonth());// 欠费月份
		ElemUtil.put(outElemName + "[0].FEE_PROJ_NUM", this.getFeeProjNum());// 收费项条数
		ElemUtil.put(outElemName + "[0].AGENT_NAME", this.getAgentName());// 代理人名称
		ElemUtil.put(outElemName + "[0].RCPT_NO", this.getRcptNo());// 收据号
		ElemUtil.put(outElemName + "[0].BILL_NO", this.getBillNo());// 票据号
		ElemUtil.put(outElemName + "[0].CUST_NO", this.getCustNo());// 客户号
		ElemUtil.put(outElemName + "[0].CUST_NAME", this.getCustName());// 客户名称
		ElemUtil.put(outElemName + "[0].MARTNG_PER_NAME", this.getMartngPerName());// 营销人员名称
		ElemUtil.put(outElemName + "[0].CTCT_PHONE_NO", this.getCtctPhoneNo());// 联系电话
		ElemUtil.put(outElemName + "[0].EXEC_ENTR_NO", this.getExecEntrNo());// 执行单位代码
		ElemUtil.put(outElemName + "[0].EXEC_ENTR_NAME", this.getExecEntrName());// 执行单位名称
		ElemUtil.put(outElemName + "[0].ADDR", this.getAddr());// 地址
		ElemUtil.put(outElemName + "[0].POST_ECD", this.getPostEcd());// 邮编
		ElemUtil.put(outElemName + "[0].EMAIL_ADDR", this.getEmailAddr());// 邮箱地址
		ElemUtil.put(outElemName + "[0].SUM_DESC", this.getSumDesc());// 摘要描述
		ElemUtil.put(outElemName + "[0].PAY_DATE", this.getPayDate());// 缴费日期
		ElemUtil.put(outElemName + "[0].ONE_EXPD_RMRK", this.getOneExpdRmrk());// 扩展字段一
		ElemUtil.put(outElemName + "[0].TWO_EXPD_RMRK", this.getTwoExpdRmrk());// 扩展字段二
		ElemUtil.put(outElemName + "[0].THREE_EXPD_RMRK", this.getThreeExpdRmrk());// 扩展字段三
		ElemUtil.put(outElemName + "[0].SHORT_RMRK", this.getShortRmrk());// 短备注
		ElemUtil.put(outElemName + "[0].MID_RMRK", this.getMidRmrk());// 中备注
		ElemUtil.put(outElemName + "[0].LONG_RMRK", this.getLongRmrk());// 长备注
		ElemUtil.put(outElemName + "[0].DAC", this.getDac());// DAC
		ElemUtil.put(outElemName + "[0].MSG_CLOB", this.getMsgClob());// MSG_CLOB
		ElemUtil.put(outElemName + "[0].PAGE_TMPL_NO", this.getPageTmplNo()); // 页面模板号
		
    }

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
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

	public String getReqPlatSeq() {
		return reqPlatSeq;
	}

	public void setReqPlatSeq(String reqPlatSeq) {
		this.reqPlatSeq = reqPlatSeq;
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

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getRecvSndFlg() {
		return recvSndFlg;
	}

	public void setRecvSndFlg(String recvSndFlg) {
		this.recvSndFlg = recvSndFlg;
	}

	public String getChkFlg() {
		return chkFlg;
	}

	public void setChkFlg(String chkFlg) {
		this.chkFlg = chkFlg;
	}

	public static String getTranTp01() {
		return TRAN_TP_01;
	}

	public static String getTranTp02() {
		return TRAN_TP_02;
	}

	public static String getTranTp03() {
		return TRAN_TP_03;
	}

	public static String getTranTp04() {
		return TRAN_TP_04;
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
	public String getPageTmplNo() {
		return pageTmplNo;
	}
	public void setPageTmplNo(String pageTmplNo) {
		this.pageTmplNo = pageTmplNo;
	}

	@Override
	public String toString() {
		return "GpmQryBookDtlResDTO_1_00_001 [platDate=" + platDate + ", platSeq=" + platSeq + ", tntNo=" + tntNo
				+ ", nodeNo=" + nodeNo + ", sysDt=" + sysDt + ", wholeSeq=" + wholeSeq + ", reqSys=" + reqSys
				+ ", reqDate=" + reqDate + ", reqSeq=" + reqSeq + ", reqPlatSeq=" + reqPlatSeq + ", reqOrdNo="
				+ reqOrdNo + ", reqTime=" + reqTime + ", respDate=" + respDate + ", respSeq=" + respSeq + ", hostDate="
				+ hostDate + ", hostSeq=" + hostSeq + ", hostStat=" + hostStat + ", othDate=" + othDate + ", othSeq="
				+ othSeq + ", othStat=" + othStat + ", chnlNo=" + chnlNo + ", legaNo=" + legaNo + ", tranCode="
				+ tranCode + ", busiTp=" + busiTp + ", busiNo=" + busiNo + ", busiName=" + busiName + ", entrNo="
				+ entrNo + ", entrName=" + entrName + ", termNo=" + termNo + ", tlrNo=" + tlrNo + ", brch=" + brch
				+ ", authTlrNo=" + authTlrNo + ", authBrch=" + authBrch + ", insptTlrNo=" + insptTlrNo + ", reptBrch="
				+ reptBrch + ", tranTp=" + tranTp + ", payTpName=" + payTpName + ", agentPayeePayFlg="
				+ agentPayeePayFlg + ", recvSndFlg=" + recvSndFlg + ", seqTp=" + seqTp + ", stat=" + stat + ", retCode="
				+ retCode + ", retMsg=" + retMsg + ", chkFlg=" + chkFlg + ", clrDate=" + clrDate + ", chkStat="
				+ chkStat + ", errTp=" + errTp + ", amt=" + amt + ", lateFeeAmt=" + lateFeeAmt + ", feeAmt=" + feeAmt
				+ ", totAmt=" + totAmt + ", payTp=" + payTp + ", curr=" + curr + ", cashRemFlg=" + cashRemFlg
				+ ", tfOutAcct=" + tfOutAcct + ", tfOutAcctName=" + tfOutAcctName + ", tfOutBank=" + tfOutBank
				+ ", tfInAcct=" + tfInAcct + ", tfInAcctName=" + tfInAcctName + ", tfInBank=" + tfInBank + ", wdrMeth="
				+ wdrMeth + ", vchTp=" + vchTp + ", vchNo=" + vchNo + ", vchDate=" + vchDate + ", certTp=" + certTp
				+ ", certNo=" + certNo + ", sumCode=" + sumCode + ", prtStat=" + prtStat + ", payNo=" + payNo
				+ ", oweMonth=" + oweMonth + ", feeProjNum=" + feeProjNum + ", agentName=" + agentName + ", rcptNo="
				+ rcptNo + ", billNo=" + billNo + ", custNo=" + custNo + ", custName=" + custName + ", martngPerName="
				+ martngPerName + ", ctctPhoneNo=" + ctctPhoneNo + ", execEntrNo=" + execEntrNo + ", execEntrName="
				+ execEntrName + ", addr=" + addr + ", postEcd=" + postEcd + ", emailAddr=" + emailAddr + ", sumDesc="
				+ sumDesc + ", payDate=" + payDate + ", oneExpdRmrk=" + oneExpdRmrk + ", twoExpdRmrk=" + twoExpdRmrk
				+ ", threeExpdRmrk=" + threeExpdRmrk + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk
				+ ", longRmrk=" + longRmrk + ", dac=" + dac + ", pageTmplNo=" + pageTmplNo + "]";
	}

}
