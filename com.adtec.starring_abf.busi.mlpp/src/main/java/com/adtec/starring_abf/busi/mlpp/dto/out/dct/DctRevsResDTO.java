package com.adtec.starring_abf.busi.mlpp.dto.out.dct;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class DctRevsResDTO {

	private String rsltFlg;// 结果标志
	private String rsltMsg;// 结果信息
	private String msgClob;// 报文CLOB

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("DCTREVS_RES");

		rsltFlg = (String) body.getValue("RSLT_FLG");
		rsltMsg = (String) body.getValue("RSLT_MSG");
		msgClob = (String) body.getValue("MSG_CLOB");

	}

	public String getRsltFlg() {
		return rsltFlg;
	}

	public void setRsltFlg(String rsltFlg) {
		this.rsltFlg = rsltFlg;
	}

	public String getRsltMsg() {
		return rsltMsg;
	}

	public void setRsltMsg(String rsltMsg) {
		this.rsltMsg = rsltMsg;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
