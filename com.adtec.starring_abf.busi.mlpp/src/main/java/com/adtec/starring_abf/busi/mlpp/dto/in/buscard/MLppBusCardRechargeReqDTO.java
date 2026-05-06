package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRechargeReqDTO {

	private String appId;// 应用标识号
	private double tranAmt;// 交易金额
	private String data1;// 8050的完整指令
	private String data2;// 8050指令执行的结果
	private String acct;// 账号
	private String pwd;// 密码
	private String othSys;// 第三方系统

	public MLppBusCardRechargeReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		appId = CommUtil.trim((String) body.getValue("APP_ID"));
		if (StringTool.isNullOrEmpty(appId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "应用标识号不能为空");
		}
		if (body.getValue("TRAN_AMT") != null) {
			tranAmt = (double) body.getValue("TRAN_AMT");
		}
		if (LppsUtils.compareZeroAmt(tranAmt) <= 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "圈存金额不合法");
		}
		data1 = CommUtil.trim((String) body.getValue("DATA1"));
		if (StringTool.isNullOrEmpty(data1)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "8050的完整指令不能为空");
		}
		data2 = CommUtil.trim((String) body.getValue("DATA2"));
		if (StringTool.isNullOrEmpty(data2)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "8050指令执行的结果不能为空");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
		}
		pwd = CommUtil.trim((String) body.getValue("PWD"));
		if (StringTool.isNullOrEmpty(pwd)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "密码不能为空");
		}
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));
		if (StringTool.isNullOrEmpty(othSys)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
		}

	}

	public String getAppId() {
		return appId;
	}

	public void setAppId(String appId) {
		this.appId = appId;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getData1() {
		return data1;
	}

	public void setData1(String data1) {
		this.data1 = data1;
	}

	public String getData2() {
		return data2;
	}

	public void setData2(String data2) {
		this.data2 = data2;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
	}

}
