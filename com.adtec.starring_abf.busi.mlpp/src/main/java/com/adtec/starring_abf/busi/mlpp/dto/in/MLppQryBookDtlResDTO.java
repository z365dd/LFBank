package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppQryBookDtlResDTO {

    private String platDate;// 平台日期
    private String platSeq;// 平台流水
    private String reqDate;// 请求日期
    private String reqSeq;// 请求流水
    private String reqTime;// 请求时间
    private String respDate;// 响应日期
    private String respSeq;// 响应流水
    private String tranTp;// 交易类型
    private String tranCode;// 交易代码
    private String tranStat;// 交易状态
    private String dctFlg;// 优惠标志
    private String dctDate;// 优惠日期
    private String dctSeq;// 优惠流水
    private String dctStat;// 优惠状态
    private String hostDate;// 核心日期
    private String hostSeq;// 核心流水
    private String hostStat;// 核心状态
    private String othDate;// 第三方日期
    private String othSeq;// 第三方流水
    private String othStat;// 第三方状态
    private String chnlNo;// 渠道号
    private String legaNo;// 法人号
    private String busiNo;// 业务编号
    private String busiName;// 业务名称
    private String entrNo;// 单位编号
    private String entrName;// 单位名称
    private String termNo;// 终端号
    private String tlrNo;// 柜员号
    private String brch;// 机构
    private String authTlrNo;// 授权柜员号
    private String authBrch;// 授权机构
    private String insptTlrNo;// 复核柜员号
    private String insptBrch;// 复核机构
    private String recvSndFlg;// 来往标志
    private String retCode;// 返回代码
    private String retMsg;// 返回信息
    private double amt;// 金额
    private double lateFeeAmt;// 滞纳金金额
    private double feeAmt;// 手续费金额
    private double dctAmt;// 优惠金额
    private double totAmt;// 总金额
    private double prctlAmt;// 实际金额
    private String rfndStat;// 退汇状态
    private double rfndAmt;// 退款金额
    private String payTp;// 支付类型
    private String curr;// 币种
    private String cashRemFlg;// 钞汇标志
    private String payAcct;// 付款账号
    private String payAcctName;// 付款账户名称
    private String payeeAcct;// 收款账号
    private String payeeAcctName;// 收款账户名称
    private String wdrMeth;// 支取方式
    private String vchTp;// 凭证类型
    private String vchNo;// 凭证号
    private String vchDate;// 凭证日期
    private String certTp;// 证件类型
    private String certNo;// 证件号码
    private String sumCode;// 摘要代码
    private String sumDesc;// 摘要描述
    private String prtStat;// 打印状态
    private String payNo;// 缴费号
    private String name;// 名称
    private String oweMonth;// 欠费月份
    private String addr;// 地址
    private String ctctPhoneNo;// 联系手机号
    private String billNo;// 支票号
    private String openCustBrch;//开客户机构
    private String payDate;// 缴费日期
    private String msgClob;// 报文CLOB

    private List<MLppQryBookDtlResDctListDTO> mLppQryBookDtlResDctListDTOList = new ArrayList<MLppQryBookDtlResDctListDTO>();// 优惠列表
    private List<MLppQryBookListResBookListSubListDTO> mLppQryBookDtlResSubListDTOList = new ArrayList<>();

    public void toDataPool() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
                dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO body = ElemUtil.getRootSDO(outElemName);

        body.setValue("PLAT_DATE", platDate);
        body.setValue("PLAT_SEQ", platSeq);
        body.setValue("REQ_DATE", reqDate);
        body.setValue("REQ_SEQ", reqSeq);
        body.setValue("REQ_TIME", reqTime);
        body.setValue("RESP_DATE", respDate);
        body.setValue("RESP_SEQ", respSeq);
        body.setValue("TRAN_TP", tranTp);
        body.setValue("TRAN_CODE", tranCode);
        body.setValue("TRAN_STAT", tranStat);
        body.setValue("DCT_FLG", dctFlg);
        body.setValue("DCT_DATE", dctDate);
        body.setValue("DCT_SEQ", dctSeq);
        body.setValue("DCT_STAT", dctStat);
        body.setValue("HOST_DATE", hostDate);
        body.setValue("HOST_SEQ", hostSeq);
        body.setValue("HOST_STAT", hostStat);
        body.setValue("OTH_DATE", othDate);
        body.setValue("OTH_SEQ", othSeq);
        body.setValue("OTH_STAT", othStat);
        body.setValue("CHNL_NO", chnlNo);
        body.setValue("LEGA_NO", legaNo);
        body.setValue("BUSI_NO", busiNo);
        body.setValue("BUSI_NAME", busiName);
        body.setValue("ENTR_NO", entrNo);
        body.setValue("ENTR_NAME", entrName);
        body.setValue("TERM_NO", termNo);
        body.setValue("TLR_NO", tlrNo);
        body.setValue("BRCH", brch);
        body.setValue("AUTH_TLR_NO", authTlrNo);
        body.setValue("AUTH_BRCH", authBrch);
        body.setValue("INSPT_TLR_NO", insptTlrNo);
        body.setValue("INSPT_BRCH", insptBrch);
        body.setValue("RECV_SND_FLG", recvSndFlg);
        body.setValue("RET_CODE", retCode);
        body.setValue("RET_MSG", retMsg);
        body.setValue("AMT", amt);
        body.setValue("LATE_FEE_AMT", lateFeeAmt);
        body.setValue("FEE_AMT", feeAmt);
        body.setValue("DCT_AMT", dctAmt);
        body.setValue("TOT_AMT", totAmt);
        body.setValue("PRCTL_AMT", prctlAmt);
        body.setValue("RFND_STAT", rfndStat);
        body.setValue("RFND_AMT", rfndAmt);
        body.setValue("PAY_TP", payTp);
        body.setValue("CURR", curr);
        body.setValue("CASH_REM_FLG", cashRemFlg);
        body.setValue("PAY_ACCT", payAcct);
        body.setValue("PAY_ACCT_NAME", payAcctName);
        body.setValue("PAYEE_ACCT", payeeAcct);
        body.setValue("PAYEE_ACCT_NAME", payeeAcctName);
        body.setValue("WDR_METH", wdrMeth);
        body.setValue("VCH_TP", vchTp);
        body.setValue("VCH_NO", vchNo);
        body.setValue("VCH_DATE", vchDate);
        body.setValue("CERT_TP", certTp);
        body.setValue("CERT_NO", certNo);
        body.setValue("SUM_CODE", sumCode);
        body.setValue("SUM_DESC", sumDesc);
        body.setValue("PRT_STAT", prtStat);
        body.setValue("PAY_NO", payNo);
        body.setValue("NAME", name);
        body.setValue("OWE_MONTH", oweMonth);
        body.setValue("ADDR", addr);
        body.setValue("CTCT_PHONE_NO", ctctPhoneNo);
        body.setValue("BILL_NO", billNo);
        body.setValue("PAY_DATE", payDate);
        body.setValue("MSG_CLOB", msgClob);
        body.setValue("OPEN_CUST_BRCH", openCustBrch);

        for (int dctList = 0; dctList < mLppQryBookDtlResDctListDTOList.size(); dctList++) {
            MLppQryBookDtlResDctListDTO mLppQryBookDtlResDctListDTO = mLppQryBookDtlResDctListDTOList.get(dctList);
            CompSDO dctListCompSDO = (CompSDO) body.getValue("DCT_LIST", dctList);

            dctListCompSDO.setValue("DCT_ID", mLppQryBookDtlResDctListDTO.getDctId());
            dctListCompSDO.setValue("DCT_NAME", mLppQryBookDtlResDctListDTO.getDctName());
            dctListCompSDO.setValue("DCT_TP", mLppQryBookDtlResDctListDTO.getDctTp());
            dctListCompSDO.setValue("DCT_SUB_TP", mLppQryBookDtlResDctListDTO.getDctSubTp());
            dctListCompSDO.setValue("DCT_QTA", mLppQryBookDtlResDctListDTO.getDctQta());
            dctListCompSDO.setValue("DCT_AMT", mLppQryBookDtlResDctListDTO.getDctAmt());
            dctListCompSDO.setValue("DCT_BANK_AMT", mLppQryBookDtlResDctListDTO.getDctBankAmt());
            dctListCompSDO.setValue("DCT_MERT_AMT", mLppQryBookDtlResDctListDTO.getDctMertAmt());
            dctListCompSDO.setValue("DCT_FEE_TP", mLppQryBookDtlResDctListDTO.getDctFeeTP());
            dctListCompSDO.setValue("DCT_BANK_PART", mLppQryBookDtlResDctListDTO.getDctBankPart());
            dctListCompSDO.setValue("DCT_MERT_PART", mLppQryBookDtlResDctListDTO.getDctMertPart());
            dctListCompSDO.setValue("DCT_DESC", mLppQryBookDtlResDctListDTO.getDctDesc());
            dctListCompSDO.setValue("DCT_BANK_ACCT", mLppQryBookDtlResDctListDTO.getDctBankAcct());
            dctListCompSDO.setValue("DCT_BANK_BRCH", mLppQryBookDtlResDctListDTO.getDctBankBrch());
            dctListCompSDO.setValue("DCT_MERT_ACCT", mLppQryBookDtlResDctListDTO.getDctMertAcct());
            dctListCompSDO.setValue("DCT_BANK_ACCT_NAME", mLppQryBookDtlResDctListDTO.getDctBankAcctName());
            dctListCompSDO.setValue("DCT_MERT_BRCH", mLppQryBookDtlResDctListDTO.getDctMertBrch());
            dctListCompSDO.setValue("DCT_MERT_BRCH_NAME", mLppQryBookDtlResDctListDTO.getDctMertBrchName());
            dctListCompSDO.setValue("DCT_SHARE_TP", mLppQryBookDtlResDctListDTO.getDctShareTp());
        }

        for (int subList = 0; subList < mLppQryBookDtlResSubListDTOList.size(); subList++) {
            MLppQryBookListResBookListSubListDTO mLppQryBookListResBookListSubListDTO = mLppQryBookDtlResSubListDTOList.get(subList);
            CompSDO subListCompSDO = (CompSDO) body.getValue("SUB_LIST", subList);
            subListCompSDO.setValue("SUB_SER", mLppQryBookListResBookListSubListDTO.getSubSer());
            subListCompSDO.setValue("PROJ_NAME", mLppQryBookListResBookListSubListDTO.getProjName());
            subListCompSDO.setValue("OWE_MONTH", mLppQryBookListResBookListSubListDTO.getOweMonth());
            subListCompSDO.setValue("TOT_AMT", mLppQryBookListResBookListSubListDTO.getTotAmt());
            subListCompSDO.setValue("DCT_AMT", mLppQryBookListResBookListSubListDTO.getDctAmt());
        }

    }

    public String getPlatDate() {
        return platDate;
    }

    public void setPlatDate(String platDate) {
        this.platDate = platDate;
    }

    public String getPlatSeq() {
        return platSeq;
    }

    public void setPlatSeq(String platSeq) {
        this.platSeq = platSeq;
    }

    public String getReqDate() {
        return reqDate;
    }

    public void setReqDate(String reqDate) {
        this.reqDate = reqDate;
    }

    public String getReqSeq() {
        return reqSeq;
    }

    public void setReqSeq(String reqSeq) {
        this.reqSeq = reqSeq;
    }

    public String getReqTime() {
        return reqTime;
    }

    public void setReqTime(String reqTime) {
        this.reqTime = reqTime;
    }

    public String getRespDate() {
        return respDate;
    }

    public void setRespDate(String respDate) {
        this.respDate = respDate;
    }

    public String getRespSeq() {
        return respSeq;
    }

    public void setRespSeq(String respSeq) {
        this.respSeq = respSeq;
    }

    public String getTranTp() {
        return tranTp;
    }

    public void setTranTp(String tranTp) {
        this.tranTp = tranTp;
    }

    public String getTranCode() {
        return tranCode;
    }

    public void setTranCode(String tranCode) {
        this.tranCode = tranCode;
    }

    public String getTranStat() {
        return tranStat;
    }

    public void setTranStat(String tranStat) {
        this.tranStat = tranStat;
    }

    public String getDctFlg() {
        return dctFlg;
    }

    public void setDctFlg(String dctFlg) {
        this.dctFlg = dctFlg;
    }

    public String getDctDate() {
        return dctDate;
    }

    public void setDctDate(String dctDate) {
        this.dctDate = dctDate;
    }

    public String getDctSeq() {
        return dctSeq;
    }

    public void setDctSeq(String dctSeq) {
        this.dctSeq = dctSeq;
    }

    public String getDctStat() {
        return dctStat;
    }

    public void setDctStat(String dctStat) {
        this.dctStat = dctStat;
    }

    public String getHostDate() {
        return hostDate;
    }

    public void setHostDate(String hostDate) {
        this.hostDate = hostDate;
    }

    public String getHostSeq() {
        return hostSeq;
    }

    public void setHostSeq(String hostSeq) {
        this.hostSeq = hostSeq;
    }

    public String getHostStat() {
        return hostStat;
    }

    public void setHostStat(String hostStat) {
        this.hostStat = hostStat;
    }

    public String getOthDate() {
        return othDate;
    }

    public void setOthDate(String othDate) {
        this.othDate = othDate;
    }

    public String getOthSeq() {
        return othSeq;
    }

    public void setOthSeq(String othSeq) {
        this.othSeq = othSeq;
    }

    public String getOthStat() {
        return othStat;
    }

    public void setOthStat(String othStat) {
        this.othStat = othStat;
    }

    public String getChnlNo() {
        return chnlNo;
    }

    public void setChnlNo(String chnlNo) {
        this.chnlNo = chnlNo;
    }

    public String getLegaNo() {
        return legaNo;
    }

    public void setLegaNo(String legaNo) {
        this.legaNo = legaNo;
    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getBusiName() {
        return busiName;
    }

    public void setBusiName(String busiName) {
        this.busiName = busiName;
    }

    public String getEntrNo() {
        return entrNo;
    }

    public void setEntrNo(String entrNo) {
        this.entrNo = entrNo;
    }

    public String getEntrName() {
        return entrName;
    }

    public void setEntrName(String entrName) {
        this.entrName = entrName;
    }

    public String getTermNo() {
        return termNo;
    }

    public void setTermNo(String termNo) {
        this.termNo = termNo;
    }

    public String getTlrNo() {
        return tlrNo;
    }

    public void setTlrNo(String tlrNo) {
        this.tlrNo = tlrNo;
    }

    public String getBrch() {
        return brch;
    }

    public void setBrch(String brch) {
        this.brch = brch;
    }

    public String getAuthTlrNo() {
        return authTlrNo;
    }

    public void setAuthTlrNo(String authTlrNo) {
        this.authTlrNo = authTlrNo;
    }

    public String getAuthBrch() {
        return authBrch;
    }

    public void setAuthBrch(String authBrch) {
        this.authBrch = authBrch;
    }

    public String getInsptTlrNo() {
        return insptTlrNo;
    }

    public void setInsptTlrNo(String insptTlrNo) {
        this.insptTlrNo = insptTlrNo;
    }

    public String getInsptBrch() {
        return insptBrch;
    }

    public void setInsptBrch(String insptBrch) {
        this.insptBrch = insptBrch;
    }

    public String getRecvSndFlg() {
        return recvSndFlg;
    }

    public void setRecvSndFlg(String recvSndFlg) {
        this.recvSndFlg = recvSndFlg;
    }

    public String getRetCode() {
        return retCode;
    }

    public void setRetCode(String retCode) {
        this.retCode = retCode;
    }

    public String getRetMsg() {
        return retMsg;
    }

    public void setRetMsg(String retMsg) {
        this.retMsg = retMsg;
    }

    public double getAmt() {
        return amt;
    }

    public void setAmt(double amt) {
        this.amt = amt;
    }

    public double getLateFeeAmt() {
        return lateFeeAmt;
    }

    public void setLateFeeAmt(double lateFeeAmt) {
        this.lateFeeAmt = lateFeeAmt;
    }

    public double getFeeAmt() {
        return feeAmt;
    }

    public void setFeeAmt(double feeAmt) {
        this.feeAmt = feeAmt;
    }

    public double getDctAmt() {
        return dctAmt;
    }

    public void setDctAmt(double dctAmt) {
        this.dctAmt = dctAmt;
    }

    public double getTotAmt() {
        return totAmt;
    }

    public void setTotAmt(double totAmt) {
        this.totAmt = totAmt;
    }

    public double getPrctlAmt() {
        return prctlAmt;
    }

    public void setPrctlAmt(double prctlAmt) {
        this.prctlAmt = prctlAmt;
    }

    public String getRfndStat() {
        return rfndStat;
    }

    public void setRfndStat(String rfndStat) {
        this.rfndStat = rfndStat;
    }

    public double getRfndAmt() {
        return rfndAmt;
    }

    public void setRfndAmt(double rfndAmt) {
        this.rfndAmt = rfndAmt;
    }

    public String getPayTp() {
        return payTp;
    }

    public void setPayTp(String payTp) {
        this.payTp = payTp;
    }

    public String getCurr() {
        return curr;
    }

    public void setCurr(String curr) {
        this.curr = curr;
    }

    public String getCashRemFlg() {
        return cashRemFlg;
    }

    public void setCashRemFlg(String cashRemFlg) {
        this.cashRemFlg = cashRemFlg;
    }

    public String getPayAcct() {
        return payAcct;
    }

    public void setPayAcct(String payAcct) {
        this.payAcct = payAcct;
    }

    public String getPayAcctName() {
        return payAcctName;
    }

    public void setPayAcctName(String payAcctName) {
        this.payAcctName = payAcctName;
    }

    public String getPayeeAcct() {
        return payeeAcct;
    }

    public void setPayeeAcct(String payeeAcct) {
        this.payeeAcct = payeeAcct;
    }

    public String getPayeeAcctName() {
        return payeeAcctName;
    }

    public void setPayeeAcctName(String payeeAcctName) {
        this.payeeAcctName = payeeAcctName;
    }

    public String getWdrMeth() {
        return wdrMeth;
    }

    public void setWdrMeth(String wdrMeth) {
        this.wdrMeth = wdrMeth;
    }

    public String getVchTp() {
        return vchTp;
    }

    public void setVchTp(String vchTp) {
        this.vchTp = vchTp;
    }

    public String getVchNo() {
        return vchNo;
    }

    public void setVchNo(String vchNo) {
        this.vchNo = vchNo;
    }

    public String getVchDate() {
        return vchDate;
    }

    public void setVchDate(String vchDate) {
        this.vchDate = vchDate;
    }

    public String getCertTp() {
        return certTp;
    }

    public void setCertTp(String certTp) {
        this.certTp = certTp;
    }

    public String getCertNo() {
        return certNo;
    }

    public void setCertNo(String certNo) {
        this.certNo = certNo;
    }

    public String getSumCode() {
        return sumCode;
    }

    public void setSumCode(String sumCode) {
        this.sumCode = sumCode;
    }

    public String getSumDesc() {
        return sumDesc;
    }

    public void setSumDesc(String sumDesc) {
        this.sumDesc = sumDesc;
    }

    public String getPrtStat() {
        return prtStat;
    }

    public void setPrtStat(String prtStat) {
        this.prtStat = prtStat;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOweMonth() {
        return oweMonth;
    }

    public void setOweMonth(String oweMonth) {
        this.oweMonth = oweMonth;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public String getCtctPhoneNo() {
        return ctctPhoneNo;
    }

    public void setCtctPhoneNo(String ctctPhoneNo) {
        this.ctctPhoneNo = ctctPhoneNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getPayDate() {
        return payDate;
    }

    public void setPayDate(String payDate) {
        this.payDate = payDate;
    }

    public String getMsgClob() {
        return msgClob;
    }

    public void setMsgClob(String msgClob) {
        this.msgClob = msgClob;
    }

    public String getOpenCustBrch() {
        return openCustBrch;
    }

    public void setOpenCustBrch(String openCustBrch) {
        this.openCustBrch = openCustBrch;
    }

    public List<MLppQryBookDtlResDctListDTO> getMLppQryBookDtlResDctListDTOList() {
        return mLppQryBookDtlResDctListDTOList;
    }

    public void setMLppQryBookDtlResDctListDTOList(List<MLppQryBookDtlResDctListDTO> mLppQryBookDtlResDctListDTOList) {
        this.mLppQryBookDtlResDctListDTOList = mLppQryBookDtlResDctListDTOList;
    }

    public List<MLppQryBookListResBookListSubListDTO> getmLppQryBookDtlResSubListDTOList() {
        return mLppQryBookDtlResSubListDTOList;
    }

    public void setmLppQryBookDtlResSubListDTOList(List<MLppQryBookListResBookListSubListDTO> mLppQryBookDtlResSubListDTOList) {
        this.mLppQryBookDtlResSubListDTOList = mLppQryBookDtlResSubListDTOList;
    }
}
