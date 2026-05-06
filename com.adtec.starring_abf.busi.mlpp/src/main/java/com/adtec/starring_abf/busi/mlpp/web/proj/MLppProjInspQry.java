package com.adtec.starring_abf.busi.mlpp.web.proj;

import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.service.MLppProjInspQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppProjInspQry extends PubFuncDefault {


    @Override
    public void handle() throws Exception {
        String logFile = PubUtil.getLogFile();
        // 获取数据对象到DTO
        MLppProjInspQryReqDTO reqDTO = new MLppProjInspQryReqDTO();

        // TODO 逻辑处理

        // 返回DTO赋值，并转换DTO到数据对象
        MLppProjInspQryResDTO resDTO = MLppProjInspQryService.getInstance().projInspQry(reqDTO);
        resDTO.toDataPool();
    }

}

