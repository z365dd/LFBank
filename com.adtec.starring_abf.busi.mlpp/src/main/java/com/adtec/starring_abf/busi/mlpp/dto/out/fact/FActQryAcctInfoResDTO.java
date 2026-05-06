package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

import java.util.ArrayList;
import java.util.List;

public class FActQryAcctInfoResDTO {
	public static final String ACCT_STAT_NORMAL = "00"; // 00-正常
	public static final String ACCT_STAT_FREEZ = "01"; // 01-冻结
	public static final String ACCT_STAT_LOSS = "02"; // 02-挂失
	public static final String ACCT_STAT_CANCEL = "03"; // 03-销户
	public static final String INNER_ACCT = "TA"; // 内部户

	private String homeTelNo;// 家庭电话号码
	private String acctTp;// 客户账号类型 账户类型
							// 0--系统账号,1--卡,2--活期一本通,3--定期一本通,4--存折,5--存单,6--理财账户,7--股金账户,8--贷款账户,9--内部账,A--AIO账户,B--一号通,F--储蓄一本通,G--国债,N--电子储蓄国债,X--待销账,K--会计账户,D--电子账户,E--大额存单,S-三类户
	private String certNo;// 证件号码
	private String certTp;// 证件类型
	private String certValDate;// 证件失效日期
	private String blackWhiteFlg;// 黑灰名单标志

	private double validBal;// 可用余额
	private String curr;// 币种
	private String custName;// 客户名称

	private String acct;// 账号
	private String acctStat;// 账户状态 A--正常,C--销户,D--久悬户,I--转营业外收入,W--未激活,F--金额冻结,E--封闭冻结,S-睡眠,,

	private String vchTp;// 凭证类型
	private String vchBatNo;// 凭证批号
	private String vchNo;// 凭证序号
	private String vchStat;// 凭证状态
							// 0--正常,1--正式挂失,2--作废,3--联动使用,4--口头挂失,5--抵质押,6--解押,7--待销毁,B--预制,C--待发,D--预制未打卡,E--事后未打卡,F--换卡未打卡,G--预销卡,I--已销毁,J--卡待销毁,K--预换卡,N--睡眠卡,Q--支票圈存,S--停用,T--在途,X--票据公示催告,Y--票据挂失止付,M--提起诉讼,j--指纹挂失,m--使用,n--凭证遗失,z--注销,h--换卡不换号未打卡,y--换卡不换号,l--已销卡未销户,L--锁定,
	private String valDate; // 有效期终止日期
	private String chkFlg; // 身份核查标志
	private String entrTelNo;// 单位电话号码
	private String openAcctBrch;// 开账户机构
	private String openAcctDate;// 开账户日期

	private double bal;// 余额
	private String prodCode;// 产品代码

	private String wdrMeth;// 支取方式 0--无,1--凭密码,2--凭证件,3--凭密码+证件,4--凭密码+印签,5--凭印鉴/签名,9--不校验支付条件
	private String acctName;// 账户名称
	private String custNo;// 客户号
	private String phoneNo;// 手机号码
	private String acctFlg;// 账户标志
	private String lostFlg;// 挂失标志
	private String freezFlg;// 冻结标志
	private String mdmStat;// 介质状态
	private String openStat;// 开通状态
	private String stopPayStat;// 停止支付状态 账户只收不付标志
	private String stopPayeeStat;// 账户只付不收标志
	private String depotTp;// 存款类型
	private String mdmTp;// 介质类型
	private String regionCode;// 地区代码
	private String acctLvl;// 账户等级
	private String cardLvl;// 卡级别
	private String intrmAcctStat; // 内部户状态
									// 01--贴现,02--投资-买卖债券,03--投资-回购债券,04--同业拆借,05--系统内上存下拆,06--系统内上下级备付金,07--系统内上下级通用账户,08--存放同业活期,09--存放同业定期,10--内部资金专户,20--待销账号序号,30--待销账组号,31--贴现票据组号,90--内部会计账,99--其他(或全部),
	private double intrmAcctBal; // 内部户余额
	private String intrmBushKd; // 内部账户业务种类
	private String intrmAcctBalTp; // 内部账户余额方向0--借方；1--贷方
	private String intrmAcctBalProp; // 内部账户余额性质 0--借方；1--贷方；2--轧差；3--双方
	private String intrmAcctBrch; // 内部账户营业机构

	private String acctFrzFlg; // 账户金额冻结标志
	private String acctCloFrzFlg; // 账户封闭冻结标志
	private String acctNum; // 子户个数
	private String acctUse; // 账户用途

	private String busiCode; // 业务编码
	private String acctMode; // DP--借记账户；TA--内部账户

	private String custTp;
	private String brchName;

