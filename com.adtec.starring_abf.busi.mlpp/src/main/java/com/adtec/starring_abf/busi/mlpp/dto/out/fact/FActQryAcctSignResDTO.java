package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

import java.util.List;

public class FActQryAcctSignResDTO {

	private String custNo;//
	private String entrName;// 单位名称
	private String hostDate;

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	private List<FActQryAcctSignResListDTO> lists;

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getEntrName() {
		return entrName;
	}

	public void setEntrName(String entrName) {
		this.entrName = entrName;
	}

	public List<FActQryAcctSignResListDTO> getLists() {
		return lists;
	}

	public void setLists(List<FActQryAcctSignResListDTO> lists) {
		this.lists = lists;
	}

}
