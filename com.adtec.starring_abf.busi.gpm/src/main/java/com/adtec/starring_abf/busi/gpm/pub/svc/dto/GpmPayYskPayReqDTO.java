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

public class GpmPayYskPayReqDTO {
	private	String	busiTp;
	private	String	payNo;
	private	String	rcptNo;
	private	String	billNo;
	private	String	agentName;
	private	String	payeeDate;
	private	String	payDate;
	private	String	payTp;
	private	String	acct;
	private	String	acctName;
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
	//2019年9月20日  新增手机号码 by:liuysh
	private String ctctPhoneNo;
	
	public GpmPayYskPayReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
//        busiTp                   = CommUtil.trim((String) req.getValue("BUSI_TP"));
        busiTp = BookDO.TRAN_TP_YSK;
		payNo                   = CommUtil.trim((String) req.getValue("PAY_NO"));
		rcptNo                 = CommUtil.trim((String) req.getValue("RCPT_NO"));
		billNo              = CommUtil.trim((String) req.getValue("BILL_NO"));
		agentName           = CommUtil.trim((String) req.getValue("AGENT_NAME"));
		payeeDate              = CommUtil.trim((String) req.getValue("PAYEE_DATE"));
		payDate              = CommUtil.trim((String) req.getValue("PAY_DATE"));
		payTp              = CommUtil.trim((String) req.getValue("PAY_TP"));
		acct               = CommUtil.trim((String) req.getValue("ACCT"));
		if (BookDO.PAY_TYPE_CARD.equals(payTp)
				&& StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空。"); // 80001004检查项错
		}
		acctName           = CommUtil.trim((String) req.getValue("ACCT_NAME"));
		ctctPhoneNo           = CommUtil.trim((String) req.getValue("CTCT_PHONE_NO"));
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
		othSignProtNo             = CommUtil.trim((String) req.getValue("OTH_SIGN_PROT_NO"));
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
	public String getPayDate() {
		return payDate;
	}
	public void setPayDate(String payDate) {
		this.payDate = payDate;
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
	@Override
	public String toString() {
		return "GpmPayYskPayReqDTO_1_00_001 [busiTp=" + busiTp + ", payNo=" + payNo + ", rcptNo=" + rcptNo + ", billNo="
				+ billNo + ", agentName=" + agentName + ", payeeDate=" + payeeDate + ", payDate=" + payDate + ", payTp="
				+ payTp + ", acct=" + acct + ", acctName=" + acctName + ", totAmt=" + totAmt + ", curr=" + curr
				+ ", vchTp=" + vchTp + ", vchNo=" + vchNo + ", vchDate=" + vchDate + ", certTp=" + certTp + ", certNo="
				+ certNo + ", wdrMeth=" + wdrMeth + ", payPwd=" + payPwd + ", cashRemFlg=" + cashRemFlg
				+ ", othSignProtNo=" + othSignProtNo + ", ctctPhoneNo=" + ctctPhoneNo + "]";
	}

}
