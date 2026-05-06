package com.adtec.starring_abf.busi.mlpp.pub.chk.service;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.exception.SysErr;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.*;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.PubTotTmp;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardClrCountDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardClrCountDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.*;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.*;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 清算服务
 *
 * @author sunlu8719
 */
public class MLppClrTaskService {
    // 单例模式
    private static MLppClrTaskService inst = null;

    // 构造方法访问权限为protected, 允许从这个类继承
    protected MLppClrTaskService() {
    }

    public static synchronized MLppClrTaskService getInstance() {
        if (inst == null) {
            inst = new MLppClrTaskService();
        }
        return inst;
    }

    // 清算交易调用1650通用记账对账数据区值
    public static final String LPPS_CHK_DATA_FOR_CLR = "LPPS_CLR_DEAL";
    // 差错交易调用1650通用记账对账数据区值
    public static final String LPPS_CHK_DATA_FOR_ERR = "LPPS_ERR_DEAL";

    public static final String pubTabName = "T_TOT_TMP";

    public void chkClrTaskMainProc() {
        TrcLog.info(PubUtil.getLogFile(),"进入清算流程");
        // 1、初始化银行优惠记账明细任务。
        chkClrTaskProcDtlInit();
        // 2、优惠记账处理
        chkClrTaskProcDct();
        // 3、收单记账处理
        chkClrTaskProcPos();
        // 4、根据业务编号初始化合作单位清算明细
        // 后续会有退费的交易，退费的交易汇总后需要从清算金额进行扣减。记得修改！！！！
        chkClrTaskProcClrInit();
        // 5、根据业务编号分别对合作单位清算处理。
        chkClrTaskProcOth();

    }

    /**
     * 初始化行内优惠记账明细任务。 清算日期范围内的缴费交易，如果客户使用了营销平台的优惠券等优惠信息，则给合作商户清算前，必须要先将
     * 此部分优惠金额从优惠券绑定的优惠账户划转到缴费平台内部账户中，因为营销平台只负责核销优惠券不会去记账，所以此步操作要由生活缴费平台去完成。
     */
    public void chkClrTaskProcDtlInit() {
        ClrCtrlDao instance = ClrCtrlDao.getInstance();
        String logFile = PubUtil.getLogFile();
        // 1、检查待处理的清算任务
        List<ClrCtrlDO> taskLists = instance.listWaitDealClrCtrlDO(ClrCtrlDO.STAT_INIT, ClrCtrlDO.LOCK_NO);
        if (taskLists == null || taskLists.size() == 0) {
            return;
        }
        for (ClrCtrlDO clrCtrlDo : taskLists) {
            TrcLog.info(logFile, "准备处理日期%s，业务编号[%s]的清算任务", clrCtrlDo.getClrDate(), clrCtrlDo.getBusiNo());
            int rec = 0;
            long ser = 0;
            boolean lockFlg = false;
            try {
                // 检查对账任务是否完成。
                ChkTaskDO whereChkTaskDO = new ChkTaskDO();
                whereChkTaskDO.setTaskNo(ChkTaskDO.CHK_ALL);
                whereChkTaskDO.setBusiNo(clrCtrlDo.getBusiNo());
                // T+1清算需求调整
                // begin，清算日期代表哪一天清算的，不再代表是清算的哪一天的，但是对账任务表的中日期仍然为数据的日期。需要进行调整。先获取清算日期前一天
                // 否则需要查询从最近一个工作日到被清算日期区间的对账任务是否已经完成。
                String strDate = clrCtrlDo.getStrDate();
                String endDate = clrCtrlDo.getEndDate();
                TrcLog.info(logFile,
                        "需要检查开始日期;" + clrCtrlDo.getStrDate() + "到结束日期：" + clrCtrlDo.getEndDate() + "区间的对账任务是否全部完成。");
                boolean checkTaskAllSucc = ChkTaskDao.getInstance().checkTaskAllSucc(whereChkTaskDO,
                        clrCtrlDo.getStrDate(), clrCtrlDo.getEndDate());
                if (!checkTaskAllSucc) {
                    TrcLog.info(logFile, "日期%s对账任务尚未完成，不能进行清算任务", clrCtrlDo.getClrDate());
                    continue;
                }
                // T+1清算修改end

                // 1、锁定任务。
                rec = instance.updateChkTaskForLockStat(clrCtrlDo, ClrCtrlDO.LOCK_NO, ClrCtrlDO.LOCK_YES,
                        clrCtrlDo.getStat());
                if (rec != 1) {
                    TrcLog.info(logFile, "锁定任务失败，clrDate=%s, 业务编号=%s", clrCtrlDo.getClrDate(), clrCtrlDo.getBusiNo());
                    continue;
                }
                lockFlg = true;

                // !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
                clrCtrlDo.setLockStat(ClrCtrlDO.LOCK_YES);

                // 检查优惠登记簿是否有银行承担优惠金额记录。按照业务编号进行分别处理
                // T1清算调整，增加了清算开始日期和结束日期
                String sqlTmp = String.format(
                        "SELECT DCT_BANK_ACCT AS ACCT, DCT_BANK_ACCT_NAME AS ACCT_NAME, COUNT(*) AS TOT_NUM , SUM(DCT_BANK_AMT) AS TOT_AMT FROM %s "
                                + " WHERE BUSI_NO='%s' AND DCT_STAT='%s' AND CHK_STAT='%s' AND DCT_BANK_AMT>0 "
                                + " AND (PLAT_DATE, PLAT_SEQ ) IN "
                                + " (SELECT PLAT_DATE, PLAT_SEQ FROM T_MLPP_BOOK WHERE CLR_DATE>='%s' AND CLR_DATE <='%s' AND TRAN_STAT='%s' AND BUSI_NO='%s' ) "
                                + " GROUP BY DCT_BANK_ACCT, DCT_BANK_ACCT_NAME",
                        "T_MLPP_DCT_BOOK", clrCtrlDo.getBusiNo(), BookDOConst.DCT_STAT_SUCC, "11", strDate, endDate,
                        BookDOConst.TRAN_STAT_SUCC, clrCtrlDo.getBusiNo());

                ElemUtil.delete("T_TOT_TMP");
                TrcLog.info(logFile, "统计优惠信息：" + sqlTmp);
                rec = DBUtil.executeSelect(sqlTmp, "T_TOT_TMP");
                for (int i = 0; i < rec; i++) {
                    ClrDtlDO clrDtlDO = new ClrDtlDO();
                    PubTotTmp pubTotTmp = new PubTotTmp(i);
                    clrDtlDO.setClrDate(clrCtrlDo.getClrDate());
                    clrDtlDO.setBusiName(clrCtrlDo.getBusiName());
                    clrDtlDO.setBusiNo(clrCtrlDo.getBusiNo());
                    clrDtlDO.setTranTp(ClrDtlDO.CLR_BANK_DCT); // 1-银行承担优惠清算
                    clrDtlDO.setRuleTp(ClrDtlDO.RULE_ALL);// 0-全部清算
                    clrDtlDO.setSer(++ser);
                    clrDtlDO.setChnlNo(""); //
                    clrDtlDO.setTotNum(pubTotTmp.getTotNum());
                    clrDtlDO.setTotAmt(pubTotTmp.getTotAmt());
                    clrDtlDO.setTranAmt(pubTotTmp.getTotAmt());
                    clrDtlDO.setPayAcct(pubTotTmp.getAcct());
                    clrDtlDO.setPayAcctName(pubTotTmp.getAcctName());
                    clrDtlDO.setPayeeAcct(clrCtrlDo.getIntrmAcct()); // 收款账户为内部户
                    clrDtlDO.setPayeeAcctName(clrCtrlDo.getIntrmAcctName());
                    clrDtlDO.setDctBankAmt(clrDtlDO.getTranAmt());
                    clrDtlDO.setDctBankAcct(clrDtlDO.getPayAcct());
                    clrDtlDO.setDctBankAcctName(clrDtlDO.getPayAcctName());
                    clrDtlDO.setStat(ClrDtlDO.STAT_INIT);
                    clrDtlDO.setLockStat("N");
                    clrDtlDO.setProcNum(0);
                    clrDtlDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

                    // 待定。。。。。。。。
                    // 场景一：当日退费，优惠核销和冲正会相互抵消，不会计算对应营销优惠金额。（无需处理）
                    // 场景二：非当日退费。
                    // (1)若退费交易已将资金退回到优惠账户（无需处理）
                    // (2)若退费交易没有将资金退回优惠账户，则需要进行轧差。若轧差金额为正，借：优惠账户，贷：内部户（即核销优惠金额大于退款金额。）；否则，借：内部户，贷优惠账户。（退款金额大于核销优惠金额）

                    // 登记明细记录
                    ClrDtlDao.getInstance().insertClrlDtl(clrDtlDO);
                }

                // 获取隔日退款的 需要退给银行垫资户的金额
                sqlTmp = String.format(
                        "SELECT DCT_BANK_ACCT AS ACCT, DCT_BANK_ACCT_NAME AS ACCT_NAME, COUNT(*) AS TOT_NUM , SUM(DCT_BANK_AMT) AS TOT_AMT FROM %s "
                                + " WHERE BUSI_NO='%s' AND CHK_STAT='%s' AND PLAT_DATE<'%s' AND DCT_BANK_AMT>0 "
                                + " AND (PLAT_DATE, PLAT_SEQ ) IN "
                                + " (SELECT REVS_DATE, REVS_SEQ FROM T_MLPP_BOOK WHERE CLR_DATE>='%s' AND CLR_DATE <='%s' AND TRAN_STAT='%s' AND BUSI_NO='%s' "
                                + " AND TRAN_TP = '%s' ) "
                                + " GROUP BY DCT_BANK_ACCT, DCT_BANK_ACCT_NAME",
                        "T_MLPP_DCT_BOOK", clrCtrlDo.getBusiNo(),ChkConst.CHK_STAT_EQUAL, strDate, strDate, endDate,
                        BookDOConst.TRAN_STAT_SUCC, clrCtrlDo.getBusiNo(),BookDOConst.TRAN_TP_RTN_PAY);

                ElemUtil.delete("T_TOT_TMP");
                TrcLog.info(logFile, "统计银行承担优惠回退金额：" + sqlTmp);
                rec = DBUtil.executeSelect(sqlTmp, "T_TOT_TMP");
                for (int i = 0; i < rec; i++) {
                    ClrDtlDO clrDtlDO = new ClrDtlDO();
                    PubTotTmp pubTotTmp = new PubTotTmp(i);
                    clrDtlDO.setClrDate(clrCtrlDo.getClrDate());
                    clrDtlDO.setBusiName(clrCtrlDo.getBusiName());
                    clrDtlDO.setBusiNo(clrCtrlDo.getBusiNo());
                    clrDtlDO.setTranTp(ClrDtlDO.CLR_RTN); // 4-退费
                    clrDtlDO.setRuleTp(ClrDtlDO.RULE_ALL);// 0-全部清算
                    clrDtlDO.setSer(++ser);
                    clrDtlDO.setChnlNo(""); //
                    clrDtlDO.setTotNum(pubTotTmp.getTotNum());
                    clrDtlDO.setTotAmt(pubTotTmp.getTotAmt());
                    clrDtlDO.setTranAmt(pubTotTmp.getTotAmt());
                    clrDtlDO.setPayAcct(clrCtrlDo.getIntrmAcct());
                    clrDtlDO.setPayAcctName(clrCtrlDo.getIntrmAcctName());
                    clrDtlDO.setPayeeAcct(pubTotTmp.getAcct()); // 收款账户为银行垫资户
                    clrDtlDO.setPayeeAcctName(pubTotTmp.getAcctName());
                    clrDtlDO.setDctBankAmt(clrDtlDO.getTranAmt());
                    clrDtlDO.setDctBankAcct(clrDtlDO.getPayAcct());
                    clrDtlDO.setDctBankAcctName(clrDtlDO.getPayAcctName());
                    clrDtlDO.setStat(ClrDtlDO.STAT_INIT);
                    clrDtlDO.setLockStat("N");
                    clrDtlDO.setProcNum(0);
                    clrDtlDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

                    // 待定。。。。。。。。
                    // 场景一：当日退费，优惠核销和冲正会相互抵消，不会计算对应营销优惠金额。（无需处理）
                    // 场景二：非当日退费。
                    // (1)若退费交易已将资金退回到优惠账户（无需处理）
                    // (2)若退费交易没有将资金退回优惠账户，则需要进行轧差。若轧差金额为正，借：优惠账户，贷：内部户（即核销优惠金额大于退款金额。）；否则，借：内部户，贷优惠账户。（退款金额大于核销优惠金额）

                    // 登记明细记录
                    ClrDtlDao.getInstance().insertClrlDtl(clrDtlDO);
                }

                clrCtrlDo.setStat(ClrCtrlDO.STAT_WAIT_DCT);
            } catch (Exception e) {
                DBUtil.rollback();
                e.printStackTrace(BaseLog.getExpOut());
                if (e instanceof BaseException) {
                    BaseException bex = (BaseException) e;
                    clrCtrlDo.setRetCode(bex.getErrorCode());
                    clrCtrlDo.setRetMsg(bex.getErrorDesc());
                } else {
                    clrCtrlDo.setRetCode(CommUtil.ERROR_NORMAL);
                    clrCtrlDo.setRetMsg(e.getMessage());
                }
            } finally {
                if (lockFlg) {
                    // 释放锁定状态。
                    clrCtrlDo.setLockStat(ChkTaskDO.LOCK_NO);
                    clrCtrlDo.setProcNum(clrCtrlDo.getProcNum() + 1);
                    ClrCtrlDO whereClrTaskDO = new ClrCtrlDO();
                    whereClrTaskDO.setClrDate(clrCtrlDo.getClrDate());
                    whereClrTaskDO.setBusiNo(clrCtrlDo.getBusiNo());
                    whereClrTaskDO.setLockStat(ClrCtrlDO.LOCK_YES);
                    instance.updateClrCtrl(clrCtrlDo, whereClrTaskDO);
                    DBUtil.commit();
                }
            }
        }
    }

