package com.adtec.starring_abf.busi.mlpp.dto.out.ocp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OcpLppTrdQryRstResDTO {

	private String msgClob;// 报文CLOB
	private String stat;

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("OCPQRYRST_RES");

		msgClob = (String) body.getValue("MSG_CLOB");
		stat = (String) body.getValue("STAT");

	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
