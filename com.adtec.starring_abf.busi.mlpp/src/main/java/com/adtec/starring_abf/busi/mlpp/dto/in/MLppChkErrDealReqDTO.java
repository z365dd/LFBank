package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppChkErrDealReqDTO {

	private String busiNo;// 业务编号
	private String clrDate;// 清算日期
	private String origPlatDate;// 原平台日期
	private String origPlatSeq;// 原平台流水
	private String procTp;// 处理类型

	public MLppChkErrDealReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		clrDate = CommUtil.trim((String) body.getValue("CLR_DATE"));
		if (StringTool.isNullOrEmpty(clrDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "清算日期不能为空");
		}
		origPlatDate = CommUtil.trim((String) body.getValue("ORIG_PLAT_DATE"));
		if (StringTool.isNullOrEmpty(origPlatDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原平台日期不能为空");
		}
		origPlatSeq = CommUtil.trim((String) body.getValue("ORIG_PLAT_SEQ"));
		if (StringTool.isNullOrEmpty(origPlatSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原平台流水不能为空");
		}
		procTp = CommUtil.trim((String) body.getValue("PROC_TP"));
		if (StringTool.isNullOrEmpty(procTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "处理类型不能为空");
		}

	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public String getOrigPlatDate() {
		return origPlatDate;
	}

	public void setOrigPlatDate(String origPlatDate) {
		this.origPlatDate = origPlatDate;
	}

	public String getOrigPlatSeq() {
		return origPlatSeq;
	}

	public void setOrigPlatSeq(String origPlatSeq) {
		this.origPlatSeq = origPlatSeq;
	}

	public String getProcTp() {
		return procTp;
	}

	public void setProcTp(String procTp) {
		this.procTp = procTp;
	}

}
