package com.adtec.starring_abf.busi.gpm.web;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemDO;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import sun.misc.BASE64Decoder;
import sun.misc.BASE64Encoder;

public class test {

	public static void main(String[] args) {
//		String msgClob = "eyJMSVNUIjpbeyJBTVQiOjEwLCJQUk9fTk8iOiIwMDAxIiwiTkFNRTEiOiLlt6XmnKzotLkifSx7IkFNVCI6MjAsIlBST19OTyI6IjAwMDIiLCJOQU1FMSI6IuS6uuW3pei0uSJ9LHsiQU1UIjowfV19";
		String msgClob = "eyJMSVNUIjpbeyJQUk9fTk8iOiIwMDAxIn0seyJQUk9fTk8iOiIwMDAyIn1dLCJSVUxFX05PIjoiMTAwMSJ9";
		Map<String, Object> jsonInMap = (Map<String, Object>) jsonToStringPubDeal(msgClob, "1");
		System.out.println(jsonInMap.toString());
		System.out.println('\n');
		String ruleNo = (String) jsonInMap.get("RULE_NO");
		System.out.println(ruleNo+'\n');
		List<Map<?, ?>> listJson = new ArrayList<Map<?, ?>>();
		listJson = (List<Map<?, ?>>) jsonInMap.get("LIST");
		System.out.println(listJson.toString());
		for (int k=0; k< listJson.size(); k++) {
			String proNo = (String) listJson.get(k).get("PRO_NO");
			System.out.println(proNo+'\n');
		}
		
		List<Map<?, ?>> listJson1 = new ArrayList<Map<?, ?>>();		
		Map<String,String> tmpMap1 = new HashMap<>();
		tmpMap1.put("PRO_NO", "0001");
		listJson1.add(tmpMap1);
		tmpMap1 = new HashMap<>();
		tmpMap1.put("PRO_NO", "0002");
		listJson1.add(tmpMap1);
		Map<String, Object> mapRoot = new HashMap<String, Object>();
		mapRoot.put("LIST", listJson1);
		mapRoot.put("RULE_NO", "1001");
		ObjectMapper mapper = new ObjectMapper();
		String LISTJSON ="";
		try {
			LISTJSON = mapper.writeValueAsString(mapRoot);
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String base64 = encodeBase64(LISTJSON.getBytes());
		System.out.println(base64+'\n');

	}
	
	/**
	 * 解析CLOB中的base64
	 * 
	 * @param str
	 *            str:带转换内容
	 * @param flag
	 *            0:转化成LIST; 1:转换成PUB
	 */
	private static Object jsonToStringPubDeal(String str, String flag) {
		byte[] base64 = decodeBase64(str); // 将Base64转为二进制
		String strBase64 = new String(base64);
		Object data = "";

		if ("0".equals(flag)) {

			ObjectMapper mapper = new ObjectMapper();
			JsonNode node = null;
			try {
				node = mapper.readTree(strBase64);
				JsonNode contents = node.get("LIST");
				data = contents;
				// 遍历 LIST 下的信息需要自己业务进行遍历

			} catch (JsonProcessingException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		} else if ("1".equals(flag)) {
			// 去除PUB部分
//			strBase64 = strBase64.substring(8, strBase64.length());
//			strBase64 = strBase64.substring(0, strBase64.length() - 2);
			ObjectMapper mapper = new ObjectMapper();
			Map<String, Object> jsonMap = null;
			if (!StringTool.isNullOrEmpty(strBase64)) {
				try {
					jsonMap = mapper.readValue((String) strBase64, new TypeReference<Map<String, Object>>() {
					});
				} catch (JsonParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (JsonMappingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			data = jsonMap;
		} 
		return data;
	}
	
	/**
	 * Base64解码。
	 *
	 * @param str
	 *            Base64编码字符串
	 * @return 解码后的内容
	 */
	private static byte[] decodeBase64(String str) {
		byte[] bt = null;
		try {
			BASE64Decoder decoder = new sun.misc.BASE64Decoder();
			bt = decoder.decodeBuffer(str);
		} catch (Exception ex) {
			
		}
		return bt;
	}
	
	/**
	 * Base64编码。
	 *
	 * @param bstr
	 *            二进制数组
	 * @return 编码后的字符串
	 */
	private static String encodeBase64(byte[] bstr) {
		return new BASE64Encoder().encode(bstr);
	}

}
