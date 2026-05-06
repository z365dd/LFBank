package com.adtec.starring_abf.busi.mlpp.dto.out.pos;

public class PosOrderStaQryResDTO {
    private String mertNo;//商户号
    private String orderId;//商户订单号(渠道端生成的订单号 缴费平台自己的流水)
    private double tranAmt;//交易金额 单位为元，保留两位小数
    private String busiStat;//业务状态
    private String transDate;//交易日期
    private String clrDate;//清算日期
    private String payOrderId;//支付订单号


    /**
     * 以下字段暂未使用
     */
    private String userId;//用户编号
    private String transTime;//交易时间
    private String txnNum;//交易类型
    private String mchntName;//商户名称
    private String payAcctNo;//支付账号
    private String orderCcy;//交易币种 156-人民币
    private double realPayAmt;//实际支付金额
    private double refundAmt;//已退款金额 订单状态为已退款返回该字段
    private double discountAmt;//订单优惠金额 单位为元，保留两位小数
    private String orderExpiryTime;//订单有效期
    //00-新建订单 01-订单已关闭 02-订单已过期03-订单已完成
    private String orderStatus;//订单状态 不使用这个判断
    //00-处理成功 01-业务处理中 02-处理失败 30-已全额退货 31-已部分退货
    private String orderDesc;//订单描述
    //混合支付时，支付方式按|分隔，如00|07
    //00-本行卡支付 01-他行卡支付 02-微信支付 03-支付宝支付 04-银联云闪付 05-分期支付 06-积分支付 07-优惠券支付 08-红包支付 09-零钱支付 *-其它支付方式
    private String payType;//支付类型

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

    public double getTranAmt() {
        return tranAmt;
    }

    public void setTranAmt(double tranAmt) {
        this.tranAmt = tranAmt;
    }

    public String getBusiStat() {
        return busiStat;
    }

    public void setBusiStat(String busiStat) {
        this.busiStat = busiStat;
    }

    public String getTransDate() {
        return transDate;
    }

    public void setTransDate(String transDate) {
        this.transDate = transDate;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getTransTime() {
        return transTime;
    }

    public void setTransTime(String transTime) {
        this.transTime = transTime;
    }

    public String getTxnNum() {
        return txnNum;
    }

    public void setTxnNum(String txnNum) {
        this.txnNum = txnNum;
    }

    public String getPayOrderId() {
        return payOrderId;
    }

    public void setPayOrderId(String payOrderId) {
        this.payOrderId = payOrderId;
    }

    public String getMchntName() {
        return mchntName;
    }

    public void setMchntName(String mchntName) {
        this.mchntName = mchntName;
    }

    public String getPayAcctNo() {
        return payAcctNo;
    }

    public void setPayAcctNo(String payAcctNo) {
        this.payAcctNo = payAcctNo;
    }

    public String getOrderCcy() {
        return orderCcy;
    }

    public void setOrderCcy(String orderCcy) {
        this.orderCcy = orderCcy;
    }

    public double getRealPayAmt() {
        return realPayAmt;
    }

    public void setRealPayAmt(double realPayAmt) {
        this.realPayAmt = realPayAmt;
    }

    public double getRefundAmt() {
        return refundAmt;
    }

    public void setRefundAmt(double refundAmt) {
        this.refundAmt = refundAmt;
    }

    public double getDiscountAmt() {
        return discountAmt;
    }

    public void setDiscountAmt(double discountAmt) {
        this.discountAmt = discountAmt;
    }

    public String getOrderExpiryTime() {
        return orderExpiryTime;
    }

    public void setOrderExpiryTime(String orderExpiryTime) {
        this.orderExpiryTime = orderExpiryTime;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getOrderDesc() {
        return orderDesc;
    }

    public void setOrderDesc(String orderDesc) {
        this.orderDesc = orderDesc;
    }

    public String getPayType() {
        return payType;
    }

    public void setPayType(String payType) {
        this.payType = payType;
    }

    public String getClrDate() {
        return clrDate;
    }

    public void setClrDate(String clrDate) {
        this.clrDate = clrDate;
    }
}
