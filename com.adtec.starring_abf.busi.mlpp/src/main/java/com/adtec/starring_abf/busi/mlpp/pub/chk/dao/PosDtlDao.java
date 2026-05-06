package com.adtec.starring_abf.busi.mlpp.pub.chk.dao;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.PosDtlDO;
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
 * 类名称  : PosDtlDao
 * 功能说明: 收单对账明细表
 */
public class PosDtlDao {

    private static final String TABLE_NAME = "T_MLPP_POS_DTL";

    private static PosDtlDao inst = null;

    public static synchronized PosDtlDao getInstance() {

        if (inst == null) {
            inst = new PosDtlDao();
        }
        return inst;
    }


    /*
     *get获取表记录
     */
    public PosDtlDO getPosDtlDO(PosDtlDO wherePosDtlDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  POS_SEQ=#{WHERE_POS_SEQ,jdbcType=VARCHAR} ");//  收单通知流水
        map.put("WHERE_POS_SEQ", wherePosDtlDO.getPosSeq());
        if(!StringTool.isNullOrEmpty(wherePosDtlDO.getTranDate())){
            sqlWhere.append(" AND  TRAN_DATE=#{WHERE_TRAN_DATE,jdbcType=VARCHAR} ");//  交易日期
            map.put("WHERE_TRAN_DATE", wherePosDtlDO.getTranDate());
        }
        sqlWhere.append(" AND  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  平台商户号
        map.put("WHERE_BUSI_NO", wherePosDtlDO.getBusiNo());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, wherePosDtlDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        PosDtlDO posDtlDO = new PosDtlDO((Map<String, Object>) resList.get(1));
        return posDtlDO;
    }


    /*
     *单笔新增表记录
     */
    public void insertPosDtl(PosDtlDO posDtlDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();//表字段
        StringBuffer sqlVaule = new StringBuffer();//表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";


        if (!StringTool.isNullOrEmpty(posDtlDO.getChkDate())) {// HHMMSS
            sqlField.append(" CHK_DATE,");
            sqlVaule.append("#{CHK_DATE,jdbcType=VARCHAR},");
            map.put("CHK_DATE", posDtlDO.getChkDate());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getChkStat())) {// YYYYMMDD
            sqlField.append(" CHK_STAT,");
            sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
            map.put("CHK_STAT", posDtlDO.getChkStat());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getTime())) {// HHMMSS
            sqlField.append(" TIME,");
            sqlVaule.append("#{TIME,jdbcType=VARCHAR},");
            map.put("TIME", posDtlDO.getTime());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getPosSeq())) {// 收单通知流水
            sqlField.append(" POS_SEQ,");
            sqlVaule.append("#{POS_SEQ,jdbcType=VARCHAR},");
            map.put("POS_SEQ", posDtlDO.getPosSeq());
        }
        sqlField.append(" TRAN_AMT,"); //单位元
        sqlVaule.append("#{TRAN_AMT,jdbcType=DOUBLE},");
        map.put("TRAN_AMT", posDtlDO.getTranAmt());
        if (!StringTool.isNullOrEmpty(posDtlDO.getMerOrdNo())) {// 渠道请求收单流水号
            sqlField.append(" MER_ORD_NO,");
            sqlVaule.append("#{MER_ORD_NO,jdbcType=VARCHAR},");
            map.put("MER_ORD_NO", posDtlDO.getMerOrdNo());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getOrigPosSeq())) {// 原消费收单流水号
            sqlField.append(" ORIG_POS_SEQ,");
            sqlVaule.append("#{ORIG_POS_SEQ,jdbcType=VARCHAR},");
            map.put("ORIG_POS_SEQ", posDtlDO.getOrigPosSeq());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getOrigMerOrdNo())) {// 原商户订单号
            sqlField.append(" ORIG_MER_ORD_NO,");
            sqlVaule.append("#{ORIG_MER_ORD_NO,jdbcType=VARCHAR},");
            map.put("ORIG_MER_ORD_NO", posDtlDO.getOrigMerOrdNo());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getMertNo())) {// 收单商户号
            sqlField.append(" MERT_NO,");
            sqlVaule.append("#{MERT_NO,jdbcType=VARCHAR},");
            map.put("MERT_NO", posDtlDO.getMertNo());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getTranDate())) {// 交易日期
            sqlField.append(" TRAN_DATE,");
            sqlVaule.append("#{TRAN_DATE,jdbcType=VARCHAR},");
            map.put("TRAN_DATE", posDtlDO.getTranDate());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getBusiNo())) {// 平台商户号
            sqlField.append(" BUSI_NO,");
            sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
            map.put("BUSI_NO", posDtlDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getPayPosts())) {// 支付方式本行卡支付、他行卡支付、微信支付、支付宝支付、银联云闪付
            sqlField.append(" PAY_POSTS,");
            sqlVaule.append("#{PAY_POSTS,jdbcType=VARCHAR},");
            map.put("PAY_POSTS", posDtlDO.getPayPosts());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getPayNo())) {// 手续费金额
            sqlField.append(" PAY_NO,");
            sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
            map.put("PAY_NO", posDtlDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getPayBillNo())) {// 手续费金额
            sqlField.append(" PAY_BILL_NO,");
            sqlVaule.append("#{PAY_BILL_NO,jdbcType=VARCHAR},");
            map.put("PAY_BILL_NO", posDtlDO.getPayBillNo());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getPayBillSer())) {// 手续费金额
            sqlField.append(" PAY_BILL_SER,");
            sqlVaule.append("#{PAY_BILL_SER,jdbcType=VARCHAR},");
            map.put("PAY_BILL_SER", posDtlDO.getPayBillSer());
        }
        sqlField.append(" FEE_AMT,"); //手续费金额
        sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
        map.put("FEE_AMT", posDtlDO.getFeeAmt());
        if (!StringTool.isNullOrEmpty(posDtlDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", posDtlDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", posDtlDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", posDtlDO.getLongRmrk());
        }
        if (!StringTool.isNullOrEmpty(posDtlDO.getDac())) {// DAC
            sqlField.append(" DAC,");
            sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
            map.put("DAC", posDtlDO.getDac());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "posDtlDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES (" + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        //TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, posDtlDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }


    /*
     *更新表记录
     */
    public int updatePosDtl(PosDtlDO uptPosDtlDO, PosDtlDO wherePosDtlDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();


        sqlWhere.append(" WHERE  POS_SEQ=#{WHERE_POS_SEQ,jdbcType=VARCHAR} ");//  收单通知流水
        map.put("WHERE_POS_SEQ", wherePosDtlDO.getPosSeq());
        sqlWhere.append(" AND  TRAN_DATE=#{WHERE_TRAN_DATE,jdbcType=VARCHAR} ");//  交易日期
        map.put("WHERE_TRAN_DATE", wherePosDtlDO.getTranDate());
        sqlWhere.append(" AND  BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");//  平台商户号
        map.put("WHERE_BUSI_NO", wherePosDtlDO.getBusiNo());

        sqlUpdate.append(" SET CHK_DATE=#{CHK_DATE,jdbcType=VARCHAR}");
        map.put("CHK_DATE", uptPosDtlDO.getChkDate());

        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getChkStat())) { //YYYYMMDD
            sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
            map.put("CHK_STAT", uptPosDtlDO.getChkStat());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getTime())) { //HHMMSS
            sqlUpdate.append(", TIME=#{TIME,jdbcType=VARCHAR}");
            map.put("TIME", uptPosDtlDO.getTime());
        }
        if (uptPosDtlDO.getTranAmt() > 0.001) {//单位元
            sqlUpdate.append(", TRAN_AMT=#{TRAN_AMT,jdbcType=DOUBLE}");
            map.put("TRAN_AMT", uptPosDtlDO.getTranAmt());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getMerOrdNo())) { //渠道请求收单流水号
            sqlUpdate.append(", MER_ORD_NO=#{MER_ORD_NO,jdbcType=VARCHAR}");
            map.put("MER_ORD_NO", uptPosDtlDO.getMerOrdNo());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getOrigPosSeq())) { //原消费收单流水号
            sqlUpdate.append(", ORIG_POS_SEQ=#{ORIG_POS_SEQ,jdbcType=VARCHAR}");
            map.put("ORIG_POS_SEQ", uptPosDtlDO.getOrigPosSeq());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getOrigMerOrdNo())) { //原商户订单号
            sqlUpdate.append(", ORIG_MER_ORD_NO=#{ORIG_MER_ORD_NO,jdbcType=VARCHAR}");
            map.put("ORIG_MER_ORD_NO", uptPosDtlDO.getOrigMerOrdNo());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getMertNo())) { //收单商户号
            sqlUpdate.append(", MERT_NO=#{MERT_NO,jdbcType=VARCHAR}");
            map.put("MERT_NO", uptPosDtlDO.getMertNo());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getPayPosts())) { //支付方式本行卡支付、他行卡支付、微信支付、支付宝支付、银联云闪付
            sqlUpdate.append(", PAY_POSTS=#{PAY_POSTS,jdbcType=VARCHAR}");
            map.put("PAY_POSTS", uptPosDtlDO.getPayPosts());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getPayNo())) { //手续费金额
            sqlUpdate.append(", PAY_NO=#{PAY_NO,jdbcType=VARCHAR}");
            map.put("PAY_NO", uptPosDtlDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getPayBillNo())) { //手续费金额
            sqlUpdate.append(", PAY_BILL_NO=#{PAY_BILL_NO,jdbcType=VARCHAR}");
            map.put("PAY_BILL_NO", uptPosDtlDO.getPayBillNo());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getPayBillSer())) { //手续费金额
            sqlUpdate.append(", PAY_BILL_SER=#{PAY_BILL_SER,jdbcType=VARCHAR}");
            map.put("PAY_BILL_SER", uptPosDtlDO.getPayBillSer());
        }
        if (uptPosDtlDO.getFeeAmt() > 0.001) {//手续费金额
            sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
            map.put("FEE_AMT", uptPosDtlDO.getFeeAmt());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getShortRmrk())) { //短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptPosDtlDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getMidRmrk())) { //中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptPosDtlDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getLongRmrk())) { //长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptPosDtlDO.getLongRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptPosDtlDO.getDac())) { //DAC
            sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
            map.put("DAC", uptPosDtlDO.getDac());
        }
        String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptPosDtlDO.toString());
            TrcLog.info(logFile, wherePosDtlDO.toString());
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
    public List<PosDtlDO> listPosDtlDO(PosDtlDO wherePosDtlDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");
        map.put("WHERE_CHK_DATE", wherePosDtlDO.getChkDate());
        sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
        map.put("WHERE_BUSI_NO", wherePosDtlDO.getBusiNo());
        sqlWhere.append(" AND CHK_STAT=#{WHERE_CHK_STAT,jdbcType=VARCHAR} ");
        map.put("WHERE_CHK_STAT", wherePosDtlDO.getChkStat());


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, wherePosDtlDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<PosDtlDO> posDtlDOList = new ArrayList<PosDtlDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return posDtlDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            posDtlDOList.add(new PosDtlDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return posDtlDOList;
    }

    /*
     *list获取表记录
     */
    public int deletePosDtlDO(String chkDate) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE CHK_DATE=#{WHERE_CHK_DATE,jdbcType=VARCHAR} ");
        map.put("WHERE_CHK_DATE", chkDate);
//        sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
//        map.put("WHERE_BUSI_NO", busiNo);


        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, "当前sql语句为" + sql);
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<PosDtlDO> posDtlDOList = new ArrayList<PosDtlDO>();
        int rec = (int) resList.get(0);
        return rec;
    }


}

