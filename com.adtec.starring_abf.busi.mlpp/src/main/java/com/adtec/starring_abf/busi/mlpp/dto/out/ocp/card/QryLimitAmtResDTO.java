package com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card;

import java.math.BigDecimal;

public class QryLimitAmtResDTO {
    private BigDecimal singleLimitAmt;//单笔限额
    private BigDecimal dayLimitAmt;//日累计限额
    private BigDecimal remainingAmt;//当日剩余限额
    public BigDecimal getSingleLimitAmt() {
        return singleLimitAmt;
    }

    public void setSingleLimitAmt(BigDecimal singleLimitAmt) {
        this.singleLimitAmt = singleLimitAmt;
    }

    public BigDecimal getDayLimitAmt() {
        return dayLimitAmt;
    }

    public void setDayLimitAmt(BigDecimal dayLimitAmt) {
        this.dayLimitAmt = dayLimitAmt;
    }

    public BigDecimal getRemainingAmt() {
        return remainingAmt;
    }

    public void setRemainingAmt(BigDecimal remainingAmt) {
        this.remainingAmt = remainingAmt;
    }

    @Override
    public String toString() {
        return "QryLimitAmtResDTO{" +
                "singleLimitAmt=" + singleLimitAmt +
                ", dayLimitAmt=" + dayLimitAmt +
                ", remainingAmt=" + remainingAmt +
                '}';
    }
}
