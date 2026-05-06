package com.adtec.starring_abf.busi.mlpp.dto.in.proj;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.ArrayList;
import java.util.List;

public class MLppProjInspQryResDTO {

    private long totNum;//总数量
    private long recNum;//记录数量

    private List<MLppProjInspQryResListDTO> mLppProjInspQryResListDTOList = new ArrayList<MLppProjInspQryResListDTO>();//报表明细列表


    public void toDataPool() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("TOT_NUM", totNum);
        body.setValue("REC_NUM", recNum);


        for (int list = 0; list < mLppProjInspQryResListDTOList.size(); list++) {
            MLppProjInspQryResListDTO mLppProjInspQryResListDTO = mLppProjInspQryResListDTOList.get(list);
            CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

            listCompSDO.setValue("PROJ_TP", mLppProjInspQryResListDTO.getProjTp());
            listCompSDO.setValue("CUST_NAME", mLppProjInspQryResListDTO.getCustName());
            listCompSDO.setValue("BRCH", mLppProjInspQryResListDTO.getBrch());
            listCompSDO.setValue("BRCH_NAME", mLppProjInspQryResListDTO.getBrchName());
            listCompSDO.setValue("ACCT", mLppProjInspQryResListDTO.getAcct());
            listCompSDO.setValue("INSP_CYC", mLppProjInspQryResListDTO.getInspCyc());
            listCompSDO.setValue("SPCL_ACCT", mLppProjInspQryResListDTO.getSpclAcct());
            listCompSDO.setValue("SPCL_ACCT_NAME", mLppProjInspQryResListDTO.getSpclAcctName());
            listCompSDO.setValue("AGT_BUSI_NO", mLppProjInspQryResListDTO.getAgtBusiNo());
            listCompSDO.setValue("INSP_DATE", mLppProjInspQryResListDTO.getInspDate());
            listCompSDO.setValue("LST_INSP_DATE", mLppProjInspQryResListDTO.getLstInspDate());
            listCompSDO.setValue("SIGN_DATE", mLppProjInspQryResListDTO.getSignDate());
            listCompSDO.setValue("UNSIGN_DATE", mLppProjInspQryResListDTO.getUnsignDate());
            listCompSDO.setValue("INSP_FILE_NAME", mLppProjInspQryResListDTO.getInspFileName());
            listCompSDO.setValue("INSP_USER_NAME", mLppProjInspQryResListDTO.getInspUserName());
            listCompSDO.setValue("INSP_STAT", mLppProjInspQryResListDTO.getInspStat());
            listCompSDO.setValue("SIGN_STAT", mLppProjInspQryResListDTO.getSignStat());
            listCompSDO.setValue("SHORT_RMRK", mLppProjInspQryResListDTO.getShortRmrk());
            listCompSDO.setValue("MID_RMRK", mLppProjInspQryResListDTO.getMidRmrk());
            listCompSDO.setValue("LONG_RMRK", mLppProjInspQryResListDTO.getLongRmrk());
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

    public List<MLppProjInspQryResListDTO> getMLppProjInspQryResListDTOList() {
        return mLppProjInspQryResListDTOList;
    }

    public void setMLppProjInspQryResListDTOList(List<MLppProjInspQryResListDTO> mLppProjInspQryResListDTOList) {
        this.mLppProjInspQryResListDTOList = mLppProjInspQryResListDTOList;
    }

}

