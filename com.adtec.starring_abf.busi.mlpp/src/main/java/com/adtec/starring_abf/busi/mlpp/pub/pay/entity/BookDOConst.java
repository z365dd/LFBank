package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

public class BookDOConst {
	// 交易类型
	public static final String TRAN_TP_PAY = "01"; // 欠费缴费
	public static final String TRAN_TP_OFFLINE_PAY = "02"; // 脱机缴费
	public static final String TRAN_TP_RTN_PAY = "03"; // 退费
	// 交易状态
	public static final String TRAN_STAT_INIT = "00"; // 初始化
	public static final String TRAN_STAT_SUCC = "01"; // 成功
	public static final String TRAN_STAT_FAIL = "02"; // 失败
	public static final String TRAN_STAT_TIMEOUT = "03"; // 超时
	public static final String TRAN_STAT_REVS = "04"; // 冲正
	// 核心状态
	public static final String HOST_STAT_INIT = "00"; // 初始化
	public static final String HOST_STAT_SUCC = "01"; // 成功
	public static final String HOST_STAT_FAIL = "02"; // 失败
	public static final String HOST_STAT_TIMEOUT = "03"; // 超时
	public static final String HOST_STAT_REVS = "04"; // 冲正
	// 交易类型
	public static final String DCT_FLG_Y = "Y"; // 有优惠
	public static final String DCT_FLG_N = "N"; // 无优惠
	// 优惠状态
	public static final String DCT_STAT_INIT = "00"; // 初始化
	public static final String DCT_STAT_SUCC = "01"; // 成功
	public static final String DCT_STAT_FAIL = "02"; // 失败
	public static final String DCT_STAT_TIMEOUT = "03"; // 超时
	public static final String DCT_STAT_REVS = "04"; // 冲正
	// 第三方状态
	public static final String OTH_STAT_INIT = "00"; // 初始化
	public static final String OTH_STAT_SUCC = "01"; // 成功
	public static final String OTH_STAT_FAIL = "02"; // 失败
	public static final String OTH_STAT_TIMEOUT = "03"; // 超时
	public static final String OTH_STAT_REVS = "04"; // 冲正
	// 交易类型
	public static final String SEQ_TYPE_NORMAL = "01"; // 正常流水
	public static final String SEQ_TYPE_ADDED = "00"; // 补录流水
	// 缴费类型
	public static final String PAY_TYPE_CASH = "0"; // 现金
	public static final String PAY_TYPE_TRAN = "1"; // 转账
	public static final String PAY_TYPE_BANKCARD = "5"; // 本行卡支付(小惠发起)
	// 往来标志
	public static final String SR_FLAG_SEND = "0"; // 往帐
	public static final String SR_FLAG_RECV = "1"; // 来帐
	// 打印标志
	public static final String HAND_TYPE_TODO = "00"; // 未打印
	public static final String HAND_TYPE_DONE = "01"; // 已打印
	// 对账状态
	public static final String CHK_STAT_TODO = "00"; // 未对账
	public static final String CHK_STAT_DONE = "01"; // 已对账
	public static final String CHK_FLG_Y = "Y"; // 参与对账
	public static final String CHK_FLG_N = "N"; // 不参与对账
	// 差错标识
	public static final String ERR_TYPE_OK = "00"; // 正常
	public static final String ERR_TYPE_ERR = "01"; // 差错
	// 锁定状态
	public static final String LOCK_STAT_YES = "Y"; // Y-锁定
	public static final String LOCK_STAT_NO = "N"; // N-未锁定
	// 退款状态
	public static final String REF_STAT_INIT = "00"; // 未退款
	public static final String REF_STAT_SUCC = "01"; // 全额退款
	public static final String REF_STAT_FAIL = "02"; // 部分退款

	// 冲正要素检查
	public static final String CHK_OLD_PAY_NO = "01";
	public static final String CHK_OLD_ACCT_NO = "02";
	public static final String CHK_OLD_TOT_AMT = "03";
	public static final String CHK_OLD_TRAN_BRCH = "04";
	public static final String CHK_OLD_TRAN_TELLER = "05";
	
	// 清算状态
	public static final String CLR_STAT_TODO = "00"; 
	public static final String CLR_STAT_NOT_DO = "99";

	//清泉自来水商户类型
	public static final String TYPE_WATER = "1";
	//非联网缴费 校园缴费
	public static final String TYPE_OFFLINE_SCHOOL = "10";

	//一卡通业务类型
	public static final String BUSI_YKT = "YKT";

}
