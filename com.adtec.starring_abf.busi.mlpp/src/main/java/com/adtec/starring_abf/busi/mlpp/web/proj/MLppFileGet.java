package com.adtec.starring_abf.busi.mlpp.web.proj;

import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppFileGetReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppFileGetResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.service.MLppFileGetService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppFileGet extends PubFuncDefault{


@Override
   public void handle() throws Exception {
       String logFile = PubUtil.getLogFile();
       // 获取数据对象到DTO
       MLppFileGetReqDTO reqDTO = new MLppFileGetReqDTO();

       // TODO 逻辑处理



       // 返回DTO赋值，并转换DTO到数据对象
       MLppFileGetResDTO resDTO = MLppFileGetService.getInstance().getFileContent(reqDTO);;
       resDTO.toDataPool();
   }

}

