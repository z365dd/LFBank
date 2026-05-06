package com.adtec.starring_abf.busi.mlpp.pub.buscard.entity;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/*
 * 系统名称: 金融交易云
 * 类名称  : AcctDO
 * 功能说明: 公交卡账户表
 */
public class BusCardAcctDO {

    private static final String TABLE_NAME = "T_BUSCARD_ACCT";

    /*
     * 公交卡状态 00-未激活 10-已激活 20-退卡登记 21-退卡成功 22-退卡失败 23-退卡超时
     * 33-退卡超时
     */
    public static final String STAT_NOT_ACTIVE = "00";
    public static final String STAT_ACTIVE = "10";
    public static final String STAT_RTN_REG = "20";
    public static final String STAT_RTN_SUCC = "21";
    public static final String STAT_RTN_FAIL = "22";
    public static final String STAT_RTN_TIMEOUT = "23";

    // 英才卡， 不需要收取手续费。
    public static final String CARD_KD_FREE_DEPOT = "1";
    public static final String CARD_KD_NOT_FREE_DEPOT = "0";
    public static final String SIGN_STAT_INIT = "00";
    public static final String SIGN_STAT_YES = "10";
    public static final String SIGN_STAT_CAN = "20";

    private String appId;// 应用标识号
    private String acct;// 账号
    private String acctName;// 账户名称
    private String certTp;// 证件类型
    private String certNo;// 证件号码
    private String custNo;// 客户号
    private String openCustBrch;// 开户机构
    private String openCustBrchName;// 开户机构名称

    private String phoneNo;// 手机号码
    private String addr;// 地址
    private String stat;// 状态
    private String efftDate;// 激活日期
    private double depotAmt;// 押金金额
    private String cardTp;// 卡类型
    private String cardKd;// 卡种类、
    private String regDate;// 登记日期

    private String rfndTp;// 退卡原因
    private double rfndAmt;// 退款金额
    private String rfndDate;// 退款日期
    private String rfndSeq;// 退款流水
    private String signStat;// 核心签约状态
    private String signProtNo;// 签约协议号
    private String brch;// 退卡机构
    private String tlrNo;// 退卡柜员
    private String movStat;// 迁移状态
    private String lastUptTime;// 最后更新时间
    private String shortRmrk;// 短备注
    private String midRmrk;// 中备注
    private String longRmrk;// 长备注

    private String payTp;//退款方式 0-现金 1-转账
    private String regTime;//登记时间
    private String reqSeq;//柜面请求流水
    private String othSeq;//请求公交流水

    /*
     * 初始化
     */
    public BusCardAcctDO() {

        appId = "";
        acct = "";
        acctName = "";
        certTp = "";
        certNo = "";
        custNo = "";
        phoneNo = "";
        openCustBrch = "";
        openCustBrchName = "";
        addr = "";
        stat = "";
        efftDate = "";
        depotAmt = 0.00;
        cardTp = "";
        cardKd = "";
        regDate = "";
        rfndTp = "";
        rfndAmt = 0.00;
        rfndDate = "";
        rfndSeq = "";
        signStat = "";
        signProtNo = "";
        brch = "";
        tlrNo = "";
        movStat = "";
        lastUptTime = "";
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
        payTp = "";
        regTime = "";
        reqSeq = "";
        othSeq = "";
    }

