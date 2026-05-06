package com.adtec.starring_abf.busi.mlpp.dto.in;


public class MLppMerRecDtlResListDTO {

    private String busiNo;//业务编号
    private String busiName;//业务名称
    private String clrDate;//清算日期
    private String chnlNo;//渠道号
    private String payTp;//支付类型
    private long totNum;//总数量
    private double totAmt;//总金额
    private double clrAmt;//清算金额
    private double dctMertAmt;//商户补贴金额
    private double dctBankAmt;//本行承担金额
    private double feeAmt;//手续费金额
    private double batAmt;//批量金额
    private double dctAmt;//优惠金额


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

    public String getChnlNo() {
        return chnlNo;
    }

    public void setChnlNo(String chnlNo) {
        this.chnlNo = chnlNo;
    }

    public String getPayTp() {
        return payTp;
    }

    public void setPayTp(String payTp) {
        this.payTp = payTp;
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

    public double getDctAmt() {
        return dctAmt;
    }

    public void setDctAmt(double dctAmt) {
        this.dctAmt = dctAmt;
    }

    public double getBatAmt() {
        return batAmt;
    }

    public void setBatAmt(double batAmt) {
        this.batAmt = batAmt;
    }
}

