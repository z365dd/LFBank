package com.adtec.starring_abf.busi.mlpp.pub.para.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaChnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaRuleRelatDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 预售房模型<br>
 * 类名称: ParaService.java<br>
 * 功能说明: 缓存参数服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2022年8月10日下午9:29:46<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2022年8月10日 yangjqa 创建<br>
 */
public class ParaService {
	// 单例模式
	private static ParaService inst = null;

	private ParaService() {
	}

	public static synchronized ParaService getInstance() {
		if (inst == null) {
			inst = new ParaService();
		}
		return inst;
	}

	/**
	 * 获取渠道参数
	 * 
	 * @return
	 */
	public ParaChnlDO getParaChnlDO(String chnlNo) {
		Map<String, Object> tmpMap = new HashMap<>();
		tmpMap.put("CHNL_NO", chnlNo);
		List<Map<String, Object>> paraMapList = RedisUtil.getParamFromRedis(tmpMap, "ParaChnl");

		if (null != paraMapList) {
			ParaChnlDO paraChnlDO = new ParaChnlDO(paraMapList.get(0));
			return paraChnlDO;
		} else {
			throw new BaseException(CommUtil.ERROR_PARA_REDIS);
		}
	}
	
	/**
	 * 获取业务关联的签约规则ID
	 * 
	 * @param busiNo
	 * @return
	 */
	public String getSignRuleId(String busiNo) {
		List<ParaRuleRelatDO> paraRuleRelatDOList = this.getRuleRelatDOList(busiNo, ParaRuleRelatDO.RULE_TP_SIGN);
		if (paraRuleRelatDOList.size() > 0) {
			return paraRuleRelatDOList.get(0).getRuleId();
		} else {
			throw new BaseException(CommUtil.ERROR_PARA_REDIS);
		}
	}
	
	/**
	 * 获取业务编号+规则类型下所有规则编号
	 * 
	 * @return
	 */
	public List<ParaRuleRelatDO> getRuleRelatDOList(String busiNo, String ruleTp) {
		Map<String, Object> tmpMap = new HashMap<>();
		tmpMap.put("BUSI_NO", busiNo);
		tmpMap.put("RULE_TP", ruleTp);
		List<Map<String, Object>> paraMapList = RedisUtil.getParamFromRedis(tmpMap, ParaConst.PARA_RULE_RELAT);

		List<ParaRuleRelatDO> paraRuleRelatDOList = new ArrayList<ParaRuleRelatDO>();
		if (null != paraMapList) {
			for (Map<String, Object> paraMap : paraMapList) {
				ParaRuleRelatDO paraRuleRelatDO = new ParaRuleRelatDO(paraMap);
				paraRuleRelatDOList.add(paraRuleRelatDO);
			}
		}
		return paraRuleRelatDOList;
	}
	
	/**
	 * 校验是否允许缴费的账户类型
	 * 
	 * @param payTp
	 */
	public static void checkAcctTp(String acctTp) {
		String logFile = PubUtil.getLogFile();
		if (!StringTool.isNullOrEmpty(acctTp)) {
			Set<String> acctType = (Set<String>) ParaBusiDO.getAcctType();
			if (!acctType.contains(acctTp)) {
				TrcLog.error(logFile, "本业务不允许缴费的账户类型" + acctTp);
				throw PubUtil.getBaseException("80001004", "本业务不允许缴费的账户类型" + acctTp);
			}
		}
	}
	
	/**
	 * 校验是否允许缴费的账户状态
	 * 
	 * @param payTp
	 */
	public static void checkAcctStat(String acctStat) {
		String logFile = PubUtil.getLogFile();
		if (StringTool.isNullOrEmpty(acctStat)) {
			return;
		}
		Set<String> acctType = (Set<String>) ParaBusiDO.getAcctStat();
		TrcLog.error(logFile, acctStat+"---------");
		TrcLog.error(logFile, acctType.toString());
		
		if (!acctType.contains(acctStat)) {
			if (acctStat.equals("00"))
				acctStat="冻结";
			else if(acctStat.equals("01"))
				acctStat="未激活";
			else if(acctStat.equals("02"))
				acctStat="冻结";
			else if(acctStat.equals("03"))
				acctStat="止存";
			else if(acctStat.equals("04"))
				acctStat="挂失";
			else if(acctStat.equals("05"))
				acctStat="待开户";
			else if(acctStat.equals("06"))
				acctStat="已开户";
			else if(acctStat.equals("07"))
				acctStat="待销户";
			else if(acctStat.equals("08"))
				acctStat="已销户";
			TrcLog.error(logFile, "本业务不允许缴费的账户状态" + acctStat);
			throw PubUtil.getBaseException("80001004", "本业务不允许缴费的账户状态" + acctStat);
		}
	}
	
	/**
	 * 校验是否支持该缴费方式
	 * 
	 * @param payTp
	 */
	public static void checkPayMode(String payTp) {
		String logFile = PubUtil.getLogFile();
		Set<String> payMode = (Set<String>) ParaBusiDO.getPayMode();
		if (!payMode.contains(payTp)) {
			TrcLog.error(logFile, "本业务不支持此缴费类型[" + payTp + "]");
			throw PubUtil.getBaseException("80001004", "本业务不支持此缴费方式");
		}
	}
}
