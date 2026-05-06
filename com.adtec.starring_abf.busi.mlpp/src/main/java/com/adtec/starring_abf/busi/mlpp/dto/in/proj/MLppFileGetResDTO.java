package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppFileGetResDTO {

    private String respClob;//响应ClOB



    public void toDataPool(){
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("RESP_CLOB",respClob);



    }

    public String getRespClob() {
        return respClob;
    }
    public void setRespClob(String respClob){
        this.respClob = respClob;
    }


}

