package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflineBeforeRefundQryReqDTO {

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String busiNo;// 业务编号
	private String msgClob;// 报文CLOB

	public MLppOfflineBeforeRefundQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		platDate = CommUtil.trim((String) body.getValue("PLAT_DATE"));
		if (StringTool.isNullOrEmpty(platDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "平台日期不能为空");
		}
		platSeq = CommUtil.trim((String) body.getValue("PLAT_SEQ"));

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));

		if (StringTool.isNullOrEmpty(platSeq)) {
			if(msgClob.equals(OfflineDtlDO.OPER_STAT_ERR_ADD)){
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "收单流水不能为空");
			}else{
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "平台流水不能为空");
			}
		}
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getPlatSeq() {
		return platSeq;
	}

	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

}
