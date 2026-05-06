package com.adtec.starring_abf.busi.mlpp.web.icp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联缴费取消
 * 
 * @author SunLu
 *
 */
public class Lppcnl01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "MLppPayComnRevs";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("ORIG_REQ_SEQ", req.getValue("orig_req_seq"));
		reqDst.setValue("ORIG_REQ_DATE", req.getValue("orig_req_date"));
		reqDst.setValue("ORIG_CHNL_NO", req.getValue("orig_chnl_no"));
		reqDst.setValue("PAY_NO", req.getValue("pay_no"));
		reqDst.setValue("ACCT", req.getValue("acct"));
		String totAmt = (String) req.getValue("tot_amt");
		if (!StringTool.isNullOrEmpty(totAmt)) {
			reqDst.setValue("TOT_AMT", Double.parseDouble(totAmt));
		}
		reqDst.setValue("REVS_DESC", "");
		reqDst.setValue("MSG_CLOB", "");

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

		res.setValue("host_date", resDst.getValue("HOST_DATE"));
		res.setValue("host_time", resDst.getValue("HOST_TIME"));
		res.setValue("host_seq", resDst.getValue("HOST_SEQ"));
		res.setValue("acct", resDst.getValue("ACCT"));
		res.setValue("acct_name", resDst.getValue("ACCT_NAME"));
		res.setValue("mert_tp", resDst.getValue("BUSI_TP"));
		res.setValue("mert_no", resDst.getValue("BUSI_NO"));
		res.setValue("mert_name", resDst.getValue("BUSI_NAME"));
		res.setValue("pay_no", resDst.getValue("PAY_NO"));
		res.setValue("cust_name", resDst.getValue("CUST_NAME"));
		res.setValue("cust_addr", resDst.getValue("ADDR"));
		res.setValue("tot_amt", resDst.getValue("TOT_AMT"));
		res.setValue("orig_req_date", resDst.getValue("ORIG_REQ_DATE"));
		res.setValue("orig_req_seq", resDst.getValue("ORIG_REQ_SEQ"));
		res.setValue("prctl_amt", resDst.getValue("PRCTL_AMT"));


	}
}
