package com.adtec.starring_abf.busi.mlpp.pub.para.entity;


/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 全国校培资金监管平台模型<br>
 * 类名称    : ParaBusiBaseDO<br>
 * 功能说明: 业务参数基本配置DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间:  2022年9月16日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20220916		yangjqa			 创建
 */


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.util.StringUtil;

public class ParaBusiBaseDO {

	/**
	 * 业务名称
	 */
	@SuppressWarnings("unchecked")
	public static String getBusiName() {
		String logFile = PubUtil.getLogFile();
		
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		return (String)map.get("BUSI_NAME");
	}
	
	/**
	 * 业务名称
	 */
	@SuppressWarnings("unchecked")
	public static String getBusiBelongBrch() {
		String logFile = PubUtil.getLogFile();
		
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		return (String)map.get("ENTR_ACCT_BANK");
	}

	/**
	 * 主单位名称
	 */
	public static String getMainEntrName() {

		String entrNo = getMainEntrNo();
		String entrName = "";
		if ( PubUtil.getLocalMap().get("ENTR_MAP_"+entrNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
	        param.put("ENTR_NO", entrNo);
	        List<Map<String, Object>> listEntrMap = RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_ENTR); //查询单位缓存数据
	        if (listEntrMap == null || listEntrMap.isEmpty()) {
	            TrcLog.error(PubUtil.getLogFile(), "获取单位["+entrNo+"]对应的单位表中信息失败！");
	            throw new BaseException("20000014");
	        }
	        Map<String, Object> recEntrMap = listEntrMap.get(0); //取第一条记录
	        entrName = (String) recEntrMap.get("ENTR_NAME");
	        PubUtil.getLocalMap().put("ENTR_MAP_"+entrNo,  recEntrMap);
		} else {
			@SuppressWarnings("unchecked")
			Map<String, Object> recEntrMap = (Map<String, Object>) PubUtil.getLocalMap().get("ENTR_MAP_"+entrNo);
			entrName = (String) recEntrMap.get("ENTR_NAME");
		}
		
		return entrName;
	}

	/**
	 * 主单位编号
	 */
	@SuppressWarnings("unchecked")
	public static String getMainEntrNo() {
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(PubUtil.getLogFile(), "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		return (String) map.get("ENTR_NO");
	}

	/**
	 * 是否需要对账
	 */
	public static boolean isNeedChk() {
		String logFile = PubUtil.getLogFile();
		//从服务表中拿对账参数
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
		String chkFlg = "";
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			Map<String,Object> map = (Map<String, Object>)listMap.get(0);
			chkFlg = (String)map.get("CHK_PAT");//对账标志
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			@SuppressWarnings("unchecked")
			Map<String,Object> map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
			chkFlg = (String)map.get("CHK_PAT");//对账标志
		}
		if(!"00".equals(chkFlg)){
        	return true;
        }else{
        	return false;
        }
	}

	/**
	 * 业务是否需要签约
	 */
	public static boolean getChkCustSign() {
		String logFile = PubUtil.getLogFile();
		
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
		String signFlg = "";
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			Map<String,Object> map = (Map<String, Object>)listMap.get(0);
			signFlg = (String)map.get("SIGN_PAT");//是否校验签约
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			@SuppressWarnings("unchecked")
			Map<String,Object> map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
			signFlg = (String)map.get("SIGN_PAT");//业务类型
		}
        if("00".equals(signFlg)){//00-不校验
        	return true;
        }else{
        	return false;
        }
	}


	public static boolean isOnline() {
		return isOnline(null);
	}

	/**
	 * 是否需要连接第三方
	 */
	public static boolean isOnline(String busiNo) {
		String logFile = PubUtil.getLogFile();
		if(StringUtils.isBlank(busiNo)){
			busiNo = LocalHeadUtil.getBusiNo();//业务编号
		}
		String busiTp = "";
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			Map<String,Object> map = (Map<String, Object>)listMap.get(0);
			busiTp = (String)map.get("BUSI_TP");//业务类型
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			@SuppressWarnings("unchecked")
			Map<String,Object> map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
			busiTp = (String)map.get("BUSI_TP");//业务类型
		}
		
        if("00".equals(busiTp)){
        	return true;
        }else{
        	return false;
        }
	}

	/**
	 * 获取相关系统 无参方法
	 * @return
	 */
	public static String getRelatSys(){
		return getRelatSys(null);
	}

	/**
	 * 获取相关系统
	 * @return
	 */
	public static String getRelatSys(String busiNo) {
		if(StringUtils.isBlank(busiNo)){
			busiNo = LocalHeadUtil.getBusiNo();//业务编号
		}
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(PubUtil.getLogFile(), "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		return (String) map.get("RELAT_SYS");
	}




	/**
	 * 获取相关系统
	 * @return
	 */
	public static String getBusiKdNo(String busiNo) {
		if(StringUtils.isBlank(busiNo)){
			busiNo = LocalHeadUtil.getBusiNo();//业务编号
		}
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			param.put("KEY_NO","BusiKdNo");
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI_PARA);
			if(listMap == null){
				TrcLog.error(PubUtil.getLogFile(), "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			map = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		return (String) map.get("KV");
	}
}
