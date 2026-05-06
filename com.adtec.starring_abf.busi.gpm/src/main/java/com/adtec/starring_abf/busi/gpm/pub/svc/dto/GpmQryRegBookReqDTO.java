package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryRegBookReqDTO {
	private	String	origTranSeq;
	private	String	origTranDate;
	private	String	sumCode;
	private	String	sumDesc;
	private	double	amt;
	private	double	lateFeeAmt;
	private	double	feeAmt;
	private	double	totAmt;
	private	String	payTp;
	private	String	cashRemFlg;
	private	String	curr;
	private	String	acct;
	private	String	acctName;
	private	String	bank;
	private	String	wdrMeth;
	private	String	vchTp;
	private	String	vchNo;
	private	String	vchDate;
	private	String	certTp;
	private	String	certNo;
	private	String	operTp;
	private	String	agentPayeePayFlg;
	private	String	payNo;
	private	String	rcptNo;
	private	String	billNo;
	private	String	payDate;
	private	String	clrDate;
	private	String	custNo;
	private	String	custName;
	private	String	martngPerName;
	private	String	ctctPhoneNo;
	private	long	num;
	private	String	execEntrNo;
	private	String	execEntrName;
	private	String	addr;
	private	String	postEcd;
	private	String	busiTp;
	private	String	busiTpName;
	private	String	shortRmrk;
	private	String	midRmrk;
	private	String	longRmrk;
	
	public GpmQryRegBookReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		origTranSeq= CommUtil.trim((String) req.getValue("ORIG_TRAN_SEQ"));																			
		origTranDate= CommUtil.trim((String) req.getValue("ORIG_TRAN_DATE"));																			
		sumCode= CommUtil.trim((String) req.getValue("SUM_CODE"));																			
		sumDesc= CommUtil.trim((String) req.getValue("SUM_DESC"));																			
		amt=(double) req.getValue("AMT");																			
		lateFeeAmt= (double) req.getValue("LATE_FEE_AMT"); 																			
		feeAmt= (double) req.getValue("FEE_AMT");																			
		totAmt= (double) req.getValue("TOT_AMT");																			
		payTp= CommUtil.trim((String) req.getValue("PAY_TP"));																			
		cashRemFlg= CommUtil.trim((String) req.getValue("CASH_REM_FLG"));																			
		curr= CommUtil.trim((String) req.getValue("CURR"));																			
		acct= CommUtil.trim((String) req.getValue("ACCT"));																			
		acctName= CommUtil.trim((String) req.getValue("ACCT_NAME"));																			
		bank= CommUtil.trim((String) req.getValue("BANK"));																			
		wdrMeth= CommUtil.trim((String) req.getValue("WDR_METH"));																			
		vchTp= CommUtil.trim((String) req.getValue("VCH_TP"));																			
		vchNo= CommUtil.trim((String) req.getValue("VCH_NO"));																			
		vchDate= CommUtil.trim((String) req.getValue("VCH_DATE"));																			
		certTp= CommUtil.trim((String) req.getValue("CERT_TP"));																			
		certNo= CommUtil.trim((String) req.getValue("CERT_NO"));																			
		operTp= CommUtil.trim((String) req.getValue("OPER_TP"));																			
		agentPayeePayFlg= CommUtil.trim((String) req.getValue("AGENT_PAYEE_PAY_FLG"));																			
		payNo= CommUtil.trim((String) req.getValue("PAY_NO"));																			
		rcptNo= CommUtil.trim((String) req.getValue("RCPT_NO"));																			
		billNo= CommUtil.trim((String) req.getValue("BILL_NO"));																			
		payDate= CommUtil.trim((String) req.getValue("PAY_DATE"));																			
		clrDate= CommUtil.trim((String) req.getValue("CLR_DATE"));																			
		custNo= CommUtil.trim((String) req.getValue("CUST_NO"));																			
		custName= CommUtil.trim((String) req.getValue("CUST_NAME"));																			
		martngPerName= CommUtil.trim((String) req.getValue("MARTNG_PER_NAME"));																			
		ctctPhoneNo= CommUtil.trim((String) req.getValue("CTCT_PHONE_NO")); 																			
		num= (long) req.getValue("NUM");																			
		execEntrNo= CommUtil.trim((String) req.getValue("EXEC_ENTR_NO"));																			
		execEntrName= CommUtil.trim((String) req.getValue("EXEC_ENTR_NAME"));																			
		addr= CommUtil.trim((String) req.getValue("ADDR"));																			
		postEcd= CommUtil.trim((String) req.getValue("POST_ECD"));																			
		busiTp= CommUtil.trim((String) req.getValue("BUSI_TP"));																			
		busiTpName= CommUtil.trim((String) req.getValue("BUSI_TP_NAME"));																			
		shortRmrk= CommUtil.trim((String) req.getValue("SHORT_RMRK"));																			
		midRmrk= CommUtil.trim((String) req.getValue("MID_RMRK"));																			
		longRmrk= CommUtil.trim((String) req.getValue("LONG_RMRK"));																			
																				
																			
	}
	public String getOrigTranSeq() {
		return origTranSeq;
	}
	public void setOrigTranSeq(String origTranSeq) {
		this.origTranSeq = origTranSeq;
	}
	public String getOrigTranDate() {
		return origTranDate;
	}
	public void setOrigTranDate(String origTranDate) {
		this.origTranDate = origTranDate;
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
	public String getCashRemFlg() {
		return cashRemFlg;
	}
	public void setCashRemFlg(String cashRemFlg) {
		this.cashRemFlg = cashRemFlg;
	}
	public String getCurr() {
		return curr;
	}
	public void setCurr(String curr) {
		this.curr = curr;
	}
	public String getAcct() {
		return acct;
	}
	public void setAcct(String acct) {
		this.acct = acct;
	}
	public String getAcctName() {
		return acctName;
	}
	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}
	public String getBank() {
		return bank;
	}
	public void setBank(String bank) {
		this.bank = bank;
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
	public String getOperTp() {
		return operTp;
	}
	public void setOperTp(String operTp) {
		this.operTp = operTp;
	}
	public String getAgentPayeePayFlg() {
		return agentPayeePayFlg;
	}
	public void setAgentPayeePayFlg(String agentPayeePayFlg) {
		this.agentPayeePayFlg = agentPayeePayFlg;
	}
	public String getPayNo() {
		return payNo;
	}
	public void setPayNo(String payNo) {
		this.payNo = payNo;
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
	public String getPayDate() {
		return payDate;
	}
	public void setPayDate(String payDate) {
		this.payDate = payDate;
	}
	public String getClrDate() {
		return clrDate;
	}
	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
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
	public long getNum() {
		return num;
	}
	public void setNum(long num) {
		this.num = num;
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
	public String getBusiTp() {
		return busiTp;
	}
	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}
	public String getBusiTpName() {
		return busiTpName;
	}
	public void setBusiTpName(String busiTpName) {
		this.busiTpName = busiTpName;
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
	@Override
	public String toString() {
		return "GpmQryRegBookReqDTO_1_00_001  	[origTranSeq=" + origTranSeq + ", origTranDate=" + origTranDate + ",sumCode="+ sumCode +",sumDesc="+ sumDesc +",amt="+ amt +","
				+ "lateFeeAmt="+ lateFeeAmt +",feeAmt="+ feeAmt +",totAmt="+ totAmt +" , payTp="+ payTp +", cashRemFlg="+ cashRemFlg +","
				+ "curr="+ curr +",acct="+ acct +",acctName="+ acctName +",bank="+ bank +",wdrMeth="+ wdrMeth +",vchTp="+ vchTp +","
				+ "vchNo="+ vchNo +",vchDate="+ vchDate +",certTp="+ certTp +",certNo="+ certNo +",operTp="+ operTp +",agentPayeePayFlg="+ agentPayeePayFlg +","
				+ "payNo="+ payNo +",rcptNo="+ rcptNo +",billNo="+ billNo +",payDate="+ payDate +",clrDate="+ clrDate +",custNo="+ custNo +","
				+ "custName="+ custName +",martngPerName="+ martngPerName +",ctctPhoneNo="+ ctctPhoneNo +",num="+ num +",execEntrNo="+ execEntrNo +","
				+ "execEntrName="+ execEntrName +",addr="+ addr +",postEcd="+ postEcd +",busiTp="+ busiTp +",busiTpName="+ busiTpName +","
                + "shortRmrk="+ shortRmrk +",midRmrk="+ midRmrk +",longRmrk="+ longRmrk +"]";
	}
}
