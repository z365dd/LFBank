package com.adtec.starring_abf.busi.gpm.pub.para.entity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class ParaBusiUtil {

	public static boolean getBoolean(String key) {
		String value=PubUtil.getBusiParaByKey(key);
		if (StringTool.isNullOrEmpty(value))
			throw new BaseException("80001035", "[产品参数"+key+"未配置]");
		boolean rtn = value.equals("Y"); // 01-是
		return rtn;
	}

	public static String getString(String key) {
		String rtn = PubUtil.getBusiParaByKey(key);
		return  rtn;
	}

	public static int getInt(String key) {
		String value = PubUtil.getBusiParaByKey(key);
		if (StringTool.isNullOrEmpty(value))
			throw new BaseException("80001035", "[产品参数未配置]");
		int rtn = Integer.valueOf(value);
		return rtn;
	}

	public static double getDouble(String key) {
		String value = PubUtil.getBusiParaByKey(key);
		if (StringTool.isNullOrEmpty(value))
			throw new BaseException("80001035", "[产品参数未配置]");
		double rtn = Double.valueOf(value);
		return rtn;
	}

	public static Set<String> getSet(String key) {
		String value = PubUtil.getBusiParaByKey(key);
		Set<String> rtn = new HashSet<String>();
		if (StringTool.isNullOrEmpty(value))
			return rtn;
		String[] array = value.split("\\|"); // split方法regex参数支持正则表达式，竖线有特殊含义，需要转义

		for (String str : array) {
			str = CommUtil.trim(str);
			if (!str.isEmpty()) {
				rtn.add(str);
			}
		}
		return rtn;
	}

	public static List<String> getList(String key) {
		String value = PubUtil.getBusiParaByKey(key);
		List<String> rtn = new ArrayList<String>();
		if (StringTool.isNullOrEmpty(value))
			return rtn;
		String[] array = value.split("\\|"); // split方法regex参数支持正则表达式，竖线有特殊含义，需要转义

		for (String str : array) {
			str = CommUtil.trim(str);
			rtn.add(str);
		}
		return rtn;
	}
}
