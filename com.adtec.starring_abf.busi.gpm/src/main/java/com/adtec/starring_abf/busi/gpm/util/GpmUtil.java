package com.adtec.starring_abf.busi.gpm.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.data.route.IDataSourceRoute;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.DynamicCompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.admin.ESAdmin;
import com.adtec.starring.struct.dataelem.DataElemItem;
import com.adtec.starring.struct.dataelem.DataElement;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.util.SpringUtil;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.gpm.pub.seq.service.OutSysSeqService;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmUtil<br>
 * 功能说明: 通用缴费模型通用工具<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发时间: 2017年6月30日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 */

public abstract class GpmUtil {

	/**
	 * 取IBaseDos对象，用于动态SQL操作
	 * 
	 * @return
	 */
	public static IBaseDos getIBaseDos() {
		return DBUtil.getIBaseDos();
	}

	/**
	 * 取模型组件号
	 * 
	 */
	public static String getModlNo() {
		return "999301";
	}

	/**
	 * 外联系统调用前，报文头赋值 设置不同长度的第三方流水号
	 * @throws Exception 
	 */
	public static String setThirdReqHead() throws Exception {
        String reqSeq=SeqUtil.getChnlSeq(LocalHeadUtil.getBusiNo());
        AppHeadUtil.setReqSeq(reqSeq);
		return reqSeq;
	}

	/**
	 * 行内系统调用前，报文头赋值 设置核心流水号
	 * @throws Exception 
	 * 返回请求核心流水号
	 */
	public static String setHostReqHead() throws Exception {

		String logFile = PubUtil.getLogFile();

		// 获取核心流水号
		String reqSeq = (String) PubUtil.getLocalMap().get("PLAT_SEQ");//业务编号
		AppHeadUtil.setReqSeq(reqSeq);
		TrcLog.log(logFile, "核心请求流水号[" + reqSeq + "]");
		return reqSeq;
	}


	/**
	 * 检查平台数据对象中是否存在某数据字典
	 * 
	 * @param sdo
	 * @param key
	 * @return
	 */
	public static boolean isKeyExist(CompSDO compSDO, String key) {
		return ElemUtil.isKeyExist(compSDO, key);
	}

	/**
	 * 转换Clob数据对象成字符串
	 * 
	 * @param clobCompSDO
	 * @return
	 */
	public static String tranClobToString(CompSDO clobCompSDO) {
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> mapRoot = new HashMap<String, Object>();
		String json = "";
		if (clobCompSDO != null) {
			// 公共字段
			Map<String, Object> jsonInMap = null;
			if (clobCompSDO.getItemList().get("PUB") != null) {
				CompSDO pubCompSDO = (CompSDO) clobCompSDO.getValue("PUB");
				if (pubCompSDO != null) {
					try {
						if (!StringTool.isNullOrEmpty((String) pubCompSDO.getValue("__BUF"))) {
							jsonInMap = mapper.readValue((String) pubCompSDO.getValue("__BUF"),
									new TypeReference<Map<String, Object>>() {
									});

						}
					} catch (IOException e) {
						throw PubUtil.getBaseException("20000000", e, "CLOB转换失败" + e); // 20000000通用系统错误
					}
				}

			}
			mapRoot.put("PUB", jsonInMap);

			// 循环部分
			List<Map<String, Object>> listJson = null;
			if (clobCompSDO.getItemList().get("LIST") != null) {
				List<?> list = clobCompSDO.getItemList().get("LIST").get();
				if (list != null && list.size() > 0) {
					listJson = new ArrayList<Map<String, Object>>();
					for (Object obj : list) {
						try {
							CompSDO listCompSDO = (CompSDO) obj;
							jsonInMap = mapper.readValue((String) listCompSDO.getValue("__BUF"),
									new TypeReference<Map<String, Object>>() {
									});
							listJson.add(jsonInMap);
						} catch (IOException e) {
							throw PubUtil.getBaseException("20000000", e, "CLOB转换失败" + e); // 20000000通用系统错误
						}
					}
				}
			}
			mapRoot.put("LIST", listJson);

			try {
				json = mapper.writeValueAsString(mapRoot);
			} catch (JsonProcessingException e) {
				throw PubUtil.getBaseException("20000000", e, "CLOB转换失败" + e); // 20000000通用系统错误
			}
		}
		return json;
	}

