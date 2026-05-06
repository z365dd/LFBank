package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.*;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.AESUtil;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.RSAUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.AuthUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import java.math.BigDecimal;
import java.util.Map;

public class MLppYKTPayRefundService {
    // 单例模式
    private static MLppYKTPayRefundService inst = null;

    private MLppYKTPayRefundService() {
    }

    public static synchronized MLppYKTPayRefundService getInstance() {
        if (inst == null) {
            inst = new MLppYKTPayRefundService();
        }
        return inst;
    }


    public YKTOcpCltResDTO payRefund(YKTOcpCltReqDTO reqDTO) throws Exception {
        String logFile = PubUtil.getLogFile();

        YKTOcpCltResDTO resDTO = new YKTOcpCltResDTO();
        BookDO bookDO = new BookDO();
        MLppYKTPayRefundService.RefundParam refundParam = new MLppYKTPayRefundService.RefundParam();
        try {
            TrcLog.info(logFile,"请求信息为" + reqDTO.getRequestBizContent());
            TrcLog.info(logFile,"请求信息为" + reqDTO.getSign());
            //验签解密
            String resContent = AESUtil.decrypt(reqDTO.getRequestBizContent());
            boolean verify = RSAUtil.verify(resContent, reqDTO.getSign());
            TrcLog.info(logFile,"解密后请求信息为" + resContent);
            TrcLog.info(logFile,"请求信息为" + verify);
            if (!verify) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "验签失败");
            }
            JSONObject req = JSON.parseObject(resContent);
            //缴费前检查，获取原订单，比对订单编号
            chkPayRefundBefore(req,refundParam);

            //退款流水登记
            bookDO = preRegBookJrnl(req);
            TrcLog.info(logFile, "预登记退款流水完成" + bookDO.getChnlNo());

            callHostBefore(bookDO);

