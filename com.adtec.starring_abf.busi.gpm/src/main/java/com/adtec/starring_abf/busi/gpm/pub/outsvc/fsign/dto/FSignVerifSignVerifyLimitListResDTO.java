package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto;

/**
 * 系统名称: 金融交易云<br>
 * 模板名称: 流水号组件<br>
 * 类 名 称: FSignVerifSignVerifyLimitListResDTO<br>
 * 功能说明: FSignVerifSignVerifyLimitListResDTO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn<br>
 * 开发时间: 2018年10月20日 下午2:21:18<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明<br>
 * ===================================================<br>
 * 2018-10-31 梁举仁 创建<br>
 */

public class FSignVerifSignVerifyLimitListResDTO {
	private String chnlNo;
	private String limFlg;
	private long limNum;
	private double limAmt;

	public FSignVerifSignVerifyLimitListResDTO() {
		this.chnlNo = "";
		this.limFlg = "";
		this.limNum = 0L;
		this.limAmt = 0.00;
	}

	/**
	 * @return chnlNo
	 */
	public String getChnlNo() {
		return chnlNo;
	}

	/**
	 * @param chnlNo
	 *            要设置的 chnlNo
	 */
	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	/**
	 * @return limFlg
	 */
	public String getLimFlg() {
		return limFlg;
	}

	/**
	 * @param limFlg
	 *            要设置的 limFlg
	 */
	public void setLimFlg(String limFlg) {
		this.limFlg = limFlg;
	}

	/**
	 * @return limNum
	 */
	public long getLimNum() {
		return limNum;
	}

	/**
	 * @param limNum
	 *            要设置的 limNum
	 */
	public void setLimNum(long limNum) {
		this.limNum = limNum;
	}

	/**
	 * @return limAmt
	 */
	public double getLimAmt() {
		return limAmt;
	}

	/**
	 * @param limAmt
	 *            要设置的 limAmt
	 */
	public void setLimAmt(double limAmt) {
		this.limAmt = limAmt;
	}

	/*
	 * （非 Javadoc）
	 * 
	 * @see java.lang.Object#toString()
	 */

	@Override
	public String toString() {
		return "FSignVerifSignVerifyLimitListResDTO [chnlNo=" + chnlNo + ", limFlg=" + limFlg + ", limNum=" + limNum
				+ ", limAmt=" + limAmt + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((chnlNo == null) ? 0 : chnlNo.hashCode());
		long temp;
		temp = Double.doubleToLongBits(limAmt);
		result = prime * result + (int) (temp ^ (temp >>> 32));
		result = prime * result + ((limFlg == null) ? 0 : limFlg.hashCode());
		result = prime * result + (int) (limNum ^ (limNum >>> 32));
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FSignVerifSignVerifyLimitListResDTO other = (FSignVerifSignVerifyLimitListResDTO) obj;
		if (chnlNo == null) {
			if (other.chnlNo != null)
				return false;
		} else if (!chnlNo.equals(other.chnlNo))
			return false;
		if (limFlg == null) {
			if (other.limFlg != null)
				return false;
		} else if (!limFlg.equals(other.limFlg))
			return false;
		return true;
	}

}
