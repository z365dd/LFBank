package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/* 
 * 系统名称: 金融交易云
 * 类名称  : DctChkBookDO
 * 功能说明: 营销对账明细表
 */
public class DctChkDtlDO {

	private static final String TABLE_NAME = "T_MLPP_DCT_CHK_BOOK";
	public static final String STAT_SUCC = "1";
	public static final String STAT_FAIL = "2";
	public static final String STAT_DOING = "0";
	public static final String CHK_STAT_NOT_EFFECT = "99"; // 无效对账状态

	private String chkDate;// 对账日期
	private String chkStat;// 对账状态
	private String chnlNo;// 渠道号
	private String userNo;// 用户号
	private String ordNo;// 订单号
	private double tranAmt;// 交易金额
	private String tranTp;// 交易类型
	private String stat;// 状态
	private String userName;// 用户名称
	private String tranDate;// 交易日期
	private String tranTime;// 交易时间
	private String dctId;// 优惠编号
	private String dctRelId;// 优惠关联信息编号
	private String dctName;// 优惠名称
	private String dctTp;// 优惠类型
	private String dctSubTp;// 优惠子类型
	private double dctNum;// 优惠数量
	private double dctAmt;// 优惠金额
	private double dctQta;// 优惠额度
	private String dctPrizId;// 奖励id
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String busiNo;
	private String dctBankPart;// 本行占本分比
	private String dctMertPart;// 商户占半分比
	private String dctShareTp;// 分摊方式
	private double dctBankAmt;// 本行承担金额
	private double dctMertAmt;// 商户补贴金额

