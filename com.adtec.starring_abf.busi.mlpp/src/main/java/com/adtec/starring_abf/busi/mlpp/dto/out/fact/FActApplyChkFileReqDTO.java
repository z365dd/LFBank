package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

/**
 * 核心对账申请、查询
 * 
 * @author sunlu8719
 *
 */
public class FActApplyChkFileReqDTO {

	private String optTp;// 操作标志0--申请 3--查询
	private String hostSeq;// 委托号
	private String chnlNo;// 交易渠道
	private String sysNo;// 系统标识号
	private String svcCode;// 交易代码
	private String busiKdNo;// 业务种类编号
	private String entrNo;// 单位编号
	private String curr;// 货币代号
	private String cashRemFlg;// 钞汇标志
	private String brch;// 营业机构
	private String chkTp;// 对账类型 1--根据前台日期计算2--根据后台日期计算 3--根据对账批号对账
	private String strDate;// 起始日期
	private String endDate;// 终止日期
	private String batNo;// 对账批号
	private String sumcode;// 摘要代码
	private String tranTp;// 联机批量标志 0--联机 1--批量. 联机实时返回结果。批量方式需要再次查询。
	private String rmrk;// 备注信息
	
	public String getOptTp() {
		return optTp;
	}
	public void setOptTp(String optTp) {
		this.optTp = optTp;
	}
	public String getHostSeq() {
		return hostSeq;
	}
	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}
	public String getChnlNo() {
		return chnlNo;
	}
	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}
	public String getSysNo() {
		return sysNo;
	}
	public void setSysNo(String sysNo) {
		this.sysNo = sysNo;
	}
	public String getSvcCode() {
		return svcCode;
	}
	public void setSvcCode(String svcCode) {
		this.svcCode = svcCode;
	}
	public String getBusiKdNo() {
		return busiKdNo;
	}
	public void setBusiKdNo(String busiKdNo) {
		this.busiKdNo = busiKdNo;
	}
	public String getEntrNo() {
		return entrNo;
	}
	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}
	public String getCurr() {
		return curr;
	}
	public void setCurr(String curr) {
		this.curr = curr;
	}
	public String getCashRemFlg() {
		return cashRemFlg;
	}
	public void setCashRemFlg(String cashRemFlg) {
		this.cashRemFlg = cashRemFlg;
	}
	public String getBrch() {
		return brch;
	}
	public void setBrch(String brch) {
		this.brch = brch;
	}
	public String getChkTp() {
		return chkTp;
	}
	public void setChkTp(String chkTp) {
		this.chkTp = chkTp;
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
	public String getBatNo() {
		return batNo;
	}
	public void setBatNo(String batNo) {
		this.batNo = batNo;
	}
	public String getSumcode() {
		return sumcode;
	}
	public void setSumcode(String sumcode) {
		this.sumcode = sumcode;
	}
	public String getTranTp() {
		return tranTp;
	}
	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}
	public String getRmrk() {
		return rmrk;
	}
	public void setRmrk(String rmrk) {
		this.rmrk = rmrk;
	}

}
