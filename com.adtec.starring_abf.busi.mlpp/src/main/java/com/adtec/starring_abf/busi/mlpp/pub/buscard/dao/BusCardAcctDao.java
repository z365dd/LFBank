package com.adtec.starring_abf.busi.mlpp.pub.buscard.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/*
 * 系统名称: 金融交易云
 * 类名称  : AcctDao
 * 功能说明: 公交卡账户表
 */
public class BusCardAcctDao {

    private static final String TABLE_NAME = "T_BUSCARD_ACCT";

    private static BusCardAcctDao inst = null;

    public static synchronized BusCardAcctDao getInstance() {

        if (inst == null) {
            inst = new BusCardAcctDao();
        }
        return inst;
    }

    /**
     * 根据appid获取公交卡信息
     *
     * @param appId
     * @return
     */
    public BusCardAcctDO getBusCardAcctById(String appId) {
        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");// 账号
        map.put("WHERE_APP_ID", appId);

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        BusCardAcctDO BusCardAcctDO = new BusCardAcctDO((Map<String, Object>) resList.get(1));
        return BusCardAcctDO;
    }

    /**
     * 根据卡号获取已激活的卡
     *
     * @param acct
     * @return
     */
    public BusCardAcctDO getActiveBusCardByAcct(String acct) {
        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
        map.put("WHERE_ACCT", acct);
        sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
        map.put("WHERE_STAT", BusCardAcctDO.STAT_ACTIVE);

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        BusCardAcctDO BusCardAcctDO = new BusCardAcctDO((Map<String, Object>) resList.get(1));
        return BusCardAcctDO;
    }

