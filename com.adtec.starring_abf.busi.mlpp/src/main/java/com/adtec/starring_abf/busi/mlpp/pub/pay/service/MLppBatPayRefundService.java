package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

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
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBatPayRefundReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppBatPayRefundReqListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.*;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ChkTaskDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ClrRulDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrRulDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.dct.service.DctService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.DctBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.DctBookDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.AuthUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MLppBatPayRefundService {
    // 单例模式
    private static MLppBatPayRefundService inst = null;

    private MLppBatPayRefundService() {
    }

    public static synchronized MLppBatPayRefundService getInstance() {
        if (inst == null) {
            inst = new MLppBatPayRefundService();
        }
        return inst;
    }

    /**
     * 批量退款处理
     *
     * @param reqDTO
     */
    public void batPayRefund(MLppBatPayRefundReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        List<MLppBatPayRefundReqListDTO> list = reqDTO.getList();
        ClrRulDO clrRulDO = ClrRulDao.getInstance().getClrRulDO(reqDTO.getBusiNo());
        boolean bookFlg = false;
        //校验单位配置的清算类型
//        String rtnTp = clrRulDO.getRfndTp();
//        if (clrRulDO == null || !rtnTp.equals(ClrRulDO.RTN_TP_ENTR)) {
//            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该单位配置退款类型不是单位户直接退款，不可批量退款。");
//        }
        try {
            //短信验证码验证
            chkVrfyMsgCode(reqDTO);
            TrcLog.info(logFile, "短信验证码校验通过");
        } catch (Exception e) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, e.getMessage());
        }

        boolean isLock = false;

        int i = 0;

        if (!CollectionUtils.isEmpty(list)) {
            for (MLppBatPayRefundReqListDTO reqItem : list) {

                bookFlg = false;
                double sumRfndAmt = 0;
                OfflineDtlDO offlineDtlDO = null;
                BookDO origBookDO = new BookDO();
                try {
                    //缴费前检查 获取原订单信息
                    origBookDO = chkBatPayRefundBefore(reqItem);
                } catch (Exception e) {
                    TrcLog.info(logFile, "平台流水为[" + reqItem.getPlatSeq() + "]的原交易不生成退款流水，" + e.getMessage());
                    continue;
                }

                BookDO bookDO = new BookDO();
                try {
                    BookDao instance = BookDao.getInstance();
                    //锁定原交易 防止一个原交易对应多个缴费明细并发退费
                    isLock = false;
                    int rec = instance.updateBookForLockStat(origBookDO, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES);
                    if (rec != 1) {
                        TrcLog.info(logFile, "锁定任务失败，原交易日期=%s, 原交易流水=%s", origBookDO.getPlatDate(),
                                origBookDO.getPlatSeq());
                        continue;
                    }
                    isLock = true;

                    try {
                        // 预登记登记簿······
                        bookDO = preRegBookJrnl(reqItem, origBookDO,i);
                        bookFlg = true;
                        i++;


                        //凡是使用优惠的 不支持部分退款
                        if (BookDOConst.DCT_FLG_Y.equals(origBookDO.getDctFlg())
                                && new BigDecimal(origBookDO.getPrctlAmt()).compareTo(new BigDecimal(reqItem.getRfndAmt())) > 0) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易使用优惠，不支持部分退款");
                        }
                        //小惠渠道使用优惠的不支持部分退款和退款
                        if (BookDOConst.DCT_FLG_Y.equals(origBookDO.getDctFlg())
                                && origBookDO.getChnlNo().equals(LppsUtils.POS_CHNL)) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易使用优惠，小惠渠道不支持批量退款");
                        }
                        //获取原缴费账单明细
                        OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
                        whereOfflineDtlDO.setBusiNo(reqItem.getBusiNo());
                        whereOfflineDtlDO.setProjName(reqItem.getProjName());
                        whereOfflineDtlDO.setOweMonth(reqItem.getOweMonth());
                        whereOfflineDtlDO.setPayNo(reqItem.getPayNo());
                        offlineDtlDO = OfflineDtlDao.getInstance().getOfflineDtlDO(whereOfflineDtlDO);
                        if (offlineDtlDO == null) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "待退费明细不存在请核实");
                        }
                        //线上扫码、线上现金以及存量迁移数据不支持批量退款
                        if (StringTool.isNullOrEmpty(offlineDtlDO.getPayTp()) || !OfflineDtlDO.OPER_STAT_DEFAULT.equals(offlineDtlDO.getOperStat())) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "线上扫码、线上现金以及存量迁移数据不支持批量退款，请核实");
                        }
                        //请求退款金额+缴费账单明细已退金额
                        BigDecimal totAmt = new BigDecimal(reqItem.getRfndAmt()).add(new BigDecimal(offlineDtlDO.getRfndAmt())).setScale(2, BigDecimal.ROUND_HALF_UP);
                        if (new BigDecimal(offlineDtlDO.getPrctlAmt()).compareTo(totAmt) < 0) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退款金额大于已缴费金额，请核实");
                        }
                        //合计退款金额
                        sumRfndAmt = LppsUtils.add(offlineDtlDO.getRfndAmt(), reqItem.getRfndAmt());

                    } catch (Exception e) {
                        bookDO.setRetMsg(e.getMessage());
                        bookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
                        bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                        continue;
                    }


                    //退款
                    try {
                        // 由于是管理台发起的退款，机构和柜员要改为缴费平台分配的对应机构和柜员
                        AppHeadUtil.setBrch(ResPool.configMap.get("LPPS_BRCH"));
                        AppHeadUtil.setTlrNo(LppsUtils.getTlrNo());
                        //调用核心借口
                        dealPayCallHost(bookDO, origBookDO);


                    } catch (Exception e) {
                        TrcLog.info(logFile, "平台流水[" + bookDO.getPlatSeq() + "]交易退款异常,此时交易状态为" + bookDO.getHostStat());

                        try {
                            //超时状态 调用核心1693接口查询
                            if (bookDO.getTranStat().equals(BookDOConst.TRAN_STAT_TIMEOUT)) {
                                qryTransStat(bookDO, logFile);
                            }
                        } catch (Exception e1) {
                            // 流水为超时状态且调用1693接口失败 跳过下面更新原交易流水操作 待对账后处理
                            /*
                             * 1.如果对账状态为99 且 核心少本地多 将退费流水状态改为02-失败 其他不作处理
                             * 2.如果对账状态为99 且 核心多本地少 将退费流水状态改为01-成功 判断是否为全款退费 是否使用优惠
                             * 将原流水对应的缴费账单明细修改最新的退费金额（原金额+退费流水金额） 修改原交易退费状态
                             *
                             * */
                            e1.printStackTrace(BaseLog.getExpOut());
                            continue;
                        }
                    }

                    //如果是当日全额退款且非小惠渠道（小惠使用优惠不通过生活缴费平台记账） 进行优惠冲正
                    if (BookDOConst.HOST_STAT_SUCC.equals(bookDO.getHostStat())) {
                        bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
                        bookDO.setRetCode(CommUtil.SUCCESS_CODE);
                        bookDO.setRetMsg("交易成功");
                        if (origBookDO.getDctFlg().equals(BookDOConst.DCT_FLG_Y)
                                && origBookDO.getPlatDate().equals(PubUtil.getPlatDate())
                                && LppsUtils.compareAmt(origBookDO.getPrctlAmt(), reqItem.getRfndAmt()) == 0
                                && !LppsUtils.POS_CHNL.equals(origBookDO.getChkNo())) {
                            // 手机银行渠道的全额退款 原交易进行优惠冲正。
                            // 银行承担优惠回退金额 会在清算时按照原逻辑处理。
                            TrcLog.info(logFile, "缴费使用了优惠，开始对优惠进行冲正");
                            doDctRevs(origBookDO);
                        }
                        // 更新原交易信息。
                        double allAmt = LppsUtils.add(origBookDO.getRfndAmt(), bookDO.getPrctlAmt());
                        origBookDO.setRfndAmt(allAmt);
                        if (LppsUtils.compareAmt(allAmt, origBookDO.getPrctlAmt()) == 0) {
                            origBookDO.setRfndStat(BookDOConst.REF_STAT_SUCC);
                        } else {
                            origBookDO.setRfndStat(BookDOConst.REF_STAT_FAIL);
                        }
                        // 更新原交易信息。
                        BookDao.getInstance().updateBook(origBookDO, origBookDO);
                        //更新原缴费账单明细的退款金额
                        offlineDtlDO.setRfndAmt(sumRfndAmt);
                        offlineDtlDO.setRfndDate(bookDO.getPlatDate());
                        offlineDtlDO.setRfndPlatSeq(bookDO.getPlatSeq());
                        OfflineDtlDao.getInstance().updateOfflineDtl(offlineDtlDO, offlineDtlDO);
                    }

                } catch (Exception e) {
                    e.printStackTrace(BaseLog.getExpOut());
                } finally {
                    if (isLock) {
                        //释放锁定状态
                        origBookDO.setLockStat(ChkTaskDO.LOCK_NO);
                        BookDao.getInstance().updateBookForLockStat(origBookDO, ChkTaskDO.LOCK_YES, ChkTaskDO.LOCK_NO);
                    }
                    if (bookFlg) {
                        //如果生成了新的退款流水 修改退款流水状态
                        BookDao.getInstance().updateBook(bookDO, bookDO);
                        DBUtil.commit();
                    }
                }
            }
        }
    }

    /**
     * 优惠冲正
     *
     * @param bookDO
     */
    private void doDctRevs(BookDO bookDO) {
        String logFile = PubUtil.getLogFile();

        TrcLog.info(logFile, "优惠冲正服务调用开始...");
        try {
            // 获取优惠明细
            DctBookDO whereDctBookDO = new DctBookDO();
            whereDctBookDO.setPlatDate(bookDO.getPlatDate());
            whereDctBookDO.setPlatSeq(bookDO.getPlatSeq());
            List<DctBookDO> dctBookDOList = DctBookDao.getInstance().listDctBookDO(whereDctBookDO);

            // 请求营销平台
            DctRevsReqDTO dctRevsReqDTO = new DctRevsReqDTO();
            dctRevsReqDTO.setChnlNo(bookDO.getChnlNo());
            dctRevsReqDTO.setCustNo(bookDO.getCustNo());
            dctRevsReqDTO.setPhoneNo(bookDO.getCtctPhoneNo());
            dctRevsReqDTO.setCard(bookDO.getPayAcct());
            dctRevsReqDTO.setBusiNo(bookDO.getBusiNo());
            dctRevsReqDTO.setTotAmt(bookDO.getTotAmt());
            dctRevsReqDTO.setPrctlAmt(bookDO.getPrctlAmt());
            dctRevsReqDTO.setDctAmt(bookDO.getDctAmt());
            dctRevsReqDTO.setOrdNo(dctBookDOList.get(0).getOrdNo());
            dctRevsReqDTO.setPayMeth("");
            dctRevsReqDTO.setUserName(bookDO.getPayAcctName());
            List<DctRevsReqDctListDTO> dctRevsReqDctListDTOList = new ArrayList<DctRevsReqDctListDTO>();
            if (dctBookDOList != null) {
                for (int k = 0; k < dctBookDOList.size(); k++) {
                    DctRevsReqDctListDTO dctRevsReqDctListDTO = new DctRevsReqDctListDTO();
                    dctRevsReqDctListDTO.setDctId(dctBookDOList.get(k).getDctId());
                    dctRevsReqDctListDTO.setDctName(dctBookDOList.get(k).getDctName());
                    dctRevsReqDctListDTO.setDctTp(dctBookDOList.get(k).getDctTp());
                    dctRevsReqDctListDTO.setDctSubTp(dctBookDOList.get(k).getDctSubTp());
                    dctRevsReqDctListDTO.setDctQta(dctBookDOList.get(k).getDctQta());
                    dctRevsReqDctListDTO.setDctAmt(dctBookDOList.get(k).getDctAmt());
                    dctRevsReqDctListDTOList.add(dctRevsReqDctListDTO);
                }
            }
            dctRevsReqDTO.setDctRevsReqDctListDTOList(dctRevsReqDctListDTOList);

            DctService.getInstance().callDctRevs(dctRevsReqDTO, PubUtil.getPlatDate(), LppsUtils.getLfBankSeq());
            bookDO.setDctStat(BookDOConst.DCT_STAT_REVS);
            // 更新优惠明细表对应状态
            DctBookDao.getInstance().updateDctStat(bookDO.getPlatDate(), bookDO.getPlatSeq(), bookDO.getDctStat());
        } catch (BaseException e) {
            e.printStackTrace(BaseLog.getExpOut());
        }

        TrcLog.info(logFile, "优惠冲正服务调用成功结束");
    }

    /**
     * 查询核心记账状态
     *
     * @param bookDO
     * @param logFile
     */
    private void qryTransStat(BookDO bookDO, String logFile) {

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
     * @param origBookDO  原交易流水
     */
    private void dealPayCallHost(BookDO transBookDO, BookDO origBookDO) {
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
            factReqDTO.setSumCode(transBookDO.getSumCode());
            factReqDTO.setSumDesc(transBookDO.getSumDesc());
            //现转标志 0-现金 1-转账
            factReqDTO.setPayTp(BookDOConst.PAY_TYPE_TRAN);
            factReqDTO.setBusiNo(transBookDO.getBusiNo());
            // 业务种类编码
            factReqDTO.setBusiKdNo(ParaBusiDO.getMLppPayOnlinePayBusiKdNo());

            // 凭证字段赋值
            factReqDTO.setDeVchTp(transBookDO.getVchTp());
            factReqDTO.setDeVchNo(transBookDO.getVchNo());
            factReqDTO.setDeVchDate(transBookDO.getVchDate());

            //借方金融机构信息
            //todo 获取机构号对应的机构名称  暂时先不填看看能不能转账过去
            factReqDTO.setDeOrgName("");
            factReqDTO.setDeOrgCode(transBookDO.getBelongBrch());
            factReqDTO.setCrOrgTp("13");

            // 贷方金融机构信息。如果交易类型为转账或本行卡支付。则调用1671查询账户信息
            if (BookDOConst.PAY_TYPE_TRAN.equals(transBookDO.getPayTp()) || BookDOConst.PAY_TYPE_BANKCARD.equals(transBookDO.getPayTp())) {
                FActQryAcctInfoReqDTO reqDTO = new FActQryAcctInfoReqDTO();
                reqDTO.setAcct(transBookDO.getPayeeAcct());
                FActQryAcctInfoResDTO acctInfoResDTO = HostService.getInstance().callFActQryAcctInfo(reqDTO);
                factReqDTO.setCrOrgCode(acctInfoResDTO.getOpenAcctBrch());
                factReqDTO.setCrOrgName(acctInfoResDTO.getBrchName());
                factReqDTO.setCrOrgTp("13");
                if (!acctInfoResDTO.getCustName().equals(transBookDO.getPayeeAcctName())) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "付款人账户名称不正确");
                }
            }
            // 账户类型赋值.客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户
            factReqDTO.setDeAcctTp("02");
            factReqDTO.setCrAcctTp("01");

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
            throw e;
        }
    }

    /**
     * 预登记退款流水
     *
     * @param reqDTO
     * @param origBookDO
     * @param ser 序号
     * @return
     */
    private BookDO preRegBookJrnl(MLppBatPayRefundReqListDTO reqDTO, BookDO origBookDO, int ser) {
        BookDO bookDO = new BookDO();
        bookDO.setPlatDate(PubUtil.getPlatDate());
        bookDO.setPlatSeq(LppsUtils.getPlatSeq());
        bookDO.setReqDate(SysHeadUtil.getChnlDate());
        bookDO.setReqSeq(SysHeadUtil.getChnlSeq());
        //一个批次中的退款流水  第一条使用渠道流水，方便查询日志定位问题，其余使用其他防止唯一索引相同影响退款流水插表
        if(ser > 0){
            bookDO.setReqDate(SysHeadUtil.getChnlDate());
            bookDO.setReqSeq(LppsUtils.getPlatSeq());
        }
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
        bookDO.setDctFlg(origBookDO.getDctFlg());
        bookDO.setDctStat(BookDOConst.DCT_STAT_INIT);
        bookDO.setOthStat(BookDOConst.OTH_STAT_INIT);
        // 退费交易的渠道还登记原缴费交易的渠道号。方便后续清算进行判断。
        bookDO.setChnlNo(origBookDO.getChnlNo());
        bookDO.setCustNo(origBookDO.getCustNo());
        bookDO.setOpenId(origBookDO.getOpenId());
        //展示班级
        bookDO.setMidRmrk(origBookDO.getMidRmrk());
        bookDO.setSeqTp(origBookDO.getSeqTp());
        bookDO.setLegaNo("");
        bookDO.setBusiNo(LocalHeadUtil.getBusiNo());
        bookDO.setBusiName(ParaBusiBaseDO.getBusiName());
        bookDO.setEntrNo(ParaBusiBaseDO.getMainEntrNo());
        bookDO.setEntrName(ParaBusiBaseDO.getMainEntrName());
        bookDO.setLegaNo(origBookDO.getLegaNo());

        ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");

        //经2025.01.08需求讨论 直接从对公户到客户账
        bookDO.setPayAcctName(paraEntrDO.getEntrAcctName());
        bookDO.setPayAcct(paraEntrDO.getEntrAcct());
        bookDO.setBelongBrch(paraEntrDO.getEntrAcctBank()); // 此种情况，该笔退费不参与清算。
        bookDO.setChkStat(BookDOConst.CLR_STAT_NOT_DO);

        // 2024-04-29 Dac字段保存商户类型，供后续手机银行查询明细使用。
        Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap()
                .get("BUSI_MAP_" + origBookDO.getBusiNo());
        String entrNo = (String) busiMap.get("ENTR_NO");
        // 根据单位编号获取业务类型
        Map<String, Object> entrInfo = LppsUtils.getEntrInfo(entrNo);
        String busiTp = (String) entrInfo.get("SHORT_RMRK");
        bookDO.setDac(busiTp);

        // 收款账户为原付款账户
        bookDO.setPayeeAcct(origBookDO.getPayAcct());
        bookDO.setPayeeAcctName(origBookDO.getPayAcctName());
        bookDO.setTotAmt(reqDTO.getRfndAmt());
        bookDO.setPrctlAmt(reqDTO.getRfndAmt());
        bookDO.setDctAmt(0);
        bookDO.setAmt(0);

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

        bookDO.setSumCode(origBookDO.getSumCode());
        bookDO.setSumDesc(origBookDO.getSumDesc());
        bookDO.setPrtStat(BookDOConst.HAND_TYPE_TODO);
        bookDO.setPayNo(origBookDO.getPayNo());
        bookDO.setName(origBookDO.getName());
        bookDO.setAddr(origBookDO.getAddr());
        bookDO.setOweMonth(reqDTO.getOweMonth());
        bookDO.setCtctPhoneNo(origBookDO.getCtctPhoneNo());
        bookDO.setChkFlg(BookDOConst.CHK_FLG_N);// 对账标志

        bookDO.setErrTp(BookDOConst.ERR_TYPE_OK);
        bookDO.setProcNum(0);

        // 登记原缴费交易的平台日期和平台流水
        bookDO.setRevsDate(origBookDO.getPlatDate());
        bookDO.setRevsSeq(origBookDO.getPlatSeq());

        bookDO.setLockStat(BookDOConst.LOCK_STAT_NO);
        bookDO.setShortRmrk(SysHeadUtil.getReqIP());

        //longRmrk保存 收费项目名称|收费周期|缴费号
        String longRmrk = reqDTO.getProjName() + "|" + reqDTO.getOweMonth() + "|" + reqDTO.getPayNo();
        bookDO.setLongRmrk(longRmrk);

        BookDao.getInstance().insertBook(bookDO);
        DBUtil.commit();
        return bookDO;
    }

    /**
     * 短信验证码校验
     *
     * @param reqDTO
     */
    private void chkVrfyMsgCode(MLppBatPayRefundReqDTO reqDTO) {

        AppHeadUtil.setReqDate(PubUtil.getPlatDate());
        AppHeadUtil.setReqSeq(LppsUtils.getLfBankSeq());
        CompSDO rootSDO = ElemUtil.getRootSDO("MSGVRFYCODE_REQ");
        rootSDO.setValue("PHONE_NO", reqDTO.getPhoneNo());
        rootSDO.setValue("VRFY_NO_CRT_ID", reqDTO.getVrfyNoCrtId());
        rootSDO.setValue("VRFY_NO", reqDTO.getVrfyNo());
        rootSDO.setValue("BUSI_NO", reqDTO.getBusiNo());

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        try {
            PubUtil.dtaCall("MLPP_OUTPUT", "MsgVrfyCode");
        } catch (BaseException e) {
            throw e;
        }

    }

    /**
     * 批量退费前原订单检查
     *
     * @param reqDTO
     * @return
     */
    private BookDO chkBatPayRefundBefore(MLppBatPayRefundReqListDTO reqDTO) {
        String platDate = PubUtil.getPlatDate();
        BookDO orgBookDO = BookDao.getInstance().getBookByPlatDateSeq(reqDTO.getPlatSeq(), reqDTO.getPlatDate());
        if (orgBookDO == null) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原缴费信息不存在。");
        }
        if (StringTool.isNullOrEmpty(orgBookDO.getClrDate())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "迁移缴费数据，不能退费。");
        }
        if (!BookDOConst.PAY_TYPE_TRAN.equals(orgBookDO.getPayTp()) && !BookDOConst.PAY_TYPE_BANKCARD.equals(orgBookDO.getPayTp())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易支付方式为非本行卡支付，不能退费。");
        }
        if (!orgBookDO.getBusiNo().equals(reqDTO.getBusiNo())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退费交易商户编号与原缴费交易不一致。");
        }

        if (!BookDOConst.TRAN_STAT_SUCC.equals(orgBookDO.getTranStat())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易状态非成功，不能退费。");
        }

        // 检查是否已退费。
        if (BookDOConst.REF_STAT_SUCC.equals(orgBookDO.getRfndStat())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "已全额退费，不能再次退费。");
        }


        if (!BookDOConst.TRAN_TP_OFFLINE_PAY.equals(orgBookDO.getTranTp())
                && !BookDOConst.TRAN_TP_PAY.equals(orgBookDO.getTranTp())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易非缴费交易");
        }

        if (!LppsUtils.LPPS_CHNL.equals(SysHeadUtil.getChnlNo())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非缴费平台渠道不能发起退费");
        }

        // 检查是否存在退费异常的记录。防止重复退费出现问题
        BookDO whereBookDO = new BookDO();
        whereBookDO.setRevsDate(reqDTO.getPlatDate());
        whereBookDO.setRevsSeq(reqDTO.getPlatSeq());
        whereBookDO.setBusiNo(reqDTO.getBusiNo());
        whereBookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
        List<BookDO> listBookDORefd = BookDao.getInstance().listBookDORefd(whereBookDO);
        if (listBookDORefd.size() > 0) {
            ChkTaskDO whereChkTaskDO = new ChkTaskDO();
            whereChkTaskDO.setTaskNo(ChkTaskDO.CHK_ALL);
            whereChkTaskDO.setBusiNo(reqDTO.getBusiNo());
            // 查询的时候按照交易时间排序了，取一条如果是当日的退款交易，则拒绝退款。待系统对账完后如果是明确失败，则才可以继续退款。
            BookDO bookDORefd = listBookDORefd.get(0);
            if (bookDORefd.getPlatDate().equals(platDate)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日存在退款异常/失败的交易记录，待系统对账完成后再进行处理。");
            } else {
                boolean checkTaskAllSucc = ChkTaskDao.getInstance().checkTaskAllSucc(whereChkTaskDO,
                        bookDORefd.getClrDate(), bookDORefd.getClrDate());
                if (!checkTaskAllSucc) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "存在退款异常/失败的交易记录，待系统对账完成后再进行处理。");
                }
            }
        }

        return orgBookDO;
    }
}
