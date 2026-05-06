package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.List;
import java.util.Map;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardListQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 公交卡交易明细查询
 */
public class MLppBusCardListQryService {
    // 单例模式
    private static MLppBusCardListQryService inst = null;

    private MLppBusCardListQryService() {
    }

    public static synchronized MLppBusCardListQryService getInstance() {
        if (inst == null) {
            inst = new MLppBusCardListQryService();
        }
        return inst;
    }

    public MLppBusCardListQryResDTO cardListQry(MLppBusCardListQryReqDTO reqDTO) {
        MLppBusCardListQryResDTO resDTO = new MLppBusCardListQryResDTO();
        BusCardJrnlDao instance = BusCardJrnlDao.getInstance();

        try {
            BusCardJrnlDO whereJrnlDO = new BusCardJrnlDO();
            whereJrnlDO.setAppId(reqDTO.getAppId());
            whereJrnlDO.setPayAcct(reqDTO.getAcct());
            whereJrnlDO.setTranTp(reqDTO.getTranTp());
            whereJrnlDO.setTranStat(reqDTO.getStat());
            whereJrnlDO.setConfmStat(reqDTO.getConfmStat());
            whereJrnlDO.setBusiNo(LocalHeadUtil.getBusiNo());
            int pagNum = (int) reqDTO.getPagNum();
            int reqRecNum = (int) reqDTO.getReqRecNum();
            Map<String, Object> countTotal = instance.countTotal(whereJrnlDO, reqDTO.getStrDate(), reqDTO.getEndDate());
            Object object = countTotal.get("TOT_NUM");
            long totNum = 0L;
            if (object != null) {
                totNum = (Long) object;
            }
            resDTO.setTotNum(totNum);
            if (totNum > 0) {
                List<BusCardJrnlDO> listJrnlDOPage = instance.listJrnlDOPage(whereJrnlDO, reqDTO.getStrDate(),
                        reqDTO.getEndDate(), pagNum, reqRecNum);
                if (listJrnlDOPage.size() > 0) {
                    resDTO.setRecNum(listJrnlDOPage.size());
                    for (BusCardJrnlDO busCardJrnlDO : listJrnlDOPage) {
                        MLppBusCardListQryResListDTO resListDTO = new MLppBusCardListQryResListDTO();
                        if (BusCardJrnlDO.TRAN_TP_RTN.equals(busCardJrnlDO.getTranTp())) {
                            resListDTO.setAcct(payAcctHide(busCardJrnlDO.getPayeeAcct()));
                            resListDTO.setAcctName(busCardJrnlDO.getPayeeAcctName());
                        } else {
                            resListDTO.setAcct(payAcctHide(busCardJrnlDO.getPayAcct()));
                            resListDTO.setAcctName(busCardJrnlDO.getPayAcctName());
                        }
                        resListDTO.setAppId(busCardJrnlDO.getAppId());
                        resListDTO.setTranTp(busCardJrnlDO.getTranTp());
                        resListDTO.setCertNo(busCardJrnlDO.getCertNo());
                        resListDTO.setCertTp(busCardJrnlDO.getCertTp());
                        resListDTO.setReqDate(busCardJrnlDO.getReqDate());
                        resListDTO.setReqSeq(busCardJrnlDO.getReqSeq());
                        resListDTO.setConfmStat(busCardJrnlDO.getConfmStat());
                        resListDTO.setTranAmt(busCardJrnlDO.getTranAmt());
                        resListDTO.setChnlNo(busCardJrnlDO.getChnlNo());
                        resListDTO.setHostDate(busCardJrnlDO.getHostDate());
                        resListDTO.setHostSeq(busCardJrnlDO.getHostSeq());
                        resListDTO.setStat(busCardJrnlDO.getTranStat());
                        resListDTO.setReqTime(busCardJrnlDO.getReqTime());
                        resListDTO.setPlatDate(busCardJrnlDO.getPlatDate());
                        resListDTO.setPlatSeq(busCardJrnlDO.getPlatSeq());
                        resDTO.getMLppBusCardListQryResListDTOList().add(resListDTO);
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }

        return resDTO;
    }

    /**
     * 银行账号脱敏
     *
     * @return
     */
    public String payAcctHide(String acct) {
        if (!StringTool.isNullOrEmpty(AppHeadUtil.getSceneNo()) && AppHeadUtil.getSceneNo().equals(BusCardJrnlDO.FLG_SUCC)) {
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

}