	/**
	 * 转换字符串成Clob数据对象
	 * 
	 * @param clobCompSDO
	 * @return
	 */
	public static CompSDO tranStringToClob(String json) {
		String logFile = PubUtil.getLogFile();
		CompSDO clobCompSDO = new CompSDO("GPM_CLOB_PUB");

		if (!StringTool.isNullOrEmpty(json)) {
			ObjectMapper mapper = new ObjectMapper();
			Map<?, ?> map = null;
			try {
				map = mapper.readValue(json, new TypeReference<Map<String, Object>>() {
				});
			} catch (IOException e) {
//				clobCompSDO = null;
			}

			// PUB部分
			@SuppressWarnings("unchecked")
			Map<String, Object> jsonInMap = (Map<String, Object>) map.get("PUB");

			if (jsonInMap != null) {
				CompSDO pubCompSDO = new DynamicCompSDO("__DYNAMIC_DATA");
				String str;
				try {
					str = mapper.writeValueAsString(jsonInMap);
				} catch (JsonProcessingException e) {
					throw PubUtil.getBaseException("20000000", e, "CLOB生成失败" + e); // 20000000通用系统错误
				}
				pubCompSDO.setValue("__BUF", str);
				clobCompSDO.setValue("PUB", pubCompSDO);
			}

			// LIST循环部分
			@SuppressWarnings("unchecked")
			List<Map<String, Object>> list = (List<Map<String, Object>>) map.get("LIST");
			if (list != null) {
				for (int i = 0; i < list.size(); i++) {
					String str = null;
					try {
						str = mapper.writeValueAsString(list.get(i));
					} catch (JsonProcessingException e) {
						throw PubUtil.getBaseException("20000000", e, "CLOB生成失败" + e); // 20000000通用系统错误
					}
					CompSDO listCompSDO = new DynamicCompSDO("__DYNAMIC_DATA");
					listCompSDO.setValue("__BUF", str);
					clobCompSDO.setValue("LIST", listCompSDO, i);
				}
			}

			TrcLog.log(logFile, "clob内容:" + clobCompSDO.toJSON());

		}
		return clobCompSDO;
	}


	/**
	 * 判断是否为月末
	 * 
	 * @param lastDate
	 * @return
	 * @throws ParseException
	 */
	public static boolean isLastDayOfMonth(String lastDate) throws ParseException {

		SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd");
		Date date = format.parse(lastDate);
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(date);
		calendar.set(Calendar.DATE, (calendar.get(Calendar.DATE) + 1));
		if (calendar.get(Calendar.DAY_OF_MONTH) == 1) {
			return true;
		}
		return false;
	}

	public static String getExceptionAllinformation(Exception ex) {
        return CommUtil.getEstack(ex);
	}

	/**
	 * 清除换行符
	 * 
	 * @param str
	 * @return
	 */
	public static String replaceBlank(String str) {
		String dest = "";
		if (str != null) {
			Pattern p = Pattern.compile("\\s*|\t|\r|\n");
			Matcher m = p.matcher(str);
			dest = m.replaceAll("");
		}
		return dest;
	}

	/**
	 * @param str
	 *            str:带转换内容
	 * @param flag
	 *            0:转化成PUB; 1:转换成LIST
	 */
	public static final String TO_JSON_FLAG_LIST = "0";
	public static final String TO_JSON_FLAG_PUB = "1";

	public static String toJsonPubDeal(String str, String flag) {
		String data = "";
		if ("0".equals(flag)) {
			data = "{\"LIST\":[" + str + "]}";
		} else if ("1".equals(flag)) {
			data = "{\"PUB\":[" + str + "]}";
		} else {
			throw new BaseException("上送转换标志有误");
		}

		return data;
	}

