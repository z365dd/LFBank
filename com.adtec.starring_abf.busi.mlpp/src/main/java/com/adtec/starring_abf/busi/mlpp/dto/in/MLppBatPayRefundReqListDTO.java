package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppBatPayRefundReqListDTO {
    private String busiNo;//业务编号
    private String projName;//项目名称
    private String oweMonth;//欠费月份
    private String payNo;//缴费号
    private String platDate;//平台日期
    private String platSeq;//平台流水
    private double rfndAmt;//退款金额



    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getProjName() {
        return projName;
    }

    public void setProjName(String projName) {
        this.projName = projName;
    }

    public String getOweMonth() {
        return oweMonth;
    }

    public void setOweMonth(String oweMonth) {
        this.oweMonth = oweMonth;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public String getPlatDate() {
        return platDate;
    }

    public void setPlatDate(String platDate) {
        this.platDate = platDate;
    }

    public String getPlatSeq() {
        return platSeq;
    }

    public void setPlatSeq(String platSeq) {
        this.platSeq = platSeq;
    }

    public double getRfndAmt() {
        return rfndAmt;
    }

    public void setRfndAmt(double rfndAmt) {
        this.rfndAmt = rfndAmt;
    }


}
