package com.adtec.starring_abf.busi.mlpp.pub.qry.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppAcctConfmReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppAcctConfmResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppAcctConfmService {
    // 单例模式
    private static MLppAcctConfmService inst = null;

    private  static final String ACCT_EXIST = "Y";
    private  static final String ACCT_NOT_EXIST = "N";


    private MLppAcctConfmService() {
    }

    public static synchronized MLppAcctConfmService getInstance() {
        if (inst == null) {
            inst = new MLppAcctConfmService();
        }
        return inst;
    }

    /**
     * 验证清算账户是否合法
     * @param reqDTO
     * @return
     */
    public MLppAcctConfmResDTO qryAcctInfo(MLppAcctConfmReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        String acct = reqDTO.getAcct();
        // 调用1671获取验证账户信息
        FActQryAcctInfoReqDTO acctInfoReqDTO = new FActQryAcctInfoReqDTO();
        acctInfoReqDTO.setAcct(acct);
        AppHeadUtil.setTlrNo("");
        AppHeadUtil.setBrch("");
        MLppAcctConfmResDTO resDTO = new MLppAcctConfmResDTO();
        try{
            HostService.getInstance().callFActQryAcctInfo(acctInfoReqDTO);
        }catch (Exception e){
            resDTO.setFlg(ACCT_NOT_EXIST);
            return resDTO;
        }
        resDTO.setFlg(ACCT_EXIST);
        return resDTO;
    }
}
