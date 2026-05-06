package com.adtec.starring_abf.busi.mlpp.pub.proj.dao;

import com.adtec.ms.msagent.util.DateUtil;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.MngProjDO;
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
 * 类名称  : MngProjDao
 * 功能说明: 管理项目表
 */
public class MngProjDao {

    private static final String TABLE_NAME = "T_MLPP_MNG_PROJ";

    private static MngProjDao inst = null;

    public static synchronized MngProjDao getInstance() {

        if (inst == null) {
            inst = new MngProjDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public MngProjDO getMngProjDO(MngProjDO whereMngProjDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
        map.put("WHERE_PROJ_TP", whereMngProjDO.getProjTp());
        sqlWhere.append(" AND  CUST_NAME=#{WHERE_CUST_NAME,jdbcType=VARCHAR} ");//  委托单位名称
        map.put("WHERE_CUST_NAME", whereMngProjDO.getCustName());
        sqlWhere.append(" AND  BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");//  所属机构
        map.put("WHERE_BRCH", whereMngProjDO.getBrch());
        if (!StringTool.isNullOrEmpty(whereMngProjDO.getBatchId())) { //批次号
            sqlWhere.append(" AND  BATCH_ID=#{WHERE_BATCH_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_BATCH_ID", whereMngProjDO.getBatchId());
        }

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereMngProjDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        MngProjDO mngProjDO = new MngProjDO((Map<String, Object>) resList.get(1));
        return mngProjDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertMngProj(MngProjDO mngProjDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(mngProjDO.getProjTp())) {// 01-代收02-代付03-缴费
            sqlField.append(" PROJ_TP,");
            sqlVaule.append("#{PROJ_TP,jdbcType=VARCHAR},");
            map.put("PROJ_TP", mngProjDO.getProjTp());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getCustName())) {// 委托单位名称
            sqlField.append(" CUST_NAME,");
            sqlVaule.append("#{CUST_NAME,jdbcType=VARCHAR},");
            map.put("CUST_NAME", mngProjDO.getCustName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getBrch())) {// 所属机构
            sqlField.append(" BRCH,");
            sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
            map.put("BRCH", mngProjDO.getBrch());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getBrchName())) {// 机构名称
            sqlField.append(" BRCH_NAME,");
            sqlVaule.append("#{BRCH_NAME,jdbcType=VARCHAR},");
            map.put("BRCH_NAME", mngProjDO.getBrchName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getId())) {// 定位审批文件的标识号日期+项目类型+机构+随机数 20位
            sqlField.append(" ID,");
            sqlVaule.append("#{ID,jdbcType=VARCHAR},");
            map.put("ID", mngProjDO.getId());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getAcct())) {// 客户账号项目类型为3-缴费 则必填
            sqlField.append(" ACCT,");
            sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
            map.put("ACCT", mngProjDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getCustMngName())) {// 客户经理名称
            sqlField.append(" CUST_MNG_NAME,");
            sqlVaule.append("#{CUST_MNG_NAME,jdbcType=VARCHAR},");
            map.put("CUST_MNG_NAME", mngProjDO.getCustMngName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getSignDate())) {// 协议签约日期项目类型为3-缴费 则必填
            sqlField.append(" SIGN_DATE,");
            sqlVaule.append("#{SIGN_DATE,jdbcType=VARCHAR},");
            map.put("SIGN_DATE", mngProjDO.getSignDate());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getUnsignDate())) {// 项目类型为3-缴费 则必填
            sqlField.append(" UNSIGN_DATE,");
            sqlVaule.append("#{UNSIGN_DATE,jdbcType=VARCHAR},");
            map.put("UNSIGN_DATE", mngProjDO.getUnsignDate());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getMngFileName())) {// 资料上传文件名
            sqlField.append(" MNG_FILE_NAME,");
            sqlVaule.append("#{MNG_FILE_NAME,jdbcType=VARCHAR},");
            map.put("MNG_FILE_NAME", mngProjDO.getMngFileName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getInspCyc())) {// 01-季度02-半年03-年
            sqlField.append(" INSP_CYC,");
            sqlVaule.append("#{INSP_CYC,jdbcType=VARCHAR},");
            map.put("INSP_CYC", mngProjDO.getInspCyc());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getStat())) {// 00-待提交审批10-待分行初审20-待总行审批30-审批成功
            sqlField.append(" STAT,");
            sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
            map.put("STAT", mngProjDO.getStat());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getApprName())) {// 申请人
            sqlField.append(" APPR_NAME,");
            sqlVaule.append("#{APPR_NAME,jdbcType=VARCHAR},");
            map.put("APPR_NAME", mngProjDO.getApprName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getFstApprName())) {// 分行审批人
            sqlField.append(" FST_APPR_NAME,");
            sqlVaule.append("#{FST_APPR_NAME,jdbcType=VARCHAR},");
            map.put("FST_APPR_NAME", mngProjDO.getFstApprName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getSecdApprName())) {// 总行审批人
            sqlField.append(" SECD_APPR_NAME,");
            sqlVaule.append("#{SECD_APPR_NAME,jdbcType=VARCHAR},");
            map.put("SECD_APPR_NAME", mngProjDO.getSecdApprName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getSpclAcct())) {// 专户账号
            sqlField.append(" SPCL_ACCT,");
            sqlVaule.append("#{SPCL_ACCT,jdbcType=VARCHAR},");
            map.put("SPCL_ACCT", mngProjDO.getSpclAcct());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getSpclAcctName())) {// 专户名称
            sqlField.append(" SPCL_ACCT_NAME,");
            sqlVaule.append("#{SPCL_ACCT_NAME,jdbcType=VARCHAR},");
            map.put("SPCL_ACCT_NAME", mngProjDO.getSpclAcctName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getAgtBusiNo())) {// 代理业务号
            sqlField.append(" AGT_BUSI_NO,");
            sqlVaule.append("#{AGT_BUSI_NO,jdbcType=VARCHAR},");
            map.put("AGT_BUSI_NO", mngProjDO.getAgtBusiNo());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getInspDate())) {// 巡检日期
            sqlField.append(" INSP_DATE,");
            sqlVaule.append("#{INSP_DATE,jdbcType=VARCHAR},");
            map.put("INSP_DATE", mngProjDO.getInspDate());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getLstInspDate())) {// 最晚巡检日期
            sqlField.append(" LST_INSP_DATE,");
            sqlVaule.append("#{LST_INSP_DATE,jdbcType=VARCHAR},");
            map.put("LST_INSP_DATE", mngProjDO.getLstInspDate());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getInspFileName())) {// 巡检资料上传文件名
            sqlField.append(" INSP_FILE_NAME,");
            sqlVaule.append("#{INSP_FILE_NAME,jdbcType=VARCHAR},");
            map.put("INSP_FILE_NAME", mngProjDO.getInspFileName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getInspUserName())) {// 巡检人员
            sqlField.append(" INSP_USER_NAME,");
            sqlVaule.append("#{INSP_USER_NAME,jdbcType=VARCHAR},");
            map.put("INSP_USER_NAME", mngProjDO.getInspUserName());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getInspStat())) {// 01-已巡检02-未巡检
            sqlField.append(" INSP_STAT,");
            sqlVaule.append("#{INSP_STAT,jdbcType=VARCHAR},");
            map.put("INSP_STAT", mngProjDO.getInspStat());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getSignStat())) {// 00-初始状态10-已签约20-已解约
            sqlField.append(" SIGN_STAT,");
            sqlVaule.append("#{SIGN_STAT,jdbcType=VARCHAR},");
            map.put("SIGN_STAT", mngProjDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", mngProjDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", mngProjDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", mngProjDO.getLongRmrk());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getLocalFilePath())) {// 文件地址
            sqlField.append(" FILE_PATH,");
            sqlVaule.append("#{FILE_PATH,jdbcType=VARCHAR},");
            map.put("FILE_PATH", mngProjDO.getLocalFilePath());
        }
        if (!StringTool.isNullOrEmpty(mngProjDO.getBatchId())) {// 批次号
            sqlField.append(" BATCH_ID,");
            sqlVaule.append("#{BATCH_ID,jdbcType=VARCHAR},");
            map.put("BATCH_ID", mngProjDO.getBatchId());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "mngProjDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, mngProjDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updateMngProj(MngProjDO uptMngProjDO, MngProjDO whereMngProjDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
        map.put("WHERE_PROJ_TP", whereMngProjDO.getProjTp());
        sqlWhere.append(" AND  CUST_NAME=#{WHERE_CUST_NAME,jdbcType=VARCHAR} ");//  委托单位名称
        map.put("WHERE_CUST_NAME", whereMngProjDO.getCustName());
        sqlWhere.append(" AND  BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");//  所属机构
        map.put("WHERE_BRCH", whereMngProjDO.getBrch());



        if (!StringTool.isNullOrEmpty(uptMngProjDO.getBrchName())) { //机构名称
            sqlUpdate.append(" BRCH_NAME=#{BRCH_NAME,jdbcType=VARCHAR},");
            map.put("BRCH_NAME", uptMngProjDO.getBrchName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getAcct())) { //客户账号项目类型为3-缴费 则必填
            sqlUpdate.append(" ACCT=#{ACCT,jdbcType=VARCHAR},");
            map.put("ACCT", uptMngProjDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getCustMngName())) { //客户经理名称
            sqlUpdate.append(" CUST_MNG_NAME=#{CUST_MNG_NAME,jdbcType=VARCHAR},");
            map.put("CUST_MNG_NAME", uptMngProjDO.getCustMngName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getSignDate())) { //协议签约日期项目类型为3-缴费 则必填
            sqlUpdate.append(" SIGN_DATE=#{SIGN_DATE,jdbcType=VARCHAR},");
            map.put("SIGN_DATE", uptMngProjDO.getSignDate());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getUnsignDate())) { //项目类型为3-缴费 则必填
            sqlUpdate.append(" UNSIGN_DATE=#{UNSIGN_DATE,jdbcType=VARCHAR},");
            map.put("UNSIGN_DATE", uptMngProjDO.getUnsignDate());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getMngFileName())) { //资料上传文件名
            sqlUpdate.append(" MNG_FILE_NAME=#{MNG_FILE_NAME,jdbcType=VARCHAR},");
            map.put("MNG_FILE_NAME", uptMngProjDO.getMngFileName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getInspCyc())) { //01-季度02-半年03-年
            sqlUpdate.append(" INSP_CYC=#{INSP_CYC,jdbcType=VARCHAR},");
            map.put("INSP_CYC", uptMngProjDO.getInspCyc());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getStat())) { //00-待提交审批10-待分行初审20-待总行审批30-审批成功
            sqlUpdate.append(" STAT=#{STAT,jdbcType=VARCHAR},");
            map.put("STAT", uptMngProjDO.getStat());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getApprName())) { //申请人
            sqlUpdate.append(" APPR_NAME=#{APPR_NAME,jdbcType=VARCHAR},");
            map.put("APPR_NAME", uptMngProjDO.getApprName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getFstApprName())) { //分行审批人
            sqlUpdate.append(" FST_APPR_NAME=#{FST_APPR_NAME,jdbcType=VARCHAR},");
            map.put("FST_APPR_NAME", uptMngProjDO.getFstApprName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getSecdApprName())) { //总行审批人
            sqlUpdate.append(" SECD_APPR_NAME=#{SECD_APPR_NAME,jdbcType=VARCHAR},");
            map.put("SECD_APPR_NAME", uptMngProjDO.getSecdApprName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getSpclAcct())) { //专户账号
            sqlUpdate.append(" SPCL_ACCT=#{SPCL_ACCT,jdbcType=VARCHAR},");
            map.put("SPCL_ACCT", uptMngProjDO.getSpclAcct());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getSpclAcctName())) { //专户名称
            sqlUpdate.append(" SPCL_ACCT_NAME=#{SPCL_ACCT_NAME,jdbcType=VARCHAR},");
            map.put("SPCL_ACCT_NAME", uptMngProjDO.getSpclAcctName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getAgtBusiNo())) { //代理业务号
            sqlUpdate.append(" AGT_BUSI_NO=#{AGT_BUSI_NO,jdbcType=VARCHAR},");
            map.put("AGT_BUSI_NO", uptMngProjDO.getAgtBusiNo());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getInspDate())) { //巡检日期
            sqlUpdate.append(" INSP_DATE=#{INSP_DATE,jdbcType=VARCHAR},");
            map.put("INSP_DATE", uptMngProjDO.getInspDate());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getLstInspDate())) { //最晚巡检日期
            sqlUpdate.append(" LST_INSP_DATE=#{LST_INSP_DATE,jdbcType=VARCHAR},");
            map.put("LST_INSP_DATE", uptMngProjDO.getLstInspDate());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getInspFileName())) { //巡检资料上传文件名
            sqlUpdate.append(" INSP_FILE_NAME=#{INSP_FILE_NAME,jdbcType=VARCHAR},");
            map.put("INSP_FILE_NAME", uptMngProjDO.getInspFileName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getInspUserName())) { //巡检人员
            sqlUpdate.append(" INSP_USER_NAME=#{INSP_USER_NAME,jdbcType=VARCHAR},");
            map.put("INSP_USER_NAME", uptMngProjDO.getInspUserName());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getInspStat())) { //01-已巡检02-未巡检
            sqlUpdate.append(" INSP_STAT=#{INSP_STAT,jdbcType=VARCHAR},");
            map.put("INSP_STAT", uptMngProjDO.getInspStat());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getSignStat())) { //00-初始状态10-已签约20-已解约
            sqlUpdate.append(" SIGN_STAT=#{SIGN_STAT,jdbcType=VARCHAR},");
            map.put("SIGN_STAT", uptMngProjDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getShortRmrk())) { //短备注
            sqlUpdate.append(" SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", uptMngProjDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getMidRmrk())) { //中备注
            sqlUpdate.append(" MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", uptMngProjDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptMngProjDO.getLongRmrk())) { //长备注
            sqlUpdate.append(" LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", uptMngProjDO.getLongRmrk());
        }
        sqlUpdate.deleteCharAt(sqlUpdate.length() - 1);
        String sql = "UPDATE  " + TABLE_NAME + " SET " + sqlUpdate + sqlWhere;
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptMngProjDO.toString());
            TrcLog.info(logFile, whereMngProjDO.toString());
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
    public List<MngProjDO> listMngProjDO(MngProjDO whereMngProjDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE 1=1 ");


        if (!StringTool.isNullOrEmpty(whereMngProjDO.getProjTp())) { //短备注
            sqlWhere.append(" AND  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
            map.put("WHERE_PROJ_TP", whereMngProjDO.getProjTp());
        }

        if (!StringTool.isNullOrEmpty(whereMngProjDO.getCustName())) { //短备注
            sqlWhere.append(" AND  CUST_NAME LIKE #{WHERE_CUST_NAME,jdbcType=VARCHAR} ");//
            map.put("WHERE_CUST_NAME", "%" + whereMngProjDO.getCustName() + "%");
        }

        if (!StringTool.isNullOrEmpty(whereMngProjDO.getBrch())) { //短备注
            sqlWhere.append(" AND  BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");//  所属机构
            map.put("WHERE_BRCH", whereMngProjDO.getBrch());
        }

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereMngProjDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<MngProjDO> mngProjDOList = new ArrayList<MngProjDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return mngProjDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            mngProjDOList.add(new MngProjDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return mngProjDOList;
    }


    /*
     *list获取表记录
     */
    public int deleteMngProjDO(MngProjDO whereMngProjDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereMngProjDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<MngProjDO> mngProjDOList = new ArrayList<MngProjDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


    /**
     *
     * 查询记录条数
     * @param whereMngProjDO
     * @param efftFlg 协议有效期
     * @return
     */
    public Map<String, Object> countTotNum(MngProjDO whereMngProjDO, String efftFlg) {
        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE 1=1 ");


        if (!StringTool.isNullOrEmpty(whereMngProjDO.getProjTp())) { //项目类型
            sqlWhere.append(" AND  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
            map.put("WHERE_PROJ_TP", whereMngProjDO.getProjTp());
        }

        if (!StringTool.isNullOrEmpty(whereMngProjDO.getCustName())) { //客户名称
            sqlWhere.append(" AND  CUST_NAME LIKE #{WHERE_CUST_NAME,jdbcType=VARCHAR} ");//
            map.put("WHERE_CUST_NAME", "%" + whereMngProjDO.getCustName() + "%");
        }

        //总行用户查询所有  非总行用户查询自己以及下级机构
        if (!StringTool.isNullOrEmpty(whereMngProjDO.getBrch())) {
            sqlWhere.append(" AND  ( BRCH=#{WHERE_BRCH1,jdbcType=VARCHAR}  OR BRCH IN (SELECT ID FROM T_SYS_OFFICE  WHERE PARENT_ID_LIST LIKE #{WHERE_BRCH2,jdbcType=VARCHAR}))");
            map.put("WHERE_BRCH1", whereMngProjDO.getBrch());
            map.put("WHERE_BRCH2", "%," + whereMngProjDO.getBrch() + "%,");
        }


        if (!StringTool.isNullOrEmpty(whereMngProjDO.getInspStat())) { //巡检状态
            sqlWhere.append(" AND  INSP_STAT=#{WHERE_INSP_STAT,jdbcType=VARCHAR} ");//  01-已巡检02-未巡检
            map.put("WHERE_INSP_STAT", whereMngProjDO.getInspStat());
        }

        if (!StringTool.isNullOrEmpty(whereMngProjDO.getSignStat())) { //签约状态
            sqlWhere.append(" AND  SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
            map.put("WHERE_SIGN_STAT", whereMngProjDO.getProjTp());
        }

        if (!StringTool.isNullOrEmpty(efftFlg)) { //协议有效期
            String nowDate = DateTool.getNowDate();
            //未过期
            if(MngProjDO.STAT_VALID_Y.equals(efftFlg)){
                sqlWhere.append(" AND  UNSIGN_DATE<=#{WHERE_UNSIGN_DATE,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
                map.put("WHERE_UNSIGN_DATE", nowDate);
            } else{
                sqlWhere.append(" AND  UNSIGN_DATE>#{WHERE_UNSIGN_DATE,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
                map.put("WHERE_UNSIGN_DATE", nowDate);
            }
        }

        String sql = "SELECT COUNT(1) AS TOT_NUM FROM " + TABLE_NAME + sqlWhere;
        JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
        List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, map);
        Map<String, Object> tmpMap = (Map<String, Object>) mapList.get(1);
        return tmpMap;
    }


    /**
     * 列表分页查询
     * @param whereMngProjDO
     * @param efftFlg 协议有效期
     * @return
     */
    public List<MngProjDO> listMngProjDOPage(MngProjDO whereMngProjDO,String efftFlg) {
        String logFile = PubUtil.getLogFile();
        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE 1=1 ");


        if (!StringTool.isNullOrEmpty(whereMngProjDO.getProjTp())) { //项目类型
            sqlWhere.append(" AND  PROJ_TP=#{WHERE_PROJ_TP,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
            map.put("WHERE_PROJ_TP", whereMngProjDO.getProjTp());
        }

        if (!StringTool.isNullOrEmpty(whereMngProjDO.getCustName())) { //客户名称
            sqlWhere.append(" AND  CUST_NAME LIKE #{WHERE_CUST_NAME,jdbcType=VARCHAR} ");
            map.put("WHERE_CUST_NAME", "%" + whereMngProjDO.getCustName() + "%");
        }

        //总行用户查询所有  非总行用户查询自己以及下级机构
        if (!StringTool.isNullOrEmpty(whereMngProjDO.getBrch())) {
            sqlWhere.append(" AND  ( BRCH=#{WHERE_BRCH1,jdbcType=VARCHAR}  OR BRCH IN (SELECT ID FROM T_SYS_OFFICE  WHERE PARENT_ID_LIST LIKE #{WHERE_BRCH2,jdbcType=VARCHAR}))");
            map.put("WHERE_BRCH1", whereMngProjDO.getBrch());
            map.put("WHERE_BRCH2", "%," + whereMngProjDO.getBrch() + "%,");
        }


        if (!StringTool.isNullOrEmpty(whereMngProjDO.getInspStat())) { //巡检状态
            sqlWhere.append(" AND  INSP_STAT=#{WHERE_INSP_STAT,jdbcType=VARCHAR} ");//  01-已巡检02-未巡检
            map.put("WHERE_INSP_STAT", whereMngProjDO.getInspStat());
        }

        if (!StringTool.isNullOrEmpty(whereMngProjDO.getSignStat())) { //签约状态
            sqlWhere.append(" AND  SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
            map.put("WHERE_SIGN_STAT", whereMngProjDO.getProjTp());
        }

        if (!StringTool.isNullOrEmpty(efftFlg)) { //协议有效期
            String nowDate = DateTool.getNowDate();
            //未过期
            if(MngProjDO.STAT_VALID_Y.equals(efftFlg)){
                sqlWhere.append(" AND  UNSIGN_DATE<=#{WHERE_UNSIGN_DATE,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
                map.put("WHERE_UNSIGN_DATE", nowDate);
            } else{
                sqlWhere.append(" AND  UNSIGN_DATE>#{WHERE_UNSIGN_DATE,jdbcType=VARCHAR} ");//  01-代收02-代付03-缴费
                map.put("WHERE_UNSIGN_DATE", nowDate);
            }
        }



        String sql = String.format("SELECT * FROM %s A %s ", TABLE_NAME, sqlWhere.toString());


        List<Object> resList = null;

        try{
            int reqRecNum = (int) AppHeadUtil.getReqRecNum();
            int strRecSer = (int) AppHeadUtil.getStrRecSer();
            int start = (strRecSer - 1) * reqRecNum + 1;
            int end = start + reqRecNum - 1;
            resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
        }catch (Exception e){
            TrcLog.info(logFile, whereMngProjDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<MngProjDO> mngProjDOList = new ArrayList<MngProjDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return mngProjDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            mngProjDOList.add(new MngProjDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return mngProjDOList;

    }
}