	List<FActQryAcctInfoResListDTO> list = new ArrayList<FActQryAcctInfoResListDTO>();

	
	@Override
	public String toString() {
		return "FActQryAcctInfoResDTO [homeTelNo=" + homeTelNo + ", acctTp=" + acctTp + ", certNo=" + certNo
				+ ", certTp=" + certTp + ", certValDate=" + certValDate + ", blackWhiteFlg=" + blackWhiteFlg
				+ ", validBal=" + validBal + ", curr=" + curr + ", custName=" + custName + ", acct=" + acct
				+ ", acctStat=" + acctStat + ", vchTp=" + vchTp + ", vchBatNo=" + vchBatNo + ", vchNo=" + vchNo
				+ ", vchStat=" + vchStat + ", valDate=" + valDate + ", chkFlg=" + chkFlg + ", entrTelNo=" + entrTelNo
				+ ", openAcctBrch=" + openAcctBrch + ", openAcctDate=" + openAcctDate + ", bal=" + bal + ", prodCode="
				+ prodCode + ", wdrMeth=" + wdrMeth + ", acctName=" + acctName + ", custNo=" + custNo + ", phoneNo="
				+ phoneNo + ", acctFlg=" + acctFlg + ", lostFlg=" + lostFlg + ", freezFlg=" + freezFlg + ", mdmStat="
				+ mdmStat + ", openStat=" + openStat + ", stopPayStat=" + stopPayStat + ", stopPayeeStat="
				+ stopPayeeStat + ", depotTp=" + depotTp + ", mdmTp=" + mdmTp + ", regionCode=" + regionCode
				+ ", acctLvl=" + acctLvl + ", cardLvl=" + cardLvl + ", intrmAcctStat=" + intrmAcctStat
				+ ", intrmAcctBal=" + intrmAcctBal + ", intrmBushKd=" + intrmBushKd + ", intrmAcctBalTp="
				+ intrmAcctBalTp + ", intrmAcctBalProp=" + intrmAcctBalProp + ", intrmAcctBrch=" + intrmAcctBrch
				+ ", acctFrzFlg=" + acctFrzFlg + ", acctCloFrzFlg=" + acctCloFrzFlg + ", acctNum=" + acctNum
				+ ", acctUse=" + acctUse + ", busiCode=" + busiCode + ", acctMode=" + acctMode + ", custTp=" + custTp
				+ ", brchName=" + brchName + ", list=" + list + "]";
	}

	public String getCertValDate() {
		return certValDate;
	}

	public void setCertValDate(String certValDate) {
		this.certValDate = certValDate;
	}

	public String getBlackWhiteFlg() {
		return blackWhiteFlg;
	}

	public void setBlackWhiteFlg(String blackWhiteFlg) {
		this.blackWhiteFlg = blackWhiteFlg;
	}

	public String getVchBatNo() {
		return vchBatNo;
	}

	public void setVchBatNo(String vchBatNo) {
		this.vchBatNo = vchBatNo;
	}

	public String getValDate() {
		return valDate;
	}

	public void setValDate(String valDate) {
		this.valDate = valDate;
	}

	public String getChkFlg() {
		return chkFlg;
	}

	public void setChkFlg(String chkFlg) {
		this.chkFlg = chkFlg;
	}

	public String getIntrmBushKd() {
		return intrmBushKd;
	}

	public void setIntrmBushKd(String intrmBushKd) {
		this.intrmBushKd = intrmBushKd;
	}

	public String getIntrmAcctBrch() {
		return intrmAcctBrch;
	}

	public void setIntrmAcctBrch(String intrmAcctBrch) {
		this.intrmAcctBrch = intrmAcctBrch;
	}

	public String getAcctFrzFlg() {
		return acctFrzFlg;
	}

	public void setAcctFrzFlg(String acctFrzFlg) {
		this.acctFrzFlg = acctFrzFlg;
	}

	public String getAcctCloFrzFlg() {
		return acctCloFrzFlg;
	}

	public void setAcctCloFrzFlg(String acctCloFrzFlg) {
		this.acctCloFrzFlg = acctCloFrzFlg;
	}

	public String getAcctNum() {
		return acctNum;
	}

	public void setAcctNum(String acctNum) {
		this.acctNum = acctNum;
	}

	public String getAcctUse() {
		return acctUse;
	}

	public void setAcctUse(String acctUse) {
		this.acctUse = acctUse;
	}

	public String getBrchName() {
		return brchName;
	}

	public void setBrchName(String brchName) {
		this.brchName = brchName;
	}

	public String getCustTp() {
		return custTp;
	}

	public void setCustTp(String custTp) {
		this.custTp = custTp;
	}

	public List<FActQryAcctInfoResListDTO> getList() {
		return list;
	}

	public void setList(List<FActQryAcctInfoResListDTO> list) {
		this.list = list;
	}

	public String getIntrmAcctBalProp() {
		return intrmAcctBalProp;
	}

	public void setIntrmAcctBalProp(String intrmAcctBalProp) {
		this.intrmAcctBalProp = intrmAcctBalProp;
	}

