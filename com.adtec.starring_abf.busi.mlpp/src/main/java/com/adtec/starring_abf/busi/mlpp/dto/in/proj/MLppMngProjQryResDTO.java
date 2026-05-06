package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.ArrayList;
import java.util.List;

public class MLppMngProjQryResDTO {

    private long totNum;//总数量
    private long recNum;//记录数量

    private List<MLppMngProjQryResListDTO> mLppMngProjQryResListDTOList = new ArrayList<MLppMngProjQryResListDTO>();//报表明细列表


    public void toDataPool() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("TOT_NUM", totNum);
        body.setValue("REC_NUM", recNum);


        for (int list = 0; list < mLppMngProjQryResListDTOList.size(); list++) {
            MLppMngProjQryResListDTO mLppMngProjQryResListDTO = mLppMngProjQryResListDTOList.get(list);
            CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

            listCompSDO.setValue("ID", mLppMngProjQryResListDTO.getId());
            listCompSDO.setValue("PROJ_TP", mLppMngProjQryResListDTO.getProjTp());
            listCompSDO.setValue("CUST_NAME", mLppMngProjQryResListDTO.getCustName());
            listCompSDO.setValue("BRCH", mLppMngProjQryResListDTO.getBrch());
            listCompSDO.setValue("BRCH_NAME", mLppMngProjQryResListDTO.getBrchName());
            listCompSDO.setValue("ACCT", mLppMngProjQryResListDTO.getAcct());
            listCompSDO.setValue("CUST_MNG_NAME", mLppMngProjQryResListDTO.getCustMngName());
            listCompSDO.setValue("SIGN_DATE", mLppMngProjQryResListDTO.getSignDate());
            listCompSDO.setValue("UNSIGN_DATE", mLppMngProjQryResListDTO.getUnsignDate());
            listCompSDO.setValue("MNG_FILE_NAME", mLppMngProjQryResListDTO.getMngFileName());
            listCompSDO.setValue("RESP_CLOB", mLppMngProjQryResListDTO.getRespClob());
            listCompSDO.setValue("INSP_CYC", mLppMngProjQryResListDTO.getInspCyc());
            listCompSDO.setValue("STAT", mLppMngProjQryResListDTO.getStat());
            listCompSDO.setValue("APPR_NAME", mLppMngProjQryResListDTO.getApprName());
            listCompSDO.setValue("FST_APPR_NAME", mLppMngProjQryResListDTO.getFstApprName());
            listCompSDO.setValue("SECD_APPR_NAME", mLppMngProjQryResListDTO.getSecdApprName());
            listCompSDO.setValue("SHORT_RMRK", mLppMngProjQryResListDTO.getShortRmrk());
            listCompSDO.setValue("MID_RMRK", mLppMngProjQryResListDTO.getMidRmrk());
            listCompSDO.setValue("LONG_RMRK", mLppMngProjQryResListDTO.getLongRmrk());
        }

    }

    public long getTotNum() {
        return totNum;
    }

    public void setTotNum(long totNum) {
        this.totNum = totNum;
    }

    public long getRecNum() {
        return recNum;
    }

    public void setRecNum(long recNum) {
        this.recNum = recNum;
    }

    public List<MLppMngProjQryResListDTO> getMLppMngProjQryResListDTOList() {
        return mLppMngProjQryResListDTOList;
    }

    public void setMLppMngProjQryResListDTOList(List<MLppMngProjQryResListDTO> mLppMngProjQryResListDTOList) {
        this.mLppMngProjQryResListDTOList = mLppMngProjQryResListDTOList;
    }

}

