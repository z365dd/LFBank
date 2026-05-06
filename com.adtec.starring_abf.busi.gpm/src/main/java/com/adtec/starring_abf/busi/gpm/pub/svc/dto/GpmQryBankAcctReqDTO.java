package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryBankAcctReqDTO {
	private String acct;//账号
	private String acctName;//账号名称
	private String certTp;//证件类型
	private String certNo;//证件号码
	
	public GpmQryBankAcctReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		acct= CommUtil.trim((String) req.getValue("ACCT"));
		acctName= CommUtil.trim((String) req.getValue("ACCT_NAME"));
		certTp= CommUtil.trim((String) req.getValue("CERT_TP"));
		certNo= CommUtil.trim((String) req.getValue("CERT_NO"));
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
	
	@Override
	public String toString() {
		return "GpmQryBankAcctReqDTO_1_00_001 [acct=" + acct + ",acctName="+ acctName +",certTp="+ certTp +",certNo="+ certNo +"]	";
	}
	
}