    /*
     * 从数据对象构造实例
     */
    public BusCardAcctDO(int idx) {
        appId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].APP_ID");
        acct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT");
        acctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT_NAME");
        certTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_TP");
        certNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_NO");
        custNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CUST_NO");
        phoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PHONE_NO");
        openCustBrch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH");
        openCustBrchName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH_NAME");
        addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
        stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
        efftDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].EFFT_DATE");
        if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DEPOT_AMT")) {
            depotAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DEPOT_AMT");
        }
        cardTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CARD_TP");
        cardKd = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CARD_KD");
        regDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_DATE");
        rfndTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RFND_TP");
        if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT")) {
            rfndAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT");
        }
        rfndDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RFND_DATE");
        rfndSeq = (String) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_SEQ");
        signStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_STAT");
        signProtNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SIGN_PROT_NO");
        brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
        tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
        movStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MOV_STAT");
        lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
        payTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_TP");
        regTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REG_TIME");
        reqSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_SEQ");
        othSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SEQ");
    }

    /*
     * 从map构造实例
     */
    public BusCardAcctDO(Map<String, Object> map) {
        appId = (String) map.get("APP_ID");
        acct = (String) map.get("ACCT");
        acctName = (String) map.get("ACCT_NAME");
        certTp = (String) map.get("CERT_TP");
        certNo = (String) map.get("CERT_NO");
        custNo = (String) map.get("CUST_NO");
        phoneNo = (String) map.get("PHONE_NO");
        openCustBrch = (String) map.get("OPEN_CUST_BRCH");
        openCustBrchName = (String) map.get("OPEN_CUST_BRCH_NAME");
        addr = (String) map.get("ADDR");
        stat = (String) map.get("STAT");
        efftDate = (String) map.get("EFFT_DATE");
        if (map.get("DEPOT_AMT") != null) {
            depotAmt = Double.parseDouble(map.get("DEPOT_AMT").toString());
        }
        cardTp = (String) map.get("CARD_TP");
        cardKd = (String) map.get("CARD_KD");
        regDate = (String) map.get("REG_DATE");
        rfndTp = (String) map.get("RFND_TP");
        if (map.get("RFND_AMT") != null) {
            rfndAmt = Double.parseDouble(map.get("RFND_AMT").toString());
        }
        rfndDate = (String) map.get("RFND_DATE");
        rfndSeq = (String) map.get("RFND_SEQ");
        signStat = (String) map.get("SIGN_STAT");
        signProtNo = (String) map.get("SIGN_PROT_NO");
        brch = (String) map.get("BRCH");
        tlrNo = (String) map.get("TLR_NO");
        movStat = (String) map.get("MOV_STAT");
        lastUptTime = (String) map.get("LAST_UPT_TIME");
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");
        payTp = (String) map.get("PAY_TP");
        regTime = (String) map.get("REG_TIME");
        reqSeq = (String) map.get("REQ_SEQ");
        othSeq = (String) map.get("OTH_SEQ");

    }

    /*
     * 从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].APP_ID", CommUtil.trim(appId));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT", CommUtil.trim(acct));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT_NAME", CommUtil.trim(acctName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_TP", CommUtil.trim(certTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_NO", CommUtil.trim(certNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CUST_NO", CommUtil.trim(custNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PHONE_NO", CommUtil.trim(phoneNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH", CommUtil.trim(openCustBrch));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].OPEN_CUST_BRCH_NAME", CommUtil.trim(openCustBrchName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].EFFT_DATE", CommUtil.trim(efftDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].DEPOT_AMT", depotAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CARD_TP", CommUtil.trim(cardTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CARD_KD", CommUtil.trim(cardKd));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_DATE", CommUtil.trim(regDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_TP", CommUtil.trim(rfndTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_AMT", rfndAmt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_DATE", CommUtil.trim(rfndDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_SEQ", rfndSeq);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_STAT", CommUtil.trim(signStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SIGN_PROT_NO", CommUtil.trim(signProtNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MOV_STAT", CommUtil.trim(movStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_TP", CommUtil.trim(payTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].REG_TIME", CommUtil.trim(regTime));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_SEQ", CommUtil.trim(reqSeq));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));


    }

    @Override
    public String toString() {
        return "BusCardAcctDO [appId=" + appId + ", acct=" + acct + ", acctName=" + acctName + ", certTp=" + certTp
                + ", certNo=" + certNo + ", custNo=" + custNo + ", openCustBrch=" + openCustBrch + ", openCustBrchName="
                + openCustBrchName + ", phoneNo=" + phoneNo + ", addr=" + addr + ", stat=" + stat + ", efftDate="
                + efftDate + ", depotAmt=" + depotAmt + ", cardTp=" + cardTp + ", cardKd=" + cardKd + ", regDate="
                + regDate + ", rfndTp=" + rfndTp + ", rfndAmt=" + rfndAmt + ", rfndDate=" + rfndDate + ", rfndSeq="
                + rfndSeq + ", signStat=" + signStat + ", signProtNo=" + signProtNo + ", brch=" + brch + ", tlrNo="
                + tlrNo + ", movStat=" + movStat + ", lastUptTime=" + lastUptTime + ", shortRmrk=" + shortRmrk
                + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ",payTp=" + payTp + ",regTime=" + regTime
                + ",reqSeq=" + reqSeq + ",othSeq=" + othSeq + "]";
    }

    public String getOpenCustBrch() {
        return openCustBrch;
    }

    public void setOpenCustBrch(String openCustBrch) {
        this.openCustBrch = openCustBrch;
    }

    public String getOpenCustBrchName() {
        return openCustBrchName;
    }

    public void setOpenCustBrchName(String openCustBrchName) {
        this.openCustBrchName = openCustBrchName;
    }

    public String getRegDate() {
        return regDate;
    }

    public void setRegDate(String regDate) {
        this.regDate = regDate;
    }

    public String getCardKd() {
        return cardKd;
    }

    public void setCardKd(String cardKd) {
        this.cardKd = cardKd;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAcct() {
        return acct;
    }

    public void setAcct(String acct) {
        this.acct = acct;
    }

    public String getAcctName() {
        return acctName;
    }

    public void setAcctName(String acctName) {
        this.acctName = acctName;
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

    public String getCustNo() {
        return custNo;
    }

    public void setCustNo(String custNo) {
        this.custNo = custNo;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getAddr() {
        return addr;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public String getEfftDate() {
        return efftDate;
    }

    public void setEfftDate(String efftDate) {
        this.efftDate = efftDate;
    }

    public double getDepotAmt() {
        return depotAmt;
    }

    public void setDepotAmt(double depotAmt) {
        this.depotAmt = depotAmt;
    }

    public String getCardTp() {
        return cardTp;
    }

    public void setCardTp(String cardTp) {
        this.cardTp = cardTp;
    }

    public String getRfndTp() {
        return rfndTp;
    }

    public void setRfndTp(String rfndTp) {
        this.rfndTp = rfndTp;
    }

    public double getRfndAmt() {
        return rfndAmt;
    }

    public void setRfndAmt(double rfndAmt) {
        this.rfndAmt = rfndAmt;
    }

    public String getRfndDate() {
        return rfndDate;
    }

    public void setRfndDate(String rfndDate) {
        this.rfndDate = rfndDate;
    }

    public String getRfndSeq() {
        return rfndSeq;
    }

    public void setRfndSeq(String rfndSeq) {
        this.rfndSeq = rfndSeq;
    }

    public String getSignStat() {
        return signStat;
    }

    public void setSignStat(String signStat) {
        this.signStat = signStat;
    }

    public String getSignProtNo() {
        return signProtNo;
    }

    public void setSignProtNo(String signProtNo) {
        this.signProtNo = signProtNo;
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

    public String getMovStat() {
        return movStat;
    }

    public void setMovStat(String movStat) {
        this.movStat = movStat;
    }

    public String getLastUptTime() {
        return lastUptTime;
    }

    public void setLastUptTime(String lastUptTime) {
        this.lastUptTime = lastUptTime;
    }

    public String getShortRmrk() {
        return shortRmrk;
    }

    public void setShortRmrk(String shortRmrk) {
        this.shortRmrk = shortRmrk;
    }

    public String getMidRmrk() {
        return midRmrk;
    }

    public void setMidRmrk(String midRmrk) {
        this.midRmrk = midRmrk;
    }

    public String getLongRmrk() {
        return longRmrk;
    }

    public void setLongRmrk(String longRmrk) {
        this.longRmrk = longRmrk;
    }

    public String getPayTp() {
        return payTp;
    }

    public void setPayTp(String payTp) {
        this.payTp = payTp;
    }

    public String getRegTime() {
        return regTime;
    }

    public void setRegTime(String regTime) {
        this.regTime = regTime;
    }

    public String getReqSeq() {
        return reqSeq;
    }

    public void setReqSeq(String reqSeq) {
        this.reqSeq = reqSeq;
    }

    public String getOthSeq() {
        return othSeq;
    }

    public void setOthSeq(String othSeq) {
        this.othSeq = othSeq;
    }
}
