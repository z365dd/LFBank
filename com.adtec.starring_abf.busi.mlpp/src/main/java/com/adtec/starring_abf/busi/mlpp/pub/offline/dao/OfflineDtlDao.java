package com.adtec.starring_abf.busi.mlpp.pub.offline.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineDtlDao
 * 功能说明: 脱机缴费明细表
 */
public class OfflineDtlDao {

	private static final String TABLE_NAME = "T_MLPP_OFFLINE_DTL";
	public static final String OPER_INST = "1";
	public static final String OPER_UPT = "2";
	public static final String OPER_DEL = "3";

	private static OfflineDtlDao inst = null;

	public static synchronized OfflineDtlDao getInstance() {

		if (inst == null) {
			inst = new OfflineDtlDao();
		}
		return inst;
	}

	/*
	 * get获取表记录
	 */
	public OfflineDtlDO getOfflineDtlDO(OfflineDtlDO whereOfflineDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
		map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPayNo())) {
			sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PAY_NO", whereOfflineDtlDO.getPayNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getName())) {
			sqlWhere.append(" AND NAME=#{WHERE_NAME,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_NAME", whereOfflineDtlDO.getName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPhoneNo())) {
			sqlWhere.append(" AND PHONE_NO=#{WHERE_PHONE_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PHONE_NO", whereOfflineDtlDO.getPhoneNo());
		}

		String sql = "SELECT * FROM " + TABLE_NAME + sqlWhere;

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		OfflineDtlDO offlineDtlDO = new OfflineDtlDO((Map<String, Object>) resList.get(1));
		return offlineDtlDO;
	}

	public OfflineDtlDO getOfflineDtlDOSer(OfflineDtlDO whereOfflineDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
		map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		sqlWhere.append(" AND SUB_SER=#{WHERE_SUB_SER,jdbcType=LONG} ");// 账单周期
		map.put("WHERE_SUB_SER", whereOfflineDtlDO.getSubSer());
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPayNo())) {
			sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PAY_NO", whereOfflineDtlDO.getPayNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getName())) {
			sqlWhere.append(" AND NAME=#{WHERE_NAME,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_NAME", whereOfflineDtlDO.getName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPhoneNo())) {
			sqlWhere.append(" AND PHONE_NO=#{WHERE_PHONE_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PHONE_NO", whereOfflineDtlDO.getPhoneNo());
		}

		String sql = "SELECT * FROM " + TABLE_NAME + sqlWhere;

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return null;
		}
		OfflineDtlDO offlineDtlDO = new OfflineDtlDO((Map<String, Object>) resList.get(1));
		return offlineDtlDO;
	}

	/*
	 * 单笔新增表记录
	 */
	public void insertOfflineDtl(OfflineDtlDO offlineDtlDO) {

		String logFile = PubUtil.getLogFile();

		Map<String, Object> map = new HashMap<>();
		StringBuffer sqlField = new StringBuffer();// 表字段
		StringBuffer sqlVaule = new StringBuffer();// 表字段的值
		String sql = "INSERT INTO " + TABLE_NAME + "( ";

		if (!StringTool.isNullOrEmpty(offlineDtlDO.getBusiNo())) {// 业务编号
			sqlField.append(" BUSI_NO,");
			sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
			map.put("BUSI_NO", offlineDtlDO.getBusiNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getBusiName())) {// 业务名称
			sqlField.append(" BUSI_NAME,");
			sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
			map.put("BUSI_NAME", offlineDtlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getBusiTp())) {// 业务类型
			sqlField.append(" BUSI_TP,");
			sqlVaule.append("#{BUSI_TP,jdbcType=VARCHAR},");
			map.put("BUSI_TP", offlineDtlDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getCrtDate())) {// 创建日期
			sqlField.append(" CRT_DATE,");
			sqlVaule.append("#{CRT_DATE,jdbcType=VARCHAR},");
			map.put("CRT_DATE", offlineDtlDO.getCrtDate());
		}

		if (!StringTool.isNullOrEmpty(offlineDtlDO.getProjName())) {// 收费名称
			sqlField.append(" PROJ_NAME,");
			sqlVaule.append("#{PROJ_NAME,jdbcType=VARCHAR},");
			map.put("PROJ_NAME", offlineDtlDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getOperStat())) {// 收费名称
			sqlField.append(" OPER_STAT,");
			sqlVaule.append("#{OPER_STAT,jdbcType=VARCHAR},");
			map.put("OPER_STAT", offlineDtlDO.getOperStat());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getProjTp())) {
			sqlField.append(" PROJ_TP,");
			sqlVaule.append("#{PROJ_TP,jdbcType=VARCHAR},");
			map.put("PROJ_TP", offlineDtlDO.getProjTp());
		}
		sqlField.append(" SUB_SER,"); // 子序号
		sqlVaule.append("#{SUB_SER,jdbcType=LONG},");
		map.put("SUB_SER", offlineDtlDO.getSubSer());
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getOweMonth())) {// 账单周期
			sqlField.append(" OWE_MONTH,");
			sqlVaule.append("#{OWE_MONTH,jdbcType=VARCHAR},");
			map.put("OWE_MONTH", offlineDtlDO.getOweMonth());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getStat())) {// 00-待缴费01-已缴费02-缴费异常03-部分退费04-全额退费
			sqlField.append(" STAT,");
			sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
			map.put("STAT", offlineDtlDO.getStat());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getPlatDate())) {// 平台日期
			sqlField.append(" PLAT_DATE,");
			sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
			map.put("PLAT_DATE", offlineDtlDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getPlatSeq())) {// 平台流水
			sqlField.append(" PLAT_SEQ,");
			sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
			map.put("PLAT_SEQ", offlineDtlDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getChnlNo())) {// 渠道号
			sqlField.append(" CHNL_NO,");
			sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
			map.put("CHNL_NO", offlineDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getPayNo())) {// 缴费号
			sqlField.append(" PAY_NO,");
			sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
			map.put("PAY_NO", offlineDtlDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getName())) {// 名称
			sqlField.append(" NAME,");
			sqlVaule.append("#{NAME,jdbcType=VARCHAR},");
			map.put("NAME", offlineDtlDO.getName());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getPhoneNo())) {// 手机号码
			sqlField.append(" PHONE_NO,");
			sqlVaule.append("#{PHONE_NO,jdbcType=VARCHAR},");
			map.put("PHONE_NO", offlineDtlDO.getPhoneNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getAddr())) {// 地址
			sqlField.append(" ADDR,");
			sqlVaule.append("#{ADDR,jdbcType=VARCHAR},");
			map.put("ADDR", offlineDtlDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getCommunity())) {// 小区名称
			sqlField.append(" COMMUNITY,");
			sqlVaule.append("#{COMMUNITY,jdbcType=VARCHAR},");
			map.put("COMMUNITY", offlineDtlDO.getCommunity());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getBuidNo())) {// 楼号
			sqlField.append(" BUID_NO,");
			sqlVaule.append("#{BUID_NO,jdbcType=VARCHAR},");
			map.put("BUID_NO", offlineDtlDO.getBuidNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getUnitNo())) {// 单元编号
			sqlField.append(" UNIT_NO,");
			sqlVaule.append("#{UNIT_NO,jdbcType=VARCHAR},");
			map.put("UNIT_NO", offlineDtlDO.getUnitNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getRoomNo())) {// 房间编号
			sqlField.append(" ROOM_NO,");
			sqlVaule.append("#{ROOM_NO,jdbcType=VARCHAR},");
			map.put("ROOM_NO", offlineDtlDO.getRoomNo());
		}
		sqlField.append(" TOT_AREA,"); // 总面积
		sqlVaule.append("#{TOT_AREA,jdbcType=DOUBLE},");
		map.put("TOT_AREA", offlineDtlDO.getTotArea());
		sqlField.append(" UNIT_PRICE,"); // 单价
		sqlVaule.append("#{UNIT_PRICE,jdbcType=DOUBLE},");
		map.put("UNIT_PRICE", offlineDtlDO.getUnitPrice());
		sqlField.append(" USE_NUM,"); // 使用数量
		sqlVaule.append("#{USE_NUM,jdbcType=LONG},");
		map.put("USE_NUM", offlineDtlDO.getUseNum());
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getCertTp())) {// 证件类型
			sqlField.append(" CERT_TP,");
			sqlVaule.append("#{CERT_TP,jdbcType=VARCHAR},");
			map.put("CERT_TP", offlineDtlDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getCertNo())) {// 证件号码
			sqlField.append(" CERT_NO,");
			sqlVaule.append("#{CERT_NO,jdbcType=VARCHAR},");
			map.put("CERT_NO", offlineDtlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getStuId())) {// 学号
			sqlField.append(" STU_ID,");
			sqlVaule.append("#{STU_ID,jdbcType=VARCHAR},");
			map.put("STU_ID", offlineDtlDO.getStuId());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getStuClass())) {// 班级
			sqlField.append(" STU_CLASS,");
			sqlVaule.append("#{STU_CLASS,jdbcType=VARCHAR},");
			map.put("STU_CLASS", offlineDtlDO.getStuClass());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getCollege())) {// 学院
			sqlField.append(" COLLEGE,");
			sqlVaule.append("#{COLLEGE,jdbcType=VARCHAR},");
			map.put("COLLEGE", offlineDtlDO.getCollege());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getSchool())) {// 学校
			sqlField.append(" SCHOOL,");
			sqlVaule.append("#{SCHOOL,jdbcType=VARCHAR},");
			map.put("SCHOOL", offlineDtlDO.getSchool());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getMajor())) {// 专业
			sqlField.append(" MAJOR,");
			sqlVaule.append("#{MAJOR,jdbcType=VARCHAR},");
			map.put("MAJOR", offlineDtlDO.getMajor());
		}
		sqlField.append(" TOT_AMT,"); // 总金额
		sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
		map.put("TOT_AMT", offlineDtlDO.getTotAmt());
		sqlField.append(" DCT_AMT,"); // 优惠金额
		sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
		map.put("DCT_AMT", offlineDtlDO.getDctAmt());
		sqlField.append(" DCT_QTA,"); // 优惠额度
		sqlVaule.append("#{DCT_QTA,jdbcType=DOUBLE},");
		map.put("DCT_QTA", offlineDtlDO.getDctQta());
		sqlField.append(" PRCTL_AMT,"); // 实际金额
		sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
		map.put("PRCTL_AMT", offlineDtlDO.getPrctlAmt());
		sqlField.append(" FEE_AMT,"); // 手续费金额
		sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
		map.put("FEE_AMT", offlineDtlDO.getFeeAmt());
		sqlField.append(" LATE_FEE_AMT,"); // 滞纳金金额
		sqlVaule.append("#{LATE_FEE_AMT,jdbcType=DOUBLE},");
		map.put("LATE_FEE_AMT", offlineDtlDO.getLateFeeAmt());
		sqlField.append(" RFND_AMT,"); // 退款金额
		sqlVaule.append("#{RFND_AMT,jdbcType=DOUBLE},");
		map.put("RFND_AMT", offlineDtlDO.getRfndAmt());
		sqlField.append(" STR_DATE,"); // 缴费开始日期
		sqlVaule.append("#{STR_DATE,jdbcType=VARCHAR},");
		map.put("STR_DATE", offlineDtlDO.getStrDate());
		sqlField.append(" END_DATE,"); // 缴费截止日期
		sqlVaule.append("#{END_DATE,jdbcType=VARCHAR},");
		map.put("END_DATE", offlineDtlDO.getEndDate());
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getTlrNo())) {// 柜员号
			sqlField.append(" TLR_NO,");
			sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
			map.put("TLR_NO", offlineDtlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getBrch())) {// 机构
			sqlField.append(" BRCH,");
			sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
			map.put("BRCH", offlineDtlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getClrDate())) {// 清算日期
			sqlField.append(" CLR_DATE,");
			sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
			map.put("CLR_DATE", offlineDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getClrFlg())) {// Y-已清算N-未清算
			sqlField.append(" CLR_FLG,");
			sqlVaule.append("#{CLR_FLG,jdbcType=VARCHAR},");
			map.put("CLR_FLG", offlineDtlDO.getClrFlg());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getLockStat())) {// N-未锁定Y-锁定
			sqlField.append(" LOCK_STAT,");
			sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
			map.put("LOCK_STAT", offlineDtlDO.getLockStat());
		}
		sqlField.append(" PROC_NUM,"); // 处理数量
		sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
		map.put("PROC_NUM", offlineDtlDO.getProcNum());
		sqlField.append(" LAST_UPT_TIME,");
		sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getRetCode())) {// 返回代码
			sqlField.append(" RET_CODE,");
			sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
			map.put("RET_CODE", offlineDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getRetMsg())) {// 返回信息
			sqlField.append(" RET_MSG,");
			sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
			map.put("RET_MSG", offlineDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getFileName())) {// 返回信息
			sqlField.append(" FILE_NAME,");
			sqlVaule.append("#{FILE_NAME,jdbcType=VARCHAR},");
			map.put("FILE_NAME", offlineDtlDO.getFileName());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getShortRmrk())) {// 短备注
			sqlField.append(" SHORT_RMRK,");
			sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
			map.put("SHORT_RMRK", offlineDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getMidRmrk())) {// 中备注
			sqlField.append(" MID_RMRK,");
			sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
			map.put("MID_RMRK", offlineDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getLongRmrk())) {// 长备注
			sqlField.append(" LONG_RMRK,");
			sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
			map.put("LONG_RMRK", offlineDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(offlineDtlDO.getDac())) {// DAC
			sqlField.append(" DAC,");
			sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
			map.put("DAC", offlineDtlDO.getDac());
		}

		if (sqlField.length() == 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "offlineDtlDO不能全为空");
		}
		sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
				+ sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
		try {
			DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, offlineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			if ("23000".equals(sqlStat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "违反唯一索引");
			} else {
				throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e.getMessage());
			}
		}
	}

	/**
	 * 更新表记录
	 * 
	 * @param uptOfflineDtlDO
	 * @param whereOfflineDtlDO
	 * @return
	 */
	public int updateOfflineDtl(OfflineDtlDO uptOfflineDtlDO, OfflineDtlDO whereOfflineDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		StringBuffer sqlUpdate = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
		map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		sqlWhere.append(" AND SUB_SER=#{WHERE_SUB_SER,jdbcType=LONG} ");// 账单周期
		map.put("WHERE_SUB_SER", whereOfflineDtlDO.getSubSer());
		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getBusiName())) { // 业务名称
			sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
			map.put("BUSI_NAME", uptOfflineDtlDO.getBusiName());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getBusiTp())) { // 业务类型
			sqlUpdate.append(", BUSI_TP=#{BUSI_TP,jdbcType=VARCHAR}");
			map.put("BUSI_TP", uptOfflineDtlDO.getBusiTp());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getCrtDate())) { // 创建日期
			sqlUpdate.append(", CRT_DATE=#{CRT_DATE,jdbcType=VARCHAR}");
			map.put("CRT_DATE", uptOfflineDtlDO.getCrtDate());
		}

		if (uptOfflineDtlDO.getSubSer() > 0) {// 子序号
			sqlUpdate.append(", SUB_SER=#{SUB_SER,jdbcType=LONG}");
			map.put("SUB_SER", uptOfflineDtlDO.getSubSer());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getStat())) { // 00-待缴费01-已缴费02-缴费异常03-部分退费04-全额退费
			sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
			map.put("STAT", uptOfflineDtlDO.getStat());
		}
		//0-现金
		//1-转账
		//2-微信
		//3-支付宝
		//4-pos
		//5-本行卡支付
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getPayTp())) { // 缴费方式
			sqlUpdate.append(", PAY_TP=#{PAY_TP,jdbcType=VARCHAR}");
			map.put("PAY_TP", uptOfflineDtlDO.getPayTp());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getPlatDate())) { // 平台日期
			sqlUpdate.append(", PLAT_DATE=#{PLAT_DATE,jdbcType=VARCHAR}");
			map.put("PLAT_DATE", uptOfflineDtlDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getPlatSeq())) { // 平台流水
			sqlUpdate.append(", PLAT_SEQ=#{PLAT_SEQ,jdbcType=VARCHAR}");
			map.put("PLAT_SEQ", uptOfflineDtlDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getChnlNo())) { // 渠道号
			sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
			map.put("CHNL_NO", uptOfflineDtlDO.getChnlNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getName())) { // 名称
			sqlUpdate.append(", NAME=#{NAME,jdbcType=VARCHAR}");
			map.put("NAME", uptOfflineDtlDO.getName());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getPhoneNo())) { // 手机号码
			sqlUpdate.append(", PHONE_NO=#{PHONE_NO,jdbcType=VARCHAR}");
			map.put("PHONE_NO", uptOfflineDtlDO.getPhoneNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getAddr())) { // 地址
			sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
			map.put("ADDR", uptOfflineDtlDO.getAddr());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getCommunity())) { // 小区名称
			sqlUpdate.append(", COMMUNITY=#{COMMUNITY,jdbcType=VARCHAR}");
			map.put("COMMUNITY", uptOfflineDtlDO.getCommunity());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getBuidNo())) { // 楼号
			sqlUpdate.append(", BUID_NO=#{BUID_NO,jdbcType=VARCHAR}");
			map.put("BUID_NO", uptOfflineDtlDO.getBuidNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getUnitNo())) { // 单元编号
			sqlUpdate.append(", UNIT_NO=#{UNIT_NO,jdbcType=VARCHAR}");
			map.put("UNIT_NO", uptOfflineDtlDO.getUnitNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getRoomNo())) { // 房间编号
			sqlUpdate.append(", ROOM_NO=#{ROOM_NO,jdbcType=VARCHAR}");
			map.put("ROOM_NO", uptOfflineDtlDO.getRoomNo());
		}
		if (uptOfflineDtlDO.getTotArea() > 0.001) {// 总面积
			sqlUpdate.append(", TOT_AREA=#{TOT_AREA,jdbcType=DOUBLE}");
			map.put("TOT_AREA", uptOfflineDtlDO.getTotArea());
		}
		if (uptOfflineDtlDO.getUnitPrice() > 0.001) {// 单价
			sqlUpdate.append(", UNIT_PRICE=#{UNIT_PRICE,jdbcType=DOUBLE}");
			map.put("UNIT_PRICE", uptOfflineDtlDO.getUnitPrice());
		}
		if (uptOfflineDtlDO.getUseNum() > 0) {// 使用数量
			sqlUpdate.append(", USE_NUM=#{USE_NUM,jdbcType=LONG}");
			map.put("USE_NUM", uptOfflineDtlDO.getUseNum());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getCertTp())) { // 证件类型
			sqlUpdate.append(", CERT_TP=#{CERT_TP,jdbcType=VARCHAR}");
			map.put("CERT_TP", uptOfflineDtlDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getCertNo())) { // 证件号码
			sqlUpdate.append(", CERT_NO=#{CERT_NO,jdbcType=VARCHAR}");
			map.put("CERT_NO", uptOfflineDtlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getStuId())) { // 学号
			sqlUpdate.append(", STU_ID=#{STU_ID,jdbcType=VARCHAR}");
			map.put("STU_ID", uptOfflineDtlDO.getStuId());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getStuClass())) { // 班级
			sqlUpdate.append(", STU_CLASS=#{STU_CLASS,jdbcType=VARCHAR}");
			map.put("STU_CLASS", uptOfflineDtlDO.getStuClass());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getCollege())) { // 学院
			sqlUpdate.append(", COLLEGE=#{COLLEGE,jdbcType=VARCHAR}");
			map.put("COLLEGE", uptOfflineDtlDO.getCollege());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getSchool())) { // 学校
			sqlUpdate.append(", SCHOOL=#{SCHOOL,jdbcType=VARCHAR}");
			map.put("SCHOOL", uptOfflineDtlDO.getSchool());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getMajor())) { // 专业
			sqlUpdate.append(", MAJOR=#{MAJOR,jdbcType=VARCHAR}");
			map.put("MAJOR", uptOfflineDtlDO.getMajor());
		}
		if (uptOfflineDtlDO.getTotAmt() > 0.001) {// 总金额
			sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
			map.put("TOT_AMT", uptOfflineDtlDO.getTotAmt());
		}
		if (uptOfflineDtlDO.getDctAmt() > 0.001) {// 优惠金额
			sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
			map.put("DCT_AMT", uptOfflineDtlDO.getDctAmt());
		}
		if (uptOfflineDtlDO.getDctQta() > 0.001) {// 优惠额度
			sqlUpdate.append(", DCT_QTA=#{DCT_QTA,jdbcType=DOUBLE}");
			map.put("DCT_QTA", uptOfflineDtlDO.getDctQta());
		}
		if (uptOfflineDtlDO.getPrctlAmt() > 0.001) {// 实际金额
			sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
			map.put("PRCTL_AMT", uptOfflineDtlDO.getPrctlAmt());
		}
		if (uptOfflineDtlDO.getFeeAmt() > 0.001) {// 手续费金额
			sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
			map.put("FEE_AMT", uptOfflineDtlDO.getFeeAmt());
		}
		if (uptOfflineDtlDO.getLateFeeAmt() > 0.001) {// 滞纳金金额
			sqlUpdate.append(", LATE_FEE_AMT=#{LATE_FEE_AMT,jdbcType=DOUBLE}");
			map.put("LATE_FEE_AMT", uptOfflineDtlDO.getLateFeeAmt());
		}
		if (uptOfflineDtlDO.getRfndAmt() > 0.001) {// 退款金额
			sqlUpdate.append(", RFND_AMT=#{RFND_AMT,jdbcType=DOUBLE}");
			map.put("RFND_AMT", uptOfflineDtlDO.getRfndAmt());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getRfndDate())) {// 退款日期
			sqlUpdate.append(", RFND_DATE=#{RFND_DATE,jdbcType=VARCHAR}");
			map.put("RFND_DATE", uptOfflineDtlDO.getRfndDate());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getRfndPlatSeq())) {// 退款流水
			sqlUpdate.append(", RFND_PLAT_SEQ=#{RFND_PLAT_SEQ,jdbcType=VARCHAR}");
			map.put("RFND_PLAT_SEQ", uptOfflineDtlDO.getRfndPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getTlrNo())) { // 柜员号
			sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
			map.put("TLR_NO", uptOfflineDtlDO.getTlrNo());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getBrch())) { // 机构
			sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
			map.put("BRCH", uptOfflineDtlDO.getBrch());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getClrDate())) { // 清算日期
			sqlUpdate.append(", CLR_DATE=#{CLR_DATE,jdbcType=VARCHAR}");
			map.put("CLR_DATE", uptOfflineDtlDO.getClrDate());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getClrFlg())) { // Y-已清算N-未清算
			sqlUpdate.append(", CLR_FLG=#{CLR_FLG,jdbcType=VARCHAR}");
			map.put("CLR_FLG", uptOfflineDtlDO.getClrFlg());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getLockStat())) { // N-未锁定Y-锁定
			sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
			map.put("LOCK_STAT", uptOfflineDtlDO.getLockStat());
		}
		if (uptOfflineDtlDO.getProcNum() > 0) {// 处理数量
			sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
			map.put("PROC_NUM", uptOfflineDtlDO.getProcNum());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getRetCode())) { // 返回代码
			sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
			map.put("RET_CODE", uptOfflineDtlDO.getRetCode());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getRetMsg())) { // 返回信息
			sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
			map.put("RET_MSG", uptOfflineDtlDO.getRetMsg());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getShortRmrk())) { // 短备注
			sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
			map.put("SHORT_RMRK", uptOfflineDtlDO.getShortRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getMidRmrk())) { // 中备注
			sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
			map.put("MID_RMRK", uptOfflineDtlDO.getMidRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getLongRmrk())) { // 长备注
			sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
			map.put("LONG_RMRK", uptOfflineDtlDO.getLongRmrk());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getDac())) { // DAC
			sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
			map.put("DAC", uptOfflineDtlDO.getDac());
		}
		if (!StringTool.isNullOrEmpty(uptOfflineDtlDO.getOperStat())) { // DAC
			sqlUpdate.append(", OPER_STAT=#{OPER_STAT,jdbcType=VARCHAR}");
			map.put("OPER_STAT", uptOfflineDtlDO.getOperStat());
		}
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			TrcLog.info(logFile, uptOfflineDtlDO.toString());
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_UPDATE, e, TABLE_NAME + "更新失败");
		}
		int iRet = (int) resList.get(0);
		TrcLog.info(logFile, "更新表记录[" + iRet + "]条");
		if (iRet == 0) {
			TrcLog.error(logFile, "表无对应记录");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, TABLE_NAME + "无对应记录");
		}
		return iRet;
	}

	/*
	 * list获取表记录
	 */
	public List<OfflineDtlDO> listOfflineDtlDO(OfflineDtlDO whereOfflineDtlDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPlatDate())) {
			sqlWhere.append(" AND PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_PLAT_DATE", whereOfflineDtlDO.getPlatDate());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPlatSeq())) {
			sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");
			map.put("WHERE_PLAT_SEQ", whereOfflineDtlDO.getPlatSeq());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		}
		if (whereOfflineDtlDO.getSubSer() > 0) {
			sqlWhere.append(" AND SUB_SER =#{WHERE_SUB_SER,jdbcType=LONG} ");
			map.put("WHERE_SUB_SER", whereOfflineDtlDO.getSubSer());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getName())) {
			sqlWhere.append(" AND NAME=#{WHERE_NAME,jdbcType=VARCHAR} ");// 名称
			map.put("WHERE_NAME", whereOfflineDtlDO.getName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPayNo())) {
			sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PAY_NO", whereOfflineDtlDO.getPayNo());
		}

		//查询手机号或者备用手机号
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPhoneNo())) {
			sqlWhere.append(" AND ( PHONE_NO=#{WHERE_PHONE_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PHONE_NO", whereOfflineDtlDO.getPhoneNo());
			sqlWhere.append(" OR OTH_PHONE_NO=#{WHERE_OTH_PHONE_NO,jdbcType=VARCHAR} )");// 缴费号
			map.put("WHERE_OTH_PHONE_NO", whereOfflineDtlDO.getPhoneNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStat()) && !"AA".equals(whereOfflineDtlDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 状态
			map.put("WHERE_STAT", whereOfflineDtlDO.getStat());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStuClass())) {
			sqlWhere.append(" AND STU_CLASS=#{WHERE_STU_CLASS,jdbcType=VARCHAR} ");
			map.put("WHERE_STU_CLASS", whereOfflineDtlDO.getStuClass());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStuId())) {
			sqlWhere.append(" AND STU_ID=#{WHERE_STU_ID,jdbcType=VARCHAR} ");
			map.put("WHERE_STU_ID", whereOfflineDtlDO.getStuId());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCollege())) {
			sqlWhere.append(" AND COLLEGE=#{WHERE_COLLEGE,jdbcType=VARCHAR} ");
			map.put("WHERE_COLLEGE", whereOfflineDtlDO.getCollege());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getSchool())) {
			sqlWhere.append(" AND SCHOOL=#{WHERE_SCHOOL,jdbcType=VARCHAR} ");//
			map.put("WHERE_SCHOOL", whereOfflineDtlDO.getSchool());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getMajor())) {
			sqlWhere.append(" AND MAJOR=#{WHERE_MAJOR,jdbcType=VARCHAR} ");
			map.put("WHERE_MAJOR", whereOfflineDtlDO.getMajor());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getGrade())) {
			sqlWhere.append(" AND GRADE=#{WHERE_GRADE,jdbcType=VARCHAR} ");
			map.put("WHERE_GRADE", whereOfflineDtlDO.getGrade());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCarNo())) {
			sqlWhere.append(" AND CAR_NO=#{WHERE_CAR_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_CAR_NO", whereOfflineDtlDO.getCarNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCertNo())) {
			sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_CERT_NO", whereOfflineDtlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCertTp())) {
			sqlWhere.append(" AND CERT_TP=#{WHERE_CERT_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_CERT_TP", whereOfflineDtlDO.getCertTp());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getEnrollYear())) {
			sqlWhere.append(" AND ENROLL_YEAR=#{WHERE_ENROLL_YEAR,jdbcType=VARCHAR} ");
			map.put("WHERE_ENROLL_YEAR", whereOfflineDtlDO.getEnrollYear());
		}
		if (whereOfflineDtlDO.getTotAmt() > 0.001) {
			sqlWhere.append(" AND TOT_AMT=#{WHERE_TOT_AMT,jdbcType=DOUBLE} ");
			map.put("WHERE_TOT_AMT", whereOfflineDtlDO.getTotAmt());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getAddr())) {
			sqlWhere.append(" AND ADDR like#{WHERE_ADDR,jdbcType=VARCHAR} ");
			map.put("WHERE_ADDR", "%" + whereOfflineDtlDO.getAddr() + "%");
		}
		if(!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStrDate())){
			sqlWhere.append(" AND STR_DATE <=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_STR_DATE", whereOfflineDtlDO.getStrDate() );
		}
		if(!StringTool.isNullOrEmpty(whereOfflineDtlDO.getEndDate())){
			sqlWhere.append(" AND END_DATE >=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
			map.put("WHERE_END_DATE", whereOfflineDtlDO.getEndDate() );
		}

		sqlWhere.append(" ORDER BY LAST_UPT_TIME DESC");

		String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineDtlDO> offlineDtlDOList = new ArrayList<OfflineDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineDtlDOList.add(new OfflineDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineDtlDOList;
	}




	public List<OfflineDtlDO> listOfflineDtlDOPage(OfflineDtlDO whereOfflineDtlDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		}
		if (whereOfflineDtlDO.getSubSer() > 0) {
			sqlWhere.append(" AND SUB_SER =#{WHERE_SUB_SER,jdbcType=LONG} ");
			map.put("WHERE_SUB_SER", whereOfflineDtlDO.getSubSer());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getName())) {
			sqlWhere.append(" AND NAME=#{WHERE_NAME,jdbcType=VARCHAR} ");// 名称
			map.put("WHERE_NAME", whereOfflineDtlDO.getName());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPayNo())) {
			sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PAY_NO", whereOfflineDtlDO.getPayNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPhoneNo())) {
			sqlWhere.append(" AND PHONE_NO=#{WHERE_PHONE_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PHONE_NO", whereOfflineDtlDO.getPhoneNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStat()) && !"AA".equals(whereOfflineDtlDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 状态
			map.put("WHERE_STAT", whereOfflineDtlDO.getStat());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStuClass())) {
			sqlWhere.append(" AND STU_CLASS=#{WHERE_STU_CLASS,jdbcType=VARCHAR} ");
			map.put("WHERE_STU_CLASS", whereOfflineDtlDO.getStuClass());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStuId())) {
			sqlWhere.append(" AND STU_ID=#{WHERE_STU_ID,jdbcType=VARCHAR} ");
			map.put("WHERE_STU_ID", whereOfflineDtlDO.getStuId());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCollege())) {
			sqlWhere.append(" AND COLLEGE=#{WHERE_COLLEGE,jdbcType=VARCHAR} ");
			map.put("WHERE_COLLEGE", whereOfflineDtlDO.getCollege());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getSchool())) {
			sqlWhere.append(" AND SCHOOL=#{WHERE_SCHOOL,jdbcType=VARCHAR} ");//
			map.put("WHERE_SCHOOL", whereOfflineDtlDO.getSchool());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getMajor())) {
			sqlWhere.append(" AND MAJOR=#{WHERE_MAJOR,jdbcType=VARCHAR} ");
			map.put("WHERE_MAJOR", whereOfflineDtlDO.getMajor());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getGrade())) {
			sqlWhere.append(" AND GRADE=#{WHERE_GRADE,jdbcType=VARCHAR} ");
			map.put("WHERE_GRADE", whereOfflineDtlDO.getGrade());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCarNo())) {
			sqlWhere.append(" AND CAR_NO=#{WHERE_CAR_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_CAR_NO", whereOfflineDtlDO.getCarNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCertNo())) {
			sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_CERT_NO", whereOfflineDtlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCertTp())) {
			sqlWhere.append(" AND CERT_TP=#{WHERE_CERT_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_CERT_TP", whereOfflineDtlDO.getCertTp());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getEnrollYear())) {
			sqlWhere.append(" AND ENROLL_YEAR=#{WHERE_ENROLL_YEAR,jdbcType=VARCHAR} ");
			map.put("WHERE_ENROLL_YEAR", whereOfflineDtlDO.getEnrollYear());
		}
		if (whereOfflineDtlDO.getTotAmt() > 0.001) {
			sqlWhere.append(" AND TOT_AMT=#{WHERE_TOT_AMT,jdbcType=DOUBLE} ");
			map.put("WHERE_TOT_AMT", whereOfflineDtlDO.getTotAmt());
		}

		if (whereOfflineDtlDO.getDctAmt() > 0.001) {
			sqlWhere.append(" AND DCT_AMT=#{WHERE_DCT_AMT,jdbcType=DOUBLE} ");
			map.put("WHERE_DCT_AMT", whereOfflineDtlDO.getDctAmt());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getAddr())) {
			sqlWhere.append(" AND ADDR like#{WHERE_ADDR,jdbcType=VARCHAR} ");
			map.put("WHERE_ADDR", "%" + whereOfflineDtlDO.getAddr() + "%");
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getRetMsg())) {
			String dateStr = whereOfflineDtlDO.getRetMsg();
			String[] split = dateStr.split("\\|");
			if (!StringTool.isNullOrEmpty(split[0])) {
				sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
				map.put("WHERE_STR_DATE", split[0]);
			}
			if (!StringTool.isNullOrEmpty(split[1].trim())) {
				sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
				map.put("WHERE_END_DATE", split[1]);
			}
		}

		sqlWhere.append(" ORDER BY CRT_DATE DESC, PROJ_NAME, SUB_SER ASC");

		String sql = String.format("SELECT * FROM %s %s ", TABLE_NAME, sqlWhere.toString());

		List<Object> resList = null;
		try {
			int reqRecNum = (int) AppHeadUtil.getReqRecNum();
			int strRecSer = (int) AppHeadUtil.getStrRecSer();
			int start = (strRecSer - 1) * reqRecNum + 1;
			int end = start + reqRecNum - 1;
			resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineDtlDO> offlineDtlDOList = new ArrayList<OfflineDtlDO>();
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return offlineDtlDOList;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			offlineDtlDOList.add(new OfflineDtlDO((Map<String, Object>) resList.get(iNum + 1)));
		}
		return offlineDtlDOList;
	}

	public Map<String, Object> getTotDtl(OfflineDtlDO whereOfflineDtlDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		}
		if (whereOfflineDtlDO.getSubSer() > 0) {
			sqlWhere.append(" AND SUB_SER =#{WHERE_SUB_SER,jdbcType=LONG} ");
			map.put("WHERE_SUB_SER", whereOfflineDtlDO.getSubSer());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getName())) {
			sqlWhere.append(" AND NAME=#{WHERE_NAME,jdbcType=VARCHAR} ");// 名称
			map.put("WHERE_NAME", whereOfflineDtlDO.getName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPayNo())) {
			sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
			map.put("WHERE_PAY_NO", whereOfflineDtlDO.getPayNo());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStat()) && !"AA".equals(whereOfflineDtlDO.getStat())) {
			sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 状态
			map.put("WHERE_STAT", whereOfflineDtlDO.getStat());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPhoneNo())) {
			sqlWhere.append(" AND PHONE_NO=#{WHERE_PHONE_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_PHONE_NO", whereOfflineDtlDO.getPhoneNo());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStuClass())) {
			sqlWhere.append(" AND STU_CLASS=#{WHERE_STU_CLASS,jdbcType=VARCHAR} ");
			map.put("WHERE_STU_CLASS", whereOfflineDtlDO.getStuClass());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStuId())) {
			sqlWhere.append(" AND STU_ID=#{WHERE_STU_ID,jdbcType=VARCHAR} ");
			map.put("WHERE_STU_ID", whereOfflineDtlDO.getStuId());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCollege())) {
			sqlWhere.append(" AND COLLEGE=#{WHERE_COLLEGE,jdbcType=VARCHAR} ");
			map.put("WHERE_COLLEGE", whereOfflineDtlDO.getCollege());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getSchool())) {
			sqlWhere.append(" AND SCHOOL=#{WHERE_SCHOOL,jdbcType=VARCHAR} ");//
			map.put("WHERE_SCHOOL", whereOfflineDtlDO.getSchool());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getMajor())) {
			sqlWhere.append(" AND MAJOR=#{WHERE_MAJOR,jdbcType=VARCHAR} ");
			map.put("WHERE_MAJOR", whereOfflineDtlDO.getMajor());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getGrade())) {
			sqlWhere.append(" AND GRADE=#{WHERE_GRADE,jdbcType=VARCHAR} ");
			map.put("WHERE_GRADE", whereOfflineDtlDO.getGrade());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCarNo())) {
			sqlWhere.append(" AND CAR_NO=#{WHERE_CAR_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_CAR_NO", whereOfflineDtlDO.getCarNo());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCertNo())) {
			sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
			map.put("WHERE_CERT_NO", whereOfflineDtlDO.getCertNo());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getCertTp())) {
			sqlWhere.append(" AND CERT_TP=#{WHERE_CERT_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_CERT_TP", whereOfflineDtlDO.getCertTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getEnrollYear())) {
			sqlWhere.append(" AND ENROLL_YEAR=#{WHERE_ENROLL_YEAR,jdbcType=VARCHAR} ");
			map.put("WHERE_ENROLL_YEAR", whereOfflineDtlDO.getEnrollYear());
		}
		if (LppsUtils.compareZeroAmt(whereOfflineDtlDO.getTotAmt()) > 0) {
			sqlWhere.append(" AND TOT_AMT=#{WHERE_TOT_AMT,jdbcType=DOUBLE} ");
			map.put("WHERE_TOT_AMT", whereOfflineDtlDO.getTotAmt());
		}

		if (LppsUtils.compareZeroAmt(whereOfflineDtlDO.getDctAmt()) > 0) {
			sqlWhere.append(" AND DCT_AMT=#{WHERE_DCT_AMT,jdbcType=DOUBLE} ");
			map.put("WHERE_DCT_AMT", whereOfflineDtlDO.getDctAmt());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getAddr())) {
			sqlWhere.append(" AND ADDR like#{WHERE_ADDR,jdbcType=VARCHAR} ");
			map.put("WHERE_ADDR", "%" + whereOfflineDtlDO.getAddr() + "%");
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getRetMsg())) {
			String dateStr = whereOfflineDtlDO.getRetMsg();
			String[] split = dateStr.split("\\|");
			if (!StringTool.isNullOrEmpty(split[0])) {
				sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
				map.put("WHERE_STR_DATE", split[0]);
			}
			if (!StringTool.isNullOrEmpty(split[1].trim())) {
				sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
				map.put("WHERE_END_DATE", split[1]);
			}
		}

		String sql = String.format(
				"SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT,SUM(PRCTL_AMT) AS TOT_PRCTL_AMT, "
						+ "SUM(CASE WHEN STAT ='01' THEN TOT_AMT ELSE 0 END) AS SUCC_TOT_AMT ,"
						+ "SUM(CASE WHEN STAT ='01' THEN 1 ELSE 0 END) AS SUCC_TOT_NUM ,"
						+ "SUM(CASE WHEN STAT ='01' THEN PRCTL_AMT ELSE 0 END) AS SUCC_PRCTL_AMT ,"
						+ "SUM(CASE WHEN STAT !='01' THEN TOT_AMT ELSE 0 END) AS FAIL_TOT_AMT ,"
						+ "SUM(CASE WHEN STAT !='01' THEN PRCTL_AMT ELSE 0 END) AS FAIL_PRCTL_AMT ,"
						+ "SUM(CASE WHEN STAT !='01' THEN 1 ELSE 0 END) AS FAIL_TOT_NUM  FROM %s %s ",
				TABLE_NAME, sqlWhere.toString());

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return null;
		}
		Map<String, Object> object = (Map<String, Object>) resList.get(1);
		return object;
	}

	/*
	 * list获取表记录
	 */
	public int deleteOfflineDtlDO(OfflineDtlDO whereOfflineDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
		map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());

		sqlWhere.append(" AND SUB_SER=#{WHERE_SUB_SER,jdbcType=LONG} ");// 账单周期
		map.put("WHERE_SUB_SER", whereOfflineDtlDO.getSubSer());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineDtlDO> offlineDtlDOList = new ArrayList<OfflineDtlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	/**
	 * 删除导入文件名已导入的数据
	 * 
	 * @param whereOfflineDtlDO
	 * @return
	 */
	public int deleteBatOfflineDtl(OfflineDtlDO whereOfflineDtlDO) {
		String logFile = PubUtil.getLogFile();
		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
		map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());

		// 为了防止意外，加个状态条件
		sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 文件名（每次的文件名都不一样）
		map.put("WHERE_STAT", OfflineDtlDO.STAT_WAIT_PAY);

		sqlWhere.append(" AND FILE_NAME=#{WHERE_FILE_NAME,jdbcType=VARCHAR} ");// 文件名（每次的文件名都不一样）
		map.put("WHERE_FILE_NAME", whereOfflineDtlDO.getFileName());

		String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		List<OfflineDtlDO> offlineDtlDOList = new ArrayList<OfflineDtlDO>();
		int rec = (int) resList.get(0);
		return rec;
	}

	public List<Map<String, Object>> countOfflineDtl(OfflineDtlDO whereOfflineDtlDO) {
		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjName())) {
			sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
			map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getOweMonth())) {
			sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getPlatDate())) {
			sqlWhere.append(" AND PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_PLAT_DATE", whereOfflineDtlDO.getPlatDate());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getFileName())) {
			sqlWhere.append(" AND FILE_NAME=#{WHERE_FILE_NAME,jdbcType=VARCHAR} ");// 账单周期
			map.put("WHERE_FILE_NAME", whereOfflineDtlDO.getFileName());
		}

		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getStrDate())) {
			sqlWhere.append(" AND STR_DATE>=#{WHERE_STR_MONTH,jdbcType=VARCHAR} ");// 缴费开始日期
			map.put("WHERE_STR_MONTH", whereOfflineDtlDO.getStrDate());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getEndDate())) {
			sqlWhere.append(" AND END_DATE<=#{WHERE_END_MONTH,jdbcType=VARCHAR} ");// 缴费截止日期
			map.put("WHERE_END_MONTH", whereOfflineDtlDO.getEndDate());
		}

		sqlWhere.append(" GROUP BY OWE_MONTH, PROJ_NAME,PROJ_TP,STR_DATE,END_DATE ORDER BY OWE_MONTH DESC, PROJ_NAME DESC");

		String sql = String
				.format("SELECT A.* FROM (SELECT PROJ_NAME, OWE_MONTH,PROJ_TP, COUNT(*) AS TOT_NUM, SUM(PRCTL_AMT) AS TOT_AMT, "
						+ "SUM(CASE WHEN STAT='00' THEN 1 ELSE 0 END) AS FAIL_TOT_NUM,SUM(CASE WHEN STAT='00' THEN PRCTL_AMT ELSE 0 END) AS FAIL_TOT_AMT,"
						+ "SUM(CASE WHEN STAT='01' THEN 1 ELSE 0 END) AS SUCC_TOT_NUM,SUM(CASE WHEN STAT='01' THEN PRCTL_AMT ELSE 0 END) AS SUCC_TOT_AMT,"
						+ "STR_DATE, END_DATE"
						+ " FROM %s %s) A ", TABLE_NAME, sqlWhere.toString());

		String sqltot = String.format(
				"SELECT COUNT(*) AS ALL_NUM FROM (SELECT PROJ_NAME, OWE_MONTH, COUNT(*) AS TOT_NUM, SUM(PRCTL_AMT) AS TOT_AMT, "
						+ "SUM(CASE WHEN STAT='00' THEN 1 ELSE 0 END) AS FAIL_TOT_NUM,SUM(CASE WHEN STAT='00' THEN PRCTL_AMT ELSE 0 END) AS FAIL_TOT_AMT,"
						+ "SUM(CASE WHEN STAT='01' THEN 1 ELSE 0 END) AS SUCC_TOT_NUM,SUM(CASE WHEN STAT='01' THEN PRCTL_AMT ELSE 0 END) AS SUCC_TOT_AMT,"
						+ "STR_DATE, END_DATE"
						+ " FROM %s %s) A ",
				TABLE_NAME, sqlWhere.toString());

		List<Map<String, Object>> lists = new ArrayList<Map<String, Object>>();
		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sqltot, Sql.SELLIST, map);
			int rec = (int) resList.get(0);
			if (rec == 0) {
				return lists;
			}
			Map<String, Object> tmpCount = (Map<String, Object>) resList.get(1);
			Object object = tmpCount.get("ALL_NUM");
			if (object != null) {
				long allNum = (long) object;
				whereOfflineDtlDO.setUseNum(allNum);
			}

			int reqRecNum = (int) AppHeadUtil.getReqRecNum();
			int strRecSer = (int) AppHeadUtil.getStrRecSer();
			int start = (strRecSer - 1) * reqRecNum + 1;
			int end = start + reqRecNum - 1;
			resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		int rec = (int) resList.get(0);
		if (rec == 0) {
			return lists;
		}
		for (int iNum = 0; iNum < rec; iNum++) {
			lists.add((Map<String, Object>) resList.get(iNum + 1));
		}
		return lists;
	}

	public Long getOfflineMaxSer(OfflineDtlDO whereOfflineDtlDO) {

		String logFile = PubUtil.getLogFile();

		StringBuffer sqlWhere = new StringBuffer();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", whereOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PROJ_NAME=#{WHERE_PROJ_NAME,jdbcType=VARCHAR} ");// 收费名称
		map.put("WHERE_PROJ_NAME", whereOfflineDtlDO.getProjName());
		sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 账单周期
		map.put("WHERE_OWE_MONTH", whereOfflineDtlDO.getOweMonth());
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getProjTp())) {
			sqlWhere.append(" AND PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");
			map.put("WHERE_PROJ_TP", whereOfflineDtlDO.getProjTp());
		}
		if (!StringTool.isNullOrEmpty(whereOfflineDtlDO.getFileName())) {
			sqlWhere.append(" AND FILE_NAME IS NOT NULL");
		}

		String sql = String.format("SELECT MAX(SUB_SER) AS SUB_SER FROM " + TABLE_NAME + sqlWhere);

		List<Object> resList = null;
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
		} catch (Exception e) {
			TrcLog.info(logFile, whereOfflineDtlDO.toString());
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
		}
		if ((int) resList.get(0) == 0) {
			return (long) 0;
		}
		OfflineDtlDO offlineDtlDO = new OfflineDtlDO((Map<String, Object>) resList.get(1));
		return offlineDtlDO.getSubSer();
	}

	/**
	 * 退费交易更新原缴费明细状态。
	 * 
	 * @param uptOfflineDtlDO
	 * @param dstStat
	 * @param platDate
	 * @return
	 */
	public int rfndUptOfflineDtl(OfflineDtlDO uptOfflineDtlDO, String dstStat,String platDate,String platSeq) {
		String logFile = PubUtil.getLogFile();

		StringBuilder sqlWhere = new StringBuilder();
		StringBuilder sqlUpdate = new StringBuilder();
		Map<String, Object> map = new HashMap<>();

		sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_BUSI_NO", uptOfflineDtlDO.getBusiNo());
		sqlWhere.append(" AND PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_PLAT_DATE", uptOfflineDtlDO.getPlatDate());
		sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_PLAT_SEQ", uptOfflineDtlDO.getPlatSeq());
		sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 业务编号
		map.put("WHERE_STAT", uptOfflineDtlDO.getStat());

		// 最后更新时间--直接更新为机器当前时间
		sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
		map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
		map.put("STAT", dstStat);
		sqlUpdate.append(", RFND_DATE=#{RFND_DATE,jdbcType=VARCHAR}");
		map.put("RFND_DATE", uptOfflineDtlDO.getRfndDate());
		sqlUpdate.append(", RFND_PLAT_SEQ=#{RFND_PLAT_SEQ,jdbcType=VARCHAR}");
		map.put("RFND_PLAT_SEQ", uptOfflineDtlDO.getRfndPlatSeq());
		sqlUpdate.append(", PLAT_DATE=#{PLAT_DATE,jdbcType=VARCHAR}");
		map.put("PLAT_DATE", platDate);
		sqlUpdate.append(", PLAT_SEQ=#{PLAT_SEQ,jdbcType=VARCHAR}");
		map.put("PLAT_SEQ", platSeq);
		String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
		List<Object> resList = new ArrayList<Object>();
		try {
			resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
		} catch (Exception e) {
			TrcLog.info(logFile, sql);
			String sqlStat = DBUtil.getSQLState(e);
			int sqlCode = DBUtil.getErrCode(e);
			TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
			e.printStackTrace(BaseLog.getExpOut());
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_UPDATE, e, TABLE_NAME + "更新失败");
		}
		int iRet = (int) resList.get(0);
		TrcLog.info(logFile, "更新表记录[" + iRet + "]条");
		if (iRet == 0) {
			TrcLog.error(logFile, "表无对应记录");
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, TABLE_NAME + "无对应记录");
		}
		return iRet;
	}

}
