package com.adtec.starring_abf.busi.mlpp.web.proj;

import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjModReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.service.MLppMngProjModService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppMngProjMod extends PubFuncDefault {


    @Override
    public void handle() throws Exception {
        String logFile = PubUtil.getLogFile();
        // 获取数据对象到DTO
        MLppMngProjModReqDTO reqDTO = new MLppMngProjModReqDTO();

        // TODO 逻辑处理
        MLppMngProjModService.getInstance().mngProjMod(reqDTO);
    }

}

