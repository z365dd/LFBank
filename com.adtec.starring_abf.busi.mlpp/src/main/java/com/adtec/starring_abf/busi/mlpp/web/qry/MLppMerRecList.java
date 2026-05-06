package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecListReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecListResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.service.MLppMerRecListService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppMerRecList extends PubFuncDefault{


@Override
   public void handle() throws Exception {
       String logFile = PubUtil.getLogFile();
       // 获取数据对象到DTO
       MLppMerRecListReqDTO reqDTO = new MLppMerRecListReqDTO();

       // TODO 逻辑处理

       // 返回DTO赋值，并转换DTO到数据对象
       MLppMerRecListResDTO resDTO = MLppMerRecListService.getInstance().merRecListResDTO(reqDTO);
       
       resDTO.toDataPool();
   }

}

