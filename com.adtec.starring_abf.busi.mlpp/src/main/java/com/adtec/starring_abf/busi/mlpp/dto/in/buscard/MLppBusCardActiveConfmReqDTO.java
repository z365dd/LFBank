package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardActiveConfmReqDTO {

	private String appId;// 应用标识号
	private String acct;// 账号
	private String othSys;// 第三方系统
	private String succFlg;// 成功标识
	private String origReqDate;// 原请求日期
	private String origReqSeq;// 原请求流水

	public MLppBusCardActiveConfmReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		if (StringTool.isNullOrEmpty(appId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "应用标识号不能为空");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
		}
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}
		succFlg = CommUtil.trim((String) body.getValue("SUCC_FLG"));
		if (StringTool.isNullOrEmpty(succFlg)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "成功标识不能为空");
		}
		if(!succFlg.equals(BusCardJrnlDO.FLG_SUCC) && !succFlg.equals(BusCardJrnlDO.FLG_FAIL)){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "未知的成功标识");
		}
		origReqDate = CommUtil.trim((String) body.getValue("ORIG_REQ_DATE"));
		if (StringTool.isNullOrEmpty(origReqDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空");
		}
		origReqSeq = CommUtil.trim((String) body.getValue("ORIG_REQ_SEQ"));
		if (StringTool.isNullOrEmpty(origReqSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水不能为空");
		}

	}

	public String getOrigReqDate() {
		return origReqDate;
	}

	public void setOrigReqDate(String origReqDate) {
		this.origReqDate = origReqDate;
	}

	public String getOrigReqSeq() {
		return origReqSeq;
	}

	public void setOrigReqSeq(String origReqSeq) {
		this.origReqSeq = origReqSeq;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
	}

	public String getSuccFlg() {
		return succFlg;
	}

	public void setSuccFlg(String succFlg) {
		this.succFlg = succFlg;
	}

}
