package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppTrdPayResDTO {

	private String respSeq;// 响应流水
	private String respDate;// 响应日期
	private String respTime;// 响应时间
	private String msgClob;// 报文CLOB
	private Double bal;
	private String custName;
	private String addr;
	private String payTime;

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPTRDPAY_RES");

		respSeq = (String) body.getValue("RESP_SEQ");
		respDate = (String) body.getValue("RESP_DATE");
		respTime = (String) body.getValue("RESP_TIME");
		msgClob = (String) body.getValue("MSG_CLOB");
		custName = (String) body.getValue("CUST_NAME");
		addr = (String) body.getValue("ADDR");
		payTime = (String) body.getValue("PAY_TIME");
		if (body.getValue("BAL") != null) {
			bal = (double) body.getValue("BAL");
		}
	}

	public String getPayTime() {
		return payTime;
	}

	public void setPayTime(String payTime) {
		this.payTime = payTime;
	}

	public Double getBal() {
		return bal;
	}

	public void setBal(Double bal) {
		this.bal = bal;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getRespSeq() {
		return respSeq;
	}

	public void setRespSeq(String respSeq) {
		this.respSeq = respSeq;
	}

	public String getRespDate() {
		return respDate;
	}

	public void setRespDate(String respDate) {
		this.respDate = respDate;
	}

	public String getRespTime() {
		return respTime;
	}

	public void setRespTime(String respTime) {
		this.respTime = respTime;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
