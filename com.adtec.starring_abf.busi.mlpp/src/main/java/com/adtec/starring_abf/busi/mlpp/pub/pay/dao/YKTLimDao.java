package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.YKTLimDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : YKTLimDao
 * 功能说明: 一卡通限额表
 */
public class YKTLimDao {
    private static final String TABLE_NAME = "T_MLPP_YKT_LIM";

    private static YKTLimDao inst = null;

    public static synchronized YKTLimDao getInstance() {

        if (inst == null) {
            inst = new YKTLimDao();
        }
        return inst;
    }


    /*
     * get获取表记录
     */
    public YKTLimDO getYKTLimDO(YKTLimDO whereYKTLimDO) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
        map.put("WHERE_BUSI_NO", whereYKTLimDO.getBusiNo());
        sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 一卡通账号
        map.put("WHERE_PAY_NO", whereYKTLimDO.getPayNo());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereYKTLimDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        YKTLimDO yktLimDO = new YKTLimDO((Map<String, Object>) resList.get(1));
        return yktLimDO;
    }



    /*
     *单笔新增表记录
     */
    public void insertYKTLimDO(YKTLimDO YKTLimDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        sqlField.append(" BUSI_NO,");
        sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
        map.put("BUSI_NO", YKTLimDO.getBusiNo());


        sqlField.append(" PAY_NO,");
        sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
        map.put("PAY_NO", YKTLimDO.getPayNo());

        sqlField.append(" TRAN_DATE,");
        sqlVaule.append("#{TRAN_DATE,jdbcType=VARCHAR},");
        map.put("TRAN_DATE", YKTLimDO.getTranDate());

        sqlField.append(" TRAN_AMT,"); //当日累计金额
        sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
        map.put("TRAN_AMT", YKTLimDO.getTranAmt());

        sqlField.append(" LOCK_STAT,"); //锁定状态
        sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
        map.put("LOCK_STAT", YKTLimDO.getLockStat());

        if (!StringTool.isNullOrEmpty(YKTLimDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", YKTLimDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(YKTLimDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", YKTLimDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(YKTLimDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", YKTLimDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "YKTLimDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, YKTLimDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateYKTLimDO(YKTLimDO uptYKTLimDO, YKTLimDO whereYKTLimDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereYKTLimDO.getBusiNo());
        sqlWhere.append(" AND  PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_PAY_NO", whereYKTLimDO.getPayNo());

        sqlUpdate.append(" SET SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
        map.put("SHORT_RMRK", "");

        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getLockStat())) { //锁定状态
            sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
            map.put("LOCK_STAT", uptYKTLimDO.getLockStat());
        }

        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getTranDate())) { //短备注
            sqlUpdate.append(", TRAN_DATE=#{TRAN_DATE,jdbcType=VARCHAR}");
            map.put("TRAN_DATE", AppHeadUtil.getReqDate());
        }

        if (uptYKTLimDO.getTranAmt() > 0.001) {//单笔限额
            sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
            map.put("TRAN_AMT", uptYKTLimDO.getTranAmt());
        }

        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptYKTLimDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptYKTLimDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptYKTLimDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        TrcLog.info(PubUtil.getLogFile(),"UPDATEsql:[%s]",sql);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (
                Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptYKTLimDO.toString());
            TrcLog.info(logFile, whereYKTLimDO.toString());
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

    public int updateYKTDayLimAmt(YKTLimDO uptYKTLimDO, YKTLimDO whereYKTLimDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereYKTLimDO.getBusiNo());
        sqlWhere.append(" AND  PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");//  账号
        map.put("WHERE_PAY_NO", whereYKTLimDO.getPayNo());

        sqlUpdate.append(" SET SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
        map.put("SHORT_RMRK", "");

        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getLockStat())) { //锁定状态
            sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
            map.put("LOCK_STAT", uptYKTLimDO.getLockStat());
        }

        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getTranDate())) { //短备注
            sqlUpdate.append(", TRAN_DATE=#{TRAN_DATE,jdbcType=VARCHAR}");
            map.put("TRAN_DATE", AppHeadUtil.getReqDate());
        }

        if (uptYKTLimDO.getTranAmt() >=0) {//单笔限额
            sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
            map.put("TRAN_AMT", uptYKTLimDO.getTranAmt());
        }

        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptYKTLimDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptYKTLimDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptYKTLimDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptYKTLimDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        TrcLog.info(PubUtil.getLogFile(),"UPDATEsql:[%s]",sql);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (
                Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptYKTLimDO.toString());
            TrcLog.info(logFile, whereYKTLimDO.toString());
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
