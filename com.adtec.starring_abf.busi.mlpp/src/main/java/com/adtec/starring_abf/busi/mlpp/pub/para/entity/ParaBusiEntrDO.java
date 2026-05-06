package com.adtec.starring_abf.busi.mlpp.pub.para.entity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : ParaBusiEntrDO_1_00_001<br>
 * 功能说明: 业务参数单位信息配置DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx <br>
 * 开发时间: 2018年6月23日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180623 林耀希 创建
 */
public class ParaBusiEntrDO {

	/**
	 * 获取单个单位信息
	 * 
	 * @param entrNo
	 * @return
	 */

	@SuppressWarnings("unchecked")
	public static ParaEntrDO getEntrDO(String subEntrNo) {
		String logFile = PubUtil.getLogFile();

		String busiNo = LocalHeadUtil.getBusiNo();// 业务编号

		String ruleNo = PubUtil.getClrRuleID(busiNo);// 规则编号
		String clrDimTp = "";
		if (PubUtil.getLocalMap().get("CLR_MERT_RULE" + ruleNo) == null) {
			HashMap<String, Object> param = new HashMap<>();
			param.clear();
			param.put("RULE_ID", ruleNo);
			List<Map<String, Object>> clrRulelistMap = RedisUtil.getParamFromRedis(param,
					RedisUtil.REDIS_PARAMTYPE_CLR_RULE);
			if (clrRulelistMap == null) {
				TrcLog.error(logFile, "获取业务[" + busiNo + "]对应的单位清算规则表缓存数据失败");
				throw new BaseException("20000014");
			}

			Map<String, Object> clrRuleMap = (Map<String, Object>) clrRulelistMap.get(0);
			clrDimTp = (String) clrRuleMap.get("CLR_DIM_TP");// 清算维度类型 01-单商户清算 11-多商户清算
			PubUtil.getLocalMap().put("CLR_MERT_RULE" + ruleNo, clrRuleMap);
		} else {
			Map<String, Object> clrRuleMap = (Map<String, Object>) PubUtil.getLocalMap().get("CLR_MERT_RULE" + ruleNo);
			clrDimTp = (String) clrRuleMap.get("CLR_DIM_TP");// 清算维度类型 01-单商户清算 11-多商户清算
		}

		ParaEntrDO paraEntrDO = new ParaEntrDO();
		paraEntrDO.setClrDimTp(clrDimTp);

		if (!ParaEntrDO.CLR_DIM_TP_MERT_MULTI.equals(clrDimTp)) {// 子单位
			subEntrNo = "0";// 非多商户清算默认0
		} else {
			if (StringTool.isNullOrEmpty(subEntrNo)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "选择多商户清算，清算机构为空");
			}
		}
		Map<String, Object> paraEntr = null;
		if (PubUtil.getLocalMap().get("CLR_MERT_ACCT" + ruleNo + subEntrNo) == null) {
			// 获取单位信息
			HashMap<String, Object> param = new HashMap<>();
			param.put("RULE_ID", ruleNo);
			param.put("MERT_NO", subEntrNo);
			List<Map<String, Object>> clrBrchlistMap = RedisUtil.getParamFromRedis(param,
					RedisUtil.REDIS_PARAMTYPE_CLR_MERT_ACCT);
			if (clrBrchlistMap == null) {
				TrcLog.error(logFile, "获取业务[" + busiNo + "]对应的单位清算规则附属表缓存数据失败");
				throw new BaseException(CommUtil.ERROR_CHECK, "单位账户信息未配置");
			}
			paraEntr = clrBrchlistMap.get(0);
			PubUtil.getLocalMap().put("CLR_MERT_ACCT" + ruleNo + subEntrNo, paraEntr);
		} else {
			paraEntr = (Map<String, Object>) PubUtil.getLocalMap().get("CLR_MERT_ACCT" + ruleNo + subEntrNo);
		}
		String intrmAcctFlg = (String) paraEntr.get("INTRM_ACCT_FLG");// 使用过渡户：Y-使用 N-不使用
		paraEntrDO.setIntrmAcctFlg(intrmAcctFlg);
//		if ("Y".equals(intrmAcctFlg)) {
//			paraEntrDO.setIntrmAcct((String) paraEntr.get("INTRM_ACCT"));
//			paraEntrDO.setIntrmAcctName((String) paraEntr.get("INTRM_ACCT_NAME"));
//		} else {
//			paraEntrDO.setEntrAcct((String) paraEntr.get("ENTR_ACCT"));
//			paraEntrDO.setEntrAcctName((String) paraEntr.get("ENTR_ACCT_NAME"));
//		}
		
		paraEntrDO.setIntrmAcct((String) paraEntr.get("INTRM_ACCT"));
		paraEntrDO.setIntrmAcctName((String) paraEntr.get("INTRM_ACCT_NAME"));

		paraEntrDO.setEntrAcct((String) paraEntr.get("ENTR_ACCT"));
		paraEntrDO.setEntrAcctName((String) paraEntr.get("ENTR_ACCT_NAME"));

		paraEntrDO.setEntrAcctBank((String) paraEntr.get("ENTR_ACCT_BANK"));

		return paraEntrDO;
	}
}