    /**
     * 根据卡号获取非退卡成功状态的公交卡
     *
     * @param acct
     * @return
     */
    public BusCardAcctDO getNotRtnSuccBuscard(String acct) {
        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");// 账号
        map.put("WHERE_ACCT", acct);
        sqlWhere.append(" AND STAT!=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
        map.put("WHERE_STAT", BusCardAcctDO.STAT_RTN_SUCC);

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        BusCardAcctDO BusCardAcctDO = new BusCardAcctDO((Map<String, Object>) resList.get(1));
        return BusCardAcctDO;
    }

    /*
     * 单笔新增表记录
     */
    public void insertAcct(BusCardAcctDO BusCardAcctDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();// 表字段
        StringBuffer sqlVaule = new StringBuffer();// 表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";

        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getAppId())) {// 应用标识号
            sqlField.append(" APP_ID,");
            sqlVaule.append("#{APP_ID,jdbcType=VARCHAR},");
            map.put("APP_ID", BusCardAcctDO.getAppId());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getAcct())) {// 账号
            sqlField.append(" ACCT,");
            sqlVaule.append("#{ACCT,jdbcType=VARCHAR},");
            map.put("ACCT", BusCardAcctDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getAcctName())) {// 账户名称
            sqlField.append(" ACCT_NAME,");
            sqlVaule.append("#{ACCT_NAME,jdbcType=VARCHAR},");
            map.put("ACCT_NAME", BusCardAcctDO.getAcctName());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getCertTp())) {// 证件类型
            sqlField.append(" CERT_TP,");
            sqlVaule.append("#{CERT_TP,jdbcType=VARCHAR},");
            map.put("CERT_TP", BusCardAcctDO.getCertTp());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getCertNo())) {// 证件号码
            sqlField.append(" CERT_NO,");
            sqlVaule.append("#{CERT_NO,jdbcType=VARCHAR},");
            map.put("CERT_NO", BusCardAcctDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getCustNo())) {// 客户号
            sqlField.append(" CUST_NO,");
            sqlVaule.append("#{CUST_NO,jdbcType=VARCHAR},");
            map.put("CUST_NO", BusCardAcctDO.getCustNo());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getOpenCustBrch())) {// 开户机构
            sqlField.append(" OPEN_CUST_BRCH,");
            sqlVaule.append("#{OPEN_CUST_BRCH,jdbcType=VARCHAR},");
            map.put("OPEN_CUST_BRCH", BusCardAcctDO.getOpenCustBrch());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getOpenCustBrchName())) {// 开户机构名称
            sqlField.append(" OPEN_CUST_BRCH_NAME,");
            sqlVaule.append("#{OPEN_CUST_BRCH_NAME,jdbcType=VARCHAR},");
            map.put("OPEN_CUST_BRCH_NAME", BusCardAcctDO.getOpenCustBrchName());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getPhoneNo())) {// 手机号码
            sqlField.append(" PHONE_NO,");
            sqlVaule.append("#{PHONE_NO,jdbcType=VARCHAR},");
            map.put("PHONE_NO", BusCardAcctDO.getPhoneNo());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getAddr())) {// 地址
            sqlField.append(" ADDR,");
            sqlVaule.append("#{ADDR,jdbcType=VARCHAR},");
            map.put("ADDR", BusCardAcctDO.getAddr());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getStat())) {// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            sqlField.append(" STAT,");
            sqlVaule.append("#{STAT,jdbcType=VARCHAR},");
            map.put("STAT", BusCardAcctDO.getStat());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getEfftDate())) {// 激活日期
            sqlField.append(" EFFT_DATE,");
            sqlVaule.append("#{EFFT_DATE,jdbcType=VARCHAR},");
            map.put("EFFT_DATE", BusCardAcctDO.getEfftDate());
        }
        sqlField.append(" DEPOT_AMT,"); // 押金金额
        sqlVaule.append("#{DEPOT_AMT,jdbcType=DOUBLE},");
        map.put("DEPOT_AMT", BusCardAcctDO.getDepotAmt());
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getCardTp())) {// 卡类型
            sqlField.append(" CARD_TP,");
            sqlVaule.append("#{CARD_TP,jdbcType=VARCHAR},");
            map.put("CARD_TP", BusCardAcctDO.getCardTp());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getCardTp())) {// 卡种
            sqlField.append(" CARD_KD,");
            sqlVaule.append("#{CARD_KD,jdbcType=VARCHAR},");
            map.put("CARD_KD", BusCardAcctDO.getCardKd());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getRfndTp())) {// 1:丢失退卡2：自然损坏退卡3：人为损坏退卡4：其它
            sqlField.append(" RFND_TP,");
            sqlVaule.append("#{RFND_TP,jdbcType=VARCHAR},");
            map.put("RFND_TP", BusCardAcctDO.getRfndTp());
        }
        sqlField.append(" RFND_AMT,"); // 退款金额
        sqlVaule.append("#{RFND_AMT,jdbcType=DOUBLE},");
        map.put("RFND_AMT", BusCardAcctDO.getRfndAmt());
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getRfndDate())) {// 退款日期
            sqlField.append(" RFND_DATE,");
            sqlVaule.append("#{RFND_DATE,jdbcType=VARCHAR},");
            map.put("RFND_DATE", BusCardAcctDO.getRfndDate());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getRfndSeq())) {// 退款流水
            sqlField.append(" RFND_SEQ,");
            sqlVaule.append("#{RFND_SEQ,jdbcType=VARCHAR},");
            map.put("RFND_SEQ", BusCardAcctDO.getRfndSeq());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getSignStat())) {// 00-初始10-已签约20-已解约
            sqlField.append(" SIGN_STAT,");
            sqlVaule.append("#{SIGN_STAT,jdbcType=VARCHAR},");
            map.put("SIGN_STAT", BusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getSignProtNo())) {// 规则：卡号+appid
            sqlField.append(" SIGN_PROT_NO,");
            sqlVaule.append("#{SIGN_PROT_NO,jdbcType=VARCHAR},");
            map.put("SIGN_PROT_NO", BusCardAcctDO.getSignProtNo());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getBrch())) {// 退卡机构
            sqlField.append(" BRCH,");
            sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
            map.put("BRCH", BusCardAcctDO.getBrch());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getTlrNo())) {// 退卡柜员
            sqlField.append(" TLR_NO,");
            sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
            map.put("TLR_NO", BusCardAcctDO.getTlrNo());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getMovStat())) {// Y-老系统迁移卡N-新系统激活
            sqlField.append(" MOV_STAT,");
            sqlVaule.append("#{MOV_STAT,jdbcType=VARCHAR},");
            map.put("MOV_STAT", BusCardAcctDO.getMovStat());
        }
        sqlField.append(" LAST_UPT_TIME,");
        sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", BusCardAcctDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", BusCardAcctDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(BusCardAcctDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", BusCardAcctDO.getLongRmrk());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "BusCardAcctDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
                + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        // TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, BusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }

    /*
     * 更新表记录
     */
    public int updateAcct(BusCardAcctDO uptBusCardAcctDO, BusCardAcctDO whereBusCardAcctDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
        map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());

        // 最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getAcct())) { // 账户
            sqlUpdate.append(", ACCT=#{ACCT,jdbcType=VARCHAR}");
            map.put("ACCT", uptBusCardAcctDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getAcctName())) { // 账户名称
            sqlUpdate.append(", ACCT_NAME=#{ACCT_NAME,jdbcType=VARCHAR}");
            map.put("ACCT_NAME", uptBusCardAcctDO.getAcctName());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getCertTp())) { // 证件类型
            sqlUpdate.append(", CERT_TP=#{CERT_TP,jdbcType=VARCHAR}");
            map.put("CERT_TP", uptBusCardAcctDO.getCertTp());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getCertNo())) { // 证件号码
            sqlUpdate.append(", CERT_NO=#{CERT_NO,jdbcType=VARCHAR}");
            map.put("CERT_NO", uptBusCardAcctDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getCustNo())) { // 客户号
            sqlUpdate.append(", CUST_NO=#{CUST_NO,jdbcType=VARCHAR}");
            map.put("CUST_NO", uptBusCardAcctDO.getCustNo());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getOpenCustBrch())) { // 开户机构
            sqlUpdate.append(", OPEN_CUST_BRCH=#{OPEN_CUST_BRCH,jdbcType=VARCHAR}");
            map.put("OPEN_CUST_BRCH", uptBusCardAcctDO.getOpenCustBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getOpenCustBrchName())) { // 开户机构名称
            sqlUpdate.append(", OPEN_CUST_BRCH_NAME=#{OPEN_CUST_BRCH_NAME,jdbcType=VARCHAR}");
            map.put("OPEN_CUST_BRCH_NAME", uptBusCardAcctDO.getOpenCustBrchName());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getPhoneNo())) { // 手机号码
            sqlUpdate.append(", PHONE_NO=#{PHONE_NO,jdbcType=VARCHAR}");
            map.put("PHONE_NO", uptBusCardAcctDO.getPhoneNo());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getAddr())) { // 地址
            sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
            map.put("ADDR", uptBusCardAcctDO.getAddr());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getStat())) { // 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            sqlUpdate.append(", STAT=#{STAT,jdbcType=VARCHAR}");
            map.put("STAT", uptBusCardAcctDO.getStat());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getEfftDate())) { // 激活日期
            sqlUpdate.append(", EFFT_DATE=#{EFFT_DATE,jdbcType=VARCHAR}");
            map.put("EFFT_DATE", uptBusCardAcctDO.getEfftDate());
        }
        if (uptBusCardAcctDO.getDepotAmt() > 0.001) {// 押金金额
            sqlUpdate.append(", DEPOT_AMT=#{DEPOT_AMT,jdbcType=DOUBLE}");
            map.put("DEPOT_AMT", uptBusCardAcctDO.getDepotAmt());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getCardTp())) { // 卡类型
            sqlUpdate.append(", CARD_TP=#{CARD_TP,jdbcType=VARCHAR}");
            map.put("CARD_TP", uptBusCardAcctDO.getCardTp());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getCardKd())) { // 卡种
            sqlUpdate.append(", CARD_KD=#{CARD_KD,jdbcType=VARCHAR}");
            map.put("CARD_KD", uptBusCardAcctDO.getCardKd());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getRegDate())) { // 登记日期
            sqlUpdate.append(", REG_DATE=#{REG_DATE,jdbcType=VARCHAR}");
            map.put("REG_DATE", uptBusCardAcctDO.getRegDate());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getRfndTp())) { // 1:丢失退卡2：自然损坏退卡3：人为损坏退卡4：其它
            sqlUpdate.append(", RFND_TP=#{RFND_TP,jdbcType=VARCHAR}");
            map.put("RFND_TP", uptBusCardAcctDO.getRfndTp());
        }
        if (uptBusCardAcctDO.getRfndAmt() > 0.001) {// 退款金额
            sqlUpdate.append(", RFND_AMT=#{RFND_AMT,jdbcType=DOUBLE}");
            map.put("RFND_AMT", uptBusCardAcctDO.getRfndAmt());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getRfndDate())) { // 退款日期
            sqlUpdate.append(", RFND_DATE=#{RFND_DATE,jdbcType=VARCHAR}");
            map.put("RFND_DATE", uptBusCardAcctDO.getRfndDate());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getRfndSeq())) { // 退款流水
            sqlUpdate.append(", RFND_SEQ=#{RFND_SEQ,jdbcType=VARCHAR}");
            map.put("RFND_SEQ", uptBusCardAcctDO.getRfndSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getSignStat())) { // 00-初始10-已签约20-已解约
            sqlUpdate.append(", SIGN_STAT=#{SIGN_STAT,jdbcType=VARCHAR}");
            map.put("SIGN_STAT", uptBusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getSignProtNo())) { // 规则：卡号+appid
            sqlUpdate.append(", SIGN_PROT_NO=#{SIGN_PROT_NO,jdbcType=VARCHAR}");
            map.put("SIGN_PROT_NO", uptBusCardAcctDO.getSignProtNo());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getBrch())) { // 退卡机构
            sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
            map.put("BRCH", uptBusCardAcctDO.getBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getTlrNo())) { // 退卡柜员
            sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
            map.put("TLR_NO", uptBusCardAcctDO.getTlrNo());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getMovStat())) { // Y-老系统迁移卡N-新系统激活
            sqlUpdate.append(", MOV_STAT=#{MOV_STAT,jdbcType=VARCHAR}");
            map.put("MOV_STAT", uptBusCardAcctDO.getMovStat());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getShortRmrk())) { // 短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptBusCardAcctDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getMidRmrk())) { // 中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptBusCardAcctDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getLongRmrk())) { // 长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptBusCardAcctDO.getLongRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getRegTime())) { // 登记时间
            sqlUpdate.append(", REG_TIME=#{REG_TIME,jdbcType=VARCHAR}");
            map.put("REG_TIME", uptBusCardAcctDO.getRegTime());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getReqSeq())) { // 请求流水
            sqlUpdate.append(", REQ_SEQ=#{REQ_SEQ,jdbcType=VARCHAR}");
            map.put("REQ_SEQ", uptBusCardAcctDO.getReqSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBusCardAcctDO.getOthSeq())) { // 公交流水
            sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
            map.put("OTH_SEQ", uptBusCardAcctDO.getOthSeq());
        }
        String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptBusCardAcctDO.toString());
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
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

    /**
     * 查询全部
     *
     * @param whereBusCardAcctDO
     * @return
     */
    public List<BusCardAcctDO> listBusCardAcctDO(BusCardAcctDO whereBusCardAcctDO) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE 1=1 ");
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAppId())) {
            sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAcct())) {
            sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_ACCT", whereBusCardAcctDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getStat())) {
            sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", whereBusCardAcctDO.getStat());
        }

        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getCertNo())) {
            sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CERT_NO", whereBusCardAcctDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRfndTp())) {
            sqlWhere.append(" AND RFND_TP=#{WHERE_RFND_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_TP", whereBusCardAcctDO.getRfndTp());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getSignStat())) {
            sqlWhere.append(" AND SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_SIGN_STAT", whereBusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRegDate())) {
            sqlWhere.append(" AND REG_DATE=#{WHERE_REG_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_REG_DATE", whereBusCardAcctDO.getRegDate());
        }
        sqlWhere.append(" ORDER BY ACCT ");

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BusCardAcctDO> BusCardAcctDOList = new ArrayList<BusCardAcctDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return BusCardAcctDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            BusCardAcctDOList.add(new BusCardAcctDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return BusCardAcctDOList;
    }

    /**
     * 翻页查询
     *
     * @param whereBusCardAcctDO
     * @return
     */
    public List<BusCardAcctDO> listBusCardAcctDOPage(BusCardAcctDO whereBusCardAcctDO) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE 1=1 ");
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAppId())) {
            sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAcct())) {
            sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_ACCT", whereBusCardAcctDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getStat())) {
            sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", whereBusCardAcctDO.getStat());
        }

        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getCertNo())) {
            sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CERT_NO", whereBusCardAcctDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRfndTp())) {
            sqlWhere.append(" AND RFND_TP=#{WHERE_RFND_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_TP", whereBusCardAcctDO.getRfndTp());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getSignStat())) {
            sqlWhere.append(" AND SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_SIGN_STAT", whereBusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRegDate())) {
            sqlWhere.append(" AND REG_DATE=#{WHERE_REG_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_REG_DATE", whereBusCardAcctDO.getRegDate());
        }
        sqlWhere.append(" ORDER BY REG_DATE DESC, ACCT ASC ");

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            int reqRecNum = (int) AppHeadUtil.getReqRecNum();
            int strRecSer = (int) AppHeadUtil.getStrRecSer();
            int start = (strRecSer - 1) * reqRecNum + 1;
            int end = start + reqRecNum - 1;
            resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BusCardAcctDO> BusCardAcctDOList = new ArrayList<BusCardAcctDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return BusCardAcctDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            BusCardAcctDOList.add(new BusCardAcctDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return BusCardAcctDOList;
    }

    /**
     * 汇总统计
     *
     * @param whereBusCardAcctDO
     * @return
     */
    public Map<String, Object> countTotal(BusCardAcctDO whereBusCardAcctDO) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE 1=1 ");
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAppId())) {
            sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAcct())) {
            sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_ACCT", whereBusCardAcctDO.getAcct());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getStat())) {
            sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", whereBusCardAcctDO.getStat());
        }

        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getCertNo())) {
            sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CERT_NO", whereBusCardAcctDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRfndTp())) {
            sqlWhere.append(" AND RFND_TP=#{WHERE_RFND_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_TP", whereBusCardAcctDO.getRfndTp());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getSignStat())) {
            sqlWhere.append(" AND SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_SIGN_STAT", whereBusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRegDate())) {
            sqlWhere.append(" AND REG_DATE=#{WHERE_REG_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_REG_DATE", whereBusCardAcctDO.getRegDate());
        }

        String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return null;
        }
        Map<String, Object> object = (Map<String, Object>) resList.get(1);
        return object;
    }

    /**
     * 退卡查询特殊方法
     *
     * @param whereBusCardAcctDO
     * @return
     */
    public List<BusCardAcctDO> listBusCardAcctDORtn(BusCardAcctDO whereBusCardAcctDO, String stat, int pagNum, int reqRecNum) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE 1=1 ");
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAppId())) {
            sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAcct())) {
            sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_ACCT", whereBusCardAcctDO.getAcct());
        }

        /**
         * 0-已登记未退款 1-已退款
         */
        if ("1".equals(stat)) {
            sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", BusCardAcctDO.STAT_RTN_SUCC);
        } else if ("0".equals(stat)) {
            //查询卡种为英才卡且激活状态不是未激活的
            sqlWhere.append(" AND ( ( CARD_KD=#{WHERE_CARD_KD,jdbcType=VARCHAR} ");
            map.put("WHERE_CARD_KD", BusCardAcctDO.CARD_KD_FREE_DEPOT);
            sqlWhere.append(" AND STAT=#{WHERE_STAT_ACTIVE,jdbcType=VARCHAR} )");
            map.put("WHERE_STAT_ACTIVE", BusCardAcctDO.STAT_ACTIVE);
            sqlWhere.append(" OR ( STAT LIKE #{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", "2%");
            sqlWhere.append(" AND STAT != #{WHERE_STAT_SUCC,jdbcType=VARCHAR} ) )");
            map.put("WHERE_STAT_SUCC", BusCardAcctDO.STAT_RTN_SUCC);
        } else if (StringTool.isNullOrEmpty(stat)) {
            //查询卡种为英才卡且激活状态不是未激活的
            sqlWhere.append(" AND ( ( CARD_KD=#{WHERE_CARD_KD,jdbcType=VARCHAR} ");
            map.put("WHERE_CARD_KD", BusCardAcctDO.CARD_KD_FREE_DEPOT);
            sqlWhere.append(" AND STAT=#{WHERE_STAT_ACTIVE,jdbcType=VARCHAR} )");
            map.put("WHERE_STAT_ACTIVE", BusCardAcctDO.STAT_ACTIVE);
            sqlWhere.append(" OR STAT LIKE #{WHERE_STAT,jdbcType=VARCHAR} )");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", "2%");
        }

        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getCertNo())) {
            sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CERT_NO", whereBusCardAcctDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRfndTp())) {
            sqlWhere.append(" AND RFND_TP=#{WHERE_RFND_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_TP", whereBusCardAcctDO.getRfndTp());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getSignStat())) {
            sqlWhere.append(" AND SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_SIGN_STAT", whereBusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRegDate())) {
            sqlWhere.append(" AND REG_DATE=#{WHERE_REG_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_REG_DATE", whereBusCardAcctDO.getRegDate());
        }
        sqlWhere.append(" ORDER BY ACCT ");
        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
