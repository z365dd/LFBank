package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflinePayDtlQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 非联网缴费信息查询
 *
 * @author sunlu8719
 */
public class MLppOfflinePayDtlQryService {
    // 单例模式
    private static MLppOfflinePayDtlQryService inst = null;

    private MLppOfflinePayDtlQryService() {
    }

    public static synchronized MLppOfflinePayDtlQryService getInstance() {
        if (inst == null) {
            inst = new MLppOfflinePayDtlQryService();
        }
        return inst;
    }

    public MLppOfflinePayDtlQryResDTO offlinePayDtlQryList(MLppOfflinePayDtlQryReqDTO reqDTO) {
        MLppOfflinePayDtlQryResDTO resDTO = new MLppOfflinePayDtlQryResDTO();
        OfflineDtlDao instance = OfflineDtlDao.getInstance();
        String logFile = PubUtil.getLogFile();
        try {
            TrcLog.info(logFile, reqDTO.toString());
            OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
            whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
            whereOfflineDtlDO.setProjName(reqDTO.getProjName());
            whereOfflineDtlDO.setStat(reqDTO.getStat());
            whereOfflineDtlDO.setName(reqDTO.getName());
            whereOfflineDtlDO.setPayNo(reqDTO.getPayNo());
            whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
            whereOfflineDtlDO.setPhoneNo(reqDTO.getPhoneNo());
            whereOfflineDtlDO.setStuClass(reqDTO.getStuClass());
            whereOfflineDtlDO.setCollege(reqDTO.getCollege());
            whereOfflineDtlDO.setSchool(reqDTO.getSchool());
            whereOfflineDtlDO.setMajor(reqDTO.getMajor());
            whereOfflineDtlDO.setGrade(reqDTO.getGrade());
            whereOfflineDtlDO.setEnrollYear(reqDTO.getEnrollYear());
            whereOfflineDtlDO.setCertNo(reqDTO.getCertNo());
            whereOfflineDtlDO.setCertTp(reqDTO.getCertTp());
            whereOfflineDtlDO.setCarNo(reqDTO.getCarNo());
            whereOfflineDtlDO.setStuId(reqDTO.getStuId());
            whereOfflineDtlDO.setAddr(reqDTO.getAddr());
            whereOfflineDtlDO.setTotAmt(reqDTO.getTotAmt());
            whereOfflineDtlDO.setSubSer(reqDTO.getSubSer());
            whereOfflineDtlDO.setProjTp(reqDTO.getProjTp());
            whereOfflineDtlDO.setDctAmt(reqDTO.getDctAmt());

            String dateStr = "";
            if (!StringTool.isNullOrEmpty(reqDTO.getStrDate())) {
                dateStr = reqDTO.getStrDate();
            }

            if (!StringTool.isNullOrEmpty(reqDTO.getEndDate())) {
                dateStr =dateStr +  "|" + reqDTO.getEndDate();
            }else{
                //如果结束日期为空 split分隔时会出现越界问题
                if(!StringTool.isNullOrEmpty(reqDTO.getStrDate())){
                    dateStr += "| ";
                }
            }
            TrcLog.info(logFile, "开始日期与结束日期" + dateStr);
            // 查询条件缴费开始日期和结束日期存在retmsg字段中。
            whereOfflineDtlDO.setRetMsg(dateStr);
            // 获取总条数
            Map<String, Object> countOfflineDtl = instance.getTotDtl(whereOfflineDtlDO);
            Object object = countOfflineDtl.get("TOT_NUM");
            long totNum = 0;
            if (object != null) {
                totNum = Long.parseLong("" + object);
            }
            resDTO.setTotNum(totNum);
            object = countOfflineDtl.get("TOT_AMT");
            double totAmt = 0.00;
            if (object != null) {
                totAmt = Double.parseDouble("" + object);
            }
            resDTO.setTotAmt(totAmt);

            object = countOfflineDtl.get("TOT_PRCTL_AMT");
            if (object != null) {
                double succPrctlAmt = Double.parseDouble("" + object);
                resDTO.setTotPrctlAmt(succPrctlAmt);
            }

            object = countOfflineDtl.get("SUCC_TOT_NUM");
            if (object != null) {
                long succTotNum = Long.parseLong("" + object);
                resDTO.setSuccTotNum(succTotNum);
            }

            object = countOfflineDtl.get("SUCC_TOT_AMT");
            if (object != null) {
                double succTotAmt = Double.parseDouble("" + object);
                resDTO.setSuccTotAmt(succTotAmt);
            }

            object = countOfflineDtl.get("SUCC_PRCTL_AMT");
            if (object != null) {
                double succPrctlAmt = Double.parseDouble("" + object);
                resDTO.setSuccPrctlAmt(succPrctlAmt);
            }

            object = countOfflineDtl.get("FAIL_TOT_NUM");
            if (object != null) {
                long failTotNum = Long.parseLong("" + object);
                resDTO.setFailTotNum(failTotNum);
            }

            object = countOfflineDtl.get("FAIL_TOT_AMT");
            if (object != null) {
                double failTotAmt = Double.parseDouble("" + object);
                resDTO.setFailTotAmt(failTotAmt);
            }

            object = countOfflineDtl.get("FAIL_PRCTL_AMT");
            if (object != null) {
                double failPrctlAmt = Double.parseDouble("" + object);
                resDTO.setFailPrctlAmt(failPrctlAmt);
            }

            // 默认本次记录数0.如果有列表再重新修改。
            resDTO.setRecNum(0);
            List<MLppOfflinePayDtlQryResListDTO> resLists = new ArrayList<MLppOfflinePayDtlQryResListDTO>();
            if (totNum > 0) {
                // 根据分页查询对应的明细条数
                long page = (long) AppHeadUtil.getStrRecSer();
                long size = (long) AppHeadUtil.getReqRecNum();
                TrcLog.info(logFile, "page=" + page + ",size=" + size);
                if (page <= 0) {
                    AppHeadUtil.setStrRecSer(1);
                }
                if (size == 0) {
                    AppHeadUtil.setReqRecNum(10);
                }
                List<OfflineDtlDO> listOfflineDtlDOPage = instance.listOfflineDtlDOPage(whereOfflineDtlDO);
                resDTO.setRecNum(listOfflineDtlDOPage.size());
                for (OfflineDtlDO list : listOfflineDtlDOPage) {
                    MLppOfflinePayDtlQryResListDTO resList = new MLppOfflinePayDtlQryResListDTO();
                    resList.setBusiNo(list.getBusiNo());
                    resList.setBusiName(list.getBusiName());
                    resList.setSubSer(list.getSubSer());
                    resList.setChnlNo(list.getChnlNo());
                    resList.setStat(list.getStat());
                    resList.setPayNo(list.getPayNo());
                    resList.setPayTp(list.getPayTp());
                    resList.setCrtDate(list.getCrtDate());
                    resList.setName(list.getName());
                    resList.setAddr(list.getAddr());
                    resList.setCommunity(list.getCommunity());
                    resList.setBuidNo(list.getBuidNo());
                    resList.setOweMonth(list.getOweMonth());
                    resList.setUnitNo(list.getUnitNo());
                    resList.setRoomNo(list.getRoomNo());
                    resList.setProjName(list.getProjName());
                    resList.setTotArea(list.getTotArea());
                    resList.setUnitPrice(list.getUnitPrice());
                    resList.setUseNum(list.getUseNum());
                    resList.setCertTp(list.getCertTp());
                    resList.setCertNo(list.getCertNo());
                    resList.setStuId(list.getStuId());
                    resList.setStuClass(list.getStuClass());
                    resList.setCollege(list.getCollege());
                    resList.setSchool(list.getSchool());
                    resList.setMajor(list.getMajor());
                    resList.setPhoneNo(list.getPhoneNo());
                    resList.setTotAmt(list.getTotAmt());
                    resList.setDctAmt(list.getDctAmt());
                    resList.setDctQta(list.getDctQta());
                    resList.setPrctlAmt(list.getPrctlAmt());
                    resList.setFeeAmt(list.getFeeAmt());
                    resList.setLateFeeAmt(list.getLateFeeAmt());
                    resList.setRfndAmt(list.getRfndAmt());
                    resList.setClrDate(list.getClrDate());
                    resList.setClrFlg(list.getClrFlg());
                    resList.setRetCode(list.getRetCode());
                    resList.setRetMsg(list.getRetMsg());
                    resList.setRfndDate(list.getRfndDate());
                    resList.setCarNo(list.getCarNo());
                    resList.setGrade(list.getGrade());
                    resList.setRfndPlatSeq(list.getRfndPlatSeq());
                    resList.setEnrollYear(list.getEnrollYear());
                    resList.setPlatDate(list.getPlatDate());
                    resList.setPlatSeq(list.getPlatSeq());
                    resList.setStrDate(list.getStrDate());
                    resList.setEndDate(list.getEndDate());
                    resList.setProjTp(list.getProjTp());
                    resList.setOperStat(list.getOperStat());
                    resLists.add(resList);
                }
            }
            resDTO.setMLppOfflinePayDtlQryResListDTOList(resLists);

        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }
        return resDTO;
    }
}
