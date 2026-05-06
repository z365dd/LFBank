package com.adtec.starring_abf.busi.mlpp.pub.proj.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : MngProjDO
 * 功能说明: 管理项目表
 */
public class MngProjDO {

    private static final String TABLE_NAME = "T_MLPP_MNG_PROJ";

    //操作类型
    public static final String OPER_INST = "1";//操作类型-新增
    public static final String OPER_UPT = "2";//操作类型-修改
    public static final String OPER_DOWN = "3";//操作类型-删除


    //项目类型
    public static final String PROJ_TP_DS = "01";//代收
    public static final String PROJ_TP_DF = "02";//代付
    public static final String PROJ_TP_PAY = "03";//缴费


    //巡检频次
    public static final String INSP_CYC_QUARTER = "01";//季度
    public static final String INSP_CYC_HALF_YEAR = "02";//半年
    public static final String INSP_CYC_YAER = "03";//年

    //审批状态

    public static final String STAT_INIT = "00";//待提交审批
    public static final String STAT_LV1 = "10";//待分行初审
    public static final String STAT_LV2 = "20";//待总行审批
    public static final String STAT_SUCC = "30";//审批成功

    //巡检状态
    public static final String INSP_STAT_Y = "01";//已巡检
    public static final String INSP_STAT_N = "02";//未巡检

    //签约状态
    public static final String SIGN_STAT_INIT = "00";//初态
    public static final String SIGN_STAT_Y = "10";//已签约
    public static final String SIGN_STAT_N = "20";//已解约

    //协议有效期
    public static final String STAT_VALID_Y = "Y";//未过期
    public static final String STAT_VALID_N = "N";//已过期



    private String projTp;//项目类型
    private String custName;//客户名称
    private String brch;//机构
    private String brchName;//机构名称
    private String id;//ID
    private String acct;//账号
    private String custMngName;//客户经理名称
    private String signDate;//签约日期
    private String unsignDate;//协议到期日期
    private String mngFileName;//管理项目文件
    private String inspCyc;//巡检周期
    private String stat;//状态
    private String apprName;//申请人
    private String fstApprName;//分行审批人
    private String secdApprName;//总行审批人
    private String spclAcct;//专户账号
    private String spclAcctName;//专户名称
    private String agtBusiNo;//代理业务号
    private String inspDate;//巡检日期
    private String lstInspDate;//最晚巡检日期
    private String inspFileName;//巡检文件
    private String inspUserName;//巡检人员
    private String inspStat;//巡检状态
    private String signStat;//签约状态
    private String shortRmrk;//短备注
    private String midRmrk;//中备注
    private String longRmrk;//长备注
    private String localFilePath;//服务器存放地址
    private String batchId;//批次号


    /*
     *初始化
     */
    public MngProjDO() {

        projTp = "";
        custName = "";
        brch = "";
        brchName = "";
        id = "";
        acct = "";
        custMngName = "";
        signDate = "";
        unsignDate = "";
        mngFileName = "";
        inspCyc = "";
        stat = "";
        apprName = "";
        fstApprName = "";
        secdApprName = "";
        spclAcct = "";
        spclAcctName = "";
        agtBusiNo = "";
        inspDate = "";
        lstInspDate = "";
        inspFileName = "";
        inspUserName = "";
        inspStat = "";
        signStat = "";
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
        localFilePath = "";
        batchId = "";
    }


