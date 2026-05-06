package com.adtec.starring_abf.busi.mlpp.web.pay;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBatPayRefundReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBatPayRefundResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppBatPayRefundService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppBatPayRefund extends PubFuncDefault {

    @Override
    public void handle() throws Exception {
        // 获取数据对象到DTO
        MLppBatPayRefundReqDTO reqDTO = new MLppBatPayRefundReqDTO();
        MLppBatPayRefundService.getInstance().batPayRefund(reqDTO);
    }
}
