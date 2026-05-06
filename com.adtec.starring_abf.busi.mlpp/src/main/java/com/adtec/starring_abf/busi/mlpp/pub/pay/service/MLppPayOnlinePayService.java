package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayOnlinePayReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayOnlinePayReqDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayOnlinePayResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.*;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkConst;
import com.adtec.starring_abf.busi.mlpp.pub.exp.dao.ExpBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.exp.entity.ExpBookDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineBillDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineBillDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.dct.service.DctService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.YKTOcpService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.*;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.*;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.head.util.*;
import com.adtec.starring_pubfunc.util.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.collections4.map.HashedMap;
import org.apache.poi.ss.formula.functions.T;

import java.awt.print.Book;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppPayOnlinePayService.java<br>
 * 功能说明: 通用缴费服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2023年8月10日上午9:39:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yangjqa 创建<br>
 */
public class MLppPayOnlinePayService {
    // 单例模式
    private static MLppPayOnlinePayService inst = null;

    private MLppPayOnlinePayService() {
    }

    public static synchronized MLppPayOnlinePayService getInstance() {
        if (inst == null) {
            inst = new MLppPayOnlinePayService();
        }
        return inst;
    }

    /**
     * 通用缴费
     *
     * @param reqDTO
     * @return resDTO
     * @throws Exception
     */
    public MLppPayOnlinePayResDTO dealMLppPayOnlinePay(MLppPayOnlinePayReqDTO reqDTO) throws Exception {
        MLppPayOnlinePayResDTO resDTO = new MLppPayOnlinePayResDTO();
        String logFile = PubUtil.getLogFile();


        // 缴费前检查
        chkOnlineTranBefore(reqDTO);

      /*  限额部分
        // 商户是否配置单笔和日累计限额的标志
        boolean limitAmtFlg = false;
        // 如果是生活缴费平台记账 需要进行缴费前限额检查
        if (!LppsUtils.POS_CHNL.equals(SysHeadUtil.getChnlNo())) {

            limitAmtFlg = chkLimitAmtTranBefore(reqDTO);
        }
       */
        boolean isOnline = ParaBusiBaseDO.isOnline();
        List<OfflineDtlDO> dtlListsDos = new ArrayList<>();
        String projTp = OfflineProjDO.PROJ_TP_MER_IMPORT;
        JSONArray jsonArray = new JSONArray();
        boolean lockFlg = false;
        double totDctAmt = 0.00;
        if (!isOnline) {
            OfflineBillDO whereBillDo = new OfflineBillDO();
            whereBillDo.setBusiNo(LocalHeadUtil.getBusiNo());
            whereBillDo.setPayBillNo(reqDTO.getRmrk1());
            OfflineBillDO offlineBillDO = OfflineBillDao.getInstance().getOfflineBillDO(whereBillDo);
            if (null == offlineBillDO){
                throw new BaseException(CommUtil.ERROR_NORMAL, "没有查询到对应的缴费账单信息,请核实");
            }
            double totAmt = 0.00;
            String payBill = LppsUtils.gzipUncompress(offlineBillDO.getMsgClob());
            // 通过解析msg_clob加载非联网缴费明细列表。
            byte[] decode = Base64.getDecoder().decode(payBill);
            String data = new String(decode);
            JSONObject parse = (JSONObject) JSON.parse(data);
            JSONArray list = parse.getJSONArray("list");
            TrcLog.info(logFile, "请求扩展数据list[%s]", list.toJSONString());
            //如果rmrk2为空 证明是全部合并支付
            if (StringTool.isNullOrEmpty(reqDTO.getRmrk2())) {
                jsonArray = list;
            } else {
                //如果支持拆分支付 获取拆分支付的账单
                String[] billNos = reqDTO.getRmrk2().split("-");
                for (String billNo : billNos) {
                    JSONObject jsonObject = list.getJSONObject(Integer.parseInt(billNo) - 1);
                    jsonArray.add(jsonObject);
                }
            }
            projTp = parse.getString("proj_tp");
            String stuId = parse.getString("stu_id");
            String name = parse.getString("name");
            //流水设置姓名 方便打印pdf使用
            if (StringTool.isNullOrEmpty(reqDTO.getName())) {
                reqDTO.setName(name);
            }
            String stuClass = parse.getString("stu_class");
            reqDTO.setRmrk3(stuClass);


            for (int i = 0; i < jsonArray.size(); i++) {
                JSONObject object = (JSONObject) jsonArray.get(i);
                OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
                whereOfflineDtlDO.setBusiNo(object.getString("busi_no"));
                whereOfflineDtlDO.setProjName(object.getString("proj_name"));
                whereOfflineDtlDO.setProjTp(object.getString("proj_tp"));
                whereOfflineDtlDO.setOweMonth(object.getString("owe_month"));
                whereOfflineDtlDO.setSubSer(object.getInteger("sub_ser"));
                if (OfflineProjDO.PROJ_TP_MER_IMPORT.equals(projTp)) {
                    OfflineDtlDO offlineDtlDO = OfflineDtlDao.getInstance().getOfflineDtlDOSer(whereOfflineDtlDO);
                    offlineDtlDO.setStuId(stuId);
                    offlineDtlDO.setName(name);
                    offlineDtlDO.setStuClass(stuClass);
                    reqDTO.setCtctPhoneNo(offlineDtlDO.getPhoneNo());
                    dtlListsDos.add(offlineDtlDO);
                    if (!OfflineDtlDO.STAT_WAIT_PAY.equals(offlineDtlDO.getStat())
                            && !OfflineDtlDO.STAT_RTN_ALL.equals(offlineDtlDO.getStat())) {
//                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
//                                "缴费项" + offlineDtlDO.getProjName() + ",序号" + offlineDtlDO.getSubSer() + "状态不是待缴费状态");
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该学号已缴费，请查询缴费记录");
                    }
                    totAmt = LppsUtils.add(totAmt, LppsUtils.sub(offlineDtlDO.getTotAmt(), offlineDtlDO.getDctAmt()));
                    totDctAmt = LppsUtils.add(totDctAmt, offlineDtlDO.getDctAmt());
                } else {
                    // 自主录入的交易，需要手动将缴费信息补充完成。
                    OfflineDtlDO offlineDtlDO = new OfflineDtlDO();
                    offlineDtlDO.setBusiNo(whereOfflineDtlDO.getBusiNo());
                    offlineDtlDO.setBusiName(whereOfflineDtlDO.getBusiName());
                    offlineDtlDO.setProjName(whereOfflineDtlDO.getProjName());
                    offlineDtlDO.setProjTp(projTp);
                    offlineDtlDO.setCrtDate(PubUtil.getPlatDate());
                    offlineDtlDO.setOweMonth(whereOfflineDtlDO.getOweMonth());
                    offlineDtlDO.setStat(OfflineDtlDO.STAT_WAIT_PAY);
                    offlineDtlDO.setChnlNo(SysHeadUtil.getChnlNo());
                    //将学号、姓名等保存到OFFLINE_DTL中
                    offlineDtlDO.setStuId(stuId);
                    offlineDtlDO.setName(name);
                    offlineDtlDO.setStuClass(stuClass);
                    offlineDtlDO.setTotAmt(object.getDoubleValue("tot_amt"));
                    offlineDtlDO.setPrctlAmt(offlineDtlDO.getTotAmt());
                    dtlListsDos.add(offlineDtlDO);
                    // 检查交易金额是否与系统配置一致。
                    OfflineProjDO whereOfflineProjDO = new OfflineProjDO();
                    whereOfflineProjDO.setBusiNo(offlineDtlDO.getBusiNo());
                    whereOfflineProjDO.setProjName(offlineDtlDO.getProjName());
                    whereOfflineProjDO.setProjTp(projTp);
                    OfflineProjDO offlineProjDO = OfflineProjDao.getInstance().getOfflineProjDO(whereOfflineProjDO);
                    if (LppsUtils.compareAmt(offlineProjDO.getAmt(), offlineDtlDO.getTotAmt()) != 0) {
                        throw PubUtil.getBaseException(CommUtil.ERROR_NORMAL,
                                "缴费项" + offlineDtlDO.getProjName() + "金额与系统配置金额不一致");
                    }
                    totAmt = LppsUtils.add(totAmt, LppsUtils.sub(offlineDtlDO.getTotAmt(), offlineDtlDO.getDctAmt()));
                    totDctAmt = LppsUtils.add(totDctAmt, offlineDtlDO.getDctAmt());
                }
            }

            // 校验总金额是否一致
            if (LppsUtils.compareAmt(totAmt, reqDTO.getTotAmt()) != 0) {
                TrcLog.info(logFile, "系统计算待缴费总金额[%f],上送缴费总金额[%f]", totAmt, reqDTO.getTotAmt());
                throw PubUtil.getBaseException(CommUtil.ERROR_NORMAL, "待缴费明细总金额与系统不一致");
            }
            if(OfflineProjDO.PROJ_TP_MER_IMPORT.equals(projTp)){
                lockUnlockOrder(jsonArray, true);
                lockFlg = true;
            }
        }

        // 预登记登记簿
        BookDO bookDO = null;

        String busiTp = ParaBusiBaseDO.getRelatSys(null);
        //一卡通业务
        if(busiTp.equals(BookDOConst.BUSI_YKT)){
            //日累计限额校验
            checkLimAmt(reqDTO);
        }

        try {
            bookDO = preRegBookJrnl(reqDTO,totDctAmt);
        } catch (Exception e) {
            e.printStackTrace();
            // 出现异常解锁订单。
            if(lockFlg) {
                lockUnlockOrder(jsonArray, false);
            }
            throw e;
        }

        // 取优惠信息，登记和更新放在调用营销平台的方法里面
        List<DctBookDO> dctBookDOList = new ArrayList<DctBookDO>();
        if (BookDOConst.DCT_FLG_Y.equals(bookDO.getDctFlg())) {
            dctBookDOList = preRegDctInfo(reqDTO, bookDO);
        }
        try {
            // 记账
            dealMLppPayOnlinePayAcct(bookDO, dctBookDOList, resDTO);
            if (!isOnline) {
                // 先清除大报文字段。否则非联网缴费还会将渠道上送值返回。
                bookDO.setMsgClob("");
                dealOfflineDtl(dtlListsDos, bookDO, projTp);
            }
            if(busiTp.equals(BookDOConst.BUSI_YKT)){
                // 先清除大报文字段 会将渠道上送值返回。
                bookDO.setMsgClob("");
            }
            // 成功后赋值
            bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
            bookDO.setRetCode(CommUtil.SUCCESS_CODE);
            bookDO.setRetMsg("交易成功");
            resDTO.setPayNo(reqDTO.getPayNo());
            resDTO.setHostDate(bookDO.getHostDate());
            resDTO.setHostSeq(bookDO.getHostSeq());
            resDTO.setBusiName(bookDO.getBusiName());
            resDTO.setBusiNo(bookDO.getBusiNo());
            resDTO.setDctAmt(bookDO.getDctAmt());
            resDTO.setPrctlAmt(bookDO.getPrctlAmt());
            resDTO.setRedAmt(Double.parseDouble(bookDO.getLegaNo()));

            // 重组msg_clob
            buildMsgClob(bookDO, dctBookDOList);
            resDTO.setMsgClob(bookDO.getMsgClob());

            // 获取账户是否签约以及登记客户缴费记录，非现金交易才处理
            if (!bookDO.getPayTp().equals(BookDOConst.PAY_TYPE_CASH)) {
                //todo 需要什么字段再单独加
                succAfterDeal(bookDO, reqDTO.getBusiTp(), resDTO);
            }

            // 成功后把渠道日期和流水返回到resp_seq和resp_date。柜面要用
            resDTO.setRespDate(bookDO.getReqDate());
            resDTO.setRespSeq(bookDO.getReqSeq());

            // 业务名称
            resDTO.setBusiName(bookDO.getBusiName());
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            // 如果出现异常，将异常信息登记到异常登记簿，后续由自动任务去统一冲正或者补偿。
            regExpBook(bookDO);

            // 出现异常解锁订单。
            if(lockFlg) {
                lockUnlockOrder(jsonArray, false);
            }

            throw e;
        } finally {
            BookDO whereBookDO = new BookDO();
            whereBookDO.setPlatDate(bookDO.getPlatDate());
            whereBookDO.setPlatSeq(bookDO.getPlatSeq());
            TrcLog.info(logFile,"错误信息[%s]",bookDO.getRetMsg());
            BookDao.getInstance().updateBook(bookDO, whereBookDO);
            if (busiTp.equals(BookDOConst.BUSI_YKT)){
                YKTLimDO whereYKTLimDo = new YKTLimDO();
                whereYKTLimDo.setBusiNo(LocalHeadUtil.getBusiNo());
                whereYKTLimDo.setPayNo(reqDTO.getPayNo());
                YKTLimDO yktLimDO = new YKTLimDO();
                yktLimDO.setLockStat(BookDOConst.LOCK_STAT_NO);
                YKTLimDao.getInstance().updateYKTLimDO(yktLimDO, whereYKTLimDo);
            }

            DBUtil.commit();
        }

        return resDTO;
    }

