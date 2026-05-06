package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.LimitParaDO;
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
 * 类名称  : LimitParaDao
 * 功能说明: 限额参数表
 */
public class LimitParaDao {

    private static final String TABLE_NAME = "T_MLPP_LIMIT_PARA";

    private static LimitParaDao inst = null;

    public static synchronized LimitParaDao getInstance() {

        if (inst == null) {
            inst = new LimitParaDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public LimitParaDO getLimitParaDO(LimitParaDO whereLimitParaDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitParaDO.getBusiNo());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitParaDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        LimitParaDO limitParaDO = new LimitParaDO((Map<String, Object>) resList.get(1));
        return limitParaDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertLimitPara(LimitParaDO limitParaDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(limitParaDO.getBusiNo())) {// 业务编号
            sqlField.append(" BUSI_NO,");
            sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
            map.put("BUSI_NO", limitParaDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(limitParaDO.getBusiName())) {// 业务名称
            sqlField.append(" BUSI_NAME,");
            sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
            map.put("BUSI_NAME", limitParaDO.getBusiName());
        }
        sqlField.append(" LIM_AMT,"); //单笔限额
        sqlVaule.append("#{LIM_AMT,jdbcType=DOUBLE},");
        map.put("LIM_AMT", limitParaDO.getLimAmt());
        sqlField.append(" DAY_AMT,"); //日累计限额
        sqlVaule.append("#{DAY_AMT,jdbcType=DOUBLE},");
        map.put("DAY_AMT", limitParaDO.getDayAmt());
        sqlField.append(" MONTH_AMT,"); //月累计限额
        sqlVaule.append("#{MONTH_AMT,jdbcType=DOUBLE},");
        map.put("MONTH_AMT", limitParaDO.getMonthAmt());
        sqlField.append(" YEAR_AMT,"); //年累计限额
        sqlVaule.append("#{YEAR_AMT,jdbcType=DOUBLE},");
        map.put("YEAR_AMT", limitParaDO.getYearAmt());
        sqlField.append(" DAY_NUM,"); //每日限制笔数
        sqlVaule.append("#{DAY_NUM,jdbcType=LONG},");
        map.put("DAY_NUM", limitParaDO.getDayNum());
        sqlField.append(" MONTH_NUM,"); //每月限制笔数
        sqlVaule.append("#{MONTH_NUM,jdbcType=LONG},");
        map.put("MONTH_NUM", limitParaDO.getMonthNum());
        sqlField.append(" YEAR_NUM,"); //每年限制笔数
        sqlVaule.append("#{YEAR_NUM,jdbcType=LONG},");
        map.put("YEAR_NUM", limitParaDO.getYearNum());
        if (!StringTool.isNullOrEmpty(limitParaDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", limitParaDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitParaDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", limitParaDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitParaDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", limitParaDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "limitParaDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, limitParaDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateLimitPara(LimitParaDO uptLimitParaDO, LimitParaDO whereLimitParaDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitParaDO.getBusiNo());
        //最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        if (!StringTool.isNullOrEmpty(uptLimitParaDO.getBusiName())) { //业务名称
            sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
            map.put("BUSI_NAME", uptLimitParaDO.getBusiName());
        }
        if (uptLimitParaDO.getLimAmt() > 0.001) {//单笔限额
            sqlUpdate.append(", LIM_AMT=#{LIM_AMT,jdbcType=DOUBLE}");
            map.put("LIM_AMT", uptLimitParaDO.getLimAmt());
        }
        if (uptLimitParaDO.getDayAmt() > 0.001) {//日累计限额
            sqlUpdate.append(", DAY_AMT=#{DAY_AMT,jdbcType=DOUBLE}");
            map.put("DAY_AMT", uptLimitParaDO.getDayAmt());
        }
        if (uptLimitParaDO.getMonthAmt() > 0.001) {//月累计限额
            sqlUpdate.append(", MONTH_AMT=#{MONTH_AMT,jdbcType=DOUBLE}");
            map.put("MONTH_AMT", uptLimitParaDO.getMonthAmt());
        }
        if (uptLimitParaDO.getYearAmt() > 0.001) {//年累计限额
            sqlUpdate.append(", YEAR_AMT=#{YEAR_AMT,jdbcType=DOUBLE}");
            map.put("YEAR_AMT", uptLimitParaDO.getYearAmt());
        }
        if (uptLimitParaDO.getDayNum() > 0) {//每日限制笔数
            sqlUpdate.append(", DAY_NUM=#{DAY_NUM,jdbcType=LONG}");
            map.put("DAY_NUM", uptLimitParaDO.getDayNum());
        }
        if (uptLimitParaDO.getMonthNum() > 0) {//每月限制笔数
            sqlUpdate.append(", MONTH_NUM=#{MONTH_NUM,jdbcType=LONG}");
            map.put("MONTH_NUM", uptLimitParaDO.getMonthNum());
        }
        if (uptLimitParaDO.getYearNum() > 0) {//每年限制笔数
            sqlUpdate.append(", YEAR_NUM=#{YEAR_NUM,jdbcType=LONG}");
            map.put("YEAR_NUM", uptLimitParaDO.getYearNum());
        }
        if (!StringTool.isNullOrEmpty(uptLimitParaDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptLimitParaDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitParaDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptLimitParaDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitParaDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptLimitParaDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptLimitParaDO.toString());
            TrcLog.info(logFile, whereLimitParaDO.toString());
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
    public List<LimitParaDO> listLimitParaDO(LimitParaDO whereLimitParaDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitParaDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitParaDO> limitParaDOList = new ArrayList<LimitParaDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return limitParaDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            limitParaDOList.add(new LimitParaDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return limitParaDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteLimitParaDO(LimitParaDO whereLimitParaDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitParaDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitParaDO> limitParaDOList = new ArrayList<LimitParaDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

