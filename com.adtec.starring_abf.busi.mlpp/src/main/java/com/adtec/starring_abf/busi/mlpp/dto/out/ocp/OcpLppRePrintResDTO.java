package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppRePrintResDTO {

	private String payNo;// 缴费号
	private String custName;// 名称
	private String custAddr;// 地址

	private String msgClob;// 报文CLOB

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPREPRINT_RES");

		payNo = (String) body.getValue("PAY_NO");
		custName = (String) body.getValue("CUST_NAME");
		custAddr = (String) body.getValue("CUST_ADDR");

		msgClob = (String) body.getValue("MSG_CLOB");

	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getCustAddr() {
		return custAddr;
	}

	public void setCustAddr(String custAddr) {
		this.custAddr = custAddr;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
