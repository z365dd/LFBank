package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmPayOrderPayReqDTO {
    private String busiTp;
	private String  payNo;
	private String custName;
	private String rcptNo;
	private	String	billNo;
	private	String	agentName;
	private	String	payeeDate;
	private	String	payTp;
	private	String	acct;
	private	String	acctName;
	private double   amt;
	private	double	lateFeeAmt;
	private	double	totAmt;
	private	String	curr;
	private	String	vchTp;
	private	String	vchNo;
	private	String	vchDate;
	private	String	certTp;
	private	String	certNo;
	private	String	wdrMeth;
	private	String	payPwd;
	private	String	cashRemFlg;
	private	String	othSignProtNo;
	private String ctctPhoneNo;
	private String msgClob;
	
	public GpmPayOrderPayReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
        busiTp                   = CommUtil.trim((String) req.getValue("BUSI_TP"));
		payNo                   = CommUtil.trim((String) req.getValue("PAY_NO"));
		if (StringTool.isNullOrEmpty(payNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号不能为空。"); // 80001004检查项错
		}
		custName              = CommUtil.trim((String) req.getValue("CUST_NAME"));
		rcptNo                 = CommUtil.trim((String) req.getValue("RCPT_NO"));
		billNo              = CommUtil.trim((String) req.getValue("BILL_NO"));
		agentName           = CommUtil.trim((String) req.getValue("AGENT_NAME"));
		payeeDate              = CommUtil.trim((String) req.getValue("PAYEE_DATE"));
		payTp              = CommUtil.trim((String) req.getValue("PAY_TP"));
		acct               = CommUtil.trim((String) req.getValue("ACCT"));
		if (BookDO.PAY_TYPE_CARD.equals(payTp)
				&& StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空。"); // 80001004检查项错
		}
		acctName           = CommUtil.trim((String) req.getValue("ACCT_NAME"));
		ctctPhoneNo           = CommUtil.trim((String) req.getValue("CTCT_PHONE_NO"));
		if(req.getValue("AMT")!=null){
			amt                =  (double) req.getValue("AMT");
		}
		if(req.getValue("LATE_FEE_AMT")!=null){
			lateFeeAmt          =  (double) req.getValue("LATE_FEE_AMT");
		}
		if(req.getValue("TOT_AMT")!=null){
			totAmt              =  (double) req.getValue("TOT_AMT");
		}
		CLog.info(PubUtil.getLogFile(), "缴费号[%s]缴费金额[%s]缴费方式[%s]账号[%s]", 
				()->payNo, ()->(totAmt+""), ()->payTp, ()->acct);
		curr                 = CommUtil.trim((String) req.getValue("CURR"));
		vchTp              = CommUtil.trim((String) req.getValue("VCH_TP"));
		vchNo              = CommUtil.trim((String) req.getValue("VCH_NO"));
		vchDate            = CommUtil.trim((String) req.getValue("VCH_DATE"));
		certTp            = CommUtil.trim((String) req.getValue("CERT_TP"));
		certNo            = CommUtil.trim((String) req.getValue("CERT_NO"));
		wdrMeth           = CommUtil.trim((String) req.getValue("WDR_METH"));
		payPwd              = CommUtil.trim((String) req.getValue("PAY_PWD"));
		cashRemFlg             = CommUtil.trim((String) req.getValue("CASH_REM_FLG"));
		othSignProtNo    = CommUtil.trim((String) req.getValue("OTH_SIGN_PROT_NO"));
		msgClob    = CommUtil.trim((String) req.getValue("MSG_CLOB"));
	}
	public String getBusiTp() {
		return busiTp;
	}
	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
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
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getPayeeDate() {
		return payeeDate;
	}
	public void setPayeeDate(String payeeDate) {
		this.payeeDate = payeeDate;
	}
	public String getPayTp() {
		return payTp;
	}
	public void setPayTp(String payTp) {
		this.payTp = payTp;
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
	public double getTotAmt() {
		return totAmt;
	}
	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}
	public String getCurr() {
		return curr;
	}
	public void setCurr(String curr) {
		this.curr = curr;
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
	public String getWdrMeth() {
		return wdrMeth;
	}
	public void setWdrMeth(String wdrMeth) {
		this.wdrMeth = wdrMeth;
	}
	public String getPayPwd() {
		return payPwd;
	}
	public void setPayPwd(String payPwd) {
		this.payPwd = payPwd;
	}
	public String getCashRemFlg() {
		return cashRemFlg;
	}
	public void setCashRemFlg(String cashRemFlg) {
		this.cashRemFlg = cashRemFlg;
	}
	public String getCustName() {
		return custName;
	}
	public void setCustName(String custName) {
		this.custName = custName;
	}
	
	public String getOthSignProtNo() {
		return othSignProtNo;
	}
	public void setOthSignProtNo(String othSignProtNo) {
		this.othSignProtNo = othSignProtNo;
	}
	public String getCtctPhoneNo() {
		return ctctPhoneNo;
	}
	public void setCtctPhoneNo(String ctctPhoneNo) {
		this.ctctPhoneNo = ctctPhoneNo;
	}
	
	public String getMsgClob() {
		return msgClob;
	}
	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}
	@Override
	public String toString() {
		return "GpmPayFactPayReqDTO_1_00_001 [busiTp=" + busiTp + ", payNo=" + payNo + ", custName=" + custName
				+ ", rcptNo=" + rcptNo + ", billNo=" + billNo + ", agentName=" + agentName + ", payeeDate=" + payeeDate
				+ ", payTp=" + payTp + ", acct=" + acct + ", acctName=" + acctName + ", amt=" + amt + ", lateFeeAmt="
				+ lateFeeAmt + ", totAmt=" + totAmt + ", curr=" + curr + ", vchTp=" + vchTp + ", vchNo=" + vchNo
				+ ", vchDate=" + vchDate + ", certTp=" + certTp + ", certNo=" + certNo + ", wdrMeth=" + wdrMeth
				+ ", payPwd=" + payPwd + ", cashRemFlg=" + cashRemFlg + ", othSignProtNo=" + othSignProtNo
				+ ", ctctPhoneNo=" + ctctPhoneNo + "]";
	}
	
	
}
