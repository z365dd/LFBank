package com.adtec.starring_abf.busi.mlpp.util;

import java.io.IOException;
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

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.DynamicCompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookElemConfDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookElemDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookElemConfDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookElemDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : MLppUtil<br>
 * 功能说明: 生活缴费平台模型工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间: 2023年08月09日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023-08-09 yangjqa 创建<br>
 */

public abstract class MLppUtil {
	// 行内渠道
	public static final String INNER_CHNL_TP = "01";
	// 柜面渠道
	public static final String GM_CHNL_NO = "000";

	// 是否允许签约
	public static final String PERMIT_SIGN_FLG = "01";

	/**
	 * 外联系统调用前，报文头赋值 设置不同长度的第三方流水号
	 * 
	 * @throws Exception
	 */
	public static String setThirdReqHead() throws Exception {
		String reqSeq = SeqUtil.getChnlSeq(LocalHeadUtil.getBusiNo());
		AppHeadUtil.setReqSeq(reqSeq);
		return reqSeq;
	}

	/**
	 * 行内系统调用前，报文头赋值 设置核心流水号
	 * 
	 * @throws Exception 返回请求核心流水号
	 */
	public static String setHostReqHead() throws Exception {

		String logFile = PubUtil.getLogFile();

		// 获取核心流水号
		String reqSeq = (String) PubUtil.getLocalMap().get("PLAT_SEQ");// 业务编号
		AppHeadUtil.setReqSeq(reqSeq);
		TrcLog.info(logFile, "核心请求流水号[" + reqSeq + "]");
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
//	public static CompSDO tranStringToClob(String json) {
//		String logFile = PubUtil.getLogFile();
//		CompSDO clobCompSDO = new CompSDO("GPM_CLOB_PUB");
//
//		if (!StringTool.isNullOrEmpty(json)) {
//			ObjectMapper mapper = new ObjectMapper();
//			Map<?, ?> map = null;
//			try {
//				map = mapper.readValue(json, new TypeReference<Map<String, Object>>() {
//				});
//			} catch (IOException e) {
////				clobCompSDO = null;
//			}
//
//			// PUB部分
//			@SuppressWarnings("unchecked")
//			Map<String, Object> jsonInMap = (Map<String, Object>) map.get("PUB");
//
//			if (jsonInMap != null) {
//				CompSDO pubCompSDO = new DynamicCompSDO("__DYNAMIC_DATA");
//				String str;
//				try {
//					str = mapper.writeValueAsString(jsonInMap);
//				} catch (JsonProcessingException e) {
//					throw PubUtil.getBaseException("20000000", e, "CLOB生成失败" + e); // 20000000通用系统错误
//				}
//				pubCompSDO.setValue("__BUF", str);
//				clobCompSDO.setValue("PUB", pubCompSDO);
//			}
//
//			// LIST循环部分
//			@SuppressWarnings("unchecked")
//			List<Map<String, Object>> list = (List<Map<String, Object>>) map.get("LIST");
//			if (list != null) {
//				for (int i = 0; i < list.size(); i++) {
//					String str = null;
//					try {
//						str = mapper.writeValueAsString(list.get(i));
//					} catch (JsonProcessingException e) {
//						throw PubUtil.getBaseException("20000000", e, "CLOB生成失败" + e); // 20000000通用系统错误
//					}
//					CompSDO listCompSDO = new DynamicCompSDO("__DYNAMIC_DATA");
//					listCompSDO.setValue("__BUF", str);
//					clobCompSDO.setValue("LIST", listCompSDO, i);
//				}
//			}
//
//			TrcLog.info(logFile, "clob内容:" + clobCompSDO.toJSON());
//
//		}
//		return clobCompSDO;
//	}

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
	 * @param str  str:带转换内容
	 * @param flag 0:转化成PUB; 1:转换成LIST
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
	 * @param str  str:带转换内容
	 * @param flag 0:转化成LIST; 1:转换成PUB
	 */
	public static Object jsonToStringPubDeal(String str, String flag) {

		String logFile = PubUtil.getLogFile();
		byte[] base64 = CommUtil.decodeBase64(str); // 将Base64转为二进制
		String strBase64 = new String(base64);
		Object data = "";
		if (StringTool.isNullOrEmpty(strBase64)) {
			throw new BaseException("待转换内容不能为空");
		}
		CLog.debug(logFile, "strBase64[%s]", () -> strBase64);
		if (TO_JSON_FLAG_LIST.equals(flag)) {

			ObjectMapper mapper = new ObjectMapper();
			JsonNode node = null;
			try {
				node = mapper.readTree(strBase64);
				JsonNode contents = node.get("LIST");
				data = contents;
				TrcLog.info(logFile, "contents" + contents);
				// 遍历 LIST 下的信息需要自己业务进行遍历
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
			}
		} else if (TO_JSON_FLAG_PUB.equals(flag)) {
			// 去除PUB部分
//			strBase64 = strBase64.substring(8, strBase64.length());
//			strBase64 = strBase64.substring(0, strBase64.length() - 2);
			ObjectMapper mapper = new ObjectMapper();
			Map<String, Object> jsonMap = null;
			if (!StringTool.isNullOrEmpty(strBase64)) {
				CLog.debug(logFile, "解析CLOB内容:%s", () -> strBase64);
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
	 * 
	 * @param entrNo
	 * @return true or false
	 */
	@SuppressWarnings("unchecked")
	public static boolean isChkEnd(String busiNo, String clrDate) {
		String logFile = PubUtil.getLogFile();

		if (StringTool.isNullOrEmpty(clrDate))
			clrDate = PubUtil.getPlatDate();

		Map<String, Object> map = null;
		if (PubUtil.getLocalMap().get("BUSI_MAP_" + busiNo) == null) {
			HashMap<String, Object> param = new HashMap<>();
			param.put("BUSI_NO", busiNo);
			List<Map<String, Object>> listMap = RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if (listMap == null) {
				TrcLog.error(logFile, "获取业务[" + busiNo + "]对应的关联系统表缓存数据失败");
				throw new BaseException("80020014", busiNo);
			}
			map = (Map<String, Object>) listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_" + busiNo, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_" + busiNo);
		}

		String busiClrDate = (String) map.get("CLR_DATE");

		if (!StringTool.isNullOrEmpty(busiClrDate) && clrDate.compareTo(busiClrDate) <= 0) {
			return true;
		}

		return false;
	}

	/**
	 * 检查是否为行内渠道
	 * 
	 * @param entrNo
	 * @return true or false
	 */
	public static boolean isBankChnl(String chnl) {
		String logFile = PubUtil.getLogFile();
		String chnlTp = "";
		if (PubUtil.getLocalMap().get("CHNL_MAP_" + chnl) == null) {
			HashMap<String, Object> param = new HashMap<>();
			param.put("CHNL_NO", chnl);
			List<Map<String, Object>> listMap = RedisUtil.getParamFromRedis(param, "ParaChnl");
			if (listMap == null) {
				TrcLog.error(logFile, "获取渠道[" + chnl + "]对应的渠道表缓存数据失败");
				throw new BaseException("80010013", chnl);
			}

			Map<String, Object> map = (Map<String, Object>) listMap.get(0);
			chnlTp = (String) map.get("CHNL_TP");
			PubUtil.getLocalMap().put("CHNL_MAP_" + chnl, map);
		} else {
			@SuppressWarnings("unchecked")
			Map<String, Object> map = (Map<String, Object>) PubUtil.getLocalMap().get("CHNL_MAP_" + chnl);
			chnlTp = (String) map.get("CHNL_TP");
		}

		if (!StringTool.isNullOrEmpty(chnlTp) && "01".equals(chnlTp)) {
			return true;
		}

		return false;
	}

	/**
	 * 通过请求渠道，获取外部系统响应流水号
	 * 
	 * @param chnlNo 请求方渠道
	 * @return
	 * @throws Exception
	 */
	public static String getOutSysRespSeq(String chnlNo) throws Exception {
		String logFile = PubUtil.getLogFile();
		// 根据渠道号取渠道信息
		HashMap<String, Object> param = new HashMap<>();
		param.put("CHNL_NO", chnlNo);
		List<Map<String, Object>> listMap = RedisUtil.getParamFromRedis(param, "ParaChnl");
		if (listMap == null) {
			TrcLog.error(logFile, "获取渠道[" + chnlNo + "]对应的渠道表缓存数据失败");
			throw new BaseException("20000014");
		}

		Map<String, Object> map = (Map<String, Object>) listMap.get(0);
		String relatSys = (String) map.get("RELAT_SYS");

		param.clear();
		param.put("RELAT_SYS", relatSys);
		param.put("SYS_TP", "01");
		List<Map<String, Object>> listMapSys = RedisUtil.getParamFromRedis(param, "ParaRelatSys");
		if (listMapSys == null) {
			TrcLog.error(logFile, "获取关联系统[" + relatSys + "]对应的关联系统表缓存数据失败");
			throw new BaseException("20000014");
		}

		Map<String, Object> mapSys = (Map<String, Object>) listMapSys.get(0);
		// 取流水号生成器ID
		String seqCrtId = (String) mapSys.get("SEQ_CRT_ID");
		// 根据流水号生成器ID获取流水号
		String respSeq = SeqUtil.getOutSysSeq(seqCrtId);

		return respSeq;
	}

	/**
	 * 校验是否支持指定缴费类型
	 * 
	 * @param payType 缴费类型
	 */
	public static boolean checkPayType(String payType) {

		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "检查本业务支持缴费类型:" + payType);

		List<String> payTypeList = (List<String>) ParaBusiDO.getPayType();
		if (!payTypeList.contains(payType)) {
			TrcLog.error(logFile, "本业务不支持此缴费方式" + payType);
			return false;
		}
		return true;
	}

	/**
	 * 动态数据处理
	 * 
	 * @param clobCompSDO
	 * @param flag
	 */
	public static void bookBusiElemConfDeal(String clobCompSDO, String flag) {
		String logFile = PubUtil.getLogFile();

		if (!StringTool.isNullOrEmpty(clobCompSDO)) {
			@SuppressWarnings("unchecked")
			Map<String, Object> jsonInMap = (Map<String, Object>) MLppUtil.jsonToStringPubDeal(clobCompSDO, "1");
			if (jsonInMap.isEmpty()) {
				return;
			}

			// 循环获取配置表中的数据元素键
			BookElemConfDao bookBusiElemConfDao = BookElemConfDao.getInstance();
			BookElemDao bookBusiElemDao = BookElemDao.getInstance();
			BookElemDO bookBusiElemDO = new BookElemDO();
			List<BookElemConfDO> bookBusiElemList = bookBusiElemConfDao.ListBookBusiElemConf(
					CommUtil.trim(PubUtil.getLocalSvcCode()), CommUtil.trim(LocalHeadUtil.getBusiNo()), flag);

			for (int i = 0; i < bookBusiElemList.size(); i++) {
				BookElemConfDO confReq = bookBusiElemList.get(i);

				if ("Y".equals(confReq.getFlg())
						&& StringTool.isNullOrEmpty((String) jsonInMap.get(confReq.getElemKey()))) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非空项校验失败[" + confReq.getElemKey() + "]");
				}
				TrcLog.info(logFile, "返回标志。。。。" + jsonInMap.get(confReq.getElemKey()));
				if (jsonInMap.get(confReq.getElemKey()) == null) {
					continue;
				}
				bookBusiElemDO.setPlatDate(CommUtil.trim(PubUtil.getPlatDate()));
				bookBusiElemDO.setPlatSeq(CommUtil.trim((String) PubUtil.getLocalMap().get("PLAT_SEQ")));
				bookBusiElemDO.setElemKey(confReq.getElemKey());
				bookBusiElemDO.setElemKv((String) jsonInMap.get(confReq.getElemKey()));
				bookBusiElemDO.setElemName(confReq.getElemName());
				bookBusiElemDao.insertBookElem(bookBusiElemDO);
			}
		}
	}

	/**
	 * 获取机构级别
	 * 
	 * @param brch
	 * @return
	 */
	public static String getBrchLvl(String brch) {
		String brchLvl = "";
		List<Map<String, Object>> brchMapList = RedisUtil.getParaBrchFromRedis(brch);
		if (brchMapList == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, "机构号不存在");
		} else {
			brchLvl = (String) brchMapList.get(0).get("BRCH_LVL_NO");
		}

		return brchLvl;
	}

