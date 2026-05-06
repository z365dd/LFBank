package com.adtec.starring_abf.busi.mlpp.pub.bat.entity;

public class BatConst {
	// 批次状态
	public static final String BOOK_STAT_INIT = "00"; // 初始化
	public static final String BOOK_STAT_SUCC = "01"; // 成功
	public static final String BOOK_STAT_FAIL = "02"; // 失败
	//批次代收状态
	public static final String  DTL_STAT_INIT = "00"; // 初始化
	public static final String  DTL_STAT_SUCC = "10"; // 成功
	public static final String  DTL_STAT_FAIL = "20"; // 失败
	// 锁定状态
	public static final String LOCK_STAT_YES = "Y"; // Y-锁定
	public static final String LOCK_STAT_NO = "N"; // N-未锁定

	// 状态
	public static final String CTRL_STAT_INIT = "00";// 待下载文件
	public static final String STAT_WAIT_INSERT = "01";// 01-待明细拷入
	public static final String CTRL_STAT_WAIT_FSIGN_SMT = "11";// 11-待校验签约批量提交
	public static final String CTRL_STAT_WAIT_FSIGN_RET = "12";// 12-待校验签约批量返盘
	public static final String CTRL_STAT_WAIT_FBAT_SMT = "21";// 21-待批量提交
	public static final String CTRL_STAT_HOST_REQ_ERR = "22";// 22-请求核心失败
	public static final String CTRL_STAT_HOST_REQ_TIMEOUT = "23";// 23-请求核心超时
	public static final String CTRL_STAT_WAIT_HOST_RESULT = "31";// 31-待取核心结果
	public static final String CTRL_STAT_HOST_DEAL_FAIL = "32";// 核心文件处理异常
	public static final String CTRL_STAT_WAIT_RET_OTH = "41";// 41-待回盘
	public static final String CTRL_STAT_SUCCESS = "90";// 90-成功
	public static final String CTRL_STAT_FAIL = "91";// 91-失败

	// 交易状态
	public static final String POST_STAT_INIT = "00"; // 初始化
	public static final String POST_STAT_SUCC = "01"; // 成功
	public static final String POST_STAT_FAIL = "02"; // 失败
	public static final String POST_STAT_TIMEOUT = "03"; // 超时
	public static final String POST_STAT_REVS = "04"; // 冲正
	public static final String POST_STAT_NO = "N"; // 不过账

	// 通知标志
	public static final String NOTE_FLG_YES = "1";// 未通知
	public static final String NOTE_FLG_NO = "0";// 不通知
	public static final String NOTE_FLG_END = "2";// 已通知
}
