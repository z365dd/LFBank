package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflineProjModReqDTO {

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String projName;// 项目名称
	private String projDesc;// 项目描述
	private String projTp;// 项目类型
	private String operTp;// 操作类型
	private String stat;// 状态
	private double amt;// 金额
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String msgClob;// 报文CLOB
	private String oweMonth;

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public MLppOfflineProjModReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		busiName = CommUtil.trim((String) body.getValue("BUSI_NAME"));
		if (StringTool.isNullOrEmpty(busiName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务名称不能为空");
		}
		projName = CommUtil.trim((String) body.getValue("PROJ_NAME"));
		projDesc = CommUtil.trim((String) body.getValue("PROJ_DESC"));
		projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));
		operTp = CommUtil.trim((String) body.getValue("OPER_TP"));
		if (StringTool.isNullOrEmpty(operTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "操作类型不能为空");
		}
		stat = CommUtil.trim((String) body.getValue("STAT"));
		amt = 0.00;
		if (body.getValue("AMT") != null) {
			amt = (double) body.getValue("AMT");
		}
		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
		midRmrk = CommUtil.trim((String) body.getValue("MID_RMRK"));
		longRmrk = CommUtil.trim((String) body.getValue("LONG_RMRK"));
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));
		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public String getProjDesc() {
		return projDesc;
	}

	public void setProjDesc(String projDesc) {
		this.projDesc = projDesc;
	}

	public String getProjTp() {
		return projTp;
	}

	public void setProjTp(String projTp) {
		this.projTp = projTp;
	}

	public String getOperTp() {
		return operTp;
	}

	public void setOperTp(String operTp) {
		this.operTp = operTp;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public String getMidRmrk() {
		return midRmrk;
	}

	public void setMidRmrk(String midRmrk) {
		this.midRmrk = midRmrk;
	}

	public String getLongRmrk() {
		return longRmrk;
	}

	public void setLongRmrk(String longRmrk) {
		this.longRmrk = longRmrk;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
