package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FactTranAcctSingleReqDTO {
	
	private String payTp;
	private String deAcct;
	private String deAcctName;
	private String deCurr;
	private String deCashRemFlg;
	private String deVchTp;
	private String deVchNo;
	private String deVchDate;
	private String deCertTp;
	private String deCertNo;
	private String wdrMeth;
	private String payPwd;
	private String crAcct;
	private String crAcctName;
	private double tranAmt=0.00;
	private String sumCode;
	private String sumDesc;
	private String clrDate;
	private String chkDefDimVal;
	private String chkFlg;
	private String chkNo;
	private String feeFlg;
	private String chkPwdFlg;
	private String insptTrackFlg;
	private String authFlg;
	private String clob;	
    public void toDataPool() {
        // 赋值返回报文
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

        String inElemName = svcLogic.getInElemName();
		String req = inElemName+"[0].FACTTRANACCTSINGLE_REQ";
        
        ElemUtil.put(req+"[0].PAY_TP",this.getPayTp());
        ElemUtil.put(req+"[0].DE_ACCT",this.getDeAcct());
        ElemUtil.put(req+"[0].DE_ACCT_NAME",this.getDeAcctName());
        ElemUtil.put(req+"[0].DE_CURR",this.getDeCurr());
        ElemUtil.put(req+"[0].DE_CASH_REM_FLG",this.getDeCashRemFlg());
        ElemUtil.put(req+"[0].DE_VCH_TP",this.getDeVchTp());
        ElemUtil.put(req+"[0].DE_VCH_NO",this.getDeVchNo());
        ElemUtil.put(req+"[0].DE_VCH_DATE",this.getDeVchDate());
        ElemUtil.put(req+"[0].DE_CERT_TP",this.getDeCertTp());
        ElemUtil.put(req+"[0].DE_CERT_NO",this.getDeCertNo());
        ElemUtil.put(req+"[0].WDR_METH",this.getWdrMeth());
        ElemUtil.put(req+"[0].PAY_PWD",this.getPayPwd());
        ElemUtil.put(req+"[0].CR_ACCT",this.getCrAcct());
        ElemUtil.put(req+"[0].CR_ACCT_NAME",this.getCrAcctName());
        ElemUtil.put(req+"[0].TRAN_AMT",this.getTranAmt());
        ElemUtil.put(req+"[0].SUM_CODE",this.getSumCode());
        ElemUtil.put(req+"[0].SUM_DESC",this.getSumDesc());
        ElemUtil.put(req+"[0].MSG_CLOB",this.getClob());
    }

	public String getChkPwdFlg() {
		return chkPwdFlg;
	}

	public void setChkPwdFlg(String chkPwdFlg) {
		this.chkPwdFlg = chkPwdFlg;
	}

	public String getInsptTrackFlg() {
		return insptTrackFlg;
	}

	public void setInsptTrackFlg(String insptTrackFlg) {
		this.insptTrackFlg = insptTrackFlg;
	}

	public String getAuthFlg() {
		return authFlg;
	}

	public void setAuthFlg(String authFlg) {
		this.authFlg = authFlg;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getDeAcct() {
		return deAcct;
	}

	public void setDeAcct(String deAcct) {
		this.deAcct = deAcct;
	}

	public String getDeAcctName() {
		return deAcctName;
	}

	public void setDeAcctName(String deAcctName) {
		this.deAcctName = deAcctName;
	}

	public String getDeCurr() {
		return deCurr;
	}

	public void setDeCurr(String deCurr) {
		this.deCurr = deCurr;
	}

	public String getDeCashRemFlg() {
		return deCashRemFlg;
	}

	public void setDeCashRemFlg(String deCashRemFlg) {
		this.deCashRemFlg = deCashRemFlg;
	}

	public String getDeVchTp() {
		return deVchTp;
	}

	public void setDeVchTp(String deVchTp) {
		this.deVchTp = deVchTp;
	}

	public String getDeVchNo() {
		return deVchNo;
	}

	public void setDeVchNo(String deVchNo) {
		this.deVchNo = deVchNo;
	}

	public String getDeVchDate() {
		return deVchDate;
	}

	public void setDeVchDate(String deVchDate) {
		this.deVchDate = deVchDate;
	}

	public String getDeCertTp() {
		return deCertTp;
	}

	public void setDeCertTp(String deCertTp) {
		this.deCertTp = deCertTp;
	}

	public String getDeCertNo() {
		return deCertNo;
	}

	public void setDeCertNo(String deCertNo) {
		this.deCertNo = deCertNo;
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

	public String getCrAcct() {
		return crAcct;
	}

	public void setCrAcct(String crAcct) {
		this.crAcct = crAcct;
	}

	public String getCrAcctName() {
		return crAcctName;
	}

	public void setCrAcctName(String crAcctName) {
		this.crAcctName = crAcctName;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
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

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public String getChkDefDimVal() {
		return chkDefDimVal;
	}

	public void setChkDefDimVal(String chkDefDimVal) {
		this.chkDefDimVal = chkDefDimVal;
	}

	public String getChkFlg() {
		return chkFlg;
	}

	public void setChkFlg(String chkFlg) {
		this.chkFlg = chkFlg;
	}

	public String getFeeFlg() {
		return feeFlg;
	}

	public void setFeeFlg(String feeFlg) {
		this.feeFlg = feeFlg;
	}

	public String getChkNo() {
		return chkNo;
	}

	public void setChkNo(String chkNo) {
		this.chkNo = chkNo;
	}
	
	public String getClob() {
		return clob;
	}
	
	public void setClob(String clob) {
		this.clob = clob;
	}	

	@Override
	public String toString() {
		return "FactTranAcctSingleReqDTO_1_00_001 [payTp=" + payTp + ", deAcct=" + deAcct + ", deAcctName=" + deAcctName
				+ ", deCurr=" + deCurr + ", deCashRemFlg=" + deCashRemFlg + ", deVchTp=" + deVchTp + ", deVchNo="
				+ deVchNo + ", deVchDate=" + deVchDate + ", deCertTp=" + deCertTp + ", deCertNo=" + deCertNo
				+ ", wdrMeth=" + wdrMeth + ", payPwd=" + payPwd + ", crAcct=" + crAcct + ", crAcctName=" + crAcctName
				+ ", tranAmt=" + tranAmt + ", sumCode=" + sumCode + ", sumDesc=" + sumDesc + ", clrDate=" + clrDate
				+ ", chkDefDimVal=" + chkDefDimVal + ", chkFlg=" + chkFlg + ", chkNo=" + chkNo + ", feeFlg=" + feeFlg
				+ ", chkPwdFlg=" + chkPwdFlg + ", insptTrackFlg=" + insptTrackFlg + ", authFlg=" + authFlg + ", clob=" 
				+ clob + "]";
	}

}
