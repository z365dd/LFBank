package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayRefundReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayRefundResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctRevsReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosOrderStaQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosOrderStaQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosPayRefundReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosPayRefundResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.PubTotTmp;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ChkTaskDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ClrRulDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrRulDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.PosDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.dct.service.DctService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.pos.service.PosService;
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
import org.bouncycastle.jcajce.provider.symmetric.ARC4;

public class MLppPayRefundService {
    // 单例模式
    private static MLppPayRefundService inst = null;

    private MLppPayRefundService() {
    }

    public static synchronized MLppPayRefundService getInstance() {
        if (inst == null) {
            inst = new MLppPayRefundService();
        }
        return inst;
    }

    public MLppPayRefundResDTO dealPayRefund(MLppPayRefundReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        MLppPayRefundResDTO resDTO = new MLppPayRefundResDTO();
        // 缴费前检查，获取原订单信息。
        BookDO origBookDO = chkPayRefundBefore(reqDTO);
        boolean bookFlg = false;
        BookDO bookDO = new BookDO();
        boolean isOnline = ParaBusiBaseDO.isOnline();
        String busiStat = "";
        try {
            List<OfflineDtlDO> listOfflineDtlDO = null;
            if (!isOnline) {
                OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
                whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
                whereOfflineDtlDO.setProjName(reqDTO.getProjName());
                whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
                whereOfflineDtlDO.setPlatDate(reqDTO.getPlatDate());
                whereOfflineDtlDO.setPlatSeq(reqDTO.getPlatSeq());
                whereOfflineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
                TrcLog.info(logFile, whereOfflineDtlDO.toString());
                listOfflineDtlDO = OfflineDtlDao.getInstance().listOfflineDtlDO(whereOfflineDtlDO);
                if (listOfflineDtlDO == null || listOfflineDtlDO.size() == 0) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "待退费明细不存在，请核实");
                }
                double totAmt = 0.00;
                for (OfflineDtlDO offlineDtlDO : listOfflineDtlDO) {
                    //根据缴费明细的退费金额确定是否已进行过部分退款
                    if(LppsUtils.compareZeroAmt(offlineDtlDO.getRfndAmt())>0){
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易已进行部分退款，全额退款失败");
                    }
                    if (OfflineDtlDO.STAT_PAY_SUCC.equals(offlineDtlDO.getStat())) {
                        totAmt = LppsUtils.add(totAmt, offlineDtlDO.getPrctlAmt());
                    }
                }
                if (LppsUtils.compareAmt(totAmt, origBookDO.getTotAmt()) != 0) {
                    TrcLog.info(logFile, "缴费登记簿金额:" + origBookDO.getTotAmt() + ", 脱机缴费明细列表总金额:" + totAmt);
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费成功金额与待退费明细列表总金额不一致");
                }
            }
            // 校验短信验证码
            chkVrfyMsgCode(reqDTO);
            TrcLog.info(logFile, "短信验证码校验通过");
            // 预登记登记簿
            bookDO = preRegBookJrnl(reqDTO, origBookDO, isOnline);
            bookFlg = true;
            // 判断是调用核心或者收单进行记账。
            boolean hostFlg = true;
            if (!BookDOConst.SEQ_TYPE_NORMAL.equals(origBookDO.getSeqTp())) {
                hostFlg = false;
            }

            // 退款。
            try {
                // 由于是管理台发起的退款，机构和柜员要改为缴费平台分配的对应机构和柜员
                AppHeadUtil.setBrch(ResPool.configMap.get("LPPS_BRCH"));
                AppHeadUtil.setTlrNo(LppsUtils.getTlrNo());
                SysHeadUtil.setChnlNo(LppsUtils.LPPS_CHNL);
                if (hostFlg) {
                    dealPayCallHost(bookDO, reqDTO, origBookDO);
                } else {
                    // 需要调用收单系统进行记账
                    dealPayCallPos(bookDO, origBookDO);
                }
            } catch (Exception e) {
                TrcLog.info(logFile, "退款异常,此时交易状态为" + bookDO.getHostStat());
                // 核心/收单退费超时，调用核心1693交易状态/收单订单状态查询查询获取记账状态
                if (BookDOConst.HOST_STAT_TIMEOUT.equals(bookDO.getHostStat()) || busiStat.equals(PosDtlDO.BUSI_STAT_PROC)) {
                    if (hostFlg) {
                        // 调用核心1693进行查询
                        qryTransStat(bookDO);
                    } else {
                        TrcLog.info(logFile, "收单退款异常,开始调用订单状态查询接口");
                        // 收单系统订单状态查询
                        qryPosTranStat(bookDO);
                        TrcLog.info(logFile, "收单退款异常,调用订单状态查询" + bookDO.getReqSeq());
                    }
                } else {
                    throw e;
                }
            }

