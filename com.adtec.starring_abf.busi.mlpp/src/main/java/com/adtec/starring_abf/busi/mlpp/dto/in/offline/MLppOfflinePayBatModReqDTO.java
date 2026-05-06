package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflinePayBatModReqDTO {

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String batNo;// 批次号
	private String batName;// 批次名称
	private String tranTp;// 交易类型
	private String operTp;// 操作类型
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String msgClob;// 报文CLOB

	public MLppOfflinePayBatModReqDTO() {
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
		batNo = CommUtil.trim((String) body.getValue("BAT_NO"));
		if (StringTool.isNullOrEmpty(batNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次号不能为空");
		}
		batName = CommUtil.trim((String) body.getValue("BAT_NAME"));
		if (StringTool.isNullOrEmpty(batName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "批次名称不能为空");
		}
		tranTp = CommUtil.trim((String) body.getValue("TRAN_TP"));
		operTp = CommUtil.trim((String) body.getValue("OPER_TP"));
		if (StringTool.isNullOrEmpty(operTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "操作类型不能为空");
		}
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));
		shortRmrk = CommUtil.trim((String) body.getValue("SHORT_RMRK"));
		midRmrk = CommUtil.trim((String) body.getValue("MID_RMRK"));
		longRmrk = CommUtil.trim((String) body.getValue("LONG_RMRK"));
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));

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

	public String getBatNo() {
		return batNo;
	}

	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}

	public String getBatName() {
		return batName;
	}

	public void setBatName(String batName) {
		this.batName = batName;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getOperTp() {
		return operTp;
	}

	public void setOperTp(String operTp) {
		this.operTp = operTp;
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

	public String getShortRmrk() {
		return shortRmrk;
	}

	public void setShortRmrk(String shortRmrk) {
		this.shortRmrk = shortRmrk;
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