    /**
     * 处理优惠记账
     */
    @SuppressWarnings("unused")
    public void chkClrTaskProcDct() {
        ClrCtrlDao instance = ClrCtrlDao.getInstance();
        String logFile = PubUtil.getLogFile();
        // 获取待处理的优惠记账任务。
        List<ClrCtrlDO> taskLists = instance.listWaitDealClrCtrlDO(ClrCtrlDO.STAT_WAIT_DCT, ClrCtrlDO.LOCK_NO);
        if (taskLists == null || taskLists.size() == 0) {
            return;
        }
        TrcLog.info(logFile, "准备处理银行承担优惠资金部分。。。");
        for (ClrCtrlDO clrCtrlDo : taskLists) {
            int rec = 0;
            boolean lockFlg = false;
            try {
                lockFlg = false;
                // 1、锁定任务。
                rec = instance.updateChkTaskForLockStat(clrCtrlDo, ClrCtrlDO.LOCK_NO, ClrCtrlDO.LOCK_YES,
                        clrCtrlDo.getStat());
                if (rec != 1) {
                    TrcLog.info(logFile, "锁定任务失败，clrDate=%s, taskNo=%s", clrCtrlDo.getClrDate(), clrCtrlDo.getStat());
                    continue;
                }
                lockFlg = true;
                TrcLog.info(logFile, "锁定任务成功。。。");
                // !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
                clrCtrlDo.setLockStat(ClrCtrlDO.LOCK_YES);

                int num = 0;
                // 获取待处理的清算明细记录
                ClrDtlDao clrDtlDao = ClrDtlDao.getInstance();
                List<ClrDtlDO> listWaitDealClrDtlDO = clrDtlDao.listAllWaitDealClrDtlDO(clrCtrlDo.getClrDate(),
                        clrCtrlDo.getBusiNo(), ClrDtlDO.CLR_BANK_DCT,ClrDtlDO.CLR_RTN);
                TrcLog.info(logFile, "待处理银行承担优惠明细记录数：" + listWaitDealClrDtlDO.size());
                if (listWaitDealClrDtlDO == null || listWaitDealClrDtlDO.size() == 0) {
                    TrcLog.info(logFile, "没有待处理的优惠明细记录");
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_WAIT_POS);
                } else {
                    for (ClrDtlDO list : listWaitDealClrDtlDO) {
                        // 初始状态到核心记账
                        if (ClrDtlDO.STAT_INIT.equals(list.getStat())) {
                            TrcLog.info(logFile, "准备调用1650进行优惠记账...");
                            FActQryAcctInfoResDTO acctInfoResDTO = null;
                            boolean chkFinshed = false;
                            try {
                                //如果是借 银行垫资户 贷 生活缴费平台内部户  需要检查银行垫资户的账户余额
                                if(list.getTranTp().equals(ClrDtlDO.CLR_BANK_DCT)){
                                    // 检查账户余额是否充足.
                                    String msg = "";
                                    try {
                                        boolean chkBalFlg = LppsUtils.chkAcctBalIsCanPay(list.getPayAcct(),
                                                list.getTranAmt(), acctInfoResDTO);
                                        TrcLog.info(logFile, "银行承担优惠账户余额检查结果：" + chkBalFlg);
                                        // 余额不足
                                        if (!chkBalFlg) {
                                            TrcLog.info(logFile, "银行承担优惠账户余额不足");
                                            list.setStat(ClrDtlDO.STAT_FAIL);
                                            list.setRetCode("81001002");
                                            list.setRetMsg("账户余额不足");
                                            clrCtrlDo.setRetCode(list.getRetCode());
                                            clrCtrlDo.setRetMsg(list.getRetMsg());
                                            // 发送告警短信
                                            msg = "生活缴费平台业务名称[" + clrCtrlDo.getBusiName() + "],清算日期[" + list.getClrDate()
                                                    + "]银行承担优惠账户[" + list.getPayAcct() + "]余额不足，请及时处理";
                                            LppsUtils.sendWarnMsg(msg, null, null);
                                            throw PubUtil.getBaseException("81001002", list.getPayAcct());
                                        }
                                    } catch (Exception e) {
                                        msg = "生活缴费平台业务名称[" + clrCtrlDo.getBusiName() + "],清算日期[" + list.getClrDate()
                                                + "]查询银行承担优惠账户[" + list.getPayAcct() + "]信息异常，请及时处理";
                                        list.setStat(ClrDtlDO.STAT_FAIL);
                                        list.setRetCode("81001004");
                                        list.setRetMsg("账户信息查询失败:" + e.getMessage());
                                        clrCtrlDo.setRetCode(list.getRetCode());
                                        clrCtrlDo.setRetMsg(list.getRetMsg());
                                        LppsUtils.sendWarnMsg(msg, null, null);
                                        throw e;
                                    }
                                }

                                chkFinshed = true;
                                // 准备调核心1650记账
                                list.setReqDate(DateTool.getNowDate());
                                list.setReqSeq(LppsUtils.getLfBankSeq());
                                FActTranAcctSingleReqDTO reqDto = new FActTranAcctSingleReqDTO();
                                reqDto.setDeAcct(list.getPayAcct());
                                reqDto.setDeAcctName(list.getPayAcctName());
                                reqDto.setCrAcct(list.getPayeeAcct());
                                reqDto.setCrAcctName(list.getPayeeAcctName());
                                reqDto.setPayTp("1");// 1转账
                                reqDto.setTranAmt(list.getTranAmt());

                                // 根据业务编号获取业务的参数信息。
                                Map<String, Object> busiPara = PubUtil.getBusiPara(list.getBusiNo());
                                String busiKdNo = (String) busiPara.get("BusiKdNo");
                                reqDto.setBusiKdNo(busiKdNo);
                                // 摘要代码和摘要描述
                                String sumCode = (String) busiPara.get("SumCode");
                                reqDto.setSumCode(sumCode);
                                String SumDesc = (String) busiPara.get("SumDesc");
                                reqDto.setSumDesc(SumDesc);

                                // 账户类型赋值.客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户
                                String deAcctTp = "02";
                                if (acctInfoResDTO != null) {
                                    // 内部户
                                    if ("TA".equals(acctInfoResDTO.getAcctMode())) {
                                        deAcctTp = "03";
                                    } else {
                                        deAcctTp = acctInfoResDTO.getCustTp();
                                    }
                                }
                                reqDto.setDeAcctTp(deAcctTp);
                                reqDto.setCrAcctTp("03");

                                // 对手金融机构字段赋值。
                                reqDto.setCrOrgName("廊坊银行股份有限公司");
                                reqDto.setCrOrgTp("13");
                                String crOrgCode = "";
                                if (!StringTool.isNullOrEmpty(reqDto.getCrAcct()) && reqDto.getCrAcct().length() > 6) {
                                    crOrgCode = reqDto.getCrAcct().substring(0, 6);
                                }
                                reqDto.setCrOrgCode(crOrgCode); // 取内部户的开户机构号,内部户前6位是开户机构

                                reqDto.setChkData(LPPS_CHK_DATA_FOR_CLR + "_" + list.getBusiNo());
                                FActTranAcctSingleResDTO callFActTranAcctSingle = HostService.getInstance()
                                        .callFActTranAcctSingle(reqDto, list.getReqDate(), list.getReqSeq());
                                TrcLog.info(logFile, "银行承担优惠记账成功,清算日期:" + list.getClrDate() + ",业务编号:"
                                        + list.getBusiNo() + ",交易金额:" + list.getTranAmt());
                                list.setStat(ClrDtlDO.STAT_SUCC);
                                list.setRetCode(CommUtil.SUCCESS_CODE);
                                list.setRetMsg("交易成功");
                                // 更新核心记账日期和记账流水
                                list.setHostDate(callFActTranAcctSingle.getHostDate());
                                list.setHostSeq(callFActTranAcctSingle.getHostSeq());
                                // 累计成功笔数
                                num++;
                            } catch (BaseException e) {
                                e.printStackTrace(BaseLog.getExpOut());
                                if (chkFinshed) { // 账户余额检查通过了。
                                    String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
                                    // 超时判断
                                    if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())
                                            || CommUtil.ERROR_TIME_OUT.equals(retCode)) {
                                        list.setRetCode(CommUtil.ERROR_TIME_OUT);
                                        list.setStat(ClrDtlDO.STAT_TIMEOUT);

                                        // 交易超时再次发送交易状态查询。 !!!!!!
                                        qryTransStat(list);
                                        // 若查询结果是记账成功，则继续，否则退出。
                                        if (ClrDtlDO.STAT_SUCC.equals(list.getStat())) {
                                            TrcLog.info(logFile, "交易超时，调用1693查询原交易后发现原交易成功.");
                                            // 累计成功笔数
                                            num++;
                                        } else {
                                            list.setStat(ClrDtlDO.STAT_FAIL);
                                            clrCtrlDo.setRetCode(list.getRetCode());
                                            clrCtrlDo.setRetMsg(list.getRetMsg());

                                            // 交易失败，发送监控短信, 不再执行任务了。 !!!!!!
                                            String msg = "生活缴费平台清算日期[" + list.getClrDate() + "],合作单位[" + list.getBusiName() + "]资金清算异常，请及时处理";
                                            LppsUtils.sendWarnMsg(msg, null, null);

                                            // 只要有失败的，就不处理该业务的其他明细（如果有多条）
                                            throw e;
                                        }

                                    } else { // 已经检查过账户余额了 。
                                        list.setRetCode(e.getErrorCode());
                                        list.setRetMsg(e.getErrorDesc());
                                        list.setProcNum(list.getProcNum() + 1);
                                        list.setStat(ClrDtlDO.STAT_FAIL);
                                        clrCtrlDo.setRetCode(list.getRetCode());
                                        clrCtrlDo.setRetMsg(list.getRetMsg());

                                        // 交易失败，发送监控短信, 不再执行任务了。 !!!!!!
                                        String msg = "生活缴费平台清算日期[" + list.getClrDate() + "],合作单位[" + list.getBusiName() + "]资金清算异常，请及时处理";
                                        LppsUtils.sendWarnMsg(msg, null, null);

                                        // 只要有失败的，就不处理该业务的其他明细（如果有多条）
                                        throw e;
                                    }
                                } else {
                                    TrcLog.info(logFile, "账户余额告警短信已发送。。。");
                                }
                            } finally {
                                // 更新记账明细状态信息。
                                clrDtlDao.updateClrlDtl(list);
                                DBUtil.commit();
                            }
                        } else if (ClrDtlDO.STAT_TIMEOUT.equals(list.getStat())
                                || ClrDtlDO.STAT_FAIL.equals(list.getStat())) {
                            // 超时和失败，都到核心查询一次，防止当时核心返回失败，真实情况是核心成功。
                            qryTransStat(list);
                            if (ClrDtlDO.STAT_SUCC.equals(list.getStat())) {
                                TrcLog.info(logFile, "超时交易查询后，发现交易成功。");
                                num++;
                                clrDtlDao.updateClrlDtl(list);
                                DBUtil.commit();
                            } else {
                                TrcLog.info(logFile, "优惠清算交易进行交易状态查询后，甲乙状态仍是失败。");
                                clrDtlDao.updateClrlDtl(list);
                                DBUtil.commit();
                            }

                        } else {
                            TrcLog.info(logFile, "交易状态非待处理或者超时，暂不处理。stat=" + list.getStat());
                        }
                    }
                }