            TrcLog.info(logFile, "调用核心记账完成。。。");
            if (BookDOConst.HOST_STAT_SUCC.equals(bookDO.getHostStat())) {
                bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
                // 冲正原优惠信息。   小惠渠道不在生活缴费平台核销 也不用进行优惠冲正
                if (origBookDO.getDctFlg().equals(BookDOConst.DCT_FLG_Y)
                        && !origBookDO.getChnlNo().equals(LppsUtils.POS_CHNL)) {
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
            }

            TrcLog.info(logFile, "退费完成。。。");
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            if (bookDO != null) {
                TrcLog.info(logFile, "交易状态：transtat=" + bookDO.getTranStat() + ", host_stat=" + bookDO.getHostStat());
                if (BookDOConst.TRAN_STAT_INIT.equals(bookDO.getTranStat())) {
                    bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                }
                if (StringTool.isNullOrEmpty(bookDO.getRetMsg())) {
                    if (e instanceof BaseException) {
                        bookDO.setRetMsg(((BaseException) e).getErrorDesc());
                        bookDO.setRetCode(((BaseException) e).getErrorCode());
                    } else {
                        bookDO.setRetMsg(e.getMessage());
                    }
                }
            }
            throw e;
        } finally {
            if (bookFlg && bookDO != null) {
                TrcLog.info(logFile, "准备更新book表");
                BookDao.getInstance().updateBook(bookDO, bookDO);
                DBUtil.commit();
                //如果退款记账成功 更新账单缴费明细状态为待缴费
                if (BookDOConst.TRAN_STAT_SUCC.equals(bookDO.getTranStat())) {
                    // 非联网缴费更新退费明细
                    String dstDtlStat = OfflineDtlDO.STAT_WAIT_PAY;
                    if (!isOnline) {
                        OfflineDtlDO offlineDtlDO = new OfflineDtlDO();
                        offlineDtlDO.setBusiNo(bookDO.getBusiNo());
                        offlineDtlDO.setPlatDate(reqDTO.getPlatDate());
                        offlineDtlDO.setPlatSeq(reqDTO.getPlatSeq());
                        offlineDtlDO.setRfndDate(bookDO.getPlatDate());
                        offlineDtlDO.setRfndPlatSeq(bookDO.getPlatSeq());
                        //退款后将缴费日期置空
                        String platDate = "";
                        String platSeq = "";
                        offlineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);

                        OfflineDtlDao.getInstance().rfndUptOfflineDtl(offlineDtlDO, dstDtlStat, platDate, platSeq);
                    }
                    DBUtil.commit();
                }

            }
        }

        return resDTO;
    }

    /**
     * 查询收单记账状态
     * @param bookDO
     */
    private void qryPosTranStat(BookDO bookDO) {
        String logFile = PubUtil.getLogFile();
        try {
            PosOrderStaQryReqDTO posOrderStaQryReqDTO = new PosOrderStaQryReqDTO();
            posOrderStaQryReqDTO.setMertNo(bookDO.getBusiNo());
            posOrderStaQryReqDTO.setOrderId(bookDO.getPlatSeq());
            posOrderStaQryReqDTO.setChanlId(LppsUtils.LPPS_CHNL);

            PosOrderStaQryResDTO posOrderStaQryResDTO = PosService.getInstance().callPosOrderStaQry(posOrderStaQryReqDTO);
            TrcLog.info(logFile, "返回订单号" + posOrderStaQryResDTO.getPayOrderId());
            TrcLog.info(logFile, "返回交易日期" + posOrderStaQryResDTO.getTransDate());
            TrcLog.info(logFile, "返回清算日期" + posOrderStaQryResDTO.getClrDate());

            //收单流水号
            bookDO.setReqSeq(posOrderStaQryResDTO.getPayOrderId());
            bookDO.setReqDate(posOrderStaQryResDTO.getTransDate());

            //退款的清算日期
            bookDO.setClrDate(posOrderStaQryResDTO.getClrDate());
            if (PosDtlDO.BUSI_STAT_SUCC.equals(posOrderStaQryResDTO.getBusiStat())) {
                bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
                bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
                bookDO.setRetCode(CommUtil.SUCCESS_CODE);
                bookDO.setRetMsg("交易成功");
            } else if (PosDtlDO.BUSI_STAT_FAIL.equals(posOrderStaQryResDTO.getBusiStat())) {
                bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                bookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
                throw new BaseException(CommUtil.ERROR_CHECK, "调用收单记账失败");
            }
        } catch (BaseException e) {
            throw e;
        }
    }

    /**
     * 调用收单进行记账
     * @param bookDO
     * @param origBookDO
     */
    private String dealPayCallPos(BookDO bookDO, BookDO origBookDO) {

        try {
            PosPayRefundReqDTO posPayRefundReqDTO = new PosPayRefundReqDTO();
            posPayRefundReqDTO.setMertNo(bookDO.getBusiNo());
            posPayRefundReqDTO.setRfndAmt(bookDO.getTotAmt());
            posPayRefundReqDTO.setOrderId(bookDO.getPlatSeq());
            //原交易日期和原交易流水
            posPayRefundReqDTO.setPosOrigReqDate(origBookDO.getReqDate());
            posPayRefundReqDTO.setPosOrigReqSeq(origBookDO.getReqSeq());
            //渠道号
            posPayRefundReqDTO.setChanlId(LppsUtils.LPPS_CHNL);

            PosPayRefundResDTO posPayRefundResDTO = PosService.getInstance().callPosPayRefund(posPayRefundReqDTO, bookDO);
            //收单流水号
            bookDO.setReqSeq(posPayRefundResDTO.getRnfdSeq());
            //退款的清算日期
            bookDO.setClrDate(posPayRefundResDTO.getClrDate());
            String busiStat = posPayRefundResDTO.getBusiStat();
            if (PosDtlDO.BUSI_STAT_SUCC.equals(busiStat)) {
                bookDO.setRetCode(CommUtil.SUCCESS_CODE);
                bookDO.setRetMsg("交易成功");
                bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
                bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
            } else if (PosDtlDO.BUSI_STAT_FAIL.equals(busiStat)) {
                bookDO.setRetCode(CommUtil.SUCCESS_CODE);
                bookDO.setRetMsg("交易成功");
                bookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
                bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
            } else {
                throw new BaseException(CommUtil.ERROR_TIME_OUT, "收单记账超时");
            }
            // 状态赋值
            bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
            return busiStat;
        } catch (BaseException e) {
            // 记账失败的登记核心返回的日期和流水。
//            DtaInfo dtaInfo = DtaInfo.getInstance();
//            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
//                    dtaInfo.getSvcName());
//            String outElemName = svcLogic.getOutElemName();

            bookDO.setRetCode(e.getErrorCode());
            bookDO.setRetMsg(e.getErrorDesc());

            String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
            if (CommUtil.ERROR_TIME_OUT.equals(retCode) || CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
                bookDO.setRetCode(retCode);
                bookDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
                bookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                bookDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
            } else {
                bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                bookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
            }
            throw e;
        }
    }

    /**
     * 调用核心进行记账。
     *
     * @param transBookDO
     * @param reqDTO
     * @param oriBookDO
     */
    private void dealPayCallHost(BookDO transBookDO, MLppPayRefundReqDTO reqDTO, BookDO oriBookDO) {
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
            //转账金额应为扣除商户优惠之后的金额
            double totAmt = LppsUtils.sub(transBookDO.getTotAmt(), LppsUtils.sub(transBookDO.getDctAmt(), transBookDO.getAmt()));
            factReqDTO.setTranAmt(totAmt);
            factReqDTO.setSumCode(transBookDO.getSumCode());
            factReqDTO.setSumDesc(transBookDO.getSumDesc());
            factReqDTO.setPayTp(transBookDO.getPayTp());
            factReqDTO.setBusiNo(transBookDO.getBusiNo());
            // 业务种类编码
            factReqDTO.setBusiKdNo(ParaBusiDO.getMLppPayOnlinePayBusiKdNo());
            // 初始化多借多贷场景。
            initReqHostMoreAcctInfo(factReqDTO, transBookDO, false, oriBookDO);

            FActTranAcctSingleResDTO factTranAcctSingleResDTO = HostService.getInstance()
                    .callFActTranAcctMore(factReqDTO, transBookDO.getReqHostDate(), transBookDO.getReqHostSeq());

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
     * 初始化多借多贷场景
     *
     * @param factReqDTO
     * @param bookDO
     * @param dctRtnflg
     * @param origBookDO
     */
    public void initReqHostMoreAcctInfo(FActTranAcctSingleReqDTO factReqDTO, BookDO bookDO, boolean dctRtnflg,
                                        BookDO origBookDO) {
        String logFile = PubUtil.getLogFile();
        List<FActTranAcctSingleReqListDTO> listsAcctSingleReqListDTOs = new ArrayList();
        String innerOrgCode = "";
        if (!StringTool.isNullOrEmpty(origBookDO.getPayeeAcct()) && origBookDO.getPayeeAcct().length() > 6) {
            innerOrgCode = origBookDO.getPayeeAcct().substring(0, 6);
        }
        // 对方客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户. 暂时03

        // 借方账号。（对公账户或者内部户）
        // 退款交易的付款账户与原缴费交易的收款账户不一致，说明是直接退款或者临时户退款。
        if (!bookDO.getPayAcct().equals(origBookDO.getPayeeAcct())) {
            TrcLog.info(logFile, "直接退款模式。。。");
            // 直接退款，外层的交易金额必须为总金额。

            FActTranAcctSingleReqListDTO reqDeList1 = new FActTranAcctSingleReqListDTO();
            FActTranAcctSingleReqListDTO reqCrList1 = new FActTranAcctSingleReqListDTO();
            // 借：对公户；对手账户为内部户。
            reqDeList1.setAcctNo(bookDO.getPayAcct());
            reqDeList1.setAcctName(bookDO.getPayAcctName());
            //从对公户转出金额应该扣除商户承担优惠
            double totAmt = LppsUtils.sub(bookDO.getTotAmt(), LppsUtils.sub(bookDO.getDctAmt(), bookDO.getAmt()));
            reqDeList1.setTranAmt(totAmt);
            reqDeList1.setDcFlg("D");
            reqDeList1.setOppAcctName(origBookDO.getPayeeAcctName());
            reqDeList1.setOppAcctNo(origBookDO.getPayeeAcct());
            reqDeList1.setOppOrgCode(innerOrgCode);
            reqDeList1.setOppOrgName("廊坊银行股份有限公司");
            reqDeList1.setOppOrgTp("13");
            reqDeList1.setOppAcctTp("03");

            // 贷：内部户。对手账户为对公户
            reqCrList1.setAcctNo(origBookDO.getPayeeAcct());
            reqCrList1.setAcctName(origBookDO.getPayAcctName());
            reqCrList1.setOppAcctName(bookDO.getPayAcctName());
            reqCrList1.setOppAcctNo(bookDO.getPayAcct());
            reqCrList1.setTranAmt(reqDeList1.getTranAmt());
            reqCrList1.setDcFlg("C");
            reqCrList1.setOppOrgCode(bookDO.getBelongBrch());
            reqCrList1.setOppOrgName(""); // 开户机构名称。
            reqCrList1.setOppOrgTp("13");
            reqCrList1.setOppAcctTp("02");
            listsAcctSingleReqListDTOs.add(reqDeList1);
            listsAcctSingleReqListDTOs.add(reqCrList1);
        } else {
            if (!dctRtnflg) {
                // 非直接退款，且不退优惠。则外层的交易金额为实际金额。
                factReqDTO.setTranAmt(bookDO.getPrctlAmt());
            }
        }

        FActTranAcctSingleReqListDTO reqDeList2 = new FActTranAcctSingleReqListDTO();
        FActTranAcctSingleReqListDTO reqCrList2 = new FActTranAcctSingleReqListDTO();
        // 借内部户， 对手信息为客户账户
        // 调用1671查询客户账户信息
        FActQryAcctInfoReqDTO AcctInfoReqDTO = new FActQryAcctInfoReqDTO();
        AcctInfoReqDTO.setAcct(bookDO.getPayeeAcct());
        FActQryAcctInfoResDTO acctInfoResDTO = HostService.getInstance().callFActQryAcctInfo(AcctInfoReqDTO);
        TrcLog.info(logFile, acctInfoResDTO.toString());
        reqDeList2.setAcctNo(origBookDO.getPayeeAcct());
        reqDeList2.setAcctName(origBookDO.getPayeeAcctName());
        reqDeList2.setDcFlg("D");
        reqDeList2.setOppAcctNo(bookDO.getPayeeAcct());
        reqDeList2.setOppAcctName(bookDO.getPayeeAcctName());
        reqDeList2.setOppOrgTp("13");
        reqDeList2.setOppOrgCode(acctInfoResDTO.getOpenAcctBrch());
        reqDeList2.setOppOrgName(acctInfoResDTO.getBrchName());
        // 金额为客户实付金额。
        reqDeList2.setTranAmt(bookDO.getPrctlAmt());
        reqDeList2.setOppAcctTp("01");
        // 贷客户账。 对手信息为内部户。
        reqCrList2.setAcctName(bookDO.getPayeeAcctName());
        reqCrList2.setAcctNo(bookDO.getPayeeAcct());
        reqCrList2.setDcFlg("C");
        reqCrList2.setTranAmt(reqDeList2.getTranAmt());
        reqCrList2.setOppOrgCode(innerOrgCode);
        reqCrList2.setOppOrgName("廊坊银行股份有限公司");
        reqCrList2.setOppOrgTp("13");
        reqCrList2.setOppAcctNo(origBookDO.getPayeeAcct());
        reqCrList2.setOppAcctName(origBookDO.getPayeeAcctName());
        reqCrList2.setOppAcctTp("03");
        listsAcctSingleReqListDTOs.add(reqDeList2);
        listsAcctSingleReqListDTOs.add(reqCrList2);
        // 待完善。如果银行优惠金额大于0，且已清算的话。如果需要退费的时候退回银行优惠账户，则需要新增记账列表。
        if (dctRtnflg && origBookDO.getDctFlg().equals(BookDOConst.DCT_FLG_Y)
                && LppsUtils.compareZeroAmt(origBookDO.getDctAmt()) > 0) {
            // 第一步，根据优惠登记簿统计优惠账户和优惠金额。
            String sqlTmp = String.format(
                    "SELECT DCT_BANK_ACCT AS ACCT, DCT_BANK_ACCT_NAME AS ACCT_NAME, COUNT(*) AS TOT_NUM , SUM(DCT_BANK_AMT) AS TOT_AMT FROM T_MLPP_DCT_BOOK "
                            + " WHERE PLAT_DATE = '%s' AND PLAT_SEQ='%s' AND BUSI_NO='%s' AND DCT_STAT='%s' AND DCT_BANK_AMT>0 "
                            + " GROUP BY DCT_BANK_ACCT, DCT_BANK_ACCT_NAME",
                    origBookDO.getPlatDate(), origBookDO.getPlatSeq(), bookDO.getBusiNo(), BookDOConst.DCT_STAT_SUCC);
            ElemUtil.delete("T_TOT_TMP");
            TrcLog.info(logFile, "统计优惠信息：" + sqlTmp);
            int rec = DBUtil.executeSelect(sqlTmp, "T_TOT_TMP");
            for (int i = 0; i < rec; i++) {
                PubTotTmp pubTotTmp = new PubTotTmp(i);
                // 借内部户， 对手信息为银行优惠账户
                FActTranAcctSingleReqListDTO dctDeList = new FActTranAcctSingleReqListDTO();
                FActTranAcctSingleReqListDTO dctCrList = new FActTranAcctSingleReqListDTO();
                dctDeList.setAcctNo(origBookDO.getPayeeAcct());
                dctDeList.setAcctName(origBookDO.getPayeeAcctName());
                dctDeList.setDcFlg("D");
                dctDeList.setOppAcctNo(pubTotTmp.getAcct());
                dctDeList.setOppAcctName(pubTotTmp.getAcctName());
                dctDeList.setOppOrgTp("13");
                dctDeList.setOppOrgCode("");
                dctDeList.setOppOrgName("");
                dctCrList.setTranAmt(pubTotTmp.getTotAmt());
                // 贷客户账。 对手信息为内部户。
                dctCrList.setAcctName(bookDO.getPayeeAcctName());
                dctCrList.setAcctNo(bookDO.getPayeeAcct());
                dctCrList.setDcFlg("C");
                dctCrList.setTranAmt(dctDeList.getTranAmt());
                dctCrList.setOppOrgCode(innerOrgCode);
                dctCrList.setOppOrgName("廊坊银行股份有限公司");
                dctCrList.setOppOrgTp("13");
                dctCrList.setOppAcctNo(origBookDO.getPayeeAcct());
                dctCrList.setOppAcctName(origBookDO.getPayeeAcctName());
                listsAcctSingleReqListDTOs.add(dctDeList);
                listsAcctSingleReqListDTOs.add(dctCrList);
            }
        }
        factReqDTO.setList(listsAcctSingleReqListDTOs);

    }

    /**
     * 校验短信验证码
     *
     * @param reqDTO
     */
    private void chkVrfyMsgCode(MLppPayRefundReqDTO reqDTO) {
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
     * 登记数据库
     *
     * @param reqDTO
     * @return
     * @throws Exception
     */
    private BookDO preRegBookJrnl(MLppPayRefundReqDTO reqDTO, BookDO origBookDO, boolean isOnline) {
        BookDO bookDO = new BookDO();
        bookDO.setPlatDate(PubUtil.getPlatDate());
        bookDO.setPlatSeq((String) PubUtil.getLocalMap().get("PLAT_SEQ"));
        bookDO.setReqDate(SysHeadUtil.getChnlDate());
        bookDO.setReqSeq(SysHeadUtil.getChnlSeq());
        bookDO.setClrDate(PubUtil.getPlatDate());
        // 交易时间
        bookDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        bookDO.setRespDate(PubUtil.getPlatDate());
        bookDO.setRespSeq((String) PubUtil.getLocalMap().get("RESP_SEQ"));
        bookDO.setTranTp(BookDOConst.TRAN_TP_RTN_PAY); // 03-退费交易类型
        // 交易代码
        bookDO.setTranCode((String) ElemUtil.get("__GDTA_FORMAT[0].__GDTA_SVCNAME"));
        bookDO.setTranStat(BookDOConst.TRAN_STAT_INIT);// 预计
        bookDO.setHostStat(BookDOConst.HOST_STAT_INIT);
        bookDO.setDctFlg(origBookDO.getDctFlg());
        bookDO.setDctStat(BookDOConst.DCT_STAT_INIT);
        bookDO.setOthStat(BookDOConst.OTH_STAT_INIT);
        // 退费交易的渠道还登记原缴费交易的渠道号。方便后续清算进行判断。
//		bookDO.setChnlNo(SysHeadUtil.getChnlNo());
        bookDO.setChnlNo(origBookDO.getChnlNo());
        bookDO.setCustNo(origBookDO.getCustNo());
        bookDO.setOpenId(origBookDO.getOpenId());
        //展示班级
        bookDO.setMidRmrk(origBookDO.getMidRmrk());
//		bookDO.setSeqTp(BookDOConst.SEQ_TYPE_NORMAL);
        bookDO.setSeqTp(origBookDO.getSeqTp());
        bookDO.setLegaNo("");
        bookDO.setBusiNo(LocalHeadUtil.getBusiNo());
        bookDO.setBusiName(ParaBusiBaseDO.getBusiName());
        bookDO.setEntrNo(ParaBusiBaseDO.getMainEntrNo());
        bookDO.setEntrName(ParaBusiBaseDO.getMainEntrName());
        bookDO.setLegaNo(origBookDO.getLegaNo());

        // 这个标识暂时配置了是否清算。默认是清算。后面根据实际情况再重新赋值。
        bookDO.setChkStat(BookDOConst.CHK_STAT_TODO);
        ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
        // 补录流水，是收单系统发起，本系统不记账。账号都取原付款信息
        if (BookDOConst.SEQ_TYPE_ADDED.equals(origBookDO.getSeqTp())) {
            bookDO.setPayAcct(origBookDO.getPayeeAcct());
            bookDO.setPayAcctName(origBookDO.getPayeeAcctName());
        } else {
            // 非联网缴费的退费，付款账户为合作单位对公账户。
            bookDO.setBelongBrch(paraEntrDO.getEntrAcctBank());
            // 根据退费规则进行收付款账号赋值。
            // 1、若退费规则是直接退款，且退款日期非当日。则借：缴费单位账户， 贷：客户账；
            // 2、非直接退费。或者直接退费且退费日期等于缴费日期。借：缴费平台内部户，贷客户账。
            // 非联网缴费的退费，付款账户为合作单位对公账户。

            String rtnTp = ClrRulDO.RTN_TP_INER;
            // 联网缴费根据配置参数查询T_MLPP_CLR_RUL获取是否付款账户：1-单位账户直接退费;2-内部户退费;3-垫款户退费;4-不允许退费
            ClrRulDO clrRulDO = ClrRulDao.getInstance().getClrRulDO(bookDO.getBusiNo());
            if (clrRulDO == null) { // 如果未配置，默认借：内部户。
//					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务参数表T_MLPP_CLR_RUL不存在对应的退款参数，请配置。");
            } else {
                rtnTp = clrRulDO.getRfndTp();
            }
            // 对公户直接退款,非当日退款。
            if (!bookDO.getPlatDate().equals(origBookDO.getPlatDate()) && ClrRulDO.RTN_TP_ENTR.equals(rtnTp)) {
                if (origBookDO.getSeqTp().equals(BookDOConst.SEQ_TYPE_NORMAL)) {
                    bookDO.setPayAcctName(paraEntrDO.getEntrAcctName());
                    bookDO.setPayAcct(paraEntrDO.getEntrAcct());
                    bookDO.setBelongBrch(paraEntrDO.getEntrAcctBank()); // 此种情况，该笔退费不参与清算。
                    bookDO.setChkStat(BookDOConst.CLR_STAT_NOT_DO);
                } else {
                    bookDO.setPayAcctName(origBookDO.getPayeeAcctName());
                    bookDO.setPayAcct(origBookDO.getPayeeAcct());
                    bookDO.setBelongBrch(origBookDO.getBelongBrch());
                }

            } else if (!bookDO.getPlatDate().equals(origBookDO.getPlatDate()) && ClrRulDO.RTN_TP_TMP.equals(rtnTp)) {
                // 临时户退款
                bookDO.setPayAcctName(clrRulDO.getTempAcctName());
                bookDO.setPayAcct(clrRulDO.getTempAcct());
            } else if (ClrRulDO.RTN_TP_INER.equals(rtnTp)) {
                // 内部户退款
                bookDO.setPayAcctName(origBookDO.getPayeeAcctName());
                bookDO.setPayAcct(origBookDO.getPayeeAcct());
                bookDO.setBelongBrch(origBookDO.getBelongBrch());
            } else {
                // 内部户退款
                bookDO.setPayAcctName(origBookDO.getPayeeAcctName());
                bookDO.setPayAcct(origBookDO.getPayeeAcct());
                bookDO.setBelongBrch(origBookDO.getBelongBrch());
//                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务参数表T_MLPP_CLR_RUL配置退款参数不合法，请检查。");
            }
        }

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
        bookDO.setTotAmt(origBookDO.getTotAmt());
        bookDO.setPrctlAmt(origBookDO.getPrctlAmt());
        bookDO.setDctAmt(origBookDO.getDctAmt());
        bookDO.setAmt(origBookDO.getAmt());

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
        bookDO.setOweMonth(origBookDO.getOweMonth());
        bookDO.setCtctPhoneNo(origBookDO.getCtctPhoneNo());
        bookDO.setChkFlg(BookDOConst.CHK_FLG_Y);// 对账标志

        bookDO.setErrTp(BookDOConst.ERR_TYPE_OK);
        bookDO.setProcNum(0);

        // 登记原缴费交易的平台日期和平台流水
        bookDO.setRevsDate(origBookDO.getPlatDate());
        bookDO.setRevsSeq(origBookDO.getPlatSeq());

        bookDO.setLockStat(BookDOConst.LOCK_STAT_NO);
        bookDO.setMsgClob(reqDTO.getMsgClob());
        bookDO.setShortRmrk(SysHeadUtil.getReqIP());
        BookDao.getInstance().insertBook(bookDO);
        DBUtil.commit();
        return bookDO;
    }

    /**
     * 交易前检查
     *
     * @param reqDTO
     * @return
     */
    public BookDO chkPayRefundBefore(MLppPayRefundReqDTO reqDTO) {
        String platDate = PubUtil.getPlatDate();
        BookDO orgBookDO = BookDao.getInstance().getBookByPlatDateSeq(reqDTO.getPlatSeq(), reqDTO.getPlatDate());
        if (orgBookDO == null) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原缴费信息不存在。");
        }
        if (StringTool.isNullOrEmpty(orgBookDO.getClrDate())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "迁移缴费数据，不能退费");
        }
        if (!orgBookDO.getBusiNo().equals(reqDTO.getBusiNo())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "退费交易商户编号与原缴费交易不一致");
        }

        if (!BookDOConst.TRAN_STAT_SUCC.equals(orgBookDO.getTranStat())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易状态非成功，不能退费。");
        }

        // 检查是否已退费。
        if (BookDOConst.REF_STAT_SUCC.equals(orgBookDO.getRfndStat())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "已全额退费，不能再次退费。");
        }

        // 检查是否已退费。
        if (BookDOConst.REF_STAT_FAIL.equals(orgBookDO.getRfndStat())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "已部分退费，不能再次退费。");
        }

        // 现金交易不能退费
        if (BookDOConst.PAY_TYPE_CASH.equals(orgBookDO.getPayTp())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原缴费使用现金付款不能进行退费");
        }

        if (!BookDOConst.TRAN_TP_OFFLINE_PAY.equals(orgBookDO.getTranTp())
                && !BookDOConst.TRAN_TP_PAY.equals(orgBookDO.getTranTp())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原交易非缴费交易");
        }

        if (!LppsUtils.LPPS_CHNL.equals(SysHeadUtil.getChnlNo())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非缴费平台渠道不能发起退费");
        }

        // 检查是否存在退费异常的记录。跟收单系统确认，只要存在调用收单系统失败的退费交易，则不允许当天再次发起退费，只有等本次退费完成后才能继续发起退费。
        BookDO whereBookDO = new BookDO();
        whereBookDO.setRevsDate(reqDTO.getPlatDate());
        whereBookDO.setRevsSeq(reqDTO.getPlatSeq());
        whereBookDO.setBusiNo(reqDTO.getBusiNo());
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
//		// 规则检查1：新增当天轧差额的计算。当日所有的退费金额汇总必须小于等于当日所有的缴费总金额。
//		String sqlTmp = String.format("SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, TRAN_TP "
//				+ " FROM T_MLPP_BOOK"
//				+ " WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND CHK_STAT!='%s' GROUP BY TRAN_TP",
//				platDate, platDate, orgBookDO.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, BookDOConst.CLR_STAT_NOT_DO);
//		PubTotTmp pubTotTmp = countPubTmpTot(sqlTmp);
//		if (LppsUtils.compareAmt(pubTotTmp.getTotAmt(), pubTotTmp.getRfndAmt()) < 0) {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日退费交易总额超过当日缴费总额，不能退费。");
//		}
        // 规则检查2：若清算模式为非直接退费，则只允许当日退费。内部户到客户账 （如果清算方式为按手续费渠道清算，当日收单缴费1000，
        // 退费800（原缴费渠道为手机银行）那么这种情况清算时候一笔轧差额为1000， 一笔轧差额为-800，会有问题。）

