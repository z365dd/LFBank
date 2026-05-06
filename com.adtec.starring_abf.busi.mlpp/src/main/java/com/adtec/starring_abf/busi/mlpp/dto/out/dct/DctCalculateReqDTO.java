package com.adtec.starring_abf.busi.mlpp.dto.out.dct;

import java.util.ArrayList;
import java.util.List;

public class DctCalculateReqDTO {

	private String chnlNo;// 渠道号
	private String custNo;// 客户号
	private String card;// 银联卡
	private String busiNo;// 业务编号
	private double totAmt;// 总金额

	private List<DctCalculateReqDctListDTO> dctCalculateReqDctListDTOList = new ArrayList<DctCalculateReqDctListDTO>();// 优惠计算列表


	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCard() {
		return card;
	}

	public void setCard(String card) {
		this.card = card;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public List<DctCalculateReqDctListDTO> getDctCalculateReqDctListDTOList() {
		return dctCalculateReqDctListDTOList;
	}

	public void setDctCalculateReqDctListDTOList(List<DctCalculateReqDctListDTO> dctCalculateReqDctListDTOList) {
		this.dctCalculateReqDctListDTOList = dctCalculateReqDctListDTOList;
	}

}
