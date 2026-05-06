package com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class YKTOcpCltReqDTO {
    private  String requestBizContent;
    private String sign;


    public  YKTOcpCltReqDTO() {
        CompSDO body = ElemUtil.getRootSDO("YKTOCPCLT_REQ");

        requestBizContent = (String) body.getValue("request_biz_content");
        sign = (String) body.getValue("sign");
    }


    public void toDataPool() {
        TrcLog.info(PubUtil.getLogFile(),"进入三方请求传值前");
        CompSDO body = ElemUtil.getRootSDO("YKTOCPCLT_REQ");
        TrcLog.info(PubUtil.getLogFile(),"boby："+ body);
        body.setValue("request_biz_content", requestBizContent);
        body.setValue("sign", sign);
        TrcLog.info(PubUtil.getLogFile(),"request_biz_content："+ body.getValue("request_biz_content"));

    }

    public String getRequestBizContent() {
        return requestBizContent;
    }

    public void setRequestBizContent(String requestBizContent) {
        this.requestBizContent = requestBizContent;
    }

    public String getSign() {
        return sign;
    }

    public void setSign(String sign) {
        this.sign = sign;
    }
}
