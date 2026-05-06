package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : LimitParaDO
 * 功能说明: 限额参数表
 */
public class LimitParaDO {

  private static final String TABLE_NAME = "T_MLPP_LIMIT_PARA";

  private String busiNo;//业务编号
  private String busiName;//业务名称
  private double limAmt;//限额金额
  private double dayAmt;//日金额
  private double monthAmt;//月金额
  private double yearAmt;//年金额
  private long dayNum;//天数数量
  private long monthNum;//月份数量
  private long yearNum;//年数量
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注






 /*
  *初始化
  */
  public LimitParaDO(){

    busiNo = "" ;
    busiName = "" ;
    limAmt = 0.00 ;
    dayAmt = 0.00 ;
    monthAmt = 0.00 ;
    yearAmt = 0.00 ;
    dayNum = 0 ;
    monthNum = 0 ;
    yearNum = 0 ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public LimitParaDO(int idx) {
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].LIM_AMT")) {
      limAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].LIM_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_AMT")) {
      dayAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_AMT")) {
      monthAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].YEAR_AMT")) {
      yearAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].YEAR_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_NUM")) {
      dayNum= (long) ElemUtil.get(TABLE_NAME+"["+idx+"].DAY_NUM"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_NUM")) {
      monthNum= (long) ElemUtil.get(TABLE_NAME+"["+idx+"].MONTH_NUM"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].YEAR_NUM")) {
      yearNum= (long) ElemUtil.get(TABLE_NAME+"["+idx+"].YEAR_NUM"); 
    }
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK"); 

  }



 /*
  *从map构造实例
  */
  public LimitParaDO(Map<String, Object> map) {
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      if (map.get("LIM_AMT") != null) {
        limAmt= Double.parseDouble(map.get("LIM_AMT").toString()); 
      }
      if (map.get("DAY_AMT") != null) {
        dayAmt= Double.parseDouble(map.get("DAY_AMT").toString()); 
      }
      if (map.get("MONTH_AMT") != null) {
        monthAmt= Double.parseDouble(map.get("MONTH_AMT").toString()); 
      }
      if (map.get("YEAR_AMT") != null) {
        yearAmt= Double.parseDouble(map.get("YEAR_AMT").toString()); 
      }
      if (map.get("DAY_NUM") != null) {
        dayNum= Long.parseLong(map.get("DAY_NUM").toString()); 
      }
      if (map.get("MONTH_NUM") != null) {
        monthNum= Long.parseLong(map.get("MONTH_NUM").toString()); 
      }
      if (map.get("YEAR_NUM") != null) {
        yearNum= Long.parseLong(map.get("YEAR_NUM").toString()); 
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
    ElemUtil.put(TABLE_NAME+"["+idx+"].LIM_AMT", limAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].DAY_AMT", dayAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].MONTH_AMT", monthAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].YEAR_AMT", yearAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].DAY_NUM", dayNum);
    ElemUtil.put(TABLE_NAME+"["+idx+"].MONTH_NUM", monthNum);
    ElemUtil.put(TABLE_NAME+"["+idx+"].YEAR_NUM", yearNum);
    ElemUtil.put(TABLE_NAME+"["+idx+"].SHORT_RMRK",    CommUtil.trim(shortRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MID_RMRK",    CommUtil.trim(midRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].LONG_RMRK",    CommUtil.trim(longRmrk));
  }






 /*
  *toString
  */
  @Override
  public String toString() {
    return "LimitParaDO [busiNo=" + busiNo + ",busiName=" + busiName + ",limAmt=" + limAmt + ",dayAmt=" + dayAmt + ",monthAmt=" + monthAmt + ",yearAmt=" + yearAmt + ",dayNum=" + dayNum + ",monthNum=" + monthNum + ",yearNum=" + yearNum + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk +"]";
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
  public double getLimAmt() {
    return limAmt;
  }
  public void setLimAmt(double limAmt) {
    this.limAmt=limAmt;
  }
  public double getDayAmt() {
    return dayAmt;
  }
  public void setDayAmt(double dayAmt) {
    this.dayAmt=dayAmt;
  }
  public double getMonthAmt() {
    return monthAmt;
  }
  public void setMonthAmt(double monthAmt) {
    this.monthAmt=monthAmt;
  }
  public double getYearAmt() {
    return yearAmt;
  }
  public void setYearAmt(double yearAmt) {
    this.yearAmt=yearAmt;
  }
  public long getDayNum() {
    return dayNum;
  }
  public void setDayNum(long dayNum) {
    this.dayNum=dayNum;
  }
  public long getMonthNum() {
    return monthNum;
  }
  public void setMonthNum(long monthNum) {
    this.monthNum=monthNum;
  }
  public long getYearNum() {
    return yearNum;
  }
  public void setYearNum(long yearNum) {
    this.yearNum=yearNum;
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

