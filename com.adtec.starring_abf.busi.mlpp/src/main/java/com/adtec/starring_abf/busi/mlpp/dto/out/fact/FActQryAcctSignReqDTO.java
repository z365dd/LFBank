package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActQryAcctSignReqDTO {

	private String custNo;// 客户号
	private String acct;// 商户结算账号
	private String agtBusiNo;// 代理业务号
	private String entrNo;// 单位编号
	private String strNum;// 起始笔数
	private String endNum;// 查询笔数
	private String strDate;// 起始日期
	private String endDate;// 终止日期
	private String openFlg;// 开通标志0-未开通；1-已开通
	private String dcFlg;// 收付标志0--代收 1--代付

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAgtBusiNo() {
		return agtBusiNo;
	}

	public void setAgtBusiNo(String agtBusiNo) {
		this.agtBusiNo = agtBusiNo;
	}

	public String getEntrNo() {
		return entrNo;
	}

	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}

	public String getStrNum() {
		return strNum;
	}

	public void setStrNum(String strNum) {
		this.strNum = strNum;
	}

	public String getEndNum() {
		return endNum;
	}

	public void setEndNum(String endNum) {
		this.endNum = endNum;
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

	public String getOpenFlg() {
		return openFlg;
	}

	public void setOpenFlg(String openFlg) {
		this.openFlg = openFlg;
	}

	public String getDcFlg() {
		return dcFlg;
	}

	public void setDcFlg(String dcFlg) {
		this.dcFlg = dcFlg;
	}

}
