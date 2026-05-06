package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBatApplyReqDTO {

	private long totNum;// 总数量
	private double totAmt;// 总金额
	private String reqFileName;// 请求文件名称
	private String reqFileSetSeq;// 请求文件集流水
	private String msgClob;// 报文CLOB

	public MLppBatApplyReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		if (body.getValue("TOT_NUM") != null) {
			totNum = (long) body.getValue("TOT_NUM");
		}
		if (body.getValue("TOT_AMT") != null) {
			totAmt = (double) body.getValue("TOT_AMT");
		}
		reqFileName = CommUtil.trim((String) body.getValue("REQ_FILE_NAME"));
		if (StringTool.isNullOrEmpty(reqFileName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求文件名称不能为空");
		}
		reqFileSetSeq = CommUtil.trim((String) body.getValue("REQ_FILE_SET_SEQ"));
		if (StringTool.isNullOrEmpty(reqFileSetSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求文件集流水不能为空");
		}
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));

	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public String getReqFileName() {
		return reqFileName;
	}

	public void setReqFileName(String reqFileName) {
		this.reqFileName = reqFileName;
	}

	public String getReqFileSetSeq() {
		return reqFileSetSeq;
	}

	public void setReqFileSetSeq(String reqFileSetSeq) {
		this.reqFileSetSeq = reqFileSetSeq;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
