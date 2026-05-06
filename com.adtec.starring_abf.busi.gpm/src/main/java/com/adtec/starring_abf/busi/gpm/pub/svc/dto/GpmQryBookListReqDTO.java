package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryBookListReqDTO {
	
	public final static String RESP_FILE_FLG_Y = "0"; // 0-文件
	public final static String RESP_FILE_FLG_N = "1"; // 1-报文
	public final static String FILE_SVR_TP_1 = "1"; // 1-上传
	public final static String FILE_SVR_TP_2 = "2"; // 2-上传+推送
	public final static String FILE_SVR_TP_3 = "3"; // 3-上传+推送+转换
	
	private String seqTp;
	private String tranStat;
	private String prtStat;
	private String execEntrNo;
	private String chnlNo;
	private String strDate;
	private String endDate;
	private String origRespDate;
	private String origRespSeq;
	private String acct;
	private String payNo;
	private double maxAmt = 0.00;
	private double minAmt = 0.00;
	private String brch;
	private String tlrNo;
	private String respFileFlg;
	private String fileSvrTp;

	public GpmQryBookListReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		seqTp = CommUtil.trim((String) req.getValue("SEQ_TP"));
		tranStat = CommUtil.trim((String) req.getValue("TRAN_STAT"));
		prtStat = CommUtil.trim((String) req.getValue("PRT_STAT"));
		execEntrNo = CommUtil.trim((String) req.getValue("EXEC_ENTR_NO"));
		chnlNo = CommUtil.trim((String) req.getValue("CHNL_NO"));
		strDate = CommUtil.trim((String) req.getValue("STR_DATE"));
		endDate = CommUtil.trim((String) req.getValue("END_DATE"));
		origRespDate = CommUtil.trim((String) req.getValue("ORIG_RESP_DATE"));
		origRespSeq = CommUtil.trim((String) req.getValue("ORIG_RESP_SEQ"));
		acct = CommUtil.trim((String) req.getValue("ACCT"));
		payNo = CommUtil.trim((String) req.getValue("PAY_NO"));
		if (req.getValue("MAX_AMT") != null)
			maxAmt = (double) req.getValue("MAX_AMT");
		if (req.getValue("MIN_AMT") != null)
			minAmt = (double) req.getValue("MIN_AMT");
		brch = CommUtil.trim((String) req.getValue("BRCH"));
		tlrNo = CommUtil.trim((String) req.getValue("TLR_NO"));
		respFileFlg = CommUtil.trim((String) req.getValue("RESP_FILE_FLG"));
		fileSvrTp = CommUtil.trim((String) req.getValue("FILE_SVR_TP"));
	}

	public String getFileSvrTp() {
		return fileSvrTp;
	}

	public void setFileSvrTp(String fileSvrTp) {
		this.fileSvrTp = fileSvrTp;
	}

	public String getSeqTp() {
		return seqTp;
	}

	public void setSeqTp(String seqTp) {
		this.seqTp = seqTp;
	}

	public String getTranStat() {
		return tranStat;
	}

	public void setTranStat(String tranStat) {
		this.tranStat = tranStat;
	}

	public String getPrtStat() {
		return prtStat;
	}

	public void setPrtStat(String prtStat) {
		this.prtStat = prtStat;
	}

	public String getExecEntrNo() {
		return execEntrNo;
	}

	public void setExecEntrNo(String execEntrNo) {
		this.execEntrNo = execEntrNo;
	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getStrDate() {
		return strDate;
	}

	public void setStrDate(String strDate) {
		this.strDate = strDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getOrigRespDate() {
		return origRespDate;
	}

	public void setOrigRespDate(String origRespDate) {
		this.origRespDate = origRespDate;
	}

	public String getOrigRespSeq() {
		return origRespSeq;
	}

	public void setOrigRespSeq(String origRespSeq) {
		this.origRespSeq = origRespSeq;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public double getMaxAmt() {
		return maxAmt;
	}

	public void setMaxAmt(double maxAmt) {
		this.maxAmt = maxAmt;
	}

	public double getMinAmt() {
		return minAmt;
	}

	public void setMinAmt(double minAmt) {
		this.minAmt = minAmt;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getRespFileFlg() {
		return respFileFlg;
	}

	public void setRespFileFlg(String respFileFlg) {
		this.respFileFlg = respFileFlg;
	}

	@Override
	public String toString() {
		return "GpmQryBookListReqDTO_1_00_001 [seqTp=" + seqTp + ", tranStat=" + tranStat + ", prtStat=" + prtStat
				+ ", execEntrNo=" + execEntrNo + ", chnlNo=" + chnlNo + ",strDate=" + strDate + ", endDate=" + endDate 
				+ ", origRespDate=" + origRespDate + ", origRespSeq=" + origRespSeq + ", acct=" + acct + ", payNo=" + payNo 
				+ ", maxAmt=" + maxAmt + ", minAmt=" + minAmt + ", brch=" + brch + ", tlrNo=" + tlrNo + ", respFileFlg=" + respFileFlg 
				+ ", fileSvrTp=" + fileSvrTp + "]";
	}
}
