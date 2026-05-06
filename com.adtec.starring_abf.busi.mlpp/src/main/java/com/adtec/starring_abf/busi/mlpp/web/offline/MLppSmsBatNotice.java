package com.adtec.starring_abf.busi.mlpp.web.offline;

import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineAutoCrtDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppSmsBatNoticeReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppSmsBatNoticeResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppOfflineAutoCrtDtlService;
import com.adtec.starring_abf.busi.mlpp.pub.offline.service.MLppSmsBatNoticeService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class MLppSmsBatNotice extends PubFuncDefault {

    @Override
    public void handle() throws Exception {
        // 获取数据对象到DTO
        MLppSmsBatNoticeReqDTO reqDTO = new MLppSmsBatNoticeReqDTO();

        // TODO 逻辑处理
        MLppSmsBatNoticeResDTO resDTO = MLppSmsBatNoticeService.getInstance().sendBatNotice(reqDTO);
        resDTO.toDataPool();
    }

}
