package com.adtec.starring_abf.busi.mlpp.dto.in.buscard;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRtnClearReqDTO {

	private String appId;// 应用标识号
	private double tranAmt;// 交易金额
	private String data1;// 8050的完整指令
	private String data2;// 8050指令执行的结果
	private String othSys;

	public MLppBusCardRtnClearReqDTO() {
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
		data1 = CommUtil.trim((String) body.getValue("DATA1"));
		if (StringTool.isNullOrEmpty(data1)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "8050的完整指令不能为空");
		}
		data2 = CommUtil.trim((String) body.getValue("DATA2"));
		if (StringTool.isNullOrEmpty(data2)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "8050指令执行的结果不能为空");
		}
		othSys = CommUtil.trim((String) body.getValue("OTH_SYS"));

	}

	public String getOthSys() {
		return othSys;
	}

	public void setOthSys(String othSys) {
		this.othSys = othSys;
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

}
