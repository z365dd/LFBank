package com.adtec.starring_abf.busi.mlpp.pub.proj.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineFileImportReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjModReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.dao.MngProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.MngProjDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.io.File;

public class MLppMngProjModService {
    // 单例模式
    private static MLppMngProjModService inst = null;

    private MLppMngProjModService() {
    }

    public static synchronized MLppMngProjModService getInstance() {
        if (inst == null) {
            inst = new MLppMngProjModService();
        }
        return inst;
    }


    public void mngProjMod(MLppMngProjModReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        MngProjDao instance = MngProjDao.getInstance();
        try{
            MngProjDO whereMngProjDO = new MngProjDO();
            whereMngProjDO.setProjTp(reqDTO.getProjTp());
            whereMngProjDO.setCustName(reqDTO.getCustName());
            whereMngProjDO.setBrch(reqDTO.getBrch());

            MngProjDO mngProjDO = new MngProjDO();
            //新增方法
            if(MngProjDO.OPER_INST.equals(reqDTO.getOperTp())){
                mngProjDO.setProjTp(reqDTO.getProjTp());
                mngProjDO.setCustName(reqDTO.getCustName());
                mngProjDO.setBrch(reqDTO.getBrch());
                mngProjDO.setBrchName(reqDTO.getBrchName());
                mngProjDO.setAcct(reqDTO.getAcct());
                mngProjDO.setCustMngName(reqDTO.getCustMngName());
                mngProjDO.setSignDate(reqDTO.getSignDate());
                mngProjDO.setUnsignDate(reqDTO.getUnsignDate());
                mngProjDO.setMngFileName(reqDTO.getMngFileName());
                mngProjDO.setInspCyc(reqDTO.getInspCyc());
                mngProjDO.setStat(reqDTO.getStat());
                mngProjDO.setApprName(reqDTO.getApprName());
                //设置巡检状态为未巡检
                mngProjDO.setInspStat(MngProjDO.INSP_STAT_N);
                //设置签约状态为初始状态
                mngProjDO.setSignStat(MngProjDO.SIGN_STAT_INIT);

                instance.insertMngProj(mngProjDO);
            //修改方法
            }else if(MngProjDO.OPER_UPT.equals(reqDTO.getOperTp())){
                mngProjDO.setAcct(reqDTO.getAcct());
                mngProjDO.setCustMngName(reqDTO.getCustMngName());
                mngProjDO.setSignDate(reqDTO.getSignDate());
                mngProjDO.setUnsignDate(reqDTO.getUnsignDate());
                String mngFileName = reqDTO.getMngFileName();
                //mngFileName不为空 证明用户修改了上传的文件
                if(!StringTool.isNullOrEmpty(mngFileName)){
                    mngProjDO.setMngFileName(reqDTO.getMngFileName());
                    callYXClientUpload(reqDTO,logFile);
                }

                mngProjDO.setInspCyc(reqDTO.getInspCyc());
                mngProjDO.setStat(reqDTO.getStat());
                mngProjDO.setApprName(reqDTO.getApprName());
                mngProjDO.setFstApprName(reqDTO.getFstApprName());
                mngProjDO.setSecdApprName(reqDTO.getSecdApprName());

                instance.updateMngProj(mngProjDO, whereMngProjDO);
            }
        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }
    }

    /**
     * 调用影像平台接口
     * @param reqDTO
     */
    private void callYXClientUpload(MLppMngProjModReqDTO reqDTO,String logFile) {

        String localFullName = downloadMngInspFile(reqDTO);
        TrcLog.info(logFile, "本地文件：" + localFullName + ", 下载完成");
        localFullName = localFullName.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
        File file = new File(localFullName);
        if (!file.exists()) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "数据文件不存在");
        }


        //todo 调用影像平台接口




    }


    /**
     * 下载文件到本地
     *
     * @param reqDTO
     * @return
     */
    public String downloadMngInspFile(MLppMngProjModReqDTO reqDTO) {
        String orgFileName = reqDTO.getMngFileName().replace("\\", File.separator);
        String fileName = orgFileName;
        int idx = fileName.lastIndexOf("/");
        if (idx != -1) {
            fileName = fileName.substring(idx + 1);
        }
        String localPath = System.getenv("HOME") + File.separator + "print" + File.separator + reqDTO.getProjTp()
                + File.separator + reqDTO.getBrch() + File.separator + reqDTO.getCustName();

        LppsUtils.creatFilePath(localPath);
        LppsUtils.ftpBankdownloadFile(localPath, orgFileName, "utf8");

        return localPath + fileName;
    }
}
