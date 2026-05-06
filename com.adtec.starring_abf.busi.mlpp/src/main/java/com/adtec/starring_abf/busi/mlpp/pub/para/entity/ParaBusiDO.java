package com.adtec.starring_abf.busi.mlpp.pub.para.entity;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class ParaBusiDO {
	
	// 业务种类编码
	public static String getMLppPayOnlinePayBusiKdNo() {
		String strValue = PubUtil.getBusiParaByKey("BusiKdNo");
		TrcLog.info(PubUtil.getLogFile(),"获取" + PubUtil.getLocalMap().toString());
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "业务种类编码[" + "BusiKdNo" + "]未配置");
		} else {
			return strValue;
		}
	}
	// 现金项目代码
	public static String getMLppPayOnlinePayCashCode() {
		String strValue = PubUtil.getBusiParaByKey("CashCode");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "现金项目编码[" + "BusiKdNo" + "]未配置");
		} else {
			return strValue;
		}
	}
	// 摘要码
	public static String getMLppPayOnlinePaySumCode() {
		String strValue = PubUtil.getBusiParaByKey("SumCode");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "SumCode" + "]未配置");
		} else {
			return strValue;
		}
	}

	// 摘要描述
	public static String getMLppPayOnlinePaySumDesc() {
		String strValue = PubUtil.getBusiParaByKey("SumDesc");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.MLppPayOnlinePay.SumDesc" + "]未配置");
		} else {
			return strValue;
		}
	}
	
	/**
	 * 缴费号是否已缴费
	 * @return
	 */
	public static boolean isChkPayNoHavePay() {
		String strValue = PubUtil.getBusiParaByKey("ChkPayNoHavePay");
		CLog.info(PubUtil.getLogFile(), "是否校验缴费号已缴费[%s]", ()->strValue);
		if ("Y".equals(strValue) ) {
			return true;
		} else {
			return false;
		}
	}
	
	/**
	 * 缴费业务支持缴费类型
	 */
	public static List<String> getPayType() {
		String strValue = PubUtil.getBusiParaByKey("PayType");
		List<String> rtn = new ArrayList<String>();
		if (StringTool.isNullOrEmpty(strValue))
			return rtn;
		String[] array = strValue.split("\\|"); // split方法regex参数支持正则表达式，竖线有特殊含义，需要转义

		for (String str : array) {
			str = CommUtil.trim(str);
			rtn.add(str);
		}
		return rtn;
	}
	
	/**
	 * 是否校验付款人客户信息
	 */
	public static boolean isChkPayerInfo() {
		String strValue = PubUtil.getBusiParaByKey("ChkPayerInfo");
		if ("Y".equals(strValue)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"校验付款人信息");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不校验付款人信息");
			return false;
		}
	}
	
	/**
	 * 是否校验缴费客户名称
	 *
	 * @return
	 */
	public static boolean isChkAcctName() {
		String strValue = PubUtil.getBusiParaByKey("ChkAcctName");
		if ("Y".equals(strValue)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"校验付款人户名");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不校验付款人户名");
			return false;
		}
	}
	
	/**
	 * 允许缴费的账户类型 01-对私 02-对公
	 * 
	 * @return
	 */
	public static Set<String> getAcctType() {
		return getSet("ChkAcctType");
	}
	
	/**
	 * 允许缴费的账户状态
	 * 
	 * @return
	 */
	public static Set<String> getAcctStat() {
		return getSet("ChkAcctStat");
	}
	
	/**
	 * 支持缴费方式
	 * 
	 * @return
	 */
	public static Set<String> getPayMode() {
		return getSet("PayMode");
	}
	
	/**
	 * 是否允许跨行内渠道冲正
	 */
	public static boolean isOthChlRevs() {
		String strValue = PubUtil.getBusiParaByKey("OthChlRevs");
		if ("Y".equals(strValue))
			return true;
		else
			return false;
	}
	
	/**
	 * 是否支持隔日缴费冲正
	 */
	public static boolean isNextDayRevs() {
		String isRevsStat = PubUtil.getBusiParaByKey("NextDayRevs");
		if ("Y".equals(isRevsStat)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"支持隔日冲正");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不支持隔日冲正");
			return false;
		}
	}
	
	/**
	 * 缴费冲正检查要素
	 */
	public static Set<String> getChkRevs() {
		return getSet("ChkRevs");
	}
	
	private static Set<String> getSet(String key) {
		String value = PubUtil.getBusiParaByKey(key);
		if (StringTool.isNullOrEmpty(value))
			throw new BaseException(CommUtil.ERROR_CHECK, "[产品参数"+key+"未配置]");
		String[] array = value.split("\\|"); // split方法regex参数支持正则表达式，竖线有特殊含义，需要转义
		Set<String> rtn = new HashSet<String>();
		for (String str : array) {
			str = CommUtil.trim(str);
			if (!str.isEmpty()) {
				rtn.add(str);
			}
		}
		return rtn;
	}
	
	// 批量代收摘要码
	public static String getMLppBatAutoPayeeSumCode() {
		String strValue = PubUtil.getBusiParaByKey("MLpp.MHurBatAutoPayee.SumCode");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.MHurBatAutoPayee.SumCode" + "]未配置");
		} else {
			return strValue;
		}
	}

	// 批量代收摘要描述
	public static String getMLppBatAutoPayeeSumDesc() {
		String strValue = PubUtil.getBusiParaByKey("MLpp.MLppBatAutoPayee.SumDesc");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.MLppBatAutoPayee.SumDesc" + "]未配置");
		} else {
			return strValue;
		}
	}

	// 批量代收过账摘要码
	public static String getMLppBatAutoPayeePostingSumCode() {
		String strValue = PubUtil.getBusiParaByKey("MLpp.MLppBatAutoPayee.PostingSumCode");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.MLppBatAutoPayee.PostingSumCode" + "]未配置");
		} else {
			return strValue;
		}
	}

	// 批量代收过账摘要描述
	public static String getMLppBatAutoPayeePostingSumDesc() {
		String strValue = PubUtil.getBusiParaByKey("MLpp.MLppBatAutoPayee.PostingSumDesc");
		if (StringTool.isNullOrEmpty(strValue)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + "MLpp.MLppBatAutoPayee.PostingSumDesc" + "]未配置");
		} else {
			return strValue;
		}
	}


}
