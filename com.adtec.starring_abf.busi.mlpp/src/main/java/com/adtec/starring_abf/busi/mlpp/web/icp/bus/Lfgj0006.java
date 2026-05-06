package com.adtec.starring_abf.busi.mlpp.web.icp.bus;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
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
 * 退卡登记
 */
public class Lfgj0006 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            String logFile = PubUtil.getLogFile();
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardRtnCardReg";
            String dtaName = "AIPS_OUTPUT";

            // 模型的输入输出数据对象
            String reqDstElem = svcName.toUpperCase() + "_REQ";
            String resDstElem = svcName.toUpperCase() + "_RES";

            // 模型的数据对象
            CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

            reqDst.setValue("RFND_TP", req.getValue("rfnd_tp"));
            reqDst.setValue("APP_ID", req.getValue("app_id"));
            reqDst.setValue("ACCT", req.getValue("acct"));
            reqDst.setValue("ACCT_NAME", req.getValue("acct_name"));
            reqDst.setValue("CERT_NO", req.getValue("cert_no"));
            reqDst.setValue("CERT_TP", req.getValue("cert_tp"));
            reqDst.setValue("OTH_SYS", req.getValue("oth_sys"));
            // 调用模型
            LppsUtils.dtaCall(dtaName, svcName);
            // 返回报文赋值
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resDst = ElemUtil.getRootSDO(resDstElem);
            TrcLog.info(logFile, "APP_ID" + resDst.getValue("APP_ID"));
            TrcLog.info(logFile, "ACCT" + resDst.getValue("ACCT"));
            TrcLog.info(logFile, "OTH_SEQ" + resDst.getValue("OTH_SEQ"));
            res.setValue("app_id", resDst.getValue("APP_ID"));
            res.setValue("acct", resDst.getValue("ACCT"));
            res.setValue("oth_seq", resDst.getValue("OTH_SEQ"));
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
