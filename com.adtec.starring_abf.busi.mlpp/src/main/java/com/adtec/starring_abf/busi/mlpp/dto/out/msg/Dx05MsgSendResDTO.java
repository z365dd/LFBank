package com.adtec.starring_abf.busi.mlpp.dto.out.msg;

/**
 * 亿美短信发送
 * 
 * @author sunlu8719
 *
 */
public class Dx05MsgSendResDTO {
	private String code;
	private String message;
	private String smsId;
	private String totNum;
	private String pkgsno;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getSmsId() {
		return smsId;
	}

	public void setSmsId(String smsId) {
		this.smsId = smsId;
	}

	public String getTotNum() {
		return totNum;
	}

	public void setTotNum(String totNum) {
		this.totNum = totNum;
	}

	public String getPkgsno() {
		return pkgsno;
	}

	public void setPkgsno(String pkgsno) {
		this.pkgsno = pkgsno;
	}

}