	/**
	 * 解析CLOB中的base64
	 * 
	 * @param str
	 *            str:带转换内容
	 * @param flag
	 *            0:转化成LIST; 1:转换成PUB
	 */
	public static Object jsonToStringPubDeal(String str, String flag) {

		String logFile = PubUtil.getLogFile();
		byte[] base64 = CommUtil.decodeBase64(str); // 将Base64转为二进制
		String strBase64 = new String(base64);
		Object data = "";
		if (StringTool.isNullOrEmpty(strBase64)) {
			throw new BaseException("待转换内容不能为空");
		}
		CLog.debug(logFile, "strBase64[%s]" , ()->strBase64);
		if (TO_JSON_FLAG_LIST.equals(flag)) {

			ObjectMapper mapper = new ObjectMapper();
			JsonNode node = null;
			try {
				node = mapper.readTree(strBase64);
				JsonNode contents = node.get("LIST");
				data = contents;
				TrcLog.info(logFile, "contents" + contents);
				// 遍历 LIST 下的信息需要自己业务进行遍历

			} catch (JsonProcessingException e1) {
				e1.printStackTrace();
			} catch (IOException e1) {
				e1.printStackTrace();
			}
		} else if (TO_JSON_FLAG_PUB.equals(flag)) {
			// 去除PUB部分
//			strBase64 = strBase64.substring(8, strBase64.length());
//			strBase64 = strBase64.substring(0, strBase64.length() - 2);
			ObjectMapper mapper = new ObjectMapper();
			Map<String, Object> jsonMap = null;
			if (!StringTool.isNullOrEmpty(strBase64)) {
				CLog.debug(logFile, "解析CLOB内容:%s", ()-> strBase64);
				try {
					jsonMap = mapper.readValue((String) strBase64, new TypeReference<Map<String, Object>>() {
					});

				} catch (IOException e) {
					throw PubUtil.getBaseException("20000000", e, "CLOB转换失败" + e); // 20000000通用系统错误
				}
			}
			data = jsonMap;
		} else {
			throw new BaseException("上送转换标志有误");
		}
		return data;
	}
	/**
	 * 清算日期是否已对账
	 * @param entrNo
	 * @return true or false
	 */
	@SuppressWarnings("unchecked")
	public static boolean isChkEnd(String busiNo, String clrDate) {
		String logFile = PubUtil.getLogFile();
		
		if(StringTool.isNullOrEmpty(clrDate))
			clrDate = PubUtil.getPlatDate();
		
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo)==null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的关联系统表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo,map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}

		String busiClrDate = (String)map.get("CLR_DATE");
		
		if ( !StringTool.isNullOrEmpty(busiClrDate)&&clrDate.compareTo(busiClrDate) <= 0 ){
				return true;
		}
		
		return false;
	}
	
	/**
	 * 检查是否为行内渠道
	 * @param entrNo
	 * @return true or false
	 */
	public static boolean isBankChnl(String chnl) {
		String logFile = PubUtil.getLogFile();
		String chnlTp = "";
		if ( PubUtil.getLocalMap().get("CHNL_MAP_"+chnl) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("CHNL_NO",chnl);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, "ParaChnl");
			if(listMap == null){
				TrcLog.error(logFile, "获取渠道["+chnl+"]对应的渠道表缓存数据失败");
				throw new BaseException("20000014");
			}
			
			Map<String,Object> map = (Map<String, Object>)listMap.get(0);
			chnlTp = (String)map.get("CHNL_TP");
			PubUtil.getLocalMap().put("CHNL_MAP_"+chnl, map);
		} else {
			@SuppressWarnings("unchecked")
			Map<String,Object> map = (Map<String, Object>) PubUtil.getLocalMap().get("CHNL_MAP_"+chnl);
			chnlTp = (String)map.get("CHNL_TP");
		}
		
		if ( !StringTool.isNullOrEmpty(chnlTp)&&"01".equals(chnlTp)){
				return true;
		}
		
		return false;
	}

}
