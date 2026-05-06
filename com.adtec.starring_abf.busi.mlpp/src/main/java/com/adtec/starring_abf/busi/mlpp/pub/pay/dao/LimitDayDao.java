package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.LimitDayDO;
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
 * 类名称  : LimitDayDao
 * 功能说明: 日限额表
 */
public class LimitDayDao {

    private static final String TABLE_NAME = "T_MLPP_LIMIT_DAY";

    private static LimitDayDao inst = null;

    public static synchronized LimitDayDao getInstance() {

        if (inst == null) {
            inst = new LimitDayDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public LimitDayDO getLimitDayDO(LimitDayDO whereLimitDayDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitDayDO.getBusiNo());
        sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_ACCT", whereLimitDayDO.getAcct());
        sqlWhere.append(" AND  DATE=#{WHERE_DATE,jdbcType=VARCHAR} ");//  YYYYMMDD
        map.put("WHERE_DATE", whereLimitDayDO.getDate());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitDayDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        LimitDayDO limitDayDO = new LimitDayDO((Map<String, Object>) resList.get(1));
        return limitDayDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertLimitDay(LimitDayDO limitDayDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        sqlField.append(" BUSI_NO,");
        sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
        map.put("BUSI_NO", limitDayDO.getBusiNo());

        if (!StringTool.isNullOrEmpty(limitDayDO.getBusiName())) {// 业务名称
            sqlField.append(" BUSI_NAME,");
            sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
            map.put("BUSI_NAME", limitDayDO.getBusiName());
        }
        sqlField.append(" ACCT,");
        sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
        map.put("ACCT", limitDayDO.getAcct());

        sqlField.append(" DATE,");
        sqlVaule.append("#{DATE,jdbcType=VARCHAR},");
        map.put("DATE", limitDayDO.getDate());

        sqlField.append(" DAY_AMT,"); //当日累计金额
        sqlVaule.append("#{DAY_AMT,jdbcType=DOUBLE},");
        map.put("DAY_AMT", limitDayDO.getDayAmt());
        sqlField.append(" DAY_NUM,"); //当日限制笔数
        sqlVaule.append("#{DAY_NUM,jdbcType=LONG},");
        map.put("DAY_NUM", limitDayDO.getDayNum());
        if (!StringTool.isNullOrEmpty(limitDayDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", limitDayDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitDayDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", limitDayDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(limitDayDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", limitDayDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "limitDayDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, limitDayDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateLimitDay(LimitDayDO uptLimitDayDO, LimitDayDO whereLimitDayDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimitDayDO.getBusiNo());
        sqlWhere.append(" AND  ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_ACCT", whereLimitDayDO.getAcct());
        sqlWhere.append(" AND  DATE=#{WHERE_DATE,jdbcType=VARCHAR} ");//  YYYYMMDD
        map.put("WHERE_DATE", whereLimitDayDO.getDate());
        //最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        if (!StringTool.isNullOrEmpty(uptLimitDayDO.getBusiName())) { //业务名称
            sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
            map.put("BUSI_NAME", uptLimitDayDO.getBusiName());
        }
        if (uptLimitDayDO.getDayAmt() > 0.001) {//当日累计金额
            sqlUpdate.append(", DAY_AMT=#{DAY_AMT,jdbcType=DOUBLE}");
            map.put("DAY_AMT", uptLimitDayDO.getDayAmt());
        }
        if (uptLimitDayDO.getDayNum() > 0) {//当日限制笔数
            sqlUpdate.append(", DAY_NUM=#{DAY_NUM,jdbcType=LONG}");
            map.put("DAY_NUM", uptLimitDayDO.getDayNum());
        }
        if (!StringTool.isNullOrEmpty(uptLimitDayDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptLimitDayDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitDayDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptLimitDayDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimitDayDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptLimitDayDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (
                Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptLimitDayDO.toString());
            TrcLog.info(logFile, whereLimitDayDO.toString());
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
    public List<LimitDayDO> listLimitDayDO(LimitDayDO whereLimitDayDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitDayDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitDayDO> limitDayDOList = new ArrayList<LimitDayDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return limitDayDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            limitDayDOList.add(new LimitDayDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return limitDayDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteLimitDayDO(LimitDayDO whereLimitDayDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimitDayDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<LimitDayDO> limitDayDOList = new ArrayList<LimitDayDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

