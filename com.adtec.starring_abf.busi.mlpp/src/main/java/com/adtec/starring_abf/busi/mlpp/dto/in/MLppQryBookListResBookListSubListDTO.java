package com.adtec.starring_abf.busi.mlpp.dto.in;

public class MLppQryBookListResBookListSubListDTO {
    private Long subSer;
    private String projName;
    private String oweMonth;
    private double totAmt;
    private double dctAmt;

    public Long getSubSer() {
        return subSer;
    }

    public void setSubSer(Long subSer) {
        this.subSer = subSer;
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

    public double getTotAmt() {
        return totAmt;
    }

    public void setTotAmt(double totAmt) {
        this.totAmt = totAmt;
    }

    public double getDctAmt() {
        return dctAmt;
    }

    public void setDctAmt(double dctAmt) {
        this.dctAmt = dctAmt;
    }
}
