package com.adtec.starring_abf.busi.gpm.pub.para.entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ParaBusiTechDO_1_00_001<br>
 * 功能说明: 业务参数技术参数配置DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间:  2018年6月23日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180623		林耀希			 创建
 */

public class ParaBusiTechDO {
	
	// 银行与第三方冲正顺序 01-先银行后第三方 02-先第三方后银行
	public static final String TECH_REVS_ORDER_HOST = "01";
	public static final String TECH_REVS_ORDER_THIRD = "02";
	
	/**
	 * 是否校验第三方订单号全局唯一性  无此配置不校验
	 */
	public static boolean isThirdOrderUniq() {
		boolean judge=false;
		try{
			judge=ParaBusiUtil.getBoolean("ThirdOrderUniq");
		}catch(Exception e){
			if(!e.getMessage().contains("产品参数Tech.ThirdOrderUniq未配置")){
				throw e;
			}
		}
		return judge;
	}
	
	/**
	 * 银行与第三方冲正顺序
	 */
	public static String getRevsOrder() {
		return ParaBusiUtil.getString("RevsOrder");
	}

	/**
	 * 是否支持预付款冲正
	 */
	public static boolean isYfkRvsFlag() {
		String yfkRvsFlg = ParaBusiUtil.getString("YfkRvsFlag");
		if ( "N".equals(yfkRvsFlg) ) {
			return false;
		}
		return true;
	}

	/**
	 * 第三方关联系统号
	 * 
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public static String getOutSys() {
		String logFile = PubUtil.getLogFile();
		
		// 取通用缴费模型公共域
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String busiNo = (String) gpmPub.getValue("BUSI_NO");//业务编号
		Map<String,Object> map = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo)==null ) {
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
		String relatSys = (String)map.get("RELAT_SYS");//第三方系统号
		return relatSys;
	}
	

	/**
	 * 行内是否检查签到
	 */
	public static boolean isChkLogin() {
		return ParaBusiUtil.getBoolean("ChkLogin");
	}
	
	/**
	 * 银行与第三方记账顺序
	 */
	public static String getAcctOrder() {
		return ParaBusiUtil.getString("AcctOrder");
	}

	/**
	 * 发往第三方文件服务器标志
	 */
	public static String getFileServ(String chlNo) {
		return ParaBusiUtil.getString("FileServ." + chlNo);
	}

	/**
	 * 检查密码标志
	 * @return
	 */
	public static String getChkPwdFlg() {
		return ParaBusiUtil.getString("ChkPwdFlg");
	}
	/**
	 * 检查磁道标志
	 * @return
	 */
	public static String getInsptTrackFlg() {
		return ParaBusiUtil.getString("InsptTrackFlg");
	}
	/**
	 * 授权标志
	 * @return
	 */
	public static String getAuthFlg() {
		return ParaBusiUtil.getString("AuthFlg");
	}
	/**
	 * 币种
	 * @return
	 */
	public static String getCurr() {
		return ParaBusiUtil.getString("Curr");
	}
}
