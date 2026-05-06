package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联缴费
 *
 * @author SunLu
 *
 */
public class Lpppay01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);

		// 模型服务码
		String svcName = "MLppPayOnlinePay";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";
//		String reqDstElem = "MLppPayOnlinePay_req";
//		String resDstElem = "MLppPayOnlinePay_res";
		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		String tranTp = (String) req.getValue("tran_tp");
		// 默认是欠费查询
		if (StringTool.isNullOrEmpty(tranTp)) {
			tranTp = "01";
		}
		reqDst.setValue("TRAN_TP", tranTp);
		reqDst.setValue("PAY_NO", req.getValue("pay_no"));
		reqDst.setValue("CUST_NO", req.getValue("cust_no"));

		// 渠道号，还是从报文体取出来吧。
		SysHeadUtil.setChnlNo((String) req.getValue("chnl_no"));

		reqDst.setValue("NAME", req.getValue("cust_name")); // 三方客户名称
		reqDst.setValue("ADDR", req.getValue("cust_addr"));
		reqDst.setValue("MONTH", req.getValue("month"));
		reqDst.setValue("CTCT_PHONE_NO", req.getValue("mobile"));
		reqDst.setValue("PAY_TP", req.getValue("cash_tf_flg"));
		reqDst.setValue("ACCT", req.getValue("acct"));
		reqDst.setValue("ACCT_NAME", req.getValue("acct_name"));
		// 密码
		reqDst.setValue("PWD", req.getValue("pay_pwd"));
		reqDst.setValue("CHK_PWD_TP", req.getValue("pwd_tp"));
		reqDst.setValue("ACCT_ID", req.getValue("acct_ser"));

		//获取拓展字段
		reqDst.setValue("MSG_CLOB", req.getValue("msg_clob"));

		String lateFee = (String) req.getValue("late_fee_amt");
		if (!StringTool.isNullOrEmpty(lateFee)) {
			reqDst.setValue("LATE_FEE_AMT", Double.parseDouble(lateFee));
		} else {
			reqDst.setValue("LATE_FEE_AMT", 0.00);
		}
		String feeAmt = (String) req.getValue("fee_amt");
		if (!StringTool.isNullOrEmpty(feeAmt)) {
			reqDst.setValue("FEE_AMT", Double.parseDouble(feeAmt));
		} else {
			reqDst.setValue("FEE_AMT", 0.00);
		}
		String dctAmt = (String) req.getValue("dct_amt");
		if (!StringTool.isNullOrEmpty(dctAmt)) {
			reqDst.setValue("DCT_AMT", Double.parseDouble(dctAmt));
		} else {
			reqDst.setValue("DCT_AMT", 0.00);
		}

		String prctlAmt = (String) req.getValue("prctl_amt");
		if (!StringTool.isNullOrEmpty(prctlAmt)) {
			reqDst.setValue("PRCTL_AMT", Double.parseDouble(prctlAmt));
		} else {
			reqDst.setValue("PRCTL_AMT", 0.00);
		}
		String totAmt = (String) req.getValue("tot_amt");
		if (!StringTool.isNullOrEmpty(totAmt)) {
			reqDst.setValue("TOT_AMT", Double.parseDouble(totAmt));
		} else {
			reqDst.setValue("TOT_AMT", 0.00);
		}
		reqDst.setValue("CERT_TP", req.getValue("cert_tp"));
		reqDst.setValue("CERT_NO", req.getValue("cert_no"));
		reqDst.setValue("BUSI_TP", req.getValue("mert_tp")); // 商户类型赋值为业务类型
		reqDst.setValue("OPEN_ID", req.getValue("open_id")); // 小惠id
		reqDst.setValue("VCH_TP", req.getValue("vch_tp")); // 凭证类型
		reqDst.setValue("VCH_NO", req.getValue("vch_no")); // 凭证号
		reqDst.setValue("VCH_DATE", req.getValue("vch_date")); // 凭证日期
		reqDst.setValue("VCH_BAT_NO", req.getValue("vch_bat_no")); // 凭证批号
		reqDst.setValue("CLR_DATE", req.getValue("clr_date"));
		reqDst.setValue("TRAN_DATE", req.getValue("tran_date"));
		reqDst.setValue("POS_SEQ", req.getValue("pos_seq"));
		reqDst.setValue("RMRK1", req.getValue("rmrk1")); // 凭证批号
		reqDst.setValue("RMRK2", req.getValue("rmrk2")); // 凭证批号
		reqDst.setValue("RMRK3", req.getValue("rmrk3")); // 凭证批号

		// 优惠信息列表
//		ArrayList<Object> disListsSrc = ElemUtil.getCompList(req, "discountInfoList");
		FieldSDO disSdo = req.getItemList().get("discountInfoList");
		if (disSdo != null) {
			List<Object> disListsSrc = disSdo.get();
			/* 循环处理子账户列表 */
			for (int i = 0; i < disListsSrc.size(); i++) {
				CompSDO disList = (CompSDO) disListsSrc.get(i);
				CompSDO dctList = (CompSDO) reqDst.getValue("DCT_LIST", i);
				dctList.setValue("DCT_ID", disList.getValue("discounId"));
				dctList.setValue("DCT_NAME", disList.getValue("discountName"));
				dctList.setValue("DCT_TP", disList.getValue("discountType"));
				dctList.setValue("DCT_SUB_TP", disList.getValue("discountSubType"));
				if (!StringTool.isNullOrEmpty((String) disList.getValue("discountQuota"))) {
					dctList.setValue("DCT_QTA", disList.getValue("discountQuota"));
				} else {
					dctList.setValue("DCT_QTA", 0.00);
				}
				if (!StringTool.isNullOrEmpty((String) disList.getValue("discountAmount"))) {
					dctList.setValue("DCT_AMT", disList.getValue("discountAmount"));
				} else {
					dctList.setValue("DCT_AMT", 0.00);
				}
			}
		}

		// 确认标识，从报文头获取。
		reqDst.setValue("CONFM_FLG", ElemUtil.get("AIPS_XML_PUB_REQ[0].comm_req[0].querenbz"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);
		
		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

		res.setValue("mert_no", req.getValue("mert_no"));
		res.setValue("pay_no", req.getValue("pay_no"));
		res.setValue("cust_name", req.getValue("cust_name"));
		res.setValue("acct", req.getValue("acct"));

		res.setValue("sign_stat", resDst.getValue("SIGN_STAT"));
		res.setValue("resp_seq", resDst.getValue("RESP_SEQ"));
		res.setValue("resp_date", resDst.getValue("RESP_DATE"));
		res.setValue("resp_time", resDst.getValue("RESP_TIME"));
		res.setValue("host_date", resDst.getValue("HOST_DATE"));
		res.setValue("host_seq", resDst.getValue("HOST_SEQ"));
		res.setValue("msg_clob", resDst.getValue("MSG_CLOB"));
		res.setValue("mert_name", resDst.getValue("BUSI_NAME"));

		// 余额，解析clob
		res.setValue("bal", resDst.getValue("BAL"));
		res.setValue("cust_addr", resDst.getValue("ADDR"));
		res.setValue("dct_amt", resDst.getValue("DCT_AMT"));
		res.setValue("prctl_amt", resDst.getValue("PRCTL_AMT"));
		res.setValue("red_amt", resDst.getValue("RED_AMT"));

		// 配合渠道异常测试。
//		if("057".equals(SysHeadUtil.getChnlNo()) ) {
//			Thread.sleep(300000);
//		}

	}
}
