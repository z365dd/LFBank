package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppBusCardAcctQryReqDTO {

	private String acct;// 账号
	private String appId;// 应用标识号
	private String stat;// 状态
	private String cardKd;// 卡种
	private String strDate;// 开始日期
	private String endDate;// 结束日期

	public MLppBusCardAcctQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		acct = CommUtil.trim((String) body.getValue("ACCT"));
		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		stat = CommUtil.trim((String) body.getValue("STAT"));
		cardKd = CommUtil.trim((String) body.getValue("CARD_KD"));
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));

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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getCardKd() {
		return cardKd;
	}

	public void setCardKd(String cardKd) {
		this.cardKd = cardKd;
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

}
