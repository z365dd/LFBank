package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmPaySglPayReqDTO {
	
	private	String	payNo;
	private	String	acct;
	private	String	acctName;
	private	double	amt;
	private	String	reqOrdNo;
	private	String	clrDate;
	private	String	execEntrNo;
	private	String	othSignProtNo;
	public GpmPaySglPayReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		payNo        = CommUtil.trim((String) req.getValue("PAY_NO"));
		if (StringTool.isNullOrEmpty(payNo)) {
			throw PubUtil.getBaseException("80001004", "缴费号不能为空。"); // 80001004检查项错
		}
		acct        = CommUtil.trim((String) req.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException("80001004", "账号不能为空。"); // 80001004检查项错
		}
		acctName        = CommUtil.trim((String) req.getValue("ACCT_NAME"));
		if(req.getValue("AMT")!=null){
			amt        = (double) req.getValue("AMT");
		}
		reqOrdNo        = CommUtil.trim((String) req.getValue("REQ_ORD_NO"));
		clrDate   = CommUtil.trim((String) req.getValue("CLR_DATE"));
		execEntrNo   = CommUtil.trim((String) req.getValue("EXEC_ENTR_NO"));
		othSignProtNo   = CommUtil.trim((String) req.getValue("OTH_SIGN_PROT_NO"));
		CLog.info(PubUtil.getLogFile(), "缴费号[%s]缴费金额[%s]订单号[%s]账号[%s]清算日期[%s]", 
				()->payNo, ()->(amt+""), ()->reqOrdNo, ()->acct, ()->clrDate);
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

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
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
	public String getReqOrdNo() {
		return reqOrdNo;
	}
	public void setReqOrdNo(String reqOrdNo) {
		this.reqOrdNo = reqOrdNo;
	}
	
	@Override
	public String toString() {
		return "GpmPaySglPayReqDTO_1_00_001 [ clrDate="+ clrDate +",payNo=" + payNo + ", acct=" + acct + ", acctName="
				+ acctName + ", amt=" + amt + ", reqOrdNo=" + reqOrdNo + ",execEntrNo="+ execEntrNo +",othSignProtNo="+ othSignProtNo +"]";
	}

}
