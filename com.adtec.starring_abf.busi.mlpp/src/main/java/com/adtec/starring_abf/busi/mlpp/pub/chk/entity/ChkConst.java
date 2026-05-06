package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

public class ChkConst {
	public static final String CHK_STAT_INIT = "00"; // 初始
	public static final String CHK_STAT_EQUAL = "11";// 一致
	public static final String CHK_STAT_MORE_ZERO = "10"; // 我多对方无
	public static final String CHK_STAT_ZERO_MORE = "01"; // 我无对方多

	public static final String CHK_STAT_NOT_EFFECT = "99"; // 无效对账状态
	public static final String DCT_TRAN_TP_USE = "1"; // 优惠核销
	public static final String DCT_TRAN_TP_REVS = "2"; // 优惠核销冲正
	public static final String CHK_DCT_TRAN_STAT_SUCC = "1"; // 成功

	public static final String DCT_BOOK_STAT_SUCC = "01"; // 成功
	public static final String DCT_BOOK_STAT_FAIL = "02"; // 失败

	public static final String ERR_STAT_INIT = "00"; // 初始
	public static final String ERR_STAT_SUCC = "01"; // 已处理成功
	public static final String ERR_STAT_FAIL = "02"; // 处理失败
	public static final String ERR_STAT_TIMEOUT = "03"; // 处理超时
	
	
	public static final String ERR_PROC_TP_NOT_DEAL = "9"; // 9-不处理
	public static final String ERR_PROC_TP_ALT_MOD_SUCC = "1"; //1-改模型状态为
	public static final String ERR_PROC_TP_HOST_REDO = "2"; // 2-补核心账
	public static final String ERR_PROC_TP_HOST_REV = "3"; // 3-冲核心账
	public static final String ERR_PROC_TP_MAN_DEAL = "4"; // 4-人工处理
	public static final String ERR_PROC_TP_ALT_MOD_FAIL = "5"; // 5-改模型状态为失败
	public static final String ERR_PROC_TP_RECV_REDO = "4"; // 6-补来帐
	public static final String ERR_PROC_TP_SND_REDO = "7"; //7-补往帐
	
	public static final String LOCK_STAT_NO = "N"; //未锁定
	public static final String LOCK_STAT_YES = "Y"; //已锁定
	
	public static final String BAT_TASK_TP_DK = "1"; //1-代收
	public static final String BAT_TASK_TP_DF = "2"; //2-代付
	
	public static final String BAT_CLR_TP_TMR = "1"; //次日统一清算
	public static final String BAT_CLR_TP_NOW = "1"; //本地单独清算
	


}
