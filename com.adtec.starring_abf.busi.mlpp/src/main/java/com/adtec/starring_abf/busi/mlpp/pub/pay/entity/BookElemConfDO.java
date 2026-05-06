package com.adtec.starring_abf.busi.mlpp.pub.pay.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : BookElemConfDO
 * 功能说明: 登记簿业务要素提取配置表
 */
public class BookElemConfDO {

  private static final String TABLE_NAME = "T_MLPP_BOOK_ELEM_CONF";

  private String busiNo;//业务编号
  private String busiName;//业务名称
  private String tranCode;//交易代码
  private String elemKey;//元素键
  private String elemName;//元素名称
  private String recvSndFlg;//来往标志
  private String flg;//标志
  private String lastUptTime;//最后更新时间
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注
  private String dac;//DAC






 /*
  *初始化
  */
  public BookElemConfDO(){

    busiNo = "" ;
    busiName = "" ;
    tranCode = "" ;
    elemKey = "" ;
    elemName = "" ;
    recvSndFlg = "" ;
    flg = "" ;
    lastUptTime = "" ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
    dac = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public BookElemConfDO(int idx) {
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    tranCode= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].TRAN_CODE"); 
    elemKey= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ELEM_KEY"); 
    elemName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ELEM_NAME"); 
    recvSndFlg= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].RECV_SND_FLG"); 
    flg= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].FLG"); 
    lastUptTime= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LAST_UPT_TIME"); 
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK"); 
    dac= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].DAC"); 
  }



 /*
  *从map构造实例
  */
  public BookElemConfDO(Map<String, Object> map) {
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      tranCode= (String) map.get("TRAN_CODE"); 
      elemKey= (String) map.get("ELEM_KEY"); 
      elemName= (String) map.get("ELEM_NAME"); 
      recvSndFlg= (String) map.get("RECV_SND_FLG"); 
      flg= (String) map.get("FLG"); 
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
    ElemUtil.put(TABLE_NAME+"["+idx+"].BUSI_NO",    CommUtil.trim(busiNo));
    ElemUtil.put(TABLE_NAME+"["+idx+"].BUSI_NAME",    CommUtil.trim(busiName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].TRAN_CODE",    CommUtil.trim(tranCode));
    ElemUtil.put(TABLE_NAME+"["+idx+"].ELEM_KEY",    CommUtil.trim(elemKey));
    ElemUtil.put(TABLE_NAME+"["+idx+"].ELEM_NAME",    CommUtil.trim(elemName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].RECV_SND_FLG",    CommUtil.trim(recvSndFlg));
    ElemUtil.put(TABLE_NAME+"["+idx+"].FLG",    CommUtil.trim(flg));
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
    return "BookElemConfDO [busiNo=" + busiNo + ",busiName=" + busiName + ",tranCode=" + tranCode + ",elemKey=" + elemKey + ",elemName=" + elemName + ",recvSndFlg=" + recvSndFlg + ",flg=" + flg + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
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
  public String getTranCode() {
    return tranCode;
  }
  public void setTranCode(String tranCode) {
    this.tranCode=tranCode;
  }
  public String getElemKey() {
    return elemKey;
  }
  public void setElemKey(String elemKey) {
    this.elemKey=elemKey;
  }
  public String getElemName() {
    return elemName;
  }
  public void setElemName(String elemName) {
    this.elemName=elemName;
  }
  public String getRecvSndFlg() {
    return recvSndFlg;
  }
  public void setRecvSndFlg(String recvSndFlg) {
    this.recvSndFlg=recvSndFlg;
  }
  public String getFlg() {
    return flg;
  }
  public void setFlg(String flg) {
    this.flg=flg;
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

