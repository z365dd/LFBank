package com.adtec.starring_abf.busi.mlpp.web.icp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联补打交易
 * 
 * @author SunLu
 *
 */
public class Lppprt01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "MLppPrtDtl";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("ORIG_REQ_SEQ", req.getValue("orig_req_seq"));
		reqDst.setValue("ORIG_REQ_DATE", req.getValue("orig_req_date"));
		reqDst.setValue("PAY_NO", req.getValue("pay_no"));
		reqDst.setValue("ACCT", req.getValue("acct"));
		reqDst.setValue("ACCT_NAME", req.getValue("acct_name"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);
		res.setValue("pay_no", resDst.getValue("PAY_NO"));
		res.setValue("cust_name", resDst.getValue("CUST_NAME"));
		res.setValue("cust_addr", resDst.getValue("CUST_ADDR"));
		res.setValue("msg_clob", resDst.getValue("MSG_CLOB"));
	}
}
