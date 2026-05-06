package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppErrListQryResListDTO {

    private String busiNo;//业务编号
    private String busiName;//业务名称
    private String clrDate;//清算日期
    private String payNo;//缴费号
    private String acct;//账号
    private String name;//名称
    private double amt;//金额
    private String payTp;//支付类型
    private String errDesc;//差错描述
    private String stat;//状态
    private String origPlatDate;//平台日期
    private String origPlatSeq;//平台流水
    private String tranTp;//缴费类型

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

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public String getAcct() {
        return acct;
    }

    public void setAcct(String acct) {
        this.acct = acct;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getAmt() {
        return amt;
    }

    public void setAmt(double amt) {
        this.amt = amt;
    }

    public String getPayTp() {
        return payTp;
    }

    public void setPayTp(String payTp) {
        this.payTp = payTp;
    }

    public String getErrDesc() {
        return errDesc;
    }

    public void setErrDesc(String errDesc) {
        this.errDesc = errDesc;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public String getOrigPlatDate() {
        return origPlatDate;
    }

    public void setOrigPlatDate(String origPlatDate) {
        this.origPlatDate = origPlatDate;
    }

    public String getOrigPlatSeq() {
        return origPlatSeq;
    }

    public void setOrigPlatSeq(String origPlatSeq) {
        this.origPlatSeq = origPlatSeq;
    }

    public String getTranTp() {
        return tranTp;
    }

    public void setTranTp(String tranTp) {
        this.tranTp = tranTp;
    }
}

