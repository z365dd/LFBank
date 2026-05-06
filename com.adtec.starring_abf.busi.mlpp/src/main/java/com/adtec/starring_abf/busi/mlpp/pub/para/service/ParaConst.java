package com.adtec.starring_abf.busi.mlpp.pub.para.service;

import com.adtec.starring_pubfunc.util.RedisUtil;

public class ParaConst {
	public static final String PARA_RULE_RELAT = RedisUtil.REDIS_PARAMTYPE_RULE_RELAT;// 规则关系表
	public static final String PARA_BUSI = RedisUtil.REDIS_PARAMTYPE_BUSI;// 业务表
	public static final String PARA_CHNL = "ParaChnl";// 渠道表
	//是否使用过渡户
    public static final String INTRM_ACCT_FLG_YES = "Y";
    public static final String INTRM_ACCT_FLG_NO = "N";
}
