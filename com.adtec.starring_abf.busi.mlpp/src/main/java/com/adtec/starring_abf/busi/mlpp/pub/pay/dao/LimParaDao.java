package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.LimParaDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LimParaDao {
    private static final String TABLE_NAME = "T_MLPP_LIM_PARA";

    private static LimParaDao inst = null;

    public static synchronized LimParaDao getInstance() {

        if (inst == null) {
            inst = new LimParaDao();
        }
        return inst;
    }


    /*
     * get获取表记录
     */
    public LimParaDO getLimParaDO(LimParaDO whereLimParaDO) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
        map.put("WHERE_BUSI_NO", whereLimParaDO.getBusiNo());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereLimParaDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        LimParaDO LimParaDO = new LimParaDO((Map<String, Object>) resList.get(1));
        return LimParaDO;
    }



    /*
     *单笔新增表记录
     */
    public void insertLimParaDO(LimParaDO LimParaDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        sqlField.append(" BUSI_NO,");
        sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
        map.put("BUSI_NO", LimParaDO.getBusiNo());


        sqlField.append(" BUSI_NAME,");
        sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
        map.put("BUSI_NAME", LimParaDO.getBusiName());

        sqlField.append(" DAY_AMT,");//当日累计金额
        sqlVaule.append("#{DAY_AMT,jdbcType=DOUBLE},");
        map.put("DAY_AMT", LimParaDO.getDayAmt());

        sqlField.append(" TRAN_AMT,"); //单笔限额
        sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
        map.put("TRAN_AMT", LimParaDO.getTranAmt());

        if (!StringTool.isNullOrEmpty(LimParaDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", LimParaDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(LimParaDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", LimParaDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(LimParaDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", LimParaDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "LimParaDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, LimParaDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateLimParaDO(LimParaDO uptLimParaDO, LimParaDO whereLimParaDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  业务编号
        map.put("WHERE_BUSI_NO", whereLimParaDO.getBusiNo());

        if (uptLimParaDO.getTranAmt() > 0.001) {//单笔限额
            sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
            map.put("TRAN_AMT", uptLimParaDO.getTranAmt());
        }
        if (uptLimParaDO.getDayAmt() > 0.001) {//日累计限额
            sqlUpdate.append(", DAY_AMT=#{DAY_AMT,jdbcType=DOUBLE}");
            map.put("DAY_AMT", uptLimParaDO.getDayAmt());
        }

        if (!StringTool.isNullOrEmpty(uptLimParaDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptLimParaDO.getShortRmrk());
        }

        if (!StringTool.isNullOrEmpty(uptLimParaDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptLimParaDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptLimParaDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptLimParaDO.getLongRmrk());
        }

        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (
                Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptLimParaDO.toString());
            TrcLog.info(logFile, whereLimParaDO.toString());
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
