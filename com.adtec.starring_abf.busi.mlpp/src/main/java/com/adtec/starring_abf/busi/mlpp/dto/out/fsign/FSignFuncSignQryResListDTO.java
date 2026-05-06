package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import java.util.ArrayList;
import java.util.List;

public class FSignFuncSignQryResListDTO {

	private long ser;// 序号
	private String signStat;// 签约状态
	private String signProtTpId;// 签约协议类型标识号
	private String signProtNo;// 签约协议号
	private String othCustNo;// 第三方客户号
	private String othEntrNo;// 第三方单位编号
	private String signCtrctNo;// 签约合同号
	private String protEfftDate;// 协议生效日期
	private String protEndDate;// 协议结束日期
	private String signDate;// 签约日期
	private String signTime;// 签约时间
	private String signBrch;// 签约机构
	private String signTlrNo;// 签约柜员号
	private String signModDate;// 签约修改日期
	private String modSignTime;// 修改签约时间
	private String signModBrch;// 签约修改机构
	private String signModTlrNo;// 签约修改柜员号
	private String canclSignDate;// 撤销签约日期
	private String canclSignTime;// 解约时间
	private String canclSignBrch;// 撤销签约机构
	private String canclSignTlrNo;// 取消签约柜员号
	private String errTp;// 差错类型

	private List<FSignFuncSignQryResListAcctNodeDTO> fSignFuncSignQryResListAcctNodeDTOList = new ArrayList<FSignFuncSignQryResListAcctNodeDTO>();// 本行账户节点
	private List<FSignFuncSignQryResListDynListDTO> fSignFuncSignQryResListDynListDTOList = new ArrayList<FSignFuncSignQryResListDynListDTO>();// 扩展字段列表
	private List<FSignFuncSignQryResListChnlListDTO> fSignFuncSignQryResListChnlListDTOList = new ArrayList<FSignFuncSignQryResListChnlListDTO>();// 开通渠道列表
	private List<FSignFuncSignQryResListLimitListDTO> fSignFuncSignQryResListLimitListDTOList = new ArrayList<FSignFuncSignQryResListLimitListDTO>();// 限额列表

	public long getSer() {
		return ser;
	}

	public void setSer(long ser) {
		this.ser = ser;
	}

	public String getSignStat() {
		return signStat;
	}

	public void setSignStat(String signStat) {
		this.signStat = signStat;
	}

	public String getSignProtTpId() {
		return signProtTpId;
	}

	public void setSignProtTpId(String signProtTpId) {
		this.signProtTpId = signProtTpId;
	}

	public String getSignProtNo() {
		return signProtNo;
	}

	public void setSignProtNo(String signProtNo) {
		this.signProtNo = signProtNo;
	}

	public String getOthCustNo() {
		return othCustNo;
	}

	public void setOthCustNo(String othCustNo) {
		this.othCustNo = othCustNo;
	}

	public String getOthEntrNo() {
		return othEntrNo;
	}

	public void setOthEntrNo(String othEntrNo) {
		this.othEntrNo = othEntrNo;
	}

	public String getSignCtrctNo() {
		return signCtrctNo;
	}

	public void setSignCtrctNo(String signCtrctNo) {
		this.signCtrctNo = signCtrctNo;
	}

	public String getProtEfftDate() {
		return protEfftDate;
	}

	public void setProtEfftDate(String protEfftDate) {
		this.protEfftDate = protEfftDate;
	}

	public String getProtEndDate() {
		return protEndDate;
	}

	public void setProtEndDate(String protEndDate) {
		this.protEndDate = protEndDate;
	}

	public String getSignDate() {
		return signDate;
	}

	public void setSignDate(String signDate) {
		this.signDate = signDate;
	}

	public String getSignTime() {
		return signTime;
	}

	public void setSignTime(String signTime) {
		this.signTime = signTime;
	}

	public String getSignBrch() {
		return signBrch;
	}

	public void setSignBrch(String signBrch) {
		this.signBrch = signBrch;
	}

	public String getSignTlrNo() {
		return signTlrNo;
	}

	public void setSignTlrNo(String signTlrNo) {
		this.signTlrNo = signTlrNo;
	}

	public String getSignModDate() {
		return signModDate;
	}

	public void setSignModDate(String signModDate) {
		this.signModDate = signModDate;
	}

	public String getModSignTime() {
		return modSignTime;
	}

	public void setModSignTime(String modSignTime) {
		this.modSignTime = modSignTime;
	}

	public String getSignModBrch() {
		return signModBrch;
	}

	public void setSignModBrch(String signModBrch) {
		this.signModBrch = signModBrch;
	}

	public String getSignModTlrNo() {
		return signModTlrNo;
	}

	public void setSignModTlrNo(String signModTlrNo) {
		this.signModTlrNo = signModTlrNo;
	}

	public String getCanclSignDate() {
		return canclSignDate;
	}

	public void setCanclSignDate(String canclSignDate) {
		this.canclSignDate = canclSignDate;
	}

	public String getCanclSignTime() {
		return canclSignTime;
	}

	public void setCanclSignTime(String canclSignTime) {
		this.canclSignTime = canclSignTime;
	}

	public String getCanclSignBrch() {
		return canclSignBrch;
	}

	public void setCanclSignBrch(String canclSignBrch) {
		this.canclSignBrch = canclSignBrch;
	}

	public String getCanclSignTlrNo() {
		return canclSignTlrNo;
	}

	public void setCanclSignTlrNo(String canclSignTlrNo) {
		this.canclSignTlrNo = canclSignTlrNo;
	}

	public String getErrTp() {
		return errTp;
	}

	public void setErrTp(String errTp) {
		this.errTp = errTp;
	}

	public List<FSignFuncSignQryResListAcctNodeDTO> getFSignFuncSignQryResListAcctNodeDTOList() {
		return fSignFuncSignQryResListAcctNodeDTOList;
	}

	public void setFSignFuncSignQryResListAcctNodeDTOList(
			List<FSignFuncSignQryResListAcctNodeDTO> fSignFuncSignQryResListAcctNodeDTOList) {
		this.fSignFuncSignQryResListAcctNodeDTOList = fSignFuncSignQryResListAcctNodeDTOList;
	}

	public List<FSignFuncSignQryResListDynListDTO> getFSignFuncSignQryResListDynListDTOList() {
		return fSignFuncSignQryResListDynListDTOList;
	}

	public void setFSignFuncSignQryResListDynListDTOList(
			List<FSignFuncSignQryResListDynListDTO> fSignFuncSignQryResListDynListDTOList) {
		this.fSignFuncSignQryResListDynListDTOList = fSignFuncSignQryResListDynListDTOList;
	}

	public List<FSignFuncSignQryResListChnlListDTO> getFSignFuncSignQryResListChnlListDTOList() {
		return fSignFuncSignQryResListChnlListDTOList;
	}

	public void setFSignFuncSignQryResListChnlListDTOList(
			List<FSignFuncSignQryResListChnlListDTO> fSignFuncSignQryResListChnlListDTOList) {
		this.fSignFuncSignQryResListChnlListDTOList = fSignFuncSignQryResListChnlListDTOList;
	}

	public List<FSignFuncSignQryResListLimitListDTO> getFSignFuncSignQryResListLimitListDTOList() {
		return fSignFuncSignQryResListLimitListDTOList;
	}

	public void setFSignFuncSignQryResListLimitListDTOList(
			List<FSignFuncSignQryResListLimitListDTO> fSignFuncSignQryResListLimitListDTOList) {
		this.fSignFuncSignQryResListLimitListDTOList = fSignFuncSignQryResListLimitListDTOList;
	}

}
