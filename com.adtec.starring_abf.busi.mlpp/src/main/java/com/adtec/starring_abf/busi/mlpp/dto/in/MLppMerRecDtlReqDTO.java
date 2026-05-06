package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppMerRecDtlReqDTO {

    private String busiNo;//业务编号
    private long ser;//序号
    private String clrDate;//清算日期
    private String chnlNo;//渠道号


    public MLppMerRecDtlReqDTO() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
        if (StringTool.isNullOrEmpty(busiNo)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
        }
        if (body.getValue("SER") != null) {
            ser = (long) body.getValue("SER");
        }
        clrDate = CommUtil.trim((String) body.getValue("CLR_DATE"));
        if (StringTool.isNullOrEmpty(clrDate)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "清算日期不能为空");
        }
        chnlNo = CommUtil.trim((String) body.getValue("CHNL_NO"));


    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public long getSer() {
        return ser;
    }

    public void setSer(long ser) {
        this.ser = ser;
    }

    public String getClrDate() {
        return clrDate;
    }

    public void setClrDate(String clrDate) {
        this.clrDate = clrDate;
    }

    public String getChnlNo() {
        return chnlNo;
    }

    public void setChnlNo(String chnlNo) {
        this.chnlNo = chnlNo;
    }


}

