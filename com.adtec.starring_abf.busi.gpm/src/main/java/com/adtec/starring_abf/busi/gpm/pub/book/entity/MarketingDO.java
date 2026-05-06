package com.adtec.starring_abf.busi.gpm.pub.book.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import java.util.Map;
/* 
 * 系统名称: 金融交易云
 * 类名称  : MarketingDO
 * 功能说明: 营销活动信息表
 */
public class MarketingDO {

  private static final String TABLE_NAME = "T_GPM_MARKETING";

  private String id;//ID
  private String ruleNo;//规则编号
  private String ruleName;//规则名称
  private String ruleTp;//规则类型
  private String ruleTpName;//规则类型名称
  private String busiNo;//业务编号
  private String busiName;//业务名称
  private String chnlNo;//渠道号
  private String strTime;//开始时间
  private String endTime;//结束时间
  private String acct;//账号
  private String acctName;//账户名称
  private double dctTotAmt;//优惠总金额
  private String spclFeeTp;//特殊费用类型
  private double payAmt;//缴费金额
  private double dctAmt;//优惠金额
  private double dctRt;//折扣率
  private String stat;//状态
  private double endAmt;//结束金额
  private String lastUptTime;//最后更新时间
  private String shortRmrk;//短备注
  private String midRmrk;//中备注
  private String longRmrk;//长备注
  private String dac;//DAC






 /*
  *初始化
  */
  public MarketingDO(){

    id = "" ;
    ruleNo = "" ;
    ruleName = "" ;
    ruleTp = "" ;
    ruleTpName = "" ;
    busiNo = "" ;
    busiName = "" ;
    chnlNo = "" ;
    strTime = "" ;
    endTime = "" ;
    acct = "" ;
    acctName = "" ;
    dctTotAmt = 0.00 ;
    spclFeeTp = "" ;
    payAmt = 0.00 ;
    dctAmt = 0.00 ;
    dctRt = 0.00 ;
    stat = "" ;
    endAmt = 0.00 ;
    lastUptTime = "" ;
    shortRmrk = "" ;
    midRmrk = "" ;
    longRmrk = "" ;
    dac = "" ;
  }