	/*
	 * 初始化
	 */
	public DctChkDtlDO() {
		chkStat = "";
		chkDate = "";
		chnlNo = "";
		userNo = "";
		ordNo = "";
		tranAmt = 0.00;
		tranTp = "";
		stat = "";
		userName = "";
		tranDate = "";
		tranTime = "";
		dctId = "";
		dctRelId = "";
		dctName = "";
		dctTp = "";
		dctSubTp = "";
		dctNum = 0.00;
		dctAmt = 0.00;
		dctQta = 0.00;
		dctPrizId = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		busiNo = "";
		dctBankAmt = 0.00;
		dctMertAmt = 0.00;
		dctBankPart = "";
		dctMertPart = "";
		dctShareTp = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public DctChkDtlDO(int idx) {
		chkDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_DATE");
		chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		userNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].USER_NO");
		ordNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORD_NO");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT")) {
			tranAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT");
		}
		tranTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_TP");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		userName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].USER_NAME");
		tranDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_DATE");
		tranTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_TIME");
		dctId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_ID");
		dctRelId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_REL_ID");
		dctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_NAME");
		dctTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_TP");
		dctSubTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_SUB_TP");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_NUM")) {
			dctNum = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_NUM");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_QTA")) {
			dctQta = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_QTA");
		}
		dctPrizId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_PRIZ_ID");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		dctBankPart = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_BANK_PART");
		dctMertPart = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_MERT_PART");
		dctShareTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DCT_SHARE_TP");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT")) {
			dctBankAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT")) {
			dctMertAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT");
		}

	}

	/*
	 * 从map构造实例
	 */
	public DctChkDtlDO(Map<String, Object> map) {
		chkDate = (String) map.get("CHK_DATE");
		chkStat = (String) map.get("CHK_STAT");
		chnlNo = (String) map.get("CHNL_NO");
		userNo = (String) map.get("USER_NO");
		ordNo = (String) map.get("ORD_NO");
		if (map.get("TRAN_AMT") != null) {
			tranAmt = Double.parseDouble(map.get("TRAN_AMT").toString());
		}
		tranTp = (String) map.get("TRAN_TP");
		stat = (String) map.get("STAT");
		userName = (String) map.get("USER_NAME");
		tranDate = (String) map.get("TRAN_DATE");
		tranTime = (String) map.get("TRAN_TIME");
		dctId = (String) map.get("DCT_ID");
		dctRelId = (String) map.get("DCT_REL_ID");
		dctName = (String) map.get("DCT_NAME");
		dctTp = (String) map.get("DCT_TP");
		dctSubTp = (String) map.get("DCT_SUB_TP");
		if (map.get("DCT_NUM") != null) {
			dctNum = Double.parseDouble(map.get("DCT_NUM").toString());
		}
		if (map.get("DCT_AMT") != null) {
			dctAmt = Double.parseDouble(map.get("DCT_AMT").toString());
		}
		if (map.get("DCT_QTA") != null) {
			dctQta = Double.parseDouble(map.get("DCT_QTA").toString());
		}
		dctPrizId = (String) map.get("DCT_PRIZ_ID");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
		busiNo = (String) map.get("BUSI_NO");
		if (map.get("DCT_BANK_AMT") != null) {
			dctBankAmt = Double.parseDouble(map.get("DCT_BANK_AMT").toString());
		}
		if (map.get("DCT_MERT_AMT") != null) {
			dctMertAmt = Double.parseDouble(map.get("DCT_MERT_AMT").toString());
		}
		dctShareTp = (String) map.get("DCT_SHARE_TP");
		dctBankPart = (String) map.get("DCT_BANK_PART");
		dctMertPart = (String) map.get("DCT_MERT_PART");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_DATE", CommUtil.trim(chkDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].USER_NO", CommUtil.trim(userNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ORD_NO", CommUtil.trim(ordNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_TP", CommUtil.trim(tranTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].USER_NAME", CommUtil.trim(userName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_DATE", CommUtil.trim(tranDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_TIME", CommUtil.trim(tranTime));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_ID", CommUtil.trim(dctId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_REL_ID", CommUtil.trim(dctRelId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_NAME", CommUtil.trim(dctName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_TP", CommUtil.trim(dctTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_SUB_TP", CommUtil.trim(dctSubTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_NUM", dctNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_QTA", dctQta);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_PRIZ_ID", CommUtil.trim(dctPrizId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_PART", CommUtil.trim(dctBankPart));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_PART", CommUtil.trim(dctMertPart));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_SHARE_TP", CommUtil.trim(dctShareTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_BANK_AMT", dctBankAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_MERT_AMT", dctMertAmt);
	}

	public String getDctBankPart() {
		return dctBankPart;
	}

	public void setDctBankPart(String dctBankPart) {
		this.dctBankPart = dctBankPart;
	}

	public String getDctMertPart() {
		return dctMertPart;
	}

	public void setDctMertPart(String dctMertPart) {
		this.dctMertPart = dctMertPart;
	}

	public String getDctShareTp() {
		return dctShareTp;
	}

	public void setDctShareTp(String dctShareTp) {
		this.dctShareTp = dctShareTp;
	}

	public double getDctBankAmt() {
		return dctBankAmt;
	}

	public void setDctBankAmt(double dctBankAmt) {
		this.dctBankAmt = dctBankAmt;
	}

	public double getDctMertAmt() {
		return dctMertAmt;
	}

	public void setDctMertAmt(double dctMertAmt) {
		this.dctMertAmt = dctMertAmt;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getChkStat() {
		return chkStat;
	}

	public void setChkStat(String chkStat) {
		this.chkStat = chkStat;
	}

	public String getChkDate() {
		return chkDate;
	}

	public void setChkDate(String chkDate) {
		this.chkDate = chkDate;
	}

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getUserNo() {
		return userNo;
	}

	public void setUserNo(String userNo) {
		this.userNo = userNo;
	}

	public String getOrdNo() {
		return ordNo;
	}

	public void setOrdNo(String ordNo) {
		this.ordNo = ordNo;
	}

	public double getTranAmt() {
		return tranAmt;
	}

	public void setTranAmt(double tranAmt) {
		this.tranAmt = tranAmt;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getTranDate() {
		return tranDate;
	}

	public void setTranDate(String tranDate) {
		this.tranDate = tranDate;
	}

	public String getTranTime() {
		return tranTime;
	}

	public void setTranTime(String tranTime) {
		this.tranTime = tranTime;
	}

	public String getDctId() {
		return dctId;
	}

	public void setDctId(String dctId) {
		this.dctId = dctId;
	}

	public String getDctRelId() {
		return dctRelId;
	}

	public void setDctRelId(String dctRelId) {
		this.dctRelId = dctRelId;
	}

	public String getDctName() {
		return dctName;
	}

	public void setDctName(String dctName) {
		this.dctName = dctName;
	}

	public String getDctTp() {
		return dctTp;
	}

	public void setDctTp(String dctTp) {
		this.dctTp = dctTp;
	}

	public String getDctSubTp() {
		return dctSubTp;
	}

	public void setDctSubTp(String dctSubTp) {
		this.dctSubTp = dctSubTp;
	}

	public double getDctNum() {
		return dctNum;
	}

	public void setDctNum(double dctNum) {
		this.dctNum = dctNum;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public double getDctQta() {
		return dctQta;
	}

	public void setDctQta(double dctQta) {
		this.dctQta = dctQta;
	}

	public String getDctPrizId() {
		return dctPrizId;
	}

	public void setDctPrizId(String dctPrizId) {
		this.dctPrizId = dctPrizId;
	}

	public String getShortRmrk() {
		return shortRmrk;
	}

	public void setShortRmrk(String shortRmrk) {
		this.shortRmrk = shortRmrk;
	}

	public String getMidRmrk() {
		return midRmrk;
	}

	public void setMidRmrk(String midRmrk) {
		this.midRmrk = midRmrk;
	}

	public String getLongRmrk() {
		return longRmrk;
	}

	public void setLongRmrk(String longRmrk) {
		this.longRmrk = longRmrk;
	}

	public String getDac() {
		return dac;
	}

	public void setDac(String dac) {
		this.dac = dac;
	}

	@Override
	public String toString() {
		return "DctChkDtlDO [chkDate=" + chkDate + ", chkStat=" + chkStat + ", chnlNo=" + chnlNo + ", userNo=" + userNo
				+ ", ordNo=" + ordNo + ", tranAmt=" + tranAmt + ", tranTp=" + tranTp + ", stat=" + stat + ", userName="
				+ userName + ", tranDate=" + tranDate + ", tranTime=" + tranTime + ", dctId=" + dctId + ", dctRelId="
				+ dctRelId + ", dctName=" + dctName + ", dctTp=" + dctTp + ", dctSubTp=" + dctSubTp + ", dctNum="
				+ dctNum + ", dctAmt=" + dctAmt + ", dctQta=" + dctQta + ", dctPrizId=" + dctPrizId + ", shortRmrk="
				+ shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}

}
