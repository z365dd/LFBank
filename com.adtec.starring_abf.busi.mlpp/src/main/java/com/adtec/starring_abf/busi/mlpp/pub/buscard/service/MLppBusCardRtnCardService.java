package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardRtnCardResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActSignUnSignReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBusCardRtnCardService {
    // 单例模式
    private static MLppBusCardRtnCardService inst = null;

    private MLppBusCardRtnCardService() {
    }

    public static synchronized MLppBusCardRtnCardService getInstance() {
        if (inst == null) {
            inst = new MLppBusCardRtnCardService();
        }
        return inst;
    }

    /**
     * 公交卡退卡确认
     *
     * @param reqDTO
     * @return
     */
    public MLppBusCardRtnCardResDTO busCardARtn(MLppBusCardRtnCardReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        BusCardJrnlDao jrnlDao = BusCardJrnlDao.getInstance();
        MLppBusCardRtnCardResDTO resDTO = new MLppBusCardRtnCardResDTO();
        // 公共检查
        BusCardAcctDO acctDO = cardActiveCheck(reqDTO);
        BusCardJrnlDO jrnlDO = new BusCardJrnlDO();
        boolean flg = false;

        try {
            // 柜面渠道发起的退款，检查剩余天数是否为0，金额是否一致  英才卡不需要校验。
            // 如果柜面渠道发起的退款  账户表中shortRmrk不为空 证明公交退卡接口调用成功 不再使用公交退卡登记查询接口 使用本地数据
            if (LppsUtils.GM_CHNL.equals(SysHeadUtil.getChnlNo())
                    && !BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(acctDO.getCardKd())
                    && StringTool.isNullOrEmpty(acctDO.getShortRmrk())) {
                callOcpCardRtnQry(reqDTO);
            }

            // 登记流水
            buildJrnl(jrnlDO, reqDTO, acctDO);
            flg = true;
            TrcLog.info(logFile, "流水登记完成");

            //退卡成功 退款金额和天数到账户表中
            acctDO.setRfndAmt(reqDTO.getRfndAmt());
            acctDO.setShortRmrk("0");
            // 调用公交卡系统退款确认   已经退卡的再次退卡 返回状态码仍为9000
            callOcpCardRtn(reqDTO, jrnlDO);
            //ATM渠道退卡时登记渠道请求流水以及请求公交流水
            if(!LppsUtils.GM_CHNL.equals(SysHeadUtil.getChnlNo())){
                acctDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
                acctDO.setOthSeq(jrnlDO.getOthSeq());
                acctDO.setReqSeq(SysHeadUtil.getChnlSeq());
            }
            TrcLog.info(logFile, "调用三方公交卡退卡确认完成");
            // 解约
            if (BusCardAcctDO.SIGN_STAT_YES.equals(acctDO.getSignStat())) {
                activeHostSign(acctDO);
                TrcLog.info(logFile, "调用核心5642解约成功");
            }
            // 为了保险起见，退款超时和退款失败都重新调用一次查询交易，获取退款状态。防止由于核心自身超时导致第一次查询核心返回无记录导致后续核心又成功的现象。
            if (BusCardAcctDO.STAT_RTN_TIMEOUT.equals(acctDO.getStat())
                    || BusCardAcctDO.STAT_RTN_FAIL.equals(acctDO.getStat())) {
                BusCardJrnlDO origJrnlDO = jrnlDao.getJrnlDOByChnlSeq(acctDO.getRfndDate(), acctDO.getRfndSeq());
                qryHostStat(origJrnlDO, acctDO);
                if (BusCardAcctDO.STAT_RTN_SUCC.equals(acctDO.getStat())) {
                    TrcLog.info(logFile, "上次退款超时，经查询核心状态后发现退款成功。");
                    resDTO.setRfndAmt(origJrnlDO.getTranAmt());
                    // 更新原退款流水状态。
                    jrnlDao.updateJrnl(origJrnlDO, origJrnlDO);
                    // 由于经查询核心上次退款成功后，本次流水必须置为失败，否则对账抽取流水会造成重复。
                    jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
                    jrnlDO.setRetCode(CommUtil.ERROR_CHECK);
                    jrnlDO.setRetMsg("已经退款成功，不能重复退款");
                    TrcLog.log(logFile, jrnlDO.getTranStat());
                    return resDTO;
                } else if (BusCardAcctDO.STAT_RTN_TIMEOUT.equals(acctDO.getStat())) {
                    TrcLog.info(logFile, "上次退款超时，查询异常，请人工核实。");
                    throw PubUtil.getBaseException(CommUtil.ERROR_TIME_OUT, "退款超时，请人工核实后进行处理");
                }
            }

            acctDO.setRfndDate(jrnlDO.getReqDate());
            acctDO.setRfndSeq(jrnlDO.getReqSeq());
            acctDO.setBrch(jrnlDO.getBrch());
            acctDO.setTlrNo(jrnlDO.getTlrNo());
            // 判断是否英才卡，如果是英才卡不用退款 或者 如果是工会卡 退款余额为0 不用退款
            if (!BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(acctDO.getCardKd())){
                if(LppsUtils.compareZeroAmt(reqDTO.getRfndAmt()) > 0){
                    // 调用核心记账
                    dealPayCallHost(jrnlDO, acctDO);
                    TrcLog.info(logFile, "调用核心1650退款成功");
                }
            }
            jrnlDO.setTranStat(BusCardJrnlDO.STAT_SUCC);
            jrnlDO.setRetCode(CommUtil.SUCCESS_CODE);
            jrnlDO.setRetMsg("交易成功");

            acctDO.setStat(BusCardAcctDO.STAT_RTN_SUCC);
            resDTO.setRfndAmt(jrnlDO.getTranAmt());
            resDTO.setHostDate(jrnlDO.getHostDate());
            resDTO.setHostSeq(jrnlDO.getHostSeq());
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            if (e instanceof BaseException) {
                BaseException bException = (BaseException) e;
                jrnlDO.setRetCode(bException.getErrorCode());
                jrnlDO.setRetMsg(bException.getErrorDesc());
            } else {
                jrnlDO.setRetCode(CommUtil.ERROR_NORMAL);
                jrnlDO.setRetMsg(e.getMessage());
            }
            //如果解约出错 将初始状态改为失败
            if(jrnlDO.getTranStat().equals(BusCardJrnlDO.STAT_INIT)){
                jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
            }
            throw e;
        } finally {
            if (flg) {
                TrcLog.info(logFile, "finally更新流水表和账户表");
                jrnlDao.updateJrnl(jrnlDO, jrnlDO);
                BusCardAcctDao.getInstance().updateAcct(acctDO, acctDO);
            }

        }
        return resDTO;
    }

    /**
     * 调用核心记账进行退款
     *
     * @param jrnlDO
     * @param acctDO
     */
    public void dealPayCallHost(BusCardJrnlDO jrnlDO, BusCardAcctDO acctDO) {
        String logFile = PubUtil.getLogFile();
        jrnlDO.setReqHostDate(jrnlDO.getPlatDate());
        jrnlDO.setReqHostSeq(LppsUtils.getLfBankSeq());
        try {
            // 调用记账
            FActTranAcctSingleReqDTO factReqDTO = new FActTranAcctSingleReqDTO();
            factReqDTO.setDeAcct(jrnlDO.getPayAcct());
            factReqDTO.setDeAcctName(jrnlDO.getPayAcctName());
            factReqDTO.setDeCurr("01");
            factReqDTO.setCrAcct(jrnlDO.getPayeeAcct());
            factReqDTO.setCrAcctName(jrnlDO.getPayeeAcctName());
            factReqDTO.setTranAmt(jrnlDO.getTranAmt());
            factReqDTO.setSumCode(jrnlDO.getSumCode());
            factReqDTO.setSumDesc(jrnlDO.getSumDesc());
            factReqDTO.setBusiNo(jrnlDO.getBusiNo());
            // 现转标识-转账
            factReqDTO.setPayTp(BookDOConst.PAY_TYPE_TRAN);
            // 业务种类编码
            factReqDTO.setBusiKdNo(jrnlDO.getBusiKd());
            // 00--同业客户,01--对私客户,02--对公客户,03--内部客户
            factReqDTO.setDeAcctTp("03");
            factReqDTO.setCrAcctTp("01");
            // 对手金融机构字段赋值。
            // 贷方金融机构信息。
            factReqDTO.setCrOrgCode(acctDO.getOpenCustBrch());
            factReqDTO.setCrOrgName(acctDO.getOpenCustBrchName());
            factReqDTO.setCrOrgTp("13");

            // 处理借方的金融机构信息。内部户
            factReqDTO.setDeOrgTp("13");
            factReqDTO.setDeOrgName("廊坊银行股份有限公司");
            String crOrgCode = "";
            if (!StringTool.isNullOrEmpty(factReqDTO.getCrAcct()) && factReqDTO.getCrAcct().length() > 6) {
                crOrgCode = factReqDTO.getCrAcct().substring(0, 6);
            }
            factReqDTO.setDeOrgCode(crOrgCode);

            FActTranAcctSingleResDTO factTranAcctSingleResDTO = HostService.getInstance()
                    .callFActTranAcctSingle(factReqDTO, jrnlDO.getReqHostDate(), jrnlDO.getReqHostSeq());

            // 状态赋值
            jrnlDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            jrnlDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
            jrnlDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());
            acctDO.setStat(BusCardAcctDO.STAT_RTN_SUCC);
        } catch (BaseException e) {
            // 状态赋值
            if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
                jrnlDO.setTranStat(BusCardJrnlDO.STAT_TIMEOUT);
                jrnlDO.setHostStat(BusCardJrnlDO.STAT_TIMEOUT);
            } else {
                jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
                jrnlDO.setHostStat(BusCardJrnlDO.STAT_FAIL);
            }

            // 记账失败的登记核心返回的日期和流水。
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());
            String outElemName = svcLogic.getOutElemName();
            String hostDate = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyirq");
            String hostSeq = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyils");
            jrnlDO.setHostDate(hostDate);
            jrnlDO.setHostSeq(hostSeq);
            jrnlDO.setRetCode(e.getErrorCode());
            jrnlDO.setRetMsg(e.getErrorDesc());

            String errCode = SysHeadResUtil.getRetCode();
            String errMsg = SysHeadResUtil.getRetMsg();
            String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
            if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
                jrnlDO.setRetCode(retCode);
                jrnlDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
                jrnlDO.setTranStat(BusCardJrnlDO.STAT_TIMEOUT);
                jrnlDO.setHostStat(BusCardJrnlDO.STAT_TIMEOUT);
            } else {
                String txStat = SysHeadResUtil.getTranStat();
                if (!StringTool.isNullOrEmpty(txStat) && CommUtil.TRAN_STAT_TIMEOUT.equals(txStat)) {
                    String retMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]");
                    errCode = retCode;
                    errMsg = retMsg;
                }
                if (StringTool.isNullOrEmpty(errCode)) {
                    errCode = CommUtil.ERROR_NORMAL;
                }
                if (StringTool.isNullOrEmpty(errMsg)) {
                    errMsg = "通用系统错误";
                }

                jrnlDO.setRetCode(errCode);
                jrnlDO.setRetMsg(errMsg);
                jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
                jrnlDO.setHostStat(BusCardJrnlDO.STAT_FAIL);
            }
            if (BusCardJrnlDO.STAT_TIMEOUT.equals(jrnlDO.getTranStat())) {
                acctDO.setStat(BusCardAcctDO.STAT_RTN_TIMEOUT);
            } else {
                acctDO.setStat(BusCardAcctDO.STAT_RTN_FAIL);
            }
            // 如果核心记账超时，发起交易状态查询。
            if (BusCardJrnlDO.STAT_TIMEOUT.equals(jrnlDO.getHostStat())) {
                try {
                    qryHostStat(jrnlDO, acctDO);
                } catch (Exception bex) {
                    TrcLog.info(logFile, "交易状态查询异常" + bex.getMessage());
                }
            }
            if (!BusCardJrnlDO.STAT_SUCC.equals(jrnlDO.getHostStat())) {
                throw e;
            }
        }
    }

    /**
     * 流水表赋值
     *
     * @param jrnlDO
     * @param reqDTO
     */
    public void buildJrnl(BusCardJrnlDO jrnlDO, MLppBusCardRtnCardReqDTO reqDTO, BusCardAcctDO acctDO) {
        BusCardJrnlDao jrnlDao = BusCardJrnlDao.getInstance();

        jrnlDO.setPlatDate(PubUtil.getPlatDate());
        jrnlDO.setPlatSeq((String) PubUtil.getLocalMap().get("PLAT_SEQ"));
        jrnlDO.setReqDate(SysHeadUtil.getChnlDate());
        jrnlDO.setReqSeq(SysHeadUtil.getChnlSeq());
        jrnlDO.setTranTp(BusCardJrnlDO.TRAN_TP_RTN); // 退卡
        jrnlDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

        jrnlDO.setChnlNo(SysHeadUtil.getChnlNo());
        jrnlDO.setTranStat(BusCardJrnlDO.STAT_INIT);
        jrnlDO.setHostStat(BusCardJrnlDO.STAT_INIT);
        jrnlDO.setOthStat(BusCardJrnlDO.STAT_INIT);
        jrnlDO.setOthDate(jrnlDO.getPlatDate());
        jrnlDO.setOthSeq(LppsUtils.getLfBankSeq());
        // 退款交易无需渠道再次发起确认，所以确认状态默认未已确认
        jrnlDO.setConfmStat(BusCardJrnlDO.STAT_INIT);
        jrnlDO.setAppId(reqDTO.getAppId());
        jrnlDO.setOthSys(reqDTO.getOthSys());
        // 退款金额
        jrnlDO.setTranAmt(reqDTO.getRfndAmt());
        // 收款账号为客户卡号
        jrnlDO.setPayeeAcct(acctDO.getAcct());
        jrnlDO.setPayeeAcctName(acctDO.getAcctName());

        // 根据业务编号获取对应的清算账户和内部户。
        ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
        // 付款账户为内部户
        jrnlDO.setPayAcct(paraEntrDO.getIntrmAcct());// 内部账户
        jrnlDO.setPayAcctName(paraEntrDO.getIntrmAcctName());// 内部账户名称
        jrnlDO.setBusiNo(LocalHeadUtil.getBusiNo());
        jrnlDO.setBusiName(ParaBusiBaseDO.getBusiName());
        jrnlDO.setCertNo(acctDO.getCertNo());
        jrnlDO.setCertTp(acctDO.getCertTp());
        // 摘要代码
        jrnlDO.setSumCode(ParaBusiDO.getMLppPayOnlinePaySumCode());
        jrnlDO.setSumDesc(ParaBusiDO.getMLppPayOnlinePaySumDesc());
        // 业务种类编码， 记账和对账都要使用
        jrnlDO.setBusiKd(ParaBusiDO.getMLppPayOnlinePayBusiKdNo());
        if (StringTool.isNullOrEmpty(jrnlDO.getBusiKd())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "核心记账业务种类编码未配置");
        }

        jrnlDO.setTermNo(AppHeadUtil.getTermNo());
        jrnlDO.setBrch(AppHeadUtil.getBrch());
        jrnlDO.setTlrNo(AppHeadUtil.getTlrNo());

        jrnlDO.setLockStat("N");
        jrnlDO.setChkStat("00");

        jrnlDao.insertJrnl(jrnlDO);
    }

    /**
     * 公共检查
     *
     * @param reqDTO
     * @return
     */
    public BusCardAcctDO cardActiveCheck(MLppBusCardRtnCardReqDTO reqDTO) {
        BusCardAcctDao acctDao = BusCardAcctDao.getInstance();
        // 检查卡号是否已经激活
        BusCardAcctDO acctDO = acctDao.getBusCardAcctById(reqDTO.getAppId());
        if (acctDO == null) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡信息不存在");
        } else {
            String stat = acctDO.getStat();
            if (BusCardAcctDO.STAT_RTN_SUCC.equals(stat)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡");
            }
        }
        if (BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(acctDO.getCardKd())
                && LppsUtils.compareZeroAmt(reqDTO.getRfndAmt()) > 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "英才卡退款金额不合法");
        }
        return acctDO;
    }

    // 调用外联退卡登记信息查询
    public void callOcpCardRtnQry(MLppBusCardRtnCardReqDTO reqDTO) {
        try {
            String logFile = PubUtil.getLogFile();

            // 获取数据对象
            String svcName = "BusCardRtnCardQry";
            CompSDO req = ElemUtil.getRootSDO(svcName.toUpperCase() + "_REQ");
            // 服务码前面加关联系统编号了。
            String realSvcName = reqDTO.getOthSys() + "_" + svcName;

            String othSeq = LppsUtils.getLfBankSeq();
            // 报文头请求日期和流水号
            AppHeadUtil.setReqDate(PubUtil.getPlatDate());
            AppHeadUtil.setReqSeq(othSeq);
            // 公交卡公共部分赋值
            req.setValue("BTYPE", "3014");
//			req.setValue("OPNO", AppHeadUtil.getTlrNo());
//			req.setValue("TERNO", AppHeadUtil.getTermNo());
            req.setValue("OPNO", "000000008888");
            req.setValue("TERNO", "000000009999");
            req.setValue("TRADENO", System.currentTimeMillis() / 1000);
            // 公交卡交易input赋值
            CompSDO input = (CompSDO) req.getValue("INPUT");
            input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号

            // call外联服务
            ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
            PubUtil.dtaCall("MLPP_OUTPUT", realSvcName);
            CompSDO res = ElemUtil.getRootSDO(svcName.toUpperCase() + "_RES");
            String code = (String) res.getValue("RESULT");
            String msg = (String) res.getValue("RESMSG");
            TrcLog.info(logFile, "公交三方返回code=[%s], msg[%s]", code, msg);
            // 9000-成功；9990-重复提交；9999 未知错误；9998 未找到匹配的业务;....
            if (!"9000".equals(code)) {
                throw PubUtil.getBaseException("20000009", msg);
            }
            CompSDO output = (CompSDO) res.getValue("OUTPUT");
            String days = (String) output.getValue("DAYS");
            String amt = (String) output.getValue("RETURNMONEY");
            if (!"0".equals(days)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退卡等待天数为" + days + ",等待天数为0时才能进行退卡");
            }
            //公交三方返回金额为分，需要转化为元与请求金额进行对比
            if (LppsUtils.compareZeroAmt(LppsUtils.sub(reqDTO.getRfndAmt(), LppsUtils.FenToYuan(amt))) != 0) {
                TrcLog.info(logFile, "公交三方返回退款金额[%s], 请求上送退款金额[%f]", amt, reqDTO.getRfndAmt());
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "上送退款金额与公交公司查询返回退款金额不一致");
            }

        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }
    }

    // 调用外联平台公交卡退卡
    public void callOcpCardRtn(MLppBusCardRtnCardReqDTO reqDTO, BusCardJrnlDO jrnlDO) {
        try {
            String logFile = PubUtil.getLogFile();
            // 获取数据对象
            DtaInfo dtaInfo = DtaInfo.getInstance();
            String svcName = dtaInfo.getSvcName().replace("MLpp", "");
            CompSDO req = ElemUtil.getRootSDO(svcName.toUpperCase() + "_REQ");
            // 服务码前面加关联系统编号了。
            String realSvcName = reqDTO.getOthSys() + "_" + svcName;

            // 报文头请求日期和流水号
            AppHeadUtil.setReqDate(jrnlDO.getOthDate());
            AppHeadUtil.setReqSeq(jrnlDO.getOthSeq());
            // 公交卡公共部分赋值
            req.setValue("BTYPE", "3016");
//			req.setValue("OPNO", AppHeadUtil.getTlrNo());
//			req.setValue("TERNO", AppHeadUtil.getTermNo());
            req.setValue("OPNO", "000000008888");
            req.setValue("TERNO", "000000009999");
            req.setValue("TRADENO", System.currentTimeMillis() / 1000);
            // 公交卡交易input赋值
            CompSDO input = (CompSDO) req.getValue("INPUT");
            input.setValue("APPSID", reqDTO.getAppId()); // 应用序列号
            // 退款金额，单位是分
            input.setValue("RETURNMONEY", LppsUtils.YuanToFen(reqDTO.getRfndAmt()));
            // call外联服务
            ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
            PubUtil.dtaCall("MLPP_OUTPUT", realSvcName);

            CompSDO res = ElemUtil.getRootSDO(svcName.toUpperCase() + "_RES");
            String code = (String) res.getValue("RESULT");
            String msg = (String) res.getValue("RESMSG");
            TrcLog.info(logFile, "公交三方返回code=[%s], msg[%s]", code, msg);
            // 9000-成功；9990-重复提交；9999 未知错误；9998 未找到匹配的业务;....
            if (!"9000".equals(code)) {
                throw PubUtil.getBaseException("20000009", msg);
            }
//			CompSDO output = (CompSDO) req.getValue("OUTPUT");

            jrnlDO.setOthStat(BusCardJrnlDO.STAT_SUCC);
            jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_SUCC_YES);
        } catch (Exception e) {
            jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
            jrnlDO.setOthStat(BusCardJrnlDO.STAT_FAIL);
            String errMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG");
            String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
            jrnlDO.setRetCode(errCode);
            jrnlDO.setRetMsg(errMsg);
            if (CommUtil.ERROR_TIME_OUT.equals(errCode)) {
                jrnlDO.setOthStat(BusCardJrnlDO.STAT_TIMEOUT);
            }
            throw e;
        }
    }

    /**
     * 查询核心交易状态
     *
     * @param origJrnlDO
     * @param acctDO
     */
    public void qryHostStat(BusCardJrnlDO origJrnlDO, BusCardAcctDO acctDO) {
        String logFile = PubUtil.getLogFile();
        try {
            FActQryTranRsltReqDTO reqDTO = new FActQryTranRsltReqDTO();

            reqDTO.setOrigReqDate(origJrnlDO.getReqHostDate());
            reqDTO.setOrigReqSeq(origJrnlDO.getReqHostSeq());

            FActQryTranRsltResDTO resDTO = HostService.getInstance().callFActQryTranRslt(reqDTO);
            // 1-成功； 3-已冲正；4-失败
            if ("1".equals(resDTO.getOrigTranStat())) {
                origJrnlDO.setTranStat(BusCardJrnlDO.STAT_SUCC);
                origJrnlDO.setHostStat(BusCardJrnlDO.STAT_SUCC);
                origJrnlDO.setHostDate(resDTO.getHostDate());
                origJrnlDO.setHostSeq(resDTO.getHostSeq());
                origJrnlDO.setRetCode(CommUtil.SUCCESS_CODE);
                origJrnlDO.setRetMsg("交易成功");
                acctDO.setStat(BusCardAcctDO.STAT_RTN_SUCC);
            } else {
                origJrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
                origJrnlDO.setHostStat(BusCardJrnlDO.STAT_FAIL);
                acctDO.setStat(BusCardAcctDO.STAT_RTN_FAIL);
            }
        } catch (Exception e) {
            TrcLog.info(logFile, "查询交易状态异常，" + e.getMessage());
            acctDO.setStat(BusCardAcctDO.STAT_RTN_TIMEOUT);
            throw e;
        }
    }

    /**
     * 调用核心进行解约
     *
     * @param acctDO
     */
    public void activeHostSign(BusCardAcctDO acctDO) {
        String logFile = PubUtil.getLogFile();
        try {
            // 调用核心综合签约解约接口。
            FActSignUnSignReqDTO reqDTO = new FActSignUnSignReqDTO();
            // 业务种类编号，先赋固定值。
            reqDTO.setBusiKdNo("2003");
            // 5642接口是非柜面接口，因此机构和柜员都统一转为生活缴费平台的机构和柜员。
            String origBrch = AppHeadUtil.getBrch();
            String origTlrNo = AppHeadUtil.getTlrNo();
            String brch = ResPool.configMap.get("LPPS_BRCH");
            String tlrNo = LppsUtils.getTlrNo();
            reqDTO.setBrch(brch);
            reqDTO.setTlrNo(tlrNo);
            SysHeadUtil.setChnlNo(LppsUtils.LPPS_CHNL);
            AppHeadUtil.setBrch(brch);
            AppHeadUtil.setTlrNo(tlrNo);

            reqDTO.setAcctNo(acctDO.getAcct());
            reqDTO.setSignStat("2"); // 1-签约；2-解约
            if (StringTool.isNullOrEmpty(acctDO.getSignProtNo())) {
                // 老系统送核心的相关业务编号是默认值0001
                reqDTO.setRelBusiNo("0001");
            } else {
                reqDTO.setRelBusiNo(acctDO.getSignProtNo());

            }
            // 老系统
            reqDTO.setOpenDate(acctDO.getEfftDate());
            HostService.getInstance().callFActSignUnSign(reqDTO);
            AppHeadUtil.setBrch(origBrch);
            AppHeadUtil.setTlrNo(origTlrNo);
            // 设置签约状态。
            acctDO.setSignStat(BusCardAcctDO.SIGN_STAT_CAN);
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            // 通知核心失败，再次调用三方取消解约
            TrcLog.info(logFile, "调用接口异常:%s", e.getMessage());
            throw e;
        }
    }

}
