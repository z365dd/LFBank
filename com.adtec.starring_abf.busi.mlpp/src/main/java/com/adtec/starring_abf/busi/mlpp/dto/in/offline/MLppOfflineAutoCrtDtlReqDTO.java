package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflineAutoCrtDtlReqDTO {

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String projName;// 项目名称
	private String projDesc;// 项目描述
	private String projTp;// 项目类型
	private String oweMonth;// 欠费月份
	private String lastTranDate;// 上次账单日期
	private String strDate;// 缴费开始日期
	private String endDate;// 缴费截止日期

	public MLppOfflineAutoCrtDtlReqDTO() {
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
		if (StringTool.isNullOrEmpty(projName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "项目名称不能为空");
		}
		projDesc = CommUtil.trim((String) body.getValue("PROJ_DESC"));
		projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));
		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
		if (StringTool.isNullOrEmpty(oweMonth)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "收费周期不能为空");
		}
		lastTranDate = CommUtil.trim((String) body.getValue("LAST_TRAN_DATE"));
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		if (StringTool.isNullOrEmpty(oweMonth)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费开始日期不能为空");
		}
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));
		if (StringTool.isNullOrEmpty(oweMonth)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费截止日期不能为空");
		}

	}

	public String getLastTranDate() {
		return lastTranDate;
	}

	public void setLastTranDate(String lastTranDate) {
		this.lastTranDate = lastTranDate;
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

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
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
}