    /*
     *从数据对象构造实例
     */
    public MngProjDO(int idx) {
        projTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_TP");
        custName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NAME");
        brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
        brchName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH_NAME");
        id = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ID");
        acct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT");
        custMngName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_MNG_NAME");
        signDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_DATE");
        unsignDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].UNSIGN_DATE");
        mngFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MNG_FILE_NAME");
        inspCyc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_CYC");
        stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
        apprName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].APPR_NAME");
        fstApprName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FST_APPR_NAME");
        secdApprName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SECD_APPR_NAME");
        spclAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SPCL_ACCT");
        spclAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SPCL_ACCT_NAME");
        agtBusiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].AGT_BUSI_NO");
        inspDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_DATE");
        lstInspDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LST_INSP_DATE");
        inspFileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_FILE_NAME");
        inspUserName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_USER_NAME");
        inspStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].INSP_STAT");
        signStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_STAT");
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
        localFilePath = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_PATH");
        batchId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BATCH_ID");
    }


    /*
     *从map构造实例
     */
    public MngProjDO(Map<String, Object> map) {
        projTp = (String) map.get("PROJ_TP");
        custName = (String) map.get("CUST_NAME");
        brch = (String) map.get("BRCH");
        brchName = (String) map.get("BRCH_NAME");
        id = (String) map.get("ID");
        acct = (String) map.get("ACCT");
        custMngName = (String) map.get("CUST_MNG_NAME");
        signDate = (String) map.get("SIGN_DATE");
        unsignDate = (String) map.get("UNSIGN_DATE");
        mngFileName = (String) map.get("MNG_FILE_NAME");
        inspCyc = (String) map.get("INSP_CYC");
        stat = (String) map.get("STAT");
        apprName = (String) map.get("APPR_NAME");
        fstApprName = (String) map.get("FST_APPR_NAME");
        secdApprName = (String) map.get("SECD_APPR_NAME");
        spclAcct = (String) map.get("SPCL_ACCT");
        spclAcctName = (String) map.get("SPCL_ACCT_NAME");
        agtBusiNo = (String) map.get("AGT_BUSI_NO");
        inspDate = (String) map.get("INSP_DATE");
        lstInspDate = (String) map.get("LST_INSP_DATE");
        inspFileName = (String) map.get("INSP_FILE_NAME");
        inspUserName = (String) map.get("INSP_USER_NAME");
        inspStat = (String) map.get("INSP_STAT");
        signStat = (String) map.get("SIGN_STAT");
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");
        localFilePath = (String) map.get("FILE_PATH");
        batchId =(String) map.get("BATCH_ID");
    }


    /*
     *从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_TP", CommUtil.trim(projTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NAME", CommUtil.trim(custName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH_NAME", CommUtil.trim(brchName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ID", CommUtil.trim(id));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT", CommUtil.trim(acct));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_MNG_NAME", CommUtil.trim(custMngName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_DATE", CommUtil.trim(signDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].UNSIGN_DATE", CommUtil.trim(unsignDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MNG_FILE_NAME", CommUtil.trim(mngFileName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_CYC", CommUtil.trim(inspCyc));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].APPR_NAME", CommUtil.trim(apprName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].FST_APPR_NAME", CommUtil.trim(fstApprName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SECD_APPR_NAME", CommUtil.trim(secdApprName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SPCL_ACCT", CommUtil.trim(spclAcct));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SPCL_ACCT_NAME", CommUtil.trim(spclAcctName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].AGT_BUSI_NO", CommUtil.trim(agtBusiNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_DATE", CommUtil.trim(inspDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LST_INSP_DATE", CommUtil.trim(lstInspDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_FILE_NAME", CommUtil.trim(inspFileName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_USER_NAME", CommUtil.trim(inspUserName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].INSP_STAT", CommUtil.trim(inspStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_STAT", CommUtil.trim(signStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_PATH", CommUtil.trim(localFilePath));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BATCH_ID", CommUtil.trim(batchId));

    }


    /*
     *toString
     */

    @Override
    public String toString() {
        return "MngProjDO{" +
                "projTp='" + projTp + '\'' +
                ", custName='" + custName + '\'' +
                ", brch='" + brch + '\'' +
                ", brchName='" + brchName + '\'' +
                ", id='" + id + '\'' +
                ", acct='" + acct + '\'' +
                ", custMngName='" + custMngName + '\'' +
                ", signDate='" + signDate + '\'' +
                ", unsignDate='" + unsignDate + '\'' +
                ", mngFileName='" + mngFileName + '\'' +
                ", inspCyc='" + inspCyc + '\'' +
                ", stat='" + stat + '\'' +
                ", apprName='" + apprName + '\'' +
                ", fstApprName='" + fstApprName + '\'' +
                ", secdApprName='" + secdApprName + '\'' +
                ", spclAcct='" + spclAcct + '\'' +
                ", spclAcctName='" + spclAcctName + '\'' +
                ", agtBusiNo='" + agtBusiNo + '\'' +
                ", inspDate='" + inspDate + '\'' +
                ", lstInspDate='" + lstInspDate + '\'' +
                ", inspFileName='" + inspFileName + '\'' +
                ", inspUserName='" + inspUserName + '\'' +
                ", inspStat='" + inspStat + '\'' +
                ", signStat='" + signStat + '\'' +
                ", shortRmrk='" + shortRmrk + '\'' +
                ", midRmrk='" + midRmrk + '\'' +
                ", longRmrk='" + longRmrk + '\'' +
                ", localFilePath='" + localFilePath + '\'' +
                ", batchId='" + batchId + '\'' +
                '}';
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

    public String getBrchName() {
        return brchName;
    }

    public void setBrchName(String brchName) {
        this.brchName = brchName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAcct() {
        return acct;
    }

    public void setAcct(String acct) {
        this.acct = acct;
    }

    public String getCustMngName() {
        return custMngName;
    }

    public void setCustMngName(String custMngName) {
        this.custMngName = custMngName;
    }

    public String getSignDate() {
        return signDate;
    }

    public void setSignDate(String signDate) {
        this.signDate = signDate;
    }

    public String getUnsignDate() {
        return unsignDate;
    }

    public void setUnsignDate(String unsignDate) {
        this.unsignDate = unsignDate;
    }

    public String getMngFileName() {
        return mngFileName;
    }

    public void setMngFileName(String mngFileName) {
        this.mngFileName = mngFileName;
    }

    public String getInspCyc() {
        return inspCyc;
    }

    public void setInspCyc(String inspCyc) {
        this.inspCyc = inspCyc;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public String getApprName() {
        return apprName;
    }

    public void setApprName(String apprName) {
        this.apprName = apprName;
    }

    public String getFstApprName() {
        return fstApprName;
    }

    public void setFstApprName(String fstApprName) {
        this.fstApprName = fstApprName;
    }

    public String getSecdApprName() {
        return secdApprName;
    }

    public void setSecdApprName(String secdApprName) {
        this.secdApprName = secdApprName;
    }

    public String getSpclAcct() {
        return spclAcct;
    }

    public void setSpclAcct(String spclAcct) {
        this.spclAcct = spclAcct;
    }

    public String getSpclAcctName() {
        return spclAcctName;
    }

    public void setSpclAcctName(String spclAcctName) {
        this.spclAcctName = spclAcctName;
    }

    public String getAgtBusiNo() {
        return agtBusiNo;
    }

    public void setAgtBusiNo(String agtBusiNo) {
        this.agtBusiNo = agtBusiNo;
    }

    public String getInspDate() {
        return inspDate;
    }

    public void setInspDate(String inspDate) {
        this.inspDate = inspDate;
    }

    public String getLstInspDate() {
        return lstInspDate;
    }

    public void setLstInspDate(String lstInspDate) {
        this.lstInspDate = lstInspDate;
    }

    public String getInspFileName() {
        return inspFileName;
    }

    public void setInspFileName(String inspFileName) {
        this.inspFileName = inspFileName;
    }

    public String getInspUserName() {
        return inspUserName;
    }

    public void setInspUserName(String inspUserName) {
        this.inspUserName = inspUserName;
    }

    public String getInspStat() {
        return inspStat;
    }

    public void setInspStat(String inspStat) {
        this.inspStat = inspStat;
    }

    public String getSignStat() {
        return signStat;
    }

    public void setSignStat(String signStat) {
        this.signStat = signStat;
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

    public String getLocalFilePath() {
        return localFilePath;
    }

    public void setLocalFilePath(String localFilePath) {
        this.localFilePath = localFilePath;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }
}

