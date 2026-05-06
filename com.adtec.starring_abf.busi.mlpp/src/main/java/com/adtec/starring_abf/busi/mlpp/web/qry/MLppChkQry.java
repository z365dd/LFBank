package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.service.MLppChkQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppChkQry extends PubFuncDefault{


@Override
   public void handle() throws Exception {
       // 获取数据对象到DTO
       MLppChkQryReqDTO reqDTO = new MLppChkQryReqDTO();

       // 返回DTO赋值，并转换DTO到数据对象
       MLppChkQryResDTO resDTO = MLppChkQryService.getInstance().qryChkInfo(reqDTO);
       
       resDTO.toDataPool();
   }
}

