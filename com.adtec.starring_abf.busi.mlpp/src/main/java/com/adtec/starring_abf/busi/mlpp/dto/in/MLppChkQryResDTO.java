package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppChkQryResDTO {

    private long recNum;//记录数量

    private List< MLppChkQryResListDTO> mLppChkQryResListDTOList = new ArrayList<MLppChkQryResListDTO>();//对账查询返回列表


    public void toDataPool(){
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("REC_NUM",recNum);


        for(int list = 0;list<mLppChkQryResListDTOList.size();list++){
            MLppChkQryResListDTO mLppChkQryResListDTO = mLppChkQryResListDTOList.get(list);
            CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

            listCompSDO.setValue("BUSI_NO",mLppChkQryResListDTO.getBusiNo());
            listCompSDO.setValue("BUSI_NAME",mLppChkQryResListDTO.getBusiName());
            listCompSDO.setValue("CHK_DATE",mLppChkQryResListDTO.getChkDate());
            listCompSDO.setValue("TASK_NO",mLppChkQryResListDTO.getTaskNo());
            listCompSDO.setValue("TOT_NUM",mLppChkQryResListDTO.getTotNum());
            listCompSDO.setValue("TOT_AMT",mLppChkQryResListDTO.getTotAmt());
            listCompSDO.setValue("CHK_STAT",mLppChkQryResListDTO.getChkStat());
            listCompSDO.setValue("ERR_NUM",mLppChkQryResListDTO.getErrNum());
        }

    }

    public long getRecNum() {
        return recNum;
    }
    public void setRecNum(long recNum){
        this.recNum = recNum;
    }

    public List<MLppChkQryResListDTO> getMLppChkQryResListDTOList(){ 
        return mLppChkQryResListDTOList;
    }
    public void setMLppChkQryResListDTOList(List<MLppChkQryResListDTO> mLppChkQryResListDTOList) {
        this.mLppChkQryResListDTOList = mLppChkQryResListDTOList;
    }

}