    /**
     * 缴费前单笔限额以及日累计限额检查
     *
     * @param reqDTO
     * @return
     */
    private boolean chkLimitAmtTranBefore(MLppPayOnlinePayReqDTO reqDTO) {
        String busiNo = LocalHeadUtil.getBusiNo();
        LimitParaDao limitParaDao = LimitParaDao.getInstance();
        LimitParaDO whereLimitParaDO = new LimitParaDO();
        whereLimitParaDO.setBusiNo(busiNo);
        LimitParaDO limitParaDO = limitParaDao.getLimitParaDO(whereLimitParaDO);
        boolean limitAmtFlg = false;
        //如果该该商户配置了单笔限额以及日累计限额
        if (limitParaDO != null) {
            limitAmtFlg = true;
            //单笔限额
            double limAmt = limitParaDO.getLimAmt();
            //判断缴费金额是否超过单笔限额
            if (new BigDecimal(reqDTO.getPrctlAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)
                    .compareTo(new BigDecimal(limAmt).setScale(2, BigDecimal.ROUND_HALF_UP)) > 0) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该商户单笔缴费最大为" + limAmt + "元!");
            }
            //日累计限额
            double dayAmt = limitParaDO.getDayAmt();
            LimitDayDao limitDayDao = LimitDayDao.getInstance();
            LimitDayDO whereLimitDayDO = new LimitDayDO();
            whereLimitDayDO.setBusiNo(busiNo);
            whereLimitDayDO.setAcct(reqDTO.getAcct());
            whereLimitDayDO.setDate(reqDTO.getClrDate());
            LimitDayDO limitDayDO = limitDayDao.getLimitDayDO(whereLimitDayDO);
            //如果存在记录 当日累计金额累加
            if (limitDayDO != null) {
                //如果 当日日累计金额+该笔缴费实际金额 > 商户配置的日累计限额
                double amt = LppsUtils.add(limitDayDO.getDayAmt(), reqDTO.getPrctlAmt());
                if (new BigDecimal(amt).setScale(2, BigDecimal.ROUND_HALF_UP)
                        .compareTo(new BigDecimal(dayAmt).setScale(2, BigDecimal.ROUND_HALF_UP)) > 0) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日累计金额大于商户配置日累计限额金额,缴费失败!");
                } else {
                    // 当日累计金额累加该笔缴费实际金额
                    limitDayDO.setDayAmt(amt);
                    limitDayDO.setDayNum(whereLimitDayDO.getDayNum() + 1);
                    limitDayDao.updateLimitDay(limitDayDO,whereLimitDayDO);
                }
            } else {
                whereLimitDayDO.setBusiName(ParaBusiBaseDO.getBusiName());
                whereLimitDayDO.setDayAmt(reqDTO.getPrctlAmt());
                whereLimitDayDO.setDayNum(1);
                //新增日累计金额记录
                limitDayDao.insertLimitDay(whereLimitDayDO);
            }
        }

        return limitAmtFlg;
    }

    /**
     * 日累计限额计算
     * @param reqDTO
     */
    private void checkLimAmt(MLppPayOnlinePayReqDTO reqDTO) {
        TrcLog.info(PubUtil.getLogFile(),"date[%s]",reqDTO.getTranDate());
        //获取当前业务的限额配置信息
        LimParaDao limParaDao = LimParaDao.getInstance();
        LimParaDO whereLimParaDO = new LimParaDO();
        whereLimParaDO.setBusiNo(LocalHeadUtil.getBusiNo());
        LimParaDO limParaDO = limParaDao.getLimParaDO(whereLimParaDO);

        if(null == limParaDO) {
            throw new BaseException(CommUtil.ERROR_NORMAL, "请配置该商户限额信息");
        }

        //获取当前账号的当日累计限额信息
        YKTLimDao yktLimDao = YKTLimDao.getInstance();
        YKTLimDO whereYKTLimDO = new YKTLimDO();
        whereYKTLimDO.setBusiNo(LocalHeadUtil.getBusiNo());
        whereYKTLimDO.setPayNo(reqDTO.getPayNo());
        YKTLimDO yktLimDO = yktLimDao.getYKTLimDO(whereYKTLimDO);
        TrcLog.info(PubUtil.getLogFile(),"yktLimDO:[%s]",yktLimDO);
        try{
            if(null == yktLimDO){
                yktLimDO = new YKTLimDO();
                yktLimDO.setBusiNo(LocalHeadUtil.getBusiNo());
                yktLimDO.setPayNo(reqDTO.getPayNo());
                yktLimDO.setTranDate(AppHeadUtil.getReqDate());
                yktLimDO.setTranAmt(0.00);
                //新增日累计限额记录是锁定 防止并发处理时日累计限额计算错误
                yktLimDO.setLockStat(BookDOConst.LOCK_STAT_YES);
                yktLimDao.insertYKTLimDO(yktLimDO);
            }else{
                //如果没有锁定 将该一卡通限额记录锁定
                if(yktLimDO.getLockStat().equals(BookDOConst.LOCK_STAT_NO)){
                    //锁定当前日累计限额记录 防止并发处理时日累计限额计算错误
                    yktLimDO.setLockStat(BookDOConst.LOCK_STAT_YES);
                    TrcLog.info(PubUtil.getLogFile(),"yktLimDO:[%s]",yktLimDO);
                    yktLimDao.updateYKTLimDO(yktLimDO, whereYKTLimDO);
                }else{
                    throw new BaseException(CommUtil.ERROR_NORMAL, "该一卡通账号正在缴费中，请稍后再试");
                }
            }
            //当前交易金额
            double prctlAmt = reqDTO.getPrctlAmt();
            TrcLog.info(PubUtil.getLogFile(),"DayAmt:[%s]",limParaDO.getDayAmt());
            //单笔限额校验
//            if (new BigDecimal(prctlAmt).compareTo(BigDecimal.valueOf(1.00)) < 0
            if (new BigDecimal(prctlAmt).compareTo(BigDecimal.valueOf(1.00)) < 0
                    || new BigDecimal(prctlAmt).compareTo(BigDecimal.valueOf(limParaDO.getTranAmt())) > 0) {
                throw new BaseException(CommUtil.ERROR_NORMAL, "充值金额不小于1.00元，且不能大于" + limParaDO.getTranAmt() + "元");
            }
            TrcLog.info(PubUtil.getLogFile(),"prctlAmt:[%s]",prctlAmt);


            //如果不是日累计限额不是今天的日累计限额 重置统计日期跟日累计金额
            if (!yktLimDO.getTranDate().equals(AppHeadUtil.getReqDate())) {

                yktLimDO.setTranAmt(0.0);
                yktLimDO.setTranDate(AppHeadUtil.getReqDate());
                TrcLog.info(PubUtil.getLogFile(),"yktLimDO:[%s]",yktLimDO);
                yktLimDao.updateYKTDayLimAmt(yktLimDO, whereYKTLimDO);
            } else {
                TrcLog.info(PubUtil.getLogFile(),"result:[%s]",new BigDecimal(prctlAmt).add(BigDecimal.valueOf(yktLimDO.getTranAmt())).compareTo(BigDecimal.valueOf(limParaDO.getDayAmt())));
                if (new BigDecimal(prctlAmt).add(BigDecimal.valueOf(yktLimDO.getTranAmt())).compareTo(BigDecimal.valueOf(limParaDO.getDayAmt())) > 0) {
                    DecimalFormat df1 =new DecimalFormat("#0.00");
                    throw new BaseException(CommUtil.ERROR_CHECK, "您当日已充值" + df1.format(yktLimDO.getTranAmt()) + "元，再次充值金额将大于日累计限额" + df1.format(limParaDO.getDayAmt()) + "元");
                }
            }

        }catch (Exception e){
            TrcLog.info(PubUtil.getLogFile(),"响应信息："+e.getMessage());
            if (null != yktLimDO) {
                yktLimDO.setLockStat(BookDOConst.LOCK_STAT_NO);
                yktLimDao.updateYKTLimDO(yktLimDO, whereYKTLimDO);
            }
            throw e;
        }
    }

    /**
     * 加锁或者解锁订单，要么全部成功，要么不执行。
     * @param jsonArray
     * @param lockFlg
     */
    public static void lockUnlockOrder(JSONArray jsonArray, boolean lockFlg) {
        String stat = "";
        String orgStat = "";
        if (lockFlg) {
            stat = OfflineDtlDO.STAT_LOCK;
            orgStat = OfflineDtlDO.STAT_WAIT_PAY;
        } else {
            stat = OfflineDtlDO.STAT_WAIT_PAY;
            orgStat = OfflineDtlDO.STAT_LOCK;
        }
        String busiNo = "";
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject object = (JSONObject) jsonArray.get(i);

            sb.append("( PROJ_NAME='").append(object.getString("proj_name")).append("' AND OWE_MONTH='")
                    .append(object.getString("owe_month")).append("' AND SUB_SER=").append(object.getInteger("sub_ser"))
                    .append(")");
            if (i != jsonArray.size() - 1) {
                sb.append(" OR ");
            }
            busiNo = object.getString("busi_no");
        }
        sb.append(")");
        String sql = String.format("UPDATE %s SET STAT='%s' WHERE BUSI_NO='%s' AND STAT='%s' AND ( %s",
                OfflineDtlDO.TABLE_NAME, stat, busiNo, orgStat, sb.toString());
        try {
            DBUtil.begin();
            int uptNum = DBUtil.executeUpdate(sql);
            //判断锁定记录条数和订单条数是否一致 不一致抛出异常
            if (uptNum != jsonArray.size()) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该学号已缴费，请查询缴费记录");
            }
            DBUtil.commit();
        } catch (Exception e) {
            DBUtil.rollback();
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该学号已缴费，请查询缴费记录");
        }
    }

    /**
     * 处理返回报文签约状态字段，登记/更新客户缴费记录信息。
     *
     * @param bookDO
     * @param busiTp
     * @param resDTO
     */
    private void succAfterDeal(BookDO bookDO, String busiTp, MLppPayOnlinePayResDTO resDTO) {
        try {

            Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap()
                    .get("BUSI_MAP_" + bookDO.getBusiNo());
            String signPat = (String) busiMap.get("SIGN_PAT");
            // 手机银行展示客户签约是以客户为维度展示签约信息，如果客户有A\B两张卡，只要有一张卡对该缴费号签约，就返回已签约。
            boolean signFlg = LppsUtils.chkCustIsSign(bookDO.getCustNo(), bookDO.getBusiNo(), bookDO.getPayNo());
            if (signFlg) {
                resDTO.setSignStat("00");
            } else {
                if (MLppUtil.PERMIT_SIGN_FLG.equals(signPat)) {
                    resDTO.setSignStat("90");
                } else {
                    resDTO.setSignStat("91");
                }
            }
            // 登记客户缴费记录表，供后续渠道查询客户下的所有缴费号。
            BookCustDO bookCustDO = new BookCustDO();
            bookCustDO.setBusiNo(bookDO.getBusiNo());
            bookCustDO.setPayNo(bookDO.getPayNo());
            String custNo = StringTool.isNullOrEmpty(bookDO.getCustNo()) ? bookDO.getOpenId() : bookDO.getCustNo();
            bookCustDO.setCustNo(custNo);
            bookCustDO.setBusiTp(busiTp);
            BookCustDO orgBookCustDO = BookCustDao.getInstance().getBookCustDO(bookCustDO);
            if (null == orgBookCustDO) {
                // 不存在则插入记录
                bookCustDO.setPlatDate(bookDO.getPlatDate());
                bookCustDO.setPlatSeq(bookDO.getPlatSeq());
                bookCustDO.setAcct(bookDO.getPayAcct());
                bookCustDO.setCustName(bookDO.getName());
                bookCustDO.setBusiName(bookDO.getBusiName());
                bookCustDO.setAddr(bookDO.getAddr());
                bookCustDO.setTotAmt(bookDO.getTotAmt());
                bookCustDO.setPrctlAmt(bookDO.getPrctlAmt());
                bookCustDO.setDctAmt(bookDO.getDctAmt());
                bookCustDO.setFeeAmt(bookCustDO.getFeeAmt());
                bookCustDO.setPayTime(bookCustDO.getLastUptTime());
                bookCustDO.setSignStat(resDTO.getSignStat());
                bookCustDO.setSignPat(signPat);
                BookCustDao.getInstance().insertBookCust(bookCustDO);
            } else {
                // 已存在则更新记录
                bookCustDO.setPlatDate(bookDO.getPlatDate());
                bookCustDO.setPlatSeq(bookCustDO.getPlatSeq());
                bookCustDO.setAcct(bookDO.getPayAcct());
                bookCustDO.setCustName(bookDO.getName());
                bookCustDO.setBusiName(bookDO.getBusiName());
                bookCustDO.setAddr(bookDO.getAddr());
                bookCustDO.setTotAmt(bookDO.getTotAmt());
                bookCustDO.setPrctlAmt(bookDO.getPrctlAmt());
                bookCustDO.setDctAmt(bookDO.getDctAmt());
                bookCustDO.setFeeAmt(bookDO.getFeeAmt());
                bookCustDO.setPayTime(bookDO.getLastUptTime());
                bookCustDO.setSignStat(resDTO.getSignStat());
                bookCustDO.setSignPat(signPat);

                BookCustDO whereBookCustDO = new BookCustDO();
                whereBookCustDO.setPayNo(bookCustDO.getPayNo());
                whereBookCustDO.setCustNo(custNo);
                whereBookCustDO.setBusiNo(bookCustDO.getBusiNo());
                BookCustDao.getInstance().updateBookCust(bookCustDO, whereBookCustDO);
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
        }
    }

    /**
     * 通用缴费前检查
     *
     * @param reqDTO
     * @throws Exception
     */
    private void chkOnlineTranBefore(MLppPayOnlinePayReqDTO reqDTO) throws Exception {

        // 重复流水检查
        BookDO origbookDO = BookDao.getInstance().getBookDOByChnlSeq(SysHeadUtil.getChnlSeq(),
                SysHeadUtil.getChnlDate(), null);
        if (origbookDO != null) {
            // 由于柜面系统第一次缴费的时候，由于核心返回警告信息。柜面客户确认后再次缴费，柜面上送的报文与上次报文除了确认标识为1外，其他要素都一样，所以要特殊处理。
            if (!LppsUtils.GM_CHNL.equals(SysHeadUtil.getChnlNo())) {
                throw new BaseException(CommUtil.ERROR_CHECK, "渠道流水已存在");
            } else {
                // 如果是确认交易并且原交易是失败，则需要更新。
                if ("1".equals(reqDTO.getConfmFlg()) && BookDOConst.HOST_STAT_FAIL.equals(origbookDO.getHostStat())) {
                    reqDTO.setUptFlg(true);
                    reqDTO.setPlatDate(origbookDO.getPlatDate());
                    reqDTO.setPlatSeq(origbookDO.getPlatSeq());
                    CLog.info(PubUtil.getLogFile(), "%s", () -> "本交易为柜面的确认交易！！！！！！");
                } else {
                    throw new BaseException(CommUtil.ERROR_CHECK, "渠道流水已存在");
                }
            }
        }

        // 优惠检查
        if (BookDOConst.PAY_TYPE_CASH.equals(reqDTO.getPayTp())) { // 现金交易无法使用
            if (new BigDecimal(reqDTO.getDctAmt()).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(BigDecimal.ZERO) > 0
                    || reqDTO.getMLppPayOnlinePayReqDctListDTOList().size() > 0) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "现金缴费无法使用优惠");
            }
        } else {
            // 2023-09-20营销平台有随机立减优惠，渠道不知道随机立减多少，如果只有一条随机立减的优惠，这时候送的优惠金额是0，但是有优惠列表。所以不能根据金额来判断是否有优惠了，只能根据是否有优惠列表来判断。
            if (reqDTO.getMLppPayOnlinePayReqDctListDTOList().size() > 0) {
                chkDctCalculate(reqDTO);
            }
        }

    }

    /**
     * 预记登记簿表
     *
     * @param reqDTO
     * @return
     * @throws Exception
     */
    private BookDO preRegBookJrnl(MLppPayOnlinePayReqDTO reqDTO,double totDctAmt) throws Exception {
        BookDO transBookDO = new BookDO();
        transBookDO.setPlatDate(PubUtil.getPlatDate());
        transBookDO.setPlatSeq((String) PubUtil.getLocalMap().get("PLAT_SEQ"));
        //midRmrk存放班级信息
        transBookDO.setMidRmrk(reqDTO.getRmrk3());
        //收单流水赋值
        if (StringTool.isNullOrEmpty(reqDTO.getClrDate())) {
            transBookDO.setReqDate(SysHeadUtil.getChnlDate());
            transBookDO.setClrDate(transBookDO.getPlatDate());
            transBookDO.setReqSeq(SysHeadUtil.getChnlSeq());
        } else {
            //reqDate存放交易日期
            transBookDO.setReqDate(reqDTO.getTranDate());
            transBookDO.setClrDate(reqDTO.getClrDate());
            transBookDO.setReqSeq(reqDTO.getPosSeq());
        }

        // 交易时间
//		transBookDO.setReqTime(SysHeadUtil.getChnlTime());
        transBookDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
        transBookDO.setRespDate(PubUtil.getPlatDate());
        transBookDO.setRespSeq((String) PubUtil.getLocalMap().get("RESP_SEQ"));
        // 缴费方式，如果是非联网缴费修改缴费类型为02
        transBookDO.setTranTp(reqDTO.getTranTp());
        boolean isOnline = ParaBusiBaseDO.isOnline();
        if (!isOnline) {
            transBookDO.setTranTp(BookDOConst.TRAN_TP_OFFLINE_PAY);
        }
        // 交易代码
        transBookDO.setTranCode((String) ElemUtil.get("__GDTA_FORMAT[0].__GDTA_SVCNAME"));
        transBookDO.setTranStat(BookDOConst.TRAN_STAT_INIT);// 预计超时
        transBookDO.setHostStat(BookDOConst.HOST_STAT_INIT);

        // 不能根据金额来判断了，因为有随机立减金额，所以只能根据是否有优惠列表来判断。
        if (reqDTO.getMLppPayOnlinePayReqDctListDTOList().size() > 0) {
            transBookDO.setDctFlg(BookDOConst.DCT_FLG_Y);
        } else {
            transBookDO.setDctFlg(BookDOConst.DCT_FLG_N);
        }
        transBookDO.setDctStat(BookDOConst.DCT_STAT_INIT);
        transBookDO.setOthStat(BookDOConst.OTH_STAT_INIT);
        transBookDO.setChnlNo(SysHeadUtil.getChnlNo());
        // 收单系统的流水无账务的补录流水， 二期需要特殊处理.!!!!!!
        if (LppsUtils.POS_CHNL.equals(SysHeadUtil.getChnlNo())) {
            transBookDO.setSeqTp(BookDOConst.SEQ_TYPE_ADDED);
        } else {
            transBookDO.setSeqTp(BookDOConst.SEQ_TYPE_NORMAL);
        }
        transBookDO.setLegaNo("");
        transBookDO.setBusiNo(LocalHeadUtil.getBusiNo());
        transBookDO.setBusiName(ParaBusiBaseDO.getBusiName());
        transBookDO.setEntrNo(ParaBusiBaseDO.getMainEntrNo());
        transBookDO.setEntrName(ParaBusiBaseDO.getMainEntrName());
        String subEntrNo = CommUtil.trim(LocalHeadUtil.getClrBrch());// 子单位编号
        ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO(subEntrNo);
        if (paraEntrDO != null) {
            if ("Y".equals(paraEntrDO.getIntrmAcctFlg())) {
                transBookDO.setPayeeAcct(paraEntrDO.getIntrmAcct());// 转入账户
                transBookDO.setPayeeAcctName(paraEntrDO.getIntrmAcctName());// 转入账号名称
            } else {
                transBookDO.setPayeeAcct(paraEntrDO.getEntrAcct());// 转入账户
                transBookDO.setPayeeAcctName(paraEntrDO.getEntrAcctName());// 转入账号名称
            }

            transBookDO.setBelongBrch(paraEntrDO.getEntrAcctBank());
            if (ParaEntrDO.CLR_DIM_TP_MERT_MULTI.equals(paraEntrDO.getClrDimTp())) {// 多商户
                transBookDO.setSubEntrNo(CommUtil.trim(LocalHeadUtil.getClrBrch())); // 代理子单位编号
                transBookDO.setSubEntrName(""); // 代理子单位名称
            }
        }

        transBookDO.setTermNo(AppHeadUtil.getTermNo());
        transBookDO.setTlrNo(AppHeadUtil.getTlrNo());
        transBookDO.setBrch(AppHeadUtil.getBrch());
        transBookDO.setAuthTlrNo(AuthUtil.getAuthTlrNo());
        transBookDO.setAuthBrch(AuthUtil.getAuthBrch());
        if ("MLppPaySglPay".equals(transBookDO.getTranCode())) {
            transBookDO.setRecvSndFlg(BookDOConst.SR_FLAG_RECV);// 往来标志"0-往帐
            // 1-来帐"
        } else {
            transBookDO.setRecvSndFlg(BookDOConst.SR_FLAG_SEND);// 往来标志"0-往帐
            // 1-来帐"
        }

        transBookDO.setAmt(reqDTO.getAmt());
        transBookDO.setLateFeeAmt(reqDTO.getLateFeeAmt());
        transBookDO.setFeeAmt(reqDTO.getFeeAmt());
        transBookDO.setDctAmt(reqDTO.getDctAmt());
        transBookDO.setTotAmt(reqDTO.getTotAmt());
        transBookDO.setPrctlAmt(reqDTO.getPrctlAmt());
        transBookDO.setRfndStat(BookDOConst.REF_STAT_INIT);
        transBookDO.setPayTp(reqDTO.getPayTp());
        transBookDO.setCustNo(reqDTO.getCustNo());
        transBookDO.setOpenId(reqDTO.getOpenId());
        transBookDO.setCustName(reqDTO.getCustName());
        transBookDO.setCurr("01");
        transBookDO.setCashRemFlg("0");
        transBookDO.setPayAcct(reqDTO.getAcct());
        transBookDO.setPayAcctName(reqDTO.getAcctName());
        transBookDO.setWdrMeth("");
        transBookDO.setVchTp(reqDTO.getVchTp());
        transBookDO.setVchNo(reqDTO.getVchNo());
        transBookDO.setVchDate(reqDTO.getVchDate());
        transBookDO.setCertTp(reqDTO.getCertTp());
        transBookDO.setCertNo(reqDTO.getCertNo());
        transBookDO.setSumCode(ParaBusiDO.getMLppPayOnlinePaySumCode());
        transBookDO.setSumDesc(ParaBusiDO.getMLppPayOnlinePaySumDesc());
        transBookDO.setPrtStat(BookDOConst.HAND_TYPE_TODO);
        transBookDO.setPayNo(reqDTO.getPayNo());
        transBookDO.setCtctPhoneNo(reqDTO.getCtctPhoneNo());
        transBookDO.setOweMonth(reqDTO.getMonth());
        transBookDO.setAddr(reqDTO.getAddr());
        transBookDO.setName(reqDTO.getName());
        transBookDO.setCtctPhoneNo(reqDTO.getCtctPhoneNo());
        //存放减免总金额
        transBookDO.setLegaNo(String.valueOf(totDctAmt));

        if (ParaBusiBaseDO.isNeedChk()) {
            transBookDO.setChkFlg(BookDOConst.CHK_FLG_Y);// 对账标志
            String hostChkNo = PubUtil.getHostChkNo(transBookDO.getBusiNo());
            transBookDO.setChkNo(hostChkNo);
        } else {
            transBookDO.setChkFlg(BookDOConst.CHK_FLG_N);// 对账标志
        }

        transBookDO.setChkStat(BookDOConst.CHK_STAT_TODO);
        transBookDO.setErrTp(BookDOConst.ERR_TYPE_OK);
        transBookDO.setProcNum(0);

        transBookDO.setLockStat(BookDOConst.LOCK_STAT_NO);
        transBookDO.setMsgClob(reqDTO.getMsgClob());

        // 将发起渠道的ip先保存在shortrmrk中，如果是现金交易冲正的话，需要送给核心对应的ip地址。
        transBookDO.setShortRmrk(SysHeadUtil.getReqIP());

        // 2024-04-29 Dac字段保存商户类型，供后续手机银行查询明细使用。
        Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap()
                .get("BUSI_MAP_" + transBookDO.getBusiNo());
        String entrNo = (String) busiMap.get("ENTR_NO");
//		TrcLog.info("test.log", "entrNo=" + entrNo);
        // 根据单位编号获取业务类型
        Map<String, Object> entrInfo = LppsUtils.getEntrInfo(entrNo);
        String busiTp = (String) entrInfo.get("SHORT_RMRK");
//		TrcLog.info("test.log", "busitp=" + busiTp);
        transBookDO.setDac(busiTp);
        if(StringTool.isNullOrEmpty(reqDTO.getBusiTp())){
            reqDTO.setBusiTp(busiTp);
        }

        if (reqDTO.isUptFlg()) {
            BookDO whereBookDO = new BookDO();
            whereBookDO.setPlatDate(reqDTO.getPlatDate());
            whereBookDO.setPlatSeq(reqDTO.getPlatSeq());
            BookDao.getInstance().updateBook(transBookDO, whereBookDO);
        } else {
            BookDao.getInstance().insertBook(transBookDO);
        }

        // 辅助信息表先不登记了
//		BookAuxDO bookAuxDO = new BookAuxDO();
//		bookAuxDO.setPlatDate(transBookDO.getPlatDate()); // 平台日期
//		bookAuxDO.setPlatSeq(transBookDO.getPlatSeq()); // 平台流水
//		if (!StringTool.isNullOrEmpty(reqDTO.getMsgClob())) {
//			byte[] base64 = CommUtil.decodeBase64(reqDTO.getMsgClob()); // 将Base64转为二进制
//			String strBase64 = new String(base64);
//			bookAuxDO.setDataClob(strBase64);
//		}
//		BookAuxDao.getInstance().insertBookAux(bookAuxDO);

        DBUtil.commit();

        return transBookDO;
    }

    /**
     * 登记优惠信息
     *
     * @param reqDTO
     * @return
     * @throws Exception
     */
    private List<DctBookDO> preRegDctInfo(MLppPayOnlinePayReqDTO reqDTO, BookDO bookDO) throws Exception {
        List<DctBookDO> DctBookDOList = new ArrayList<>();
        if (reqDTO.getMLppPayOnlinePayReqDctListDTOList() != null) {
            for (int k = 0; k < reqDTO.getMLppPayOnlinePayReqDctListDTOList().size(); k++) {
                DctBookDO dctBookDO = new DctBookDO();
                dctBookDO.setPlatDate(bookDO.getPlatDate());
                dctBookDO.setPlatSeq(bookDO.getPlatSeq());
                dctBookDO.setSer(k + 1);
                dctBookDO.setDctId(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(k).getDctId());
                dctBookDO.setDctName(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(k).getDctName());
                dctBookDO.setDctTp(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(k).getDctTp());
                dctBookDO.setDctSubTp(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(k).getDctSubTp());
                dctBookDO.setDctQta(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(k).getDctQta());
                dctBookDO.setDctAmt(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(k).getDctAmt());
                dctBookDO.setOrdNo(bookDO.getPlatDate() + bookDO.getPlatSeq());
                dctBookDO.setBusiNo(bookDO.getBusiNo());
                dctBookDO.setBusiName(bookDO.getBusiName());
                dctBookDO.setChkStat("00");
                dctBookDO.setLockStat("N");

                DctBookDOList.add(dctBookDO);
            }
        }

        return DctBookDOList;
    }

    /**
     * 营销平台计算优惠并核对
     *
     * @param reqDTO
     */
    private void chkDctCalculate(MLppPayOnlinePayReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        DctCalculateReqDTO dctCalculateReqDTO = new DctCalculateReqDTO();
        dctCalculateReqDTO.setChnlNo(SysHeadUtil.getChnlNo());
        dctCalculateReqDTO.setCustNo(reqDTO.getCustNo());
        dctCalculateReqDTO.setCard(reqDTO.getAcct());
        dctCalculateReqDTO.setBusiNo(LocalHeadUtil.getBusiNo());
        dctCalculateReqDTO.setTotAmt(reqDTO.getTotAmt());
        List<DctCalculateReqDctListDTO> dctCalculateReqDctListDTOList = new ArrayList<DctCalculateReqDctListDTO>();
        if (reqDTO.getMLppPayOnlinePayReqDctListDTOList() != null) {
            for (int i = 0; i < reqDTO.getMLppPayOnlinePayReqDctListDTOList().size(); i++) {
                DctCalculateReqDctListDTO dctCalculateReqDctListDTO = new DctCalculateReqDctListDTO();
                dctCalculateReqDctListDTO.setDctId(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i).getDctId());
                dctCalculateReqDctListDTO.setDctName(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i).getDctName());
                dctCalculateReqDctListDTO.setDctTp(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i).getDctTp());
                dctCalculateReqDctListDTO
                        .setDctSubTp(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i).getDctSubTp());
                dctCalculateReqDctListDTO.setDctQta(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i).getDctQta());
                dctCalculateReqDctListDTO.setDctAmt(reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i).getDctAmt());

                dctCalculateReqDctListDTOList.add(dctCalculateReqDctListDTO);
            }
        }
        dctCalculateReqDTO.setDctCalculateReqDctListDTOList(dctCalculateReqDctListDTOList);
        DctCalculateResDTO dctCalculateResDTO = new DctCalculateResDTO();
        try {
            dctCalculateResDTO = DctService.getInstance().callDctCalculate(dctCalculateReqDTO, PubUtil.getPlatDate(),
                    (String) PubUtil.getLocalMap().get("PLAT_SEQ"));
        } catch (Exception e) {
            throw e;
        }
        double dctAmt = dctCalculateResDTO.getDctAmt();
        double randAmt = dctCalculateResDTO.getRandomAmt();
        double prctlAmt = dctCalculateResDTO.getPrctlAmt();
        double origDctAmt = reqDTO.getDctAmt();
        BigDecimal bigOrigDctAmt = new BigDecimal(origDctAmt).setScale(2, BigDecimal.ROUND_HALF_UP);
        double origPrctAmt = reqDTO.getPrctlAmt();
        BigDecimal bigOrigPrctAmt = new BigDecimal(origPrctAmt).setScale(2, BigDecimal.ROUND_HALF_UP);

        // 营销返回优惠总金额-随机立减金额=渠道优惠金额
        double tmpDctAmt = CommUtil.subtract(dctAmt, randAmt);
        if (new BigDecimal(tmpDctAmt).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(bigOrigDctAmt) != 0) {
            CLog.info(logFile, "营销平台返回的优惠金额:%f,上送的优惠金额:%f", () -> dctAmt, () -> origDctAmt);
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "上送的优惠金额与营销平台计算的不一致");
        }
        // 对比实付金额,营销实付金额+随机立减等于渠道送的实付金额。
        tmpDctAmt = CommUtil.add(prctlAmt, randAmt);
        if (new BigDecimal(tmpDctAmt).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(bigOrigPrctAmt) != 0) {
            CLog.info(logFile, "营销平台返回的实付金额:%f,上送的实付金额:%f", () -> prctlAmt, () -> origPrctAmt);
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "上送的实付金额与营销平台计算的不一致");
        }

        // 随机立减金额渠道无法知道，需要将营销平台返回的随机立减金额赋值到请求报文对应的字段上。
        for (int i = 0; i < reqDTO.getMLppPayOnlinePayReqDctListDTOList().size(); i++) {
            MLppPayOnlinePayReqDctListDTO reqList = reqDTO.getMLppPayOnlinePayReqDctListDTOList().get(i);
            for (int j = 0; j < dctCalculateResDTO.getLists().size(); j++) {
                // 根据优惠编号进行关联
                DctCalculateResDctListDTO resList = dctCalculateResDTO.getLists().get(j);
                if (reqList.getDctId().equals(resList.getDctId())) {
                    reqList.setDctAmt(resList.getDctAmt());
                    // 匹配上了就继续下一个。
                    break;
                }
            }
        }

        CLog.info(logFile, "渠道上送实付金额%f, 营销计算后实付%f。渠道上送优惠%f，营销计算后优惠%f", () -> reqDTO.getPrctlAmt(), () -> prctlAmt,
                () -> reqDTO.getDctAmt(), () -> dctAmt);
        // 修改优惠金额和实付金额
        reqDTO.setPrctlAmt(prctlAmt);
        reqDTO.setDctAmt(dctAmt);

    }

    /**
     * 通用缴费-记账
     *
     * @param bookDO
     * @param dctBookDOList
     * @throws Exception
     */

    private void dealMLppPayOnlinePayAcct(BookDO bookDO, List<DctBookDO> dctBookDOList, MLppPayOnlinePayResDTO resDTO)
            throws Exception {

        //收单或小惠渠道 是通知交易 只通知不去核心记账 核心状态和交易状态为成功
        if (!LppsUtils.POS_CHNL.equals(bookDO.getChnlNo())) {
            // 核心记账
            dealMLppPayOnlinePayAcctCallHost(bookDO);
        } else {
            bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
        }

        // 营销记账
        if (BookDOConst.DCT_FLG_Y.equals(bookDO.getDctFlg())) {
            if(!LppsUtils.POS_CHNL.equals(bookDO.getChnlNo())){
                dealMLppPayOnlinePayAcctCallDct(bookDO, dctBookDOList);
            }else{
                //收单或者小惠 不需要生活缴费平台进行优惠核销 更改流水优惠状态为成功
                bookDO.setDctStat(BookDOConst.DCT_STAT_SUCC);
                // 登记优惠信息
                for (DctBookDO dctBookDO : dctBookDOList) {
                    dctBookDO.setDctStat(bookDO.getDctStat());
                    //直接设置状态为11-帐平 该优惠不参与优惠对账
                    dctBookDO.setChkStat(ChkConst.CHK_STAT_EQUAL);
                    DctBookDao.getInstance().insertDctBook(dctBookDO);
                }
            }
        }

        boolean isOnline = ParaBusiBaseDO.isOnline();
        if (isOnline) {
            // 联网缴费到第三方记账
            dealMLppPayOnlinePayAcctCallOth(bookDO, resDTO);
            //超时不更新日累计限额
            if(ParaBusiBaseDO.getRelatSys().equals(BookDOConst.BUSI_YKT)){
                //更新该一卡通账号的日累计限额
                YKTLimDao yktLimDao = YKTLimDao.getInstance();
                YKTLimDO whereYKTLimDO = new YKTLimDO();
                whereYKTLimDO.setBusiNo(bookDO.getBusiNo());
                whereYKTLimDO.setPayNo(bookDO.getPayNo());
                YKTLimDO yktLimDO = yktLimDao.getYKTLimDO(whereYKTLimDO);
                yktLimDO.setLockStat(BookDOConst.LOCK_STAT_NO);
                yktLimDO.setTranAmt(new BigDecimal(yktLimDO.getTranAmt()).add(BigDecimal.valueOf(bookDO.getPrctlAmt())).doubleValue());
                yktLimDao.updateYKTLimDO(yktLimDO, whereYKTLimDO);
            }
        }
    }

    /**
     * 通用缴费-核心记账
     *
     * @param transBookDO
     * @throws Exception
     */
    private void dealMLppPayOnlinePayAcctCallHost(BookDO transBookDO) throws Exception {
        transBookDO.setReqHostDate(transBookDO.getPlatDate());
        transBookDO.setReqHostSeq(LppsUtils.getLfBankSeq());
        try {
            // 调用记账组件服务
            FActTranAcctSingleReqDTO factTranAcctSingleReqDTO = new FActTranAcctSingleReqDTO();
            factTranAcctSingleReqDTO.setDeAcct(transBookDO.getPayAcct());
            factTranAcctSingleReqDTO.setDeAcctName(transBookDO.getPayAcctName());
            factTranAcctSingleReqDTO.setDeCurr("01");
            factTranAcctSingleReqDTO.setCrAcct(transBookDO.getPayeeAcct());
            factTranAcctSingleReqDTO.setCrAcctName(transBookDO.getPayeeAcctName());
            factTranAcctSingleReqDTO.setTranAmt(transBookDO.getPrctlAmt());
            factTranAcctSingleReqDTO.setSumCode(transBookDO.getSumCode());
            factTranAcctSingleReqDTO.setSumDesc(transBookDO.getSumDesc());
            factTranAcctSingleReqDTO.setPayTp(transBookDO.getPayTp());
            factTranAcctSingleReqDTO.setBusiNo(transBookDO.getBusiNo());
            // 业务种类编码
            factTranAcctSingleReqDTO.setBusiKdNo(ParaBusiDO.getMLppPayOnlinePayBusiKdNo());
            // 现金交易获取现金项目代码
            if ("0".equals(transBookDO.getPayTp())) {
                factTranAcctSingleReqDTO.setCashCode(ParaBusiDO.getMLppPayOnlinePayCashCode());
            }

            // 凭证字段赋值
            factTranAcctSingleReqDTO.setDeVchTp(transBookDO.getVchTp());
            factTranAcctSingleReqDTO.setDeVchNo(transBookDO.getVchNo());
            factTranAcctSingleReqDTO.setDeVchDate(transBookDO.getVchDate());

            // 对手金融机构字段赋值。
            // 借方金融机构信息。如果交易类型为转账。则调用1671查询账户信息
            if (BookDOConst.PAY_TYPE_TRAN.equals(transBookDO.getPayTp())) {
                FActQryAcctInfoReqDTO reqDTO = new FActQryAcctInfoReqDTO();
                reqDTO.setAcct(transBookDO.getPayAcct());
                FActQryAcctInfoResDTO acctInfoResDTO = HostService.getInstance().callFActQryAcctInfo(reqDTO);
                factTranAcctSingleReqDTO.setDeOrgCode(acctInfoResDTO.getOpenAcctBrch());
                factTranAcctSingleReqDTO.setDeOrgName(acctInfoResDTO.getBrchName());
                factTranAcctSingleReqDTO.setDeOrgTp("13");
                if (!acctInfoResDTO.getCustName().equals(transBookDO.getPayAcctName())) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "付款人账户名称不正确");
                }
            }

            // 先处理贷方的金融机构代码。
            factTranAcctSingleReqDTO.setCrOrgName("廊坊银行股份有限公司");
            factTranAcctSingleReqDTO.setCrOrgTp("13");
