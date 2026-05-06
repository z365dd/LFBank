package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardActiveReqDTO {

	private String appId;// 应用标识号
	private String random;// 随机数
	private String cardTp;// 卡类型
	private String cardKd; // 卡种
	private String acctName;// 账户名称
	private String certNo;// 证件号码
	private String certTp;// 证件类型
	private String phoneNo;// 手机号码
	private String addr;// 地址
	private double depotAmt;// 押金金额
	private String acct;// 账号
	private String pwd;// 密码
	private String othSys;// 第三方系统

	public MLppBusCardActiveReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		if (StringTool.isNullOrEmpty(appId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "应用标识号不能为空");
		}
		random = CommUtil.trim((String) body.getValue("RANDOM"));
		if (StringTool.isNullOrEmpty(random)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "随机数不能为空");
		}
		cardTp = CommUtil.trim((String) body.getValue("CARD_TP"));
		if (StringTool.isNullOrEmpty(cardTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "卡类型不能为空");
		}
		acctName = CommUtil.trim((String) body.getValue("ACCT_NAME"));
		certNo = CommUtil.trim((String) body.getValue("CERT_NO"));
		certTp = CommUtil.trim((String) body.getValue("CERT_TP"));
		phoneNo = CommUtil.trim((String) body.getValue("PHONE_NO"));
		addr = CommUtil.trim((String) body.getValue("ADDR"));
		if (body.getValue("DEPOT_AMT") != null) {
			depotAmt = (double) body.getValue("DEPOT_AMT");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
		}
		pwd = CommUtil.trim((String) body.getValue("PWD"));
		if (StringTool.isNullOrEmpty(pwd)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "密码不能为空");
		}
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}
		cardKd = CommUtil.trim((String) body.getValue("CARD_KD"));
		if (StringTool.isNullOrEmpty(cardKd)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "卡种不能为空");
		}
		if(!BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(cardKd) && !BusCardAcctDO.CARD_KD_NOT_FREE_DEPOT.equals(cardKd)){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "未知的卡种");
		}

	}

	public String getCardKd() {
		return cardKd;
	}

	public void setCardKd(String cardKd) {
		this.cardKd = cardKd;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getRandom() {
		return random;
	}

	public void setRandom(String random) {
		this.random = random;
	}

	public String getCardTp() {
		return cardTp;
	}

	public void setCardTp(String cardTp) {
		this.cardTp = cardTp;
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

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public double getDepotAmt() {
		return depotAmt;
	}

	public void setDepotAmt(double depotAmt) {
		this.depotAmt = depotAmt;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
	}

}