//		if (clrRulDO == null
//				|| (!ClrRulDO.RTN_TP_ENTR.equals(clrRulDO.getRfndTp()) && platDate.equals(orgBookDO.getClrDate()))) {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该商户只允许退当日缴费记录，隔日不允许退费。");
//		}
        ClrRulDO clrRulDO = ClrRulDao.getInstance().getClrRulDO(orgBookDO.getBusiNo());
        //检查规则 如果清算模式为直接退费 且为非当日退费 不进行校验；其余情况（非直接颓废 非当日、直接退费 当日、非直接退费 当日）均需要检查 当日缴费金额是否大于当日颓废金额+该笔退费金额
        if (!(ClrRulDO.RTN_TP_ENTR.equals(clrRulDO.getRfndTp()) && !platDate.equals(orgBookDO.getClrDate()))) {
            // 规则检查3：原缴费是非补录类型缴费 检查当日（非收单渠道）非补录类型缴费总金额大于等于已退费总金额+该笔退费金额
            if (BookDOConst.SEQ_TYPE_NORMAL.equals(orgBookDO.getSeqTp())) {
                String sqlTmp = String.format(
                        "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT, SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT, TRAN_TP "
                                + " FROM T_MLPP_BOOK"
                                + " WHERE PLAT_DATE ='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND SEQ_TP='%s' AND CHK_STAT!='%s'  GROUP BY TRAN_TP",
                        platDate, orgBookDO.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, BookDOConst.SEQ_TYPE_NORMAL, BookDOConst.CLR_STAT_NOT_DO);
                PubTotTmp pubTmpTot = countPubTmpTot(sqlTmp);
                double totRfndAMT = LppsUtils.add(pubTmpTot.getRfndAmt(), orgBookDO.getTotAmt());
                if (LppsUtils.compareAmt(pubTmpTot.getTotAmt(), totRfndAMT) < 0) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日退费交易总额超过当日缴费总额，不能退费。");
                }
            } else {
                // 规则检查4:原缴费是非补录类型缴费 检查当日（非收单渠道）非补录类型缴费总金额大于等于已退费总金额+该笔退费金额
                String sqlTmp = String.format(
                        "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT, SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT, TRAN_TP "
                                + " FROM T_MLPP_BOOK"
                                + " WHERE PLAT_DATE ='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND SEQ_TP!='%s' GROUP BY TRAN_TP",
                        platDate, orgBookDO.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, BookDOConst.SEQ_TYPE_NORMAL);
                PubTotTmp pubTmpTot = countPubTmpTot(sqlTmp);
                double totRfndAMT = LppsUtils.add(pubTmpTot.getRfndAmt(), orgBookDO.getTotAmt());
                if (LppsUtils.compareAmt(pubTmpTot.getTotAmt(), totRfndAMT) < 0) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日退费交易总额超过当日缴费总额，不能退费。");
                }
            }
        }
        return orgBookDO;
    }

    /**
     * 查询核心记账状态
     */
    public void qryTransStat(BookDO bookDO) {
        try {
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
        } catch (Exception e) {
            throw e;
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

    public static PubTotTmp countPubTmpTot(String sql) {
        String pubTabName = "T_TOT_TMP";
        ElemUtil.delete(pubTabName);
        int rec = DBUtil.executeSelect(sql, pubTabName);
        PubTotTmp pubTotTmp = new PubTotTmp();
        for (int i = 0; i < rec; i++) {
            PubTotTmp tmp = new PubTotTmp(i);
            if (!BookDOConst.TRAN_TP_RTN_PAY.equals(tmp.getTranTp())) {
                pubTotTmp.setTotNum(tmp.getTotNum() + pubTotTmp.getTotNum());
                pubTotTmp.setTotAmt(LppsUtils.add(pubTotTmp.getTotAmt(), tmp.getTotAmt()));
                pubTotTmp.setFeeAmt(LppsUtils.add(pubTotTmp.getFeeAmt(), tmp.getFeeAmt()));
                pubTotTmp.setDctAmt(LppsUtils.add(pubTotTmp.getDctAmt(), tmp.getDctAmt()));
                pubTotTmp.setAmt(LppsUtils.add(pubTotTmp.getAmt(), tmp.getAmt()));
            } else {
                pubTotTmp.setRfndAmt(LppsUtils.add(tmp.getTotAmt(), pubTotTmp.getRfndAmt()));
                pubTotTmp.setRfndNum(tmp.getTotNum() + pubTotTmp.getTotNum());
            }
        }
        return pubTotTmp;
    }
}
