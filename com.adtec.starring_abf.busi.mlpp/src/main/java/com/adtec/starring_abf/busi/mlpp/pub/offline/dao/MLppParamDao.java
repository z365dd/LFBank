package com.adtec.starring_abf.busi.mlpp.pub.offline.dao;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 生活缴费平台配置表
 */
public class MLppParamDao {
    private static final String TABLE_NAME = "T_MLPP_PARA";

    private static MLppParamDao inst = null;

    public static synchronized MLppParamDao getInstance() {

        if (inst == null) {
            inst = new MLppParamDao();
        }
        return inst;
    }



    public Map<String, Object> getParam(String paramKey) {

        String logFile = PubUtil.getLogFile();

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();

        sqlWhere.append(" WHERE KEY=#{WHERE_KEY,jdbcType=VARCHAR} ");// 业务编号
        map.put("WHERE_KEY", paramKey);

        String sql = String.format(
                "SELECT PARA_VAL FROM %s %s ",
                TABLE_NAME, sqlWhere.toString());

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
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return null;
        }
        Map<String, Object> object = (Map<String, Object>) resList.get(1);
        return object;

    }
}
