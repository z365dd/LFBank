package com.adtec.starring_abf.busi.mlpp.dto.in;
public class MLppChkQryResListDTO {

    private String busiNo;//业务编号
    private String busiName;//业务名称
    private String taskNo;//对账编号
    private String chkDate;//对账日期
    private long totNum;//总数量
    private double totAmt;//总金额
    private String chkStat;//对账状态
    private long errNum;//差错数量


    public String getBusiNo() {
        return busiNo;
    }
    public void setBusiNo(String busiNo){
        this.busiNo = busiNo;
    }
    public String getBusiName() {
        return busiName;
    }
    public void setBusiName(String busiName){
        this.busiName = busiName;
    }
    public String getTaskNo() {
        return taskNo;
    }
    public void setTaskNo(String taskNo) {
        this.taskNo = taskNo;
    }
    public String getChkDate() {
        return chkDate;
    }
    public void setChkDate(String chkDate){
        this.chkDate = chkDate;
    }
    public long getTotNum() {
        return totNum;
    }
    public void setTotNum(long totNum){
        this.totNum = totNum;
    }
    public double getTotAmt() {
        return totAmt;
    }
    public void setTotAmt(double totAmt){
        this.totAmt = totAmt;
    }
    public String getChkStat() {
        return chkStat;
    }
    public void setChkStat(String chkStat){
        this.chkStat = chkStat;
    }
    public long getErrNum() {
        return errNum;
    }
    public void setErrNum(long errNum){
        this.errNum = errNum;
    }


}

