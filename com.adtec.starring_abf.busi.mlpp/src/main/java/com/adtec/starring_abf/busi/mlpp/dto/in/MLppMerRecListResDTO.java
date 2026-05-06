package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.ArrayList;
import java.util.List;

public class MLppMerRecListResDTO {

    private long totNum;//总数量
    private double totAmt;//总金额
    private double clrAmt;//清算金额
    private double feeAmt;//手续费金额
    private double dctBankAmt;//本行承担金额
    private double dctMertAmt;//商户补贴金额
    private double batAmt;//批量金额
    private double rfndAmt;//退款金额
    private double mualAmt;//差错补录金额
    private double othAmt;//码牌金额
    private String strDate;//开始日期
    private String endDate;//结束日期
    private long recNum;//记录数量
    private String clrFlg;//清算标志

    private List<MLppMerRecListResListDTO> mLppMerRecListResListDTOList = new ArrayList<MLppMerRecListResListDTO>();//商户入账查询汇总返回列表


    public void toDataPool() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("TOT_NUM", totNum);
        body.setValue("TOT_AMT", totAmt);
        body.setValue("CLR_AMT", clrAmt);
        body.setValue("FEE_AMT", feeAmt);
        body.setValue("DCT_BANK_AMT", dctBankAmt);
        body.setValue("DCT_MERT_AMT", dctMertAmt);
        body.setValue("BAT_AMT", batAmt);
        body.setValue("RFND_AMT", rfndAmt);
        body.setValue("OTH_AMT", othAmt);
        body.setValue("MUAL_AMT", mualAmt);
        body.setValue("STR_DATE", strDate);
        body.setValue("END_DATE", endDate);
        body.setValue("REC_NUM", recNum);
        body.setValue("CLR_FLG", clrFlg);


        for (int list = 0; list < mLppMerRecListResListDTOList.size(); list++) {
            MLppMerRecListResListDTO mLppMerRecListResListDTO = mLppMerRecListResListDTOList.get(list);
            CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

            listCompSDO.setValue("SER", mLppMerRecListResListDTO.getSer());
            listCompSDO.setValue("BUSI_NO", mLppMerRecListResListDTO.getBusiNo());
            listCompSDO.setValue("BUSI_NAME", mLppMerRecListResListDTO.getBusiName());
            listCompSDO.setValue("CLR_DATE", mLppMerRecListResListDTO.getClrDate());
            listCompSDO.setValue("REQ_DATE", mLppMerRecListResListDTO.getReqDate());
            listCompSDO.setValue("PAYEE_ACCT", mLppMerRecListResListDTO.getPayeeAcct());
            listCompSDO.setValue("TOT_NUM", mLppMerRecListResListDTO.getTotNum());
            listCompSDO.setValue("TOT_AMT", mLppMerRecListResListDTO.getTotAmt());
            listCompSDO.setValue("CLR_AMT", mLppMerRecListResListDTO.getClrAmt());
            listCompSDO.setValue("DCT_MERT_AMT", mLppMerRecListResListDTO.getDctMertAmt());
            listCompSDO.setValue("DCT_BANK_AMT", mLppMerRecListResListDTO.getDctBankAmt());
            listCompSDO.setValue("FEE_AMT", mLppMerRecListResListDTO.getFeeAmt());
            listCompSDO.setValue("BAT_AMT", mLppMerRecListResListDTO.getBatAmt());
            listCompSDO.setValue("RFND_AMT", mLppMerRecListResListDTO.getRfndAmt());
            listCompSDO.setValue("OTH_AMT", mLppMerRecListResListDTO.getOthAmt());
            listCompSDO.setValue("MUAL_AMT", mLppMerRecListResListDTO.getMualAmt());
            listCompSDO.setValue("STAT", mLppMerRecListResListDTO.getStat());
        }

    }

    public long getTotNum() {
        return totNum;
    }

    public void setTotNum(long totNum) {
        this.totNum = totNum;
    }

    public double getTotAmt() {
        return totAmt;
    }

    public void setTotAmt(double totAmt) {
        this.totAmt = totAmt;
    }

    public double getClrAmt() {
        return clrAmt;
    }

    public void setClrAmt(double clrAmt) {
        this.clrAmt = clrAmt;
    }

    public double getFeeAmt() {
        return feeAmt;
    }

    public void setFeeAmt(double feeAmt) {
        this.feeAmt = feeAmt;
    }

    public double getDctBankAmt() {
        return dctBankAmt;
    }

    public void setDctBankAmt(double dctBankAmt) {
        this.dctBankAmt = dctBankAmt;
    }

    public double getDctMertAmt() {
        return dctMertAmt;
    }

    public void setDctMertAmt(double dctMertAmt) {
        this.dctMertAmt = dctMertAmt;
    }

    public double getBatAmt() {
        return batAmt;
    }

    public void setBatAmt(double batAmt) {
        this.batAmt = batAmt;
    }

    public double getRfndAmt() {
        return rfndAmt;
    }

    public void setRfndAmt(double rfndAmt) {
        this.rfndAmt = rfndAmt;
    }

    public double getMualAmt() {
        return mualAmt;
    }

    public void setMualAmt(double mualAmt) {
        this.mualAmt = mualAmt;
    }

    public double getOthAmt() {
        return othAmt;
    }

    public void setOthAmt(double othAmt) {
        this.othAmt = othAmt;
    }

    public String getStrDate() {
        return strDate;
    }

    public void setStrDate(String strDate) {
        this.strDate = strDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public List<MLppMerRecListResListDTO> getmLppMerRecListResListDTOList() {
        return mLppMerRecListResListDTOList;
    }

    public void setmLppMerRecListResListDTOList(List<MLppMerRecListResListDTO> mLppMerRecListResListDTOList) {
        this.mLppMerRecListResListDTOList = mLppMerRecListResListDTOList;
    }

    public long getRecNum() {
        return recNum;
    }

    public void setRecNum(long recNum) {
        this.recNum = recNum;
    }

    public String getClrFlg() {
        return clrFlg;
    }

    public void setClrFlg(String clrFlg) {
        this.clrFlg = clrFlg;
    }

    public List<MLppMerRecListResListDTO> getMLppMerRecListResListDTOList() {
        return mLppMerRecListResListDTOList;
    }

    public void setMLppMerRecListResListDTOList(List<MLppMerRecListResListDTO> mLppMerRecListResListDTOList) {
        this.mLppMerRecListResListDTOList = mLppMerRecListResListDTOList;
    }

}

