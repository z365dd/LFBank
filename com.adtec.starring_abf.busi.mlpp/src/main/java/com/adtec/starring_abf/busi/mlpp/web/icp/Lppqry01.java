package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.math.BigDecimal;
import java.util.Base64;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.alibaba.fastjson.JSONObject;

/**
 * 内联通用欠费信息查询
 * 
 * @author SunLu
 *
 */
public class Lppqry01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);

		// 模型服务码
		String svcName = "MLppPayQryTrdLoan";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";
		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("PAY_NO", req.getValue("pay_no"));
		reqDst.setValue("MONTH", req.getValue("month"));
		reqDst.setValue("MSG_CLOB", req.getValue("msg_clob"));
		reqDst.setValue("OWE_MONTH", req.getValue("owe_month"));
		reqDst.setValue("PROJ_TP", req.getValue("proj_tp"));
		reqDst.setValue("PHONE_NO", req.getValue("phone_no"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

		res.setValue("mert_no", req.getValue("mert_no"));

		if (resDst.getValue("PAY_NO") != null){
			res.setValue("pay_no", resDst.getValue("PAY_NO"));
		}else {
			res.setValue("pay_no", req.getValue("pay_no"));
		}


		res.setValue("cust_name", resDst.getValue("NAME"));
		res.setValue("cust_addr", resDst.getValue("ADDR"));

		res.setValue("tot_amt",
				new BigDecimal((Double) resDst.getValue("TOT_AMT")).setScale(2, BigDecimal.ROUND_HALF_UP).toString());
		
		res.setValue("due_pay_time", resDst.getValue("PAY_TIME"));
		
		res.setValue("bal", new BigDecimal((Double) resDst.getValue("BAL")).setScale(2, BigDecimal.ROUND_HALF_UP).toString());
		res.setValue("mert_name", resDst.getValue("BUSI_NAME"));

		res.setValue("msg_clob", resDst.getValue("MSG_CLOB"));

//		res.setValue("stu_id", resDst.getValue("STU_ID"));
//		res.setValue("owe_month", resDst.getValue("OWE_MONTH"));
//		res.setValue("proj_tp", resDst.getValue("PROJ_TP"));
//		String msgClob = (String) resDst.getValue("MSG_CLOB");
//		String msg = new String(Base64.getDecoder().decode(msgClob.getBytes()));
////		JSONObject  root = JSONObject.parseObject(msg);

	}

}
