package com.adtec.starring_abf.busi.mlpp.dto.out.pos;

public class PosPayRefundResDTO {
    private String orderId;//缴费平台退款订单号
    private String rnfdSeq;//收单退款流水号
    private double rnfdAmt;//退款金额
    private String busiStat;//业务状态 00-处理成功 01-业务处理中 02-业务处理失败
    private String clrDate;//清算日期

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getRnfdSeq() {
        return rnfdSeq;
    }

    public void setRnfdSeq(String rnfdSeq) {
        this.rnfdSeq = rnfdSeq;
    }

    public double getRnfdAmt() {
        return rnfdAmt;
    }

    public void setRnfdAmt(double rnfdAmt) {
        this.rnfdAmt = rnfdAmt;
    }

    public String getBusiStat() {
        return busiStat;
    }

    public void setBusiStat(String busiStat) {
        this.busiStat = busiStat;
    }

    public String getClrDate() {
        return clrDate;
    }

    public void setClrDate(String clrDate) {
        this.clrDate = clrDate;
    }
}
