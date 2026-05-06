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
 * 圈存确认
 */
public class Lfgj0005 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardRechargeConfm";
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
            if (StringTool.isNullOrEmpty((String) req.getValue("tac"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "指令执行的结果不能为空");
            }
            reqDst.setValue("TAC", req.getValue("tac"));
            if (StringTool.isNullOrEmpty((String) req.getValue("orig_req_date"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求日期不能为空");
            }
            reqDst.setValue("ORIG_REQ_DATE", req.getValue("orig_req_date"));
            if (StringTool.isNullOrEmpty((String) req.getValue("orig_req_seq"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "原请求流水不能为空");
            }
            reqDst.setValue("ORIG_REQ_SEQ", req.getValue("orig_req_seq"));
            if (StringTool.isNullOrEmpty((String) req.getValue("oth_sys"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
            }
            reqDst.setValue("OTH_SYS", req.getValue("oth_sys"));
            if (StringTool.isNullOrEmpty((String) req.getValue("succ_flg"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "成功标识不能为空");
            }
            reqDst.setValue("SUCC_FLG", req.getValue("succ_flg"));
            // 调用模型
            LppsUtils.dtaCall(dtaName, svcName);
            // 返回报文赋值
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

//        res.setValue("succ_flg", resDst.getValue("SUCC_FLG"));
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
