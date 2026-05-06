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
 * 内联缴费结果查询
 * 
 * @author SunLu
 *
 */
public class Lpprst01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "MLppQryBookDtl";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("ORIG_REQ_SEQ", req.getValue("orig_req_seq"));
		reqDst.setValue("ORIG_REQ_DATE", req.getValue("orig_req_date"));
		reqDst.setValue("CHNL_NO", req.getValue("orig_chnl_no"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

		res.setValue("tran_stat", resDst.getValue("TRAN_STAT"));
		res.setValue("pay_no", resDst.getValue("PAY_NO"));
		res.setValue("cust_name", resDst.getValue("NAME"));
		res.setValue("acct", resDst.getValue("PAY_ACCT"));
		res.setValue("acct_name", resDst.getValue("PAY_ACCT_NAME"));
		res.setValue("chnl_no", resDst.getValue("CHNL_NO"));
		res.setValue("brch", resDst.getValue("BRCH"));
		res.setValue("tlr_no", resDst.getValue("TLR_NO"));
		res.setValue("pay_tp", resDst.getValue("PAY_TP"));
//		res.setValue("tot_amt", resDst.getValue("TOT_AMT"));
		res.setValue("tot_amt", new BigDecimal((Double)resDst.getValue("TOT_AMT")).setScale(2,BigDecimal.ROUND_HALF_UP));
//		res.setValue("prctl_amt", resDst.getValue("PRCTL_AMT"));
		res.setValue("prctl_amt", new BigDecimal((Double)resDst.getValue("PRCTL_AMT")).setScale(2,BigDecimal.ROUND_HALF_UP));
//		res.setValue("dct_amt", resDst.getValue("DCT_AMT"));
		res.setValue("dct_amt", new BigDecimal((Double)resDst.getValue("DCT_AMT")).setScale(2,BigDecimal.ROUND_HALF_UP));
		res.setValue("cust_addr", resDst.getValue("ADDR"));
		res.setValue("rfnd_stat", resDst.getValue("RFND_STAT"));
		res.setValue("rfnd_amt", resDst.getValue("RFND_AMT"));
		res.setValue("fee_amt", resDst.getValue("FEE_AMT"));
		res.setValue("req_time", resDst.getValue("REQ_TIME"));
		// 优惠信息列表
//		ArrayList<Object> dctLists = ElemUtil.getCompList(resDst, "DCT_LIST");
		FieldSDO disSdo = resDst.getItemList().get("DCT_LIST");
		if (disSdo != null) {
			List<Object> disListsSrc = disSdo.get();
			/* 循环处理子账户列表 */
			for (int i = 0; i < disListsSrc.size(); i++) {
				CompSDO dctList = (CompSDO) disListsSrc.get(i);
				CompSDO disList = (CompSDO) res.getValue("discountInfoList", i);
				disList.setValue("discounId", dctList.getValue("DCT_ID"));
				disList.setValue("discountName", dctList.getValue("DCT_NAME"));
				disList.setValue("discountType", dctList.getValue("DCT_TP"));
				disList.setValue("discountSubType", dctList.getValue("DCT_SUB_TP"));
				disList.setValue("discountQuota", dctList.getValue("DCT_QTA"));
				disList.setValue("discountAmount", dctList.getValue("DCT_AMT"));
			}
		}
		FieldSDO subSdo = resDst.getItemList().get("SUB_LIST");
		if (subSdo != null) {
			List<Object> subListsSrc = subSdo.get();
			for (int i = 0; i < subListsSrc.size(); i++) {
				CompSDO subList = (CompSDO) subListsSrc.get(i);
				CompSDO subItem = (CompSDO) res.getValue("sub_list", i);
				subItem.setValue("sub_ser", subList.getValue("SUB_SER"));
				subItem.setValue("proj_name", subList.getValue("PROJ_NAME"));
				subItem.setValue("owe_month", subList.getValue("OWE_MONTH"));
				subItem.setValue("tot_amt", subList.getValue("TOT_AMT"));
				subItem.setValue("dct_amt", subList.getValue("DCT_AMT"));
			}
		}
	}
}