	/**
	 * 比较机构级别
	 * 
	 * @param belongBrch
	 * @param operBrch
	 * @return
	 */
	public static int compareBrchLvl(String belongBrch, String operBrch) {
		if (operBrch.equals(belongBrch)) { // 操作机构与所属机构一致
			return 1;
		}

		String belongBrchLvl = "";
		String belongUpBrch = "";
		List<Map<String, Object>> belongBrchMapList = RedisUtil.getParaBrchFromRedis(belongBrch);
		if (belongBrchMapList == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, "机构号不存在");
		} else {
			belongBrchLvl = (String) belongBrchMapList.get(0).get("BRCH_LVL_NO");
			belongUpBrch = (String) belongBrchMapList.get(0).get("UP_BRCH");
		}

		String operBrchLvl = "";
		List<Map<String, Object>> operBrchMapList = RedisUtil.getParaBrchFromRedis(operBrch);
		if (operBrchMapList == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, "机构号不存在");
		} else {
			operBrchLvl = (String) operBrchMapList.get(0).get("BRCH_LVL_NO");
		}

		if (StringTool.isNullOrEmpty(operBrchLvl) && "0".equals(operBrchLvl)) { // 操作机构为总行
			return 0;
		}

		if (belongBrchLvl.equals(operBrchLvl)) { // 机构等级一样
			return -1;
		} else {// 机构等级不一样
			if (belongUpBrch.equals(operBrch)) { // 操作机构为所属机构的上级机构
				return 1;
			}
		}

		return -1;
	}

	public static Map<String, Object> jsonToMap(String jsonObj) {
		JSONObject jsonObject = JSONObject.parseObject(jsonObj);
		Map<String, Object> map = (Map) jsonObject;
		return map;
	}

	/**
	 * 检查表是否存在
	 * 
	 * @param tabName
	 * @return true or false
	 * @throws Exception
	 */
	public static boolean isTabExist(String tabName) throws Exception {
		if (DBUtil.tabExists(tabName))
			return true;

		return false;
	}
}
