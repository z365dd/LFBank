package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppErrListQryReqDTO {

	private String busiNo;// 业务编号
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private String stat;// 状态
	private String busiNoList;//业务编号列表大字段

	public MLppErrListQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
//		if (StringTool.isNullOrEmpty(busiNo)) {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
//		}
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		if (StringTool.isNullOrEmpty(strDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "开始日期不能为空");
		}
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));
		if (StringTool.isNullOrEmpty(endDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "结束日期不能为空");
		}
		stat = CommUtil.trim((String) body.getValue("STAT"));
		if (StringTool.isNullOrEmpty(stat)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "差错状态不能为空");
		}
		busiNoList = CommUtil.trim((String) body.getValue("BUSI_NO_LIST"));

	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getBusiNoList() {
		return busiNoList;
	}

	public void setBusiNoList(String busiNoList) {
		this.busiNoList = busiNoList;
	}
}
