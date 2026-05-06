package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class GpmPayComnRevsReqDTO {
	
	private String flg;
	private String origRespSeq;
	private String origRespDate;
	private String origReqSeq;
	private String origReqDate;
	private String origChnlNo;
	private String payNo;
	private String acct;
	private double totAmt = 0.00;
	private String sumDesc;	
	private String msgClob;	
	
	public GpmPayComnRevsReqDTO()
	{
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		
		flg=CommUtil.trim((String)req.getValue("FLG"));
		origRespSeq=CommUtil.trim((String)req.getValue("ORIG_RESP_SEQ"));
		origRespDate=CommUtil.trim((String)req.getValue("ORIG_RESP_DATE"));
		origReqSeq=CommUtil.trim((String)req.getValue("ORIG_REQ_SEQ"));
		origReqDate=CommUtil.trim((String)req.getValue("ORIG_REQ_DATE"));
		origChnlNo=CommUtil.trim((String)req.getValue("ORIG_CHNL_NO"));
		payNo=CommUtil.trim((String)req.getValue("PAY_NO"));
		acct=CommUtil.trim((String)req.getValue("ACCT"));
		if(req.getValue("TOT_AMT")!=null){
			totAmt=(double)req.getValue("TOT_AMT");
		}
		CLog.info(PubUtil.getLogFile(), "原请求流水[%s]原请求日期[%s]缴费号[%s]账号[%s]冲正金额[%s]", 
				()->origReqSeq, ()->origReqDate, ()->payNo, ()->acct, ()->(totAmt+""));
		sumDesc=CommUtil.trim((String)req.getValue("SUM_DESC"));
		msgClob=CommUtil.trim((String)req.getValue("MSG_CLOB"));
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
	}

	public String getOrigRespSeq() {
		return origRespSeq;
	}

	public void setOrigRespSeq(String origRespSeq) {
		this.origRespSeq = origRespSeq;
	}

	public String getOrigRespDate() {
		return origRespDate;
	}

	public void setOrigRespDate(String origRespDate) {
		this.origRespDate = origRespDate;
	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getOrigChnlNo() {
		return origChnlNo;
	}

	public void setOrigChnlNo(String origChnlNo) {
		this.origChnlNo = origChnlNo;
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

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	@Override
	public String toString() {
		return "GpmPayComnRevsReqDTO_1_00_001 [flg=" + flg + ", origRespSeq=" + origRespSeq + ", origRespDate="
				+ origRespDate + ", origReqSeq=" + origReqSeq + ", origReqDate=" + origReqDate + ", origChnlNo="
				+ origChnlNo + ", payNo=" + payNo + ", acct=" + acct + ", totAmt=" + totAmt + ", sumDesc=" + sumDesc
				+ ", msgClob=" + msgClob + "]";
	}
}
