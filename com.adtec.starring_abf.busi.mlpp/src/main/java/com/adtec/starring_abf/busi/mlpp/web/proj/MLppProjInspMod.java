package com.adtec.starring_abf.busi.mlpp.web.proj;

import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspModReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.service.MLppProjInspModService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppProjInspMod extends PubFuncDefault {


    @Override
    public void handle() throws Exception {
        String logFile = PubUtil.getLogFile();
        // 获取数据对象到DTO
        MLppProjInspModReqDTO reqDTO = new MLppProjInspModReqDTO();

        // TODO 逻辑处理
        MLppProjInspModService.getInstance().projInspMod(reqDTO);

    }

}

