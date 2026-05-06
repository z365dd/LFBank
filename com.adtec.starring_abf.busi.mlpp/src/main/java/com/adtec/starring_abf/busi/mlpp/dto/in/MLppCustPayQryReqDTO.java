package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppCustPayQryReqDTO {

	private String payNo;// 缴费号
	private String busiNo;// 业务编号
	private String custNo;// 客户号
	private String openId;//开户ip
	private String busiTp;
	private String msgClob;// 报文CLOB

	public MLppCustPayQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		custNo = CommUtil.trim((String) body.getValue("CUST_NO"));
		openId = CommUtil.trim((String) body.getValue("OPEN_ID"));
		if (StringTool.isNullOrEmpty(custNo) && StringTool.isNullOrEmpty(openId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "客户号和开户id不能同时为空");
		}
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));
		busiTp = CommUtil.trim((String) body.getValue("BUSI_TP"));
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getOpenId() {
		return openId;
	}

	public void setOpenId(String openId) {
		this.openId = openId;
	}
}
