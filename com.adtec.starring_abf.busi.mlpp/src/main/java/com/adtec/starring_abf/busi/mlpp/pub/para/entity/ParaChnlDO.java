package com.adtec.starring_abf.busi.mlpp.pub.para.entity;

import java.util.Map;

import com.adtec.starring_abf.busi.mlpp.pub.para.service.ParaUtil;

public class ParaChnlDO {
	private Map<String, Object> map = null;

	public ParaChnlDO(Map<String, Object> paraMap) {
		this.map = paraMap;
	}

	// 机构号
	public String getBrch() {
		return ParaUtil.getString(map, "BRCH");
	}

	// 柜员号
	public String getTlrNo() {
		return ParaUtil.getString(map, "TLR_NO");
	}
}
