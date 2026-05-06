package com.adtec.starring_abf.busi.gpm.pub.para.entity;
/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ParaBusiBaseDO_1_00_001<br>
 * 功能说明: 业务参数基本配置DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间:  2018年6月23日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180623		林耀希			 创建
 */


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

public class ParaBusiBaseDO {

	// 业务状态 01-正常 02-关闭 03-删除
	public static final String BUSI_STAT_OPEN = "01";
	public static final String BUSI_STAT_CLOSE = "02";
	public static final String BUSI_STAT_DEL = "03";

	// 签到状态 00-不签到 01-未签到 10-已签到 20-已签退
	public static final String LOGIN_STAT_NOTIN = "00";
	public static final String LOGIN_STAT_UNIN = "01";
	public static final String LOGIN_STAT_IN = "10";
	public static final String LOGIN_STAT_OUT = "20";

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
	 * 开通渠道
	 */
	@SuppressWarnings("unchecked")
	public static String getOpenChnl() {
		String logFile = PubUtil.getLogFile();
		//从业务表中拿开通渠道号
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String busiNo = (String) gpmPub.getValue("BUSI_NO");//业务编号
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
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo,  map);
		} else {
			map = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		String openChnlNo = (String)map.get("OPEN_GRP_CHNL_NO");//规则编号
		
		return openChnlNo;
	}

	/**
	 * 开通机构
	 */
	public static List<String> getOpenBrch() {
		return ParaBusiUtil.getList("OpenBrch");
	}
	
	/**
	 * 缴费业务是否需要缴费客户签约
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
		TrcLog.info(logFile, "签约标志["+signFlg+"]");
        if(!"00".equals(signFlg)){//以业务的签约标志来判断，不需要服务的签约标志
        	return true;
        }else{
        	return false;
        }
	}

	/**
	 * 缴费业务支持缴费类型
	 */
	public static List<String> getPayType() {
		return ParaBusiUtil.getList("PayType");
	}
	
	/**
	 * 是否需要连接第三方
	 */
	public static boolean isOnline() {
		String logFile = PubUtil.getLogFile();
		String busiNo = LocalHeadUtil.getBusiNo();//业务编号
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
	 * 表空间
	 * @return
	 */
	public static String getTablespaceData() {
		return ParaBusiUtil.getString("TablespaceData");
	}
	/**
	 * 索引空间
	 * @return
	 */
	public static String getTablespaceIndex() {
		return ParaBusiUtil.getString("TablespaceIndex");
	}
}
