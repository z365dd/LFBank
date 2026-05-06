package com.adtec.starring_abf.busi.gpm.pub.chk.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class ChkBookDO {
	
	//对账状态
	public static final String CHK_STAT_INIT = "00"; //待获取核心文件
	public static final String CHK_STAT_LOCAL = "01"; //待生成本地流水文件
	//public static final String CHK_STAT_TRD = "02"; //待获取第三方对账文件
	public static final String CHK_STAT_SEND = "02"; //待发起对账
	public static final String CHK_STAT_RECV_ERR = "03"; //待接收差错结果
	public static final String CHK_STAT_DEAL_ERR = "04"; //待处理差错
	public static final String CHK_STAT_SUCC = "05"; //对账并差错处理完成
	
	//对账类型 1-三方对账 2-两方对账
	public static final String CHK_TP_TWO = "2"; 
	public static final String CHK_TP_TRD = "1";
	
	//差错类型	00-无    01-有
	public static final String ERR_TP_N = "00"; 
	public static final String ERR_TP_Y = "01"; 
	
	//运行标志	N-未执行 Y-执行中
	public static final String RUN_FLG_N = "N";
	public static final String RUN_FLG_Y = "Y";
	
	//重复对账标志	N-未重复对账  Y-重复对账'
	public static final String REPT_CHK_FLG_N = "N";
	public static final String REPT_CHK_FLG_Y = "Y";
	
	//状态标志1-对账状态、2-差错类型、3-通知状态、4-运行标志、5-过账标志
	public static final String FLG_CHK_STAT = "1";
	public static final String FLG_ERR_TP = "2";
	public static final String FLG_NOTE_STAT = "3";
	public static final String FLG_RUN_FLG = "4";
	public static final String FLG_POSTING_FLG = "5";
	
	private String busiNo;	//	业务编号
	private String compNo;	//	组件号
	private String legaNo;	//	法人号
	private String chnlNo;	//	渠道号
	private String clrDate;	//	清算日期、清理日期
	private long totNum;	//	总笔数
	private double totAmt;	//	总金额
	private long succTotNum;	//	成功总笔数
	private double succTotAmt;	//	成功总金额
	private long failTotNum;	//	失败总笔数
	private double failTotAmt;	//	失败总金额
	private long refundTotNum;	//	退款总笔数
	private double refundTotAmt;	//	退款总金额
	private long refundSuccTotNum;	//	退款成功总笔数
	private double refundSuccTotAmt;	//	退款成功总金额
	private long refundFailTotNum;	//	退款失败总笔数
	private double refundFailTotAmt;	//	退款失败总金额
	private long errNum;	//	差错数量
	private String sndChnlNo;	//	发起方渠道号
	private String chkStat;	//	对账状态
	private String chkTp;	//	对账类型
	private String errTp;	//	差错类型
	private String runFlg;	//	运行标志
	private String ReptChkFlg;	//	重复对账标志
	private String hostFileSetSeq;	//	核心文件集合流水号
	private String bookFileSetSeq;	//	主登记簿集合流水号
	private String subbookFileSetSeq;	//	子登记簿文件集合流水号
	private String localChkFileName;	//	本地对账文件名
	private String localFileSetSeq;	//	本地文件集合流水号
	private String othChkFileName;	//	第三方对账文件
	private String othFileSetSeq;	//	第三方文件集合流水号
	private String errFileName;	//	接收差错方案文件
	private String errFileSetSeq;	//	差错文件集合流水号
	private String modDate;	//	修改日期
	private String modTime;	//	修改时间
	private String retCode;	//	返回码
	private String retMsg;	//	返回信息
	private long procNum;	//	处理次数
	private String shortRmrk;	//	短备注
	private String midRmrk;	//	中备注
	private String longRmrk;	//	长备注
	private String dac;	//	DAC
	
	private long maxNum; //最大处理次数

	public ChkBookDO(){
		busiNo = "";
		compNo = "";
		legaNo = "";
		chnlNo = "";
		clrDate = "";
		totNum = 0;
		totAmt = 0.00;
		succTotNum = 0;
		succTotAmt = 0.00;
		failTotNum = 0;
		failTotAmt = 0.00;
		refundTotNum = 0;
		refundTotAmt = 0.00;
		refundSuccTotNum = 0;
		refundSuccTotAmt = 0.00;
		refundFailTotNum = 0;
		refundFailTotAmt = 0.00;
		errNum = 0;
		sndChnlNo = "";
		chkStat = "";
		chkTp = "";
		errTp = "";
		runFlg = "";
		ReptChkFlg = "";
		hostFileSetSeq = "";
		bookFileSetSeq = "";
		subbookFileSetSeq = "";
		localChkFileName = "";
		localFileSetSeq = "";
		othChkFileName = "";
		othFileSetSeq = "";
		errFileName = "";
		errFileSetSeq = "";
		modDate = "";
		modTime = "";
		retCode = "";
		retMsg = "";
		procNum = 0;
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		maxNum = 0;
	}
	
	/**
	 * 从数据库表数据对象构造实例
	 * @param idx
	 */
	public ChkBookDO(int idx)
	{
		busiNo=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].BUSI_NO");
		compNo=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].COMP_NO");
		legaNo=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].LEGA_NO");
		chnlNo=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].CHNL_NO");
		clrDate=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].CLR_DATE");
		totNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].TOT_NUM");
		totAmt=(double)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].TOT_AMT");
		succTotNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].SUCC_TOT_NUM");
		succTotAmt=(double)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].SUCC_TOT_AMT");
		failTotNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].FAIL_TOT_NUM");
		failTotAmt=(double)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].FAIL_TOT_AMT");
		refundTotNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RFND_TOT_NUM");
		refundTotAmt=(double)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RFND_TOT_AMT");
		refundSuccTotNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RFND_SUCC_TOT_NUM");
		refundSuccTotAmt=(double)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RFND_SUCC_TOT_AMT");
		refundFailTotNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RFND_FAIL_TOT_NUM");
		refundFailTotAmt=(double)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RFND_FAIL_TOT_AMT");
		errNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].ERR_NUM");
		sndChnlNo=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].SND_CHNL_NO");
		chkStat=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].CHK_STAT");
		chkTp=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].CHK_TP");
		errTp=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].ERR_TP");
		runFlg=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RUN_FLG");
		ReptChkFlg=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].REPT_CHK_FLG");
		hostFileSetSeq=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].HOST_FILE_SET_SEQ");
		bookFileSetSeq=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].BOOK_FILE_SET_SEQ");
		subbookFileSetSeq=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].SUB_BOOK_FILE_SET_SEQ");
		localChkFileName=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].LOCAL_CHK_FILE_NAME");
		localFileSetSeq=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].LOCAL_FILE_SET_SEQ");
		othChkFileName=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].OTH_CHK_FILE_NAME");
		othFileSetSeq=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].OTH_FILE_SET_SEQ");
		errFileName=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].ERR_FILE_NAME");
		errFileSetSeq=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].ERR_FILE_SET_SEQ");
		modDate=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].MOD_DATE");
		modTime=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].MOD_TIME");
		retCode=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RET_CODE");
		retMsg=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].RET_MSG");
		procNum=(long)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].PROC_NUM");
		shortRmrk=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].SHORT_RMRK");
		midRmrk=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].MID_RMRK");
		longRmrk=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].LONG_RMRK");
		dac=(String)ElemUtil.trimElem("T_GPM_CHK_BOOK["+idx+"].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx)
	{
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].COMP_NO", CommUtil.trim(compNo));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].LEGA_NO", CommUtil.trim(legaNo));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].TOT_NUM", totNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].TOT_AMT", totAmt);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].SUCC_TOT_NUM", succTotNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].SUCC_TOT_AMT", succTotAmt);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].FAIL_TOT_NUM", failTotNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].FAIL_TOT_AMT", failTotAmt);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RFND_TOT_NUM", refundTotNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RFND_TOT_AMT", refundTotAmt);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RFND_SUCC_TOT_NUM", refundSuccTotNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RFND_SUCC_TOT_AMT", refundSuccTotAmt);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RFND_FAIL_TOT_NUM", refundFailTotNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RFND_FAIL_TOT_AMT", refundFailTotAmt);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].ERR_NUM", errNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].SND_CHNL_NO", CommUtil.trim(sndChnlNo));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].CHK_TP", CommUtil.trim(chkTp));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].ERR_TP", CommUtil.trim(errTp));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RUN_FLG", CommUtil.trim(runFlg));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].REPT_CHK_FLG", CommUtil.trim(ReptChkFlg));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].HOST_FILE_SET_SEQ", CommUtil.trim(hostFileSetSeq));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].BOOK_FILE_SET_SEQ", CommUtil.trim(bookFileSetSeq));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].SUB_BOOK_FILE_SET_SEQ", CommUtil.trim(subbookFileSetSeq));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].LOCAL_CHK_FILE_NAME", CommUtil.trim(localChkFileName));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].LOCAL_FILE_SET_SEQ", CommUtil.trim(localFileSetSeq));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].OTH_CHK_FILE_NAME", CommUtil.trim(othChkFileName));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].OTH_FILE_SET_SEQ", CommUtil.trim(othFileSetSeq));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].ERR_FILE_NAME", CommUtil.trim(errFileName));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].ERR_FILE_SET_SEQ", CommUtil.trim(errFileSetSeq));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].MOD_DATE", CommUtil.trim(modDate));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].MOD_TIME", CommUtil.trim(modTime));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].PROC_NUM", procNum);
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_CHK_BOOK["+idx+"].DAC", CommUtil.trim(dac));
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

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public long getSuccTotNum() {
		return succTotNum;
	}

	public void setSuccTotNum(long succTotNum) {
		this.succTotNum = succTotNum;
	}

	public double getSuccTotAmt() {
		return succTotAmt;
	}

	public void setSuccTotAmt(double succTotAmt) {
		this.succTotAmt = succTotAmt;
	}

	public long getFailTotNum() {
		return failTotNum;
	}

	public void setFailTotNum(long failTotNum) {
		this.failTotNum = failTotNum;
	}

	public double getFailTotAmt() {
		return failTotAmt;
	}

	public void setFailTotAmt(double failTotAmt) {
		this.failTotAmt = failTotAmt;
	}

	public long getRefundTotNum() {
		return refundTotNum;
	}

	public void setRefundTotNum(long refundTotNum) {
		this.refundTotNum = refundTotNum;
	}

	public double getRefundTotAmt() {
		return refundTotAmt;
	}

	public void setRefundTotAmt(double refundTotAmt) {
		this.refundTotAmt = refundTotAmt;
	}

	public long getRefundSuccTotNum() {
		return refundSuccTotNum;
	}

	public void setRefundSuccTotNum(long refundSuccTotNum) {
		this.refundSuccTotNum = refundSuccTotNum;
	}

	public double getRefundSuccTotAmt() {
		return refundSuccTotAmt;
	}

	public void setRefundSuccTotAmt(double refundSuccTotAmt) {
		this.refundSuccTotAmt = refundSuccTotAmt;
	}

	public long getRefundFailTotNum() {
		return refundFailTotNum;
	}

	public void setRefundFailTotNum(long refundFailTotNum) {
		this.refundFailTotNum = refundFailTotNum;
	}

	public double getRefundFailTotAmt() {
		return refundFailTotAmt;
	}

	public void setRefundFailTotAmt(double refundFailTotAmt) {
		this.refundFailTotAmt = refundFailTotAmt;
	}

	public long getErrNum() {
		return errNum;
	}

	public void setErrNum(long errNum) {
		this.errNum = errNum;
	}

	public String getSndChnlNo() {
		return sndChnlNo;
	}

	public void setSndChnlNo(String sndChnlNo) {
		this.sndChnlNo = sndChnlNo;
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public String getChkTp() {
		return chkTp;
	}

	public void setChkTp(String chkTp) {
		this.chkTp = chkTp;
	}

	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public String getRunFlg() {
		return runFlg;
	}

	public void setRunFlg(String runFlg) {
		this.runFlg = runFlg;
	}

	public String getReptChkFlg() {
		return ReptChkFlg;
	}

	public void setReptChkFlg(String reptChkFlg) {
		this.ReptChkFlg = reptChkFlg;
	}

	public String getHostFileSetSeq() {
		return hostFileSetSeq;
	}

	public void setHostFileSetSeq(String hostFileSetSeq) {
		this.hostFileSetSeq = hostFileSetSeq;
	}

	public String getBookFileSetSeq() {
		return bookFileSetSeq;
	}

	public void setBookFileSetSeq(String bookFileSetSeq) {
		this.bookFileSetSeq = bookFileSetSeq;
	}

	public String getSubbookFileSetSeq() {
		return subbookFileSetSeq;
	}

	public void setSubbookFileSetSeq(String subbookFileSetSeq) {
		this.subbookFileSetSeq = subbookFileSetSeq;
	}

	public String getLocalChkFileName() {
		return localChkFileName;
	}

	public void setLocalChkFileName(String localChkFileName) {
		this.localChkFileName = localChkFileName;
	}

	public String getLocalFileSetSeq() {
		return localFileSetSeq;
	}

	public void setLocalFileSetSeq(String localFileSetSeq) {
		this.localFileSetSeq = localFileSetSeq;
	}

	public String getOthChkFileName() {
		return othChkFileName;
	}

	public void setOthChkFileName(String othChkFileName) {
		this.othChkFileName = othChkFileName;
	}

	public String getOthFileSetSeq() {
		return othFileSetSeq;
	}

	public void setOthFileSetSeq(String othFileSetSeq) {
		this.othFileSetSeq = othFileSetSeq;
	}

	public String getErrFileName() {
		return errFileName;
	}

	public void setErrFileName(String errFileName) {
		this.errFileName = errFileName;
	}

	public String getErrFileSetSeq() {
		return errFileSetSeq;
	}

	public void setErrFileSetSeq(String errFileSetSeq) {
		this.errFileSetSeq = errFileSetSeq;
	}

	public String getModDate() {
		return modDate;
	}

	public void setModDate(String modDate) {
		this.modDate = modDate;
	}

	public String getModTime() {
		return modTime;
	}

	public void setModTime(String modTime) {
		this.modTime = modTime;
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

	
	public long getMaxNum() {
		return maxNum;
	}

	public void setMaxNum(long maxNum) {
		this.maxNum = maxNum;
	}

}