//			int reqRecNum = (int) AppHeadUtil.getReqRecNum();
//			int strRecSer = (int) AppHeadUtil.getStrRecSer();
            TrcLog.info(logFile, "reqRecNum为[" + reqRecNum + "]");
            int start = (pagNum - 1) * reqRecNum + 1;
            int end = start + reqRecNum - 1;
            TrcLog.info(logFile, "start为[" + start + "]");
            TrcLog.info(logFile, "end为[" + end + "]");
            resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
//			resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BusCardAcctDO> BusCardAcctDOList = new ArrayList<BusCardAcctDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return BusCardAcctDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            BusCardAcctDOList.add(new BusCardAcctDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return BusCardAcctDOList;
    }

    /**
     * 退卡分页查询特殊方法前记录数量汇总
     *
     * @param whereBusCardAcctDO
     * @param stat
     * @return
     */
    public Map<String, Object> countTotal(BusCardAcctDO whereBusCardAcctDO, String stat) {

        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE 1=1 ");
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAppId())) {
            sqlWhere.append(" AND APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getAcct())) {
            sqlWhere.append(" AND ACCT=#{WHERE_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_ACCT", whereBusCardAcctDO.getAcct());
        }

        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getCertNo())) {
            sqlWhere.append(" AND CERT_NO=#{WHERE_CERT_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CERT_NO", whereBusCardAcctDO.getCertNo());
        }

        /**
         * 0-已登记未退款 1-已退款
         */
        if ("1".equals(stat)) {
            sqlWhere.append(" AND STAT=#{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", BusCardAcctDO.STAT_RTN_SUCC);
        } else if ("0".equals(stat)) {
            //查询卡种为英才卡且激活状态不是未激活的
            sqlWhere.append(" AND ( ( CARD_KD=#{WHERE_CARD_KD,jdbcType=VARCHAR} ");
            map.put("WHERE_CARD_KD", BusCardAcctDO.CARD_KD_FREE_DEPOT);
            sqlWhere.append(" AND STAT=#{WHERE_STAT_ACTIVE,jdbcType=VARCHAR} )");
            map.put("WHERE_STAT_ACTIVE", BusCardAcctDO.STAT_ACTIVE);
            sqlWhere.append(" OR ( STAT LIKE #{WHERE_STAT,jdbcType=VARCHAR} ");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", "2%");
            sqlWhere.append(" AND STAT != #{WHERE_STAT_SUCC,jdbcType=VARCHAR} ) )");
            map.put("WHERE_STAT_SUCC", BusCardAcctDO.STAT_RTN_SUCC);
        } else if (StringTool.isNullOrEmpty(stat)) {
            //查询卡种为英才卡且激活状态不是未激活的
            sqlWhere.append(" AND ( ( CARD_KD=#{WHERE_CARD_KD,jdbcType=VARCHAR} ");
            map.put("WHERE_CARD_KD", BusCardAcctDO.CARD_KD_FREE_DEPOT);
            sqlWhere.append(" AND STAT=#{WHERE_STAT_ACTIVE,jdbcType=VARCHAR} )");
            map.put("WHERE_STAT_ACTIVE", BusCardAcctDO.STAT_ACTIVE);
            sqlWhere.append(" OR STAT LIKE #{WHERE_STAT,jdbcType=VARCHAR} )");// 10-已激活待确认11-已激活已确认12-已激活确认失败20-激活失败30-退卡登记31-退卡成功32-退卡失败33-退卡超时
            map.put("WHERE_STAT", "2%");
        }
        
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRfndTp())) {
            sqlWhere.append(" AND RFND_TP=#{WHERE_RFND_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_TP", whereBusCardAcctDO.getRfndTp());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getSignStat())) {
            sqlWhere.append(" AND SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_SIGN_STAT", whereBusCardAcctDO.getSignStat());
        }
        if (!StringTool.isNullOrEmpty(whereBusCardAcctDO.getRegDate())) {
            sqlWhere.append(" AND REG_DATE=#{WHERE_REG_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_REG_DATE", whereBusCardAcctDO.getRegDate());
        }

        String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return null;
        }
        Map<String, Object> object = (Map<String, Object>) resList.get(1);
        return object;
    }


    /*
     * list获取表记录
     */
    public int deleteBusCardAcctDO(BusCardAcctDO whereBusCardAcctDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE APP_ID=#{WHERE_APP_ID,jdbcType=VARCHAR} ");
        map.put("WHERE_APP_ID", whereBusCardAcctDO.getAppId());

        String sql = String.format("DELETE FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.DELETE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBusCardAcctDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BusCardAcctDO> BusCardAcctDOList = new ArrayList<BusCardAcctDO>();
        int rec = (int) resList.get(0);
        return rec;
    }

}
