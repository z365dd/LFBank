package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.QryLimitAmtResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineBillDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineBillDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.YKTOcpService;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.LimParaDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.YKTLimDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.LimParaDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.YKTLimDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.sun.org.apache.bcel.internal.generic.NEW;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections4.map.HashedMap;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayQryTrdLoanReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayQryTrdLoanResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdLoanQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdLoanQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppPayQryTrdLoanService.java<br>
 * 功能说明: 通用欠费查询服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2023年8月10日上午9:39:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yangjqa 创建<br>
 */
public class MLppPayQryTrdLoanService {
    // 单例模式
    private static MLppPayQryTrdLoanService inst = null;

    private MLppPayQryTrdLoanService() {
    }

    public static synchronized MLppPayQryTrdLoanService getInstance() {
        if (inst == null) {
            inst = new MLppPayQryTrdLoanService();
        }
        return inst;
    }

    /**
     * 通用欠费查询
     *
     * @param reqDTO
     * @return resDTO
     * @throws Exception
     */
    public MLppPayQryTrdLoanResDTO dealMLppPayQryTrdLoan(MLppPayQryTrdLoanReqDTO reqDTO) throws Exception {
        MLppPayQryTrdLoanResDTO resDTO = new MLppPayQryTrdLoanResDTO();
        String logFile = PubUtil.getLogFile();

        boolean isOnline = ParaBusiBaseDO.isOnline();
        Map<String, Object> resMap = new HashedMap<String, Object>();
        String busiTp = ParaBusiBaseDO.getRelatSys();
        // 联网缴费。
        if (isOnline) {
            if (StringTool.isNullOrEmpty(reqDTO.getMonth())) {
                //一卡通月份非必输
                if(!BookDOConst.BUSI_YKT.equals(busiTp)) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "月不能为空");
                }
            }
            if (StringTool.isNullOrEmpty(reqDTO.getPayNo())) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号不能为空");
            }
            OcpLppTrdLoanQryReqDTO othReqDTO = new OcpLppTrdLoanQryReqDTO();
            othReqDTO.setPayNo(reqDTO.getPayNo());
            othReqDTO.setMonth(reqDTO.getMonth());
            othReqDTO.setMsgClob(reqDTO.getMsgClob());

            OcpLppTrdLoanQryResDTO othResDTO = new OcpLppTrdLoanQryResDTO();
            //使用T_PIP_BUSI中的RELAT_SYS字段 判断是不是  YKT
            try {
                if(BookDOConst.BUSI_YKT.equals(busiTp)){

                    //请求外联时拼接成余额查询的请求路径
                    AppHeadUtil.setSceneNo("balancequery");
                    QryLimitAmtResDTO qryLimitAmtResDTO = new QryLimitAmtResDTO();
                    qryLimitAmtResDTO = qryLimitAmt(othReqDTO,qryLimitAmtResDTO);
                    TrcLog.info(logFile,"限额信息：[%s],",qryLimitAmtResDTO.toString());
                    //拉分支  处理一卡通
                    othResDTO = YKTOcpService.getInstance().callOcpLppTrdLoanQry(othReqDTO, PubUtil.getPlatDate(),
                            (String) PubUtil.getLocalMap().get("PLAT_SEQ"),qryLimitAmtResDTO);
                }else{
                    //其他处理无需变动
                    othResDTO = OcpService.getInstance().callOcpLppTrdLoanQry(othReqDTO, PubUtil.getPlatDate(),
                            (String) PubUtil.getLocalMap().get("PLAT_SEQ"));
                }
            } catch (Exception e) {
                throw e;
            }

            resDTO.setPayNo(othResDTO.getPayNo());
            resDTO.setName(othResDTO.getName());
            resDTO.setAddr(othResDTO.getAddr());
            resDTO.setTotAmt(othResDTO.getTotAmt());
            resDTO.setAmt(othResDTO.getAmt());
            resDTO.setFeeAmt(othResDTO.getFeeAmt());
            resDTO.setLateFeeAmt(othResDTO.getLateFeeAmt());
            resDTO.setMsgClob(othResDTO.getMsgClob());
            resDTO.setBal(othResDTO.getBal());
            resDTO.setPayTime(othResDTO.getPayTime());
            Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap()
                    .get("BUSI_MAP_" + LocalHeadUtil.getBusiNo());
            resDTO.setBusiName((String) busiMap.get("BUSI_NAME"));
        } else {
            TrcLog.info(logFile, "非联网缴费业务");
            //缴费账单编号 唯一
            String payBillNo = "bill" + PubUtil.getPlatDate() + LppsUtils.getPlatSeq();
            Double totAmt = 0.00;
            Double feeAmt = 0.00;
            Double lateFeeAmt = 0.00;
            String projTp = reqDTO.getProjTp();
            String msgClob = "";
            // 自主录入的缴费，没有缴费明细，客户查询出来如果想要缴费，则自主录入缴费信息进行缴费。
            if (!StringTool.isNullOrEmpty(projTp) && OfflineProjDO.PROJ_TP_SELF_IMPORT.equals(projTp)) {
                OfflineProjDO whereOfflineProjDO = new OfflineProjDO();
                whereOfflineProjDO.setBusiNo(LocalHeadUtil.getBusiNo());
                whereOfflineProjDO.setOweMonth(reqDTO.getOweMonth());
                whereOfflineProjDO.setProjTp(projTp);
                List<OfflineProjDO> listOfflineProjDO = OfflineProjDao.getInstance()
                        .listOfflineProjDO(whereOfflineProjDO);
                ArrayList<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
                int pay_bill_ser = 0;
                for (OfflineProjDO offlineProjDO : listOfflineProjDO) {
                    Map<String, Object> mapList = new HashedMap<>();
//                    mapList.put("busi_name", offlineProjDO.getBusiName());
//                    mapList.put("proj_tp", offlineProjDO.getProjTp());
                    mapList.put("busi_no", offlineProjDO.getBusiNo());
                    mapList.put("proj_desc", offlineProjDO.getProjDesc());
                    mapList.put("stu_id", offlineProjDO.getShortRmrk());
                    mapList.put("proj_name", offlineProjDO.getProjName());
                    mapList.put("tot_amt", offlineProjDO.getAmt());
                    totAmt = LppsUtils.add(totAmt, offlineProjDO.getAmt());
                    mapList.put("owe_month", offlineProjDO.getOweMonth());
                    mapList.put("pay_bill_ser", pay_bill_ser++);
                    mapList.put("sub_ser", 0);
                    mapList.put("dct_amt", 0.00);
                    //保存账单序号
                    list.add(mapList);
                }
                //2024-05-23 跟行方确认 非联网缴费pay_no存放学号
                resMap.put("stu_id", reqDTO.getPayNo());
                resMap.put("owe_month", reqDTO.getOweMonth());
                //业务确定如果录入多个自主录入缴费项目  支持拆分支付
                resMap.put("sepa_flg", "Y");
                resMap.put("proj_tp", projTp);
                resMap.put("rec_num", listOfflineProjDO.size());
                resMap.put("list", list);
                resMap.put("pay_bill_no", payBillNo);
                String clob = JSON.toJSONString(resMap);
                TrcLog.info(logFile, "clob[%s]", clob);
                msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));
                resDTO.setMsgClob(msgClob);
            } else { // 非自主录入缴费，前提是合作单位先导入待缴费明细，然后查询出来进行缴费。
                OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
                whereOfflineDtlDO.setBusiNo(LocalHeadUtil.getBusiNo());
                // 状态默认为待缴费的记录。
                whereOfflineDtlDO.setStat(OfflineDtlDO.STAT_WAIT_PAY);
                whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
//                whereOfflineDtlDO.setStuClass(reqDTO.getStuClass());
                whereOfflineDtlDO.setStuId(reqDTO.getPayNo());
                whereOfflineDtlDO.setProjTp(reqDTO.getProjTp());
                whereOfflineDtlDO.setPhoneNo(reqDTO.getPhoneNo());
                String nowDate = DateTool.getNowDate();
                whereOfflineDtlDO.setStrDate(nowDate);
                whereOfflineDtlDO.setEndDate(nowDate);
                // 查询出来总条数。
                List<OfflineDtlDO> listOfflineDtlDOPage = OfflineDtlDao.getInstance()
                        .listOfflineDtlDO(whereOfflineDtlDO);

                // 将结果存入 map
                ArrayList<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
                for (int i = 0; i < listOfflineDtlDOPage.size(); i++) {
                    OfflineDtlDO offlineDtlDO = listOfflineDtlDOPage.get(i);
                    Map<String, Object> mapList = new HashedMap<>();
//                    mapList.put("busi_name", offlineDtlDO.getBusiName());
//                    mapList.put("proj_tp", offlineDtlDO.getProjTp());
//                    mapList.put("pay_no", offlineDtlDO.getPayNo());
//                    mapList.put("addr", offlineDtlDO.getAddr());
//                    mapList.put("cert_tp", offlineDtlDO.getCertTp());
//                    mapList.put("cert_no", offlineDtlDO.getCertNo());
//                    mapList.put("college", offlineDtlDO.getCollege());
//                    mapList.put("school", offlineDtlDO.getSchool());
//                    mapList.put("major", offlineDtlDO.getMajor());
//                    mapList.put("car_no", offlineDtlDO.getCarNo());
                    mapList.put("busi_no", offlineDtlDO.getBusiNo());
                    //保存账单序号
                    mapList.put("pay_bill_ser", i + 1);
                    mapList.put("tot_amt", offlineDtlDO.getTotAmt());
                    mapList.put("sub_ser", offlineDtlDO.getSubSer());
                    mapList.put("proj_name", offlineDtlDO.getProjName());
                    mapList.put("owe_month", offlineDtlDO.getOweMonth());
//                    mapList.put("name", offlineDtlDO.getName());
//                    mapList.put("phone_no", offlineDtlDO.getPhoneNo());
//                    mapList.put("stu_id", offlineDtlDO.getStuId());
//                    mapList.put("stu_class", offlineDtlDO.getStuClass());
                    totAmt = LppsUtils.add(totAmt, LppsUtils.sub(offlineDtlDO.getTotAmt(),offlineDtlDO.getDctAmt()));
                    mapList.put("dct_amt", offlineDtlDO.getDctAmt());
//                    mapList.put("fee_amt", offlineDtlDO.getFeeAmt());
                    feeAmt = LppsUtils.add(feeAmt, offlineDtlDO.getFeeAmt());
//                    mapList.put("late_fee_amt", offlineDtlDO.getLateFeeAmt());
                    lateFeeAmt = LppsUtils.add(lateFeeAmt, offlineDtlDO.getLateFeeAmt());
                    list.add(mapList);
                }

                if (listOfflineDtlDOPage.size() > 0) {
                    OfflineDtlDO offlineDtlDO = listOfflineDtlDOPage.get(0);
                    resMap.put("stu_id", offlineDtlDO.getStuId());
                    resMap.put("name", offlineDtlDO.getName());
                    resMap.put("stu_class", offlineDtlDO.getStuClass());
                    resDTO.setName(offlineDtlDO.getName());
                    resDTO.setBusiName(offlineDtlDO.getBusiName());
                }
                resMap.put("owe_month", reqDTO.getOweMonth());
                resMap.put("proj_tp", projTp);
                //获取是否支持拆分支付
                Map<String, Object> item = OfflineProjDao.getInstance().getSepaFlg(whereOfflineDtlDO);
                String flg = (String) item.get("FLG");
                if (!StringTool.isNullOrEmpty(flg)) {
                    String[] split = flg.split("\\|");
                    resMap.put("sepa_flg", split[1]);
                }
                resMap.put("rec_num", listOfflineDtlDOPage.size());
                resMap.put("pay_bill_no", payBillNo);
                resMap.put("list", list);
                String clob = JSON.toJSONString(resMap);
                TrcLog.info(logFile, "clob[%s]", clob);
                msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));
                resDTO.setMsgClob(msgClob);
                resDTO.setTotAmt(totAmt);
                resDTO.setFeeAmt(feeAmt);
                resDTO.setLateFeeAmt(lateFeeAmt);
            }
            try {
                String payBill = LppsUtils.gzipCompress(msgClob);
                //保存缴费账单信息
                if(!CollectionUtils.isEmpty(((ArrayList)resMap.get("list")))){
                    OfflineBillDO whereBillDo = new OfflineBillDO();
                    whereBillDo.setBusiNo(LocalHeadUtil.getBusiNo());
                    whereBillDo.setBusiName(ParaBusiBaseDO.getBusiName());

                    whereBillDo.setPayBillNo(payBillNo);
                    whereBillDo.setPlatDate(PubUtil.getPlatDate());
                    whereBillDo.setMsgClob(payBill);
                    OfflineBillDao.getInstance().insertOfflineBill(whereBillDo);
                    TrcLog.info(logFile, "缴费账单信息保存成功");
                }
            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
            }
        }


        return resDTO;
    }

    public QryLimitAmtResDTO qryLimitAmt(OcpLppTrdLoanQryReqDTO othReqDTO,QryLimitAmtResDTO qryLimitAmtResDTO) {
        //获取当前业务的限额配置信息
        LimParaDao limParaDao = LimParaDao.getInstance();
        LimParaDO whereLimParaDO = new LimParaDO();
        whereLimParaDO.setBusiNo(LocalHeadUtil.getBusiNo());
        LimParaDO limParaDO = limParaDao.getLimParaDO(whereLimParaDO);

        if(null == limParaDO) {
            throw new BaseException(CommUtil.ERROR_NORMAL, "请配置该商户限额信息");
        }
        //单笔限额
        BigDecimal tranAmt = BigDecimal.valueOf(limParaDO.getTranAmt());
        //日累计限额
        BigDecimal dayAmt = BigDecimal.valueOf(limParaDO.getDayAmt());
        //单笔限额
        BigDecimal singleLimitAmt = tranAmt.setScale(2,BigDecimal.ROUND_HALF_UP);
        //日累计限额
        BigDecimal dayLimitAmt = dayAmt.setScale(2,BigDecimal.ROUND_HALF_UP);
        //获取当前账号的当日累计限额信息
        YKTLimDao yktLimDao = YKTLimDao.getInstance();
        YKTLimDO whereYKTLimDO = new YKTLimDO();
        whereYKTLimDO.setBusiNo(LocalHeadUtil.getBusiNo());
        whereYKTLimDO.setPayNo(othReqDTO.getPayNo());
        YKTLimDO yktLimDO = yktLimDao.getYKTLimDO(whereYKTLimDO);
        TrcLog.info(PubUtil.getLogFile(),"yktLimDO:[%s]",yktLimDO);
        //当日累计金额，如果当日未查到结果 就返回一个默认0
        BigDecimal dayAccumlatedAmt;
        if (yktLimDO ==null){
             dayAccumlatedAmt = new BigDecimal("0.00");
        } else if (!yktLimDO.getTranDate().isEmpty() && !yktLimDO.getTranDate().equals(AppHeadUtil.getReqDate())){
            dayAccumlatedAmt = new BigDecimal("0.00");
        }else {
             dayAccumlatedAmt = (yktLimDO !=null) ? BigDecimal.valueOf(yktLimDO.getTranAmt()) : BigDecimal.ZERO;

        }

        //计算当天还可以充值多少金额
        BigDecimal remainingAmt =dayLimitAmt.subtract(dayAccumlatedAmt);
        //如果剩余金额小于0，返回0；
        if (remainingAmt.compareTo(BigDecimal.ZERO) < 0){
            remainingAmt = BigDecimal.ZERO;
        }


        qryLimitAmtResDTO.setSingleLimitAmt(singleLimitAmt);
        qryLimitAmtResDTO.setDayLimitAmt(dayLimitAmt);
        qryLimitAmtResDTO.setRemainingAmt(remainingAmt);

        return qryLimitAmtResDTO;
    }

}
