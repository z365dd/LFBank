package com.adtec.starring_abf.busi.mlpp.pub.offline.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineBillDO;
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
 * 类名称  : OfflineBillDao
 * 功能说明: 脱机缴费账单表
 */
public class OfflineBillDao {

    private static final String TABLE_NAME = "T_MLPP_OFFLINE_BILL";

    private static OfflineBillDao inst = null;

    public static synchronized OfflineBillDao getInstance() {

        if (inst == null) {
            inst = new OfflineBillDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public OfflineBillDO getOfflineBillDO(OfflineBillDO whereOfflineBillDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  缴费账单编号
        map.put("WHERE_BUSI_NO", whereOfflineBillDO.getBusiNo());

        sqlWhere.append("AND PAY_BILL_NO=#{WHERE_PAY_BILL_NO,jdbcType=VARCHAR} ");//  缴费账单编号
        map.put("WHERE_PAY_BILL_NO", whereOfflineBillDO.getPayBillNo());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereOfflineBillDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        OfflineBillDO offlineBillDO = new OfflineBillDO((Map<String, Object>) resList.get(1));
        return offlineBillDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertOfflineBill(OfflineBillDO offlineBillDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(offlineBillDO.getBusiNo())) {// 业务编号
            sqlField.append(" BUSI_NO,");
            sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
            map.put("BUSI_NO", offlineBillDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getBusiName())) {// 业务名称
            sqlField.append(" BUSI_NAME,");
            sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
            map.put("BUSI_NAME", offlineBillDO.getBusiName());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getPlatDate())) {// 平台日期
            sqlField.append(" PLAT_DATE,");
            sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
            map.put("PLAT_DATE", offlineBillDO.getPlatDate());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getPayBillNo())) {// 缴费账单编号
            sqlField.append(" PAY_BILL_NO,");
            sqlVaule.append("#{PAY_BILL_NO,jdbcType=VARCHAR},");
            map.put("PAY_BILL_NO", offlineBillDO.getPayBillNo());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getMsgClob())) {// 账单明细
            sqlField.append(" MSG_CLOB,");
            sqlVaule.append("#{MSG_CLOB,jdbcType=VARCHAR},");
            map.put("MSG_CLOB", offlineBillDO.getMsgClob());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", offlineBillDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", offlineBillDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(offlineBillDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", offlineBillDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "offlineBillDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, offlineBillDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateOfflineBill(OfflineBillDO uptOfflineBillDO, OfflineBillDO whereOfflineBillDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  PAY_BILL_NO=#{WHERE_PAY_BILL_NO,jdbcType=VARCHAR} ");//  缴费账单编号
        map.put("WHERE_PAY_BILL_NO", whereOfflineBillDO.getPayBillNo());
        //最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getBusiNo())) { //业务编号
            sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
            map.put("BUSI_NO", uptOfflineBillDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getBusiName())) { //业务名称
            sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
            map.put("BUSI_NAME", uptOfflineBillDO.getBusiName());
        }
        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getPlatDate())) { //平台日期
            sqlUpdate.append(", PLAT_DATE=#{PLAT_DATE,jdbcType=VARCHAR}");
            map.put("PLAT_DATE", uptOfflineBillDO.getPlatDate());
        }
        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getMsgClob())) { //账单明细
            sqlUpdate.append(", MSG_CLOB=#{MSG_CLOB,jdbcType=VARCHAR}");
            map.put("MSG_CLOB", uptOfflineBillDO.getMsgClob());
        }
        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptOfflineBillDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptOfflineBillDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptOfflineBillDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptOfflineBillDO.getLongRmrk());
        }
        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptOfflineBillDO.toString());
            TrcLog.info(logFile, whereOfflineBillDO.toString());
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
    public List<OfflineBillDO> listOfflineBillDO(OfflineBillDO whereOfflineBillDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereOfflineBillDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<OfflineBillDO> offlineBillDOList = new ArrayList<OfflineBillDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return offlineBillDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            offlineBillDOList.add(new OfflineBillDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return offlineBillDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteOfflineBillDO(OfflineBillDO whereOfflineBillDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereOfflineBillDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<OfflineBillDO> offlineBillDOList = new ArrayList<OfflineBillDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

