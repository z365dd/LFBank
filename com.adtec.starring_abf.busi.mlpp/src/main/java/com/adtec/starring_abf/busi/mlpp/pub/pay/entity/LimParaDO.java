package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.math.BigDecimal;
import java.util.Map;

public class LimParaDO {

    private static final String TABLE_NAME = "T_MLPP_LIM_PARA";

    //业务编号
    private String busiNo;
    //业务名称
    private String busiName;
    //单笔限额
    private Double tranAmt;
    //单日限额
    private Double dayAmt;
    //短备注
    private String shortRmrk;
    //中备注
    private String midRmrk;
    //长备注
    private String longRmrk;

    /*
     *初始化
     */
    public LimParaDO() {
        busiNo = "";
        busiName = "";
        tranAmt = 0.00;
        dayAmt = 0.00;
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
    }

    /*
     *从数据对象构造实例
     */
    public LimParaDO(int idx) {
        busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
        busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
        dayAmt = (double) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAY_AMT");
        tranAmt = (double) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_AMT");
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
    }

    /*
     *从map构造实例
     */
    public LimParaDO(Map<String, Object> map) {
        busiNo = (String) map.get("BUSI_NO");
        busiName = (String) map.get("BUSI_NAME");
        dayAmt = ((BigDecimal) map.get("DAY_AMT")).doubleValue();
        tranAmt = ((BigDecimal) map.get("TRAN_AMT")).doubleValue();
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");

    }


    /*
     *从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].DAY_AMT", dayAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
    }


    /*
     *toString
     */
    @Override
    public String toString() {
        return "LimParaDO [busiNo=" + busiNo + ",busiName=" + busiName + ",dayAmt=" + dayAmt + ",tranAmt=" + tranAmt + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
    }


    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getBusiName() {
        return busiName;
    }

    public void setBusiName(String busiName) {
        this.busiName = busiName;
    }

    public Double getTranAmt() {
        return tranAmt;
    }

    public void setTranAmt(Double tranAmt) {
        this.tranAmt = tranAmt;
    }

    public Double getDayAmt() {
        return dayAmt;
    }

    public void setDayAmt(Double dayAmt) {
        this.dayAmt = dayAmt;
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
