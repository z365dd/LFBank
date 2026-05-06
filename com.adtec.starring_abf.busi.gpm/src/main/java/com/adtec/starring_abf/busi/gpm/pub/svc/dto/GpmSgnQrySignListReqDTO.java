package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmSgnQrySignListReqDTO {

	// 是否返回文件标志
	public final static String RESP_FILE_FLG_Y = "0"; // 0-文件
	public final static String RESP_FILE_FLG_N = "1"; // 1-报文
	
	// 上传文件方式
	public final static String FILE_SVR_TP_1 = "1"; // 1-上传
	public final static String FILE_SVR_TP_2 = "2"; // 2-上传+推送
	public final static String FILE_SVR_TP_3 = "3"; // 3-上传+推送+转换

	private String payNo; // 缴费号
	private String acct; // 帐号
	private String signStat; // 签约状态
	private String respFileFlg; // 是否返回文件标志
	private String fileSvrTp; // 上传文件方式

	public GpmSgnQrySignListReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		payNo = CommUtil.trim((String) req.getValue("PAY_NO"));
		acct = CommUtil.trim((String) req.getValue("ACCT"));
		signStat = CommUtil.trim((String) req.getValue("SIGN_STAT"));
		respFileFlg = CommUtil.trim((String) req.getValue("RESP_FILE_FLG"));
		fileSvrTp = CommUtil.trim((String) req.getValue("FILE_SVR_TP"));
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public String getRespFileFlg() {
		return respFileFlg;
	}

	public void setRespFileFlg(String respFileFlg) {
		this.respFileFlg = respFileFlg;
	}

	public String getFileSvrTp() {
		return fileSvrTp;
	}

	public void setFileSvrTp(String fileSvrTp) {
		this.fileSvrTp = fileSvrTp;
	}

	@Override
	public String toString() {
		return "GpmSgnQrySignListReqDTO_1_00_001 [payNo=" + payNo + ", acct=" + acct + ", signStat=" + signStat
				+ ", respFileFlg=" + respFileFlg + ", fileSvrTp=" + fileSvrTp + "]";
	}

}
