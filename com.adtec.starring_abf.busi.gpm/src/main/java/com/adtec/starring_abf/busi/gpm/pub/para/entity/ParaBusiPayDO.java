package com.adtec.starring_abf.busi.gpm.pub.para.entity;

import java.util.HashSet;
import java.util.Set;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ParaBusiPayDO_1_00_001<br>
 * 功能说明: 业务参数缴费配置DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间:  2018年6月23日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180623		林耀希			 创建
 * 20181108		梁举仁			 修改
 */
public class ParaBusiPayDO {

	// 缴费发起方:01-银行 02-代理单位
	public static final String PAY_BUSI_SENDER_BANK = "01";
	public static final String PAY_BUSI_SENDER_THIRD = "02";

	// 对账流水获取方式：01-按业务 02-按业务+法人 03-按业务+法人+渠道
	public static final String CHK_CHKGETJRNLTYPE_01 = "01";
	public static final String CHK_CHKGETJRNLTYPE_02 = "02";
	public static final String CHK_CHKGETJRNLTYPE_03 = "03";
	public static final String CHK_CHKGETJRNLTYPE_04 = "04"; // 暂不支持04-按业务+法人+渠道+代理单位

	// 是否需要自动冲正
	public static final String PAY_REVS_BANK_AUTOREVS = "Y";

	// 是否支持隔日冲正
	public static final String AGREE_NEXT_DAY_REVS = "Y";

	// 是否允许跨行内渠道冲正
	public static final String AGREE_OTH_CHL_REVS = "Y";
	
	// 缴费号是否已缴费
	public static final String PAY_NO_HAVE_PAY_NO = "N";
	public static final String PAY_NO_HAVE_PAY_YES = "Y";

	// 是否支持月末缴费
	public static final String AGREE_MONTH_END_PAY = "Y";

	// 是否检查账户余额足够缴费
	public static final String AGREE_CHK_ACCT_BAL = "Y";

	// 是否校验缴费客户名称
	public static final String AGREE_CHK_ACCT_NAME = "Y";

	// 是否支持不足额扣款
	public static final String PAY_HANDLE_PARTPAY_Y = "Y";

	// 是否校验付款人信息
	public static final String CHK_CUST_INFO_Y = "Y";
	
	public static final String SIGN_CHK_WITH_ACCT_FLG_Y = "Y";
	
	/**
	 * 支持缴费方式
	 * 
	 * @return
	 */
	public static Set<String> getPayMode() {
		return getSet("PayMode");
	}
	
	/**
	 * 是否允许跨行内渠道冲正
	 */
	public static boolean isOthChlRevs() {
		String stat = ParaBusiUtil.getString("OthChlRevs");
		if (ParaBusiPayDO.AGREE_OTH_CHL_REVS.equals(stat))
			return true;
		else
			return false;
	}
	/**
	 * 缴费号是否已缴费
	 * @return
	 */
	public static boolean isChkPayNoHavePay() {
		String stat = ParaBusiUtil.getString("ChkPayNoHavePay");
		CLog.info(PubUtil.getLogFile(), "是否校验缴费号已缴费[%s]", ()->stat);
		if (ParaBusiPayDO.PAY_NO_HAVE_PAY_YES.equals(stat) ) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * 是否校验付款人客户信息
	 */
	public static boolean isChkPayerInfo() {
		String stat = ParaBusiUtil.getString("ChkPayerInfo");
		if (ParaBusiPayDO.CHK_CUST_INFO_Y.equals(stat)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"校验付款人信息");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不校验付款人信息");
			return false;
		}
	}
	/**
	 * 签约校验是否拼接账号
	 * @return
	 */
	public static boolean isSignChkWithAcctFlg() {
		String signChkWithAcctFlg = ParaBusiUtil.getString("Busi.Tech.SignChkWithAcctFlg");
		if(ParaBusiPayDO.SIGN_CHK_WITH_ACCT_FLG_Y.equals(signChkWithAcctFlg)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"签约校验拼接账号");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"签约校验不拼接账号");
			return false;
		}
	}

	/**
	 * 是否校验缴费客户名称
	 *
	 * @return
	 */
	public static boolean isChkAcctName() {

		String isRevsStat = ParaBusiUtil.getString("ChkAcctName");
		if (ParaBusiPayDO.AGREE_CHK_ACCT_NAME.equals(isRevsStat)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"校验付款人户名");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不校验付款人户名");
			return false;
		}
	}

	/**
	 * 是否支持隔日缴费冲正
	 */
	public static boolean isNextDayRevs() {
		String isRevsStat = ParaBusiUtil.getString("NextDayRevs");
		if (ParaBusiPayDO.AGREE_NEXT_DAY_REVS.equals(isRevsStat)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"支持隔日冲正");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不支持隔日冲正");
			return false;
		}
	}

	/**
	 * 缴费冲正检查要素
	 */
	public static Set<String> getChkRevs() {
		return getSet("ChkRevs");
	}

	/**
	 * 记账摘要码
	 * 
	 * @return
	 */
	public static String getSumCode() {
		return ParaBusiUtil.getString("SumCode");
	}

	/**
	 * 记账摘要描述
	 * 
	 * @return
	 */
	public static String getSumDesc() {
		return ParaBusiUtil.getString("SumDesc");
	}

	/**
	 * 允许缴费的账户类型 01-对私 02-对公
	 * 
	 * @return
	 */
	public static Set<String> getAcctType() {
		return getSet("ChkAcctType");
	}

	/**
	 * 允许缴费的账户状态
	 * 
	 * @return
	 */
	public static Set<String> getAcctStat() {
		return getSet("ChkAcctStat");
	}

	/**
	 * 是否检查账户余额足够缴费
	 * 
	 * @param key
	 * @return
	 */
	public static boolean isChkAcctBal() {
		String isChkAcctBal = ParaBusiUtil.getString("IsChkAcctBal");
		if (ParaBusiPayDO.AGREE_CHK_ACCT_BAL.equals(isChkAcctBal))
			return true;
		else
			return false;
	}

	/**
	 * 是否支持月末缴费
	 * 
	 * @return
	 */
	public static boolean isMonthEndPay() {

		String isRevsStat = ParaBusiUtil.getString("IsMonthEndPay");
		if (ParaBusiPayDO.AGREE_MONTH_END_PAY.equals(isRevsStat))
			return true;
		else
			return false;
	}

	/**
	 * 行内记账是否支持自动冲正
	 */
	public static boolean isBankAutoRevs() {
		String revsStat = ParaBusiUtil.getString("IsBankAutoRevs");
		if (ParaBusiPayDO.PAY_REVS_BANK_AUTOREVS.equals(revsStat)) {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"支持自动冲正");
			return true;
		}
		else {
			CLog.debug(PubUtil.getLogFile(), "%s", ()->"不支持自动冲正");
			return false;
		}
	}

	private static Set<String> getSet(String key) {
		String value = PubUtil.getBusiParaByKey(key);
		if (StringTool.isNullOrEmpty(value))
			throw new BaseException("80001035", "[产品参数"+key+"未配置]");
		String[] array = value.split("\\|"); // split方法regex参数支持正则表达式，竖线有特殊含义，需要转义
		Set<String> rtn = new HashSet<String>();
		for (String str : array) {
			str = CommUtil.trim(str);
			if (!str.isEmpty()) {
				rtn.add(str);
			}
		}
		return rtn;
	}

}