                if (num != listWaitDealClrDtlDO.size()) {
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_DCT_FAIL);
                } else {
                    // 明细全部处理成功
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_WAIT_POS);
                    clrCtrlDo.setRetCode(CommUtil.SUCCESS_CODE);
                    clrCtrlDo.setRetMsg("优惠记账处理成功");
                }

            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
                if (e instanceof BaseException) {
                    BaseException bex = (BaseException) e;
                    clrCtrlDo.setRetCode(bex.getErrorCode());
                    clrCtrlDo.setRetMsg(bex.getErrorDesc());
                } else {
                    clrCtrlDo.setRetCode(CommUtil.ERROR_NORMAL);
                    clrCtrlDo.setRetMsg(e.getMessage());
                }
                // 如果出现异常，并且清算控制表的状态还是待处理的状态，则修改为处理失败。
                if (ClrCtrlDO.STAT_WAIT_DCT.equals(clrCtrlDo.getStat())) {
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_DCT_FAIL);
                }
            } finally {
                if (lockFlg) {
                    // 释放锁定状态。
                    clrCtrlDo.setLockStat(ChkTaskDO.LOCK_NO);
                    clrCtrlDo.setProcNum(clrCtrlDo.getProcNum() + 1);
                    ClrCtrlDO whereClrTaskDO = new ClrCtrlDO();
                    whereClrTaskDO.setClrDate(clrCtrlDo.getClrDate());
                    whereClrTaskDO.setBusiNo(clrCtrlDo.getBusiNo());
                    whereClrTaskDO.setLockStat(ClrCtrlDO.LOCK_YES);
                    instance.updateClrCtrl(clrCtrlDo, whereClrTaskDO);
                    DBUtil.commit();
                }
            }
        }
    }

    /**
     * 处理收单记账。
     */
    public void chkClrTaskProcPos() {
        ClrCtrlDao instance = ClrCtrlDao.getInstance();
        String logFile = PubUtil.getLogFile();

        List<ClrCtrlDO> taskLists = instance.listWaitDealClrCtrlDO(ClrCtrlDO.STAT_WAIT_POS, ClrCtrlDO.LOCK_NO);
        if (taskLists == null || taskLists.size() == 0) {
            return;
        }
        TrcLog.info(logFile, "准备处理收单 资金部分。。。");
        for (ClrCtrlDO clrCtrlDo : taskLists) {
            TrcLog.info(logFile, "准备处理收单记账" + clrCtrlDo.getClrDate());
            int rec = 0;
            boolean lockFlg = false;
            String strDate = clrCtrlDo.getStrDate();
            String endDate = clrCtrlDo.getEndDate();
            try {
                lockFlg = false;
                // 1、锁定任务。
                rec = instance.updateChkTaskForLockStat(clrCtrlDo, ClrCtrlDO.LOCK_NO, ClrCtrlDO.LOCK_YES,
                        clrCtrlDo.getStat());
                if (rec != 1) {
                    TrcLog.info(logFile, "锁定任务失败，clrDate=%s, taskNo=%s", clrCtrlDo.getClrDate(), clrCtrlDo.getStat());
                    continue;
                }
                lockFlg = true;
                // !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
                clrCtrlDo.setLockStat(ClrCtrlDO.LOCK_YES);
                // 检查是否开通收单渠道，如果未开通则跳过。
                if (!LppsUtils.checkPosChnlOPen(clrCtrlDo.getBusiNo())) {
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_WAIT_CLR_INIT);
                    clrCtrlDo.setRetCode(CommUtil.SUCCESS_CODE);
                    clrCtrlDo.setRetMsg("准备汇总商户清算信息");
                    return;
                }
                    TrcLog.info(logFile, "开始处理收单记账" + clrCtrlDo.getClrDate());
                // 检查机制：统计和收单明细中对账状态为11-账平的总金额一致 不一致报错 修改 对账总控为  stat-22 发送告警短信
                // 检查 对账范围日期轧差金额+差错金额是否与收单对账明细汇总(清算金额+手续费)相等
                String pubTabName = "T_MLPP_POS_DTL";
                //收单码牌汇总
                ElemUtil.delete(pubTabName);
                String sqlTmp = String.format("SELECT * FROM T_MLPP_CHK_TASK WHERE CHK_DATE>='%s' AND CHK_DATE<='%s' AND BUSI_NO='%s' AND CHK_STAT='%s' AND TASK_NO='%s' AND BUSI_NO='%s'",
                        strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,ChkTaskDO.LOAD_POS_FILE,clrCtrlDo.getBusiNo());
                rec = DBUtil.executeSelect(sqlTmp, pubTabName);
                TrcLog.info(logFile, "统计收单码牌汇总的sql:%s", sqlTmp);
                double totCardAmt = 0.00;
                for (int i = 0; i < rec; i++) {
                    PosDtlDO posDtlDO = new PosDtlDO(i);
                    double posCardAmt = StringTool.isNullOrEmpty(posDtlDO.getLongRmrk()) ? 0.00 : Double.parseDouble(posDtlDO.getLongRmrk());
                    totCardAmt = LppsUtils.add(totCardAmt, posCardAmt);
                }
                pubTabName = "T_TOT_TMP";
                //本地收单流水汇总
                sqlTmp = String.format(
                        "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT,SUM(FEE_AMT) AS FEE_AMT FROM T_MLPP_BOOK WHERE CLR_DATE>='%s' AND CLR_DATE<='%s' AND SEQ_TP='%s' AND BUSI_NO='%s' AND TRAN_STAT='%s' AND TRAN_TP!='%s'",
                        strDate, endDate, BookDOConst.SEQ_TYPE_ADDED, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, BookDOConst.TRAN_TP_RTN_PAY);
                TrcLog.info(logFile, "统计交易成功，收单本地流水缴费的sql:%s", sqlTmp);
                ElemUtil.delete(pubTabName);
                DBUtil.executeSelect(sqlTmp, pubTabName);
                PubTotTmp totBookTmp = new PubTotTmp(0);
                //本地收单流水退款汇总
                sqlTmp = String.format(
                        "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT FROM T_MLPP_BOOK WHERE CLR_DATE>='%s' AND CLR_DATE<='%s' AND SEQ_TP='%s' AND BUSI_NO='%s' AND TRAN_STAT='%s' AND TRAN_TP='%s'",
                        strDate, endDate, BookDOConst.SEQ_TYPE_ADDED, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, BookDOConst.TRAN_TP_RTN_PAY);
                TrcLog.info(logFile, "统计交易成功，收单本地流水退款的sql:%s", sqlTmp);
                ElemUtil.delete(pubTabName);
                DBUtil.executeSelect(sqlTmp, pubTabName);
                PubTotTmp totRtnTmp = new PubTotTmp(0);
                //收单轧差金额
                double netgAmt = LppsUtils.sub(totBookTmp.getTotAmt(), totRtnTmp.getTotAmt());
                //收单差错金额
                ElemUtil.delete(pubTabName);
                sqlTmp = String.format("SELECT COUNT(*) AS TOT_NUM,SUM(AMT) AS TOT_AMT FROM T_MLPP_ERR_DTL WHERE CLR_DATE>='%s' AND CLR_DATE<='%s' AND BUSI_NO='%s' AND CHNL_NO='%s'",
                        strDate, endDate, clrCtrlDo.getBusiNo(), LppsUtils.POS_CHNL);
                TrcLog.info(logFile, "统计收单差错的sql:%s", sqlTmp);
                DBUtil.executeSelect(sqlTmp, pubTabName);
                PubTotTmp totPosErrTmp = new PubTotTmp(0);
                //差错补录金额-使用PLAT_DATE
                ElemUtil.delete(pubTabName);
                sqlTmp = String.format("SELECT COUNT(*) AS TOT_NUM,SUM(TOT_AMT) AS TOT_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(FEE_AMT) AS FEE_AMT FROM T_MLPP_OFFLINE_DTL WHERE PLAT_DATE>='%s' AND PLAT_DATE<='%s' AND BUSI_NO='%s' AND STAT='%s' AND OPER_STAT='%s' ",
                        strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, OfflineDtlDO.OPER_STAT_ERR_ADD);
                DBUtil.executeSelect(sqlTmp, pubTabName);
                PubTotTmp totPosErrAddTmp = new PubTotTmp(0);
                pubTabName = "T_MLPP_POS_DTL";
                //收单清算文件  汇总金额
                ElemUtil.delete(pubTabName);
                sqlTmp = String.format("SELECT * FROM T_MLPP_CHK_TASK WHERE CHK_DATE>='%s' AND CHK_DATE<='%s' AND BUSI_NO='%s' AND CHK_STAT='%s' AND TASK_NO='%s' AND BUSI_NO='%s'",
                        strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,ChkTaskDO.LOAD_POS_FILE,clrCtrlDo.getBusiNo());
                rec = DBUtil.executeSelect(sqlTmp, pubTabName);
                TrcLog.info(logFile, "统计收单清算文件清算金额-含手续费的sql:%s", sqlTmp);
                double totPosDtlAmt = 0.00;
                for (int i = 0; i < rec; i++) {
                    PosDtlDO posDtlDO = new PosDtlDO(i);
                    TrcLog.info(logFile, "统计收单清算文件清算金额-含手续费的sql:%s", posDtlDO.toString());
                    double posClrTotAmt = StringTool.isNullOrEmpty(posDtlDO.getMidRmrk()) ? 0.00 : Double.parseDouble(posDtlDO.getMidRmrk());
                    totPosDtlAmt = LppsUtils.add(totPosDtlAmt, posClrTotAmt);
                }
                double tot = LppsUtils.add(netgAmt, totPosErrTmp.getTotAmt());
                //轧差金额+差错金额 = 清算文件最终汇总金额
                if (LppsUtils.compareAmt(tot, totPosDtlAmt) != 0) {
                    TrcLog.info(logFile, "汇总收单清算汇总为[%f],汇总本地清算汇总为[%f]", totPosDtlAmt,tot);
                    String msg = "生活缴费平台清算日期[" + clrCtrlDo.getClrDate() + "],合作单位[" + clrCtrlDo.getBusiName() + "]收单明细汇总金额与本地汇总金额不一致，请及时处理";
                    LppsUtils.sendWarnMsg(msg, null, null);
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_POS_FAIL);
                    throw new BaseException(CommUtil.ERROR_CHECK, "收单明细汇总金额与本地汇总金额不符");
                }
                //目前只有非联网缴费才有码牌
                if(!ParaBusiBaseDO.isOnline(clrCtrlDo.getBusiNo())){
                    pubTabName = "T_TOT_TMP";
                    //本地线下本行扫码支付流水汇总与收单码牌汇总比对
                    ElemUtil.delete(pubTabName);
                    sqlTmp = String.format("SELECT COUNT(*) AS TOT_NUM,SUM(TOT_AMT) AS TOT_AMT FROM T_MLPP_OFFLINE_DTL WHERE PLAT_DATE>='%s' AND PLAT_DATE<='%s' AND BUSI_NO='%s' AND STAT='%s' AND OPER_STAT='%s' ",
                            strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, OfflineDtlDO.OPER_STAT_CODE);
                    DBUtil.executeSelect(sqlTmp, pubTabName);
                    PubTotTmp totMaulTmp = new PubTotTmp(0);
                    if (LppsUtils.compareAmt(totMaulTmp.getTotAmt(), totCardAmt) != 0) {
                        TrcLog.info(logFile, "本行线下扫码支付汇总金额与收单清算文件码牌汇总金额不符");
                    }
                    //收单清算文件码牌汇总
                    clrCtrlDo.setOthAmt(totCardAmt);
                    TrcLog.info(logFile, "统计收单码牌汇总为[%f]",totCardAmt);
                    //差错补录金额 现在计算金额是   总金额-录入优惠金额-差错补录手续费
                    double sub = LppsUtils.sub(totPosErrAddTmp.getTotAmt(), totPosErrAddTmp.getDctAmt());
                    //差错补录的时候 已经把收单对账文件的手续费更新进去了
                    clrCtrlDo.setMualAmt(LppsUtils.sub(sub, totPosErrAddTmp.getFeeAmt()));
                    TrcLog.info(logFile, "统计当日差错补录总金额为[%f],录入优惠金额为[%f],差错补录手续费金额为[%f],最终差错补录金额为[%f]",
                            totPosErrAddTmp.getTotAmt(),totPosErrAddTmp.getDctAmt(), totPosErrAddTmp.getFeeAmt(),LppsUtils.sub(sub, totPosErrAddTmp.getFeeAmt()));
                }
                // 检查成功 继续下一步
                clrCtrlDo.setStat(ClrCtrlDO.STAT_WAIT_CLR_INIT);
                clrCtrlDo.setRetCode(CommUtil.SUCCESS_CODE);
                clrCtrlDo.setRetMsg("准备汇总商户清算信息");
            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
                if (e instanceof BaseException) {
                    BaseException bex = (BaseException) e;
                    clrCtrlDo.setRetCode(bex.getErrorCode());
                    clrCtrlDo.setRetMsg(bex.getErrorDesc());
                } else {
                    clrCtrlDo.setRetCode(CommUtil.ERROR_NORMAL);
                    clrCtrlDo.setRetMsg(e.getMessage());
                }
                // 如果出现异常，并且清算控制表的状态还是待处理的状态，则修改为处理失败。
                if (ClrCtrlDO.STAT_WAIT_POS.equals(clrCtrlDo.getStat())) {
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_POS_FAIL);
                }
            } finally {
                if (lockFlg) {
                    // 释放锁定状态。
                    clrCtrlDo.setLockStat(ChkTaskDO.LOCK_NO);
                    clrCtrlDo.setProcNum(clrCtrlDo.getProcNum() + 1);
                    ClrCtrlDO whereClrTaskDO = new ClrCtrlDO();
                    whereClrTaskDO.setClrDate(clrCtrlDo.getClrDate());
                    whereClrTaskDO.setBusiNo(clrCtrlDo.getBusiNo());
                    whereClrTaskDO.setLockStat(ClrCtrlDO.LOCK_YES);
                    instance.updateClrCtrl(clrCtrlDo, whereClrTaskDO);
                    DBUtil.commit();
                }
            }
        }
    }

    /**
     * 根据业务编号登记不同的清算任务。
     */
    public void chkClrTaskProcClrInit() {
        ClrCtrlDao instance = ClrCtrlDao.getInstance();
        String logFile = PubUtil.getLogFile();

        List<ClrCtrlDO> taskLists = instance.listWaitDealClrCtrlDO(ClrCtrlDO.STAT_WAIT_CLR_INIT, ClrCtrlDO.LOCK_NO);
        if (taskLists == null || taskLists.size() == 0) {
            return;
        }
        TrcLog.info(logFile, "准备初始化清算任务。。。");
        for (ClrCtrlDO clrCtrlDo : taskLists) {
            int rec = 0;
            boolean lockFlg = false;

            try {
                lockFlg = false;
                // 1、锁定任务。
                rec = instance.updateChkTaskForLockStat(clrCtrlDo, ClrCtrlDO.LOCK_NO, ClrCtrlDO.LOCK_YES,
                        clrCtrlDo.getStat());
                if (rec != 1) {
                    TrcLog.info(logFile, "锁定任务失败，clrDate=%s, taskNo=%s", clrCtrlDo.getClrDate(), clrCtrlDo.getStat());
                    continue;
                }
                lockFlg = true;
                // !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
                clrCtrlDo.setLockStat(ClrCtrlDO.LOCK_YES);
                // 2024-02-27新增公交卡对账改造--begin
                // 加载业务信息
                String busiNo = clrCtrlDo.getBusiNo();
                Map<String, Object> entrMap = LppsUtils.getEntrByBusiNo(busiNo);
                String busiTp = (String) entrMap.get("SHORT_RMRK");
                TrcLog.info(logFile, "业务类型[%s]", busiTp);

                if (MLppChkTaskService.BUSCARD_TP.equals(busiTp)) {
                    // 新增公交卡清算明细汇总处理
                    chkClrLfgjInit(clrCtrlDo);
                } else {
                    // 2根据清算类型登记清算任务。根据业务编号获取清算规则。如果没有配置则默认为一笔清算 !!!!!!
                    String clrTp = ClrRulDO.RULE_ALL;
                    ClrRulDO clrRulDO = ClrRulDao.getInstance().getClrRulDO(clrCtrlDo.getBusiNo());
                    if (clrRulDO != null) {
                        clrTp = clrRulDO.getClrTp();
                    }
                    TrcLog.info(logFile, "业务编号：%s，清算类型:%s", clrCtrlDo.getBusiNo(), clrTp);

                    String strDate = clrCtrlDo.getStrDate();
                    String endDate = clrCtrlDo.getEndDate();

                    // 检查有没有需要统一清算的批量任务,
                    // ！！！！注意万一有多个批次的情况.或者有已经清算的处理情况。
                    PubTotTmp dealBatTask = dealBatTask(clrCtrlDo);
                    long batNum = dealBatTask.getTotNum();
                    double batAmt = dealBatTask.getTotAmt();
                    long ser = 1;

                    TrcLog.info(logFile, "准备登记清算明细记录");
                    if (ClrDtlDO.RULE_ALL.equals(clrTp)) {
                        TrcLog.info(logFile,
                                "清算日期：" + clrCtrlDo.getClrDate() + " 业务编号：" + clrCtrlDo.getBusiNo() + ",清算类型为汇总一笔清算");
                        // 2.1清算为一笔。 查询缴费登记簿状态为01-成功，业务类型为对应业务编号，日期为清算日期, 对账状态为非不清算的交易；
                        String sqlTmp = String.format(
                                "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT, SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT, TRAN_TP "
                                        + " FROM T_MLPP_BOOK"
                                        + " WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND CHK_STAT!='%s' GROUP BY TRAN_TP",
                                strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                BookDOConst.CLR_STAT_NOT_DO);
                        PubTotTmp pubTotTmp = countPubTmpTot(sqlTmp);

                        if (pubTotTmp.getTotNum() > 0) {
                            String ruleTp = clrTp;
                            // 待完善！！！
                            // 登记清算明细表，包括批量交易的记录
                            // 对账根据收单批量更新本地流水的手续费
                            // 根据对账明细更新对账总控
                            // 计算最终清算金额
                            // 交易范围内当日成功交易轧差金额
                            ClrDtlDO clrDtlDO = chkClrIDtlInst(clrCtrlDo, pubTotTmp, ruleTp, ser, "", batAmt, batNum,
                                    clrCtrlDo.getOthAmt(), 0, clrCtrlDo.getMualAmt(), 0);
                            // 登记渠道汇总表。根据渠道和交易类型汇总。不登记退款交易。
                            sqlTmp = String.format(
                                    "SELECT CHNL_NO, PAY_TP, COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT FROM T_MLPP_BOOK "
                                            + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND TRAN_TP!='%s' GROUP BY CHNL_NO, PAY_TP",
                                    strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                    BookDOConst.TRAN_TP_RTN_PAY);
                            ElemUtil.delete(pubTabName);
                            rec = DBUtil.executeSelect(sqlTmp, pubTabName);
                            for (int i = 0; i < rec; i++) {
                                pubTotTmp = new PubTotTmp(i);
                                //todo 待后续改造 收单渠道单独处理
                                // 循环按照渠道和支付类型登记渠道汇总表。 有本地缴费才会汇总渠道表  差错补录和码牌汇总不汇总到渠道表
                                chkClrChnlCountInst(clrDtlDO, pubTotTmp);
                            }
                        } else {
                            //目前只有非联网缴费才有码牌交易跟差错补录
                            if(ParaBusiBaseDO.isOnline(clrCtrlDo.getBusiNo())){
                                TrcLog.info(logFile,"结果"+ParaBusiBaseDO.isOnline(clrCtrlDo.getBusiNo()));
                                //一卡退费未正常清算
                                clrCtrlDo.setStat(ClrCtrlDO.STAT_CLR_INIT);
                                clrCtrlDo.setRetCode(CommUtil.SUCCESS_CODE);
                                clrCtrlDo.setRetMsg("处理成功");
                                continue;
                            }
                            //当日只有码牌交易或者差错补录金额
                            double posAmt = LppsUtils.add(clrCtrlDo.getOthAmt(), clrCtrlDo.getMualAmt());
                            if (LppsUtils.compareZeroAmt(posAmt) > 0) {
                                chkClrIDtlInst(clrCtrlDo, pubTotTmp, clrTp, ser, "", batAmt, batNum,
                                        clrCtrlDo.getOthAmt(), 0, clrCtrlDo.getMualAmt(), 0);
                                //有本地缴费才会汇总渠道表  否则不进行汇总
//                                chkClrChnlCountInst(clrDtlDO, new PubTotTmp());
                            }
                        }

                    } else if (ClrDtlDO.RULE_FEE_CHNL.equals(clrTp)) { // 按手续费渠道清算.
                        TrcLog.info(logFile,
                                "清算日期：" + clrCtrlDo.getClrDate() + " 业务编号：" + clrCtrlDo.getBusiNo() + ",清算类型为按手续费清算");

                        // 2.1无手续费清算为一笔。 查询缴费登记簿状态为01-成功，业务类型为对应业务编号，退款状态为未退款；日期为清算日期；fee为0.
                        String sqlTmp = String.format(
                                "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT, TRAN_TP FROM T_MLPP_BOOK "
                                        + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND CHK_STAT!='%s' AND FEE_AMT=0.00 GROUP BY TRAN_TP",
                                strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                BookDOConst.CLR_STAT_NOT_DO);
                        PubTotTmp pubTotTmp = countPubTmpTot(sqlTmp);
                        // 2024-05-15经与业务确认，如果清算方式为按手续费或者渠道清算，则退款只能退当日的交易。所以不应存在退款金额大于缴费金额的情况。
                        if (LppsUtils.compareAmt(pubTotTmp.getRfndAmt(), pubTotTmp.getTotAmt()) > 0) {
                            TrcLog.info(logFile, "ERROR，按手续费费清算模式，退费金额大于缴费金额，请核实。");
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求日期不能为空");
                        }
                        if (pubTotTmp.getTotNum() > 0) {
                            TrcLog.info(logFile, "TOT_NUM" + pubTotTmp.getTotNum());
                            TrcLog.info(logFile, "TOT_AMT" + pubTotTmp.getTotAmt());
                            TrcLog.info(logFile, "PRCTL_AMT" + pubTotTmp.getPrctlAmt());
                            String ruleTp = ClrDtlDO.RULE_NO_FEE_CHNL; // 1-无手续费渠道交易, 包括批量交易的金额
                            // ser++; //和批量交易一起清算，ser保持一致。
                            // 登记清算明细表，批量交易汇总到无手续费记录中。
                            ClrDtlDO clrDtlDO = chkClrIDtlInst(clrCtrlDo, pubTotTmp, ruleTp, ser, "", batAmt, batNum,
                                    0.00, 0, 0.00, 0);
                            // 登记渠道汇总表。根据渠道和交易类型汇总。
                            sqlTmp = String.format(
                                    "SELECT CHNL_NO, PAY_TP, COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT FROM T_MLPP_BOOK "
                                            + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND TRAN_TP!='%s' AND FEE_AMT =0.00 GROUP BY CHNL_NO, PAY_TP",
                                    strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                    BookDOConst.TRAN_TP_RTN_PAY);
                            ElemUtil.delete(pubTabName);
                            rec = DBUtil.executeSelect(sqlTmp, pubTabName);
                            for (int i = 0; i < rec; i++) {
                                pubTotTmp = new PubTotTmp(i);
                                // 循环按照渠道和支付类型登记渠道汇总表。
                                chkClrChnlCountInst(clrDtlDO, pubTotTmp);
                            }
                        }

                        // 有手续费的汇总一笔
                        sqlTmp = String.format(
                                "SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT, TRAN_TP FROM T_MLPP_BOOK "
                                        + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND CHK_STAT!='%s' AND FEE_AMT>0.00 GROUP BY TRAN_TP",
                                strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                BookDOConst.CLR_STAT_NOT_DO);
                        pubTotTmp = countPubTmpTot(sqlTmp);
                        // 2024-05-15经与业务确认，如果清算方式为按手续费或者渠道清算，则退款只能退当日的交易。所以不应存在退款金额大于缴费金额的情况。
                        if (LppsUtils.compareAmt(pubTotTmp.getRfndAmt(), pubTotTmp.getTotAmt()) > 0) {
                            TrcLog.info(logFile, "ERROR，按手续费费清算模式，退费金额大于缴费金额，请核实。");
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求日期不能为空");
                        }
                        if (pubTotTmp.getTotNum() > 0) {
                            ser++;
                            String ruleTp = ClrDtlDO.RULE_FEE_CHNL; // 2-有手续费渠道清算, 不包括批量交易的金额
                            // 登记清算明细表。2024-05-15新增收单码牌交易汇总。待修改，先默认为0.待收单给对账文件后再修改。
                            ClrDtlDO clrDtlDO = chkClrIDtlInst(clrCtrlDo, pubTotTmp, ruleTp, ser, "", 0.00, 0, 0.00, 0, 0.00, 0);// 有手续费，批量金额为0
                            // 登记渠道汇总表。根据渠道和交易类型汇总。
                            sqlTmp = String.format(
                                    "SELECT CHNL_NO, PAY_TP, COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT FROM T_MLPP_BOOK "
                                            + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND TRAN_TP!='%s' AND FEE_AMT >0.00 GROUP BY CHNL_NO, PAY_TP",
                                    strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                    BookDOConst.TRAN_TP_RTN_PAY);
                            ElemUtil.delete(pubTabName);
                            rec = DBUtil.executeSelect(sqlTmp, pubTabName);
                            for (int i = 0; i < rec; i++) {
                                pubTotTmp = new PubTotTmp(i);
                                // 循环按照渠道和支付类型登记渠道汇总表。
                                chkClrChnlCountInst(clrDtlDO, pubTotTmp);
                            }
                        }
                    } else if (ClrDtlDO.RULE_CHNL.equals(clrTp)) { // 按渠道清算
                        TrcLog.info(logFile,
                                "清算日期：" + clrCtrlDo.getClrDate() + " 业务编号：" + clrCtrlDo.getBusiNo() + ",清算类型为按渠道清算");
                        // 先按渠道进行分组，看有多少渠道有交易。
                        String sqlTmp = String.format(
                                "SELECT CHNL_NO, COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT,TRAN_TP FROM T_MLPP_BOOK "
                                        + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND CHK_STAT!='%s' GROUP BY CHNL_NO,TRAN_TP ",
                                strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                BookDOConst.CLR_STAT_NOT_DO);
                        List<PubTotTmp> pubTotTmpList = countPubTmpTotByChnl(sqlTmp);

                        // 根据渠道再按照交易方式进行汇总
                        for (int i = 0; i < pubTotTmpList.size(); i++) {
                            PubTotTmp pubTotTmp = pubTotTmpList.get(i);
                            // 2024-05-15经与业务确认，如果清算方式为按手续费或者渠道清算，则退款只能退当日的交易。所以不应存在退款金额大于缴费金额的情况。
                            if (LppsUtils.compareAmt(pubTotTmp.getRfndAmt(), pubTotTmp.getTotAmt()) > 0) {
                                TrcLog.info(logFile, "ERROR，按手续费费清算模式，退费金额大于缴费金额，请核实。");
                                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求日期不能为空");
                            }
                            if (pubTotTmp.getTotNum() > 0) {
                                String ruleTp = clrTp; // 3-按渠道清算
                                ser++;
                                String chnlNo = pubTotTmp.getChnlNo();
                                // 按渠道清算，批量交易单独计算。
                                ClrDtlDO clrDtlDO = null;
                                if (pubTotTmp.getChnlNo().equals(LppsUtils.POS_CHNL)) {
                                    clrDtlDO = chkClrIDtlInst(clrCtrlDo, pubTotTmp, ruleTp, ser, "", 0.00, 0, 0.00, 0, 0.00, 0);
                                } else {
                                    clrDtlDO = chkClrIDtlInst(clrCtrlDo, pubTotTmp, ruleTp, ser, "", 0.00, 0, 0.00, 0, 0.00, 0);
                                }
                                // 登记渠道汇总表。根据渠道和交易类型汇总。
                                sqlTmp = String.format(
                                        "SELECT PAY_TP, COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT, SUM(FEE_AMT) AS FEE_AMT , SUM(PRCTL_AMT) AS PRCTL_AMT,SUM(DCT_AMT) AS DCT_AMT,SUM(AMT) AS AMT FROM T_MLPP_BOOK "
                                                + "WHERE CLR_DATE >='%s' AND CLR_DATE <='%s' AND BUSI_NO='%s' AND TRAN_STAT ='%s' AND TRAN_TP!='%s' AND CHNL_NO= '%s' GROUP BY PAY_TP",
                                        strDate, endDate, clrCtrlDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC,
                                        BookDOConst.TRAN_TP_RTN_PAY, chnlNo);
                                ElemUtil.delete(pubTabName);
                                rec = DBUtil.executeSelect(sqlTmp, pubTabName);
                                for (int j = 0; j < rec; j++) {
                                    pubTotTmp = new PubTotTmp(j);
                                    pubTotTmp.setChnlNo(chnlNo);
                                    // 循环按照渠道和支付类型登记渠道汇总表。
                                    chkClrChnlCountInst(clrDtlDO, pubTotTmp);
                                }
                            }
                        }
                        // 单独登记一条批量任务的清算记录
                        if (new BigDecimal(batAmt).setScale(2, BigDecimal.ROUND_HALF_UP)
                                .compareTo(BigDecimal.ZERO) > 0) {
                            long tmpser = 1;
                            String ruleTp = clrTp; // 3-按渠道清算
                            PubTotTmp pubTotTmp = new PubTotTmp();
                            pubTotTmp.setPrctlAmt(0);
                            pubTotTmp.setTotAmt(batAmt);
                            pubTotTmp.setTotNum(batNum);
                            pubTotTmp.setPayTp("1"); // 1-转账
                            pubTotTmp.setChnlNo(LppsUtils.LPPS_CHNL);
                            chkClrIDtlInst(clrCtrlDo, pubTotTmp, ruleTp, tmpser, "", 0.00, 0, 0.00, 0, 0.00, 0);
                        }
                    } else {
                        TrcLog.info(logFile, "清算规则不正确。。。");
                        clrCtrlDo.setStat(ClrCtrlDO.STAT_CLR_INIT_FAIL);
                        throw PubUtil.getBaseException("81001101");
                    }
                }
                clrCtrlDo.setStat(ClrCtrlDO.STAT_CLR_INIT);
                clrCtrlDo.setRetCode(CommUtil.SUCCESS_CODE);
                clrCtrlDo.setRetMsg("处理成功");
            } catch (Exception e) {
                DBUtil.rollback();
                clrCtrlDo.setStat(ClrCtrlDO.STAT_CLR_INIT_FAIL);
                e.printStackTrace(BaseLog.getExpOut());

                if (e instanceof BaseException) {
                    BaseException bex = (BaseException) e;
                    clrCtrlDo.setRetCode(bex.getErrorCode());
                    clrCtrlDo.setRetMsg(bex.getErrorDesc());
                } else {
                    clrCtrlDo.setRetCode(CommUtil.ERROR_NORMAL);
                    clrCtrlDo.setRetMsg(e.getMessage());
                }
            } finally {
                if (lockFlg) {
                    // 释放锁定状态。
                    clrCtrlDo.setLockStat(ChkTaskDO.LOCK_NO);
                    clrCtrlDo.setProcNum(clrCtrlDo.getProcNum() + 1);
                    ClrCtrlDO whereClrTaskDO = new ClrCtrlDO();
                    whereClrTaskDO.setClrDate(clrCtrlDo.getClrDate());
                    whereClrTaskDO.setBusiNo(clrCtrlDo.getBusiNo());
                    whereClrTaskDO.setLockStat(ClrCtrlDO.LOCK_YES);
                    TrcLog.info(logFile, clrCtrlDo.toString());
                    instance.updateClrCtrl(clrCtrlDo, whereClrTaskDO);
                    DBUtil.commit();
                }
            }
        }
    }

    /**
     * 商户清算，登记清算明细任务
     *
     * @param clrCtrlDo
     * @param pubTotTmp
     * @param ruleTp
     * @param ser
     * @param chnlNo
     * @param batAmt
     * @param othAmt
     * @param othNum
     * @param mualAmt   差错补录金额
     * @param mualNum
     * @return
     */
    private ClrDtlDO chkClrIDtlInst(ClrCtrlDO clrCtrlDo, PubTotTmp pubTotTmp, String ruleTp, long ser, String chnlNo,
                                    double batAmt, long batNum, double othAmt, long othNum, double mualAmt, long mualNum) {
        String logFile = PubUtil.getLogFile();
        ClrDtlDO clrDtlDO = new ClrDtlDO();
        clrDtlDO.setClrDate(clrCtrlDo.getClrDate());
        clrDtlDO.setBusiName(clrCtrlDo.getBusiName());
        clrDtlDO.setBusiNo(clrCtrlDo.getBusiNo());
        clrDtlDO.setTranTp(ClrDtlDO.CLR_MERT); // 2-商户清算
        clrDtlDO.setRuleTp(ruleTp);// 0-全部清算
        clrDtlDO.setSer(ser);
        clrDtlDO.setChnlNo(chnlNo);
        clrDtlDO.setPayAcct(clrCtrlDo.getIntrmAcct());
        clrDtlDO.setPayAcctName(clrCtrlDo.getIntrmAcctName());
        clrDtlDO.setPayeeAcct(clrCtrlDo.getEntrAcct());
        clrDtlDO.setPayeeAcctName(clrCtrlDo.getEntrAcctName());
        // 总金额
        double totAmt = new BigDecimal(pubTotTmp.getTotAmt()).add(new BigDecimal(batAmt))
                .setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
        clrDtlDO.setTotAmt(totAmt);
        // 总笔数
        clrDtlDO.setTotNum(pubTotTmp.getTotNum() + batNum);

        clrDtlDO.setPrctlAmt(pubTotTmp.getPrctlAmt());
        clrDtlDO.setFeeAmt(pubTotTmp.getFeeAmt());
        clrDtlDO.setDctAmt(pubTotTmp.getDctAmt());
        clrDtlDO.setDctBankAmt(pubTotTmp.getAmt());
        // 商户承担优惠金额=优惠总金额-银行承担总金额。
        clrDtlDO.setDctMertAmt(new BigDecimal(pubTotTmp.getDctAmt())
                .subtract(new BigDecimal(pubTotTmp.getAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)).doubleValue());

        // 交易金额等于清算金额。批量成功金额+总金额-手续费-商户承担金额. 再减去退款金额
        // 或者:批量总金额+轧差实际金额+轧差银行承担优惠-轧差手续费(不用再做减法了）
        BigDecimal clrAmt = new BigDecimal(batAmt).add(new BigDecimal(pubTotTmp.getAmt()))
                .add(new BigDecimal(pubTotTmp.getPrctlAmt())).subtract(new BigDecimal(pubTotTmp.getFeeAmt()))
                .setScale(2, BigDecimal.ROUND_HALF_UP);
        TrcLog.info(logFile, "退款金额:" + pubTotTmp.getRfndAmt());
        TrcLog.info(logFile, "清算金额过渡:" + clrAmt);

        clrDtlDO.setRfndAmt(pubTotTmp.getRfndAmt());
        clrDtlDO.setRfndNum(pubTotTmp.getRfndNum());
        clrDtlDO.setOthAmt(othAmt);
        clrDtlDO.setOthNum(othNum);
        clrDtlDO.setMualAmt(mualAmt);
        clrDtlDO.setMualNum(mualNum);
        //计算收单差错补录金额+码牌金额
        double addPosAmt = LppsUtils.add(clrDtlDO.getOthAmt(), clrDtlDO.getMualAmt());
        // 再加上收单清算文件码牌汇总金额和差错补录金额
        double realClrAmt = LppsUtils.add(clrAmt.doubleValue(), addPosAmt);
        TrcLog.info(logFile, "清算金额:" + realClrAmt);
        // 交易金额等于清算金额
        clrDtlDO.setTranAmt(realClrAmt);
        clrDtlDO.setClrAmt(realClrAmt);

        clrDtlDO.setBatAmt(batAmt);
        clrDtlDO.setStat(ClrDtlDO.STAT_INIT);
        clrDtlDO.setLockStat("N");
        clrDtlDO.setProcNum(0);
        clrDtlDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        // 清算金额大于0时登记清算明细
        if(LppsUtils.compareZeroAmt(realClrAmt)>0){
            ClrDtlDao.getInstance().insertClrlDtl(clrDtlDO);
        }
        return clrDtlDO;
    }

    /**
     * 按照渠道进行统计清算信息。
     *
     * @param clrDtlDO
     * @param pubTotTmp
     */
    private void chkClrChnlCountInst(ClrDtlDO clrDtlDO, PubTotTmp pubTotTmp) {
        ChnlCountDO chnlCountDO = new ChnlCountDO();
        chnlCountDO.setClrDate(clrDtlDO.getClrDate());
        chnlCountDO.setBusiName(clrDtlDO.getBusiName());
        chnlCountDO.setBusiNo(clrDtlDO.getBusiNo());
        chnlCountDO.setSer(clrDtlDO.getSer());
        chnlCountDO.setChnlNo(pubTotTmp.getChnlNo());
        chnlCountDO.setPayTp(pubTotTmp.getPayTp());
        chnlCountDO.setTotAmt(pubTotTmp.getTotAmt());
        chnlCountDO.setTotNum(pubTotTmp.getTotNum());
        chnlCountDO.setFeeAmt(pubTotTmp.getFeeAmt());
        chnlCountDO.setPrctlAmt(pubTotTmp.getPrctlAmt());
        chnlCountDO.setDctAmt(pubTotTmp.getDctAmt());
        chnlCountDO.setDctBankAmt(pubTotTmp.getAmt());
        chnlCountDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        BigDecimal clrAmt = new BigDecimal(pubTotTmp.getAmt()).add(new BigDecimal(pubTotTmp.getPrctlAmt()))
                .subtract(new BigDecimal(pubTotTmp.getFeeAmt())).setScale(2, BigDecimal.ROUND_HALF_UP);
        chnlCountDO.setClrAmt(clrAmt.doubleValue());
        BigDecimal dctMertAmt = new BigDecimal(pubTotTmp.getDctAmt()).subtract(new BigDecimal(pubTotTmp.getAmt()))
                .setScale(2, BigDecimal.ROUND_HALF_UP);

        chnlCountDO.setDctMertAmt(dctMertAmt.doubleValue());
        ChnlCountDao.getInstance().insertChnlCount(chnlCountDO);
    }

    /**
     * 合作单位清算处理
     */
    public void chkClrTaskProcOth() {
        ClrCtrlDao instance = ClrCtrlDao.getInstance();
        String logFile = PubUtil.getLogFile();
        // 1、检查待取核心对账文件的任务
        List<ClrCtrlDO> taskLists = instance.listWaitDealClrCtrlDO(ClrCtrlDO.STAT_CLR_INIT, ClrCtrlDO.LOCK_NO);
        if (taskLists == null || taskLists.size() == 0) {
            return;
        }
        TrcLog.info(logFile, "准备处理商户资金清算部分。。。");
        for (ClrCtrlDO clrCtrlDo : taskLists) {
            int rec = 0;
            boolean lockFlg = false;

            try {
                lockFlg = false;
                // 1、锁定任务。
                rec = instance.updateChkTaskForLockStat(clrCtrlDo, ClrCtrlDO.LOCK_NO, ClrCtrlDO.LOCK_YES,
                        clrCtrlDo.getStat());
                if (rec != 1) {
                    TrcLog.info(logFile, "锁定任务失败，clrDate=%s, taskNo=%s", clrCtrlDo.getClrDate(), clrCtrlDo.getStat());
                    continue;
                }
                lockFlg = true;
                // !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
                clrCtrlDo.setLockStat(ClrCtrlDO.LOCK_YES);

                int num = 0;

                // 获取待处理的清算明细记录
                ClrDtlDao clrDtlDao = ClrDtlDao.getInstance();
                List<ClrDtlDO> listWaitDealClrDtlDO = clrDtlDao.listAllWaitDealClrDtlDO(clrCtrlDo.getClrDate(),
                        clrCtrlDo.getBusiNo(), ClrDtlDO.CLR_MERT,"");
                if (listWaitDealClrDtlDO.size() == 0) {
                    TrcLog.info(logFile, "没有待处理的商户清算明细记录");
                } else if (listWaitDealClrDtlDO.size() > 0) {
                    for (ClrDtlDO list : listWaitDealClrDtlDO) {
                        // 初始状态到核心记账
                        if (ClrDtlDO.STAT_INIT.equals(list.getStat())) {
                            // 准备到核心1650记账
                            try {
                                list.setReqDate(PubUtil.getPlatDate());
                                list.setReqSeq(LppsUtils.getLfBankSeq());
                                FActTranAcctSingleReqDTO reqDto = new FActTranAcctSingleReqDTO();
                                reqDto.setDeAcct(list.getPayAcct());
                                reqDto.setDeAcctName(list.getPayAcctName());
                                reqDto.setCrAcct(list.getPayeeAcct());
                                reqDto.setCrAcctName(list.getPayeeAcctName());
                                reqDto.setPayTp("1"); // 1转账
                                reqDto.setTranAmt(list.getTranAmt());
                                // 根据业务编号获取业务的参数信息。
                                Map<String, Object> busiPara = PubUtil.getBusiPara(list.getBusiNo());
                                String busiKdNo = (String) busiPara.get("BusiKdNo");
                                // 业务种类编号
                                reqDto.setBusiKdNo(busiKdNo);
                                // 摘要代码和摘要描述
                                String sumCode = (String) busiPara.get("SumCode");
                                reqDto.setSumCode(sumCode);
                                String SumDesc = (String) busiPara.get("SumDesc");
                                reqDto.setSumDesc(SumDesc);

                                // 账户类型赋值.客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户
                                reqDto.setDeAcctTp("03");
                                reqDto.setCrAcctTp("02");

                                // 对手金融机构字段赋值。
                                reqDto.setDeOrgName("廊坊银行股份有限公司");
                                reqDto.setDeOrgTp("13");
                                String deOrgCode = "";
                                if (!StringTool.isNullOrEmpty(reqDto.getDeAcct()) && reqDto.getDeAcct().length() > 6) {
                                    deOrgCode = reqDto.getDeAcct().substring(0, 6);
                                }
                                reqDto.setDeOrgCode(deOrgCode); // 取内部户的开户机构号,内部户前6位是开户机构

                                reqDto.setChkData(LPPS_CHK_DATA_FOR_CLR + "_" + list.getBusiNo());
                                FActTranAcctSingleResDTO callFActTranAcctSingle = HostService.getInstance()
                                        .callFActTranAcctSingle(reqDto, list.getReqDate(), list.getReqSeq());
                                TrcLog.info(logFile, "商户清算记账成功,清算日期:" + list.getClrDate() + ",业务编号:" + list.getBusiNo()
                                        + ",交易金额:" + list.getTranAmt());
                                num++;
                                list.setStat(ClrDtlDO.STAT_SUCC);
                                list.setRetCode(CommUtil.SUCCESS_CODE);
                                list.setRetMsg("交易成功");
                                list.setHostDate(callFActTranAcctSingle.getHostDate());
                                list.setHostSeq(callFActTranAcctSingle.getHostSeq());

                            } catch (Exception e) {
                                String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
                                String errCode = "";
                                String errMsg = "";
                                if (e instanceof BaseException) {
                                    BaseException bex = (BaseException) e;
                                    errCode = bex.getErrorCode();
                                    errMsg = bex.getErrorDesc();
                                } else {
                                    errCode = CommUtil.ERROR_NORMAL;
                                    errMsg = e.getMessage();
                                }
                                // 状态赋值
                                if (CommUtil.ERROR_TIME_OUT.equals(errCode)
                                        || CommUtil.ERROR_TIME_OUT.equals(retCode)) {
                                    list.setRetCode(CommUtil.ERROR_TIME_OUT);
                                    list.setStat(ClrDtlDO.STAT_TIMEOUT);

                                    // 交易超时再次发送交易状态查询。 !!!!!!
                                    qryTransStat(list);
                                    // 若查询结果是记账成功，则继续，否则退出。
                                    if (ClrDtlDO.STAT_SUCC.equals(list.getStat())) {
                                        TrcLog.info(logFile, "交易超时，调用1693查询原交易后发现原交易成功.");
                                        num++;
                                    } else {
                                        // 交易失败，发送监控短信, 不再执行任务了。 !!!!!!
                                        String msg = "生活缴费平台清算日期[" + list.getClrDate() + "],合作单位[" + list.getBusiName() + "]资金清算异常，请及时处理";
                                        LppsUtils.sendWarnMsg(msg, null, null);
                                        list.setStat(ClrDtlDO.STAT_FAIL);
                                        throw e;
                                    }
                                } else {
                                    list.setRetCode(errCode);
                                    list.setRetMsg(errMsg);
                                    list.setProcNum(list.getProcNum() + 1);
                                    list.setStat(ClrDtlDO.STAT_FAIL);

                                    // 交易失败，发送监控短信, 不再执行任务了。 !!!!!!
                                    String msg = "生活缴费平台清算日期[" + list.getClrDate() + "],合作单位[" + list.getBusiName() + "]资金清算异常，请及时处理";
                                    LppsUtils.sendWarnMsg(msg, null, null);
                                    throw e;
                                }
                            } finally {
                                clrDtlDao.updateClrlDtl(list);
                                DBUtil.commit();
                            }
                        } else if (list.getStat().equals(ClrDtlDO.STAT_TIMEOUT)
                                || list.getStat().equals(ClrDtlDO.STAT_FAIL)) {
                            // 查询超时交易的状态
                            qryTransStat(list);
                            if (ClrDtlDO.STAT_SUCC.equals(list.getStat())) {
                                TrcLog.info(logFile, "超时交易查询后，发现交易成功。");
                                num++;
                                clrDtlDao.updateClrlDtl(list);
                            } else {
                                TrcLog.info(logFile, "超时交易查询后，发现交易失败。");
                                clrDtlDao.updateClrlDtl(list);
                            }
                        } else {
                            TrcLog.info(logFile, "交易状态非待处理或者超时，暂不处理。stat=" + list.getStat());
                        }
                    }
                }

                if (num != listWaitDealClrDtlDO.size()) {
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_CLR_FAIL);
                } else {
                    clrCtrlDo.setStat(ClrCtrlDO.STAT_SUCC);
                    clrCtrlDo.setRetCode(CommUtil.SUCCESS_CODE);
                    clrCtrlDo.setRetMsg("清算成功");
                    clrCtrlDo.setProcNum(0);
                }

            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
                clrCtrlDo.setStat(ClrCtrlDO.STAT_CLR_FAIL);
                if (e instanceof BaseException) {
                    BaseException bex = (BaseException) e;
                    clrCtrlDo.setRetCode(bex.getErrorCode());
                    clrCtrlDo.setRetMsg(bex.getErrorDesc());
                } else {
                    clrCtrlDo.setRetCode(CommUtil.ERROR_NORMAL);
                    clrCtrlDo.setRetMsg(e.getMessage());
                }
            } finally {
                if (lockFlg) {
                    // 释放锁定状态。
                    clrCtrlDo.setLockStat(ChkTaskDO.LOCK_NO);
                    clrCtrlDo.setProcNum(clrCtrlDo.getProcNum() + 1);
                    ClrCtrlDO whereClrTaskDO = new ClrCtrlDO();
                    whereClrTaskDO.setClrDate(clrCtrlDo.getClrDate());
                    whereClrTaskDO.setBusiNo(clrCtrlDo.getBusiNo());
                    whereClrTaskDO.setLockStat(ClrCtrlDO.LOCK_YES);
                    TrcLog.info(logFile, "retMsg:" + clrCtrlDo.getRetMsg());
                    instance.updateClrCtrl(clrCtrlDo, whereClrTaskDO);
                    DBUtil.commit();
                    if (ClrCtrlDO.STAT_SUCC.equals(clrCtrlDo.getStat())) {
                        // 汇总笔数和金额到ctrl表中对应字段。
                        // 特别地: 公交卡的汇总笔数、金额、清算金额、轧差金额等清算信息存放在了T_BUSCARD_CLR_COUNT表中
                        // 更新对账总控 码牌汇总、差错补录汇总
                        String sql = String.format(
                                "UPDATE T_MLPP_CLR_CTRL A SET (A.TOT_NUM, A.TOT_AMT, A.CLR_AMT, A.FEE_AMT, A.PRCTL_AMT, A.DCT_AMT, A.DCT_BANK_AMT, A.DCT_MERT_AMT) = "
                                        + "(SELECT DECODE(SUM(TOT_NUM),NULL, 0, SUM(TOT_NUM)), DECODE(SUM(TOT_AMT),NULL, 0, SUM(TOT_AMT)),DECODE(SUM(CLR_AMT),NULL, 0, SUM(CLR_AMT)), DECODE(SUM(FEE_AMT),NULL, 0, SUM(FEE_AMT)), DECODE(SUM(PRCTL_AMT),NULL, 0, SUM(PRCTL_AMT)), DECODE(SUM(DCT_AMT),NULL, 0, SUM(DCT_AMT)), DECODE(SUM(DCT_BANK_AMT),NULL, 0, SUM(DCT_BANK_AMT)), DECODE(SUM(DCT_MERT_AMT),NULL, 0, SUM(DCT_MERT_AMT)) FROM T_MLPP_CHNL_COUNT B WHERE B.CLR_DATE='%s' AND B.BUSI_NO='%s')  WHERE A.CLR_DATE='%s' AND A.BUSI_NO='%s'",
                                clrCtrlDo.getClrDate(), clrCtrlDo.getBusiNo(), clrCtrlDo.getClrDate(),
                                clrCtrlDo.getBusiNo());
                        DBUtil.executeUpdate(sql);
                    }
                }
            }
        }

    }

    /**
     * 查询核心记账状态
     */
    public void qryTransStat(ClrDtlDO clrDtlDO) {
        try {
            FActQryTranRsltReqDTO reqDTO = new FActQryTranRsltReqDTO();
            reqDTO.setOrigReqDate(clrDtlDO.getReqDate());
            reqDTO.setOrigReqSeq(clrDtlDO.getReqSeq());

            FActQryTranRsltResDTO resDTO = HostService.getInstance().callFActQryTranRslt(reqDTO);
            // 1-成功； 3-已冲正；4-失败
            if ("1".equals(resDTO.getOrigTranStat())) {
                clrDtlDO.setStat(ClrDtlDO.STAT_SUCC);
                clrDtlDO.setHostDate(resDTO.getHostDate());
                clrDtlDO.setHostSeq(resDTO.getHostSeq());
                clrDtlDO.setRetCode(CommUtil.SUCCESS_CODE);
                clrDtlDO.setRetMsg("交易成功");
            } else {
                clrDtlDO.setStat(ClrDtlDO.STAT_FAIL);
            }
        } catch (Exception e) {
            clrDtlDO.setStat(ClrDtlDO.STAT_TIMEOUT);
        }

    }

    /**
     * 判断廊坊公交是否需求进行资金清算，如果需要清算则登记清算明细。
     * <p>
     * 1、对当日的激活、充值（圈存）、退款 已确认交易进行轧差.
     * <p>
     * 2、若轧差金额小于等于0， 则不清算。
     * <p>
     * 3、若轧差金额大于0。查询内部账户余额.
     * <p>
     * 3.1 若内部账户余额小于1000元，则不清算。
     * <p>
     * 3.2 若内部户余额大于1000元，检查是否存在未确认的交易。
     * <p>
     * 3.3 若不存在未确认的交易，则清算金额为 内部户余额减去1000元与轧差金额 两个金额的最小值。
     * <p>
     * 3.4 若存在未确认的交易，则清算金额为 内部户余额减去1000元再减去未确认金额 与 轧差金额 两个金额的最小值。
     *
     * @param clrCtrlDo
     */
    public void chkClrLfgjInit(ClrCtrlDO clrCtrlDo) {
        String logFile = PubUtil.getLogFile();
        BusCardJrnlDao busCardJrnlDao = BusCardJrnlDao.getInstance();
        // 清算金额
        double clrAmt = 0.00;
        BusCardClrCountDO countDO = new BusCardClrCountDO();
        countDO.setClrDate(clrCtrlDo.getClrDate());
        countDO.setBusiNo(clrCtrlDo.getBusiNo());
        countDO.setBusiName(clrCtrlDo.getBusiName());
        try {
            // 1、对当日的激活、充值（圈存）、退款 已确认交易进行轧差.
            BusCardJrnlDO whereJrnlDO = new BusCardJrnlDO();
            //获取前一天的
            String chkDate = clrCtrlDo.getEndDate();
            whereJrnlDO.setPlatDate(chkDate);
            whereJrnlDO.setBusiNo(clrCtrlDo.getBusiNo());
            List<Map<String, Object>> countClrTotal = busCardJrnlDao.countAllClrTotal(whereJrnlDO);
            double activeAmt = 0.00;
            double rechargeAmt = 0.00;
            double rtnAmt = 0.00;
            long totNum = 0;
            double totAmt = 0;
            for (Map<String, Object> map : countClrTotal) {
                String tranTp = (String) map.get("TRAN_TP");
                Object object = map.get("TOT_AMT");
                double amt = 0.00;
                long num = 0;
                if (object != null) {
                    amt = ((BigDecimal) object).doubleValue();
                }
                if (map.get("TOT_NUM") != null) {
                    num = (long) map.get("TOT_NUM");
                }
                totNum = totNum + num;
                totAmt = LppsUtils.add(totAmt, amt);

                if (BusCardJrnlDO.TRAN_TP_ACTIVE.equals(tranTp)) {
                    activeAmt = amt;
                    countDO.setFeeTotAmt(activeAmt);
                    countDO.setFeeTotNum(num);
                } else if (BusCardJrnlDO.TRAN_TP_RTN.equals(tranTp)) {
                    rtnAmt = amt;
                    countDO.setRfndTotAmt(rtnAmt);
                    countDO.setRfndTotNum(num);
                } else if (BusCardJrnlDO.TRAN_TP_CHARGE.equals(tranTp)) {
                    rechargeAmt = amt;
                    countDO.setCrfldTotAmt(rechargeAmt);
                    countDO.setCrfldTotNum(num);
                }
            }
            countDO.setTotNum(totNum);
            countDO.setTotAmt(totAmt);
            TrcLog.info(logFile, "激活手续费总金额[%f], 充值总金额[%f],  退款总金额[%f]", activeAmt, rechargeAmt, rtnAmt);
            double netgAmt = LppsUtils.sub(LppsUtils.add(activeAmt, rechargeAmt), rtnAmt);
            TrcLog.info(logFile, "轧差后金额[%f]", netgAmt);
            countDO.setNetgAmt(netgAmt);

            // 2 若轧差金额小于等于0， 则不清算。
            if (LppsUtils.compareZeroAmt(netgAmt) <= 0) {
                TrcLog.info(logFile, "轧差金额[%f]小于等于0，不进行清算", netgAmt);
                return;
            }

            // 3、检查内部户余额。
            // 调用1671获取账户信息
            FActQryAcctInfoReqDTO AcctInfoReqDTO = new FActQryAcctInfoReqDTO();
            AcctInfoReqDTO.setAcct(clrCtrlDo.getIntrmAcct());
            FActQryAcctInfoResDTO acctInfoResDTO = HostService.getInstance().callFActQryAcctInfo(AcctInfoReqDTO);
            double acctBal = acctInfoResDTO.getIntrmAcctBal();
            TrcLog.info(logFile, "内部户余额[%f]", acctBal);
            // 内部这种可以透支账户判断余额的方向。 暂时未做，根据核心实际返回添加。

            // 3.1 若内部账户余额小于1000元，则不清算。
            double bal = LppsUtils.sub(acctBal, 1000);
            if (LppsUtils.compareZeroAmt(bal) <= 0) {
                TrcLog.info(logFile, "内部户余额小于等于1000，不进行清算");
                return;
            }
            // 3.2 若内部户余额大于1000元，检查是否存在未确认的交易。
            whereJrnlDO = new BusCardJrnlDO();
            //现在清算日期变成哪一天清算的日期了  不再是清算哪天的日期
            whereJrnlDO.setPlatDate(chkDate);
            whereJrnlDO.setBusiNo(clrCtrlDo.getBusiNo());
            whereJrnlDO.setTranStat(BusCardJrnlDO.STAT_SUCC);
            whereJrnlDO.setConfmStat(BusCardJrnlDO.CONFM_NO);
            countClrTotal = busCardJrnlDao.countGroupTotal(whereJrnlDO);
            activeAmt = 0.00;
            rechargeAmt = 0.00;
            rtnAmt = 0.00;
            for (Map<String, Object> map : countClrTotal) {
                String tranTp = (String) map.get("TRAN_TP");
                Object object = map.get("TOT_AMT");
                double amt = 0.00;
                if (object != null) {
                    amt = ((BigDecimal) object).doubleValue();
                }

                if (BusCardJrnlDO.TRAN_TP_ACTIVE.equals(tranTp)) {
                    activeAmt = amt;
                } else if (BusCardJrnlDO.TRAN_TP_RTN.equals(tranTp)) {
                    rtnAmt = amt;
                } else if (BusCardJrnlDO.TRAN_TP_CHARGE.equals(tranTp)) {
                    rechargeAmt = amt;
                }
            }
            TrcLog.info(logFile, "未确认 激活手续费总金额[%f], 充值总金额[%f],  退款总金额[%f]", activeAmt, rechargeAmt, rtnAmt);
            double notConfmnetgAmt = LppsUtils.sub(LppsUtils.add(activeAmt, rechargeAmt), rtnAmt);

            // 3.3 若不存在未确认的交易，则清算金额为 内部户余额减去1000元与轧差金额 两个金额的最小值。
            if (LppsUtils.compareZeroAmt(notConfmnetgAmt) == 0) {
                clrAmt = Math.min(bal, netgAmt);
            }
            // 3、4 若存在未确认的交易，则清算金额为 内部户余额减去1000元再减去未确认金额 与 轧差金额 两个金额的最小值。且必须大于0；
            if (LppsUtils.compareZeroAmt(notConfmnetgAmt) > 0) {
                double amt = LppsUtils.sub(bal, notConfmnetgAmt);
                if (LppsUtils.compareZeroAmt(amt) <= 0) {
                    TrcLog.info(logFile, "减去未确认资金后内部户余额小于1000元，也不清算。");
                } else {
                    clrAmt = Math.min(amt, netgAmt);
                }
            }
            countDO.setClrAmt(clrAmt);
            TrcLog.info(logFile, "最终待清算资金为[%f]", clrAmt);
            if (LppsUtils.compareZeroAmt(clrAmt) > 0) {
                // 登记清算明细表
                PubTotTmp pubTotTmp = new PubTotTmp();
                pubTotTmp.setTotAmt(clrAmt);
                pubTotTmp.setPrctlAmt(clrAmt);
                chkClrIDtlInst(clrCtrlDo, pubTotTmp, ClrDtlDO.RULE_ALL, 1, "", 0.00, 0, 0.00, 0, 0.00, 0);
                TrcLog.info(logFile, "登记清算明细表完成");
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        } finally {
            BusCardClrCountDao.getInstance().insertClrCount(countDO);
        }
    }

    /**
     * 根据交易类型进行统计
     * 手续费、实际金额、优惠金额、银行承担优惠、商户承担优惠进行轧差
     *
     * @param sql
     * @return
     */
    public static PubTotTmp countPubTmpTot(String sql) {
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
                pubTotTmp.setPrctlAmt(LppsUtils.add(pubTotTmp.getPrctlAmt(), tmp.getPrctlAmt()));
            } else {
                pubTotTmp.setRfndAmt(LppsUtils.add(tmp.getTotAmt(), pubTotTmp.getRfndAmt()));
                pubTotTmp.setRfndNum(tmp.getTotNum());
                pubTotTmp.setFeeAmt(LppsUtils.sub(pubTotTmp.getFeeAmt(),Math.abs(tmp.getFeeAmt())));
                pubTotTmp.setDctAmt(LppsUtils.sub(pubTotTmp.getDctAmt(),Math.abs(tmp.getDctAmt())));
                pubTotTmp.setAmt(LppsUtils.sub(pubTotTmp.getAmt(),Math.abs(tmp.getAmt())));
                pubTotTmp.setPrctlAmt(LppsUtils.sub(pubTotTmp.getPrctlAmt(),Math.abs(tmp.getPrctlAmt())));
            }
        }
        return pubTotTmp;
    }

    /**
     * 根据交易类型进行统计
     *
     * @param sql
     * @return
     */
    public static List<PubTotTmp> countPubTmpTotByChnl(String sql) {
        ElemUtil.delete(pubTabName);
        int rec = DBUtil.executeSelect(sql, pubTabName);
        List<PubTotTmp> list = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        for (int i = 0; i < rec; i++) {
            PubTotTmp tmp = new PubTotTmp(i);
            if (!map.containsKey(tmp.getChnlNo())) {
                list.add(tmp);
                map.put(tmp.getChnlNo(), i);
            } else {
                PubTotTmp pubTotTmp = list.get(map.get(tmp.getChnlNo()));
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
        }
        return list;
    }

    /**
     * 检查是否有未处理成功的批量交易。
     *
     * @param clrCtrlDo
     */
    public PubTotTmp dealBatTask(ClrCtrlDO clrCtrlDo) {
        String logFile = PubUtil.getLogFile();
        long batNum = 0;
        double batAmt = 0.00;
        long ser = 1;

        // 由于新增T1清算模式导致可能存在多个日期的批量任务，因此需要将日期区间的批量任务统一处理。
        List<BatCtrlDO> lists = BatCtrlDao.getInstance().getbatCtrlDOList(clrCtrlDo.getStrDate(),
                clrCtrlDo.getEndDate(), clrCtrlDo.getBusiNo(), ChkConst.BAT_TASK_TP_DK, ChkConst.BAT_CLR_TP_TMR);
        for (BatCtrlDO batCtrlDO : lists) {
            // 如果清算日期有批量任务，并且任务状态非成功，则告警。批量处理成功则累计批量金额。
            if (batCtrlDO != null) {
                if (batCtrlDO.getStat().equals(BatConst.CTRL_STAT_SUCCESS)) {
                    // 累计批量金额和笔数
                    batAmt = LppsUtils.add(batCtrlDO.getSuccTotAmt(), batAmt);
                    batNum = batCtrlDO.getSuccTotNum() + batNum;
                    TrcLog.info(logFile, "有批量任务，批量金额:" + batAmt);
                } else if (BatConst.CTRL_STAT_INIT.equals(batCtrlDO.getStat())
                        || BatConst.STAT_WAIT_INSERT.equals(batCtrlDO.getStat())
                        || BatConst.CTRL_STAT_WAIT_FBAT_SMT.equals(batCtrlDO.getStat())) {
                    // 如果有批量交易，但是批量交易是初始，或者待解析，或者未发送核心则忽略。批量任务已经控制，下载批量文件和解析任务及提交核心只能处理当日的业务，
                    // 清算都是在T+1日，此时T日未提交核心的任务不会再处理了。
                    TrcLog.error(logFile, "批量任务状态:" + batCtrlDO.getStat() + ",不会再进行处理该批次的业务，");
                } else {
                    TrcLog.info(logFile, "批量任务状态:" + batCtrlDO.getStat());
                    String msg = "生活缴费平台清算[" + batCtrlDO.getPlatDate() + "]时发现有未完成的批量任务，请尽快处理";
                    TrcLog.info(logFile, msg);
                    // 发送告警短信！！！
                    LppsUtils.sendWarnMsg(msg, null, null);
                    throw new BaseException(CommUtil.ERROR_CHECK, msg);
                }
            }
        }

        PubTotTmp pubTotTmp = new PubTotTmp();
        // 登记批量渠道表,如果清算类型为按渠道清算的时候，后面单独登记一条清算明细任务
        if (LppsUtils.compareZeroAmt(batAmt) > 0) {
            TrcLog.info(logFile, "有批量任务，准备登记批量的渠道汇总表");
            pubTotTmp.setPrctlAmt(batAmt);
            pubTotTmp.setTotAmt(batAmt);
            pubTotTmp.setTotNum(batNum);
            pubTotTmp.setPayTp("1");
            pubTotTmp.setChnlNo(LppsUtils.LPPS_CHNL);
            ClrDtlDO clrDtlDO = new ClrDtlDO();
            clrDtlDO.setClrDate(clrCtrlDo.getClrDate());
            clrDtlDO.setBusiName(clrCtrlDo.getBusiName());
            clrDtlDO.setBusiNo(clrCtrlDo.getBusiNo());
            clrDtlDO.setSer(ser);
            chkClrChnlCountInst(clrDtlDO, pubTotTmp);
        } else {
            TrcLog.info(logFile, "没有批量任务");
        }
        return pubTotTmp;
    }
}
