package com.adtec.starring_abf.busi.mlpp.pub.proj.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppMngProjQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.dao.MngProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.MngProjDO;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MLppProjInspQryService {
    // 单例模式
    private static MLppProjInspQryService inst = null;

    private MLppProjInspQryService() {
    }

    public static synchronized MLppProjInspQryService getInstance() {
        if (inst == null) {
            inst = new MLppProjInspQryService();
        }
        return inst;
    }

    public MLppProjInspQryResDTO projInspQry(MLppProjInspQryReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        MLppProjInspQryResDTO mLppProjInspQryResDTO = new MLppProjInspQryResDTO();
        try{
            MngProjDao instance = MngProjDao.getInstance();
            MngProjDO whereMngProjDO = new MngProjDO();
            whereMngProjDO.setProjTp(reqDTO.getProjTp());
            whereMngProjDO.setCustName(reqDTO.getCustName());
            whereMngProjDO.setBrch(reqDTO.getBrch());
            whereMngProjDO.setInspStat(reqDTO.getInspStat());
            whereMngProjDO.setSignStat(reqDTO.getSignStat());
            String efftFlg = reqDTO.getEfftFlg();
            Map<String, Object> tmpMap = instance.countTotNum(whereMngProjDO,efftFlg);
            long totNum = tmpMap.get("TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("TOT_NUM") + "");
            List<MLppProjInspQryResListDTO> lists = new ArrayList<MLppProjInspQryResListDTO>();
            if (totNum > 0) {
                List<MngProjDO> mngProjDOS = instance.listMngProjDOPage(whereMngProjDO,efftFlg);
                for (MngProjDO mngProjDO : mngProjDOS) {
                    MLppProjInspQryResListDTO listItem = new MLppProjInspQryResListDTO();
                    listItem.setId(mngProjDO.getId());
                    listItem.setProjTp(mngProjDO.getProjTp());
                    listItem.setCustName(mngProjDO.getCustName());
                    listItem.setBrch(mngProjDO.getBrch());
                    listItem.setBrchName(mngProjDO.getBrchName());
                    listItem.setAcct(mngProjDO.getAcct());
                    listItem.setInspCyc(mngProjDO.getInspCyc());
                    listItem.setSpclAcct(mngProjDO.getSpclAcct());
                    listItem.setSpclAcctName(mngProjDO.getSpclAcctName());
                    listItem.setAgtBusiNo(mngProjDO.getAgtBusiNo());
                    listItem.setInspDate(mngProjDO.getInspDate());
                    listItem.setLstInspDate(mngProjDO.getLstInspDate());
                    listItem.setSignDate(mngProjDO.getSignDate());
                    listItem.setUnsignDate(mngProjDO.getUnsignDate());
                    listItem.setInspFileName(mngProjDO.getInspFileName());
                    listItem.setInspUserName(mngProjDO.getInspUserName());
                    listItem.setInspStat(mngProjDO.getInspStat());
                    listItem.setSignStat(mngProjDO.getSignStat());

                    lists.add(listItem);
                }
            }

            mLppProjInspQryResDTO.setMLppProjInspQryResListDTOList(lists);
            mLppProjInspQryResDTO.setTotNum(totNum);
            mLppProjInspQryResDTO.setRecNum(lists.size());
        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }

        return mLppProjInspQryResDTO;
    }

}
