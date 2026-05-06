package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardNotConfmDealReqDTO {

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String confmStat;// 确认状态

	public MLppBusCardNotConfmDealReqDTO() {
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
		if (StringTool.isNullOrEmpty(platSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "平台流水不能为空");
		}
		confmStat = CommUtil.trim((String) body.getValue("CONFM_STAT"));
		if (StringTool.isNullOrEmpty(confmStat)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "确认状态不能为空");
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

	public String getConfmStat() {
		return confmStat;
	}

	public void setConfmStat(String confmStat) {
		this.confmStat = confmStat;
	}

}
