package com.adtec.starring_abf.busi.mlpp.web.proj;

import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.service.MLppMngProjQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppMngProjQry extends PubFuncDefault {


    @Override
    public void handle() throws Exception {
        String logFile = PubUtil.getLogFile();
        // 获取数据对象到DTO
        MLppMngProjQryReqDTO reqDTO = new MLppMngProjQryReqDTO();

        // TODO 逻辑处理


        // 返回DTO赋值，并转换DTO到数据对象
        MLppMngProjQryResDTO resDTO = MLppMngProjQryService.getInstance().mngProjQry(reqDTO);
        resDTO.toDataPool();
    }

}

