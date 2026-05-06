package com.adtec.starring_abf.busi.gpm.pub.outsvc.ocp.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpGpmTrdPayReqDTO {
	
	private String busiTp;
	private String payTp;
	private String month;
	private String payNo;
	private String acct;
	private String acctName;
	private double amt;
	private double lateFeeAmt;
	private double totAmt;
	private String curr;
	private String billNo;
	private String reqOrdNo;
	private String execEntrNo;
	private String msgClob;
	
//	public OcpGpmTrdPayReqDTO_1_00_001()
//	{
//		DtaInfo dtaInfo = DtaInfo.getInstance();
//		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
//				dtaInfo.getSvcName());
//		String inElemName = svcLogic.getInElemName();
//		CompSDO req = ElemUtil.getRootSDO(inElemName);
//		busiTp=CommUtil.trim((String)req.getValue("BUSI_TP"));
//		payTp=CommUtil.trim((String)req.getValue("PAY_TP"));
//		payNo=CommUtil.trim((String)req.getValue("PAY_NO"));
//		acct=CommUtil.trim((String)req.getValue("ACCT"));
//		acctName=CommUtil.trim((String)req.getValue("ACCT_NAME"));
//		amt=(double)req.getValue("AMT");
//		lateFeeAmt=(double)req.getValue("LATE_FEE_AMT");
//		totAmt=(double)req.getValue("TOT_AMT");
//		curr=CommUtil.trim((String)req.getValue("CURR"));
//		billNo=CommUtil.trim((String)req.getValue("BILL_NO"));
//		reqOrdNo=CommUtil.trim((String)req.getValue("REQ_ORD_NO"));
//	}

    public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        
        String inElemName = svcLogic.getInElemName()+"[0].OCPGPMTRDPAY_REQ";
               
		ElemUtil.put(inElemName + "[0].BUSI_TP", this.getBusiTp());
		ElemUtil.put(inElemName + "[0].PAY_TP", this.getPayTp());
		ElemUtil.put(inElemName + "[0].MONTH", this.getMonth());
		ElemUtil.put(inElemName + "[0].PAY_NO", this.getPayNo());
		ElemUtil.put(inElemName + "[0].ACCT", this.getAcct());
		ElemUtil.put(inElemName + "[0].ACCT_NAME", this.getAcctName());
		ElemUtil.put(inElemName + "[0].AMT", this.getAmt());
		ElemUtil.put(inElemName + "[0].LATE_FEE_AMT", this.getLateFeeAmt());
		ElemUtil.put(inElemName + "[0].TOT_AMT", this.getTotAmt());
		ElemUtil.put(inElemName + "[0].CURR", this.getCurr());
		ElemUtil.put(inElemName + "[0].BILL_NO", this.getBillNo());
		ElemUtil.put(inElemName + "[0].REQ_ORD_NO", this.getReqOrdNo());
		ElemUtil.put(inElemName + "[0].EXEC_ENTR_NO", this.getExecEntrNo());
		ElemUtil.put(inElemName + "[0].MSG_CLOB", this.getMsgClob());

    }
	
    
	public String getExecEntrNo() {
		return execEntrNo;
	}


	public void setExecEntrNo(String execEntrNo) {
		this.execEntrNo = execEntrNo;
	}


	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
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

	public String getBillNo() {
		return billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	public String getReqOrdNo() {
		return reqOrdNo;
	}

	public void setReqOrdNo(String reqOrdNo) {
		this.reqOrdNo = reqOrdNo;
	}

	@Override
	public String toString() {
		return "OcpGpmTrdPayReqDTO_1_00_001 [busiTp=" + busiTp + ", payTp=" + payTp + ", month = "+ month + ", payNo=" 
				+ payNo + ", acct="+ acct + ", acctName=" + acctName + ", amt=" + amt + ", lateFeeAmt=" + lateFeeAmt + ", "
				+ "totAmt=" + totAmt + ", curr=" + curr + ", billNo=" + billNo + ", reqOrdNo=" + reqOrdNo + ", execEntrNo="+ execEntrNo +"]";
	}
	
	
}
