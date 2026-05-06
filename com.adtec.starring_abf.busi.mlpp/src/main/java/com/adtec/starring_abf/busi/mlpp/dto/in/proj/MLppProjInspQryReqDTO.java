package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppProjInspQryReqDTO {

    private String projTp;//项目类型
    private String custName;//客户名称
    private String brch;//机构
    private String inspStat;//巡检状态
    private String signStat;//签约状态
    private String efftFlg;//有效标志


    public MLppProjInspQryReqDTO() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));
        custName = CommUtil.trim((String) body.getValue("CUST_NAME"));
        brch = CommUtil.trim((String) body.getValue("BRCH"));

        inspStat = CommUtil.trim((String) body.getValue("INSP_STAT"));
        signStat = CommUtil.trim((String) body.getValue("SIGN_STAT"));
        efftFlg = CommUtil.trim((String) body.getValue("EFFT_FLG"));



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

    public String getEfftFlg() {
        return efftFlg;
    }

    public void setEfftFlg(String efftFlg) {
        this.efftFlg = efftFlg;
    }


}

