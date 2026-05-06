package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActQryAcctInfoReqDTO {

	private String acct;// 账号
	private String lvlTwoTrackMsg;// 等级二磁道信息
	private String lvlThreeTrackMsg;// 等级三磁道信息
	private String cardSerNo;// 卡序列编号
	public String getAcct() {
		return acct;
	}
	public void setAcct(String acct) {
		this.acct = acct;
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

}
