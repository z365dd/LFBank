package com.adtec.starring_abf.busi.mlpp.dto.out.pos;

public class PosOrderStaQryReqDTO {
    private String userId;//用户编号(不上送)
    private String mertNo;//商户号
    private String orderId;//商户订单号（原交易上送的生活缴费平台订单号)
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

    public String getChanlId() {
        return chanlId;
    }

    public void setChanlId(String chanlId) {
        this.chanlId = chanlId;
    }
}
