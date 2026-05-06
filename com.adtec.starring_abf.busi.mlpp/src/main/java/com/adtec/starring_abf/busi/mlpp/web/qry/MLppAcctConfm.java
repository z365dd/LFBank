package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppAcctConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppAcctConfmResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.service.MLppAcctConfmService;
import com.adtec.starring_abf.busi.mlpp.pub.qry.service.MLppChkQryService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppAcctConfm extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        // 获取数据对象到DTO
        MLppAcctConfmReqDTO reqDTO = new MLppAcctConfmReqDTO();

        // 返回DTO赋值，并转换DTO到数据对象
        MLppAcctConfmResDTO resDTO = MLppAcctConfmService.getInstance().qryAcctInfo(reqDTO);

        resDTO.toDataPool();
    }
}
