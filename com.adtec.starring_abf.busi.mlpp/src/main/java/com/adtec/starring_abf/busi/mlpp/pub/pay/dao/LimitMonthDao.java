package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.LimitMonthDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.HashMap;
import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : LimitMonthDao
 * 功能说明: 日限额表
 */
public class LimitMonthDao {

    private static final String TABLE_NAME = "T_MLPP_LIMIT_MONTH";

    private static LimitMonthDao inst = null;

    public static synchronized LimitMonthDao getInstance() {

        if (inst == null) {
            inst = new LimitMonthDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public LimitMonthDO getLimitMonthDO(LimitMonthDO whereLimitMonthDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitMonthDO.getBusiNo());
        sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_ACCT", whereLimitMonthDO.getAcct());
        sqlWhere.append(" AND  MONTH=#{WHERE_MONTH,jdbcType=VARCHAR} ");//  YYYYMM
        map.put("WHERE_MONTH", whereLimitMonthDO.getMonth());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitMonthDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        LimitMonthDO limitMonthDO = new LimitMonthDO((Map<String, Object>) resList.get(1));
        return limitMonthDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertLimitMonth(LimitMonthDO limitMonthDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(limitMonthDO.getBusiNo())) {// 业务编号
            sqlField.append(" BUSI_NO,");
            sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
            map.put("BUSI_NO", limitMonthDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(limitMonthDO.getBusiName())) {// 业务名称
            sqlField.append(" BUSI_NAME,");
            sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
            map.put("BUSI_NAME", limitMonthDO.getBusiName());
        }
        if (!StringTool.isNullOrEmpty(limitMonthDO.getAcct())) {// 账号
            sqlField.append(" ACCT,");
            sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
            map.put("ACCT", limitMonthDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(limitMonthDO.getMonth())) {// YYYYMM
            sqlField.append(" MONTH,");
            sqlVaule.append("#{MONTH,jdbcType=VARCHAR},");
            map.put("MONTH", limitMonthDO.getMonth());
        }
        sqlField.append(" MONTH_AMT,"); //当月累计金额
        sqlVaule.append("#{MONTH_AMT,jdbcType=DOUBLE},");
        map.put("MONTH_AMT", limitMonthDO.getMonthAmt());
        sqlField.append(" MONTH_NUM,"); //当月限制笔数
        sqlVaule.append("#{MONTH_NUM,jdbcType=LONG},");
        map.put("MONTH_NUM", limitMonthDO.getMonthNum());
        if (!StringTool.isNullOrEmpty(limitMonthDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", limitMonthDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitMonthDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", limitMonthDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitMonthDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", limitMonthDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "limitMonthDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, limitMonthDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateLimitMonth(LimitMonthDO uptLimitMonthDO, LimitMonthDO whereLimitMonthDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitMonthDO.getBusiNo());
        sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_ACCT", whereLimitMonthDO.getAcct());
        sqlWhere.append(" AND  MONTH=#{WHERE_MONTH,jdbcType=VARCHAR} ");//  YYYYMM
        map.put("WHERE_MONTH", whereLimitMonthDO.getMonth());
        //最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        if (!StringTool.isNullOrEmpty(uptLimitMonthDO.getBusiName())) { //业务名称
            sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
            map.put("BUSI_NAME", uptLimitMonthDO.getBusiName());
        }
        if (uptLimitMonthDO.getMonthAmt() > 0.001) {//当月累计金额
            sqlUpdate.append(", MONTH_AMT=#{MONTH_AMT,jdbcType=DOUBLE}");
            map.put("MONTH_AMT", uptLimitMonthDO.getMonthAmt());
        }
        if (uptLimitMonthDO.getMonthNum() > 0) {//当月限制笔数
            sqlUpdate.append(", MONTH_NUM=#{MONTH_NUM,jdbcType=LONG}");
            map.put("MONTH_NUM", uptLimitMonthDO.getMonthNum());
        }
        if (!StringTool.isNullOrEmpty(uptLimitMonthDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptLimitMonthDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitMonthDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptLimitMonthDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitMonthDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptLimitMonthDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (
                Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptLimitMonthDO.toString());
            TrcLog.info(logFile, whereLimitMonthDO.toString());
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
     *list获取表记录
     */
    public List<LimitMonthDO> listLimitMonthDO(LimitMonthDO whereLimitMonthDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitMonthDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitMonthDO> limitMonthDOList = new ArrayList<LimitMonthDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return limitMonthDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            limitMonthDOList.add(new LimitMonthDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return limitMonthDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteLimitMonthDO(LimitMonthDO whereLimitMonthDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitMonthDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitMonthDO> limitMonthDOList = new ArrayList<LimitMonthDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

