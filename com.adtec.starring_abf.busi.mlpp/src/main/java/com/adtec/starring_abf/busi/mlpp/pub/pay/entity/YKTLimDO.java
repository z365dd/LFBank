package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.math.BigDecimal;
import java.util.Map;

public class YKTLimDO {

    private static final String TABLE_NAME = "T_MLPP_YKT_LIM";

    //业务编号
    private String busiNo;
    //一卡通账号
    private String payNo;
    //交易日期
    private String tranDate;
    //交易金额
    private Double tranAmt;
    //锁定状态
    private String lockStat;
    //短备注
    private String shortRmrk;
    //中备注
    private String midRmrk;
    //长备注
    private String longRmrk;

    /*
     *初始化
     */
    public YKTLimDO() {
        busiNo = "";
        payNo = "";
        tranDate = "";
        tranAmt = 0.00;
        lockStat = "";
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
    }

    /*
     *从数据对象构造实例
     */
    public YKTLimDO(int idx) {
        busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
        payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
        tranDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_DATE");
        tranAmt = (double) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_AMT");
        lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
    }

    /*
     *从map构造实例
     */
    public YKTLimDO(Map<String, Object> map) {
        busiNo = (String) map.get("BUSI_NO");
        payNo = (String) map.get("PAY_NO");
        tranDate = (String) map.get("TRAN_DATE");
        tranAmt = ((BigDecimal) map.get("TRAN_AMT")).doubleValue();
        lockStat = (String) map.get("LOCK_STAT");
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");

    }


    /*
     *从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_DATE", CommUtil.trim(tranDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
    }


    /*
     *toString
     */
    @Override
    public String toString() {
        return "YKTLimDO [busiNo=" + busiNo + ",payNo=" + payNo + ",tranDate=" + tranDate + ",tranAmt=" + tranAmt +  ",lockStat=" + lockStat + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
    }


    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public String getTranDate() {
        return tranDate;
    }

    public void setTranDate(String tranDate) {
        this.tranDate = tranDate;
    }

    public Double getTranAmt() {
        return tranAmt;
    }

    public void setTranAmt(Double tranAmt) {
        this.tranAmt = tranAmt;
    }

    public String getLockStat() {
        return lockStat;
    }

    public void setLockStat(String lockStat) {
        this.lockStat = lockStat;
    }

    public String getShortRmrk() {
        return shortRmrk;
    }

    public void setShortRmrk(String shortRmrk) {
        this.shortRmrk = shortRmrk;
    }

    public String getMidRmrk() {
        return midRmrk;
    }

    public void setMidRmrk(String midRmrk) {
        this.midRmrk = midRmrk;
    }

    public String getLongRmrk() {
        return longRmrk;
    }

    public void setLongRmrk(String longRmrk) {
        this.longRmrk = longRmrk;
    }
}
