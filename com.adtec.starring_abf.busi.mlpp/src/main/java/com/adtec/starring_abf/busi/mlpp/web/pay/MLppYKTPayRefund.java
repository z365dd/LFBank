package com.adtec.starring_abf.busi.mlpp.web.pay;

import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppYKTPayRefundService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppYKTPayRefund extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        // 获取数据对象到DTO
        YKTOcpCltReqDTO reqDTO = new YKTOcpCltReqDTO();
        YKTOcpCltResDTO yktOcpCltResDTO = MLppYKTPayRefundService.getInstance().payRefund(reqDTO);
        yktOcpCltResDTO.toDataPool();
    }
}
