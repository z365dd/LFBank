package com.adtec.starring_abf.busi.mlpp.pub.proj.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : ProjInspRecDO
 * 功能说明: 项目巡检表
 */
public class ProjInspRecDO {

    private static final String TABLE_NAME = "T_MLPP_PROJ_INSP_REC";

    private String projTp;//项目类型
    private String custName;//客户名称
    private String brch;//机构
    private String inspDate;//巡检日期
    private String inspUserName;//巡检人员
    private String shortRmrk;//短备注
    private String midRmrk;//中备注
    private String longRmrk;//长备注


    /*
     *初始化
     */
    public ProjInspRecDO() {

        projTp = "";
        custName = "";
        brch = "";
        inspDate = "";
        inspUserName = "";
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
    }


    /*
     *从数据对象构造实例
     */
    public ProjInspRecDO(int idx) {
        projTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_TP");
        custName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NAME");
        brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
        inspDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_DATE");
        inspUserName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_USER_NAME");
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
    }


    /*
     *从map构造实例
     */
    public ProjInspRecDO(Map<String, Object> map) {
        projTp = (String) map.get("PROJ_TP");
        custName = (String) map.get("CUST_NAME");
        brch = (String) map.get("BRCH");
        inspDate = (String) map.get("INSP_DATE");
        inspUserName = (String) map.get("INSP_USER_NAME");
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");
    }


    /*
     *从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_TP", CommUtil.trim(projTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NAME", CommUtil.trim(custName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_DATE", CommUtil.trim(inspDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_USER_NAME", CommUtil.trim(inspUserName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
    }


    /*
     *toString
     */
    @Override
    public String toString() {
        return "ProjInspRecDO [projTp=" + projTp + ",custName=" + custName + ",brch=" + brch + ",inspDate=" + inspDate + ",inspUserName=" + inspUserName + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + "]";
    }


    public String getProjTp() {
        return projTp;
    }

    public void setProjTp(String projTp) {
        this.projTp = projTp;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustName(String custName) {
        this.custName = custName;
    }

    public String getBrch() {
        return brch;
    }

    public void setBrch(String brch) {
        this.brch = brch;
    }

    public String getInspDate() {
        return inspDate;
    }

    public void setInspDate(String inspDate) {
        this.inspDate = inspDate;
    }

    public String getInspUserName() {
        return inspUserName;
    }

    public void setInspUserName(String inspUserName) {
        this.inspUserName = inspUserName;
    }

    public String getShortRmrk() {
        return shortRmrk;
    }

    public void setShortRmrk(String shortRmrk) {
        this.shortRmrk = shortRmrk;
    }

    public String getMidRmrk() {
        return midRmrk;
    }

    public void setMidRmrk(String midRmrk) {
        this.midRmrk = midRmrk;
    }

    public String getLongRmrk() {
        return longRmrk;
    }

    public void setLongRmrk(String longRmrk) {
        this.longRmrk = longRmrk;
    }
}

