package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : LimitDayDO
 * 功能说明: 日限额表
 */
public class LimitDayDO {

  private static final String TABLE_NAME = "T_MLPP_LIMIT_DAY";

  private String busiNo;//业务编号
  private String busiName;//业务名称
  private String acct;//账号
  private String date;//日期
  private double dayAmt;//日金额
  private long dayNum;//天数数量
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注






 /*
  *初始化
  */
  public LimitDayDO(){

    busiNo = "" ;
    busiName = "" ;
    acct = "" ;
    date = "" ;
    dayAmt = 0.00 ;
    dayNum = 0 ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public LimitDayDO(int idx) {
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    acct= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ACCT"); 
    date= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].DATE"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_AMT")) {
      dayAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_NUM")) {
      dayNum= (long) ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_NUM"); 
    }
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK"); 

  }



 /*
  *从map构造实例
  */
  public LimitDayDO(Map<String, Object> map) {
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      acct= (String) map.get("ACCT"); 
      date= (String) map.get("DATE"); 
      if (map.get("DAY_AMT") != null) {
        dayAmt= Double.parseDouble(map.get("DAY_AMT").toString()); 
      }
      if (map.get("DAY_NUM") != null) {
        dayNum= Long.parseLong(map.get("DAY_NUM").toString()); 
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
    ElemUtil.put(TABLE_NAME+"["+idx+"].DATE",    CommUtil.trim(date));
    ElemUtil.put(TABLE_NAME+"["+idx+"].DAY_AMT", dayAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].DAY_NUM", dayNum);
    ElemUtil.put(TABLE_NAME+"["+idx+"].SHORT_RMRK",    CommUtil.trim(shortRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MID_RMRK",    CommUtil.trim(midRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].LONG_RMRK",    CommUtil.trim(longRmrk));
  }






 /*
  *toString
  */
  @Override
  public String toString() {
    return "LimitDayDO [busiNo=" + busiNo + ",busiName=" + busiName + ",acct=" + acct + ",date=" + date + ",dayAmt=" + dayAmt + ",dayNum=" + dayNum + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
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
  public String getDate() {
    return date;
  }
  public void setDate(String date) {
    this.date=date;
  }
  public double getDayAmt() {
    return dayAmt;
  }
  public void setDayAmt(double dayAmt) {
    this.dayAmt=dayAmt;
  }
  public long getDayNum() {
    return dayNum;
  }
  public void setDayNum(long dayNum) {
    this.dayNum=dayNum;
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