            //退款
            try {
                //调用核心借口
                dealPayCallHost(bookDO);
            } catch (Exception e) {
                TrcLog.info(logFile,"响应信息："+e.getMessage());
                TrcLog.info(logFile, "退款订单编号[" + bookDO.getBillNo() + "]交易退款异常,此时交易状态为" + bookDO.getHostStat());
                if (BookDOConst.HOST_STAT_TIMEOUT.equals(bookDO.getHostStat())) {
                    // 调用核心1693进行查询
                    try{
                        qryTransStat(bookDO);
                    }catch (Exception qryEx){
                        TrcLog.info(logFile,"响应信息："+qryEx.getMessage());
                        throw qryEx;
                    }

                } else {
                    TrcLog.info(logFile, "调用核心记账完成。。。");
                    BookDao.getInstance().updateBook(bookDO, bookDO);
                    TrcLog.info(logFile, "退费完成。。。");
                    throw e;
                }
            }
            // 成功后赋值
            bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
            bookDO.setRetCode(CommUtil.SUCCESS_CODE);
            bookDO.setRetMsg("交易成功");
            TrcLog.info(logFile, "调用核心记账完成。。。");
            BookDao.getInstance().updateBook(bookDO, bookDO);
            TrcLog.info(logFile, "退费完成。。。");
        } catch (Exception e) {
            String errMsg = e.getMessage();
            String errorCode="";
            String errorMsg="";
            if (errMsg.contains(":")){
                String[] parts = errMsg.split(":",2);
                errorCode = parts[0];
                errorMsg = parts[1];
            }
            JSONObject resBody = new JSONObject();
            resBody.put("returnCode", BookDOConst.TRAN_STAT_FAIL);
            resBody.put("returnMsg", errorMsg);
            resBody.put("orderNo", refundParam.getSchoolNo());
            BookDO whereBookDO = new BookDO();
            whereBookDO.setBusiNo(refundParam.getSchoolNo());
            whereBookDO.setPayNo(refundParam.getAccount());
            whereBookDO.setBillNo(refundParam.getOrderNo());
            BookDO bookDO1 = BookDao.getInstance().getYktPayRefund(whereBookDO);
            whereBookDO.setPlatSeq(bookDO1.getPlatSeq());
            whereBookDO.setPlatDate(bookDO1.getPlatDate());

            if ( bookDO.getRetMsg().isEmpty()){
                bookDO.setRetCode(errorCode);
                bookDO.setRetMsg(errorMsg);
                bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);

            }
            BookDao.getInstance().updateBook(bookDO, whereBookDO);
            TrcLog.info(logFile, "resBody[%s]",resBody);
            String res = JSON.toJSONString(resBody);
            String encrypt = AESUtil.encrypt(res);
            resDTO.setResponseBizContent(encrypt);
            String sign = RSAUtil.sign(res);
            resDTO.setSign(sign);
        }

        //组装响应报文
        JSONObject resBody = new JSONObject();
        if (BookDOConst.DCT_STAT_SUCC.equals(bookDO.getTranStat())){
            resBody.put("returnCode", "0");
            resBody.put("returnMsg", "交易成功");
        }else{
            resBody.put("returnCode", bookDO.getTranStat());
            resBody.put("returnMsg", bookDO.getRetMsg());
        }

        resBody.put("orderNo", refundParam.getSchoolNo());
        String res = JSON.toJSONString(resBody);
        TrcLog.info(logFile,"res::::::"+res);
        String encrypt = AESUtil.encrypt(res);
        resDTO.setResponseBizContent(encrypt);
        String sign = RSAUtil.sign(res);
        resDTO.setSign(sign);

        return resDTO;
    }

    /**
     * 前处理-赋值
     * @param bookDO
     */
    private void callHostBefore(BookDO bookDO) {
        SysHeadUtil.setChnlNo(bookDO.getChnlNo());
        AppHeadUtil.setBrch(ResPool.configMap.get("LPPS_BRCH"));
        AppHeadUtil.setTlrNo(LppsUtils.getTlrNo());
        SysHeadUtil.setReqIP("");
        AppHeadUtil.setTermNo("");
    }


    /**
     * 查询核心记账状态
     *
     * @param bookDO
     */

    private void qryTransStat(BookDO bookDO) {

        FActQryTranRsltReqDTO reqDTO = new FActQryTranRsltReqDTO();
        reqDTO.setOrigReqDate(bookDO.getReqHostDate());
        reqDTO.setOrigReqSeq(bookDO.getReqHostSeq());

        FActQryTranRsltResDTO resDTO = HostService.getInstance().callFActQryTranRslt(reqDTO);
        // 1-成功； 3-已冲正；4-失败
        if ("1".equals(resDTO.getOrigTranStat())) {
            bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            bookDO.setHostDate(resDTO.getHostDate());
            bookDO.setHostSeq(resDTO.getHostSeq());
            bookDO.setRetCode(CommUtil.SUCCESS_CODE);
            bookDO.setRetMsg("交易成功");
        } else {
            bookDO.setHostStat(ClrDtlDO.STAT_FAIL);
            throw PubUtil.getBaseException(CommUtil.ERROR_SERVICE_CALL, "调用核心记账失败");
        }

    }


    /**
     * @param transBookDO 退款流水
     */

    private void dealPayCallHost(BookDO transBookDO) {
        String logFile = PubUtil.getLogFile();
        transBookDO.setReqHostDate(transBookDO.getPlatDate());
        transBookDO.setReqHostSeq(LppsUtils.getLfBankSeq());
        try {
            // 调用记账
            FActTranAcctSingleReqDTO factReqDTO = new FActTranAcctSingleReqDTO();
            factReqDTO.setDeAcct(transBookDO.getPayAcct());
            factReqDTO.setDeAcctName(transBookDO.getPayAcctName());
            factReqDTO.setDeCurr("01");
            factReqDTO.setCrAcct(transBookDO.getPayeeAcct());
            factReqDTO.setCrAcctName(transBookDO.getPayeeAcctName());
            factReqDTO.setTranAmt(transBookDO.getPrctlAmt());
//            factReqDTO.setSumCode(transBookDO.getSumCode());
//            factReqDTO.setSumDesc(transBookDO.getSumDesc());
            factReqDTO.setSumCode("MB7009");
            factReqDTO.setSumDesc("退款至本行卡");
            //现转标志 0-现金 1-转账
            factReqDTO.setPayTp(BookDOConst.PAY_TYPE_TRAN);
            factReqDTO.setBusiNo(transBookDO.getBusiNo());

            // 业务种类编码
            String kv = BookDao.getKv(factReqDTO.getBusiNo(),"BusiKdNo");
            TrcLog.info(logFile,"查看业务编号[%s]",kv);
            factReqDTO.setBusiKdNo(kv);
            TrcLog.info(logFile,"赋值后业务编号[%s]",factReqDTO.getBusiKdNo());

            // 凭证字段赋值
            factReqDTO.setDeVchTp(transBookDO.getVchTp());
            factReqDTO.setDeVchNo(transBookDO.getVchNo());
            factReqDTO.setDeVchDate(transBookDO.getVchDate());

            //借方金融机构信息
            //todo 获取机构号对应的机构名称  暂时先不填看看能不能转账过去
            factReqDTO.setDeOrgName("");
            factReqDTO.setDeOrgCode(transBookDO.getBelongBrch());
            factReqDTO.setCrOrgTp("13");
            TrcLog.info(logFile,"准备调用1671");

            // 贷方金融机构信息。如果交易类型为转账或本行卡支付。则调用1671查询账户信息
            if (BookDOConst.PAY_TYPE_TRAN.equals(transBookDO.getPayTp())) {
                FActQryAcctInfoReqDTO reqDTO = new FActQryAcctInfoReqDTO();
                reqDTO.setAcct(transBookDO.getPayeeAcct());
                FActQryAcctInfoResDTO acctInfoResDTO = HostService.getInstance().callFActQryAcctInfo(reqDTO);
                factReqDTO.setCrOrgCode(acctInfoResDTO.getOpenAcctBrch());
                factReqDTO.setCrOrgName(acctInfoResDTO.getBrchName());
                factReqDTO.setCrOrgTp("13");
                if (!acctInfoResDTO.getCustName().equals(transBookDO.getPayeeAcctName())) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "接受退款银行账户名称不正确");
                }

            }

            TrcLog.info(logFile,"1671完成，准备调用核心记账");
            // 账户类型赋值.客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户
            factReqDTO.setDeAcctTp("02");
            factReqDTO.setCrAcctTp("01");

            TrcLog.info(logFile,"业务编号[%s]",factReqDTO.getBusiKdNo());
            FActTranAcctSingleResDTO factTranAcctSingleResDTO = HostService.getInstance()
                    .callFActTranAcctSingle(factReqDTO, transBookDO.getReqHostDate(), transBookDO.getReqHostSeq());

            // 状态赋值
            transBookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            transBookDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
            transBookDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());
            transBookDO.setOpenCustBrch(factTranAcctSingleResDTO.getOpenCustBrch());
        } catch (BaseException e) {
            // 记账失败的登记核心返回的日期和流水。
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());
            String outElemName = svcLogic.getOutElemName();
            String hostDate = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyirq");
            String hostSeq = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyils");
            transBookDO.setHostDate(hostDate);
            transBookDO.setHostSeq(hostSeq);
            transBookDO.setRetCode(e.getErrorCode());
            transBookDO.setRetMsg(e.getErrorDesc());

            String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");

            if (CommUtil.ERROR_TIME_OUT.equals(retCode) || CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
                transBookDO.setRetCode(retCode);
                transBookDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
            } else {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                transBookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
            }
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,e.getErrorDesc());
        }
    }

    //退费流水登记
    private BookDO preRegBookJrnl(JSONObject req) {
        BookDO bookDO = new BookDO();
        bookDO.setPlatDate(PubUtil.getPlatDate());
        bookDO.setPlatSeq(LppsUtils.getPlatSeq());
        bookDO.setReqDate(SysHeadUtil.getChnlDate());
        bookDO.setReqSeq(SysHeadUtil.getChnlSeq());
        bookDO.setClrDate(PubUtil.getPlatDate());
        // 交易时间
        bookDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        bookDO.setRespDate(PubUtil.getPlatDate());
        bookDO.setRespSeq(LppsUtils.getPlatSeq());
        bookDO.setTranTp(BookDOConst.TRAN_TP_RTN_PAY); // 03-退费交易类型
        // 交易代码
        bookDO.setTranCode((String) ElemUtil.get("__GDTA_FORMAT[0].__GDTA_SVCNAME"));
        bookDO.setTranStat(BookDOConst.TRAN_STAT_INIT);// 预计
        bookDO.setHostStat(BookDOConst.HOST_STAT_INIT);
        bookDO.setDctFlg(BookDOConst.DCT_FLG_N);
        bookDO.setDctStat(BookDOConst.DCT_STAT_INIT);
        bookDO.setOthStat(BookDOConst.OTH_STAT_INIT);
        // 退费交易的渠道还登记原缴费交易的渠道号。方便后续清算进行判断。
        bookDO.setChnlNo(LppsUtils.LPPS_CHNL);
        //退款没有上送custNo和OpenId
        bookDO.setCustNo("");
        bookDO.setOpenId("");
        //展示班级
        bookDO.setMidRmrk("");
        bookDO.setSeqTp(BookDOConst.SEQ_TYPE_NORMAL);
        bookDO.setBusiNo(LocalHeadUtil.getBusiNo());
        bookDO.setBusiName(ParaBusiBaseDO.getBusiName());
        bookDO.setEntrNo(ParaBusiBaseDO.getMainEntrNo());
        bookDO.setEntrName(ParaBusiBaseDO.getMainEntrName());
        bookDO.setLegaNo("");

        ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");

        //直接从对公户到客户账
        bookDO.setPayAcctName(paraEntrDO.getEntrAcctName());
        bookDO.setPayAcct(paraEntrDO.getEntrAcct());
        bookDO.setBelongBrch(paraEntrDO.getEntrAcctBank());
        // 此种情况，该笔退费不参与清算。
        bookDO.setChkStat(BookDOConst.CLR_STAT_NOT_DO);

        // Dac字段保存商户类型，供后续手机银行查询明细使用。
        Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap()
                .get("BUSI_MAP_" + LocalHeadUtil.getBusiNo());
        String entrNo = (String) busiMap.get("ENTR_NO");
        // 根据单位编号获取业务类型
        Map<String, Object> entrInfo = LppsUtils.getEntrInfo(entrNo);
        String busiTp = (String) entrInfo.get("SHORT_RMRK");
        bookDO.setDac(busiTp);

        // 收款账户为一卡通请求上送的接收银行账户
        bookDO.setPayeeAcct(req.getString("bankAccount"));
        bookDO.setPayeeAcctName(req.getString("bankAccName"));
        bookDO.setTotAmt(new BigDecimal(req.getString("refundBalance")).doubleValue());
        bookDO.setPrctlAmt(new BigDecimal(req.getString("refundBalance")).doubleValue());
        bookDO.setDctAmt(0.00);
        bookDO.setAmt(0.00);

        // 一卡通订单编号
        bookDO.setBillNo(req.getString("orderNo"));
        bookDO.setOthSeq(req.getString("orderNo"));

        bookDO.setTermNo(AppHeadUtil.getTermNo());
        bookDO.setTlrNo(AppHeadUtil.getTlrNo());
        bookDO.setBrch(AppHeadUtil.getBrch());
        bookDO.setAuthTlrNo(AuthUtil.getAuthTlrNo());
        bookDO.setAuthBrch(AuthUtil.getAuthBrch());
        bookDO.setRecvSndFlg(BookDOConst.SR_FLAG_SEND);
        bookDO.setRfndStat(BookDOConst.REF_STAT_INIT);
        bookDO.setPayTp(BookDOConst.PAY_TYPE_TRAN);
        bookDO.setCurr("01");
        bookDO.setCashRemFlg("0");
        //TODO 索要摘要代码跟摘要描述
        bookDO.setSumCode("");
        bookDO.setSumDesc("");
        bookDO.setPrtStat(BookDOConst.HAND_TYPE_TODO);
        bookDO.setPayNo(req.getString("account"));
        bookDO.setName(req.getString("accountName"));
        bookDO.setAddr("");
        bookDO.setOweMonth("");
        bookDO.setCtctPhoneNo("");
        bookDO.setChkFlg(BookDOConst.CHK_FLG_N);// 对账标志

        bookDO.setErrTp(BookDOConst.ERR_TYPE_OK);
        bookDO.setProcNum(0);

        // 登记原缴费交易的平台日期和平台流水
        bookDO.setRevsDate("");
        bookDO.setRevsSeq("");

        bookDO.setLockStat(BookDOConst.LOCK_STAT_NO);
        bookDO.setShortRmrk(SysHeadUtil.getReqIP());

        BookDao.getInstance().insertBook(bookDO);
        DBUtil.commit();
        return bookDO;
    }

    /**
     * 退费前检查是否为重复退款
     *
     * @param req
     */
    private void chkPayRefundBefore(JSONObject req,RefundParam refundParam) {

        //学校编号。
        refundParam.setSchoolNo(req.getString("schoolNo"));
        //一卡通账号
        refundParam.setAccount(req.getString("account"));
        //退款订单编号
        refundParam.setOrderNo(req.getString("orderNo"));
        String schoolNo=refundParam.getSchoolNo();
        String account=refundParam.getAccount();
        String orderNo=refundParam.getOrderNo();
        String refundBalance = req.getString("refundBalance");
        String bankAccount = req.getString("bankAccount");
        String bankAccName = req.getString("bankAccName");
        if(StringTool.isNullOrEmpty(schoolNo)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "学校编号不能为空");
        }
        if(StringTool.isNullOrEmpty(account)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账户不能为空");
        }
        if(StringTool.isNullOrEmpty(orderNo)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "订单编号不能为空");
        }
        if(StringTool.isNullOrEmpty(refundBalance)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退款金额不能为空");
        }
        if(StringTool.isNullOrEmpty(bankAccount)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "接收退款的银行账户不能为空");
        }
        if(StringTool.isNullOrEmpty(bankAccName)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "银行账户开户姓名不能为空");
        }

        LocalHeadUtil.setBusiNo(schoolNo);

        BookDO whereBookDO = new BookDO();
        whereBookDO.setBusiNo(schoolNo);
        whereBookDO.setPayNo(account);
        whereBookDO.setBillNo(orderNo);

        BookDO bookDO = BookDao.getInstance().getYktPayRefund(whereBookDO);
        if (bookDO != null) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退款订单编号已存在，请勿重复发起退款。");
        }
    }
    public static class RefundParam{
        private String schoolNo;
        private String account;
        private String orderNo;
        public RefundParam(){}
        public RefundParam(String schoolNo, String account, String orderNo) {
            this.schoolNo = schoolNo;
            this.account = account;
            this.orderNo = orderNo;
        }

        public String getSchoolNo() {
            return schoolNo;
        }

        public void setSchoolNo(String schoolNo) {
            this.schoolNo = schoolNo;
        }

        public String getAccount() {
            return account;
        }

        public void setAccount(String account) {
            this.account = account;
        }

        public String getOrderNo() {
            return orderNo;
        }

        public void setOrderNo(String orderNo) {
            this.orderNo = orderNo;
        }
    }
}
