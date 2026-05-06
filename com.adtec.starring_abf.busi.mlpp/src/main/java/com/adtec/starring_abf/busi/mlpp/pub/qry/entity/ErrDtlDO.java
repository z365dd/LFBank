package com.adtec.starring_abf.busi.mlpp.pub.qry.entity;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

import java.util.Map;

/*
 * 系统名称: 金融交易云
 * 类名称  : ErrDtlDO
 * 功能说明: 差错明细表
 */
public class ErrDtlDO {

    private static final String TABLE_NAME = "T_MLPP_ERR_DTL";

    private String clrDate;//清算日期
    private String busiNo;//业务编号
    private String busiName;//业务名称
    private String origPlatDate;//原平台日期
    private String origPlatSeq;//原平台流水
    private String tabName;//表名称
    private String roundNo;//场次号
    private String stat;//状态
    private String errDesc;//差错描述
    private String errGrpStat;//差错组状态
    private String errTp;//差错类型
    private String errProcTp;//差错处理类型
    private String chnlNo;//渠道号
    private String payNo;//缴费号
    private String name;//名称
    private String oweMonth;//欠费月份
    private String addr;//地址
    private String payTp;//支付类型
    private double amt;//金额
    private String acct;//账号
    private String payBillNo;//缴费账单编号
    private String tfOutAcct;//转出账号
    private String tfOutAcctName;//转出账户名称
    private String tfOutBank;//转出行号
    private String tfInAcct;//转入账号
    private String tfInAcctName;//转入账户名称
    private String tfInBank;//转入行号
    private String reqHostDate;//请求主机日期
    private String reqHostSeq;//请求主机流水
    private String othDate;//第三方日期
    private String othSeq;//第三方流水
    private String tlrNo;//柜员号
    private String brch;//机构
    private String ruleId;//规则ID
    private String lockStat;//锁定状态
    private long procNum;//处理数量
    private String lastUptTime;//最后更新时间
    private String retCode;//返回代码
    private String retMsg;//返回信息
    private String compNo;//组件号
    private String shortRmrk;//短备注
    private String midRmrk;//中备注
    private String longRmrk;//长备注
    private String dac;//DAC


    /*
     *初始化
     */
    public ErrDtlDO() {

        clrDate = "";
        busiNo = "";
        busiName = "";
        origPlatDate = "";
        origPlatSeq = "";
        tabName = "";
        roundNo = "";
        stat = "";
        errDesc = "";
        errGrpStat = "";
        errTp = "";
        errProcTp = "";
        chnlNo = "";
        payNo = "";
        name = "";
        oweMonth = "";
        addr = "";
        payTp = "";
        amt = 0.00;
        acct = "";
        payBillNo = "";
        tfOutAcct = "";
        tfOutAcctName = "";
        tfOutBank = "";
        tfInAcct = "";
        tfInAcctName = "";
        tfInBank = "";
        reqHostDate = "";
        reqHostSeq = "";
        othDate = "";
        othSeq = "";
        tlrNo = "";
        brch = "";
        ruleId = "";
        lockStat = "";
        procNum = 0;
        lastUptTime = "";
        retCode = "";
        retMsg = "";
        compNo = "";
        shortRmrk = "";
        midRmrk = "";
        longRmrk = "";
        dac = "";
    }


