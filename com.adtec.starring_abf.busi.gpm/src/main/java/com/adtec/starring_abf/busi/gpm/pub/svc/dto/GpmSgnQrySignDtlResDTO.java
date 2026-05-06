package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmSgnQrySignDtlResDTO {
	
	private String busiNo;	//	业务编号
	private String busiName;	//	业务名称
	private String entrNo;	//	单位编号
	private String entrName;	//	单位名称
	private String signProtNo;	//	签约协议号
	private String payNo;	//	缴费号
	private String othCustName;	//	第三方客户名称
	private String acct;	//	帐号
	private String acctName;	//	账号名称
	private String curr;	//	币种
	private String certTp;	//	证件类型
	private String certNo;	//	证件号码
	private String ctctPhoneNo;	//	联系电话
	private String postTp;	//	邮寄类型
	private String postEcd;	//	邮编
	private String addr;	//	地址
	private String email;	//	电子邮件
	private String signStat;	//	签约状态

	public void toDataPool() {
        // 赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();

        ElemUtil.put(outElemName+"[0].BUSI_NO", this.getBusiNo());
        ElemUtil.put(outElemName+"[0].BUSI_NAME", this.getBusiName());
        ElemUtil.put(outElemName+"[0].ENTR_NO", this.getEntrNo());
        ElemUtil.put(outElemName+"[0].ENTR_NAME", this.getEntrName());
        ElemUtil.put(outElemName+"[0].SIGN_PROT_NO", this.getSignProtNo());
        ElemUtil.put(outElemName+"[0].PAY_NO", this.getPayNo());
        ElemUtil.put(outElemName+"[0].OTH_CUST_NAME", this.getOthCustName());
        ElemUtil.put(outElemName+"[0].ACCT", this.getAcct());
        ElemUtil.put(outElemName+"[0].ACCT_NAME", this.getAcctName());
        ElemUtil.put(outElemName+"[0].CURR", this.getCurr());
        ElemUtil.put(outElemName+"[0].CERT_TP", this.getCertTp());
        ElemUtil.put(outElemName+"[0].CERT_NO", this.getCertNo());
        ElemUtil.put(outElemName+"[0].CTCT_PHONE_NO", this.getCtctPhoneNo());
        ElemUtil.put(outElemName+"[0].POST_TP", this.getPostTp());
        ElemUtil.put(outElemName+"[0].POST_ECD", this.getPostEcd());
        ElemUtil.put(outElemName+"[0].ADDR", this.getAddr());
        ElemUtil.put(outElemName+"[0].EMAIL", this.getEmail());
        ElemUtil.put(outElemName+"[0].SIGN_STAT", this.getSignStat());
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}

	public String getEntrNo() {
		return entrNo;
	}

	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}

	public String getEntrName() {
		return entrName;
	}

	public void setEntrName(String entrName) {
		this.entrName = entrName;
	}

	public String getSignProtNo() {
		return signProtNo;
	}

	public void setSignProtNo(String signProtNo) {
		this.signProtNo = signProtNo;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getOthCustName() {
		return othCustName;
	}

	public void setOthCustName(String othCustName) {
		this.othCustName = othCustName;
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

	public String getCurr() {
		return curr;
	}

	public void setCurr(String curr) {
		this.curr = curr;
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

	public String getCtctPhoneNo() {
		return ctctPhoneNo;
	}

	public void setCtctPhoneNo(String ctctPhoneNo) {
		this.ctctPhoneNo = ctctPhoneNo;
	}

	public String getPostTp() {
		return postTp;
	}

	public void setPostTp(String postTp) {
		this.postTp = postTp;
	}

	public String getPostEcd() {
		return postEcd;
	}

	public void setPostEcd(String postEcd) {
		this.postEcd = postEcd;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	@Override
	public String toString() {
		return "GpmSgnQrySignDtlResDTO_1_00_001 [busiNo=" + busiNo + ", busiName=" + busiName + ", entrNo=" + entrNo
				+ ", entrName=" + entrName + ", signProtNo=" + signProtNo + ", payNo=" + payNo + ", othCustName="
				+ othCustName + ", acct=" + acct + ", acctName=" + acctName + ", curr=" + curr + ", certTp=" + certTp
				+ ", certNo=" + certNo + ", ctctPhoneNo=" + ctctPhoneNo + ", postTp=" + postTp + ", postEcd=" + postEcd
				+ ", addr=" + addr + ", email=" + email + ", signStat=" + signStat + "]";
	}

}
