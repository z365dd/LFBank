package com.adtec.starring_abf.busi.mlpp.web.icp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 代扣签约
 * 
 * @author SunLu
 *
 */
public class Lppsig01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "FSignFuncSign";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);
		CompSDO list = (CompSDO) reqDst.getValue("LIST", 0);
		list.setValue("SER", 1);
		// 签约协议号
		list.setValue("SIGN_PROT_NO", req.getValue("oth_cust_no") + "_" + req.getValue("acct"));

		list.setValue("OTH_CUST_NO", req.getValue("oth_cust_no"));
		list.setValue("OTH_CUST_NAME", req.getValue("oth_cust_name"));
		list.setValue("OTH_ENTR_NO", req.getValue("oth_entr_no"));
		list.setValue("SIGN_CTRCT_NO", req.getValue("sign_ctrct_no"));
		list.setValue("BUSI_TP", req.getValue("mert_tp"));

		CompSDO acctNode = (CompSDO) list.getValue("ACCT_NODE", 0);
		acctNode.setValue("ACCT", req.getValue("acct"));
		acctNode.setValue("CUST_NO", req.getValue("cust_no"));
		acctNode.setValue("ACCT_NAME", req.getValue("acct_name"));
		acctNode.setValue("CERT_TP", req.getValue("cert_tp"));
		acctNode.setValue("CERT_NO", req.getValue("cert_no"));
		acctNode.setValue("PHONE_NO", req.getValue("phone_no"));
		acctNode.setValue("COMM_ADDR", req.getValue("cust_addr"));
		acctNode.setValue("EMAIL_ADDR", req.getValue("email_addr"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);
		CompSDO resList = (CompSDO) resDst.getValue("LIST", 0);
		res.setValue("sign_ctrct_no", resList.getValue("SIGN_CTRCT_NO"));
	}
}