 /*
  *从数据对象构造实例
  */
  public MarketingDO(int idx) {
    id= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ID"); 
    ruleNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].RULE_NO"); 
    ruleName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].RULE_NAME"); 
    ruleTp= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].RULE_TP"); 
    ruleTpName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].RULE_TP_NAME"); 
    busiNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NO"); 
    busiName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].BUSI_NAME"); 
    chnlNo= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].CHNL_NO"); 
    strTime= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].STR_TIME"); 
    endTime= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].END_TIME"); 
    acct= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ACCT"); 
    acctName= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].ACCT_NAME"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DCT_TOT_AMT")) {
      dctTotAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].DCT_TOT_AMT"); 
    }
    spclFeeTp= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SPCL_FEE_TP"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].PAY_AMT")) {
      payAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].PAY_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DCT_AMT")) {
      dctAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].DCT_AMT"); 
    }
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].DCT_RT")) {
      dctRt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].DCT_RT"); 
    }
    stat= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].STAT"); 
    if (null != ElemUtil.get(TABLE_NAME+"["+idx+"].END_AMT")) {
      endAmt= (double) ElemUtil.get(TABLE_NAME+"["+idx+"].END_AMT"); 
    }
    lastUptTime= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LAST_UPT_TIME"); 
    shortRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].SHORT_RMRK"); 
    midRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].MID_RMRK"); 
    longRmrk= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].LONG_RMRK"); 
    dac= (String) ElemUtil.trimElem(TABLE_NAME+"["+idx+"].DAC"); 
  }



 /*
  *从map构造实例
  */
  public MarketingDO(Map<String, Object> map) {
      id= (String) map.get("ID"); 
      ruleNo= (String) map.get("RULE_NO"); 
      ruleName= (String) map.get("RULE_NAME"); 
      ruleTp= (String) map.get("RULE_TP"); 
      ruleTpName= (String) map.get("RULE_TP_NAME"); 
      busiNo= (String) map.get("BUSI_NO"); 
      busiName= (String) map.get("BUSI_NAME"); 
      chnlNo= (String) map.get("CHNL_NO"); 
      strTime= (String) map.get("STR_TIME"); 
      endTime= (String) map.get("END_TIME"); 
      acct= (String) map.get("ACCT"); 
      acctName= (String) map.get("ACCT_NAME"); 
      if (map.get("DCT_TOT_AMT") != null) {
        dctTotAmt= Double.parseDouble(map.get("DCT_TOT_AMT").toString()); 
      }
      spclFeeTp= (String) map.get("SPCL_FEE_TP"); 
      if (map.get("PAY_AMT") != null) {
        payAmt= Double.parseDouble(map.get("PAY_AMT").toString()); 
      }
      if (map.get("DCT_AMT") != null) {
        dctAmt= Double.parseDouble(map.get("DCT_AMT").toString()); 
      }
      if (map.get("DCT_RT") != null) {
        dctRt= Double.parseDouble(map.get("DCT_RT").toString()); 
      }
      stat= (String) map.get("STAT"); 
      if (map.get("END_AMT") != null) {
        endAmt= Double.parseDouble(map.get("END_AMT").toString()); 
      }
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
    ElemUtil.put(TABLE_NAME+"["+idx+"].ID",    CommUtil.trim(id));
    ElemUtil.put(TABLE_NAME+"["+idx+"].RULE_NO",    CommUtil.trim(ruleNo));
    ElemUtil.put(TABLE_NAME+"["+idx+"].RULE_NAME",    CommUtil.trim(ruleName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].RULE_TP",    CommUtil.trim(ruleTp));
    ElemUtil.put(TABLE_NAME+"["+idx+"].RULE_TP_NAME",    CommUtil.trim(ruleTpName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].BUSI_NO",    CommUtil.trim(busiNo));
    ElemUtil.put(TABLE_NAME+"["+idx+"].BUSI_NAME",    CommUtil.trim(busiName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].CHNL_NO",    CommUtil.trim(chnlNo));
    ElemUtil.put(TABLE_NAME+"["+idx+"].STR_TIME",    CommUtil.trim(strTime));
    ElemUtil.put(TABLE_NAME+"["+idx+"].END_TIME",    CommUtil.trim(endTime));
    ElemUtil.put(TABLE_NAME+"["+idx+"].ACCT",    CommUtil.trim(acct));
    ElemUtil.put(TABLE_NAME+"["+idx+"].ACCT_NAME",    CommUtil.trim(acctName));
    ElemUtil.put(TABLE_NAME+"["+idx+"].DCT_TOT_AMT", dctTotAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].SPCL_FEE_TP",    CommUtil.trim(spclFeeTp));
    ElemUtil.put(TABLE_NAME+"["+idx+"].PAY_AMT", payAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].DCT_AMT", dctAmt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].DCT_RT", dctRt);
    ElemUtil.put(TABLE_NAME+"["+idx+"].STAT",    CommUtil.trim(stat));
    ElemUtil.put(TABLE_NAME+"["+idx+"].END_AMT", endAmt);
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
    return "MarketingDO [id=" + id + ",ruleNo=" + ruleNo + ",ruleName=" + ruleName + ",ruleTp=" + ruleTp + ",ruleTpName=" + ruleTpName + ",busiNo=" + busiNo + ",busiName=" + busiName + ",chnlNo=" + chnlNo + ",strTime=" + strTime + ",endTime=" + endTime + ",acct=" + acct + ",acctName=" + acctName + ",dctTotAmt=" + dctTotAmt + ",spclFeeTp=" + spclFeeTp + ",payAmt=" + payAmt + ",dctAmt=" + dctAmt + ",dctRt=" + dctRt + ",stat=" + stat + ",endAmt=" + endAmt + ",lastUptTime=" + lastUptTime + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
  }



  public String getId() {
    return id;
  }
  public void setId(String id) {
    this.id=id;
  }
  public String getRuleNo() {
    return ruleNo;
  }
  public void setRuleNo(String ruleNo) {
    this.ruleNo=ruleNo;
  }
  public String getRuleName() {
    return ruleName;
  }
  public void setRuleName(String ruleName) {
    this.ruleName=ruleName;
  }
  public String getRuleTp() {
    return ruleTp;
  }
  public void setRuleTp(String ruleTp) {
    this.ruleTp=ruleTp;
  }
  public String getRuleTpName() {
    return ruleTpName;
  }
  public void setRuleTpName(String ruleTpName) {
    this.ruleTpName=ruleTpName;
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
  public String getChnlNo() {
    return chnlNo;
  }
  public void setChnlNo(String chnlNo) {
    this.chnlNo=chnlNo;
  }
  public String getStrTime() {
    return strTime;
  }
  public void setStrTime(String strTime) {
    this.strTime=strTime;
  }
  public String getEndTime() {
    return endTime;
  }
  public void setEndTime(String endTime) {
    this.endTime=endTime;
  }
  public String getAcct() {
    return acct;
  }
  public void setAcct(String acct) {
    this.acct=acct;
  }
  public String getAcctName() {
    return acctName;
  }
  public void setAcctName(String acctName) {
    this.acctName=acctName;
  }
  public double getDctTotAmt() {
    return dctTotAmt;
  }
  public void setDctTotAmt(double dctTotAmt) {
    this.dctTotAmt=dctTotAmt;
  }
  public String getSpclFeeTp() {
    return spclFeeTp;
  }
  public void setSpclFeeTp(String spclFeeTp) {
    this.spclFeeTp=spclFeeTp;
  }
  public double getPayAmt() {
    return payAmt;
  }
  public void setPayAmt(double payAmt) {
    this.payAmt=payAmt;
  }
  public double getDctAmt() {
    return dctAmt;
  }
  public void setDctAmt(double dctAmt) {
    this.dctAmt=dctAmt;
  }
  public double getDctRt() {
    return dctRt;
  }
  public void setDctRt(double dctRt) {
    this.dctRt=dctRt;
  }
  public String getStat() {
    return stat;
  }
  public void setStat(String stat) {
    this.stat=stat;
  }
  public double getEndAmt() {
    return endAmt;
  }
  public void setEndAmt(double endAmt) {
    this.endAmt=endAmt;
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

