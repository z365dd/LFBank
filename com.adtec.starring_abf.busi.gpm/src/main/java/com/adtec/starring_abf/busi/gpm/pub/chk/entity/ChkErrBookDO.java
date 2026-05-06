package com.adtec.starring_abf.busi.gpm.pub.chk.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class ChkErrBookDO {
	
	public static String RUN_FLG_NO = "N";  //N-未执行
	public static String RUN_FLG_YES = "Y"; //Y-已执行

	public static String STAT_UNDO = "00";      //00-未调账
	public static String STAT_DOSUCC = "01";    //01-已调账
	public static String STAT_DOTIMEOUT = "02"; //02-调账未明

	//差错来源系统:HOST-核心 MODEL-模型 OTH-第三方
	public static String ERR_SRC_SYS_HOST = "HOST";      //HOST-核心
	public static String ERR_SRC_SYS_MODEL = "MODEL";    //MODEL-模型
	public static String ERR_SRC_SYS_OTH = "OTH";        //OTH-第三方
	
	public static String MAIN_LESS_FLG_P = "P";      //P-主方
	public static String MAIN_LESS_FLG_S = "S";      //S-次方
	
	//数据来源编码:HOST_ACCT-核心账务系统对账文件 FACCT_ACCT-记账组件主流水文件 FACCT_SUB_ACCT-记账组件子流水文件 MODLE_ACCT_999301-模型账务对账文件 OTH_ACCT_业务编号-第三方账务对账文件
	public static String DATA_SRC_CODE_HOST_ACCT = "HOST_ACCT";
	public static String DATA_SRC_CODE_FACCT_ACCT = "FACCT_ACCT";
	public static String DATA_SRC_CODE_FACCT_SUB_ACCT = "FACCT_SUB_ACCT";
	public static String DATA_SRC_CODE_MODLE_ACCT = "MODLE_ACCT_999301";
	public static String DATA_SRC_CODE_OTH_ACCT = "OTH_ACCT";

	private String busiNo;	//	业务编号
	private String compNo;	//	组件号
	private String legaNo;	//	法人号
	private String chnlNo;	//	渠道号
	private String clrDate;	//	清算日期、清理日期
	private String errFileName;	//	接收差错方案文件
	private long ser;	//	序号
	private String errSrcSys;	//	差错来源系统
	private String mainLessFlg;	//	主次方标志
	private String dataSrcCode;	//	数据来源编码
	private String errGrpStat;	//	差错状态组
	private String errDesc;	//	差错描述
	private String stat;	//	状态
	private String retCode; // 返回码
	private String retMsg; // 返回信息
	private String runFlg;	//	运行标志
	private String sndRcvFlg; //往来标志
	private String reqSys;  //请求系统号
	private String tranDate;	//	交易日期
	private String tranSeq;	//	交易流水号
	private String platDate;	//	平台日期
	private String platSeq;	//	平台流水号
	private String payTp;	//	缴费类型
	private String tfOutAcct;	//	转出账户
	private String tfOutAcctName;	//	转出账户名称
	private String tfOutBank;	//	转出行号
	private String tfInAcct;	//	转入账户
	private String tfInAcctName;	//	转入账户名称
	private String tfInBank;	//	转入银行行号
	private String vchTp;	//	凭证类型
	private String vchNo;	//	凭证号码
	private String cashRemFlg;	//	钞汇标志
	private double amt;	//	金额
	private String payNo;	//	缴费号
	private String hostDate;	//	主机日期
	private String hostSeq;	//	主机流水号
	private String dataClob;	//	DATA_CLOB
	private String shortRmrk;	//	短备注
	private String midRmrk;	//	中备注
	private String longRmrk;	//	长备注
	private String dac;	//	DAC

	public ChkErrBookDO(){
		busiNo = "";
		compNo = "";
		legaNo = "";
		chnlNo = "";
		clrDate = "";
		errFileName = "";
		ser = 0;
		errSrcSys = "";
		mainLessFlg = "";
		dataSrcCode = "";
		errGrpStat = "";
		errDesc = "";
		stat = "";
		retCode = "";
		retMsg = "";
		runFlg = "";
		sndRcvFlg = "";
		reqSys = "";
		tranDate = "";
		tranSeq = "";
		platDate = "";
		platSeq = "";
		payTp = "";
		tfOutAcct = "";
		tfOutAcctName = "";
		tfOutBank = "";
		tfInAcct = "";
		tfInAcctName = "";
		tfInBank = "";
		vchTp = "";
		vchNo = "";
		cashRemFlg = "";
		amt = 0.00;
		payNo = "";
		hostDate = "";
		hostSeq = "";
		dataClob = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}
	
	/**
	 * 从数据库表数据对象构造实例
	 * @param idx
	 */
	public ChkErrBookDO(int idx)
	{
		busiNo=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].BUSI_NO");
		compNo=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].COMP_NO");
		legaNo=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].LEGA_NO");
		chnlNo=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].CHNL_NO");
		clrDate=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].CLR_DATE");
		errFileName=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_FILE_NAME");
		ser=(long)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].SER");
		errSrcSys=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_SRC_SYS");
		mainLessFlg=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].MAIN_LESS_FLG");
		dataSrcCode=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].DATA_SRC_CODE");
		errGrpStat=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_GRP_STAT");
		errDesc=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_DESC");
		stat=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].STAT");
		retCode=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].RET_CODE");
		retMsg=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].RET_MSG");
		runFlg=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].RUN_FLG");
		sndRcvFlg=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].RECV_SND_FLG");
		reqSys=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].REQ_SYS");
		tranDate=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TRAN_DATE");
		tranSeq=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TRAN_SEQ");
		platDate=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].PLAT_DATE");
		platSeq=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].PLAT_SEQ");
		payTp=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].PAY_TP");
		tfOutAcct=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TF_OUT_ACCT");
		tfOutAcctName=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TF_OUT_ACCT_NAME");
		tfOutBank=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TF_OUT_BANK");
		tfInAcct=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TF_IN_ACCT");
		tfInAcctName=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TF_IN_ACCT_NAME");
		tfInBank=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].TF_IN_BANK");
		vchTp=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].VCH_TP");
		vchNo=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].VCH_NO");
		cashRemFlg=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].CASH_REM_FLG");
		amt=(double)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].AMT");
		payNo=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].PAY_NO");
		hostDate=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].HOST_DATE");
		hostSeq=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].HOST_SEQ");
		dataClob=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].DATA_CLOB");
		shortRmrk=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].SHORT_RMRK");
		midRmrk=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].MID_RMRK");
		longRmrk=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].LONG_RMRK");
		dac=(String)ElemUtil.trimElem("T_GPM_CHK_ERR_BOOK["+idx+"].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx)
	{
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].COMP_NO", CommUtil.trim(compNo));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].LEGA_NO", CommUtil.trim(legaNo));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_FILE_NAME", CommUtil.trim(errFileName));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].SER", ser);
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_SRC_SYS", CommUtil.trim(errSrcSys));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].MAIN_LESS_FLG", CommUtil.trim(mainLessFlg));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].DATA_SRC_CODE", CommUtil.trim(dataSrcCode));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_GRP_STAT", CommUtil.trim(errGrpStat));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].ERR_DESC", CommUtil.trim(errDesc));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].STAT", CommUtil.trim(stat));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].RUN_FLG", CommUtil.trim(runFlg));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].RECV_SND_FLG", CommUtil.trim(sndRcvFlg));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].REQ_SYS", CommUtil.trim(reqSys));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TRAN_DATE", CommUtil.trim(tranDate));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TRAN_SEQ", CommUtil.trim(tranSeq));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].PAY_TP", CommUtil.trim(payTp));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TF_OUT_ACCT", CommUtil.trim(tfOutAcct));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TF_OUT_ACCT_NAME", CommUtil.trim(tfOutAcctName));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TF_OUT_BANK", CommUtil.trim(tfOutBank));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TF_IN_ACCT", CommUtil.trim(tfInAcct));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TF_IN_ACCT_NAME", CommUtil.trim(tfInAcctName));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].TF_IN_BANK", CommUtil.trim(tfInBank));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].VCH_TP", CommUtil.trim(vchTp));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].VCH_NO", CommUtil.trim(vchNo));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].CASH_REM_FLG", CommUtil.trim(cashRemFlg));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].AMT", amt);
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].HOST_DATE", CommUtil.trim(hostDate));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].HOST_SEQ", CommUtil.trim(hostSeq));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].DATA_CLOB", CommUtil.trim(dataClob));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_CHK_ERR_BOOK["+idx+"].DAC", CommUtil.trim(dac));
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getCompNo() {
		return compNo;
	}

	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}

	public String getLegaNo() {
		return legaNo;
	}

	public void setLegaNo(String legaNo) {
		this.legaNo = legaNo;
	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public String getErrFileName() {
		return errFileName;
	}

	public void setErrFileName(String errFileName) {
		this.errFileName = errFileName;
	}

	public long getSer() {
		return ser;
	}

	public void setSer(long ser) {
		this.ser = ser;
	}

	public String getErrSrcSys() {
		return errSrcSys;
	}

	public void setErrSrcSys(String errSrcSys) {
		this.errSrcSys = errSrcSys;
	}

	public String getMainLessFlg() {
		return mainLessFlg;
	}

	public void setMainLessFlg(String mainLessFlg) {
		this.mainLessFlg = mainLessFlg;
	}

	public String getDataSrcCode() {
		return dataSrcCode;
	}

	public void setDataSrcCode(String dataSrcCode) {
		this.dataSrcCode = dataSrcCode;
	}

	public String getErrGrpStat() {
		return errGrpStat;
	}

	public void setErrGrpStat(String errGrpStat) {
		this.errGrpStat = errGrpStat;
	}

	public String getErrDesc() {
		return errDesc;
	}

	public void setErrDesc(String errDesc) {
		this.errDesc = errDesc;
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

	public String getRunFlg() {
		return runFlg;
	}

	public void setRunFlg(String runFlg) {
		this.runFlg = runFlg;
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

	public String getTranDate() {
		return tranDate;
	}

	public void setTranDate(String tranDate) {
		this.tranDate = tranDate;
	}

	public String getTranSeq() {
		return tranSeq;
	}

	public void setTranSeq(String tranSeq) {
		this.tranSeq = tranSeq;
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

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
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

	public String getCashRemFlg() {
		return cashRemFlg;
	}

	public void setCashRemFlg(String cashRemFlg) {
		this.cashRemFlg = cashRemFlg;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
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

	public String getDataClob() {
		return dataClob;
	}

	public void setDataClob(String dataClob) {
		this.dataClob = dataClob;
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

}
