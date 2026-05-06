package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : LimitMonthDO
 * 功能说明: 日限额表
 */
public class LimitMonthDO {

  private static final String TABLE_NAME = "T_MLPP_LIMIT_MONTH";

  private String busiNo;//业务编号
  private String busiName;//业务名称
  private String acct;//账号
  private String month;//月
  private double monthAmt;//月金额
  private long monthNum;//月份数量
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注






 /*
  *初始化
  */
  public LimitMonthDO(){

    busiNo = "" ;
    busiName = "" ;
    acct = "" ;
    month = "" ;
    monthAmt = 0.00 ;
    monthNum = 0 ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public LimitMonthDO(int idx) {
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    acct= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ACCT"); 
    month= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MONTH"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_AMT")) {
      monthAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_NUM")) {
      monthNum= (long) ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_NUM"); 
    }
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK");
  }



 /*
  *从map构造实例
  */
  public LimitMonthDO(Map<String, Object> map) {
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      acct= (String) map.get("ACCT"); 
      month= (String) map.get("MONTH"); 
      if (map.get("MONTH_AMT") != null) {
        monthAmt= Double.parseDouble(map.get("MONTH_AMT").toString()); 
      }
      if (map.get("MONTH_NUM") != null) {
        monthNum= Long.parseLong(map.get("MONTH_NUM").toString()); 
      }
      shortRmrk= (String) map.get("SHORT_RMRK"); 
      midRmrk= (String) map.get("MID_RMRK"); 
      longRmrk= (String) map.get("LONG_RMRK"); 

  }



 /*
  *从实例导出到数据对象
  */
  public void toDataPool(int idx) {
    ElemUtil.put(TABLE_NAME+"["+idx+"].BUSI_NO",    CommUtil.trim(busiNo));
    ElemUtil.put(TABLE_NAME+"["+idx+"].BUSI_NAME",    CommUtil.trim(busiName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].ACCT",    CommUtil.trim(acct));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MONTH",    CommUtil.trim(month));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MONTH_AMT", monthAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].MONTH_NUM", monthNum);
    ElemUtil.put(TABLE_NAME+"["+idx+"].SHORT_RMRK",    CommUtil.trim(shortRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MID_RMRK",    CommUtil.trim(midRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].LONG_RMRK",    CommUtil.trim(longRmrk));
  }






 /*
  *toString
  */
  @Override
  public String toString() {
    return "LimitMonthDO [busiNo=" + busiNo + ",busiName=" + busiName + ",acct=" + acct + ",month=" + month + ",monthAmt=" + monthAmt + ",monthNum=" + monthNum + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
  }



  public String getBusiNo() {
    return busiNo;
  }
  public void setBusiNo(String busiNo) {
    this.busiNo=busiNo;
  }
  public String getBusiName() {
    return busiName;
  }
  public void setBusiName(String busiName) {
    this.busiName=busiName;
  }
  public String getAcct() {
    return acct;
  }
  public void setAcct(String acct) {
    this.acct=acct;
  }
  public String getMonth() {
    return month;
  }
  public void setMonth(String month) {
    this.month=month;
  }
  public double getMonthAmt() {
    return monthAmt;
  }
  public void setMonthAmt(double monthAmt) {
    this.monthAmt=monthAmt;
  }
  public long getMonthNum() {
    return monthNum;
  }
  public void setMonthNum(long monthNum) {
    this.monthNum=monthNum;
  }
  public String getShortRmrk() {
    return shortRmrk;
  }
  public void setShortRmrk(String shortRmrk) {
    this.shortRmrk=shortRmrk;
  }
  public String getMidRmrk() {
    return midRmrk;
  }
  public void setMidRmrk(String midRmrk) {
    this.midRmrk=midRmrk;
  }
  public String getLongRmrk() {
    return longRmrk;
  }
  public void setLongRmrk(String longRmrk) {
    this.longRmrk=longRmrk;
  }

}

