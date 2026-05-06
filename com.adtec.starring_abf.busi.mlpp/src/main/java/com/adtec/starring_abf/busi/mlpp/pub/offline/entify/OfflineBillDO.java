package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : OfflineBillDO
 * 功能说明: 脱机缴费账单表
 */
public class OfflineBillDO {

  private static final String TABLE_NAME = "T_MLPP_OFFLINE_BILL";

  private String busiNo;//业务编号
  private String busiName;//业务名称
  private String platDate;//平台日期
  private String payBillNo;//缴费账单编号
  private String msgClob;//账单明细
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注






 /*
  *初始化
  */
  public OfflineBillDO(){

    busiNo = "" ;
    busiName = "" ;
    platDate = "" ;
    payBillNo = "" ;
    msgClob = "" ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public OfflineBillDO(int idx) {
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    platDate= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].PLAT_DATE"); 
    payBillNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].PAY_BILL_NO"); 
    msgClob= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MSG_CLOB"); 
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK"); 
  }



 /*
  *从map构造实例
  */
  public OfflineBillDO(Map<String, Object> map) {
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      platDate= (String) map.get("PLAT_DATE"); 
      payBillNo= (String) map.get("PAY_BILL_NO"); 
      msgClob= (String) map.get("MSG_CLOB"); 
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
    ElemUtil.put(TABLE_NAME+"["+idx+"].PLAT_DATE",    CommUtil.trim(platDate));
    ElemUtil.put(TABLE_NAME+"["+idx+"].PAY_BILL_NO",    CommUtil.trim(payBillNo));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MSG_CLOB",    CommUtil.trim(msgClob));
    ElemUtil.put(TABLE_NAME+"["+idx+"].SHORT_RMRK",    CommUtil.trim(shortRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].MID_RMRK",    CommUtil.trim(midRmrk));
    ElemUtil.put(TABLE_NAME+"["+idx+"].LONG_RMRK",    CommUtil.trim(longRmrk));
  }






 /*
  *toString
  */
  @Override
  public String toString() {
    return "OfflineBillDO [busiNo=" + busiNo + ",busiName=" + busiName + ",platDate=" + platDate + ",payBillNo=" + payBillNo + ",msgClob=" + msgClob + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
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
  public String getPlatDate() {
    return platDate;
  }
  public void setPlatDate(String platDate) {
    this.platDate=platDate;
  }
  public String getPayBillNo() {
    return payBillNo;
  }
  public void setPayBillNo(String payBillNo) {
    this.payBillNo=payBillNo;
  }
  public String getMsgClob() {
    return msgClob;
  }
  public void setMsgClob(String msgClob) {
    this.msgClob=msgClob;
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

