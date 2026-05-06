package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.ArrayList;
import java.util.List;

public class MLppErrListQryResDTO {

    private long totNum;//总记录数量
    private long recNum;//记录数量

    private List<MLppErrListQryResListDTO> mLppErrListQryResListDTOList = new ArrayList<MLppErrListQryResListDTO>();//差错列表


    public void toDataPool() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("TOT_NUM", totNum);
        body.setValue("REC_NUM", recNum);


        for (int list = 0; list < mLppErrListQryResListDTOList.size(); list++) {
            MLppErrListQryResListDTO mLppErrListQryResListDTO = mLppErrListQryResListDTOList.get(list);
            CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

            listCompSDO.setValue("BUSI_NO", mLppErrListQryResListDTO.getBusiNo());
            listCompSDO.setValue("BUSI_NAME", mLppErrListQryResListDTO.getBusiName());
            listCompSDO.setValue("CLR_DATE", mLppErrListQryResListDTO.getClrDate());
            listCompSDO.setValue("PAY_NO", mLppErrListQryResListDTO.getPayNo());
            listCompSDO.setValue("ACCT", mLppErrListQryResListDTO.getAcct());
            listCompSDO.setValue("NAME", mLppErrListQryResListDTO.getName());
            listCompSDO.setValue("AMT", mLppErrListQryResListDTO.getAmt());
            listCompSDO.setValue("PAY_TP", mLppErrListQryResListDTO.getPayTp());
            listCompSDO.setValue("ERR_DESC", mLppErrListQryResListDTO.getErrDesc());
            listCompSDO.setValue("STAT", mLppErrListQryResListDTO.getStat());
            listCompSDO.setValue("ORIG_PLAT_DATE", mLppErrListQryResListDTO.getOrigPlatDate());
            listCompSDO.setValue("ORIG_PLAT_SEQ", mLppErrListQryResListDTO.getOrigPlatSeq());
            listCompSDO.setValue("TRAN_TP", mLppErrListQryResListDTO.getTranTp());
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

    public List<MLppErrListQryResListDTO> getMLppErrListQryResListDTOList() {
        return mLppErrListQryResListDTOList;
    }

    public void setMLppErrListQryResListDTOList(List<MLppErrListQryResListDTO> mLppErrListQryResListDTOList) {
        this.mLppErrListQryResListDTOList = mLppErrListQryResListDTOList;
    }

}

