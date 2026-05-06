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
 * 下发圈存指令
 */
public class Lfgj0004 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardRecharge";
            String dtaName = "AIPS_OUTPUT";

            // 模型的输入输出数据对象
            String reqDstElem = svcName.toUpperCase() + "_REQ";
            String resDstElem = svcName.toUpperCase() + "_RES";

            // 模型的数据对象
            CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

            if (StringTool.isNullOrEmpty((String) req.getValue("app_id"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "应用标识号不能为空");
            }
            reqDst.setValue("APP_ID", req.getValue("app_id"));
            double tran_amt = (double) req.getValue("tran_amt");
            if (LppsUtils.compareZeroAmt(tran_amt) <= 0) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "交易金额不合法");
            }
            reqDst.setValue("TRAN_AMT", req.getValue("tran_amt"));
            if (StringTool.isNullOrEmpty((String) req.getValue("data1"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "8050的完整指令不能为空");
            }
            reqDst.setValue("DATA1", req.getValue("data1"));
            if (StringTool.isNullOrEmpty((String) req.getValue("data2"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "8050指令执行的结果不能为空");
            }
            reqDst.setValue("DATA2", req.getValue("data2"));
            if (StringTool.isNullOrEmpty((String) req.getValue("acct"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
            }
            reqDst.setValue("ACCT", req.getValue("acct"));
//        if(StringTool.isNullOrEmpty((String) req.getValue("pwd"))) {
//            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "密码不能为空");
//        }
            reqDst.setValue("PWD", req.getValue("pwd"));
            if (StringTool.isNullOrEmpty((String) req.getValue("oth_sys"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
            }
            reqDst.setValue("OTH_SYS", req.getValue("oth_sys"));

            // 调用模型
            LppsUtils.dtaCall(dtaName, svcName);
            // 返回报文赋值
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

            res.setValue("apdu", resDst.getValue("APDU"));
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
