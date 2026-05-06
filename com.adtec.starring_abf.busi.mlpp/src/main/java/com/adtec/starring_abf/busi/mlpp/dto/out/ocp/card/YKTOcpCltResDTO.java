package com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileGetResListDTO;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.List;

public class YKTOcpCltResDTO {
    private  String responseBizContent;
    private String sign;


    public  YKTOcpCltResDTO() {
        CompSDO body = ElemUtil.getRootSDO("YKTOCPCLT_RES");

        responseBizContent = (String) body.getValue("response_biz_content");
        sign = (String) body.getValue("sign");

    }

    public void toDataPool(){
        CompSDO body = ElemUtil.getRootSDO("YKTOCPCLT_RES");
        body.setValue("response_biz_content", responseBizContent);
        body.setValue("sign", sign);

//        responseBizContent = (String) body.getValue("response_biz_content");
//        sign = (String) body.getValue("sign");
    }



    public String getResponseBizContent() {
        return responseBizContent;
    }

    public void setResponseBizContent(String responseBizContent) {
        this.responseBizContent = responseBizContent;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }
}
