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

public class GpmPayOnlinePayReqDTO {
	private String busiTp;
	private String payNo;
	private String custName;
	private String month;
	private String reqOrdNo;
	private String rcptNo;
	private String billNo;
	private String ctctPhoneNo;
	private String haveMdmFlg;
	private String payTp;
	private String acct;
	private String acctName;
	private double amt = 0.00;
	private double lateFeeAmt = 0.00;
	private double feeAmt = 0.00;
	private double totAmt = 0.00;
	private String curr;
	private String cashRemFlg;
	private String vchTp;
	private String vchNo;
	private String vchDate;
	private String certTp;
	private String certNo;
	private String wdrMeth;
	private String payPwd;
	private String execEntrNo;
	private String othSignProtNo;

	public GpmPayOnlinePayReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		busiTp = CommUtil.trim((String) req.getValue("BUSI_TP"));
		payNo = CommUtil.trim((String) req.getValue("PAY_NO"));
		if (StringTool.isNullOrEmpty(payNo)) {
			throw PubUtil.getBaseException("80001004", "缴费号不能为空。"); // 80001004检查项错
		}
		custName = CommUtil.trim((String) req.getValue("CUST_NAME"));
		month = CommUtil.trim((String) req.getValue("MONTH"));
		reqOrdNo = CommUtil.trim((String) req.getValue("REQ_ORD_NO"));
		rcptNo = CommUtil.trim((String) req.getValue("RCPT_NO"));
		billNo = CommUtil.trim((String) req.getValue("BILL_NO"));
		ctctPhoneNo = CommUtil.trim((String) req.getValue("CTCT_PHONE_NO"));
		haveMdmFlg = CommUtil.trim((String) req.getValue("HAVE_MDM_FLG"));
		payTp = CommUtil.trim((String) req.getValue("PAY_TP"));
		acct = CommUtil.trim((String) req.getValue("ACCT"));
		if (BookDO.PAY_TYPE_CARD.equals(payTp) && StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException("80001004", "缴费类型为卡时账号不能为空。"); // 80001004检查项错
		}
		acctName = CommUtil.trim((String) req.getValue("ACCT_NAME"));
		if (req.getValue("AMT") != null) {
			amt = (double) req.getValue("AMT");
		}
		if (req.getValue("LATE_FEE_AMT") != null) {
			lateFeeAmt = (double) req.getValue("LATE_FEE_AMT");
		}
		if (req.getValue("FEE_AMT") != null) {
			feeAmt = (double) req.getValue("FEE_AMT");
		}
		if (req.getValue("TOT_AMT") != null) {
			totAmt = (double) req.getValue("TOT_AMT");
			if (!(totAmt > 0.00005))
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费金额输入错误：请输入正数");
		}
		CLog.info(PubUtil.getLogFile(), "缴费号[%s]缴费金额[%s]缴费方式[%s]账号[%s]", () -> payNo, () -> (totAmt + ""), () -> payTp,
				() -> acct);
		curr = CommUtil.trim((String) req.getValue("CURR"));
		cashRemFlg = CommUtil.trim((String) req.getValue("CASH_REM_FLG"));
		vchTp = CommUtil.trim((String) req.getValue("VCH_TP"));
		vchNo = CommUtil.trim((String) req.getValue("VCH_NO"));
		vchDate = CommUtil.trim((String) req.getValue("VCH_DATE"));
		certTp = CommUtil.trim((String) req.getValue("CERT_TP"));
		certNo = CommUtil.trim((String) req.getValue("CERT_NO"));
		wdrMeth = CommUtil.trim((String) req.getValue("WDR_METH"));
		payPwd = CommUtil.trim((String) req.getValue("PAY_PWD"));
		execEntrNo = CommUtil.trim((String) req.getValue("EXEC_ENTR_NO"));
		othSignProtNo = CommUtil.trim((String) req.getValue("OTH_SIGN_PROT_NO"));
	}

	public String getOthSignProtNo() {
		return othSignProtNo;
	}

	public void setOthSignProtNo(String othSignProtNo) {
		this.othSignProtNo = othSignProtNo;
	}

	public String getExecEntrNo() {
		return execEntrNo;
	}

	public void setExecEntrNo(String execEntrNo) {
		this.execEntrNo = execEntrNo;
	}

	public String getHaveMdmFlg() {
		return haveMdmFlg;
	}

	public void setHaveMdmFlg(String haveMdmFlg) {
		this.haveMdmFlg = haveMdmFlg;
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

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getReqOrdNo() {
		return reqOrdNo;
	}

	public void setReqOrdNo(String reqOrdNo) {
		this.reqOrdNo = reqOrdNo;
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

	public String getCtctPhoneNo() {
		return ctctPhoneNo;
	}

	public void setCtctPhoneNo(String ctctPhoneNo) {
		this.ctctPhoneNo = ctctPhoneNo;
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

	@Override
	public String toString() {
		return "GpmPayOnlinePayReqDTO_1_00_001 [busiTp=" + busiTp + ", payNo=" + payNo + ", custName=" + custName
				+ ", month=" + month + ", reqOrdNo=" + reqOrdNo + ", rcptNo=" + rcptNo + ", billNo=" + billNo
				+ ", ctctPhoneNo=" + ctctPhoneNo + ", haveMdmFlg=" + haveMdmFlg + ", payTp=" + payTp + ", acct=" + acct
				+ ", acctName=" + acctName + ", amt=" + amt + ", lateFeeAmt=" + lateFeeAmt + ", feeAmt=" + feeAmt
				+ ", totAmt=" + totAmt + ", curr=" + curr + ", cashRemFlg=" + cashRemFlg + ", vchTp=" + vchTp
				+ ", vchNo=" + vchNo + ", vchDate=" + vchDate + ", certTp=" + certTp + ", certNo=" + certNo
				+ ", wdrMeth=" + wdrMeth + ", payPwd=" + payPwd + ",execEntrNo=" + execEntrNo + ",othSignProtNo="
				+ othSignProtNo + "]";
	}
}
