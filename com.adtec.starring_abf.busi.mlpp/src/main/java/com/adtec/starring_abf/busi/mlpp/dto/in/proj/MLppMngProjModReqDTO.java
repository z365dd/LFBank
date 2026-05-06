package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppMngProjModReqDTO {

    private String operTp;//操作状态
    private String projTp;//项目类型
    private String custName;//客户名称
    private String brch;//所属机构
    private String id;//ID
    private String brchName;//所属机构名称
    private String acct;//账号
    private String custMngName;//客户经理名称
    private String signDate;//签约日期
    private String unsignDate;//解约日期
    private String mngFileName;//管理项目文件
    private String inspCyc;//巡检频次
    private String stat;//状态
    private String apprName;//申请人
    private String fstApprName;//分行审批人
    private String secdApprName;//总行审批人
    private String shortRmrk;//短备注
    private String midRmrk;//中备注
    private String longRmrk;//长备注


    public MLppMngProjModReqDTO() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        operTp = CommUtil.trim((String) body.getValue("OPER_TP"));
        projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));
        if (StringTool.isNullOrEmpty(projTp)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "项目类型不能为空");
        }
        custName = CommUtil.trim((String) body.getValue("CUST_NAME"));
        if (StringTool.isNullOrEmpty(custName)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "客户名称不能为空");
        }
        brch = CommUtil.trim((String) body.getValue("BRCH"));
        if (StringTool.isNullOrEmpty(brch)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "所属机构不能为空");
        }
        id = CommUtil.trim((String) body.getValue("ID"));
//        if (StringTool.isNullOrEmpty(id)) {
//            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "ID不能为空");
//        }
        brchName = CommUtil.trim((String) body.getValue("BRCH_NAME"));
        acct = CommUtil.trim((String) body.getValue("ACCT"));
        custMngName = CommUtil.trim((String) body.getValue("CUST_MNG_NAME"));
        signDate = CommUtil.trim((String) body.getValue("SIGN_DATE"));
        unsignDate = CommUtil.trim((String) body.getValue("UNSIGN_DATE"));
        mngFileName = CommUtil.trim((String) body.getValue("MNG_FILE_NAME"));
        inspCyc = CommUtil.trim((String) body.getValue("INSP_CYC"));
        stat = CommUtil.trim((String) body.getValue("STAT"));
        apprName = CommUtil.trim((String) body.getValue("APPR_NAME"));
        fstApprName = CommUtil.trim((String) body.getValue("FST_APPR_NAME"));
        secdApprName = CommUtil.trim((String) body.getValue("SECD_APPR_NAME"));
        shortRmrk = CommUtil.trim((String) body.getValue("SHORT_RMRK"));
        midRmrk = CommUtil.trim((String) body.getValue("MID_RMRK"));
        longRmrk = CommUtil.trim((String) body.getValue("LONG_RMRK"));


    }

    public String getOperTp() {
        return operTp;
    }

    public void setOperTp(String operTp) {
        this.operTp = operTp;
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

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getBrchName() {
        return brchName;
    }

    public void setBrchName(String brchName) {
        this.brchName = brchName;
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

