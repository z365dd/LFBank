package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardStatQryResDTO {

	private String acct;// 账号
	private String appId;// 应用标识号
	private String tranTp;// 交易类型
	private String stat;// 状态
	private String confmStat;// 确认状态
	private double tranAmt;// 交易金额
	private String acctName;// 账户名称
	private String certNo;// 证件号码
	private String certTp;// 证件类型
	private String chnlNo;// 渠道号
	private String hostDate;// 核心日期
	private String hostSeq;// 核心流水

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("ACCT", acct);
		body.setValue("APP_ID", appId);
		body.setValue("TRAN_TP", tranTp);
		body.setValue("STAT", stat);
		body.setValue("CONFM_STAT", confmStat);
		body.setValue("TRAN_AMT", tranAmt);
		body.setValue("ACCT_NAME", acctName);
		body.setValue("CERT_NO", certNo);
		body.setValue("CERT_TP", certTp);
		body.setValue("CHNL_NO", chnlNo);
		body.setValue("HOST_DATE", hostDate);
		body.setValue("HOST_SEQ", hostSeq);

	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getConfmStat() {
		return confmStat;
	}

	public void setConfmStat(String confmStat) {
		this.confmStat = confmStat;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getHostSeq() {
		return hostSeq;
	}

	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

}