	public String getAcctMode() {
		return acctMode;
	}

	public void setAcctMode(String acctMode) {
		this.acctMode = acctMode;
	}

	public String getHomeTelNo() {
		return homeTelNo;
	}

	public String getVchStat() {
		return vchStat;
	}

	public void setVchStat(String vchStat) {
		this.vchStat = vchStat;
	}

	public String getStopPayeeStat() {
		return stopPayeeStat;
	}

	public void setStopPayeeStat(String stopPayeeStat) {
		this.stopPayeeStat = stopPayeeStat;
	}

	public double getIntrmAcctBal() {
		return intrmAcctBal;
	}

	public void setIntrmAcctBal(double intrmAcctBal) {
		this.intrmAcctBal = intrmAcctBal;
	}

	public String getIntrmAcctBalTp() {
		return intrmAcctBalTp;
	}

	public void setIntrmAcctBalTp(String intrmAcctBalTp) {
		this.intrmAcctBalTp = intrmAcctBalTp;
	}

	public String getBusiCode() {
		return busiCode;
	}

	public void setBusiCode(String busiCode) {
		this.busiCode = busiCode;
	}

	public String getIntrmAcctStat() {
		return intrmAcctStat;
	}

	public void setIntrmAcctStat(String intrmAcctStat) {
		this.intrmAcctStat = intrmAcctStat;
	}

	public void setHomeTelNo(String homeTelNo) {
		this.homeTelNo = homeTelNo;
	}

	public String getAcctTp() {
		return acctTp;
	}

	public void setAcctTp(String acctTp) {
		this.acctTp = acctTp;
	}

	public String getOpenAcctDate() {
		return openAcctDate;
	}

	public void setOpenAcctDate(String openAcctDate) {
		this.openAcctDate = openAcctDate;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public double getValidBal() {
		return validBal;
	}

	public void setValidBal(double validBal) {
		this.validBal = validBal;
	}

	public String getCurr() {
		return curr;
	}

	public void setCurr(String curr) {
		this.curr = curr;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getVchTp() {
		return vchTp;
	}

	public void setVchTp(String vchTp) {
		this.vchTp = vchTp;
	}

	public String getEntrTelNo() {
		return entrTelNo;
	}

	public void setEntrTelNo(String entrTelNo) {
		this.entrTelNo = entrTelNo;
	}

	public String getAcctStat() {
		return acctStat;
	}

	public void setAcctStat(String acctStat) {
		this.acctStat = acctStat;
	}

	public String getOpenAcctBrch() {
		return openAcctBrch;
	}

	public void setOpenAcctBrch(String openAcctBrch) {
		this.openAcctBrch = openAcctBrch;
	}

	public double getBal() {
		return bal;
	}

	public void setBal(double bal) {
		this.bal = bal;
	}

	public String getProdCode() {
		return prodCode;
	}

	public void setProdCode(String prodCode) {
		this.prodCode = prodCode;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getVchNo() {
		return vchNo;
	}

	public void setVchNo(String vchNo) {
		this.vchNo = vchNo;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getWdrMeth() {
		return wdrMeth;
	}

	public void setWdrMeth(String wdrMeth) {
		this.wdrMeth = wdrMeth;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAcctFlg() {
		return acctFlg;
	}

	public void setAcctFlg(String acctFlg) {
		this.acctFlg = acctFlg;
	}

	public String getLostFlg() {
		return lostFlg;
	}

	public void setLostFlg(String lostFlg) {
		this.lostFlg = lostFlg;
	}

	public String getFreezFlg() {
		return freezFlg;
	}

	public void setFreezFlg(String freezFlg) {
		this.freezFlg = freezFlg;
	}

	public String getMdmStat() {
		return mdmStat;
	}

	public void setMdmStat(String mdmStat) {
		this.mdmStat = mdmStat;
	}

	public String getOpenStat() {
		return openStat;
	}

	public void setOpenStat(String openStat) {
		this.openStat = openStat;
	}

	public String getStopPayStat() {
		return stopPayStat;
	}

	public void setStopPayStat(String stopPayStat) {
		this.stopPayStat = stopPayStat;
	}

	public String getDepotTp() {
		return depotTp;
	}

	public void setDepotTp(String depotTp) {
		this.depotTp = depotTp;
	}

	public String getMdmTp() {
		return mdmTp;
	}

	public void setMdmTp(String mdmTp) {
		this.mdmTp = mdmTp;
	}

	public String getRegionCode() {
		return regionCode;
	}

	public void setRegionCode(String regionCode) {
		this.regionCode = regionCode;
	}

	public String getAcctLvl() {
		return acctLvl;
	}

	public void setAcctLvl(String acctLvl) {
		this.acctLvl = acctLvl;
	}

	public String getCardLvl() {
		return cardLvl;
	}

	public void setCardLvl(String cardLvl) {
		this.cardLvl = cardLvl;
	}

}
