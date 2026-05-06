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
 * 公交卡交易明细查询
 */
public class Lfgj0010 extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        try {
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());

            String inElemName = svcLogic.getInElemName();

            CompSDO req = ElemUtil.getRootSDO(inElemName);
            // 模型服务码
            String svcName = "MLppBusCardListQry";
            String dtaName = "AIPS_OUTPUT";

            // 模型的输入输出数据对象
            String reqDstElem = svcName.toUpperCase() + "_REQ";
            String resDstElem = svcName.toUpperCase() + "_RES";

            // 模型的数据对象
            CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

            reqDst.setValue("ACCT", req.getValue("acct"));
            reqDst.setValue("APP_ID", req.getValue("app_id"));
            reqDst.setValue("TRAN_TP", req.getValue("tran_tp"));
            reqDst.setValue("STAT", req.getValue("stat"));
            reqDst.setValue("CONFM_STAT", req.getValue("confm_stat"));
            reqDst.setValue("OTH_SYS", req.getValue("oth_sys"));
            reqDst.setValue("STR_DATE", req.getValue("str_date"));
            reqDst.setValue("END_DATE", req.getValue("end_date"));
            String pag_num = (String) req.getValue("pag_num");
            if (StringTool.isNullOrEmpty(pag_num)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "查询页码不能为空");
            }
            reqDst.setValue("PAG_NUM", Long.parseLong(pag_num));
            String req_rec_num = (String) req.getValue("req_rec_num");
            if (StringTool.isNullOrEmpty(req_rec_num)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "每页数据条数不能为空");
            }
            reqDst.setValue("REQ_REC_NUM", Long.parseLong(req_rec_num));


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
                list.setValue("acct", bookList.getValue("ACCT"));
                list.setValue("plat_date", bookList.getValue("PLAT_DATE"));
                list.setValue("req_time", bookList.getValue("REQ_TIME"));
                list.setValue("app_id", bookList.getValue("APP_ID"));
                list.setValue("tran_tp", bookList.getValue("TRAN_TP"));
                list.setValue("req_date", bookList.getValue("REQ_DATE"));
                list.setValue("req_seq", bookList.getValue("REQ_SEQ"));
                list.setValue("stat", bookList.getValue("STAT"));
                list.setValue("confm_stat", bookList.getValue("CONFM_STAT"));
                list.setValue("tran_amt", bookList.getValue("TRAN_AMT"));
                list.setValue("acct_name", bookList.getValue("ACCT_NAME"));
                list.setValue("cert_no", bookList.getValue("CERT_NO"));
                list.setValue("cert_tp", bookList.getValue("CERT_TP"));
                list.setValue("chnl_no", bookList.getValue("CHNL_NO"));
                list.setValue("host_date", bookList.getValue("HOST_DATE"));
                list.setValue("host_seq", bookList.getValue("HOST_SEQ"));
            }
        } catch (Exception e) {
            if (e.getMessage().contains("超过了最大长度")) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
            }
            throw e;
        }
    }
}
