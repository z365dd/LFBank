package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppProjInspModReqDTO {

    private String operTp;//操作状态
    private String projTp;//项目类型
    private String custName;//客户名称
    private String brch;//所属机构
    private String brchName;//所属机构名称
    private String inspCyc;//巡检频次
    private String spclAcct;//专户账号
    private String spclAcctName;//专户名称
    private String agtBusiNo;//代理业务号
    private String inspDate;//巡检日期
    private String lstInspDate;//最晚巡检日期
    private String inspFileName;//巡检文件
    private String inspUserName;//巡检人员
    private String inspStat;//巡检状态
    private String signStat;//签约状态
    private String acct;//客户账号
    private String batchId;//批次号


    public MLppProjInspModReqDTO() {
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
        acct = CommUtil.trim((String) body.getValue("ACCT"));
        brch = CommUtil.trim((String) body.getValue("BRCH"));
        if (StringTool.isNullOrEmpty(brch)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "所属机构不能为空");
        }
        brchName = CommUtil.trim((String) body.getValue("BRCH_NAME"));
        inspCyc = CommUtil.trim((String) body.getValue("INSP_CYC"));
        spclAcct = CommUtil.trim((String) body.getValue("SPCL_ACCT"));
        spclAcctName = CommUtil.trim((String) body.getValue("SPCL_ACCT_NAME"));
        agtBusiNo = CommUtil.trim((String) body.getValue("AGT_BUSI_NO"));
        inspDate = CommUtil.trim((String) body.getValue("INSP_DATE"));
        lstInspDate = CommUtil.trim((String) body.getValue("LST_INSP_DATE"));
        inspFileName = CommUtil.trim((String) body.getValue("INSP_FILE_NAME"));
        inspUserName = CommUtil.trim((String) body.getValue("INSP_USER_NAME"));
        if (StringTool.isNullOrEmpty(inspUserName)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "巡检人员不能为空");
        }
        inspStat = CommUtil.trim((String) body.getValue("INSP_STAT"));
        signStat = CommUtil.trim((String) body.getValue("SIGN_STAT"));

        batchId = CommUtil.trim((String) body.getValue("BATCH_ID"));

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

    public String getBrchName() {
        return brchName;
    }

    public void setBrchName(String brchName) {
        this.brchName = brchName;
    }

    public String getInspCyc() {
        return inspCyc;
    }

    public void setInspCyc(String inspCyc) {
        this.inspCyc = inspCyc;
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

    public String getAcct() {
        return acct;
    }

    public void setAcct(String acct) {
        this.acct = acct;
    }

    public String getBatchId() {
        return batchId;
    }

    public void setBatchId(String batchId) {
        this.batchId = batchId;
    }
}

