package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppSmsBatNoticeReqDTO {
    /**
     * 业务编号
     */
    private String busiNo;
    /**
     * 项目名称
     */
    private String projName;
    /**
     * 欠费月份
     */
    private String oweMonth;
    /**
     * 单位咨询电话
     */
    private String phoneNo;

    public MLppSmsBatNoticeReqDTO() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));

        projName = CommUtil.trim((String) body.getValue("PROJ_NAME"));

        oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));

        phoneNo = CommUtil.trim((String) body.getValue("PHONE_NO"));

    }
    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getProjName() {
        return projName;
    }

    public void setProjName(String projName) {
        this.projName = projName;
    }

    public String getOweMonth() {
        return oweMonth;
    }

    public void setOweMonth(String oweMonth) {
        this.oweMonth = oweMonth;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }
}
