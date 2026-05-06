package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.service.MLppMerRecDtlService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppMerRecDtl extends PubFuncDefault{


@Override
   public void handle() throws Exception {
       String logFile = PubUtil.getLogFile();
       // 获取数据对象到DTO
       MLppMerRecDtlReqDTO reqDTO = new MLppMerRecDtlReqDTO();

       // TODO 逻辑处理
     
       // 返回DTO赋值，并转换DTO到数据对象
       MLppMerRecDtlResDTO resDTO = MLppMerRecDtlService.getInstance().merRecDtlResDTO(reqDTO);
       resDTO.toDataPool();
   }

}

