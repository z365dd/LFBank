package com.adtec.starring_abf.busi.mlpp.dto.out.pos;

public class PosPayRefundReqDTO {
    private String userId;//用户编号
    private String mertNo;//商户号
    private String orderId;//商户订单号(渠道端生成的订单号 缴费平台自己的流水)
    private double rfndAmt;//退款金额
    private String posOrigReqDate;//原交易日期
    private String posOrigReqSeq;//原交易订单号(缴费上送的收单流水)
    private String chanlId;//渠道号

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getMertNo() {
        return mertNo;
    }

    public void setMertNo(String mertNo) {
        this.mertNo = mertNo;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public double getRfndAmt() {
        return rfndAmt;
    }

    public void setRfndAmt(double rfndAmt) {
        this.rfndAmt = rfndAmt;
    }

    public String getPosOrigReqDate() {
        return posOrigReqDate;
    }

    public void setPosOrigReqDate(String posOrigReqDate) {
        this.posOrigReqDate = posOrigReqDate;
    }

    public String getPosOrigReqSeq() {
        return posOrigReqSeq;
    }

    public void setPosOrigReqSeq(String posOrigReqSeq) {
        this.posOrigReqSeq = posOrigReqSeq;
    }

    public String getChanlId() {
        return chanlId;
    }

    public void setChanlId(String chanlId) {
        this.chanlId = chanlId;
    }
}
