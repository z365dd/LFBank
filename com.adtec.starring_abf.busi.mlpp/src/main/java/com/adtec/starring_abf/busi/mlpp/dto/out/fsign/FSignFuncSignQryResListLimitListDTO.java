package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

public class FSignFuncSignQryResListLimitListDTO {

	private String chnlNo;// 渠道号
	private String limFlg;// 限额标志
	private long limNum;// 限额数量
	private double limAmt;// 限额金额

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getLimFlg() {
		return limFlg;
	}

	public void setLimFlg(String limFlg) {
		this.limFlg = limFlg;
	}

	public long getLimNum() {
		return limNum;
	}

	public void setLimNum(long limNum) {
		this.limNum = limNum;
	}

	public double getLimAmt() {
		return limAmt;
	}

	public void setLimAmt(double limAmt) {
		this.limAmt = limAmt;
	}

}
