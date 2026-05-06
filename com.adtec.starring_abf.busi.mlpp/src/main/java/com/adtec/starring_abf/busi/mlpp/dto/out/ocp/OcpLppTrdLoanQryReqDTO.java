package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppTrdLoanQryReqDTO {

	private String payNo;// 缴费号
	private String month;// 月份
	private String msgClob;// 报文CLOB

	public void toDataPool() {
		CompSDO body = ElemUtil.getRootSDO("OCPLPPTRDLOANQRY_REQ");

		body.setValue("PAY_NO", payNo);
		body.setValue("MONTH", month);
		body.setValue("MSG_CLOB", msgClob);

	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
