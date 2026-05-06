package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import java.awt.print.Book;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring_abf.busi.mlpp.dto.in.*;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import org.springframework.util.CollectionUtils;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.DctBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.DctBookDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.InAppHeadResUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppQrySglBookListService.java<br>
 * 功能说明: 通用缴费流水列表查询服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2023年8月10日上午9:39:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yangjqa 创建<br>
 */
public class MLppQrySglBookListService {
    // 单例模式
    private static MLppQrySglBookListService inst = null;

    private MLppQrySglBookListService() {
    }

    public static synchronized MLppQrySglBookListService getInstance() {
        if (inst == null) {
            inst = new MLppQrySglBookListService();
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
    public MLppQryBookListResDTO dealMLppQrySglBookList(MLppQryBookListReqDTO reqDTO) throws Exception {
        String logFile = PubUtil.getLogFile();
        String strDate = reqDTO.getStrDate();
        String endDate = reqDTO.getEndDate();
        // 开始时间和结束时间的校验 间隔不超过一个月 开始时间不能大于结束时间
        checkDateDuring(strDate, endDate);
        if (!LppsUtils.LPPS_CHNL.equals(SysHeadUtil.getChnlNo())) {
            //如果小惠渠道 不需要上送客户号 需要上送open_id
            if (StringTool.isNullOrEmpty(reqDTO.getOpenId()) && StringTool.isNullOrEmpty(reqDTO.getPayNo()) && StringTool.isNullOrEmpty(reqDTO.getCustNo())) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请输入客户号、缴费号或者开户id");
            }
        }
        // 每页条数
        int endIndex = (int) AppHeadUtil.getReqRecNum();
        if (0 == endIndex) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "每页返回记录条数需要大于0");
        } else if (endIndex > 100) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "每页返回记录条数需要小于等于100");
        }
        //组装查询条件
        BookDO whereTransBookDO = new BookDO();
        whereTransBookDO.setBusiNo(reqDTO.getBusiNo());
        whereTransBookDO.setTranStat(reqDTO.getTranStat());
        whereTransBookDO.setChnlNo(reqDTO.getChnlNo());
        whereTransBookDO.setRespDate(reqDTO.getOrigRespDate());
        whereTransBookDO.setRespSeq(reqDTO.getOrigRespSeq());
        whereTransBookDO.setPayNo(reqDTO.getPayNo());
        TrcLog.info(logFile, "Brch:[" + reqDTO.getBrch() + "]");
        whereTransBookDO.setBrch(reqDTO.getBrch());
        whereTransBookDO.setTlrNo(reqDTO.getTlrNo());
        whereTransBookDO.setRfndStat(reqDTO.getRfndStat());
        whereTransBookDO.setCustNo(reqDTO.getCustNo());
        whereTransBookDO.setDac(reqDTO.getMertTp());
        whereTransBookDO.setOpenId(reqDTO.getOpenId());
        whereTransBookDO.setTranTp(reqDTO.getTranTp());

        //根据是否为退款 设置查询账号
        if(!StringTool.isNullOrEmpty(reqDTO.getTranTp())){
            if(BookDOConst.TRAN_TP_RTN_PAY.equals(reqDTO.getTranTp())){
                whereTransBookDO.setPayeeAcct(reqDTO.getAcct());
            }else{
                whereTransBookDO.setPayAcct(reqDTO.getAcct());
            }
        }

        //根据是否为退款 设置查询客户名称
        if(!StringTool.isNullOrEmpty(reqDTO.getName())){
            if(BookDOConst.TRAN_TP_RTN_PAY.equals(reqDTO.getTranTp())){
                whereTransBookDO.setPayeeAcctName(reqDTO.getName());
            }else{
                whereTransBookDO.setPayAcctName(reqDTO.getName());
            }
        }
        whereTransBookDO.setOweMonth(reqDTO.getOweMonth());
        boolean isOnline = true;
        if(StringTool.isNullOrEmpty(reqDTO.getBusiNo())){
            if(!BookDOConst.TYPE_WATER.equals(reqDTO.getMertTp())){
                isOnline = false;
            }
        }else{
            //是否联机缴费
            isOnline =  ParaBusiBaseDO.isOnline();
        }


        if(!isOnline && StringTool.isNullOrEmpty(reqDTO.getPayNo())){
            whereTransBookDO.setPayNo(reqDTO.getStuId());
        }
        TrcLog.info(logFile, "是否为联机交易：" + isOnline);
        TrcLog.info(logFile,
                "请求参数为：[" + reqDTO.getBusiNo() + "," + reqDTO.getTranStat() + "," + reqDTO.getChnlNo() + ","
                        + reqDTO.getOrigRespDate() + "," + reqDTO.getOrigRespSeq() + "," + reqDTO.getAcct() + ","
                        + reqDTO.getPayNo() + "," + reqDTO.getBrch() + "," + reqDTO.getTlrNo() + "]");
        //获取批量标志 0-单笔 1-批量
        String autoFlg = reqDTO.getAutoFlg();
        //整体数据汇总
        Map<String, Object> tmpMap = countTotData(whereTransBookDO, reqDTO.getStrDate(), reqDTO.getEndDate(), autoFlg);

        long totNum = tmpMap.get("TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("TOT_NUM") + "");
        double totAmt = tmpMap.get("TOT_AMT") == null ? 0.00 : Double.parseDouble(tmpMap.get("TOT_AMT") + "");
        double dctAmt = tmpMap.get("DCT_AMT") == null ? 0.00 : Double.parseDouble(tmpMap.get("DCT_AMT") + "");
        long succTotNum = tmpMap.get("SUCC_TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("SUCC_TOT_NUM") + "");
        double succTotAmt = tmpMap.get("SUCC_TOT_AMT") == null ? 0
                : Double.parseDouble(tmpMap.get("SUCC_TOT_AMT") + "");
        long failTotNum = tmpMap.get("FAIL_TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("FAIL_TOT_NUM") + "");
        double failTotAmt = tmpMap.get("FAIL_TOT_AMT") == null ? 0
                : Double.parseDouble(tmpMap.get("FAIL_TOT_AMT") + "");
        long revsTotNum = tmpMap.get("REVS_TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("REVS_TOT_NUM") + "");
        double revsTotAmt = tmpMap.get("REVS_TOT_AMT") == null ? 0
                : Double.parseDouble(tmpMap.get("REVS_TOT_AMT") + "");

        if (totNum == 0) {
            MLppQryBookListResDTO resDTO = new MLppQryBookListResDTO();
            List<MLppQryBookListResBookListDTO> mLppQryBookListResBookListDTOList = new ArrayList<MLppQryBookListResBookListDTO>();
            resDTO.setMLppQryBookListResBookListDTOList(mLppQryBookListResBookListDTOList);
            return resDTO;
        }
        InAppHeadResUtil.setTotNum(totNum);
        List<BookDO> transBookDOList = new ArrayList<>();
        //如果是联机交易
        if ("0".equals(autoFlg)) {
            transBookDOList = BookDao.getInstance().listTransBookDOForPageNew(whereTransBookDO,
                    reqDTO.getStrDate(), reqDTO.getEndDate());
            //如果是批量扣款
        } else if ("1".equals(autoFlg)) {
            List<BatDtlDO> batDtlDOList = BookDao.getInstance().listBatTransBookDOForPageNew(whereTransBookDO,
                    reqDTO.getStrDate(), reqDTO.getEndDate());
            transBookDOList = rebuildList(transBookDOList, batDtlDOList);
            //如果是全部查询
        } else {
            transBookDOList = BookDao.getInstance().listAllBookDOForPageNew(whereTransBookDO,
                    reqDTO.getStrDate(), reqDTO.getEndDate());
        }

        if (!CollectionUtils.isEmpty(transBookDOList)) {
            InAppHeadResUtil.setRespRecNum(transBookDOList.size());
        }

        if (endIndex >= totNum) {
            InAppHeadResUtil.setEndFlg("Y");
        } else {
            InAppHeadResUtil.setEndFlg("N");
        }

        MLppQryBookListResDTO resDTO = new MLppQryBookListResDTO();
        resDTO.setTotNum(totNum);
        resDTO.setTotAmt(totAmt);
        resDTO.setDctAmt(dctAmt);
        resDTO.setSuccTotNum(succTotNum);
        resDTO.setSuccTotAmt(succTotAmt);
        resDTO.setFailTotNum(failTotNum);
        resDTO.setFailTotAmt(failTotAmt);
        resDTO.setRevsTotNum(revsTotNum);
        resDTO.setRevsTotAmt(revsTotAmt);

        List<MLppQryBookListResBookListDTO> mLppQryBookListResBookListDTOList = new ArrayList<MLppQryBookListResBookListDTO>();
        if (!CollectionUtils.isEmpty(transBookDOList)) {
            for (int k = 0; k < transBookDOList.size(); k++) {
                MLppQryBookListResBookListDTO mLppQryBookListResBookListDTO = new MLppQryBookListResBookListDTO();
                mLppQryBookListResBookListDTO.setPlatDate(transBookDOList.get(k).getPlatDate());
                mLppQryBookListResBookListDTO.setPlatSeq(transBookDOList.get(k).getPlatSeq());
                mLppQryBookListResBookListDTO.setReqDate(transBookDOList.get(k).getReqDate());
                mLppQryBookListResBookListDTO.setReqSeq(transBookDOList.get(k).getReqSeq());
                mLppQryBookListResBookListDTO.setReqTime(transBookDOList.get(k).getReqTime());
                mLppQryBookListResBookListDTO.setRespDate(transBookDOList.get(k).getRespDate());
                mLppQryBookListResBookListDTO.setRespSeq(transBookDOList.get(k).getRespSeq());
                mLppQryBookListResBookListDTO.setTranTp(transBookDOList.get(k).getTranTp());
                mLppQryBookListResBookListDTO.setTranCode(transBookDOList.get(k).getTranCode());
                mLppQryBookListResBookListDTO.setTranStat(transBookDOList.get(k).getTranStat());
                mLppQryBookListResBookListDTO.setHostDate(transBookDOList.get(k).getHostDate());
                mLppQryBookListResBookListDTO.setHostSeq(transBookDOList.get(k).getHostSeq());
                mLppQryBookListResBookListDTO.setHostStat(transBookDOList.get(k).getHostStat());
                mLppQryBookListResBookListDTO.setDctFlg(transBookDOList.get(k).getDctFlg());
                mLppQryBookListResBookListDTO.setDctDate(transBookDOList.get(k).getDctDate());
                mLppQryBookListResBookListDTO.setDctSeq(transBookDOList.get(k).getDctSeq());
                mLppQryBookListResBookListDTO.setDctStat(transBookDOList.get(k).getDctStat());
                mLppQryBookListResBookListDTO.setOthDate(transBookDOList.get(k).getOthDate());
                mLppQryBookListResBookListDTO.setOthSeq(transBookDOList.get(k).getOthSeq());
                mLppQryBookListResBookListDTO.setOthStat(transBookDOList.get(k).getOthStat());
                mLppQryBookListResBookListDTO.setChnlNo(transBookDOList.get(k).getChnlNo());
                mLppQryBookListResBookListDTO.setLegaNo(transBookDOList.get(k).getLegaNo());

                mLppQryBookListResBookListDTO.setBusiNo(transBookDOList.get(k).getBusiNo());
                mLppQryBookListResBookListDTO.setBusiName(transBookDOList.get(k).getBusiName());
                mLppQryBookListResBookListDTO.setEntrNo(transBookDOList.get(k).getEntrNo());
                mLppQryBookListResBookListDTO.setEntrName(transBookDOList.get(k).getEntrName());
                mLppQryBookListResBookListDTO.setTermNo(transBookDOList.get(k).getTermNo());
                mLppQryBookListResBookListDTO.setTlrNo(transBookDOList.get(k).getTlrNo());
                mLppQryBookListResBookListDTO.setBrch(transBookDOList.get(k).getBrch());
                mLppQryBookListResBookListDTO.setAuthTlrNo(transBookDOList.get(k).getAuthTlrNo());
                mLppQryBookListResBookListDTO.setAuthBrch(transBookDOList.get(k).getAuthBrch());
                mLppQryBookListResBookListDTO.setInsptTlrNo(transBookDOList.get(k).getInsptTlrNo());
                mLppQryBookListResBookListDTO.setInsptBrch(transBookDOList.get(k).getInsptBrch());
                mLppQryBookListResBookListDTO.setRecvSndFlg(transBookDOList.get(k).getRecvSndFlg());
                mLppQryBookListResBookListDTO.setAmt(transBookDOList.get(k).getAmt());
                mLppQryBookListResBookListDTO.setLateFeeAmt(transBookDOList.get(k).getLateFeeAmt());
                mLppQryBookListResBookListDTO.setFeeAmt(transBookDOList.get(k).getFeeAmt());
                mLppQryBookListResBookListDTO.setDctAmt(transBookDOList.get(k).getDctAmt());
                mLppQryBookListResBookListDTO.setTotAmt(transBookDOList.get(k).getTotAmt());
                mLppQryBookListResBookListDTO.setPrctlAmt(transBookDOList.get(k).getPrctlAmt());
                mLppQryBookListResBookListDTO.setRfndStat(transBookDOList.get(k).getRfndStat());
                mLppQryBookListResBookListDTO.setRfndAmt(transBookDOList.get(k).getRfndAmt());
                mLppQryBookListResBookListDTO.setPayTp(transBookDOList.get(k).getPayTp());
                mLppQryBookListResBookListDTO.setCurr(transBookDOList.get(k).getCurr());
                mLppQryBookListResBookListDTO.setCashRemFlg(transBookDOList.get(k).getCashRemFlg());
                //进行账号脱敏
                if(transBookDOList.get(k).getTranTp().equals(BookDOConst.TRAN_TP_RTN_PAY)){
                    mLppQryBookListResBookListDTO.setPayAcct(payAcctHide(transBookDOList.get(k).getPayeeAcct()));
                    mLppQryBookListResBookListDTO.setPayAcctName(payAccNametHide(transBookDOList.get(k).getPayeeAcctName()));
                }else{
                    mLppQryBookListResBookListDTO.setPayAcct(payAcctHide(transBookDOList.get(k).getPayAcct()));
                    mLppQryBookListResBookListDTO.setPayAcctName(payAccNametHide(transBookDOList.get(k).getPayAcctName()));
                }

                mLppQryBookListResBookListDTO.setPayeeAcct(payAcctHide(transBookDOList.get(k).getPayeeAcct()));
                mLppQryBookListResBookListDTO.setPayeeAcctName(payAccNametHide(transBookDOList.get(k).getPayeeAcctName()));
                mLppQryBookListResBookListDTO.setWdrMeth(transBookDOList.get(k).getWdrMeth());
                mLppQryBookListResBookListDTO.setVchTp(transBookDOList.get(k).getVchTp());
                mLppQryBookListResBookListDTO.setVchNo(transBookDOList.get(k).getVchNo());
                mLppQryBookListResBookListDTO.setVchDate(transBookDOList.get(k).getVchDate());
                mLppQryBookListResBookListDTO.setCertTp(transBookDOList.get(k).getCertTp());
                mLppQryBookListResBookListDTO.setCertNo(transBookDOList.get(k).getCertNo());
                mLppQryBookListResBookListDTO.setSumCode(transBookDOList.get(k).getSumCode());
                mLppQryBookListResBookListDTO.setSumDesc(transBookDOList.get(k).getSumDesc());
                mLppQryBookListResBookListDTO.setPrtStat(transBookDOList.get(k).getPrtStat());
                mLppQryBookListResBookListDTO.setPayNo(transBookDOList.get(k).getPayNo());
                mLppQryBookListResBookListDTO.setOweMonth(transBookDOList.get(k).getOweMonth());
                mLppQryBookListResBookListDTO.setAddr(transBookDOList.get(k).getAddr());
                mLppQryBookListResBookListDTO.setCtctPhoneNo(transBookDOList.get(k).getCtctPhoneNo());
                mLppQryBookListResBookListDTO.setBillNo(transBookDOList.get(k).getBillNo());
                mLppQryBookListResBookListDTO.setPayDate(transBookDOList.get(k).getPayDate());
                mLppQryBookListResBookListDTO.setRetCode(transBookDOList.get(k).getRetCode());
                mLppQryBookListResBookListDTO.setRetMsg(transBookDOList.get(k).getRetMsg());
                mLppQryBookListResBookListDTO.setCustNo(transBookDOList.get(k).getCustNo());
                mLppQryBookListResBookListDTO.setName(transBookDOList.get(k).getName());
                mLppQryBookListResBookListDTO.setOpenCustBrch(transBookDOList.get(k).getOpenCustBrch());
                mLppQryBookListResBookListDTO.setAutoFlg("A".equals(transBookDOList.get(k).getPayTp()) ? "1" : "0");
                //只有非联机缴费 才需要去数据库查询组装对应的二级循环列表
                if (!isOnline) {
                    List<MLppQryBookListResBookListSubListDTO> subList = new ArrayList<>();
                    //使用DctBookDO传递平台流水和平台日期
                    OfflineDtlDO whereSubBookDO = new OfflineDtlDO();
                    whereSubBookDO.setPlatDate(transBookDOList.get(k).getPlatDate());
                    whereSubBookDO.setPlatSeq(transBookDOList.get(k).getPlatSeq());
                    //根据流水和日期获取这笔缴费的详细信息 诸如学号、姓名等
                    mLppQryBookListResBookListDTO.setStuClass(transBookDOList.get(k).getMidRmrk());
                    List<OfflineDtlDO> offlineDtlDOList = BookDao.getInstance().getSubList(whereSubBookDO);
                    if (!CollectionUtils.isEmpty(offlineDtlDOList)) {
                        //管理台打印收据需要姓名、班级
                        OfflineDtlDO item = offlineDtlDOList.get(0);
                        mLppQryBookListResBookListDTO.setName(item.getName());
                        for (OfflineDtlDO offlineDtlDO : offlineDtlDOList) {
                            MLppQryBookListResBookListSubListDTO itemDto = new MLppQryBookListResBookListSubListDTO();
                            itemDto.setOweMonth(offlineDtlDO.getOweMonth());
                            itemDto.setDctAmt(offlineDtlDO.getDctAmt());
                            itemDto.setProjName(offlineDtlDO.getProjName());
                            itemDto.setSubSer(offlineDtlDO.getSubSer());
                            itemDto.setTotAmt(offlineDtlDO.getTotAmt());
                            subList.add(itemDto);
                        }
                    }
                    mLppQryBookListResBookListDTO.setMLppQryBookListResBookListSubListDTOList(subList);
                }
                // 只有使用优惠，并且优惠状态非初始才去数据库查询
                if (BookDOConst.DCT_FLG_Y.equals(transBookDOList.get(k).getDctFlg())
                        && !BookDOConst.DCT_STAT_INIT.equals(transBookDOList.get(k).getDctSeq())) {
                    List<MLppQryBookListResBookListDctListDTO> mLppQryBookListResBookListDctListDTOList = new ArrayList<MLppQryBookListResBookListDctListDTO>();
                    DctBookDO whereDctBookDO = new DctBookDO();
                    whereDctBookDO.setPlatDate(transBookDOList.get(k).getPlatDate());
                    whereDctBookDO.setPlatSeq(transBookDOList.get(k).getPlatSeq());
                    //退费展示优惠权益
                    if(transBookDOList.get(k).getTranTp().equals(BookDOConst.TRAN_TP_RTN_PAY)){
                        whereDctBookDO.setPlatDate(transBookDOList.get(k).getRevsDate());
                        whereDctBookDO.setPlatSeq(transBookDOList.get(k).getRevsSeq());
                    }
                    List<DctBookDO> dctBookDOList = DctBookDao.getInstance().listDctBookDO(whereDctBookDO);
                    if (dctBookDOList != null) {
                        for (int j = 0; j < dctBookDOList.size(); j++) {
                            MLppQryBookListResBookListDctListDTO mLppQryBookListResBookListDctListDTO = new MLppQryBookListResBookListDctListDTO();
                            mLppQryBookListResBookListDctListDTO.setDctId(dctBookDOList.get(j).getDctId());
                            mLppQryBookListResBookListDctListDTO.setDctName(dctBookDOList.get(j).getDctName());
                            mLppQryBookListResBookListDctListDTO.setDctTp(dctBookDOList.get(j).getDctTp());
                            mLppQryBookListResBookListDctListDTO.setDctSubTp(dctBookDOList.get(j).getDctSubTp());
                            mLppQryBookListResBookListDctListDTO.setDctQta(dctBookDOList.get(j).getDctQta());
                            mLppQryBookListResBookListDctListDTO.setDctAmt(dctBookDOList.get(j).getDctAmt());
                            mLppQryBookListResBookListDctListDTOList.add(mLppQryBookListResBookListDctListDTO);
                        }
                    }
                    mLppQryBookListResBookListDTO
                            .setMLppQryBookListResBookListDctListDTOList(mLppQryBookListResBookListDctListDTOList);
                }
                mLppQryBookListResBookListDTOList.add(mLppQryBookListResBookListDTO);
            }
        }
        resDTO.setMLppQryBookListResBookListDTOList(mLppQryBookListResBookListDTOList);

        // 1代表商户发起的查询，需要汇总当日成功缴费记录金额和笔数作为未清算总金额和总笔数
        if ("1".equals(reqDTO.getQryTp())) {
            List<Object> mapList = BookDao.getInstance().sumWaitData(PubUtil.getPlatDate(), LocalHeadUtil.getBusiNo());
            Map<String, Object> map = (Map<String, Object>) mapList.get(1);
            resDTO.setWaitTotNum(Long.parseLong(map.get("WAIT_CLR_NUM") + ""));
            if (null == map.get("WAIT_CLR_AMT")) {
                resDTO.setWaitTotAmt(Double.parseDouble("0"));
            } else {
                resDTO.setWaitTotAmt(Double.parseDouble(map.get("WAIT_CLR_AMT") + ""));
            }

        }
//        TrcLog.info(logFile, "获取到待清算笔数和金额：[" + resDTO.getWaitTotNum() + "," + resDTO.getWaitTotAmt() + "]");
//        TrcLog.info(logFile, "all:" + resDTO.toString());
//        TrcLog.info(logFile, "all:" + resDTO.getMLppQryBookListResBookListDTOList().size());

        return resDTO;
    }

    /**
     * 校验开始日期和结束
     *
     * @param strDate
     * @param endDate
     */
    private void checkDateDuring(String strDate, String endDate) {
        // 开始时间和结束时间的校验 间隔不超过一个月 开始时间不能大于结束时间
        if (!StringTool.isNullOrEmpty(strDate) && !StringTool.isNullOrEmpty(endDate)) {
            LocalDate start = null;
            LocalDate end = null;
            try {
                start = LocalDate.parse(strDate, DateTimeFormatter.ofPattern("yyyyMMdd"));
                end = LocalDate.parse(endDate, DateTimeFormatter.ofPattern("yyyyMMdd"));
            } catch (Exception e) {
                throw new BaseException(CommUtil.ERROR_CHECK, "日期格式不正确");
            }
            if (end.compareTo(start) < 0) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "开始时间不能大于结束时间");
            }
        }
    }

    /**
     * 将批量扣款明细数据转换为交流流水数据
     *
     * @param transBookDOList
     * @param batDtlDOList
     * @return
     */
    private List<BookDO> rebuildList(List<BookDO> transBookDOList, List<BatDtlDO> batDtlDOList) {
        if (null != batDtlDOList) {
            for (BatDtlDO batDtlDO : batDtlDOList) {
                BookDO bookDO = new BookDO();
                if ("10".equals(batDtlDO.getStat())) {
                    bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
                }
                if ("20".equals(batDtlDO.getStat()) || "21".equals(batDtlDO.getStat())) {
                    bookDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
                }
                bookDO.setPlatDate(batDtlDO.getPlatDate());
                bookDO.setPlatSeq(batDtlDO.getBatNo());
                bookDO.setOthSeq(batDtlDO.getOthSeq());
                bookDO.setPayAcct(batDtlDO.getPayAcct());
                bookDO.setPayAcctName(batDtlDO.getPayAcctName());
                bookDO.setPayeeAcct(batDtlDO.getPayeeAcct());
                bookDO.setPayeeAcctName(batDtlDO.getPayeeAcctName());
                bookDO.setPayNo(batDtlDO.getProtNo());
                bookDO.setTotAmt(batDtlDO.getTranAmt());
                bookDO.setReqTime(batDtlDO.getLastUptTime());
                bookDO.setPrctlAmt(batDtlDO.getTranAmt());
                bookDO.setCustName(batDtlDO.getCustName());
                bookDO.setAddr(batDtlDO.getAddr());
                bookDO.setCustNo(batDtlDO.getCustNo());
                bookDO.setSumCode(batDtlDO.getSumCode());
                bookDO.setSumDesc(batDtlDO.getSumDesc());
                bookDO.setHostDate(batDtlDO.getHostDate());
                bookDO.setHostSeq(batDtlDO.getHostSeq());
                bookDO.setRetCode(batDtlDO.getRetCode());
                bookDO.setRetMsg(batDtlDO.getRetMsg());
                bookDO.setMsgClob(batDtlDO.getMsgClob());
                bookDO.setLastUptTime(batDtlDO.getLastUptTime());
                bookDO.setShortRmrk(batDtlDO.getShortRmrk());
                //A-生活缴费平台批量扣款
                bookDO.setPayTp("A");
                bookDO.setMidRmrk(batDtlDO.getMidRmrk());
                bookDO.setLongRmrk(batDtlDO.getLongRmrk());
                bookDO.setDac(batDtlDO.getDac());
                //批量扣款客户名称为缴费客户名称
                bookDO.setName(batDtlDO.getCustName());
                //优惠标志  批量流水没有优惠信息
                bookDO.setDctFlg(BookDOConst.DCT_FLG_N);
//                bookDO.setBrch(batDtlDO.getPayOpenBank());
                bookDO.setBusiNo(batDtlDO.getBusiNo());
                bookDO.setBusiName(batDtlDO.getBusiName());
                bookDO.setRetMsg(batDtlDO.getRetMsg());
                bookDO.setChnlNo(LppsUtils.LPPS_CHNL);
                bookDO.setReqDate(batDtlDO.getPlatDate());
                bookDO.setReqSeq(batDtlDO.getBatNo());
                bookDO.setBrch(ResPool.configMap.get("LPPS_BRCH"));
                transBookDOList.add(bookDO);
            }
        }
        return transBookDOList;
    }

    private Map<String, Object> countTotData(BookDO whereTransBookDO, String strDate, String endDate, String autoFlg) {
        Map<String, Object> tmpMap = new HashMap<>();
        if ("0".equals(autoFlg)) {
            tmpMap = BookDao.getInstance().countTransBookDO(whereTransBookDO, strDate, endDate);
        } else if ("1".equals(autoFlg)) {
            //批量数据
            tmpMap = BookDao.getInstance().countBatTransBookDO(whereTransBookDO, strDate, endDate);
        } else if ("2".equals(autoFlg)) {
            //汇总数据
            Map<String, Object> tranMap = BookDao.getInstance().countTransBookDO(whereTransBookDO, strDate, endDate);
            Map<String, Object> batMap = BookDao.getInstance().countBatTransBookDO(whereTransBookDO, strDate, endDate);
            //数据汇总累加
            double totAmt = CommUtil.add(tranMap.get("TOT_AMT") == null ? 0.00 : Double.parseDouble(tranMap.get("TOT_AMT") + ""),
                    batMap.get("TOT_AMT") == null ? 0.00 : Double.parseDouble(batMap.get("TOT_AMT") + ""));
            double dctAmt = CommUtil.add(tranMap.get("REVS_TOT_AMT") == null ? 0.00 : Double.parseDouble(tranMap.get("REVS_TOT_AMT") + ""),
                    batMap.get("REVS_TOT_AMT") == null ? 0.00 : Double.parseDouble(batMap.get("REVS_TOT_AMT") + ""));
            double succTotAmt = CommUtil.add(tranMap.get("SUCC_TOT_AMT") == null ? 0.00 : Double.parseDouble(tranMap.get("SUCC_TOT_AMT") + ""),
                    batMap.get("SUCC_TOT_AMT") == null ? 0.00 : Double.parseDouble(batMap.get("SUCC_TOT_AMT") + ""));
            double failTotAmt = CommUtil.add(tranMap.get("FAIL_TOT_AMT") == null ? 0.00 : Double.parseDouble(tranMap.get("FAIL_TOT_AMT") + ""),
                    batMap.get("FAIL_TOT_AMT") == null ? 0.00 : Double.parseDouble(batMap.get("FAIL_TOT_AMT") + ""));
            double revsTotAmt = CommUtil.add(tranMap.get("REVS_TOT_AMT") == null ? 0.00 : Double.parseDouble(tranMap.get("REVS_TOT_AMT") + ""),
                    batMap.get("REVS_TOT_AMT") == null ? 0.00 : Double.parseDouble(batMap.get("REVS_TOT_AMT") + ""));

            long totNum = tranMap.get("TOT_NUM") == null ? 0 : Long.parseLong(tranMap.get("TOT_NUM") + "") +
                    (batMap.get("TOT_NUM") == null ? 0 : Long.parseLong(batMap.get("TOT_NUM") + ""));
            long succTotNum = tranMap.get("SUCC_TOT_NUM") == null ? 0 : Long.parseLong(tranMap.get("SUCC_TOT_NUM") + "") +
                    (batMap.get("SUCC_TOT_NUM") == null ? 0 : Long.parseLong(batMap.get("SUCC_TOT_NUM") + ""));
            long failTotNum = tranMap.get("FAIL_TOT_NUM") == null ? 0 : Long.parseLong(tranMap.get("FAIL_TOT_NUM") + "") +
                    (batMap.get("FAIL_TOT_NUM") == null ? 0 : Long.parseLong(batMap.get("FAIL_TOT_NUM") + ""));
            long revsTotNum = tranMap.get("REVS_TOT_NUM") == null ? 0 : Long.parseLong(tranMap.get("REVS_TOT_NUM") + "") +
                    (batMap.get("REVS_TOT_NUM") == null ? 0 : Long.parseLong(batMap.get("REVS_TOT_NUM") + ""));

            tmpMap.put("TOT_NUM", totNum);
            tmpMap.put("TOT_AMT", totAmt);
            tmpMap.put("DCT_AMT", dctAmt);
            tmpMap.put("SUCC_TOT_AMT", succTotAmt);
            tmpMap.put("FAIL_TOT_AMT", failTotAmt);
            tmpMap.put("REVS_TOT_AMT", revsTotAmt);
            tmpMap.put("SUCC_TOT_NUM", succTotNum);
            tmpMap.put("FAIL_TOT_NUM", failTotNum);
            tmpMap.put("REVS_TOT_NUM", revsTotNum);


        }
        return tmpMap;
    }


    /**
     * 银行账号脱敏
     *
     * @return
     */
    public String payAcctHide(String acct) {
        if (!StringTool.isNullOrEmpty(AppHeadUtil.getSceneNo()) && AppHeadUtil.getSceneNo().equals(BookDOConst.CHK_FLG_Y)) {
            if (!StringTool.isNullOrEmpty(acct)) {
                int len = acct.length();
                if (len <= 10) {
                    return acct;
                }
                return acct.substring(0, 6) + "****" + acct.substring(len - 4);
            }
        }
        return acct;
    }

    /**
     * 姓名脱敏
     *
     * @return
     */
    public String payAccNametHide(String name) {
        if (!StringTool.isNullOrEmpty(AppHeadUtil.getSceneNo()) && AppHeadUtil.getSceneNo().equals(BookDOConst.CHK_FLG_Y)) {
            if (!StringTool.isNullOrEmpty(name)) {
                name = "*" + name.substring(1);
            }
        }
        return name;
    }
}
