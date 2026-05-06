package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppPayComnRevsReqDTO {

	private String origReqSeq;// 原请求流水
	private String origReqDate;// 原请求日期
	private String origChnlNo;// 原渠道号
	private String payNo;// 缴费号
	private String acct;// 账号
	private double totAmt;// 总金额
	private String revsDesc;// 冲正描述
	private String msgClob;// 报文CLOB

	public MLppPayComnRevsReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		origReqSeq = CommUtil.trim((String) body.getValue("ORIG_REQ_SEQ"));
		if (StringTool.isNullOrEmpty(origReqSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水不能为空");
		}
		origReqDate = CommUtil.trim((String) body.getValue("ORIG_REQ_DATE"));
		if (StringTool.isNullOrEmpty(origReqDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空");
		}
		origChnlNo = CommUtil.trim((String) body.getValue("ORIG_CHNL_NO"));
		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		if (StringTool.isNullOrEmpty(payNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号不能为空");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (body.getValue("TOT_AMT") != null) {
			totAmt = (double) body.getValue("TOT_AMT");
		}
		revsDesc = CommUtil.trim((String) body.getValue("REVS_DESC"));
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));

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

	public String getRevsDesc() {
		return revsDesc;
	}

	public void setRevsDesc(String revsDesc) {
		this.revsDesc = revsDesc;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
