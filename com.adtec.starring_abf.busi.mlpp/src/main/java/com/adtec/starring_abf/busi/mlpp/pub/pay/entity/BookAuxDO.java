package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : BookAuxDO
 * 功能说明: 登记簿流水辅表
 */
public class BookAuxDO {

  private static final String TABLE_NAME = "T_MLPP_BOOK_AUX";

  private String platDate;//平台日期
  private String platSeq;//平台流水
  private String dataClob;//数据CLOB
  private String lastUptTime;//最后更新时间
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注
  private String dac;//DAC






 /*
  *初始化
  */
  public BookAuxDO(){

    platDate = "" ;
    platSeq = "" ;
    dataClob = "" ;
    lastUptTime = "" ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
    dac = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public BookAuxDO(int idx) {
    platDate= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].PLAT_DATE"); 
    platSeq= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].PLAT_SEQ"); 
    dataClob= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].DATA_CLOB"); 
    lastUptTime= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LAST_UPT_TIME"); 
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK"); 
    dac= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].DAC"); 
  }



 /*
  *从map构造实例
  */
  public BookAuxDO(Map<String, Object> map) {
      platDate= (String) map.get("PLAT_DATE"); 
      platSeq= (String) map.get("PLAT_SEQ"); 
      dataClob= (String) map.get("DATA_CLOB"); 
      lastUptTime= (String) map.get("LAST_UPT_TIME"); 
      shortRmrk= (String) map.get("SHORT_RMRK"); 
      midRmrk= (String) map.get("MID_RMRK"); 
      longRmrk= (String) map.get("LONG_RMRK"); 
      dac= (String) map.get("DAC"); 
  }



 /*
  *从实例导出到数据对象
  */
  public void toDataPool(int idx) {
    ElemUtil.put(TABLE_NAME+"["+idx+"].PLAT_DATE",    CommUtil.trim(platDate));
    ElemUtil.put(TABLE_NAME+"["+idx+"].PLAT_SEQ",    CommUtil.trim(platSeq));
    ElemUtil.put(TABLE_NAME+"["+idx+"].DATA_CLOB",    CommUtil.trim(dataClob));
    ElemUtil.put(TABLE_NAME+"["+idx+"].LAST_UPT_TIME",    DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
    ElemUtil.put(TABLE_NAME+"["+idx+"].SHORT_RMRK",    CommUtil.trim(shortRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MID_RMRK",    CommUtil.trim(midRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].LONG_RMRK",    CommUtil.trim(longRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].DAC",    CommUtil.trim(dac));
  }






 /*
  *toString
  */
  @Override
  public String toString() {
    return "BookAuxDO [platDate=" + platDate + ",platSeq=" + platSeq + ",dataClob=" + dataClob + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
  }



  public String getPlatDate() {
    return platDate;
  }
  public void setPlatDate(String platDate) {
    this.platDate=platDate;
  }
  public String getPlatSeq() {
    return platSeq;
  }
  public void setPlatSeq(String platSeq) {
    this.platSeq=platSeq;
  }
  public String getDataClob() {
    return dataClob;
  }
  public void setDataClob(String dataClob) {
    this.dataClob=dataClob;
  }
  public String getLastUptTime() {
    return lastUptTime;
  }
  public void setLastUptTime(String lastUptTime) {
    this.lastUptTime=lastUptTime;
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
  public String getDac() {
    return dac;
  }
  public void setDac(String dac) {
    this.dac=dac;
  }
}

