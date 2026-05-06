package com.adtec.starring_abf.busi.mlpp.pub.para.entity;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class ParaTechDO {

	// 批次号生成器
	public static String getMLppBatSeqCrtId() {
//		String strValue = PubUtil.getTechParaByKey("MLpp.Bat.SeqCrtId");
//		if (StringTool.isNullOrEmpty(strValue)) {
//			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.Bat.SeqCrtId" + "]未配置");
//		} else {
//			return strValue;
//		}
		// 先固定
		return "MLPP_BAT";
	}

	// 临时表索引
	public static String getTempTabIndex() {
		return PubUtil.getTechParaByKey("TempTabIndex");
	}

	// 临时表空间
	public static String getTempTabSpace() {
		return PubUtil.getTechParaByKey("TempTabSpace");
	}

	// 自动任务渠道号
	public static String getMLppAutoChnlNo() {
		String strValue = PubUtil.getTechParaByKey("MLpp.AutoChnlNo");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.AutoChnlNo" + "]未配置");
		} else {
			return strValue;
		}
	}
}
