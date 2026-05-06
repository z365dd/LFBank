package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppErrListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppErrListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.service.MlppErrListQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppErrListQry extends PubFuncDefault {


    @Override
    public void handle() throws Exception {
        String logFile = PubUtil.getLogFile();
        // 获取数据对象到DTO
        MLppErrListQryReqDTO reqDTO = new MLppErrListQryReqDTO();
        MLppErrListQryResDTO resDTO = new MLppErrListQryResDTO();

        resDTO = MlppErrListQryService.getInstance().getMLppErrList(reqDTO);

        // 返回DTO赋值，并转换DTO到数据对象


        resDTO.toDataPool();
    }

}

