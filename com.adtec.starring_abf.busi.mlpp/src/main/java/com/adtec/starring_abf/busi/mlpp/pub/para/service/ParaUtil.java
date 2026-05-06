package com.adtec.starring_abf.busi.mlpp.pub.para.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;

public class ParaUtil {

	public static String getString(Map<String, Object> map, String key) {
		String rtn = (String) map.get(key);
		return rtn;
	}

	public static int getInt(Map<String, Object> map, String key) {
		String strVal = map.get(key) + "";
		if (StringTool.isNullOrEmpty(strVal)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + key + "]未配置");
		}
		int rtn = Integer.parseInt(strVal);
		return rtn;
	}

	public static long getLong(Map<String, Object> map, String key) {
		String strVal = map.get(key) + "";
		if (StringTool.isNullOrEmpty(strVal)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + key + "]未配置");
		}
		long rtn = Long.parseLong(strVal);
		return rtn;
	}

	public static double getDouble(Map<String, Object> map, String key) {
		String strVal = map.get(key) + "";
		if (StringTool.isNullOrEmpty(strVal)) {
			throw new BaseException(CommUtil.ERROR_CHECK, "该参数[" + key + "]未配置");
		}
		double rtn = Double.parseDouble(strVal);
		return rtn;
	}

	public static List<String> getList(Map<String, Object> map, String key) {
		String value = (String) map.get(key);
		String[] array = value.split("\\|"); // split方法regex参数支持正则表达式，竖线有特殊含义，需要转义
		List<String> rtn = new ArrayList<String>();
		for (String str : array) {
			str = CommUtil.trim(str);
			rtn.add(str);
		}
		return rtn;
	}
}
