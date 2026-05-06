package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppMerRecDtlResDTO {

    private long recNum;//记录数量

    private List< MLppMerRecDtlResListDTO> mLppMerRecDtlResListDTOList = new ArrayList<MLppMerRecDtlResListDTO>();//商户入账查询明细返回列表


    public void toDataPool(){
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("REC_NUM",recNum);


        for(int list = 0;list<mLppMerRecDtlResListDTOList.size();list++){
            MLppMerRecDtlResListDTO mLppMerRecDtlResListDTO = mLppMerRecDtlResListDTOList.get(list);
            CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

            listCompSDO.setValue("BUSI_NO",mLppMerRecDtlResListDTO.getBusiNo());
            listCompSDO.setValue("BUSI_NAME",mLppMerRecDtlResListDTO.getBusiName());
            listCompSDO.setValue("CLR_DATE",mLppMerRecDtlResListDTO.getClrDate());
            listCompSDO.setValue("CHNL_NO",mLppMerRecDtlResListDTO.getChnlNo());
            listCompSDO.setValue("PAY_TP",mLppMerRecDtlResListDTO.getPayTp());
            listCompSDO.setValue("TOT_NUM",mLppMerRecDtlResListDTO.getTotNum());
            listCompSDO.setValue("TOT_AMT",mLppMerRecDtlResListDTO.getTotAmt());
            listCompSDO.setValue("CLR_AMT",mLppMerRecDtlResListDTO.getClrAmt());
            listCompSDO.setValue("DCT_MERT_AMT",mLppMerRecDtlResListDTO.getDctMertAmt());
            listCompSDO.setValue("DCT_BANK_AMT",mLppMerRecDtlResListDTO.getDctBankAmt());
            listCompSDO.setValue("FEE_AMT",mLppMerRecDtlResListDTO.getFeeAmt());
            listCompSDO.setValue("BAT_AMT",mLppMerRecDtlResListDTO.getBatAmt());
            listCompSDO.setValue("DCT_AMT",mLppMerRecDtlResListDTO.getDctAmt());
        }

    }

    public long getRecNum() {
        return recNum;
    }
    public void setRecNum(long recNum){
        this.recNum = recNum;
    }

    public List<MLppMerRecDtlResListDTO> getMLppMerRecDtlResListDTOList(){ 
        return mLppMerRecDtlResListDTOList;
    }
    public void setMLppMerRecDtlResListDTOList(List<MLppMerRecDtlResListDTO> mLppMerRecDtlResListDTOList) {
        this.mLppMerRecDtlResListDTOList = mLppMerRecDtlResListDTOList;
    }

}

