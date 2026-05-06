package com.adtec.starring_abf.busi.mlpp.pub.chk.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : PosDtlDO
 * 功能说明: 收单对账明细表
 */
public class PosDtlDO {

    private static final String TABLE_NAME = "T_MLPP_POS_DTL";

    public static final String BUSI_STAT_SUCC = "00";
    public static final String BUSI_STAT_PROC = "01";
    public static final String BUSI_STAT_FAIL = "02";
    //清算文件  非码牌
    public static final String  CLEAR_TYPE_NOT_CARD  = "CLEAR_N";
    //清算文件  码牌
    public static final String  CLEAR_TYPE_CARD  = "CLEAR_Y";

    private String chkDate;//对账日期
    private String chkStat;//对账状态
    private String time;//时间
    private String posSeq;//收单流水
    private double tranAmt;//交易金额
    private String merOrdNo;//商户订单号
    private String origPosSeq;//原收单流水号
    private String origMerOrdNo;//原商户订单号
    private String mertNo;//商户号
    private String tranDate;//交易日期
    private String busiNo;//业务编号
    private String payNo;//缴费号-学号
    private String payBillNo;//缴费账单编号
    private String payBillSer;//缴费账单序号
    private String payPosts;//支付附言
    private double feeAmt;//手续费金额
    private String shortRmrk;//短备注
    private String midRmrk;//中备注
    private String longRmrk;//长备注
    private String dac;//DAC


    /*
     *初始化
     */
    public PosDtlDO() {

        chkDate = "";
        chkStat = "";
        time = "";
        posSeq = "";
        tranAmt = 0.00;
        merOrdNo = "";
        origPosSeq = "";
        origMerOrdNo = "";
        mertNo = "";
        tranDate = "";
        busiNo = "";
        payNo = "";
        payBillNo = "";
        payBillSer = "";
        payPosts = "";
        feeAmt = 0.00;
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
        dac = "";
    }


    /*
     *从数据对象构造实例
     */
    public PosDtlDO(int idx) {
        chkDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_DATE");
        chkStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHK_STAT");
        time = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TIME");
        posSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].POS_SEQ");
        if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT")) {
            tranAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TRAN_AMT");
        }
        merOrdNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MER_ORD_NO");
        origPosSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORIG_POS_SEQ");
        origMerOrdNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORIG_MER_ORD_NO");
        mertNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MERT_NO");
        tranDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TRAN_DATE");
        busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
        payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
        payBillNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_BILL_NO");
        payBillSer = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_BILL_SER");
        payPosts = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_POSTS");
        if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
            feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
        }
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
        dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
    }


    /*
     *从map构造实例
     */
    public PosDtlDO(Map<String, Object> map) {
        chkDate = (String) map.get("CHK_DATE");
        chkStat = (String) map.get("CHK_STAT");
        time = (String) map.get("TIME");
        posSeq = (String) map.get("POS_SEQ");
        if (map.get("TRAN_AMT") != null) {
            tranAmt = Double.parseDouble(map.get("TRAN_AMT").toString());
        }
        merOrdNo = (String) map.get("MER_ORD_NO");
        origPosSeq = (String) map.get("ORIG_POS_SEQ");
        origMerOrdNo = (String) map.get("ORIG_MER_ORD_NO");
        mertNo = (String) map.get("MERT_NO");
        tranDate = (String) map.get("TRAN_DATE");
        busiNo = (String) map.get("BUSI_NO");
        payNo = (String) map.get("PAY_NO");
        payBillNo = (String) map.get("PAY_BILL_NO");
        payBillSer = (String) map.get("PAY_BILL_SER");
        payPosts = (String) map.get("PAY_POSTS");
        if (map.get("FEE_AMT") != null) {
            feeAmt = Double.parseDouble(map.get("FEE_AMT").toString());
        }
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");
        dac = (String) map.get("DAC");
    }


    /*
     *从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_DATE", CommUtil.trim(chkDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CHK_STAT", CommUtil.trim(chkStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TIME", CommUtil.trim(time));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].POS_SEQ", CommUtil.trim(posSeq));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_AMT", tranAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MER_ORD_NO", CommUtil.trim(merOrdNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ORIG_POS_SEQ", CommUtil.trim(origPosSeq));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ORIG_MER_ORD_NO", CommUtil.trim(origMerOrdNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MERT_NO", CommUtil.trim(mertNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TRAN_DATE", CommUtil.trim(tranDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_BILL_NO", CommUtil.trim(payBillNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_BILL_SER", CommUtil.trim(payBillSer));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_POSTS", CommUtil.trim(payPosts));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
    }


    /*
     *toString
     */
    @Override
    public String toString() {
        return "PosDtlDO [chkDate=" + chkDate + ",chkStat=" + chkStat + ",time=" + time + ",posSeq=" + posSeq + ",tranAmt=" + tranAmt + ",merOrdNo=" + merOrdNo + ",origPosSeq=" + origPosSeq + ",origMerOrdNo=" + origMerOrdNo + ",mertNo=" + mertNo + ",tranDate=" + tranDate + ",busiNo=" + busiNo + ",payNo=" + payNo +",payBillNo=" + payBillNo +",payBillSer=" + payBillSer +",payPosts=" + payPosts + ",feeAmt=" + feeAmt + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
    }


    public String getChkDate() {
        return chkDate;
    }

    public void setChkDate(String chkDate) {
        this.chkDate = chkDate;
    }

    public String getChkStat() {
        return chkStat;
    }

    public void setChkStat(String chkStat) {
        this.chkStat = chkStat;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getPosSeq() {
        return posSeq;
    }

    public void setPosSeq(String posSeq) {
        this.posSeq = posSeq;
    }

    public double getTranAmt() {
        return tranAmt;
    }

    public void setTranAmt(double tranAmt) {
        this.tranAmt = tranAmt;
    }

    public String getMerOrdNo() {
        return merOrdNo;
    }

    public void setMerOrdNo(String merOrdNo) {
        this.merOrdNo = merOrdNo;
    }

    public String getOrigPosSeq() {
        return origPosSeq;
    }

    public void setOrigPosSeq(String origPosSeq) {
        this.origPosSeq = origPosSeq;
    }

    public String getOrigMerOrdNo() {
        return origMerOrdNo;
    }

    public void setOrigMerOrdNo(String origMerOrdNo) {
        this.origMerOrdNo = origMerOrdNo;
    }

    public String getMertNo() {
        return mertNo;
    }

    public void setMertNo(String mertNo) {
        this.mertNo = mertNo;
    }

    public String getTranDate() {
        return tranDate;
    }

    public void setTranDate(String tranDate) {
        this.tranDate = tranDate;
    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getPayPosts() {
        return payPosts;
    }

    public void setPayPosts(String payPosts) {
        this.payPosts = payPosts;
    }

    public double getFeeAmt() {
        return feeAmt;
    }

    public void setFeeAmt(double feeAmt) {
        this.feeAmt = feeAmt;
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

    public String getDac() {
        return dac;
    }

    public void setDac(String dac) {
        this.dac = dac;
    }

    public String getPayBillNo() {
        return payBillNo;
    }

    public void setPayBillNo(String payBillNo) {
        this.payBillNo = payBillNo;
    }

    public String getPayBillSer() {
        return payBillSer;
    }

    public void setPayBillSer(String payBillSer) {
        this.payBillSer = payBillSer;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }
}

