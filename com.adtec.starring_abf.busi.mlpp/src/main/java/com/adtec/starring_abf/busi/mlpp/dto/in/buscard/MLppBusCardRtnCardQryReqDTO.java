package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRtnCardQryReqDTO {

	private String appId;// 应用标识号
	private String acct;// 账号
	private String certNo;// 证件号码
	private String othSys;// 第三方系统
	private String stat;// 状态
	private long pagNum;// 查询页码
	private long reqRecNum;// 每页数据条数

	public MLppBusCardRtnCardQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		certNo = CommUtil.trim((String) body.getValue("CERT_NO"));
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}
		stat = CommUtil.trim((String) body.getValue("STAT"));
		if(!(StringTool.isNullOrEmpty(stat) || "0".equals(stat) || "1".equals(stat))){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "不合法的状态");
		}
		if (StringTool.isNullOrEmpty(appId) && StringTool.isNullOrEmpty(acct) && StringTool.isNullOrEmpty(certNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "卡号、证件号、应用id三者不能同时为空");
		}
		if (null == body.getValue("PAG_NUM")) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "查询页码不能为空");
		}
		pagNum = Long.parseLong((String) body.getValue("PAG_NUM"));
		if (null == body.getValue("REQ_REC_NUM")) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求记录数量不能为空");
		}
		reqRecNum = (long) body.getValue("REQ_REC_NUM");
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

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public long getPagNum() {
		return pagNum;
	}

	public void setPagNum(long pagNum) {
		this.pagNum = pagNum;
	}

	public long getReqRecNum() {
		return reqRecNum;
	}

	public void setReqRecNum(long reqRecNum) {
		this.reqRecNum = reqRecNum;
	}
}
