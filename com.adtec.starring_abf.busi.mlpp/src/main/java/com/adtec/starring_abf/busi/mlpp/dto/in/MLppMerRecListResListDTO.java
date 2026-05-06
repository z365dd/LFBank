package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppMerRecListResListDTO {

    private long ser;//序号
    private String busiNo;//业务编号
    private String busiName;//业务名称
    private String clrDate;//清算日期
    private String reqDate;//入账日期
    private String payeeAcct;//收款账号
    private long totNum;//总数量
    private double totAmt;//总金额
    private double clrAmt;//清算金额
    private double dctMertAmt;//商户补贴金额
    private double dctBankAmt;//本行承担金额
    private double feeAmt;//手续费金额
    private double batAmt;//批量金额
    private double rfndAmt;//退款金额
    private double mualAmt;//差错补录金额
    private double othAmt;//码牌金额
    private String stat;//清算状态

    public long getSer() {
        return ser;
    }

    public void setSer(long ser) {
        this.ser = ser;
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

    public String getClrDate() {
        return clrDate;
    }

    public void setClrDate(String clrDate) {
        this.clrDate = clrDate;
    }

    public long getTotNum() {
        return totNum;
    }

    public void setTotNum(long totNum) {
        this.totNum = totNum;
    }

    public double getTotAmt() {
        return totAmt;
    }

    public void setTotAmt(double totAmt) {
        this.totAmt = totAmt;
    }

    public double getClrAmt() {
        return clrAmt;
    }

    public void setClrAmt(double clrAmt) {
        this.clrAmt = clrAmt;
    }

    public double getDctMertAmt() {
        return dctMertAmt;
    }

    public void setDctMertAmt(double dctMertAmt) {
        this.dctMertAmt = dctMertAmt;
    }

    public double getDctBankAmt() {
        return dctBankAmt;
    }

    public void setDctBankAmt(double dctBankAmt) {
        this.dctBankAmt = dctBankAmt;
    }

    public double getFeeAmt() {
        return feeAmt;
    }

    public void setFeeAmt(double feeAmt) {
        this.feeAmt = feeAmt;
    }

    public double getBatAmt() {
        return batAmt;
    }

    public void setBatAmt(double batAmt) {
        this.batAmt = batAmt;
    }

    public String getReqDate() {
        return reqDate;
    }

    public void setReqDate(String reqDate) {
        this.reqDate = reqDate;
    }

    public String getPayeeAcct() {
        return payeeAcct;
    }

    public void setPayeeAcct(String payeeAcct) {
        this.payeeAcct = payeeAcct;
    }

    public double getRfndAmt() {
        return rfndAmt;
    }

    public void setRfndAmt(double rfndAmt) {
        this.rfndAmt = rfndAmt;
    }

    public double getMualAmt() {
        return mualAmt;
    }

    public void setMualAmt(double mualAmt) {
        this.mualAmt = mualAmt;
    }

    public double getOthAmt() {
        return othAmt;
    }

    public void setOthAmt(double othAmt) {
        this.othAmt = othAmt;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }
}