    /*
     *从数据对象构造实例
     */
    public ErrDtlDO(int idx) {
        clrDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_DATE");
        busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
        busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
        origPlatDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORIG_PLAT_DATE");
        origPlatSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ORIG_PLAT_SEQ");
        tabName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TAB_NAME");
        roundNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ROUND_NO");
        stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
        errDesc = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_DESC");
        errGrpStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_GRP_STAT");
        errTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_TP");
        errProcTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ERR_PROC_TP");
        chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
        payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
        name = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NAME");
        oweMonth = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OWE_MONTH");
        addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
        payTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_TP");
        if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT")) {
            amt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].AMT");
        }
        acct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ACCT");
        payBillNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_BILL_NO");
        tfOutAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TF_OUT_ACCT");
        tfOutAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TF_OUT_ACCT_NAME");
        tfOutBank = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TF_OUT_BANK");
        tfInAcct = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TF_IN_ACCT");
        tfInAcctName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TF_IN_ACCT_NAME");
        tfInBank = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TF_IN_BANK");
        reqHostDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE");
        reqHostSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ");
        othDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_DATE");
        othSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_SEQ");
        tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
        brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
        ruleId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RULE_ID");
        lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
        if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
            procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
        }
        lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
        retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
        retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
        compNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].COMP_NO");
        shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
        midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
        longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
        dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
    }


    /*
     *从map构造实例
     */
    public ErrDtlDO(Map<String, Object> map) {
        clrDate = (String) map.get("CLR_DATE");
        busiNo = (String) map.get("BUSI_NO");
        busiName = (String) map.get("BUSI_NAME");
        origPlatDate = (String) map.get("ORIG_PLAT_DATE");
        origPlatSeq = (String) map.get("ORIG_PLAT_SEQ");
        tabName = (String) map.get("TAB_NAME");
        roundNo = (String) map.get("ROUND_NO");
        stat = (String) map.get("STAT");
        errDesc = (String) map.get("ERR_DESC");
        errGrpStat = (String) map.get("ERR_GRP_STAT");
        errTp = (String) map.get("ERR_TP");
        errProcTp = (String) map.get("ERR_PROC_TP");
        chnlNo = (String) map.get("CHNL_NO");
        payNo = (String) map.get("PAY_NO");
        name = (String) map.get("NAME");
        oweMonth = (String) map.get("OWE_MONTH");
        addr = (String) map.get("ADDR");
        payTp = (String) map.get("PAY_TP");
        if (map.get("AMT") != null) {
            amt = Double.parseDouble(map.get("AMT").toString());
        }
        acct = (String) map.get("ACCT");
        payBillNo = (String) map.get("PAY_BILL_NO");
        tfOutAcct = (String) map.get("TF_OUT_ACCT");
        tfOutAcctName = (String) map.get("TF_OUT_ACCT_NAME");
        tfOutBank = (String) map.get("TF_OUT_BANK");
        tfInAcct = (String) map.get("TF_IN_ACCT");
        tfInAcctName = (String) map.get("TF_IN_ACCT_NAME");
        tfInBank = (String) map.get("TF_IN_BANK");
        reqHostDate = (String) map.get("REQ_HOST_DATE");
        reqHostSeq = (String) map.get("REQ_HOST_SEQ");
        othDate = (String) map.get("OTH_DATE");
        othSeq = (String) map.get("OTH_SEQ");
        tlrNo = (String) map.get("TLR_NO");
        brch = (String) map.get("BRCH");
        ruleId = (String) map.get("RULE_ID");
        lockStat = (String) map.get("LOCK_STAT");
        if (map.get("PROC_NUM") != null) {
            procNum = Long.parseLong(map.get("PROC_NUM").toString());
        }
        lastUptTime = (String) map.get("LAST_UPT_TIME");
        retCode = (String) map.get("RET_CODE");
        retMsg = (String) map.get("RET_MSG");
        compNo = (String) map.get("COMP_NO");
        shortRmrk = (String) map.get("SHORT_RMRK");
        midRmrk = (String) map.get("MID_RMRK");
        longRmrk = (String) map.get("LONG_RMRK");
        dac = (String) map.get("DAC");
    }


    /*
     *从实例导出到数据对象
     */
    public void toDataPool(int idx) {
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ORIG_PLAT_DATE", CommUtil.trim(origPlatDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ORIG_PLAT_SEQ", CommUtil.trim(origPlatSeq));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TAB_NAME", CommUtil.trim(tabName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ROUND_NO", CommUtil.trim(roundNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_DESC", CommUtil.trim(errDesc));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_GRP_STAT", CommUtil.trim(errGrpStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_TP", CommUtil.trim(errTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ERR_PROC_TP", CommUtil.trim(errProcTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].NAME", CommUtil.trim(name));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].OWE_MONTH", CommUtil.trim(oweMonth));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_TP", CommUtil.trim(payTp));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].AMT", amt);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].ACCT", CommUtil.trim(acct));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_BILL_NO", CommUtil.trim(payBillNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TF_OUT_ACCT", CommUtil.trim(tfOutAcct));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TF_OUT_ACCT_NAME", CommUtil.trim(tfOutAcctName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TF_OUT_BANK", CommUtil.trim(tfOutBank));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TF_IN_ACCT", CommUtil.trim(tfInAcct));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TF_IN_ACCT_NAME", CommUtil.trim(tfInAcctName));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TF_IN_BANK", CommUtil.trim(tfInBank));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_DATE", CommUtil.trim(reqHostDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].REQ_HOST_SEQ", CommUtil.trim(reqHostSeq));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_DATE", CommUtil.trim(othDate));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_SEQ", CommUtil.trim(othSeq));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RULE_ID", CommUtil.trim(ruleId));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].COMP_NO", CommUtil.trim(compNo));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
        ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
    }


    /*
     *toString
     */
    @Override
    public String toString() {
        return "ErrDtlDO [clrDate=" + clrDate + ",busiNo=" + busiNo + ",busiName=" + busiName + ",origPlatDate=" + origPlatDate + ",origPlatSeq=" + origPlatSeq + ",tabName=" + tabName + ",roundNo=" + roundNo + ",stat=" + stat + ",errDesc=" + errDesc + ",errGrpStat=" + errGrpStat + ",errTp=" + errTp + ",errProcTp=" + errProcTp + ",chnlNo=" + chnlNo + ",payNo=" + payNo + ",name=" + name + ",oweMonth=" + oweMonth + ",addr=" + addr + ",payTp=" + payTp + ",amt=" + amt + ",acct=" + acct + ",payBillNo=" + payBillNo + ",tfOutAcct=" + tfOutAcct + ",tfOutAcctName=" + tfOutAcctName + ",tfOutBank=" + tfOutBank + ",tfInAcct=" + tfInAcct + ",tfInAcctName=" + tfInAcctName + ",tfInBank=" + tfInBank + ",reqHostDate=" + reqHostDate + ",reqHostSeq=" + reqHostSeq + ",othDate=" + othDate + ",othSeq=" + othSeq + ",tlrNo=" + tlrNo + ",brch=" + brch + ",ruleId=" + ruleId + ",lockStat=" + lockStat + ",procNum=" + procNum + ",lastUptTime=" + lastUptTime + ",retCode=" + retCode + ",retMsg=" + retMsg + ",compNo=" + compNo + ",shortRmrk=" + shortRmrk + ",midRmrk=" + midRmrk + ",longRmrk=" + longRmrk + ",dac=" + dac + "]";
    }


    public String getClrDate() {
        return clrDate;
    }

    public void setClrDate(String clrDate) {
        this.clrDate = clrDate;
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

    public String getOrigPlatDate() {
        return origPlatDate;
    }

    public void setOrigPlatDate(String origPlatDate) {
        this.origPlatDate = origPlatDate;
    }

    public String getOrigPlatSeq() {
        return origPlatSeq;
    }

    public void setOrigPlatSeq(String origPlatSeq) {
        this.origPlatSeq = origPlatSeq;
    }

    public String getTabName() {
        return tabName;
    }

    public void setTabName(String tabName) {
        this.tabName = tabName;
    }

    public String getRoundNo() {
        return roundNo;
    }

    public void setRoundNo(String roundNo) {
        this.roundNo = roundNo;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public String getErrDesc() {
        return errDesc;
    }

    public void setErrDesc(String errDesc) {
        this.errDesc = errDesc;
    }

    public String getErrGrpStat() {
        return errGrpStat;
    }

    public void setErrGrpStat(String errGrpStat) {
        this.errGrpStat = errGrpStat;
    }

    public String getErrTp() {
        return errTp;
    }

    public void setErrTp(String errTp) {
        this.errTp = errTp;
    }

    public String getErrProcTp() {
        return errProcTp;
    }

    public void setErrProcTp(String errProcTp) {
        this.errProcTp = errProcTp;
    }

    public String getChnlNo() {
        return chnlNo;
    }

    public void setChnlNo(String chnlNo) {
        this.chnlNo = chnlNo;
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

    public String getPayTp() {
        return payTp;
    }

    public void setPayTp(String payTp) {
        this.payTp = payTp;
    }

    public double getAmt() {
        return amt;
    }

    public void setAmt(double amt) {
        this.amt = amt;
    }

    public String getAcct() {
        return acct;
    }

    public void setAcct(String acct) {
        this.acct = acct;
    }

    public String getPayBillNo() {
        return payBillNo;
    }

    public void setPayBillNo(String payBillNo) {
        this.payBillNo = payBillNo;
    }

    public String getTfOutAcct() {
        return tfOutAcct;
    }

    public void setTfOutAcct(String tfOutAcct) {
        this.tfOutAcct = tfOutAcct;
    }

    public String getTfOutAcctName() {
        return tfOutAcctName;
    }

    public void setTfOutAcctName(String tfOutAcctName) {
        this.tfOutAcctName = tfOutAcctName;
    }

    public String getTfOutBank() {
        return tfOutBank;
    }

    public void setTfOutBank(String tfOutBank) {
        this.tfOutBank = tfOutBank;
    }

    public String getTfInAcct() {
        return tfInAcct;
    }

    public void setTfInAcct(String tfInAcct) {
        this.tfInAcct = tfInAcct;
    }

    public String getTfInAcctName() {
        return tfInAcctName;
    }

    public void setTfInAcctName(String tfInAcctName) {
        this.tfInAcctName = tfInAcctName;
    }

    public String getTfInBank() {
        return tfInBank;
    }

    public void setTfInBank(String tfInBank) {
        this.tfInBank = tfInBank;
    }

    public String getReqHostDate() {
        return reqHostDate;
    }

    public void setReqHostDate(String reqHostDate) {
        this.reqHostDate = reqHostDate;
    }

    public String getReqHostSeq() {
        return reqHostSeq;
    }

    public void setReqHostSeq(String reqHostSeq) {
        this.reqHostSeq = reqHostSeq;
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

    public String getRuleId() {
        return ruleId;
    }

    public void setRuleId(String ruleId) {
        this.ruleId = ruleId;
    }

    public String getLockStat() {
        return lockStat;
    }

    public void setLockStat(String lockStat) {
        this.lockStat = lockStat;
    }

    public long getProcNum() {
        return procNum;
    }

    public void setProcNum(long procNum) {
        this.procNum = procNum;
    }

    public String getLastUptTime() {
        return lastUptTime;
    }

    public void setLastUptTime(String lastUptTime) {
        this.lastUptTime = lastUptTime;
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

    public String getCompNo() {
        return compNo;
    }

    public void setCompNo(String compNo) {
        this.compNo = compNo;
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

    public String getDac() {
        return dac;
    }

    public void setDac(String dac) {
        this.dac = dac;
    }
}