//			factTranAcctSingleReqDTO.setCrOrgCode(""); //取内部户的开户机构号。
            String crOrgCode = "";
            if (!StringTool.isNullOrEmpty(factTranAcctSingleReqDTO.getCrAcct())
                    && factTranAcctSingleReqDTO.getCrAcct().length() > 6) {
                crOrgCode = factTranAcctSingleReqDTO.getCrAcct().substring(0, 6);
            }
            factTranAcctSingleReqDTO.setCrOrgCode(crOrgCode); // 取内部户的开户机构号,内部户前6位是开户机构

            FActTranAcctSingleResDTO factTranAcctSingleResDTO = HostService.getInstance().callFActTranAcctSingle(
                    factTranAcctSingleReqDTO, transBookDO.getReqHostDate(), transBookDO.getReqHostSeq());

            // 状态赋值
            transBookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            transBookDO.setRetCode(SysHeadResUtil.getRetCode());
            transBookDO.setRetMsg(SysHeadResUtil.getRetMsg());
            transBookDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
            transBookDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());
            transBookDO.setOpenCustBrch(factTranAcctSingleResDTO.getOpenCustBrch());
        } catch (BaseException e) {
            // 状态赋值
            if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
            } else {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                transBookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
            }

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

            String errCode = SysHeadResUtil.getRetCode();
            String errMsg = SysHeadResUtil.getRetMsg();
            String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
            if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
                transBookDO.setRetCode(retCode);
                transBookDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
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

                transBookDO.setRetCode(errCode);
                transBookDO.setRetMsg(errMsg);
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                transBookDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
            }
            throw e;
        }
    }

    /**
     * 通用缴费-营销平台记账
     *
     * @param transBookDO
     * @param dctBookDOList
     * @throws Exception
     */
    private void dealMLppPayOnlinePayAcctCallDct(BookDO transBookDO, List<DctBookDO> dctBookDOList) throws Exception {
        String logFile = PubUtil.getLogFile();
        try {
            // 调用记账组件服务
            DctPayReqDTO dctPayReqDTO = new DctPayReqDTO();
            dctPayReqDTO.setChnlNo(transBookDO.getChnlNo());
            dctPayReqDTO.setCustNo(transBookDO.getCustNo());
            dctPayReqDTO.setPhoneNo(transBookDO.getCtctPhoneNo());
            dctPayReqDTO.setCard(transBookDO.getPayAcct());
            dctPayReqDTO.setBusiNo(transBookDO.getBusiNo());
            dctPayReqDTO.setTotAmt(transBookDO.getTotAmt());
            dctPayReqDTO.setPrctlAmt(transBookDO.getPrctlAmt());
            dctPayReqDTO.setDctAmt(transBookDO.getDctAmt());
            dctPayReqDTO.setOrdNo(dctBookDOList.get(0).getOrdNo());
            dctPayReqDTO.setPayMeth("");
            dctPayReqDTO.setUserName(transBookDO.getPayAcctName());
            List<DctPayReqDctListDTO> dctPayReqDctListDTOList = new ArrayList<DctPayReqDctListDTO>();
            if (dctBookDOList != null) {
                for (int k = 0; k < dctBookDOList.size(); k++) {
                    DctPayReqDctListDTO dctPayReqDctListDTO = new DctPayReqDctListDTO();
                    dctPayReqDctListDTO.setDctId(dctBookDOList.get(k).getDctId());
                    dctPayReqDctListDTO.setDctName(dctBookDOList.get(k).getDctName());
                    dctPayReqDctListDTO.setDctTp(dctBookDOList.get(k).getDctTp());
                    dctPayReqDctListDTO.setDctSubTp(dctBookDOList.get(k).getDctSubTp());
                    dctPayReqDctListDTO.setDctQta(dctBookDOList.get(k).getDctQta());
                    dctPayReqDctListDTO.setDctAmt(dctBookDOList.get(k).getDctAmt());
                    dctPayReqDctListDTOList.add(dctPayReqDctListDTO);
                }
            }
            dctPayReqDTO.setDctPayReqDctListDTOList(dctPayReqDctListDTOList);

            transBookDO.setDctDate(transBookDO.getPlatDate());
            transBookDO.setDctSeq(LppsUtils.getLfBankSeq());
            DctPayResDTO dctPayResDTO = DctService.getInstance().callDctPay(dctPayReqDTO, transBookDO.getPlatDate(),
                    transBookDO.getDctSeq());

            // 状态赋值
            transBookDO.setDctStat(BookDOConst.DCT_STAT_SUCC);
            List<DctPayResDctListDTO> lists = dctPayResDTO.getDctPayResDctListDTOList();
            BigDecimal totBankAmt = new BigDecimal(0);
            BigDecimal totMertAmt = new BigDecimal(0);
            // 将每笔优惠id对应的优惠金额赋值到对应bookdo对象里面。
            for (int i = 0; i < lists.size(); i++) {
                DctPayResDctListDTO dctPayResDctListDTO = lists.get(i);
                for (int j = 0; j < dctBookDOList.size(); j++) {
                    if (dctBookDOList.get(j).getDctId().equals(dctPayResDctListDTO.getDctId())) {
                        dctBookDOList.get(j).setDctBankAmt(dctPayResDctListDTO.getDctBankAmt());
                        dctBookDOList.get(j).setDctMertAmt(dctPayResDctListDTO.getDctMertAmt());
                        dctBookDOList.get(j).setDctFeeTp(dctPayResDctListDTO.getDctFeeTp());
                        dctBookDOList.get(j).setDctBankPart(dctPayResDctListDTO.getDctBankPart());
                        dctBookDOList.get(j).setDctMertPart(dctPayResDctListDTO.getDctMertPart());
                        dctBookDOList.get(j).setDctBankAcctName(dctPayResDctListDTO.getDctBankAcctName());
                        dctBookDOList.get(j).setDctDesc(dctPayResDctListDTO.getDctDesc());
                        dctBookDOList.get(j).setDctBankAcct(dctPayResDctListDTO.getDctBankAcct());
                        dctBookDOList.get(j).setDctBankBrch(dctPayResDctListDTO.getDctBankBrch());
                        dctBookDOList.get(j).setDctMertAcct(dctPayResDctListDTO.getDctMertAcct());
                        dctBookDOList.get(j).setDctMertBrch(dctPayResDctListDTO.getDctMertBrch());
                        dctBookDOList.get(j).setDctMertBrchName(dctPayResDctListDTO.getDctMertBrchName());
                        dctBookDOList.get(j).setDctShareTp(dctPayResDctListDTO.getDctShareTp());
                        // 累计银行承担金额和商户承担金额
                        totBankAmt = totBankAmt.add(new BigDecimal(dctBookDOList.get(j).getDctBankAmt()));
                        totMertAmt = totMertAmt.add(new BigDecimal(dctBookDOList.get(j).getDctMertAmt()));
                        break;
                    }
                }
            }

            transBookDO.setAmt(totBankAmt.doubleValue());
            // 再对比一下返回优惠总金额与上送的是否一致。
            if (new BigDecimal(dctPayResDTO.getDctAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)
                    .compareTo(new BigDecimal(transBookDO.getDctAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)) != 0) {
                CLog.info(logFile, "营销平台核销后返回的优惠金额:%f,试算的优惠金额:%f", () -> dctPayResDTO.getDctAmt(),
                        () -> transBookDO.getDctAmt());
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "营销平台核销返回优惠金额与试算不一致");
            }

        } catch (BaseException e) {
            // 状态赋值
            if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setDctStat(BookDOConst.DCT_STAT_TIMEOUT);
            } else {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                transBookDO.setDctStat(BookDOConst.DCT_STAT_FAIL);
            }
            transBookDO.setRetCode(e.getErrorCode());
            transBookDO.setRetMsg(e.getErrorDesc());

            String errCode = SysHeadResUtil.getRetCode();
            String errMsg = SysHeadResUtil.getRetMsg();
            String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
            if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
                transBookDO.setRetCode(retCode);
                transBookDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setDctStat(BookDOConst.DCT_STAT_TIMEOUT);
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

                transBookDO.setRetCode(errCode);
                transBookDO.setRetMsg(errMsg);
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                // 防止核心成功后校验返回数据不一致报错，导致营销状态更新错误。
                if (!BookDOConst.DCT_STAT_SUCC.equals(transBookDO.getDctStat())) {
                    transBookDO.setDctStat(BookDOConst.DCT_STAT_FAIL);
                }
            }
            throw e;
        } finally {
            // 登记优惠信息
            for (int i = 0; i < dctBookDOList.size(); i++) {
                dctBookDOList.get(i).setDctStat(transBookDO.getDctStat());
                DctBookDao.getInstance().insertDctBook(dctBookDOList.get(i));
            }
        }
    }

    /**
     * 通用缴费-第三方记账
     *
     * @param transBookDO
     * @param resDTO
     * @throws Exception
     */
    private void dealMLppPayOnlinePayAcctCallOth(BookDO transBookDO, MLppPayOnlinePayResDTO resDTO) throws Exception {
        String logFile = PubUtil.getLogFile();
        transBookDO.setOthDate(transBookDO.getPlatDate());
        transBookDO.setOthSeq(LppsUtils.getQqwtSeq());
        String busiTp = ParaBusiBaseDO.getRelatSys();
        try {
            // 调用记账组件服务
            OcpLppTrdPayReqDTO ocpLppTrdPayReqDTO = new OcpLppTrdPayReqDTO();
            ocpLppTrdPayReqDTO.setTranTp(transBookDO.getTranTp());
            ocpLppTrdPayReqDTO.setPayTp(transBookDO.getPayTp());
            ocpLppTrdPayReqDTO.setPayNo(transBookDO.getPayNo());
            ocpLppTrdPayReqDTO.setMonth(transBookDO.getOweMonth());
            ocpLppTrdPayReqDTO.setAcct(transBookDO.getPayAcct());
            ocpLppTrdPayReqDTO.setAcctName(transBookDO.getPayAcctName());
            ocpLppTrdPayReqDTO.setAmt(transBookDO.getAmt());
            ocpLppTrdPayReqDTO.setLateFeeAmt(transBookDO.getLateFeeAmt());
            ocpLppTrdPayReqDTO.setFeeAmt(transBookDO.getFeeAmt());
            ocpLppTrdPayReqDTO.setTotAmt(transBookDO.getTotAmt());
            ocpLppTrdPayReqDTO.setCurr(transBookDO.getCurr());
            ocpLppTrdPayReqDTO.setMsgClob(transBookDO.getMsgClob());
            OcpLppTrdPayResDTO othPayResDTO = new OcpLppTrdPayResDTO();
            if(BookDOConst.BUSI_YKT.equals(busiTp)){
                //请求外联时拼接成账户充值的请求路径
                AppHeadUtil.setSceneNo("accountrecharge");
				//一卡通 保存订单编号到BillNo字段
                transBookDO.setBillNo(transBookDO.getOthDate()+transBookDO.getOthSeq());
                transBookDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
                //拉分支  处理一卡通
                othPayResDTO = YKTOcpService.getInstance().callOcpLppTrdPay(ocpLppTrdPayReqDTO,
                        transBookDO.getOthDate(), transBookDO.getOthSeq());  

            }else{
                othPayResDTO = OcpService.getInstance().callOcpLppTrdPay(ocpLppTrdPayReqDTO,
                        transBookDO.getOthDate(), transBookDO.getOthSeq());
            }

            // 状态赋值
            transBookDO.setOthStat(BookDOConst.OTH_STAT_SUCC);
            transBookDO.setRetCode(SysHeadResUtil.getRetCode());
            transBookDO.setRetMsg(SysHeadResUtil.getRetMsg());
            resDTO.setBal(othPayResDTO.getBal());
            resDTO.setAddr(othPayResDTO.getAddr());
            resDTO.setCustName(othPayResDTO.getCustName());
//			String msgClob = transBookDO.getMsgClob() + "!@#" + othPayResDTO.getMsgClob();
            String msgClob = othPayResDTO.getMsgClob();
            transBookDO.setMsgClob(msgClob);
            transBookDO.setOweMonth(othPayResDTO.getPayTime());
        } catch (BaseException e) {

            // 状态赋值
            if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setOthStat(BookDOConst.OTH_STAT_TIMEOUT);
            } else {
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                transBookDO.setOthStat(BookDOConst.OTH_STAT_FAIL);
            }
            TrcLog.info(PubUtil.getLogFile(),"错误信息：[%s]",e.getErrorDesc());
            transBookDO.setRetCode(e.getErrorCode());
            transBookDO.setRetMsg(e.getErrorDesc());
            String errCode = transBookDO.getRetCode();
            String errMsg = transBookDO.getRetMsg();
            TrcLog.info(PubUtil.getLogFile(),"errMsg：[%s]",errMsg);
            String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
            TrcLog.info(PubUtil.getLogFile(),"retCode：[%s]",retCode);
            if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
                transBookDO.setRetCode(retCode);
                transBookDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
                transBookDO.setOthStat(BookDOConst.OTH_STAT_TIMEOUT);
            } else {
                String txStat = SysHeadResUtil.getTranStat();
                if (!StringTool.isNullOrEmpty(txStat) && CommUtil.TRAN_STAT_TIMEOUT.equals(txStat)) {
                    String retMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]");
                    TrcLog.info(PubUtil.getLogFile(),"retMsg：[%s]",retMsg);
                    errCode = retCode;
                    errMsg = retMsg;
                }
                if (StringTool.isNullOrEmpty(errCode)) {
                    errCode = CommUtil.ERROR_NORMAL;
                }
                if (StringTool.isNullOrEmpty(errMsg)) {
                    errMsg = "通用系统错误";
                }
                TrcLog.info(PubUtil.getLogFile(),"errMsg：[%s]",errMsg);
                transBookDO.setRetCode(errCode);
                transBookDO.setRetMsg(errMsg);
                transBookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                transBookDO.setOthStat(BookDOConst.OTH_STAT_FAIL);
            }
            throw e;
        }
    }

    /**
     * 登记异常信息表。后续异常处理任务进行统一处理
     *
     * @param bookDO
     */
    public void regExpBook(BookDO bookDO) {
        // 往账由于是先到核心记账，如果核心不是明确失败都需要登记。后续如果有来账则单独新增。
        if (BookDOConst.SR_FLAG_SEND.equals(bookDO.getRecvSndFlg())
                && (!bookDO.getHostStat().equals(BookDOConst.TRAN_STAT_FAIL)
                && !bookDO.getHostStat().equals(BookDOConst.TRAN_STAT_INIT))) {
            ExpBookDO expDO = new ExpBookDO();
            expDO.setPlatDate(bookDO.getPlatDate());
            expDO.setPlatSeq(bookDO.getPlatSeq());
            expDO.setRegTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
            expDO.setTabName(BookDO.TABLE_NAME);
            expDO.setTranTp(bookDO.getTranTp());
            expDO.setTranCode(bookDO.getTranCode());
            expDO.setTranStat(bookDO.getTranStat());
            expDO.setReqHostDate(bookDO.getReqHostDate());
            expDO.setReqHostSeq(bookDO.getReqHostSeq());
            expDO.setHostStat(bookDO.getHostStat());
            expDO.setDctFlg(bookDO.getDctFlg());
            expDO.setDctDate(bookDO.getDctDate());
            expDO.setDctSeq(bookDO.getDctSeq());
            expDO.setDctStat(bookDO.getDctStat());
            expDO.setOthDate(bookDO.getOthDate());
            expDO.setOthSeq(bookDO.getOthSeq());
            expDO.setOthStat(bookDO.getOthStat());
            expDO.setChnlNo(bookDO.getChnlNo());
            expDO.setBusiNo(bookDO.getBusiNo());
            expDO.setBusiName(bookDO.getBusiName());
            expDO.setRecvSndFlg(bookDO.getRecvSndFlg());
            expDO.setCustNo(bookDO.getCustNo());
            expDO.setPayAcct(bookDO.getPayAcct());
            expDO.setPayeeAcct(bookDO.getPayeeAcct());
            expDO.setPayAcctName(bookDO.getPayAcctName());
            expDO.setPayeeAcctName(bookDO.getPayeeAcctName());
            expDO.setPayNo(bookDO.getPayNo());
            expDO.setLockStat("N");
            expDO.setProcNum(0);
            ExpBookDao.getInstance().insertExpBook(expDO);
        }
    }

    @SuppressWarnings({"unchecked", "unused"})
    private void buildMsgClob(BookDO bookDO, List<DctBookDO> dctBookDOList) {
        String msgClob = "";
        try {
            int num = dctBookDOList.size();
            ArrayList<Map<String, Object>> list = new ArrayList<Map<String, Object>>(num);
            for (int i = 0; i < num; i++) {
                DctBookDO dctBookDO = dctBookDOList.get(i);
                Map<String, Object> mapList = new HashedMap<>();
                mapList.put("discounId", dctBookDO.getDctId());
                mapList.put("discountName", dctBookDO.getDctName());
                mapList.put("discountType", dctBookDO.getDctTp());
                mapList.put("discountSubType", dctBookDO.getDctSubTp());
                mapList.put("discountQuota", dctBookDO.getDctQta());
                mapList.put("discountAmount", dctBookDO.getDctAmt());
                list.add(mapList);
            }
            Map<String, Object> map = new HashedMap<String, Object>();
            // 如果clob不为空，则将优惠信息加入到clob中
            if (!StringTool.isNullOrEmpty(bookDO.getMsgClob())) {
                // 先解析msgclob
                byte[] decode = Base64.getDecoder().decode(bookDO.getMsgClob());
                String data = new String(decode, "UTF-8");
                map = (Map<String, Object>) JSON.parse(data);
            }
            map.put("discountInfoList", list);

            // 实付金额和优惠总金额
            map.put("dct_amt", bookDO.getDctAmt());
            map.put("prctl_amt", bookDO.getPrctlAmt());

            String clob = JSON.toJSONString(map);
            msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));
            bookDO.setMsgClob(msgClob);
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
        }
    }

    /**
     * 记账成功后修改非联网缴费明细状态。
     *
     * @param list
     */
    public void dealOfflineDtl(List<OfflineDtlDO> list, BookDO bookDO, String projTp) {
        OfflineDtlDao instance = OfflineDtlDao.getInstance();
        if (OfflineProjDO.PROJ_TP_MER_IMPORT.equals(projTp)) {
            for (OfflineDtlDO offlineDtlDO : list) {
                offlineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
                offlineDtlDO.setPlatDate(bookDO.getPlatDate());
                offlineDtlDO.setPlatSeq(bookDO.getPlatSeq());
                //增加缴费方式-非联网缴费批量退款使用
                offlineDtlDO.setPayTp(bookDO.getPayTp());
                instance.updateOfflineDtl(offlineDtlDO, offlineDtlDO);
            }
        } else {
            // 自主录入的需要插入缴费明细表。
            for (OfflineDtlDO offlineDtlDO : list) {
                offlineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
                offlineDtlDO.setPlatDate(bookDO.getPlatDate());
                offlineDtlDO.setPlatSeq(bookDO.getPlatSeq());
                // 获取批次最大序号。
                Long offlineMaxSer = instance.getOfflineMaxSer(offlineDtlDO);
                offlineDtlDO.setSubSer(offlineMaxSer + 1);
                instance.insertOfflineDtl(offlineDtlDO);
            }
        }
        bookDO.setOthStat(BookDOConst.OTH_STAT_SUCC);
    }
}
