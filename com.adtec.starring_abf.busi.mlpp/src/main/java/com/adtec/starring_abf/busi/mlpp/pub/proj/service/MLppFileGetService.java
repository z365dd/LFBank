package com.adtec.starring_abf.busi.mlpp.pub.proj.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppFileGetReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppFileGetResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.MngProjDO;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppFileGetService {
    // 单例模式
    private static MLppFileGetService inst = null;

    private MLppFileGetService() {
    }

    public static synchronized MLppFileGetService getInstance() {
        if (inst == null) {
            inst = new MLppFileGetService();
        }
        return inst;
    }


    public MLppFileGetResDTO getFileContent(MLppFileGetReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        String respClob = "";
        //todo 调用影响平台接口查询或者下载接口
        try{
            respClob = getFileByYXClient(reqDTO);

        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }


        MLppFileGetResDTO mLppFileGetResDTO = new MLppFileGetResDTO();
        mLppFileGetResDTO.setRespClob(respClob);
        return mLppFileGetResDTO;
    }

    /**
     * 调用影像平台接口获取文件内容
     * @param reqDTO
     * @return
     */
    private String getFileByYXClient(MLppFileGetReqDTO reqDTO) {
        return null;
    }
}
