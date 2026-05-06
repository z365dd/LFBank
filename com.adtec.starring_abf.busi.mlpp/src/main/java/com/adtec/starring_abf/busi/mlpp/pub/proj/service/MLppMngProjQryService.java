package com.adtec.starring_abf.busi.mlpp.pub.proj.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.dao.MngProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.MngProjDO;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MLppMngProjQryService {
    // 单例模式
    private static MLppMngProjQryService inst = null;

    private MLppMngProjQryService() {
    }

    public static synchronized MLppMngProjQryService getInstance() {
        if (inst == null) {
            inst = new MLppMngProjQryService();
        }
        return inst;
    }

    public MLppMngProjQryResDTO mngProjQry(MLppMngProjQryReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        MLppMngProjQryResDTO mLppMngProjQryResDTO = new MLppMngProjQryResDTO();
        try {
            MngProjDao instance = MngProjDao.getInstance();
            MngProjDO whereMngProjDO = new MngProjDO();
            whereMngProjDO.setProjTp(reqDTO.getProjTp());
            whereMngProjDO.setCustName(reqDTO.getCustName());
            whereMngProjDO.setBrch(reqDTO.getBrch());

            Map<String, Object> tmpMap = instance.countTotNum(whereMngProjDO, null);
            long totNum = tmpMap.get("TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("TOT_NUM") + "");
            List<MLppMngProjQryResListDTO> lists = new ArrayList<MLppMngProjQryResListDTO>();
            if (totNum > 0) {
                List<MngProjDO> mngProjDOS = instance.listMngProjDOPage(whereMngProjDO,null);
                for (MngProjDO mngProjDO : mngProjDOS) {
                    MLppMngProjQryResListDTO listItem = new MLppMngProjQryResListDTO();
                    listItem.setId(mngProjDO.getId());
                    listItem.setProjTp(mngProjDO.getProjTp());
                    listItem.setAcct(mngProjDO.getAcct());
                    listItem.setCustName(mngProjDO.getCustName());
                    listItem.setBrch(mngProjDO.getBrch());
                    listItem.setBrchName(mngProjDO.getBrchName());
                    listItem.setCustMngName(mngProjDO.getCustMngName());
                    listItem.setSignDate(mngProjDO.getSignDate());
                    listItem.setUnsignDate(mngProjDO.getUnsignDate());
                    listItem.setMngFileName(mngProjDO.getMngFileName());

                    listItem.setInspCyc(mngProjDO.getInspCyc());
                    listItem.setStat(mngProjDO.getStat());
                    listItem.setApprName(mngProjDO.getApprName());
                    listItem.setFstApprName(mngProjDO.getFstApprName());
                    listItem.setSecdApprName(mngProjDO.getSecdApprName());
                    lists.add(listItem);
                }
            }

            mLppMngProjQryResDTO.setMLppMngProjQryResListDTOList(lists);
            mLppMngProjQryResDTO.setTotNum(totNum);
            mLppMngProjQryResDTO.setRecNum(lists.size());
        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }

        return mLppMngProjQryResDTO;
    }

    /**
     * 调用影响平台返回文件内容
     * @param mngProjDO
     * @return
     */
    private String callYXClientQry(MngProjDO mngProjDO) {
        return null;
    }
}
