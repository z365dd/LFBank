package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.math.BigDecimal;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联客户缴费信息查询
 * 
 * @author SunLu
 *
 */
public class Lppqry02 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);

		// 模型服务码
		String svcName = "MLppCustPayQry";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";
		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("PAY_NO", req.getValue("pay_no"));
		reqDst.setValue("BUSI_NO", req.getValue("mert_no"));
		reqDst.setValue("BUSI_TP", req.getValue("mert_tp"));
		reqDst.setValue("CUST_NO", req.getValue("cust_no"));
		reqDst.setValue("OPEN_ID", req.getValue("open_id"));
		reqDst.setValue("MSG_CLOB", req.getValue("msg_clob"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

		FieldSDO resSdo = resDst.getItemList().get("LIST");
		if (resSdo != null) {
			List<Object> listSrcSdo = resSdo.get();
			for (int i = 0; i < listSrcSdo.size(); i++) {
				CompSDO listDst = (CompSDO) res.getValue("list", i);
				CompSDO listSrc = (CompSDO) listSrcSdo.get(i);
				listDst.setValue("mert_no", listSrc.getValue("BUSI_NO"));
				listDst.setValue("mert_name", listSrc.getValue("BUSI_NAME"));
				listDst.setValue("pay_no", listSrc.getValue("PAY_NO"));
				listDst.setValue("cust_name", listSrc.getValue("CUST_NAME"));
				listDst.setValue("cust_addr", listSrc.getValue("ADDR"));
//				listDst.setValue("tot_amt", listSrc.getValue("TOT_AMT"));

				listDst.setValue("tot_amt", new BigDecimal((Double) listSrc.getValue("TOT_AMT"))
						.setScale(2, BigDecimal.ROUND_HALF_UP).toString());

				listDst.setValue("due_pay_time", listSrc.getValue("PAY_TIME"));
//				listDst.setValue("bal", listSrc.getValue("BAL"));
				listDst.setValue("bal",  new BigDecimal((Double) listSrc.getValue("BAL"))
						.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
				listDst.setValue("sign_stat", listSrc.getValue("SIGN_STAT"));
				listDst.setValue("sign_date", listSrc.getValue("SIGN_DATE"));
				listDst.setValue("sign_acct", listSrc.getValue("SIGN_ACCT"));
				listDst.setValue("acct_name", listSrc.getValue("ACCT_NAME"));
				listDst.setValue("msg_clob", listSrc.getValue("MSG_CLOB"));
			}
		}
	}
}
