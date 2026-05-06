package com.adtec.starring_abf.busi.mlpp.web.icp.bus;

import java.util.ArrayList;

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
 * 退卡登记查询
 */
public class Lfgj0007 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardRtnCardQry";
            String dtaName = "AIPS_OUTPUT";

            // 模型的输入输出数据对象
            String reqDstElem = svcName.toUpperCase() + "_REQ";
            String resDstElem = svcName.toUpperCase() + "_RES";

            // 模型的数据对象
            CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

            reqDst.setValue("APP_ID", req.getValue("app_id"));
            reqDst.setValue("ACCT", req.getValue("acct"));
            reqDst.setValue("CERT_NO", req.getValue("cert_no"));
            reqDst.setValue("OTH_SYS", req.getValue("oth_sys"));
            reqDst.setValue("STAT", req.getValue("stat"));
            if (StringTool.isNullOrEmpty((String) req.getValue("pag_num"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "查询页码不能为空");
            }
            reqDst.setValue("PAG_NUM", req.getValue("pag_num"));
            if (StringTool.isNullOrEmpty((String) req.getValue("req_rec_num"))) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求记录数量不能为空");
            }
            reqDst.setValue("REQ_REC_NUM", Long.parseLong((String) req.getValue("req_rec_num")));

            // 调用模型
            LppsUtils.dtaCall(dtaName, svcName);

            // 返回报文赋值
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

            res.setValue("tot_num", resDst.getValue("TOT_NUM"));
            res.setValue("rec_num", resDst.getValue("REC_NUM"));
            ArrayList<Object> bookLists = ElemUtil.getCompList(resDst, "LIST");
            int recNum = bookLists.size();
            res.setValue("rec_num", recNum);

            for (int i = 0; i < recNum; i++) {
                CompSDO bookList = (CompSDO) bookLists.get(i);
                CompSDO list = (CompSDO) res.getValue("list", i);
                list.setValue("app_id", bookList.getValue("APP_ID"));
                list.setValue("acct", bookList.getValue("ACCT"));
                list.setValue("acct_name", bookList.getValue("ACCT_NAME"));
                list.setValue("cert_no", bookList.getValue("CERT_NO"));
                list.setValue("cert_tp", bookList.getValue("CERT_TP"));
                list.setValue("rfnd_tp", bookList.getValue("RFND_TP"));
                list.setValue("reg_date", bookList.getValue("REG_DATE"));
                list.setValue("stat", bookList.getValue("STAT"));
                list.setValue("days", bookList.getValue("DAYS"));
                list.setValue("rfnd_amt", bookList.getValue("RFND_AMT"));
                list.setValue("brch", bookList.getValue("BRCH"));
                list.setValue("tlr_no", bookList.getValue("TLR_NO"));
                list.setValue("tran_time", bookList.getValue("TRAN_TIME"));
                list.setValue("oth_seq", bookList.getValue("OTH_SEQ"));
                list.setValue("req_seq", bookList.getValue("REQ_SEQ"));
                list.setValue("card_kd", bookList.getValue("CARD_KD"));
            }
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
