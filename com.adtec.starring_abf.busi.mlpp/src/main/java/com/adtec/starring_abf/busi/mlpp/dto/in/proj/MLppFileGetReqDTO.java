package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppFileGetReqDTO {

    private String id;//ID
    private String projTp;//项目类型
    private String custName;//客户名称
    private String brch;//机构



    public MLppFileGetReqDTO(){
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        id= CommUtil.trim((String) body.getValue("ID"));
         if(StringTool.isNullOrEmpty(id)){ throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "ID不能为空");}
        projTp= CommUtil.trim((String) body.getValue("PROJ_TP"));
         if(StringTool.isNullOrEmpty(projTp)){ throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "项目类型不能为空");}
        custName= CommUtil.trim((String) body.getValue("CUST_NAME"));
         if(StringTool.isNullOrEmpty(custName)){ throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "客户名称不能为空");}
        brch= CommUtil.trim((String) body.getValue("BRCH"));
         if(StringTool.isNullOrEmpty(brch)){ throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "机构不能为空");}



    }

    public String getId() {
        return id;
    }
    public void setId(String id){
        this.id = id;
    }
    public String getProjTp() {
        return projTp;
    }
    public void setProjTp(String projTp){
        this.projTp = projTp;
    }
    public String getCustName() {
        return custName;
    }
    public void setCustName(String custName){
        this.custName = custName;
    }
    public String getBrch() {
        return brch;
    }
    public void setBrch(String brch){
        this.brch = brch;
    }


}

