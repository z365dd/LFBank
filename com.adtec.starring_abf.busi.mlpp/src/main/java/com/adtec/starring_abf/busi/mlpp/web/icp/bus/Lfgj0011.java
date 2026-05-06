package com.adtec.starring_abf.busi.mlpp.web.icp.bus;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 公交卡交易状态查询
 */

public class Lfgj0011 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardStatQry";
            String dtaName = "AIPS_OUTPUT";

            // 模型的输入输出数据对象
            String reqDstElem = svcName.toUpperCase() + "_REQ";
            String resDstElem = svcName.toUpperCase() + "_RES";

            // 模型的数据对象
            CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);
            if (StringTool.isNullOrEmpty((String) req.getValue("orig_req_date"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空");
            }
            reqDst.setValue("ORIG_REQ_DATE", req.getValue("orig_req_date"));
            if (StringTool.isNullOrEmpty((String) req.getValue("orig_req_seq"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水不能为空");
            }
            reqDst.setValue("ORIG_REQ_SEQ", req.getValue("orig_req_seq"));

            // 调用模型
            LppsUtils.dtaCall(dtaName, svcName);
            // 返回报文赋值
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resDst = ElemUtil.getRootSDO(resDstElem);
            res.setValue("acct", resDst.getValue("ACCT"));
            res.setValue("app_id", resDst.getValue("APP_ID"));
            res.setValue("tran_tp", resDst.getValue("TRAN_TP"));
            res.setValue("stat", resDst.getValue("STAT"));
            res.setValue("confm_stat", resDst.getValue("CONFM_STAT"));
            res.setValue("tran_amt", resDst.getValue("TRAN_AMT"));
            res.setValue("acct_name", resDst.getValue("ACCT_NAME"));
            res.setValue("cert_no", resDst.getValue("CERT_NO"));
            res.setValue("cert_tp", resDst.getValue("CERT_TP"));
            res.setValue("chnl_no", resDst.getValue("CHNL_NO"));
            res.setValue("host_date", resDst.getValue("HOST_DATE"));
            res.setValue("host_seq", resDst.getValue("HOST_SEQ"));
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
