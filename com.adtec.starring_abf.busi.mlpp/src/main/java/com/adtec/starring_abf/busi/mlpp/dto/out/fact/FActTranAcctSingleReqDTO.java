package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

import java.util.ArrayList;
import java.util.List;
public class FActTranAcctSingleReqDTO {

	private String busiKdNo; // 业务种类编号
	private String payTp;// 支付类型
	private String deAcct;// 借方账号
	private String deAcctName;// 借方账户名称
	private String deCurr;// 借方币种
	private String deCashRemFlg;// 借方钞汇标志
	private String deVchTp;// 借方凭证类型
	private String deVchNo;// 借方凭证号码
	private String deVchDate;// 借方凭证日期
	private String deCertTp;// 借方证件类型
	private String deCertNo;// 借方证件号码
	private String wdrMeth;// 支取方式
	private String payPwd;// 支付密码
	private String crAcct;// 贷方账号
	private String crAcctName;// 贷方账户名称
	private double tranAmt;// 交易金额
	private String oppBank;// 对手行号
	private String oppBankName;// 对手银行名称
	private String oppAcct;// 对手账户
	private String oppAcctName;// 对方账号名称
	private String sumCode;// 摘要代码
	private String sumDesc;// 摘要描述
	private String backsDate;// 倒推日
	private String lvlTwoTrackMsg;// 等级二磁道信息
	private String lvlThreeTrackMsg;// 等级三磁道信息
	private String cardSerNo;// 卡序列编号
	private String degrFlg;// 降级标志
	private String busiNo; // 业务编号
	private String chkData; // 对账数据区。要特殊处理和缴费的交易分开，对账的时候排除
	private String cashCode; // 现金项目代码。现金交易上送
	private String deAcctSer;// 借方账户序号
	private String crAcctSer;// 贷方账户序号
	private String deAcctTp;// 借方账户类型
	private String crAcctTp;// 贷方账户类型

	// 2023-11-16 核心1650记账交易交易对手信息
	private String crOrgName;// 贷方金融机构名称
	private String deOrgName; // 借方金融机构名称
	private String crOrgTp;// 贷方金融机构类型
	private String deOrgTp; // 借方金融机构类型
	private String crOrgCode; // 贷方金融机构代码
	private String deOrgCode; // 借方金融机构代码
	List<FActTranAcctSingleReqListDTO> list = new ArrayList<>();

	public String getCrOrgName() {
		return crOrgName;
	}

	public void setCrOrgName(String crOrgName) {
		this.crOrgName = crOrgName;
	}

	public String getDeOrgName() {
		return deOrgName;
	}

	public void setDeOrgName(String deOrgName) {
		this.deOrgName = deOrgName;
	}

	public String getCrOrgTp() {
		return crOrgTp;
	}

	public void setCrOrgTp(String crOrgTp) {
		this.crOrgTp = crOrgTp;
	}

	public String getDeOrgTp() {
		return deOrgTp;
	}

	public void setDeOrgTp(String deOrgTp) {
		this.deOrgTp = deOrgTp;
	}

	public String getCrOrgCode() {
		return crOrgCode;
	}

	public void setCrOrgCode(String crOrgCode) {
		this.crOrgCode = crOrgCode;
	}

	public String getDeOrgCode() {
		return deOrgCode;
	}

	public void setDeOrgCode(String deOrgCode) {
		this.deOrgCode = deOrgCode;
	}

	public String getDeAcctTp() {
		return deAcctTp;
	}

	public void setDeAcctTp(String deAcctTp) {
		this.deAcctTp = deAcctTp;
	}

	public String getCrAcctTp() {
		return crAcctTp;
	}

	public void setCrAcctTp(String crAcctTp) {
		this.crAcctTp = crAcctTp;
	}

	public String getDeAcctSer() {
		return deAcctSer;
	}

	public void setDeAcctSer(String deAcctSer) {
		this.deAcctSer = deAcctSer;
	}

	public String getCrAcctSer() {
		return crAcctSer;
	}

	public void setCrAcctSer(String crAcctSer) {
		this.crAcctSer = crAcctSer;
	}

	public String getCashCode() {
		return cashCode;
	}

	public void setCashCode(String cashCode) {
		this.cashCode = cashCode;
	}

	public String getChkData() {
		return chkData;
	}

	public void setChkData(String chkData) {
		this.chkData = chkData;
	}

	public String getBusiKdNo() {
		return busiKdNo;
	}

	public void setBusiKdNo(String busiKdNo) {
		this.busiKdNo = busiKdNo;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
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

	public String getOppBank() {
		return oppBank;
	}

	public void setOppBank(String oppBank) {
		this.oppBank = oppBank;
	}

	public String getOppBankName() {
		return oppBankName;
	}

	public void setOppBankName(String oppBankName) {
		this.oppBankName = oppBankName;
	}

	public String getOppAcct() {
		return oppAcct;
	}

	public void setOppAcct(String oppAcct) {
		this.oppAcct = oppAcct;
	}

	public String getOppAcctName() {
		return oppAcctName;
	}

	public void setOppAcctName(String oppAcctName) {
		this.oppAcctName = oppAcctName;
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

	public String getBacksDate() {
		return backsDate;
	}

	public void setBacksDate(String backsDate) {
		this.backsDate = backsDate;
	}

	public String getLvlTwoTrackMsg() {
		return lvlTwoTrackMsg;
	}

	public void setLvlTwoTrackMsg(String lvlTwoTrackMsg) {
		this.lvlTwoTrackMsg = lvlTwoTrackMsg;
	}

	public String getLvlThreeTrackMsg() {
		return lvlThreeTrackMsg;
	}

	public void setLvlThreeTrackMsg(String lvlThreeTrackMsg) {
		this.lvlThreeTrackMsg = lvlThreeTrackMsg;
	}

	public String getCardSerNo() {
		return cardSerNo;
	}

	public void setCardSerNo(String cardSerNo) {
		this.cardSerNo = cardSerNo;
	}

	public String getDegrFlg() {
		return degrFlg;
	}

	public void setDegrFlg(String degrFlg) {
		this.degrFlg = degrFlg;
	}

	public List<FActTranAcctSingleReqListDTO> getList() {
		return list;
	}
	public void setList(List<FActTranAcctSingleReqListDTO> list) {
		this.list = list;
	}
}
