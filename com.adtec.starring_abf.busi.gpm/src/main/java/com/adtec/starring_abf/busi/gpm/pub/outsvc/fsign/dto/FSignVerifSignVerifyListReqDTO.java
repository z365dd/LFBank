package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统名称: 金融交易云<br>
 * 模板名称: 流水号组件<br>
 * 类 名 称: FSignVerifSignVerifyListReqDTO<br>
 * 功能说明: FSignVerifSignVerifyListReqDTO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn<br>
 * 开发时间: 2018年10月31日 上午10:52:55<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明<br>
 * ===================================================<br>
 * 2018-10-31 梁举仁 创建<br>
 */

public class FSignVerifSignVerifyListReqDTO {
	private String signProtTpId;
	private String signProtNo;
	private String othCustNo;
	private String acct;
	private String othCustName;
	private String othEnrtNo;
	private String acctName;
	private String certTp;
	private String certNo;
	private String signCtrctNo;
	private List<FSignVerifSignVerifyDynListReqDTO> dynList;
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
	public String getAcct() {
		return acct;
	}
	public void setAcct(String acct) {
		this.acct = acct;
	}
	public String getOthCustName() {
		return othCustName;
	}
	public void setOthCustName(String othCustName) {
		this.othCustName = othCustName;
	}
	public String getOthEnrtNo() {
		return othEnrtNo;
	}
	public void setOthEnrtNo(String othEnrtNo) {
		this.othEnrtNo = othEnrtNo;
	}
	public String getAcctName() {
		return acctName;
	}
	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}
	public String getCertTp() {
		return certTp;
	}
	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}
	public String getCertNo() {
		return certNo;
	}
	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}
	public String getSignCtrctNo() {
		return signCtrctNo;
	}
	public void setSignCtrctNo(String signCtrctNo) {
		this.signCtrctNo = signCtrctNo;
	}
	public List<FSignVerifSignVerifyDynListReqDTO> getDynList() {
		return dynList;
	}
	public void setDynList(List<FSignVerifSignVerifyDynListReqDTO> dynList) {
		this.dynList = dynList;
	}

}
