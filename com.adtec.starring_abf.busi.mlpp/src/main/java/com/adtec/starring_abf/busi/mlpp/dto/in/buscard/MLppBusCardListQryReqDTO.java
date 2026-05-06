package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardListQryReqDTO {

	private String acct;// 账号
	private String appId;// 应用标识号
	private String tranTp;// 交易类型
	private String othSys;// 第三方系统
	private String stat;// 状态
	private String confmStat;// 确认状态
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private long pagNum;// 查询页码
	private long reqRecNum;// 每页数据条数

	public MLppBusCardListQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		acct = CommUtil.trim((String) body.getValue("ACCT"));
		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		if (StringTool.isNullOrEmpty(appId) && StringTool.isNullOrEmpty(acct)&& !"160".equals(SysHeadUtil.getChnlNo())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "卡号和应用id不能同时为空");
		}
		tranTp = CommUtil.trim((String) body.getValue("TRAN_TP"));
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));
		pagNum = (long) body.getValue("PAG_NUM");
		reqRecNum = (long) body.getValue("REQ_REC_NUM");
		stat = CommUtil.trim((String) body.getValue("STAT"));
		confmStat = CommUtil.trim((String) body.getValue("CONFM_STAT"));

	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getConfmStat() {
		return confmStat;
	}

	public void setConfmStat(String confmStat) {
		this.confmStat = confmStat;
	}

}
