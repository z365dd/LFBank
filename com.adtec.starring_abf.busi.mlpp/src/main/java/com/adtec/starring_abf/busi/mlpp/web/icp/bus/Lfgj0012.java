package com.adtec.starring_abf.busi.mlpp.web.icp.bus;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class Lfgj0012 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardRtnClear";
            String dtaName = "AIPS_OUTPUT";

            // 模型的输入输出数据对象
            String reqDstElem = svcName.toUpperCase() + "_REQ";
            String resDstElem = svcName.toUpperCase() + "_RES";

            // 模型的数据对象
            CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

            reqDst.setValue("DATA1", req.getValue("data1"));
            // 调用模型
            LppsUtils.dtaCall(dtaName, svcName);
            // 返回报文赋值
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

            res.setValue("data1", resDst.getValue("DATA1"));
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
