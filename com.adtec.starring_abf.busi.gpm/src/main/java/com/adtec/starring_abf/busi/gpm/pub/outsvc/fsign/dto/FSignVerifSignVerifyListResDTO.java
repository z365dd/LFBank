package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring_pubfunc.util.CommUtil;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型模型通讯平台<br>
 * 类 名 称: FSignVerifSignVerifyListResDTO<br>
 * 功能说明: FSignVerifSignVerifyListResDTO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年10月31日下午5:07:53<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2018年10月31日 梁举仁 创建<br>
 */

public class FSignVerifSignVerifyListResDTO {
	public static final String STAT_SUCCES = "S";
	public static final String STAT_FIAL = "S";
	private String stat;
	private String retCode;
	private String retMsg;
	private String othSignProtNo;
	private String othCustNo;
	private String acct;
	private String signProtTpNo;
	private List<FSignVerifSignVerifyLimitListResDTO> limitList;

	public FSignVerifSignVerifyListResDTO() {
		this.stat = "";
		this.retCode = CommUtil.SUCCESS_CODE;
		this.retMsg = "交易成功";
		this.othSignProtNo = "";
		this.othCustNo = "";
		this.acct = "";
		this.signProtTpNo = "";
		this.limitList = new ArrayList<FSignVerifSignVerifyLimitListResDTO>();
	}

	/**
	 * @return stat
	 */
	public String getStat() {
		return stat;
	}

	/**
	 * @param stat
	 *            要设置的 stat
	 */
	public void setStat(String stat) {
		this.stat = stat;
	}

	/**
	 * @return retCode
	 */
	public String getRetCode() {
		return retCode;
	}

	/**
	 * @param retCode
	 *            要设置的 retCode
	 */
	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}

	/**
	 * @return retMsg
	 */
	public String getRetMsg() {
		return retMsg;
	}

	/**
	 * @param retMsg
	 *            要设置的 retMsg
	 */
	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}

	/**
	 * @return othSignProtNo
	 */
	public String getOthSignProtNo() {
		return othSignProtNo;
	}

	/**
	 * @param othSignProtNo
	 *            要设置的 othSignProtNo
	 */
	public void setOthSignProtNo(String othSignProtNo) {
		this.othSignProtNo = othSignProtNo;
	}

	/**
	 * @return othCustNo
	 */
	public String getOthCustNo() {
		return othCustNo;
	}

	/**
	 * @param othCustNo
	 *            要设置的 othCustNo
	 */
	public void setOthCustNo(String othCustNo) {
		this.othCustNo = othCustNo;
	}

	/**
	 * @return acct
	 */
	public String getAcct() {
		return acct;
	}

	/**
	 * @param acct
	 *            要设置的 acct
	 */
	public void setAcct(String acct) {
		this.acct = acct;
	}

	/**
	 * @return limitList
	 */
	public List<FSignVerifSignVerifyLimitListResDTO> getLimitList() {
		return limitList;
	}

	/**
	 * @param limitList
	 *            要设置的 limitList
	 */
	public void setLimitList(List<FSignVerifSignVerifyLimitListResDTO> limitList) {
		this.limitList = limitList;
	}

	public String getSignProtTpNo() {
		return signProtTpNo;
	}

	public void setSignProtTpNo(String signProtTpNo) {
		this.signProtTpNo = signProtTpNo;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("FSignVerifSignVerifyListResDTO [stat=").append(stat).append(", retCode=").append(retCode)
				.append(", retMsg=").append(retMsg).append(", othSignProtNo=").append(othSignProtNo)
				.append(", othCustNo=").append(othCustNo).append(", acct=").append(acct).append(", signProtTpNo=")
				.append(signProtTpNo).append(", limitList=").append(limitList).append("]");
		return builder.toString();
	}

}
