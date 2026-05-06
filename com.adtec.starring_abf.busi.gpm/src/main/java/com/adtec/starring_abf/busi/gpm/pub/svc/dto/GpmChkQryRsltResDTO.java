package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmChkQryRsltResDTO {
	
	// 对账状态 0-未对账1-处理中2-对账成功3-对账失败
	public static final String CHK_STAT_NO = "0";
	public static final String CHK_STAT_DOING = "1";
	public static final String CHK_STAT_SUCC = "2";
	public static final String CHK_STAT_FAIL = "3";
	
	private String chkStat; // 对账状态
	private long payeeTotNum; // 代收总笔数
	private double payeeTotAmt; // 代收总金额
	private long payeeSuccTotNum; // 代收成功总笔数
	private double payeeSuccTotAmt; // 代收成功总金额
	private long payeeFailTotNum; // 代收失败总笔数
	private double payeeFailTotAmt; // 代收失败总金额
	private long payTotNum; // 代付总笔数
	private double payTotAmt; // 代付总金额
	private long paySuccTotNum; // 代付成功总笔数
	private double paySuccTotAmt; // 代付成功总金额
	private long payFailTotNum; // 代付失败总笔数
	private double payFailTotAmt; // 代付失败总金额
	private String rsltFileSetSeq; // 结果文件集流水
	private String errTp; // 差错类型
	private long errNum; // 差错数量
	private String errFileSetSeq; // 差错文件集合流水号

	public void toDataPool() {
		
		//赋值返回报文
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
				PoolOperate.LOGIC, dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		
		ElemUtil.put(outElemName+"[0].CHK_STAT", this.getChkStat());
		ElemUtil.put(outElemName+"[0].PAYEE_TOT_NUM", this.getPayeeFailTotNum());
		ElemUtil.put(outElemName+"[0].PAYEE_TOT_AMT", this.getPayeeTotAmt());
		ElemUtil.put(outElemName+"[0].PAYEE_SUCC_TOT_NUM", this.getPayeeSuccTotNum());
		ElemUtil.put(outElemName+"[0].PAYEE_SUCC_TOT_AMT", this.getPayeeSuccTotAmt());
		ElemUtil.put(outElemName+"[0].PAYEE_FAIL_TOT_NUM", this.getPayeeFailTotNum());
		ElemUtil.put(outElemName+"[0].PAYEE_FAIL_TOT_AMT", this.getPayeeFailTotAmt());
		ElemUtil.put(outElemName+"[0].PAY_TOT_NUM", this.getPayTotNum());
		ElemUtil.put(outElemName+"[0].PAY_TOT_AMT", this.getPayTotAmt());
		ElemUtil.put(outElemName+"[0].PAY_SUCC_TOT_NUM", this.getPaySuccTotNum());
		ElemUtil.put(outElemName+"[0].PAY_SUCC_TOT_AMT", this.getPaySuccTotAmt());
		ElemUtil.put(outElemName+"[0].PAY_FAIL_TOT_NUM", this.getPayFailTotNum());
		ElemUtil.put(outElemName+"[0].PAY_FAIL_TOT_AMT", this.getPayFailTotAmt());
		ElemUtil.put(outElemName+"[0].RSLT_FILE_SET_SEQ", this.getRsltFileSetSeq());
		ElemUtil.put(outElemName+"[0].ERR_TP", this.getErrTp());
		ElemUtil.put(outElemName+"[0].ERR_NUM", this.getErrNum());
		ElemUtil.put(outElemName+"[0].ERR_FILE_SET_SEQ", this.getErrFileSetSeq());
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public long getPayeeTotNum() {
		return payeeTotNum;
	}

	public void setPayeeTotNum(long payeeTotNum) {
		this.payeeTotNum = payeeTotNum;
	}

	public double getPayeeTotAmt() {
		return payeeTotAmt;
	}

	public void setPayeeTotAmt(double payeeTotAmt) {
		this.payeeTotAmt = payeeTotAmt;
	}

	public long getPayeeSuccTotNum() {
		return payeeSuccTotNum;
	}

	public void setPayeeSuccTotNum(long payeeSuccTotNum) {
		this.payeeSuccTotNum = payeeSuccTotNum;
	}

	public double getPayeeSuccTotAmt() {
		return payeeSuccTotAmt;
	}

	public void setPayeeSuccTotAmt(double payeeSuccTotAmt) {
		this.payeeSuccTotAmt = payeeSuccTotAmt;
	}

	public long getPayeeFailTotNum() {
		return payeeFailTotNum;
	}

	public void setPayeeFailTotNum(long payeeFailTotNum) {
		this.payeeFailTotNum = payeeFailTotNum;
	}

	public double getPayeeFailTotAmt() {
		return payeeFailTotAmt;
	}

	public void setPayeeFailTotAmt(double payeeFailTotAmt) {
		this.payeeFailTotAmt = payeeFailTotAmt;
	}

	public long getPayTotNum() {
		return payTotNum;
	}

	public void setPayTotNum(long payTotNum) {
		this.payTotNum = payTotNum;
	}

	public double getPayTotAmt() {
		return payTotAmt;
	}

	public void setPayTotAmt(double payTotAmt) {
		this.payTotAmt = payTotAmt;
	}

	public long getPaySuccTotNum() {
		return paySuccTotNum;
	}

	public void setPaySuccTotNum(long paySuccTotNum) {
		this.paySuccTotNum = paySuccTotNum;
	}

	public double getPaySuccTotAmt() {
		return paySuccTotAmt;
	}

	public void setPaySuccTotAmt(double paySuccTotAmt) {
		this.paySuccTotAmt = paySuccTotAmt;
	}

	public long getPayFailTotNum() {
		return payFailTotNum;
	}

	public void setPayFailTotNum(long payFailTotNum) {
		this.payFailTotNum = payFailTotNum;
	}

	public double getPayFailTotAmt() {
		return payFailTotAmt;
	}

	public void setPayFailTotAmt(double payFailTotAmt) {
		this.payFailTotAmt = payFailTotAmt;
	}

	public String getRsltFileSetSeq() {
		return rsltFileSetSeq;
	}

	public void setRsltFileSetSeq(String rsltFileSetSeq) {
		this.rsltFileSetSeq = rsltFileSetSeq;
	}

	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public long getErrNum() {
		return errNum;
	}

	public void setErrNum(long errNum) {
		this.errNum = errNum;
	}

	public String getErrFileSetSeq() {
		return errFileSetSeq;
	}

	public void setErrFileSetSeq(String errFileSetSeq) {
		this.errFileSetSeq = errFileSetSeq;
	}  
}
