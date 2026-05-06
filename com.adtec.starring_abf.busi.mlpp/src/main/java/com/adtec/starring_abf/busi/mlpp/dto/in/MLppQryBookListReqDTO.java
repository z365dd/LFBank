package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppQryBookListReqDTO {

    private String autoFlg;//自动标志
    private String tranStat;//交易状态
    private String prtStat;//打印状态
    private String busiNo;//业务编号
    private String chnlNo;//渠道号
    private String strDate;//开始日期
    private String endDate;//结束日期
    private String origRespDate;//原响应日期
    private String origRespSeq;//原响应流水
    private String acct;//账号
    private String payNo;//缴费号
    private String brch;//机构
    private String tlrNo;//柜员号
    private String rfndStat;//退汇状态
    private String qryTp;//查询类型
    private String custNo;//客户号
    private String mertTp;//商户类型
    private String stuId;//学号
    private String name;//姓名
    private String stuClass;//班级
    private String oweMonth;//欠费月份（校园缴费使用 账单周期）
    private String openId;//小惠开户id
    private String tranTp;//缴费类型


    public MLppQryBookListReqDTO() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC, dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        autoFlg = CommUtil.trim((String) body.getValue("AUTO_FLG"));
        if (StringTool.isNullOrEmpty(autoFlg)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "自动标志不能为空");
        }
        tranStat = CommUtil.trim((String) body.getValue("TRAN_STAT"));
        if (StringTool.isNullOrEmpty(tranStat)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "交易状态不能为空");
        }
        prtStat = CommUtil.trim((String) body.getValue("PRT_STAT"));
        chnlNo = CommUtil.trim((String) body.getValue("CHNL_NO"));
        String sndChnlNo = SysHeadUtil.getChnlNo();
        if (StringTool.isNullOrEmpty(sndChnlNo)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "发起渠道号不能为空");
        }
        busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
        // 手机银行030和小惠125可以为空，查全部。
        if (StringTool.isNullOrEmpty(busiNo) && !LppsUtils.SJYH_CHNL.equals(sndChnlNo) && !LppsUtils.YXPT_CHNL.equals(sndChnlNo)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "商户编号不能为空");
        }
        origRespDate = CommUtil.trim((String) body.getValue("ORIG_RESP_DATE"));
        origRespSeq = CommUtil.trim((String) body.getValue("ORIG_RESP_SEQ"));
        strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
        if (StringTool.isNullOrEmpty(strDate)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "开始日期不能为空");
        }
        endDate = CommUtil.trim((String) body.getValue("END_DATE"));
        if (StringTool.isNullOrEmpty(endDate)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "结束日期不能为空");
        }
        tranTp = CommUtil.trim((String) body.getValue("TRAN_TP"));
        acct = CommUtil.trim((String) body.getValue("ACCT"));
        payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
        brch = CommUtil.trim((String) body.getValue("BRCH"));
        tlrNo = CommUtil.trim((String) body.getValue("TLR_NO"));
        rfndStat = CommUtil.trim((String) body.getValue("RFND_STAT"));
        qryTp = CommUtil.trim((String) body.getValue("QRY_TP"));
        custNo = CommUtil.trim((String) body.getValue("CUST_NO"));
        mertTp = CommUtil.trim((String) body.getValue("MERT_TP"));
        stuId = CommUtil.trim((String) body.getValue("STU_ID"));
        name = CommUtil.trim((String) body.getValue("NAME"));
        stuClass = CommUtil.trim((String) body.getValue("STU_CLASS"));
        oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
        openId = CommUtil.trim((String) body.getValue("OPEN_ID"));

    }

    public String getAutoFlg() {
        return autoFlg;
    }

    public void setAutoFlg(String autoFlg) {
        this.autoFlg = autoFlg;
    }

    public String getTranStat() {
        return tranStat;
    }

    public void setTranStat(String tranStat) {
        this.tranStat = tranStat;
    }

    public String getPrtStat() {
        return prtStat;
    }

    public void setPrtStat(String prtStat) {
        this.prtStat = prtStat;
    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getChnlNo() {
        return chnlNo;
    }

    public void setChnlNo(String chnlNo) {
        this.chnlNo = chnlNo;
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

    public String getOrigRespDate() {
        return origRespDate;
    }

    public void setOrigRespDate(String origRespDate) {
        this.origRespDate = origRespDate;
    }

    public String getOrigRespSeq() {
        return origRespSeq;
    }

    public void setOrigRespSeq(String origRespSeq) {
        this.origRespSeq = origRespSeq;
    }

    public String getAcct() {
        return acct;
    }

    public void setAcct(String acct) {
        this.acct = acct;
    }

    public String getPayNo() {
        return payNo;
    }

    public void setPayNo(String payNo) {
        this.payNo = payNo;
    }

    public String getBrch() {
        return brch;
    }

    public void setBrch(String brch) {
        this.brch = brch;
    }

    public String getTlrNo() {
        return tlrNo;
    }

    public void setTlrNo(String tlrNo) {
        this.tlrNo = tlrNo;
    }

    public String getRfndStat() {
        return rfndStat;
    }

    public void setRfndStat(String rfndStat) {
        this.rfndStat = rfndStat;
    }

    public String getQryTp() {
        return qryTp;
    }

    public void setQryTp(String qryTp) {
        this.qryTp = qryTp;
    }

    public String getCustNo() {
        return custNo;
    }

    public void setCustNo(String custNo) {
        this.custNo = custNo;
    }

    public String getMertTp() {
        return mertTp;
    }

    public void setMertTp(String mertTp) {
        this.mertTp = mertTp;
    }

    public String getStuId() {
        return stuId;
    }

    public void setStuId(String stuId) {
        this.stuId = stuId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStuClass() {
        return stuClass;
    }

    public void setStuClass(String stuClass) {
        this.stuClass = stuClass;
    }

    public String getOweMonth() {
        return oweMonth;
    }

    public void setOweMonth(String oweMonth) {
        this.oweMonth = oweMonth;
    }

    public String getOpenId() {
        return openId;
    }

    public void setOpenId(String openId) {
        this.openId = openId;
    }

    public String getTranTp() {
        return tranTp;
    }

    public void setTranTp(String tranTp) {
        this.tranTp = tranTp;
    }
}

