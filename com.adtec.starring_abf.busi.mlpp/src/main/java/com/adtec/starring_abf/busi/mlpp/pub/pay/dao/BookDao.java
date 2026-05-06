package com.adtec.starring_abf.busi.mlpp.pub.pay.dao;

import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkConst;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.sun.jna.platform.win32.WinNT;
import org.apache.yetus.audience.InterfaceAudience;

/*
 * 系统名称: 金融交易云
 * 类名称  : BookDao
 * 功能说明: 登记簿流水表
 */
public class BookDao {

    private static final String TABLE_NAME = "T_MLPP_BOOK";
    private static final String V_TABLE_NAME = "V_MLPP_BOOK";
    private static final String B_TABLE_NAME = "T_MLPP_BAT_DTL";
    private static final String O_TABLE_NAME = "T_MLPP_OFFLINE_DTL";
    private static final String P_TABLE_NAME = "T_PIP_BUSI_PARA";


    private static BookDao inst = null;

    public static synchronized BookDao getInstance() {

        if (inst == null) {
            inst = new BookDao();
        }
        return inst;
    }

    /*
     * get获取表记录
     */
    public BookDO getYktPayRefund(BookDO whereBookDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE BUSI_NO =#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 学校
        map.put("WHERE_BUSI_NO", whereBookDO.getBusiNo());
        sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 一卡通账号
        map.put("WHERE_PAY_NO", whereBookDO.getPayNo());
        sqlWhere.append(" AND BILL_NO=#{WHERE_BILL_NO,jdbcType=VARCHAR} ");// 退款订单编号
        map.put("WHERE_BILL_NO", whereBookDO.getBillNo());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBookDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }
    /*
     * get获取表记录
     */
    public BookDO getBookDO(BookDO whereBookDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
        map.put("WHERE_PLAT_DATE", whereBookDO.getPlatDate());
        sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_SEQ", whereBookDO.getPlatSeq());

        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBookDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }
    /*
     * get获取表记录
     */
    public BookDO getHostBookDO(String hostDate ,String hostSeq) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE HOST_DATE=#{WHERE_HOST_DATE,jdbcType=VARCHAR} ");// 平台日期
        map.put("WHERE_HOST_DATE", hostDate);
        sqlWhere.append(" AND HOST_SEQ=#{WHERE_HOST_SEQ,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_HOST_SEQ", hostSeq);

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
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }

    public BookDO getBookDOByPlatIdx(String platDate, String platSeq) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
        map.put("WHERE_PLAT_DATE", platDate);
        sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_SEQ", platSeq);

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
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }

    /**
     * 根据主键获取登记簿DO实例
     *
     * @param reqDate
     * @param reqSeq
     * @param chnlNo
     * @return
     */
    public BookDO getBookDOByReqSeq(String reqDate, String reqSeq, String chnlNo) {
        String logFile = PubUtil.getLogFile();
        Map<String, Object> map = new HashMap<>();
        StringBuilder sqlWhere = new StringBuilder();

        if (!StringTool.isNullOrEmpty(reqDate)) {
            sqlWhere.append(" WHERE REQ_DATE=#{WHERE_REQ_DATE,jdbcType=VARCHAR} ");// 平台日期
            map.put("WHERE_REQ_DATE", reqDate);
        }
        if (!StringTool.isNullOrEmpty(reqSeq)) {
            sqlWhere.append(" AND REQ_SEQ=#{WHERE_REQ_SEQ,jdbcType=VARCHAR} ");// 平台流水
            map.put("WHERE_REQ_SEQ", reqSeq);
        }

        if (!StringTool.isNullOrEmpty(chnlNo)) {
            sqlWhere.append(" AND CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");// 平台流水
            map.put("WHERE_CHNL_NO", chnlNo);
        }
        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);
        TrcLog.log(logFile, "数据库语句" + sql);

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
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }

    /*
     * get获取表记录
     */
    public BookDO getBookDOByChnlSeq(String reqSeq, String reqDate, String payAcct) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE REQ_DATE=#{WHERE_REQ_DATE,jdbcType=VARCHAR} ");// 请求日期
        map.put("WHERE_REQ_DATE", reqDate);
        sqlWhere.append(" AND REQ_SEQ=#{WHERE_REQ_SEQ,jdbcType=VARCHAR} ");// 请求流水
        map.put("WHERE_REQ_SEQ", reqSeq);
        if (!StringTool.isNullOrEmpty(payAcct)) {
            sqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");// 请求流水
            map.put("WHERE_PAY_ACCT", payAcct);
        }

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
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }

    /**
     * 获取一次性缴费号已缴费信息
     *
     * @param busiNo
     * @param payNo
     * @param flg    是否一次性
     * @return
     */
    public BookDO getTempPayNoHavePayInfo(String busiNo, String payNo, boolean flg) {
        String logFile = PubUtil.getLogFile();

        StringBuilder sqlWhere = new StringBuilder();

        sqlWhere.append(" BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR} ");
        sqlWhere.append(" AND PAY_NO=#{PAY_NO,jdbcType=VARCHAR} ");
        if (flg) {
            sqlWhere.append(" AND HOST_STAT in ('" + BookDOConst.HOST_STAT_SUCC + "','" + BookDOConst.HOST_STAT_TIMEOUT
                    + "') ");
        } else {
            sqlWhere.append(" AND ((HOST_STAT='" + BookDOConst.HOST_STAT_SUCC + "' AND OTH_STAT!='"
                    + BookDOConst.OTH_STAT_SUCC + "' )");
            sqlWhere.append(" OR HOST_STAT='" + BookDOConst.HOST_STAT_TIMEOUT + "' )");
        }

        String sql = String.format("select * from " + V_TABLE_NAME + " where " + sqlWhere.toString());

        BookDO bookDo = new BookDO();
        bookDo.setPayNo(payNo);
        bookDo.setBusiNo(busiNo);
        bookDo.toDataPool(0);
        int recNum;
        try {
            recNum = DBUtil.selectListOnPage(sql, TABLE_NAME, TABLE_NAME, 1, 1);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }

        if (recNum <= 0) {
            TrcLog.info(logFile, "获取表记录不存在");
            return null;
        }
        return new BookDO(0);
    }

    /*
     * 单笔新增表记录
     */
    public void insertBook(BookDO bookDO) {

        String logFile = PubUtil.getLogFile();

        Map<String, Object> map = new HashMap<>();
        StringBuffer sqlField = new StringBuffer();// 表字段
        StringBuffer sqlVaule = new StringBuffer();// 表字段的值
        String sql = "INSERT INTO " + TABLE_NAME + "( ";

        if (!StringTool.isNullOrEmpty(bookDO.getPlatDate())) {// 平台日期
            sqlField.append(" PLAT_DATE,");
            sqlVaule.append("#{PLAT_DATE,jdbcType=VARCHAR},");
            map.put("PLAT_DATE", bookDO.getPlatDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPlatSeq())) {// 平台流水
            sqlField.append(" PLAT_SEQ,");
            sqlVaule.append("#{PLAT_SEQ,jdbcType=VARCHAR},");
            map.put("PLAT_SEQ", bookDO.getPlatSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getReqDate())) {// 请求日期
            sqlField.append(" REQ_DATE,");
            sqlVaule.append("#{REQ_DATE,jdbcType=VARCHAR},");
            map.put("REQ_DATE", bookDO.getReqDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getReqSeq())) {// 请求流水
            sqlField.append(" REQ_SEQ,");
            sqlVaule.append("#{REQ_SEQ,jdbcType=VARCHAR},");
            map.put("REQ_SEQ", bookDO.getReqSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getReqTime())) {// 请求时间
            sqlField.append(" REQ_TIME,");
            sqlVaule.append("#{REQ_TIME,jdbcType=VARCHAR},");
            map.put("REQ_TIME", bookDO.getReqTime());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRespDate())) {// 响应日期
            sqlField.append(" RESP_DATE,");
            sqlVaule.append("#{RESP_DATE,jdbcType=VARCHAR},");
            map.put("RESP_DATE", bookDO.getRespDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRespSeq())) {// 响应流水
            sqlField.append(" RESP_SEQ,");
            sqlVaule.append("#{RESP_SEQ,jdbcType=VARCHAR},");
            map.put("RESP_SEQ", bookDO.getRespSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getTranTp())) {// 01-欠费缴费
            sqlField.append(" TRAN_TP,");
            sqlVaule.append("#{TRAN_TP,jdbcType=VARCHAR},");
            map.put("TRAN_TP", bookDO.getTranTp());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getTranCode())) {// 交易代码
            sqlField.append(" TRAN_CODE,");
            sqlVaule.append("#{TRAN_CODE,jdbcType=VARCHAR},");
            map.put("TRAN_CODE", bookDO.getTranCode());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getTranStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
            sqlField.append(" TRAN_STAT,");
            sqlVaule.append("#{TRAN_STAT,jdbcType=VARCHAR},");
            map.put("TRAN_STAT", bookDO.getTranStat());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getReqHostDate())) {// 请求主机日期
            sqlField.append(" REQ_HOST_DATE,");
            sqlVaule.append("#{REQ_HOST_DATE,jdbcType=VARCHAR},");
            map.put("REQ_HOST_DATE", bookDO.getReqHostDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getReqHostSeq())) {// 请求主机流水
            sqlField.append(" REQ_HOST_SEQ,");
            sqlVaule.append("#{REQ_HOST_SEQ,jdbcType=VARCHAR},");
            map.put("REQ_HOST_SEQ", bookDO.getReqHostSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getHostDate())) {// 核心日期
            sqlField.append(" HOST_DATE,");
            sqlVaule.append("#{HOST_DATE,jdbcType=VARCHAR},");
            map.put("HOST_DATE", bookDO.getHostDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getHostSeq())) {// 核心流水
            sqlField.append(" HOST_SEQ,");
            sqlVaule.append("#{HOST_SEQ,jdbcType=VARCHAR},");
            map.put("HOST_SEQ", bookDO.getHostSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getHostStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
            sqlField.append(" HOST_STAT,");
            sqlVaule.append("#{HOST_STAT,jdbcType=VARCHAR},");
            map.put("HOST_STAT", bookDO.getHostStat());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getDctFlg())) {// N-无优惠Y-有优惠
            sqlField.append(" DCT_FLG,");
            sqlVaule.append("#{DCT_FLG,jdbcType=VARCHAR},");
            map.put("DCT_FLG", bookDO.getDctFlg());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getDctDate())) {// 优惠日期
            sqlField.append(" DCT_DATE,");
            sqlVaule.append("#{DCT_DATE,jdbcType=VARCHAR},");
            map.put("DCT_DATE", bookDO.getDctDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getDctSeq())) {// 优惠流水
            sqlField.append(" DCT_SEQ,");
            sqlVaule.append("#{DCT_SEQ,jdbcType=VARCHAR},");
            map.put("DCT_SEQ", bookDO.getDctSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getDctStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
            sqlField.append(" DCT_STAT,");
            sqlVaule.append("#{DCT_STAT,jdbcType=VARCHAR},");
            map.put("DCT_STAT", bookDO.getDctStat());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getOthDate())) {// 第三方日期
            sqlField.append(" OTH_DATE,");
            sqlVaule.append("#{OTH_DATE,jdbcType=VARCHAR},");
            map.put("OTH_DATE", bookDO.getOthDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getOthSeq())) {// 第三方流水
            sqlField.append(" OTH_SEQ,");
            sqlVaule.append("#{OTH_SEQ,jdbcType=VARCHAR},");
            map.put("OTH_SEQ", bookDO.getOthSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getOthStat())) {// 00-预记01-成功02-失败03-超时04-已冲正
            sqlField.append(" OTH_STAT,");
            sqlVaule.append("#{OTH_STAT,jdbcType=VARCHAR},");
            map.put("OTH_STAT", bookDO.getOthStat());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getSeqTp())) {// 00-正常流水01-补录流水
            sqlField.append(" SEQ_TP,");
            sqlVaule.append("#{SEQ_TP,jdbcType=VARCHAR},");
            map.put("SEQ_TP", bookDO.getSeqTp());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getChnlNo())) {// 渠道号
            sqlField.append(" CHNL_NO,");
            sqlVaule.append("#{CHNL_NO,jdbcType=VARCHAR},");
            map.put("CHNL_NO", bookDO.getChnlNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getLegaNo())) {// 法人号
            sqlField.append(" LEGA_NO,");
            sqlVaule.append("#{LEGA_NO,jdbcType=VARCHAR},");
            map.put("LEGA_NO", bookDO.getLegaNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getBusiNo())) {// 业务编号
            sqlField.append(" BUSI_NO,");
            sqlVaule.append("#{BUSI_NO,jdbcType=VARCHAR},");
            map.put("BUSI_NO", bookDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getBusiName())) {// 业务名称
            sqlField.append(" BUSI_NAME,");
            sqlVaule.append("#{BUSI_NAME,jdbcType=VARCHAR},");
            map.put("BUSI_NAME", bookDO.getBusiName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getEntrNo())) {// 单位编号
            sqlField.append(" ENTR_NO,");
            sqlVaule.append("#{ENTR_NO,jdbcType=VARCHAR},");
            map.put("ENTR_NO", bookDO.getEntrNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getEntrName())) {// 单位名称
            sqlField.append(" ENTR_NAME,");
            sqlVaule.append("#{ENTR_NAME,jdbcType=VARCHAR},");
            map.put("ENTR_NAME", bookDO.getEntrName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getSubEntrNo())) {// 子单位编号
            sqlField.append(" SUB_ENTR_NO,");
            sqlVaule.append("#{SUB_ENTR_NO,jdbcType=VARCHAR},");
            map.put("SUB_ENTR_NO", bookDO.getSubEntrNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getSubEntrName())) {// 子单位名称
            sqlField.append(" SUB_ENTR_NAME,");
            sqlVaule.append("#{SUB_ENTR_NAME,jdbcType=VARCHAR},");
            map.put("SUB_ENTR_NAME", bookDO.getSubEntrName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getBelongBrch())) {// 所属机构
            sqlField.append(" BELONG_BRCH,");
            sqlVaule.append("#{BELONG_BRCH,jdbcType=VARCHAR},");
            map.put("BELONG_BRCH", bookDO.getBelongBrch());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getTermNo())) {// 终端号
            sqlField.append(" TERM_NO,");
            sqlVaule.append("#{TERM_NO,jdbcType=VARCHAR},");
            map.put("TERM_NO", bookDO.getTermNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getTlrNo())) {// 柜员号
            sqlField.append(" TLR_NO,");
            sqlVaule.append("#{TLR_NO,jdbcType=VARCHAR},");
            map.put("TLR_NO", bookDO.getTlrNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getBrch())) {// 机构
            sqlField.append(" BRCH,");
            sqlVaule.append("#{BRCH,jdbcType=VARCHAR},");
            map.put("BRCH", bookDO.getBrch());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getAuthTlrNo())) {// 授权柜员号
            sqlField.append(" AUTH_TLR_NO,");
            sqlVaule.append("#{AUTH_TLR_NO,jdbcType=VARCHAR},");
            map.put("AUTH_TLR_NO", bookDO.getAuthTlrNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getAuthBrch())) {// 授权机构
            sqlField.append(" AUTH_BRCH,");
            sqlVaule.append("#{AUTH_BRCH,jdbcType=VARCHAR},");
            map.put("AUTH_BRCH", bookDO.getAuthBrch());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getInsptTlrNo())) {// 复核柜员号
            sqlField.append(" INSPT_TLR_NO,");
            sqlVaule.append("#{INSPT_TLR_NO,jdbcType=VARCHAR},");
            map.put("INSPT_TLR_NO", bookDO.getInsptTlrNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getInsptBrch())) {// 复核机构
            sqlField.append(" INSPT_BRCH,");
            sqlVaule.append("#{INSPT_BRCH,jdbcType=VARCHAR},");
            map.put("INSPT_BRCH", bookDO.getInsptBrch());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRecvSndFlg())) {// 0-往帐1-来帐
            sqlField.append(" RECV_SND_FLG,");
            sqlVaule.append("#{RECV_SND_FLG,jdbcType=VARCHAR},");
            map.put("RECV_SND_FLG", bookDO.getRecvSndFlg());
        }
        sqlField.append(" AMT,"); // 应缴金额
        sqlVaule.append("#{AMT,jdbcType=DOUBLE},");
        map.put("AMT", bookDO.getAmt());
        sqlField.append(" LATE_FEE_AMT,"); // 滞纳金金额
        sqlVaule.append("#{LATE_FEE_AMT,jdbcType=DOUBLE},");
        map.put("LATE_FEE_AMT", bookDO.getLateFeeAmt());
        sqlField.append(" FEE_AMT,"); // 手续费金额
        sqlVaule.append("#{FEE_AMT,jdbcType=DOUBLE},");
        map.put("FEE_AMT", bookDO.getFeeAmt());
        sqlField.append(" DCT_AMT,"); // 优惠金额
        sqlVaule.append("#{DCT_AMT,jdbcType=DOUBLE},");
        map.put("DCT_AMT", bookDO.getDctAmt());
        sqlField.append(" TOT_AMT,"); // 总金额=金额+滞纳金金额+手续费金额
        sqlVaule.append("#{TOT_AMT,jdbcType=DOUBLE},");
        map.put("TOT_AMT", bookDO.getTotAmt());
        sqlField.append(" PRCTL_AMT,"); // 实际金额=总金额-优惠金额
        sqlVaule.append("#{PRCTL_AMT,jdbcType=DOUBLE},");
        map.put("PRCTL_AMT", bookDO.getPrctlAmt());
        if (!StringTool.isNullOrEmpty(bookDO.getRfndStat())) {// 00-未退款01-全额退款02-部分退款
            sqlField.append(" RFND_STAT,");
            sqlVaule.append("#{RFND_STAT,jdbcType=VARCHAR},");
            map.put("RFND_STAT", bookDO.getRfndStat());
        }
        sqlField.append(" RFND_AMT,"); // 退款金额
        sqlVaule.append("#{RFND_AMT,jdbcType=DOUBLE},");
        map.put("RFND_AMT", bookDO.getRfndAmt());
        if (!StringTool.isNullOrEmpty(bookDO.getPayTp())) {// 0-现金1-转账
            sqlField.append(" PAY_TP,");
            sqlVaule.append("#{PAY_TP,jdbcType=VARCHAR},");
            map.put("PAY_TP", bookDO.getPayTp());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCustNo())) {// 客户号
            sqlField.append(" CUST_NO,");
            sqlVaule.append("#{CUST_NO,jdbcType=VARCHAR},");
            map.put("CUST_NO", bookDO.getCustNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getOpenId())) {//
            sqlField.append(" OPEN_ID,");
            sqlVaule.append("#{OPEN_ID,jdbcType=VARCHAR},");
            map.put("OPEN_ID", bookDO.getOpenId());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCustName())) {// 客户名称
            sqlField.append(" CUST_NAME,");
            sqlVaule.append("#{CUST_NAME,jdbcType=VARCHAR},");
            map.put("CUST_NAME", bookDO.getCustName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCurr())) {// 币种
            sqlField.append(" CURR,");
            sqlVaule.append("#{CURR,jdbcType=VARCHAR},");
            map.put("CURR", bookDO.getCurr());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCashRemFlg())) {// 钞汇标志
            sqlField.append(" CASH_REM_FLG,");
            sqlVaule.append("#{CASH_REM_FLG,jdbcType=VARCHAR},");
            map.put("CASH_REM_FLG", bookDO.getCashRemFlg());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPayAcct())) {// 付款账号
            sqlField.append(" PAY_ACCT,");
            sqlVaule.append("#{PAY_ACCT,jdbcType=VARCHAR},");
            map.put("PAY_ACCT", bookDO.getPayAcct());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPayAcctName())) {// 付款账户名称
            sqlField.append(" PAY_ACCT_NAME,");
            sqlVaule.append("#{PAY_ACCT_NAME,jdbcType=VARCHAR},");
            map.put("PAY_ACCT_NAME", bookDO.getPayAcctName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPayeeAcct())) {// 收款账号
            sqlField.append(" PAYEE_ACCT,");
            sqlVaule.append("#{PAYEE_ACCT,jdbcType=VARCHAR},");
            map.put("PAYEE_ACCT", bookDO.getPayeeAcct());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPayeeAcctName())) {// 收款账户名称
            sqlField.append(" PAYEE_ACCT_NAME,");
            sqlVaule.append("#{PAYEE_ACCT_NAME,jdbcType=VARCHAR},");
            map.put("PAYEE_ACCT_NAME", bookDO.getPayeeAcctName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getWdrMeth())) {// 支取方式
            sqlField.append(" WDR_METH,");
            sqlVaule.append("#{WDR_METH,jdbcType=VARCHAR},");
            map.put("WDR_METH", bookDO.getWdrMeth());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getVchTp())) {// 凭证类型
            sqlField.append(" VCH_TP,");
            sqlVaule.append("#{VCH_TP,jdbcType=VARCHAR},");
            map.put("VCH_TP", bookDO.getVchTp());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getVchNo())) {// 凭证号
            sqlField.append(" VCH_NO,");
            sqlVaule.append("#{VCH_NO,jdbcType=VARCHAR},");
            map.put("VCH_NO", bookDO.getVchNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getVchDate())) {// 凭证日期
            sqlField.append(" VCH_DATE,");
            sqlVaule.append("#{VCH_DATE,jdbcType=VARCHAR},");
            map.put("VCH_DATE", bookDO.getVchDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCertTp())) {// 证件类型
            sqlField.append(" CERT_TP,");
            sqlVaule.append("#{CERT_TP,jdbcType=VARCHAR},");
            map.put("CERT_TP", bookDO.getCertTp());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCertNo())) {// 证件号码
            sqlField.append(" CERT_NO,");
            sqlVaule.append("#{CERT_NO,jdbcType=VARCHAR},");
            map.put("CERT_NO", bookDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getSumCode())) {// 摘要代码
            sqlField.append(" SUM_CODE,");
            sqlVaule.append("#{SUM_CODE,jdbcType=VARCHAR},");
            map.put("SUM_CODE", bookDO.getSumCode());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getSumDesc())) {// 摘要描述
            sqlField.append(" SUM_DESC,");
            sqlVaule.append("#{SUM_DESC,jdbcType=VARCHAR},");
            map.put("SUM_DESC", bookDO.getSumDesc());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPrtStat())) {// 00-未打印01-已打印
            sqlField.append(" PRT_STAT,");
            sqlVaule.append("#{PRT_STAT,jdbcType=VARCHAR},");
            map.put("PRT_STAT", bookDO.getPrtStat());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPayNo())) {// 缴费号
            sqlField.append(" PAY_NO,");
            sqlVaule.append("#{PAY_NO,jdbcType=VARCHAR},");
            map.put("PAY_NO", bookDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getName())) {// 名称
            sqlField.append(" NAME,");
            sqlVaule.append("#{NAME,jdbcType=VARCHAR},");
            map.put("NAME", bookDO.getName());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getOweMonth())) {// 欠费月份
            sqlField.append(" OWE_MONTH,");
            sqlVaule.append("#{OWE_MONTH,jdbcType=VARCHAR},");
            map.put("OWE_MONTH", bookDO.getOweMonth());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getAddr())) {// 地址
            sqlField.append(" ADDR,");
            sqlVaule.append("#{ADDR,jdbcType=VARCHAR},");
            map.put("ADDR", bookDO.getAddr());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getCtctPhoneNo())) {// 联系手机号
            sqlField.append(" CTCT_PHONE_NO,");
            sqlVaule.append("#{CTCT_PHONE_NO,jdbcType=VARCHAR},");
            map.put("CTCT_PHONE_NO", bookDO.getCtctPhoneNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getBillNo())) {// 支票号
            sqlField.append(" BILL_NO,");
            sqlVaule.append("#{BILL_NO,jdbcType=VARCHAR},");
            map.put("BILL_NO", bookDO.getBillNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getPayDate())) {// 缴费日期
            sqlField.append(" PAY_DATE,");
            sqlVaule.append("#{PAY_DATE,jdbcType=VARCHAR},");
            map.put("PAY_DATE", bookDO.getPayDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRevsDate())) {// 冲正日期
            sqlField.append(" REVS_DATE,");
            sqlVaule.append("#{REVS_DATE,jdbcType=VARCHAR},");
            map.put("REVS_DATE", bookDO.getRevsDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRevsSeq())) {// 冲正流水
            sqlField.append(" REVS_SEQ,");
            sqlVaule.append("#{REVS_SEQ,jdbcType=VARCHAR},");
            map.put("REVS_SEQ", bookDO.getRevsSeq());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRevsDesc())) {// 冲正描述
            sqlField.append(" REVS_DESC,");
            sqlVaule.append("#{REVS_DESC,jdbcType=VARCHAR},");
            map.put("REVS_DESC", bookDO.getRevsDesc());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRevsRetCode())) {// 冲正返回代码
            sqlField.append(" REVS_RET_CODE,");
            sqlVaule.append("#{REVS_RET_CODE,jdbcType=VARCHAR},");
            map.put("REVS_RET_CODE", bookDO.getRevsRetCode());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRevsRetMsg())) {// 冲正返回信息
            sqlField.append(" REVS_RET_MSG,");
            sqlVaule.append("#{REVS_RET_MSG,jdbcType=VARCHAR},");
            map.put("REVS_RET_MSG", bookDO.getRevsRetMsg());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getChkFlg())) {// Y-参与对账N-不参与对账
            sqlField.append(" CHK_FLG,");
            sqlVaule.append("#{CHK_FLG,jdbcType=VARCHAR},");
            map.put("CHK_FLG", bookDO.getChkFlg());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getChkNo())) {// 对账编号
            sqlField.append(" CHK_NO,");
            sqlVaule.append("#{CHK_NO,jdbcType=VARCHAR},");
            map.put("CHK_NO", bookDO.getChkNo());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getClrDate())) {// 清算日期
            sqlField.append(" CLR_DATE,");
            sqlVaule.append("#{CLR_DATE,jdbcType=VARCHAR},");
            map.put("CLR_DATE", bookDO.getClrDate());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getChkStat())) {// 00-未对账01-已对账初始状态为00
            sqlField.append(" CHK_STAT,");
            sqlVaule.append("#{CHK_STAT,jdbcType=VARCHAR},");
            map.put("CHK_STAT", bookDO.getChkStat());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getErrTp())) {// 00-正常01-差错初始状态为00
            sqlField.append(" ERR_TP,");
            sqlVaule.append("#{ERR_TP,jdbcType=VARCHAR},");
            map.put("ERR_TP", bookDO.getErrTp());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRetCode())) {// 返回代码
            sqlField.append(" RET_CODE,");
            sqlVaule.append("#{RET_CODE,jdbcType=VARCHAR},");
            map.put("RET_CODE", bookDO.getRetCode());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getRetMsg())) {// 返回信息
            sqlField.append(" RET_MSG,");
            sqlVaule.append("#{RET_MSG,jdbcType=VARCHAR},");
            map.put("RET_MSG", bookDO.getRetMsg());
        }
        sqlField.append(" PROC_NUM,"); // 处理数量
        sqlVaule.append("#{PROC_NUM,jdbcType=LONG},");
        map.put("PROC_NUM", bookDO.getProcNum());
        if (!StringTool.isNullOrEmpty(bookDO.getLockStat())) {// Y-锁定N-不锁定
            sqlField.append(" LOCK_STAT,");
            sqlVaule.append("#{LOCK_STAT,jdbcType=VARCHAR},");
            map.put("LOCK_STAT", bookDO.getLockStat());
        }
        sqlField.append(" LAST_UPT_TIME,");
        sqlVaule.append("#{LAST_UPT_TIME,jdbcType=VARCHAR},");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        if (!StringTool.isNullOrEmpty(bookDO.getShortRmrk())) {// 短备注
            sqlField.append(" SHORT_RMRK,");
            sqlVaule.append("#{SHORT_RMRK,jdbcType=VARCHAR},");
            map.put("SHORT_RMRK", bookDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getMidRmrk())) {// 中备注
            sqlField.append(" MID_RMRK,");
            sqlVaule.append("#{MID_RMRK,jdbcType=VARCHAR},");
            map.put("MID_RMRK", bookDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getLongRmrk())) {// 长备注
            sqlField.append(" LONG_RMRK,");
            sqlVaule.append("#{LONG_RMRK,jdbcType=VARCHAR},");
            map.put("LONG_RMRK", bookDO.getLongRmrk());
        }
        if (!StringTool.isNullOrEmpty(bookDO.getDac())) {// DAC
            sqlField.append(" DAC,");
            sqlVaule.append("#{DAC,jdbcType=VARCHAR},");
            map.put("DAC", bookDO.getDac());
        }

        if (sqlField.length() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, "bookDO不能全为空");
        }
        sql = sql + sqlField.substring(0, sqlField.length() - 1) + ") VALUES ("
                + sqlVaule.substring(0, sqlVaule.length() - 1) + ")";
        // TrcLog.log(logFile, "sql=[" + sql + "]");
        try {
            DBUtil.executeSqlByMap(sql, Sql.INSERT, map);
        } catch (Exception e) {
            TrcLog.info(logFile, bookDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
    }

    /*
     * 更新表记录
     */
    public int updateBook(BookDO uptBookDO, BookDO whereBookDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        StringBuffer sqlUpdate = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
        map.put("WHERE_PLAT_DATE", whereBookDO.getPlatDate());
        sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_SEQ", whereBookDO.getPlatSeq());
        // 最后更新时间--直接更新为机器当前时间
        sqlUpdate.append(" SET LAST_UPT_TIME=#{LAST_UPT_TIME,jdbcType=VARCHAR}");
        map.put("LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        if (!StringTool.isNullOrEmpty(uptBookDO.getRespDate())) { // 平台日期
            sqlUpdate.append(", PLAT_DATE=#{PLAT_DATE,jdbcType=VARCHAR}");
            map.put("PLAT_DATE", uptBookDO.getPlatDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRespSeq())) { // 平台流水
            sqlUpdate.append(", PLAT_SEQ=#{PLAT_SEQ,jdbcType=VARCHAR}");
            map.put("PLAT_SEQ", uptBookDO.getPlatSeq());
        }

        if (!StringTool.isNullOrEmpty(uptBookDO.getReqTime())) { // 请求时间
            sqlUpdate.append(", REQ_TIME=#{REQ_TIME,jdbcType=VARCHAR}");
            map.put("REQ_TIME", uptBookDO.getReqTime());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRespDate())) { // 响应日期
            sqlUpdate.append(", RESP_DATE=#{RESP_DATE,jdbcType=VARCHAR}");
            map.put("RESP_DATE", uptBookDO.getRespDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRespSeq())) { // 响应流水
            sqlUpdate.append(", RESP_SEQ=#{RESP_SEQ,jdbcType=VARCHAR}");
            map.put("RESP_SEQ", uptBookDO.getRespSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getTranTp())) { // 01-欠费缴费
            sqlUpdate.append(", TRAN_TP=#{TRAN_TP,jdbcType=VARCHAR}");
            map.put("TRAN_TP", uptBookDO.getTranTp());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getTranCode())) { // 交易代码
            sqlUpdate.append(", TRAN_CODE=#{TRAN_CODE,jdbcType=VARCHAR}");
            map.put("TRAN_CODE", uptBookDO.getTranCode());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getReqSeq())) { // 请求流水
            sqlUpdate.append(", REQ_SEQ=#{REQ_SEQ,jdbcType=VARCHAR}");
            map.put("REQ_SEQ", uptBookDO.getReqSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getTranStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
            sqlUpdate.append(", TRAN_STAT=#{TRAN_STAT,jdbcType=VARCHAR}");
            map.put("TRAN_STAT", uptBookDO.getTranStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getReqHostDate())) { // 请求主机日期
            sqlUpdate.append(", REQ_HOST_DATE=#{REQ_HOST_DATE,jdbcType=VARCHAR}");
            map.put("REQ_HOST_DATE", uptBookDO.getReqHostDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getReqHostSeq())) { // 请求主机流水
            sqlUpdate.append(", REQ_HOST_SEQ=#{REQ_HOST_SEQ,jdbcType=VARCHAR}");
            map.put("REQ_HOST_SEQ", uptBookDO.getReqHostSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getHostDate())) { // 核心日期
            sqlUpdate.append(", HOST_DATE=#{HOST_DATE,jdbcType=VARCHAR}");
            map.put("HOST_DATE", uptBookDO.getHostDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getHostSeq())) { // 核心流水
            sqlUpdate.append(", HOST_SEQ=#{HOST_SEQ,jdbcType=VARCHAR}");
            map.put("HOST_SEQ", uptBookDO.getHostSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getHostStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
            sqlUpdate.append(", HOST_STAT=#{HOST_STAT,jdbcType=VARCHAR}");
            map.put("HOST_STAT", uptBookDO.getHostStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getDctFlg())) { // N-无优惠Y-有优惠
            sqlUpdate.append(", DCT_FLG=#{DCT_FLG,jdbcType=VARCHAR}");
            map.put("DCT_FLG", uptBookDO.getDctFlg());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getDctDate())) { // 优惠日期
            sqlUpdate.append(", DCT_DATE=#{DCT_DATE,jdbcType=VARCHAR}");
            map.put("DCT_DATE", uptBookDO.getDctDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getDctSeq())) { // 优惠流水
            sqlUpdate.append(", DCT_SEQ=#{DCT_SEQ,jdbcType=VARCHAR}");
            map.put("DCT_SEQ", uptBookDO.getDctSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getDctStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
            sqlUpdate.append(", DCT_STAT=#{DCT_STAT,jdbcType=VARCHAR}");
            map.put("DCT_STAT", uptBookDO.getDctStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getOthDate())) { // 第三方日期
            sqlUpdate.append(", OTH_DATE=#{OTH_DATE,jdbcType=VARCHAR}");
            map.put("OTH_DATE", uptBookDO.getOthDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getOthSeq())) { // 第三方流水
            sqlUpdate.append(", OTH_SEQ=#{OTH_SEQ,jdbcType=VARCHAR}");
            map.put("OTH_SEQ", uptBookDO.getOthSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getOthStat())) { // 00-预记01-成功02-失败03-超时04-已冲正
            sqlUpdate.append(", OTH_STAT=#{OTH_STAT,jdbcType=VARCHAR}");
            map.put("OTH_STAT", uptBookDO.getOthStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getSeqTp())) { // 00-正常流水01-补录流水
            sqlUpdate.append(", SEQ_TP=#{SEQ_TP,jdbcType=VARCHAR}");
            map.put("SEQ_TP", uptBookDO.getSeqTp());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getChnlNo())) { // 渠道号
            sqlUpdate.append(", CHNL_NO=#{CHNL_NO,jdbcType=VARCHAR}");
            map.put("CHNL_NO", uptBookDO.getChnlNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getLegaNo())) { // 法人号
            sqlUpdate.append(", LEGA_NO=#{LEGA_NO,jdbcType=VARCHAR}");
            map.put("LEGA_NO", uptBookDO.getLegaNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getBusiNo())) { // 业务编号
            sqlUpdate.append(", BUSI_NO=#{BUSI_NO,jdbcType=VARCHAR}");
            map.put("BUSI_NO", uptBookDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getBusiName())) { // 业务名称
            sqlUpdate.append(", BUSI_NAME=#{BUSI_NAME,jdbcType=VARCHAR}");
            map.put("BUSI_NAME", uptBookDO.getBusiName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getEntrNo())) { // 单位编号
            sqlUpdate.append(", ENTR_NO=#{ENTR_NO,jdbcType=VARCHAR}");
            map.put("ENTR_NO", uptBookDO.getEntrNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getEntrName())) { // 单位名称
            sqlUpdate.append(", ENTR_NAME=#{ENTR_NAME,jdbcType=VARCHAR}");
            map.put("ENTR_NAME", uptBookDO.getEntrName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getSubEntrNo())) { // 子单位编号
            sqlUpdate.append(", SUB_ENTR_NO=#{SUB_ENTR_NO,jdbcType=VARCHAR}");
            map.put("SUB_ENTR_NO", uptBookDO.getSubEntrNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getSubEntrName())) { // 子单位名称
            sqlUpdate.append(", SUB_ENTR_NAME=#{SUB_ENTR_NAME,jdbcType=VARCHAR}");
            map.put("SUB_ENTR_NAME", uptBookDO.getSubEntrName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getBelongBrch())) { // 所属机构
            sqlUpdate.append(", BELONG_BRCH=#{BELONG_BRCH,jdbcType=VARCHAR}");
            map.put("BELONG_BRCH", uptBookDO.getBelongBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getTermNo())) { // 终端号
            sqlUpdate.append(", TERM_NO=#{TERM_NO,jdbcType=VARCHAR}");
            map.put("TERM_NO", uptBookDO.getTermNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getTlrNo())) { // 柜员号
            sqlUpdate.append(", TLR_NO=#{TLR_NO,jdbcType=VARCHAR}");
            map.put("TLR_NO", uptBookDO.getTlrNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getBrch())) { // 机构
            sqlUpdate.append(", BRCH=#{BRCH,jdbcType=VARCHAR}");
            map.put("BRCH", uptBookDO.getBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getOpenCustBrch())) { // 机构
            sqlUpdate.append(", OPEN_CUST_BRCH=#{OPEN_CUST_BRCH,jdbcType=VARCHAR}");
            map.put("OPEN_CUST_BRCH", uptBookDO.getOpenCustBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getAuthTlrNo())) { // 授权柜员号
            sqlUpdate.append(", AUTH_TLR_NO=#{AUTH_TLR_NO,jdbcType=VARCHAR}");
            map.put("AUTH_TLR_NO", uptBookDO.getAuthTlrNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getAuthBrch())) { // 授权机构
            sqlUpdate.append(", AUTH_BRCH=#{AUTH_BRCH,jdbcType=VARCHAR}");
            map.put("AUTH_BRCH", uptBookDO.getAuthBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getInsptTlrNo())) { // 复核柜员号
            sqlUpdate.append(", INSPT_TLR_NO=#{INSPT_TLR_NO,jdbcType=VARCHAR}");
            map.put("INSPT_TLR_NO", uptBookDO.getInsptTlrNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getInsptBrch())) { // 复核机构
            sqlUpdate.append(", INSPT_BRCH=#{INSPT_BRCH,jdbcType=VARCHAR}");
            map.put("INSPT_BRCH", uptBookDO.getInsptBrch());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRecvSndFlg())) { // 0-往帐1-来帐
            sqlUpdate.append(", RECV_SND_FLG=#{RECV_SND_FLG,jdbcType=VARCHAR}");
            map.put("RECV_SND_FLG", uptBookDO.getRecvSndFlg());
        }
        if (uptBookDO.getAmt() > 0.001) {// 应缴金额
            sqlUpdate.append(", AMT=#{AMT,jdbcType=DOUBLE}");
            map.put("AMT", uptBookDO.getAmt());
        }
        if (uptBookDO.getLateFeeAmt() > 0.001) {// 滞纳金金额
            sqlUpdate.append(", LATE_FEE_AMT=#{LATE_FEE_AMT,jdbcType=DOUBLE}");
            map.put("LATE_FEE_AMT", uptBookDO.getLateFeeAmt());
        }
        if (uptBookDO.getFeeAmt() > 0.001) {// 手续费金额
            sqlUpdate.append(", FEE_AMT=#{FEE_AMT,jdbcType=DOUBLE}");
            map.put("FEE_AMT", uptBookDO.getFeeAmt());
        }
        if (uptBookDO.getDctAmt() > 0.001) {// 优惠金额
            sqlUpdate.append(", DCT_AMT=#{DCT_AMT,jdbcType=DOUBLE}");
            map.put("DCT_AMT", uptBookDO.getDctAmt());
        }
        if (uptBookDO.getTotAmt() > 0.001) {// 总金额=金额+滞纳金金额+手续费金额
            sqlUpdate.append(", TOT_AMT=#{TOT_AMT,jdbcType=DOUBLE}");
            map.put("TOT_AMT", uptBookDO.getTotAmt());
        }
        if (uptBookDO.getPrctlAmt() > 0.001) {// 实际金额=总金额-优惠金额
            sqlUpdate.append(", PRCTL_AMT=#{PRCTL_AMT,jdbcType=DOUBLE}");
            map.put("PRCTL_AMT", uptBookDO.getPrctlAmt());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRfndStat())) { // 00-未退款01-全额退款02-部分退款
            sqlUpdate.append(", RFND_STAT=#{RFND_STAT,jdbcType=VARCHAR}");
            map.put("RFND_STAT", uptBookDO.getRfndStat());
        }
        if (uptBookDO.getRfndAmt() > 0.001) {// 退款金额
            sqlUpdate.append(", RFND_AMT=#{RFND_AMT,jdbcType=DOUBLE}");
            map.put("RFND_AMT", uptBookDO.getRfndAmt());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayTp())) { // 0-现金1-转账
            sqlUpdate.append(", PAY_TP=#{PAY_TP,jdbcType=VARCHAR}");
            map.put("PAY_TP", uptBookDO.getPayTp());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCustNo())) { // 客户号
            sqlUpdate.append(", CUST_NO=#{CUST_NO,jdbcType=VARCHAR}");
            map.put("CUST_NO", uptBookDO.getCustNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getOpenId())) { // 客户号
            sqlUpdate.append(", OPEN_ID=#{OPEN_ID,jdbcType=VARCHAR}");
            map.put("OPEN_ID", uptBookDO.getOpenId());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCustName())) { // 客户名称
            sqlUpdate.append(", CUST_NAME=#{CUST_NAME,jdbcType=VARCHAR}");
            map.put("CUST_NAME", uptBookDO.getCustName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCurr())) { // 币种
            sqlUpdate.append(", CURR=#{CURR,jdbcType=VARCHAR}");
            map.put("CURR", uptBookDO.getCurr());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCashRemFlg())) { // 钞汇标志
            sqlUpdate.append(", CASH_REM_FLG=#{CASH_REM_FLG,jdbcType=VARCHAR}");
            map.put("CASH_REM_FLG", uptBookDO.getCashRemFlg());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayAcct())) { // 付款账号
            sqlUpdate.append(", PAY_ACCT=#{PAY_ACCT,jdbcType=VARCHAR}");
            map.put("PAY_ACCT", uptBookDO.getPayAcct());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayAcctName())) { // 付款账户名称
            sqlUpdate.append(", PAY_ACCT_NAME=#{PAY_ACCT_NAME,jdbcType=VARCHAR}");
            map.put("PAY_ACCT_NAME", uptBookDO.getPayAcctName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayeeAcct())) { // 收款账号
            sqlUpdate.append(", PAYEE_ACCT=#{PAYEE_ACCT,jdbcType=VARCHAR}");
            map.put("PAYEE_ACCT", uptBookDO.getPayeeAcct());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayeeAcctName())) { // 收款账户名称
            sqlUpdate.append(", PAYEE_ACCT_NAME=#{PAYEE_ACCT_NAME,jdbcType=VARCHAR}");
            map.put("PAYEE_ACCT_NAME", uptBookDO.getPayeeAcctName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getWdrMeth())) { // 支取方式
            sqlUpdate.append(", WDR_METH=#{WDR_METH,jdbcType=VARCHAR}");
            map.put("WDR_METH", uptBookDO.getWdrMeth());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getVchTp())) { // 凭证类型
            sqlUpdate.append(", VCH_TP=#{VCH_TP,jdbcType=VARCHAR}");
            map.put("VCH_TP", uptBookDO.getVchTp());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getVchNo())) { // 凭证号
            sqlUpdate.append(", VCH_NO=#{VCH_NO,jdbcType=VARCHAR}");
            map.put("VCH_NO", uptBookDO.getVchNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getVchDate())) { // 凭证日期
            sqlUpdate.append(", VCH_DATE=#{VCH_DATE,jdbcType=VARCHAR}");
            map.put("VCH_DATE", uptBookDO.getVchDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCertTp())) { // 证件类型
            sqlUpdate.append(", CERT_TP=#{CERT_TP,jdbcType=VARCHAR}");
            map.put("CERT_TP", uptBookDO.getCertTp());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCertNo())) { // 证件号码
            sqlUpdate.append(", CERT_NO=#{CERT_NO,jdbcType=VARCHAR}");
            map.put("CERT_NO", uptBookDO.getCertNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getSumCode())) { // 摘要代码
            sqlUpdate.append(", SUM_CODE=#{SUM_CODE,jdbcType=VARCHAR}");
            map.put("SUM_CODE", uptBookDO.getSumCode());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getSumDesc())) { // 摘要描述
            sqlUpdate.append(", SUM_DESC=#{SUM_DESC,jdbcType=VARCHAR}");
            map.put("SUM_DESC", uptBookDO.getSumDesc());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPrtStat())) { // 00-未打印01-已打印
            sqlUpdate.append(", PRT_STAT=#{PRT_STAT,jdbcType=VARCHAR}");
            map.put("PRT_STAT", uptBookDO.getPrtStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayNo())) { // 缴费号
            sqlUpdate.append(", PAY_NO=#{PAY_NO,jdbcType=VARCHAR}");
            map.put("PAY_NO", uptBookDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getName())) { // 名称
            sqlUpdate.append(", NAME=#{NAME,jdbcType=VARCHAR}");
            map.put("NAME", uptBookDO.getName());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getOweMonth())) { // 欠费月份
            sqlUpdate.append(", OWE_MONTH=#{OWE_MONTH,jdbcType=VARCHAR}");
            map.put("OWE_MONTH", uptBookDO.getOweMonth());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getAddr())) { // 地址
            sqlUpdate.append(", ADDR=#{ADDR,jdbcType=VARCHAR}");
            map.put("ADDR", uptBookDO.getAddr());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getCtctPhoneNo())) { // 联系手机号
            sqlUpdate.append(", CTCT_PHONE_NO=#{CTCT_PHONE_NO,jdbcType=VARCHAR}");
            map.put("CTCT_PHONE_NO", uptBookDO.getCtctPhoneNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getBillNo())) { // 支票号
            sqlUpdate.append(", BILL_NO=#{BILL_NO,jdbcType=VARCHAR}");
            map.put("BILL_NO", uptBookDO.getBillNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getPayDate())) { // 缴费日期
            sqlUpdate.append(", PAY_DATE=#{PAY_DATE,jdbcType=VARCHAR}");
            map.put("PAY_DATE", uptBookDO.getPayDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRevsDate())) { // 冲正日期
            sqlUpdate.append(", REVS_DATE=#{REVS_DATE,jdbcType=VARCHAR}");
            map.put("REVS_DATE", uptBookDO.getRevsDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRevsSeq())) { // 冲正流水
            sqlUpdate.append(", REVS_SEQ=#{REVS_SEQ,jdbcType=VARCHAR}");
            map.put("REVS_SEQ", uptBookDO.getRevsSeq());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRevsDesc())) { // 冲正描述
            sqlUpdate.append(", REVS_DESC=#{REVS_DESC,jdbcType=VARCHAR}");
            map.put("REVS_DESC", uptBookDO.getRevsDesc());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRevsRetCode())) { // 冲正返回代码
            sqlUpdate.append(", REVS_RET_CODE=#{REVS_RET_CODE,jdbcType=VARCHAR}");
            map.put("REVS_RET_CODE", uptBookDO.getRevsRetCode());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRevsRetMsg())) { // 冲正返回信息
            sqlUpdate.append(", REVS_RET_MSG=#{REVS_RET_MSG,jdbcType=VARCHAR}");
            map.put("REVS_RET_MSG", uptBookDO.getRevsRetMsg());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getChkFlg())) { // Y-参与对账N-不参与对账
            sqlUpdate.append(", CHK_FLG=#{CHK_FLG,jdbcType=VARCHAR}");
            map.put("CHK_FLG", uptBookDO.getChkFlg());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getChkNo())) { // 对账编号
            sqlUpdate.append(", CHK_NO=#{CHK_NO,jdbcType=VARCHAR}");
            map.put("CHK_NO", uptBookDO.getChkNo());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getClrDate())) { // 清算日期
            sqlUpdate.append(", CLR_DATE=#{CLR_DATE,jdbcType=VARCHAR}");
            map.put("CLR_DATE", uptBookDO.getClrDate());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getChkStat())) { // 00-未对账01-已对账初始状态为00
            sqlUpdate.append(", CHK_STAT=#{CHK_STAT,jdbcType=VARCHAR}");
            map.put("CHK_STAT", uptBookDO.getChkStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getErrTp())) { // 00-正常01-差错初始状态为00
            sqlUpdate.append(", ERR_TP=#{ERR_TP,jdbcType=VARCHAR}");
            map.put("ERR_TP", uptBookDO.getErrTp());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRetCode())) { // 返回代码
            sqlUpdate.append(", RET_CODE=#{RET_CODE,jdbcType=VARCHAR}");
            map.put("RET_CODE", uptBookDO.getRetCode());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getRetMsg())) { // 返回信息
            sqlUpdate.append(", RET_MSG=#{RET_MSG,jdbcType=VARCHAR}");
            map.put("RET_MSG", uptBookDO.getRetMsg());
        }
        if (uptBookDO.getProcNum() > 0) {// 处理数量
            sqlUpdate.append(", PROC_NUM=#{PROC_NUM,jdbcType=LONG}");
            map.put("PROC_NUM", uptBookDO.getProcNum());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getLockStat())) { // Y-锁定N-不锁定
            sqlUpdate.append(", LOCK_STAT=#{LOCK_STAT,jdbcType=VARCHAR}");
            map.put("LOCK_STAT", uptBookDO.getLockStat());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getShortRmrk())) { // 短备注
            sqlUpdate.append(", SHORT_RMRK=#{SHORT_RMRK,jdbcType=VARCHAR}");
            map.put("SHORT_RMRK", uptBookDO.getShortRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getMidRmrk())) { // 中备注
            sqlUpdate.append(", MID_RMRK=#{MID_RMRK,jdbcType=VARCHAR}");
            map.put("MID_RMRK", uptBookDO.getMidRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getLongRmrk())) { // 长备注
            sqlUpdate.append(", LONG_RMRK=#{LONG_RMRK,jdbcType=VARCHAR}");
            map.put("LONG_RMRK", uptBookDO.getLongRmrk());
        }
        if (!StringTool.isNullOrEmpty(uptBookDO.getDac())) { // DAC
            sqlUpdate.append(", DAC=#{DAC,jdbcType=VARCHAR}");
            map.put("DAC", uptBookDO.getDac());
        }
        String sql = String.format("UPDATE " + TABLE_NAME + sqlUpdate + sqlWhere);
        List<Object> resList = new ArrayList<Object>();
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.UPDATE, map);
        } catch (Exception e) {
            TrcLog.info(logFile, sql);
            TrcLog.info(logFile, uptBookDO.toString());
            TrcLog.info(logFile, whereBookDO.toString());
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
     * 获取退费明细记录
     *
     * @param whereBookDO
     * @return
     */
    public List<BookDO> listBookDORefd(BookDO whereBookDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE 1=1 ");
        if (!StringTool.isNullOrEmpty(whereBookDO.getBusiNo())) {
            sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 01-欠费缴费
            map.put("WHERE_BUSI_NO", whereBookDO.getBusiNo());
        }

        sqlWhere.append(" AND REVS_DATE=#{WHERE_REVS_DATE,jdbcType=VARCHAR} ");// 01-欠费缴费
        map.put("WHERE_REVS_DATE", whereBookDO.getRevsDate());
        sqlWhere.append(" AND REVS_SEQ=#{WHERE_REVS_SEQ,jdbcType=VARCHAR} ");// 业务编号
        map.put("WHERE_REVS_SEQ", whereBookDO.getRevsSeq());

        if (!StringTool.isNullOrEmpty(whereBookDO.getTranStat())) {
            sqlWhere.append(" AND TRAN_STAT!=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 交易状态
            map.put("WHERE_TRAN_STAT", whereBookDO.getTranStat());
        }

        // 获取状态是超时或者初始的。查询所有的，根据 不同的业务逻辑去判断吧。
//		sqlWhere.append(" AND ( TRAN_STAT='00' OR TRAN_STAT='03') ");
        sqlWhere.append(" ORDER BY REQ_TIME DESC");
        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBookDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BookDO> bookDOList = new ArrayList<BookDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return bookDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            bookDOList.add(new BookDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return bookDOList;
    }

    /**
     * 汇总统计
     *
     * @param whereTransBookDO
     * @param strPlatDate
     * @param endPlatDate
     * @return
     */
    public Map<String, Object> countTransBookDO(BookDO whereTransBookDO, String strPlatDate, String endPlatDate) {
        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
//		sqlWhere.append("AND (PLAT_DATE>='" + strPlatDate + "' AND PLAT_DATE<='" + endPlatDate + "') ");
        if (!StringTool.isNullOrEmpty(strPlatDate)) {
            sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_STR_DATE", strPlatDate);
        }
        if (!StringTool.isNullOrEmpty(endPlatDate)) {
            sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_END_DATE", endPlatDate);
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBusiNo())) {
            sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_BUSI_NO", whereTransBookDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getChnlNo())) {
            sqlWhere.append(" AND CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");// 渠道编号
            map.put("WHERE_CHNL_NO", whereTransBookDO.getChnlNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayNo())) {
            sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
            map.put("WHERE_PAY_NO", whereTransBookDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranStat())) {
            if (!"AA".equals(whereTransBookDO.getTranStat())) {
                sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 状态
                map.put("WHERE_TRAN_STAT", whereTransBookDO.getTranStat());
            }
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPrtStat())) {
            if (!"AA".equals(whereTransBookDO.getPrtStat())) {
                sqlWhere.append(" AND PRT_STAT=#{WHERE_PRT_STAT,jdbcType=VARCHAR} ");// 打印状态
                map.put("WHERE_PRT_STAT", whereTransBookDO.getPrtStat());
            }
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranTp())) {
            sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");// 交易类型
            map.put("WHERE_TRAN_TP", whereTransBookDO.getTranTp());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcct())) {
            sqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");// 付款账号
            map.put("WHERE_PAY_ACCT", whereTransBookDO.getPayAcct());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcctName())) {
            sqlWhere.append(" AND PAY_ACCT_NAME=#{WHERE_PAY_ACCT_NAME,jdbcType=VARCHAR} ");// 付款账号名称
            map.put("WHERE_PAY_ACCT_NAME", whereTransBookDO.getPayAcctName());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayeeAcct())) {
            sqlWhere.append(" AND PAYEE_ACCT=#{WHERE_PAYEE_ACCT,jdbcType=VARCHAR} ");// 收款账号
            map.put("WHERE_PAYEE_ACCT", whereTransBookDO.getPayeeAcct());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayeeAcctName())) {
            sqlWhere.append(" AND PAYEE_ACCT_NAME=#{WHERE_PAYEE_ACCT_NAME,jdbcType=VARCHAR} ");// 收款账号名称
            map.put("WHERE_PAYEE_ACCT_NAME", whereTransBookDO.getPayeeAcctName());
        }


        if (!StringTool.isNullOrEmpty(whereTransBookDO.getOweMonth())) {
            sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 收费周期
            map.put("WHERE_OWE_MONTH", whereTransBookDO.getOweMonth());
        }


        // AA的时候查询全部记录
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getRfndStat()) && !"AA".equals(whereTransBookDO.getRfndStat())) {
            sqlWhere.append(" AND RFND_STAT=#{WHERE_RFND_STAT,jdbcType=VARCHAR} ");// 退汇状态
            map.put("WHERE_RFND_STAT", whereTransBookDO.getRfndStat());
        }

        //如果 客户号和小惠开户id都上送 那么能够查询出来客户号的记录以及小惠开户id的记录
        if(!StringTool.isNullOrEmpty(whereTransBookDO.getOpenId()) && !StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())){
            sqlWhere.append(" AND (CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} OR OPEN_ID=#{WHERE_OPEN_ID,jdbcType=VARCHAR})");
            map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
            map.put("WHERE_OPEN_ID", whereTransBookDO.getOpenId());
        }else{
            if (!StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())) {
                sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 客户号
                map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
            }

            if (!StringTool.isNullOrEmpty(whereTransBookDO.getOpenId())) {
                sqlWhere.append(" AND OPEN_ID=#{WHERE_OPEN_ID,jdbcType=VARCHAR} ");// 开户id
                map.put("WHERE_OPEN_ID", whereTransBookDO.getOpenId());
            }

        }


        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBrch())) {
            sqlWhere.append(" AND BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");// 机构号
            map.put("WHERE_BRCH", whereTransBookDO.getBrch());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTlrNo())) {
            sqlWhere.append(" AND TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");// 柜员号
            map.put("WHERE_TLR_NO", whereTransBookDO.getTlrNo());
        }
        String dac = whereTransBookDO.getDac();
        if (!StringTool.isNullOrEmpty(dac)) {
            if (BookDOConst.TYPE_WATER.equals(dac)) {
                sqlWhere.append(" AND ( DAC IS NULL OR DAC =#{WHERE_DAC,jdbcType=VARCHAR} ) ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            } else {
                sqlWhere.append(" AND DAC =#{WHERE_DAC,jdbcType=VARCHAR} ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            }
        }

        sqlWhere.append("ORDER BY PLAT_DATE DESC,REQ_TIME DESC");
        String sql = String.format("select count(1) AS TOT_NUM," + "sum(tot_amt) AS TOT_AMT, "
                        + "sum(dct_amt) AS DCT_AMT, " + "SUM(case when TRAN_STAT='" + BookDOConst.TRAN_STAT_SUCC
                        + "' then 1 else 0  end) AS SUCC_TOT_NUM, " + "SUM(case when TRAN_STAT='" + BookDOConst.TRAN_STAT_SUCC
                        + "' then TOT_AMT else 0.00  end) AS SUCC_TOT_AMT, " + "SUM(case when TRAN_STAT='"
                        + BookDOConst.TRAN_STAT_FAIL + "' then 1 else 0  end) AS FAIL_TOT_NUM, " + "SUM(case when TRAN_STAT='"
                        + BookDOConst.TRAN_STAT_FAIL + "' then TOT_AMT else 0.00  end) AS FAIL_TOT_AMT, "
                        + "SUM(case when TRAN_STAT='" + BookDOConst.TRAN_STAT_REVS + "' then 1 else 0  end) AS REVS_TOT_NUM, "
                        + "SUM(case when TRAN_STAT='" + BookDOConst.TRAN_STAT_REVS
                        + "' then TOT_AMT else 0.00  end) AS REVS_TOT_AMT " + "from " + TABLE_NAME + " where 1=1 %s ",
                sqlWhere);

        JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
        List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, map);
        Map<String, Object> tmpMap = (Map<String, Object>) mapList.get(1);
        return tmpMap;

    }

    /**
     * 获取批量明细
     *
     * @param whereTransBookDO
     * @param strDate
     * @param endDate
     * @return
     */
    public Map<String, Object> countBatTransBookDO(BookDO whereTransBookDO, String strDate, String endDate) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
        // 响应结果
        Map<String, Object> tmpMap = new HashMap<>();

        sqlWhere.append(" AND STAT != '00'");
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBusiNo())) {
            sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_BUSI_NO", whereTransBookDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getChnlNo())) { // 渠道号
            return tmpMap;
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranStat())) {
            if (!"AA".equals(whereTransBookDO.getTranStat())) {
                if ("01".equals(whereTransBookDO.getTranStat())) {
                    sqlWhere.append(" AND STAT = '10'");
                } else if ("02".equals(whereTransBookDO.getTranStat())) {
                    sqlWhere.append(" AND STAT != '10'");
                } else {
                    return tmpMap;
                }
            }
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getChnlNo())) {
            return tmpMap;
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayNo())) {
            sqlWhere.append(" AND PROT_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费号
            map.put("WHERE_PAY_NO", whereTransBookDO.getPayNo());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPrtStat())) { // 打印状态
            if (!"AA".equals(whereTransBookDO.getPrtStat())) {
                return tmpMap;
            }
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranTp())) {
            return tmpMap;
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcct())) {
            sqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");// 付款账号
            map.put("WHERE_PAY_ACCT", whereTransBookDO.getPayAcct());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcctName())) {
            sqlWhere.append(" AND PAY_ACCT_NAME=#{WHERE_PAY_ACCT_NAME,jdbcType=VARCHAR} ");// 付款账号名称
            map.put("WHERE_PAY_ACCT_NAME", whereTransBookDO.getPayAcctName());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayeeAcct())) {
            sqlWhere.append(" AND PAYEE_ACCT=#{WHERE_PAYEE_ACCT,jdbcType=VARCHAR} ");// 收款账号
            map.put("WHERE_PAYEE_ACCT", whereTransBookDO.getPayeeAcct());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayeeAcctName())) {
            sqlWhere.append(" AND PAYEE_ACCT_NAME=#{WHERE_PAYEE_ACCT_NAME,jdbcType=VARCHAR} ");// 收款账号名称
            map.put("WHERE_PAYEE_ACCT_NAME", whereTransBookDO.getPayeeAcctName());
        }

        // AA的时候查询全部记录 00-未退费状态
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getRfndStat()) && !"AA".equals(whereTransBookDO.getRfndStat())
                && !"00".equals(whereTransBookDO.getRfndStat())) {
            return tmpMap;
        }
        // 交易机构
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBrch())) {
            return tmpMap;
        }
        // 柜员号
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTlrNo())) {
            return tmpMap;
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())) {
            sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 客户号
            map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
        }

        if (!StringTool.isNullOrEmpty(strDate)) {
            sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_STR_DATE", strDate);
        }
        if (!StringTool.isNullOrEmpty(endDate)) {
            sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");
            map.put("WHERE_END_DATE", endDate);
        }
        String dac = whereTransBookDO.getDac();
        if (!StringTool.isNullOrEmpty(dac)) {
            if (BookDOConst.TYPE_WATER.equals(dac)) {
                sqlWhere.append(" AND ( DAC IS NULL OR DAC = #{WHERE_DAC,jdbcType=VARCHAR} ) ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            } else {
                sqlWhere.append(" AND DAC =#{WHERE_DAC,jdbcType=VARCHAR} ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            }
        }
//		sqlWhere.append("AND (PLAT_DATE>='" + strDate + "' AND PLAT_DATE<='" + endDate + "') ");
        // 根据日期、批次号和序号排序
        sqlWhere.append("ORDER BY PLAT_DATE DESC,BAT_NO DESC,SER DESC");
        String sql = String.format(
                "select count(1) AS TOT_NUM," + "sum(TRAN_AMT) AS TOT_AMT," + "SUM(case when STAT = '"
                        + BatConst.DTL_STAT_SUCC + "' then 1 else 0 end) AS SUCC_TOT_NUM," + "SUM(case when STAT = '"
                        + BatConst.DTL_STAT_SUCC + "' then TRAN_AMT else 0.00 end) AS SUCC_TOT_AMT,"
                        + "SUM(case when STAT != '" + BatConst.DTL_STAT_SUCC + "' then 1 else 0 end) AS FAIL_TOT_NUM,"
                        + "SUM(case when STAT != '" + BatConst.DTL_STAT_SUCC
                        + "' then TRAN_AMT else 0.00 end) AS FAIL_TOT_AMT " + "from " + B_TABLE_NAME + " where 1=1 %s ",
                sqlWhere);

        JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
        List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, map);
        tmpMap = (Map<String, Object>) mapList.get(1);
        return tmpMap;

    }

    /**
     * 联机交易查询
     *
     * @param whereTransBookDO
     * @param strPlatDate
     * @param endPlatDate
     * @return
     */
    public List<BookDO> listTransBookDOForPageNew(BookDO whereTransBookDO, String strPlatDate, String endPlatDate) {
        String logFile = PubUtil.getLogFile();
        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append("WHERE 1=1 ");

        if (!StringTool.isNullOrEmpty(strPlatDate)) {
            sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_STR_DATE", strPlatDate);
        }
        if (!StringTool.isNullOrEmpty(endPlatDate)) {
            sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_END_DATE", endPlatDate);
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBusiNo())) {
            sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_BUSI_NO", whereTransBookDO.getBusiNo());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getChnlNo())) {
            sqlWhere.append(" AND CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CHNL_NO", whereTransBookDO.getChnlNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayNo())) {
            sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_NO", whereTransBookDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranStat())) {
            if (!"AA".equals(whereTransBookDO.getTranStat())) {
                sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");
                map.put("WHERE_TRAN_STAT", whereTransBookDO.getTranStat());
            }
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPrtStat())) {
            if (!"AA".equals(whereTransBookDO.getPrtStat())) {
                sqlWhere.append(" AND PRT_STAT=#{WHERE_PRT_STAT,jdbcType=VARCHAR} ");
                map.put("WHERE_PRT_STAT", whereTransBookDO.getPrtStat());
            }
        }

        //如果 客户号和小惠开户id都上送 那么能够查询出来客户号的记录以及小惠开户id的记录
        if(!StringTool.isNullOrEmpty(whereTransBookDO.getOpenId()) && !StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())){
            sqlWhere.append(" AND (CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} OR OPEN_ID=#{WHERE_OPEN_ID,jdbcType=VARCHAR})");
            map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
            map.put("WHERE_OPEN_ID", whereTransBookDO.getOpenId());
        }else{
            if (!StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())) {
                sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 客户号
                map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
            }

            if (!StringTool.isNullOrEmpty(whereTransBookDO.getOpenId())) {
                sqlWhere.append(" AND OPEN_ID=#{WHERE_OPEN_ID,jdbcType=VARCHAR} ");// 开户id
                map.put("WHERE_OPEN_ID", whereTransBookDO.getOpenId());
            }

        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranTp())) {
            sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_TRAN_TP", whereTransBookDO.getTranTp());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcct())) {
            sqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_ACCT", whereTransBookDO.getPayAcct());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcctName())) {
            sqlWhere.append(" AND PAY_ACCT_NAME=#{WHERE_PAY_ACCT_NAME,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_ACCT_NAME", whereTransBookDO.getPayAcctName());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayeeAcct())) {
            sqlWhere.append(" AND PAYEE_ACCT=#{WHERE_PAYEE_ACCT,jdbcType=VARCHAR} ");// 收款账号
            map.put("WHERE_PAYEE_ACCT", whereTransBookDO.getPayeeAcct());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayeeAcctName())) {
            sqlWhere.append(" AND PAYEE_ACCT_NAME=#{WHERE_PAYEE_ACCT_NAME,jdbcType=VARCHAR} ");// 收款账号名称
            map.put("WHERE_PAYEE_ACCT_NAME", whereTransBookDO.getPayeeAcctName());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getOweMonth())) {
            sqlWhere.append(" AND OWE_MONTH=#{WHERE_OWE_MONTH,jdbcType=VARCHAR} ");// 收费周期
            map.put("WHERE_OWE_MONTH", whereTransBookDO.getOweMonth());
        }

        // AA的时候查询全部记录
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getRfndStat()) && !"AA".equals(whereTransBookDO.getRfndStat())) {
            sqlWhere.append(" AND RFND_STAT=#{WHERE_RFND_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_STAT", whereTransBookDO.getRfndStat());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBrch())) {
            sqlWhere.append(" AND BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");
            map.put("WHERE_BRCH", whereTransBookDO.getBrch());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTlrNo())) {
            sqlWhere.append(" AND TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_TLR_NO", whereTransBookDO.getTlrNo());
        }
        String dac = whereTransBookDO.getDac();
        if (!StringTool.isNullOrEmpty(dac)) {
            if (BookDOConst.TYPE_WATER.equals(dac)) {
                sqlWhere.append(" AND ( DAC IS NULL OR DAC = #{WHERE_DAC,jdbcType=VARCHAR} ) ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            } else {
                sqlWhere.append(" AND DAC =#{WHERE_DAC,jdbcType=VARCHAR} ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            }
        }

        sqlWhere.append(" ORDER BY REQ_TIME DESC");
        String sql = String.format("SELECT * FROM %s %s", TABLE_NAME, sqlWhere);

        int rec = 0;
        List<Object> resList = null;

        try {
            int reqRecNum = (int) AppHeadUtil.getReqRecNum();
            int strRecSer = (int) AppHeadUtil.getStrRecSer();
            int start = (strRecSer - 1) * reqRecNum + 1;
            int end = start + reqRecNum - 1;
            resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }

        List<BookDO> transBookDOList = new ArrayList<BookDO>();
        rec = (int) resList.get(0);
        if (rec == 0) {
            return transBookDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            transBookDOList.add(new BookDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return transBookDOList;
    }

    /**
     * 查询批量明细数据
     *
     * @param whereTransBookDO
     * @param strDate
     * @param endDate
     * @return
     */
    public List<BatDtlDO> listBatTransBookDOForPageNew(BookDO whereTransBookDO, String strDate, String endDate) {
        String logFile = PubUtil.getLogFile();
        StringBuilder sqlWhere = new StringBuilder();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append("WHERE 1=1 ");

        if (!StringTool.isNullOrEmpty(strDate)) {
            sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_STR_DATE", strDate);
        }
        if (!StringTool.isNullOrEmpty(endDate)) {
            sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_END_DATE", endDate);
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBusiNo())) {
            sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_BUSI_NO", whereTransBookDO.getBusiNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayNo())) {
            sqlWhere.append(" AND PROT_NO=#{WHERE_PROT_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_PROT_NO", whereTransBookDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranStat())) {
            if (!"AA".equals(whereTransBookDO.getTranStat())) {
                if ("01".equals(whereTransBookDO.getTranStat())) {
                    sqlWhere.append(" AND STAT='10'");// 状态
                } else if ("02".equals(whereTransBookDO.getTranStat())) {
                    sqlWhere.append(" AND STAT!='10'");//
                }

            }
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())) {
            sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcct())) {
            sqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_ACCT", whereTransBookDO.getPayAcct());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcctName())) {
            sqlWhere.append(" AND PAY_ACCT_NAME=#{WHERE_PAY_ACCT_NAME,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_ACCT_NAME", whereTransBookDO.getPayAcctName());
        }

        String dac = whereTransBookDO.getDac();
        if (!StringTool.isNullOrEmpty(dac)) {
            if (BookDOConst.TYPE_WATER.equals(dac)) {
                sqlWhere.append(" AND ( DAC IS NULL OR DAC = #{WHERE_DAC,jdbcType=VARCHAR} ) ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            } else {
                sqlWhere.append(" AND DAC =#{WHERE_DAC,jdbcType=VARCHAR} ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            }
        }

        sqlWhere.append(" ORDER BY LAST_UPT_TIME DESC");
        String sql = String.format("SELECT * FROM %s %s", B_TABLE_NAME, sqlWhere);

        int rec = 0;
        List<Object> resList = null;

        try {
            int reqRecNum = (int) AppHeadUtil.getReqRecNum();
            int strRecSer = (int) AppHeadUtil.getStrRecSer();
            int start = (strRecSer - 1) * reqRecNum + 1;
            int end = start + reqRecNum - 1;
            resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, B_TABLE_NAME);
        }

        List<BatDtlDO> batDtlDOList = new ArrayList<BatDtlDO>();
        rec = (int) resList.get(0);
        if (rec == 0) {
            return batDtlDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            batDtlDOList.add(new BatDtlDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return batDtlDOList;
    }

    /**
     * 查询联机交易和批量扣款所有数据
     *
     * @param whereTransBookDO
     * @param strPlatDate
     * @param endPlatDate
     * @return
     */
    public List<BookDO> listAllBookDOForPageNew(BookDO whereTransBookDO, String strPlatDate, String endPlatDate) {
        String logFile = PubUtil.getLogFile();
        StringBuilder sqlWhere = new StringBuilder();
        StringBuilder batSqlWhere = new StringBuilder();

        Map<String, Object> map = new HashMap<>();
        sqlWhere.append("WHERE 1=1 ");
        batSqlWhere.append("WHERE 1=1 ");

        if (!StringTool.isNullOrEmpty(strPlatDate)) {
            sqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 业务编号
            batSqlWhere.append(" AND PLAT_DATE>=#{WHERE_STR_DATE,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_STR_DATE", strPlatDate);
        }
        if (!StringTool.isNullOrEmpty(endPlatDate)) {
            sqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 业务编号
            batSqlWhere.append(" AND PLAT_DATE<=#{WHERE_END_DATE,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_END_DATE", endPlatDate);
        }
//		sqlWhere.append(" AND PLAT_DATE>='" + strPlatDate + "' AND PLAT_DATE<='" + endPlatDate + "' ");
//		batSqlWhere.append(" AND PLAT_DATE>='" + strPlatDate + "' AND PLAT_DATE<='" + endPlatDate + "' ");

        boolean flg = true;
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBusiNo())) {
//			sqlWhere.append(" AND BUSI_NO='").append(whereTransBookDO.getBusiNo()).append("'");// 业务编号
//			batSqlWhere.append(" AND BUSI_NO='").append(whereTransBookDO.getBusiNo()).append("'");// 业务编号
            sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
            batSqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
            map.put("WHERE_BUSI_NO", whereTransBookDO.getBusiNo());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getChnlNo())) {
//			sqlWhere.append(" AND CHNL_NO='").append(whereTransBookDO.getChnlNo()).append("'");// 渠道编号
            sqlWhere.append(" AND CHNL_NO=#{WHERE_CHNL_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CHNL_NO", whereTransBookDO.getChnlNo());
            flg = false;
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayNo())) {
//			sqlWhere.append(" AND PAY_NO='").append(whereTransBookDO.getPayNo()).append("'");// 缴费号
//			batSqlWhere.append(" AND PROT_NO='").append(whereTransBookDO.getPayNo()).append("'");
            sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");
            batSqlWhere.append(" AND PROT_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_NO", whereTransBookDO.getPayNo());
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranStat())) {
            if (!"AA".equals(whereTransBookDO.getTranStat())) {
//				sqlWhere.append(" AND TRAN_STAT='").append(whereTransBookDO.getTranStat()).append("'");// 状态
                sqlWhere.append(" AND TRAN_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");
                map.put("WHERE_TRAN_STAT", whereTransBookDO.getTranStat());
                if ("01".equals(whereTransBookDO.getTranStat())) {
                    batSqlWhere.append(" AND STAT='10'");// 状态
                } else if ("02".equals(whereTransBookDO.getTranStat())) {
                    batSqlWhere.append(" AND STAT !='10'");// 状态
                } else {
                    flg = false;
                }
            }
        }
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPrtStat())) {
            if (!"AA".equals(whereTransBookDO.getPrtStat())) {
//				sqlWhere.append(" AND PRT_STAT='").append(whereTransBookDO.getPrtStat()).append("'");// 打印状态
                sqlWhere.append(" AND PRT_STAT=#{WHERE_PRT_STAT,jdbcType=VARCHAR} ");
                map.put("WHERE_PRT_STAT", whereTransBookDO.getPrtStat());
                flg = false;
            }
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getCustNo())) {
            sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");
            batSqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_CUST_NO", whereTransBookDO.getCustNo());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getOpenId())) {
            sqlWhere.append(" AND OPEN_ID=#{WHERE_OPEN_ID,jdbcType=VARCHAR} ");
            map.put("WHERE_OPEN_ID", whereTransBookDO.getOpenId());
            flg = false;
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTranTp())) {
            sqlWhere.append(" AND TRAN_TP=#{WHERE_TRAN_TP,jdbcType=VARCHAR} ");
            map.put("WHERE_TRAN_TP", whereTransBookDO.getTranTp());
            flg = false;
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcct())) {
            sqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");
            batSqlWhere.append(" AND PAY_ACCT=#{WHERE_PAY_ACCT,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_ACCT", whereTransBookDO.getPayAcct());
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getPayAcctName())) {
            sqlWhere.append(" AND PAY_ACCT_NAME=#{WHERE_PAY_ACCT_NAME,jdbcType=VARCHAR} ");
            batSqlWhere.append(" AND PAY_ACCT_NAME=#{WHERE_PAY_ACCT_NAME,jdbcType=VARCHAR} ");
            map.put("WHERE_PAY_ACCT_NAME", whereTransBookDO.getPayAcctName());

        }

        // AA的时候查询全部记录
        if (!StringTool.isNullOrEmpty(whereTransBookDO.getRfndStat()) && !"AA".equals(whereTransBookDO.getRfndStat())) {
            sqlWhere.append(" AND RFND_STAT=#{WHERE_RFND_STAT,jdbcType=VARCHAR} ");
            map.put("WHERE_RFND_STAT", whereTransBookDO.getRfndStat());
            if (!"00".equals(whereTransBookDO.getRfndStat())) {
                flg = false;
            }
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getBrch())) {
            sqlWhere.append(" AND BRCH=#{WHERE_BRCH,jdbcType=VARCHAR} ");
            map.put("WHERE_BRCH", whereTransBookDO.getBrch());
            flg = false;
        }

        if (!StringTool.isNullOrEmpty(whereTransBookDO.getTlrNo())) {
            sqlWhere.append(" AND TLR_NO=#{WHERE_TLR_NO,jdbcType=VARCHAR} ");
            map.put("WHERE_TLR_NO", whereTransBookDO.getTlrNo());
            flg = false;
        }

        String dac = whereTransBookDO.getDac();
        if (!StringTool.isNullOrEmpty(dac)) {
            if (BookDOConst.TYPE_WATER.equals(dac)) {
                sqlWhere.append(" AND ( DAC IS NULL OR DAC = #{WHERE_DAC,jdbcType=VARCHAR} ) ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            } else {
                sqlWhere.append(" AND DAC =#{WHERE_DAC,jdbcType=VARCHAR} ");
                map.put("WHERE_DAC", whereTransBookDO.getDac());
            }
        }

        String sql = "";
        if (!flg) {
            sql = String.format("SELECT * FROM %s %s ORDER BY REQ_TIME DESC", TABLE_NAME, sqlWhere);
        } else {
            sql = String.format("SELECT A.* FROM ( SELECT *  FROM %s %s  UNION ALL SELECT  PLAT_DATE, BAT_NO AS PLAT_SEQ, "
                    + "  PLAT_DATE AS REQ_DATE, " + "   BAT_NO||'_'||SER AS REQ_SEQ, "
                    + "   LAST_UPT_TIME AS REQ_TIME, " + "   '' AS RESP_DATE, " + "   '' AS RESP_SEQ, "
                    + "   '' AS TRAN_TP, " + "   '' AS TRAN_CODE, " + "   ( " + "   CASE STAT"
                    + "    WHEN '10' THEN '01' " + "    ELSE '02' " + "   END) TRAN_STAT, " + "   '' AS REQ_HOST_DATE, "
                    + "   '' AS REQ_HOST_SEQ, " + "   HOST_DATE, " + "   HOST_SEQ, " + "   '' AS HOST_STAT, "
                    + "   'N' AS DCT_FLG, " + "   '' AS DCT_DATE, " + "   '' AS DCT_SEQ, " + "   '' AS DCT_STAT, "
                    + "   '' AS OTH_DATE, " + "   OTH_SEQ, " + "   '' AS OTH_STAT, " + "   '' AS SEQ_TP, "
                    + "   '' AS CHNL_NO, " + "   '' AS LEGA_NO, " + "   BUSI_NO, " + "   BUSI_NAME, "
                    + "   '' AS ENTR_NO, " + "   '' AS ENTR_NAME, " + "   '' AS SUB_ENTR_NO, "
                    + "   '' AS SUB_ENTR_NAME, " + "   '' AS BELONG_BRCH, " + "   '' AS TERM_NO, " + "   '' AS TLR_NO, "
                    + "   PAY_OPEN_BANK AS BRCH, " + "   '' AS OPEN_CUST_BRCH, " + "   '' AS AUTH_TLR_NO, "
                    + "   '' AS AUTH_BRCH, " + "   '' AS INSPT_TLR_NO, " + "   '' AS INSPT_BRCH, "
                    + "   '' AS RECV_SND_FLG, " + "   0.00 AS AMT, " + "   0.00 AS LATE_FEE_AMT, "
                    + "   0.00 AS FEE_AMT, " + "   0.00 AS DCT_AMT, " + "   TRAN_AMT AS TOT_AMT, "
                    + "   TRAN_AMT AS PRCTL_AMT, " + "   '' AS RFND_STAT, " + "   0.00 AS RFND_AMT, "
                    + "   'A' AS PAY_TP, " + "   CUST_NO, " + "   '' AS OPEN_ID, " + "   '' AS CUST_NAME, "
                    + "   '' AS CURR, " + "   '' AS CASH_REM_FLG, " + "   PAY_ACCT, " + "   PAY_ACCT_NAME, "
                    + "   PAYEE_ACCT, " + "   PAYEE_ACCT_NAME, " + "   '' AS WDR_METH, " + "   '' AS VCH_TP, "
                    + "   '' AS VCH_NO, " + "   '' AS VCH_DATE, " + "   '' AS CERT_TP, " + "   '' AS CERT_NO, "
                    + "   SUM_CODE, " + "   SUM_DESC, " + "   '' AS PRT_STAT, " + "   PROT_NO AS PAY_NO, "
                    + "   CUST_NAME AS NAME, " + "   '' AS OWE_MONTH, " + "   ADDR, " + "   '' AS CTCT_PHONE_NO, "
                    + "   '' AS BILL_NO, " + "   '' AS PAY_DATE, " + "   '' AS REVS_DATE, " + "   '' AS REVS_SEQ, "
                    + "   '' AS REVS_DESC, " + "   '' AS REVS_RET_CODE, " + "   '' AS REVS_RET_MSG, "
                    + "   '' AS CHK_FLG, " + "   '' AS CHK_NO, " + "   '' AS CLR_DATE, " + "   '' AS CHK_STAT, "
                    + "   '' AS ERR_TP, " + "   RET_CODE, " + "   RET_MSG, " + "   0 AS PROC_NUM, "
                    + "   '' AS LOCK_STAT, " + "   LAST_UPT_TIME, " + "   SHORT_RMRK, " + "   MID_RMRK, "
                    + "   LONG_RMRK, " + "   DAC " + "  FROM %s %s  AND STAT != '00' ) A " + "  ORDER BY "
                    + "   A.REQ_TIME DESC ", TABLE_NAME, sqlWhere, "T_MLPP_BAT_DTL", batSqlWhere);
        }
        int rec = 0;
        List<Object> resList = null;

        try {
            int reqRecNum = (int) AppHeadUtil.getReqRecNum();
            int strRecSer = (int) AppHeadUtil.getStrRecSer();
            int start = (strRecSer - 1) * reqRecNum + 1;
            int end = start + reqRecNum - 1;
            resList = DBUtil.executeSqlByMapOnPage(sql, map, start, end);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
        List<BookDO> transBookDOList = new ArrayList<BookDO>();
        rec = (int) resList.get(0);
        if (rec == 0) {
            return transBookDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            transBookDOList.add(new BookDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return transBookDOList;
    }

    /**
     * 统计当日待清算金额和待清算笔数
     *
     * @param platDate
     * @param busiNo   业务编号
     * @return
     * @throws Exception
     */
    public List<Object> sumWaitData(String platDate, String busiNo) throws Exception {
        String logFile = PubUtil.getLogFile();
        String sql = String.format(
                "SELECT COUNT(1) AS WAIT_CLR_NUM,SUM(PRCTL_AMT) AS WAIT_CLR_AMT FROM " + BookDO.TABLE_NAME
                        + " WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND TRAN_STAT='%s'",
                platDate, busiNo, BookDOConst.TRAN_STAT_SUCC);
        TrcLog.log(logFile, "统计当日待清算金额和待清算笔数sql[" + sql + "]");
        JDBCExecuter jdbcInst = JDBCExecuter.getInstance();
        List<Object> mapList = jdbcInst.jdbcExecuteByMap(sql, Sql.SELLIST, null);
        return mapList;
    }

    /**
     * 根据营销登记簿订单号及对账不平状态获取缴费记录
     *
     * @param platDate
     * @param ordNo
     * @return
     */
    public BookDO getErrBookDOByDctOrdNo(String platDate, String ordNo) {
        String logFile = PubUtil.getLogFile();
        String sql = String.format(
                "SELECT * FROM %s WHERE PLAT_DATE='%s' AND PLAT_SEQ IN (SELECT DISTINCT PLAT_SEQ FROM T_MLPP_DCT_BOOK WHERE PLAT_DATE='%s' AND ORD_NO='%s') AND TRAN_STAT !='01'",
                TABLE_NAME, platDate, platDate, ordNo, ChkConst.CHK_STAT_EQUAL);
        TrcLog.info(logFile, "数据库语句" + sql);

        IBaseDos dos = DBUtil.getIBaseDos();
        int recNum;
        try {
            ElemUtil.delete(TABLE_NAME);
            recNum = dos.executeSql(Sql.SELLIST, sql, TABLE_NAME);
            if (recNum > 1) {
                TrcLog.log(logFile, "注意：根据营销订单号获取了多个原交易，请注意！！！");
            }
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace();
            throw new BaseException("80001005", e); // 80001005-数据库操作异常，请联系系统技术人员处理。
        }
        if (recNum <= 0) {
            TrcLog.info(logFile, "获取表记录不存在");
            return null;
        }
        BookDO bookDO = new BookDO(0);
        return bookDO;
    }

    public BookDO getBookByPlatDateSeq(String origReqSeq, String origReqDate) {
        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_DATE", origReqDate);
        sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_SEQ", origReqSeq);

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
        BookDO bookDO = new BookDO((Map<String, Object>) resList.get(1));
        return bookDO;
    }

    // 获取对账完成后核心成功，本地总状态非成功交易。
    public List<BookDO> getChkHostNotEqual(BookDO whereBookDO) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台日期
        map.put("WHERE_PLAT_DATE", whereBookDO.getPlatDate());
        if (!StringTool.isNullOrEmpty(whereBookDO.getPlatSeq())) {
            sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
            map.put("WHERE_PLAT_SEQ", whereBookDO.getPlatSeq());
        }
        sqlWhere.append(" AND TRAN_STAT!=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_TRAN_STAT", BookDOConst.TRAN_STAT_SUCC);
        sqlWhere.append(" AND HOST_STAT=#{WHERE_TRAN_STAT,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_TRAN_STAT", BookDOConst.HOST_STAT_SUCC);
        sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_BUSI_NO", whereBookDO.getBusiNo());
        sqlWhere.append(" AND SEQ_TP=#{WHERE_SEQ_TP,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_SEQ_TP", whereBookDO.getSeqTp());


        String sql = String.format("SELECT * FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            TrcLog.info(logFile, whereBookDO.toString());
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BookDO> bookDOList = new ArrayList<BookDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return bookDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            bookDOList.add(new BookDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return bookDOList;
    }

    /**
     * 获取非联网缴费明细列表
     *
     * @param whereSubBookDO
     * @return
     */
    public List<OfflineDtlDO> getSubList(OfflineDtlDO whereSubBookDO) {
        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE PLAT_DATE=#{WHERE_PLAT_DATE,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_DATE", whereSubBookDO.getPlatDate());
        sqlWhere.append(" AND PLAT_SEQ=#{WHERE_PLAT_SEQ,jdbcType=VARCHAR} ");// 平台流水
        map.put("WHERE_PLAT_SEQ", whereSubBookDO.getPlatSeq());

        String sql = String.format("SELECT * FROM " + O_TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, O_TABLE_NAME + "查询失败");
        }
        if ((int) resList.get(0) == 0) {
            return null;
        }
        List<OfflineDtlDO> offlineDtlDOList = new ArrayList<OfflineDtlDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return offlineDtlDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            offlineDtlDOList.add(new OfflineDtlDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return offlineDtlDOList;


    }

    public List<BookDO> listTransBook(BookDO whereBookDO) {
        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" AND CUST_NO=#{WHERE_CUST_NO,jdbcType=VARCHAR} ");// 客户号
        map.put("WHERE_CUST_NO", whereBookDO.getCustNo());
        sqlWhere.append(" AND BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");// 业务编号
        map.put("WHERE_BUSI_NO", whereBookDO.getBusiNo());
        sqlWhere.append(" AND PAY_NO=#{WHERE_PAY_NO,jdbcType=VARCHAR} ");// 缴费学号
        map.put("WHERE_PAY_NO", whereBookDO.getPayNo());

        String sql = String.format("SELECT BUSI_NO,BUSI_NO,DISTINCT PAY_NO,NAME,TOT_AMT FROM " + TABLE_NAME + sqlWhere);

        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELLIST, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME + "查询失败");
        }
        List<BookDO> bookDOList = new ArrayList<BookDO>();
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return bookDOList;
        }
        for (int iNum = 0; iNum < rec; iNum++) {
            bookDOList.add(new BookDO((Map<String, Object>) resList.get(iNum + 1)));
        }
        return bookDOList;
    }

    /**
     * 锁定Book表锁定状态
     * @param origBookDO
     * @param origLockStat
     * @param lockStat
     * @return
     */
    public int updateBookForLockStat(BookDO origBookDO, String origLockStat, String lockStat) {
        String logFile = PubUtil.getLogFile();
        String sql = String.format(
                "UPDATE %s SET LOCK_STAT = '%s',LAST_UPT_TIME='%s' "
                        + " WHERE PLAT_DATE='%s' AND PLAT_SEQ='%s' AND LOCK_STAT='%s'  ",
                TABLE_NAME, lockStat, DateTool.getNowDateByFmt("yyyyMMddHHmmss"),
                origBookDO.getPlatDate(),origBookDO.getPlatSeq(),origLockStat);
        TrcLog.log(logFile, "sql=[" + sql + "]");
        IBaseDos dos = DBUtil.getIBaseDos();
        int rec;
        try {
            rec = dos.executeSql(Sql.UPDATE, sql, null);
            DBUtil.commit();
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, TABLE_NAME);
        }
        return rec;
    }

    public static String getKv(String busino,String keyno){
        String sql = String.format("select KV from %s WHERE KEY_NO = '%s' AND BUSI_NO ='%s'",
                P_TABLE_NAME,keyno,busino);
        IBaseDos dos = DBUtil.getIBaseDos();
        int rec;
        String kvStr = "";
        try {
            rec = dos.executeSql(Sql.SELECT, sql, "T_MBAT_PARA");
            DBUtil.commit();
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(PubUtil.getLogFile(), "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, P_TABLE_NAME);
        }
        if (rec<=0){
            return null;
        }else {
            kvStr =  (String) ElemUtil.get("T_MBAT_PARA.KV", 0);
            return kvStr;
        }
    }

}
