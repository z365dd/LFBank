package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : LimitYearDO
 * 功能说明: 年限额表
 */
public class LimitYearDO {

  private static final String TABLE_NAME = "T_MLPP_LIMIT_YEAR";

  private String busiNo;//业务编号
  private String busiName;//业务名称
  private String acct;//账号
  private String year;//年
  private double yearAmt;//年金额
  private long yearNum;//年数量
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注






 /*
  *初始化
  */
  public LimitYearDO(){

    busiNo = "" ;
    busiName = "" ;
    acct = "" ;
    year = "" ;
    yearAmt = 0.00 ;
    yearNum = 0 ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public LimitYearDO(int idx) {
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    acct= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ACCT"); 
    year= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].YEAR"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].YEAR_AMT")) {
      yearAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].YEAR_AMT"); 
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
  public LimitYearDO(Map<String, Object> map) {
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      acct= (String) map.get("ACCT"); 
      year= (String) map.get("YEAR"); 
      if (map.get("YEAR_AMT") != null) {
        yearAmt= Double.parseDouble(map.get("YEAR_AMT").toString()); 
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
    ElemUtil.put(TABLE_NAME+"["+idx+"].ACCT",    CommUtil.trim(acct));
    ElemUtil.put(TABLE_NAME+"["+idx+"].YEAR",    CommUtil.trim(year));
    ElemUtil.put(TABLE_NAME+"["+idx+"].YEAR_AMT", yearAmt);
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
    return "LimitYearDO [busiNo=" + busiNo + ",busiName=" + busiName + ",acct=" + acct + ",year=" + year + ",yearAmt=" + yearAmt + ",yearNum=" + yearNum + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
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
  public String getYear() {
    return year;
  }
  public void setYear(String year) {
    this.year=year;
  }
  public double getYearAmt() {
    return yearAmt;
  }
  public void setYearAmt(double yearAmt) {
    this.yearAmt=yearAmt;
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

