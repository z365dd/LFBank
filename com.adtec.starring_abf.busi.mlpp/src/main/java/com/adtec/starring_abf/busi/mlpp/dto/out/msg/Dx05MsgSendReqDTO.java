package com.adtec.starring_abf.busi.mlpp.dto.out.msg;

/**
 * 亿美短信发送
 * 
 * @author sunlu8719
 *
 */
public class Dx05MsgSendReqDTO {
	private String publicKey;
	private String sign;
	private String encry;
	private String smsgData;
	private String reqDate;
	private String reqSeq;

	public String getPublicKey() {
		return publicKey;
	}

	public void setPublicKey(String publicKey) {
		this.publicKey = publicKey;
	}

	public String getSign() {
		return sign;
	}

	public void setSign(String sign) {
		this.sign = sign;
	}

	public String getEncry() {
		return encry;
	}

	public void setEncry(String encry) {
		this.encry = encry;
	}

	public String getSmsgData() {
		return smsgData;
	}

	public void setSmsgData(String smsgData) {
		this.smsgData = smsgData;
	}

	public String getReqDate() {
		return reqDate;
	}

	public void setReqDate(String reqDate) {
		this.reqDate = reqDate;
	}

	public String getReqSeq() {
		return reqSeq;
	}

	public void setReqSeq(String reqSeq) {
		this.reqSeq = reqSeq;
	}

}
