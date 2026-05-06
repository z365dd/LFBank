package com.adtec.starring_abf.busi.mlpp.pub.proj.dao;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.ProjInspRecDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : ProjInspRecDao
 * 功能说明: 项目巡检表
 */
public class ProjInspRecDao {

    private static final String TABLE_NAME = "T_MLPP_PROJ_INSP_REC";

    private static ProjInspRecDao inst = null;

    public static synchronized ProjInspRecDao getInstance() {

        if (inst == null) {
            inst = new ProjInspRecDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public ProjInspRecDO getProjInspRecDO(ProjInspRecDO whereProjInspRecDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
        map.put("WHERE_PROJ_TP", whereProjInspRecDO.getProjTp());
        sqlWhere.append(" AND  CUST_NAME=#{WHERE_CUST_NAME,jdbcType=VARCHAR} ");//  委托单位名称
        map.put("WHERE_CUST_NAME", whereProjInspRecDO.getCustName());
        sqlWhere.append(" AND  BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");//  所属机构
        map.put("WHERE_BRCH", whereProjInspRecDO.getBrch());
        sqlWhere.append(" AND  INSP_DATE=#{WHERE_INSP_DATE,jdbcType=VARCHAR} ");//  巡检日期
        map.put("WHERE_INSP_DATE", whereProjInspRecDO.getInspDate());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereProjInspRecDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        ProjInspRecDO projInspRecDO = new ProjInspRecDO((Map<String, Object>) resList.get(1));
        return projInspRecDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertProjInspRec(ProjInspRecDO projInspRecDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(projInspRecDO.getProjTp())) {// 01-代收02-代付03-缴费
            sqlField.append(" PROJ_TP,");
            sqlVaule.append("#{PROJ_TP,jdbcType=VARCHAR},");
            map.put("PROJ_TP", projInspRecDO.getProjTp());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getCustName())) {// 委托单位名称
            sqlField.append(" CUST_NAME,");
            sqlVaule.append("#{CUST_NAME,jdbcType=VARCHAR},");
            map.put("CUST_NAME", projInspRecDO.getCustName());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getBrch())) {// 所属机构
            sqlField.append(" BRCH,");
            sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
            map.put("BRCH", projInspRecDO.getBrch());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getInspDate())) {// 巡检日期
            sqlField.append(" INSP_DATE,");
            sqlVaule.append("#{INSP_DATE,jdbcType=VARCHAR},");
            map.put("INSP_DATE", projInspRecDO.getInspDate());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getInspUserName())) {// 巡检人员
            sqlField.append(" INSP_USER_NAME,");
            sqlVaule.append("#{INSP_USER_NAME,jdbcType=VARCHAR},");
            map.put("INSP_USER_NAME", projInspRecDO.getInspUserName());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", projInspRecDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", projInspRecDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(projInspRecDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", projInspRecDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "projInspRecDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, projInspRecDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateProjInspRec(ProjInspRecDO uptProjInspRecDO, ProjInspRecDO whereProjInspRecDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
        map.put("WHERE_PROJ_TP", whereProjInspRecDO.getProjTp());
        sqlWhere.append(" AND  CUST_NAME=#{WHERE_CUST_NAME,jdbcType=VARCHAR} ");//  委托单位名称
        map.put("WHERE_CUST_NAME", whereProjInspRecDO.getCustName());
        sqlWhere.append(" AND  BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");//  所属机构
        map.put("WHERE_BRCH", whereProjInspRecDO.getBrch());
        sqlWhere.append(" AND  INSP_DATE=#{WHERE_INSP_DATE,jdbcType=VARCHAR} ");//  巡检日期
        map.put("WHERE_INSP_DATE", whereProjInspRecDO.getInspDate());

        if (!StringTool.isNullOrEmpty(uptProjInspRecDO.getInspUserName())) { //巡检人员
            sqlUpdate.append(", INSP_USER_NAME=#{INSP_USER_NAME,jdbcType=VARCHAR}");
            map.put("INSP_USER_NAME", uptProjInspRecDO.getInspUserName());
        }
        if (!StringTool.isNullOrEmpty(uptProjInspRecDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptProjInspRecDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptProjInspRecDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptProjInspRecDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptProjInspRecDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptProjInspRecDO.getLongRmrk());
        }
        String sql = String.format("UPDATE  " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptProjInspRecDO.toString());
            TrcLog.info(logFile, whereProjInspRecDO.toString());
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
    public List<ProjInspRecDO> listProjInspRecDO(ProjInspRecDO whereProjInspRecDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereProjInspRecDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<ProjInspRecDO> projInspRecDOList = new ArrayList<ProjInspRecDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return projInspRecDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            projInspRecDOList.add(new ProjInspRecDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return projInspRecDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteProjInspRecDO(ProjInspRecDO whereProjInspRecDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereProjInspRecDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<ProjInspRecDO> projInspRecDOList = new ArrayList<ProjInspRecDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

