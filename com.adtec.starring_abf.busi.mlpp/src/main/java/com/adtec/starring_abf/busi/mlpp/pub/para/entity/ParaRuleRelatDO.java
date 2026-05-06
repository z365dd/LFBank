package com.adtec.starring_abf.busi.mlpp.pub.para.entity;

import java.util.Map;

import com.adtec.starring_abf.busi.mlpp.pub.para.service.ParaUtil;

public class ParaRuleRelatDO {
	// 规则类型
	public static final String RULE_TP_SIGN = "401"; // 401-签约规则

	private Map<String, Object> map = null;

	public ParaRuleRelatDO(Map<String, Object> paraMap) {
		this.map = paraMap;
	}

	// 业务编号
	public String getBusiNo() {
		return ParaUtil.getString(map, "BUSI_NO");
	}

	// 服务代码
	public String getSvcCode() {
		return ParaUtil.getString(map, "SVC_CODE");
	}

	// 场景编号
	public String getSceneNo() {
		return ParaUtil.getString(map, "SCENE_NO");
	}

	// 规则类型
	public String getRuleTp() {
		return ParaUtil.getString(map, "RULE_TP");
	}

	// 规则ID
	public String getRuleId() {
		return ParaUtil.getString(map, "RULE_ID");
	}

	// 短备注
	public String getShortRmrk() {
		return ParaUtil.getString(map, "SHORT_RMRK");
	}

	// 中备注
	public String getMidRmrk() {
		return ParaUtil.getString(map, "MID_RMRK");
	}

	// 长备注
	public String getLongRmrk() {
		return ParaUtil.getString(map, "LONG_RMRK");
	}

	// DAC
	public String getDac() {
		return ParaUtil.getString(map, "DAC");
	}
}
