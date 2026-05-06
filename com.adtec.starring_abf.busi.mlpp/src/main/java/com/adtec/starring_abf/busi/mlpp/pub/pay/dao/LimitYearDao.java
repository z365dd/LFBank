package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.LimitYearDO;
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
 * 类名称  : LimitYearDao
 * 功能说明: 年限额表
 */
public class LimitYearDao {

    private static final String TABLE_NAME = "T_MLPP_LIMIT_YEAR";

    private static LimitYearDao inst = null;

    public static synchronized LimitYearDao getInstance() {

        if (inst == null) {
            inst = new LimitYearDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public LimitYearDO getLimitYearDO(LimitYearDO whereLimitYearDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitYearDO.getBusiNo());
        sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_ACCT", whereLimitYearDO.getAcct());
        sqlWhere.append(" AND  YEAR=#{WHERE_YEAR,jdbcType=VARCHAR} ");//  YYYY
        map.put("WHERE_YEAR", whereLimitYearDO.getYear());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitYearDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        LimitYearDO limitYearDO = new LimitYearDO((Map<String, Object>) resList.get(1));
        return limitYearDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertLimitYear(LimitYearDO limitYearDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(limitYearDO.getBusiNo())) {// 业务编号
            sqlField.append(" BUSI_NO,");
            sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
            map.put("BUSI_NO", limitYearDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(limitYearDO.getBusiName())) {// 业务名称
            sqlField.append(" BUSI_NAME,");
            sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
            map.put("BUSI_NAME", limitYearDO.getBusiName());
        }
        if (!StringTool.isNullOrEmpty(limitYearDO.getAcct())) {// 账号
            sqlField.append(" ACCT,");
            sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
            map.put("ACCT", limitYearDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(limitYearDO.getYear())) {// YYYY
            sqlField.append(" YEAR,");
            sqlVaule.append("#{YEAR,jdbcType=VARCHAR},");
            map.put("YEAR", limitYearDO.getYear());
        }
        sqlField.append(" YEAR_AMT,"); //年累计金额
        sqlVaule.append("#{YEAR_AMT,jdbcType=DOUBLE},");
        map.put("YEAR_AMT", limitYearDO.getYearAmt());
        sqlField.append(" YEAR_NUM,"); //年限制笔数
        sqlVaule.append("#{YEAR_NUM,jdbcType=LONG},");
        map.put("YEAR_NUM", limitYearDO.getYearNum());
        if (!StringTool.isNullOrEmpty(limitYearDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", limitYearDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitYearDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", limitYearDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitYearDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", limitYearDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "limitYearDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, limitYearDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateLimitYear(LimitYearDO uptLimitYearDO, LimitYearDO whereLimitYearDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitYearDO.getBusiNo());
        sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_ACCT", whereLimitYearDO.getAcct());
        sqlWhere.append(" AND  YEAR=#{WHERE_YEAR,jdbcType=VARCHAR} ");//  YYYY
        map.put("WHERE_YEAR", whereLimitYearDO.getYear());
        //最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        if (!StringTool.isNullOrEmpty(uptLimitYearDO.getBusiName())) { //业务名称
            sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
            map.put("BUSI_NAME", uptLimitYearDO.getBusiName());
        }
        if (uptLimitYearDO.getYearAmt() > 0.001) {//年累计金额
            sqlUpdate.append(", YEAR_AMT=#{YEAR_AMT,jdbcType=DOUBLE}");
            map.put("YEAR_AMT", uptLimitYearDO.getYearAmt());
        }
        if (uptLimitYearDO.getYearNum() > 0) {//年限制笔数
            sqlUpdate.append(", YEAR_NUM=#{YEAR_NUM,jdbcType=LONG}");
            map.put("YEAR_NUM", uptLimitYearDO.getYearNum());
        }
        if (!StringTool.isNullOrEmpty(uptLimitYearDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptLimitYearDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitYearDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptLimitYearDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitYearDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptLimitYearDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (
                Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptLimitYearDO.toString());
            TrcLog.info(logFile, whereLimitYearDO.toString());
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
    public List<LimitYearDO> listLimitYearDO(LimitYearDO whereLimitYearDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitYearDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitYearDO> limitYearDOList = new ArrayList<LimitYearDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return limitYearDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            limitYearDOList.add(new LimitYearDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return limitYearDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteLimitYearDO(LimitYearDO whereLimitYearDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitYearDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitYearDO> limitYearDOList = new ArrayList<LimitYearDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

