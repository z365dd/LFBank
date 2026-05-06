package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.math.BigDecimal;
import java.util.ArrayList;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联缴费流水列表查询
 * 
 * @author SunLu
 *
 */
public class Lpplst01 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "MLppQryBookList";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("AUTO_FLG", req.getValue("auto_flg"));
		reqDst.setValue("TRAN_STAT", req.getValue("tran_stat"));
		reqDst.setValue("PRT_STAT", "");
		reqDst.setValue("BUSI_NO", req.getValue("mert_no"));
		reqDst.setValue("CHNL_NO", req.getValue("chnl_no"));
		reqDst.setValue("STR_DATE", req.getValue("str_date"));
		reqDst.setValue("OPEN_ID", req.getValue("open_id"));
		reqDst.setValue("END_DATE", req.getValue("end_date"));

		reqDst.setValue("MERT_TP", req.getValue("mert_tp"));
		reqDst.setValue("CUST_NO", req.getValue("cust_no"));
		reqDst.setValue("STU_ID", req.getValue("stu_id"));
		reqDst.setValue("NAME", req.getValue("name"));
		reqDst.setValue("STU_CLASS", req.getValue("stu_class"));
		reqDst.setValue("OWE_MONTH", req.getValue("owe_month"));

		reqDst.setValue("ORIG_RESP_DATE", "");
		reqDst.setValue("ORIG_RESP_SEQ", "");
		reqDst.setValue("ACCT", req.getValue("acct"));
		reqDst.setValue("PAY_NO", req.getValue("pay_no"));
		reqDst.setValue("CUST_NO", req.getValue("cust_no"));
		reqDst.setValue("BRCH", req.getValue("brch"));
		reqDst.setValue("TLR_NO", req.getValue("tlr_no"));
		reqDst.setValue("TRAN_TP", req.getValue("tran_tp"));

		// 翻页查询
//		ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].STR_REC_SER", req.getValue("pag_num"));
//		ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].REQ_REC_NUM", req.getValue("req_rec_num"));
		String pagNum = (String) req.getValue("pag_num");
		if (!StringTool.isNullOrEmpty(pagNum)) {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].STR_REC_SER", Long.parseLong(pagNum));
		} else {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].STR_REC_SER", 1);
		}

		String reqRecNum = (String) req.getValue("req_rec_num");
		if (!StringTool.isNullOrEmpty(reqRecNum)) {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].REQ_REC_NUM", Long.parseLong(reqRecNum));
		} else {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].REQ_REC_NUM", 10);
		}

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);
		String mertTp = (String) req.getValue("mert_tp");
		res.setValue("tot_num", resDst.getValue("TOT_NUM"));
//		res.setValue("tot_amt", resDst.getValue("TOT_AMT"));
		res.setValue("tot_amt",
				new BigDecimal((Double) resDst.getValue("TOT_AMT")).setScale(2, BigDecimal.ROUND_HALF_UP).toString());
		res.setValue("succ_tot_num", resDst.getValue("SUCC_TOT_NUM"));
//		res.setValue("succ_amt", resDst.getValue("SUCC_TOT_AMT"));
		res.setValue("succ_amt", new BigDecimal((Double) resDst.getValue("SUCC_TOT_AMT"))
				.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
		res.setValue("fail_tot_num", resDst.getValue("FAIL_TOT_NUM"));
//		res.setValue("fail_amt", resDst.getValue("FAIL_TOT_AMT"));
		res.setValue("fail_amt", new BigDecimal((Double) resDst.getValue("FAIL_TOT_AMT"))
				.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
		res.setValue("revs_tot_num", resDst.getValue("REVS_TOT_NUM"));
//		res.setValue("revs_tot_amt", resDst.getValue("REVS_TOT_AMT"));
		res.setValue("revs_tot_amt", new BigDecimal((Double) resDst.getValue("REVS_TOT_AMT"))
				.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
		ArrayList<Object> bookLists = ElemUtil.getCompList(resDst, "BOOK_LIST");
		int recNum = bookLists.size();
		res.setValue("rec_num", recNum);

		for (int i = 0; i < recNum; i++) {
			CompSDO bookList = (CompSDO) bookLists.get(i);
			CompSDO list = (CompSDO) res.getValue("list", i);
			list.setValue("tran_stat", bookList.getValue("TRAN_STAT"));
			list.setValue("pay_no", bookList.getValue("PAY_NO"));
			list.setValue("cust_name", bookList.getValue("NAME"));
			list.setValue("acct", bookList.getValue("PAY_ACCT"));
			list.setValue("acct_name", bookList.getValue("PAY_ACCT_NAME"));
			list.setValue("chnl_no", bookList.getValue("CHNL_NO"));
			list.setValue("brch", bookList.getValue("BRCH"));
			list.setValue("tlr_no", bookList.getValue("TLR_NO"));
			list.setValue("pay_tp", bookList.getValue("PAY_TP"));
			String amtStr = new BigDecimal((Double) bookList.getValue("TOT_AMT")).setScale(2, BigDecimal.ROUND_HALF_UP)
					.toString();
//			list.setValue("tot_amt", bookList.getValue("TOT_AMT"));
			list.setValue("tot_amt", amtStr);
			amtStr = new BigDecimal((Double) bookList.getValue("PRCTL_AMT")).setScale(2, BigDecimal.ROUND_HALF_UP)
					.toString();
//			list.setValue("prctl_amt", bookList.getValue("PRCTL_AMT"));
			list.setValue("prctl_amt", amtStr);
//			list.setValue("dct_amt", bookList.getValue("DCT_AMT"));
			list.setValue("dct_amt", new BigDecimal((Double) bookList.getValue("DCT_AMT"))
					.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
			if(StringTool.isNullOrEmpty((String) bookList.getValue("LEGA_NO"))){
				list.setValue("red_amt",0.00);
			}else{
				list.setValue("red_amt", new BigDecimal(Double.parseDouble((String)bookList.getValue("LEGA_NO")))
						.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
			}
			list.setValue("cust_addr", bookList.getValue("ADDR"));
			list.setValue("rfnd_stat", bookList.getValue("RFND_STAT"));
//			list.setValue("rfnd_amt", bookList.getValue("RFND_AMT"));
			list.setValue("rfnd_amt", new BigDecimal((Double) bookList.getValue("RFND_AMT"))
					.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
//			list.setValue("fee_amt", bookList.getValue("FEE_AMT"));
			list.setValue("fee_amt", new BigDecimal((Double) bookList.getValue("FEE_AMT"))
					.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
			list.setValue("req_time", bookList.getValue("REQ_TIME"));
			list.setValue("req_date", bookList.getValue("REQ_DATE"));
			list.setValue("req_seq", bookList.getValue("REQ_SEQ"));
			list.setValue("auto_flg", bookList.getValue("AUTO_FLG"));
			list.setValue("tran_tp", bookList.getValue("TRAN_TP"));
			// 欠费时段。待处理
			list.setValue("start_end_time", bookList.getValue("OWE_MONTH"));
			// 2023-09-15新增字段
			list.setValue("cust_no", bookList.getValue("CUST_NO"));
			list.setValue("mert_name", bookList.getValue("BUSI_NAME"));
			list.setValue("mobile", bookList.getValue("CTCT_PHONE_NO"));
			list.setValue("mert_no", bookList.getValue("BUSI_NO"));
			list.setValue("ret_code", bookList.getValue("RET_CODE"));
			list.setValue("ret_msg", bookList.getValue("RET_MSG"));
			list.setValue("stu_class", bookList.getValue("STU_CLASS"));
			list.setValue("mert_tp", req.getValue("mert_tp"));

			// 优惠信息列表
			ArrayList<Object> dctLists = ElemUtil.getCompList(bookList, "DCT_LIST");
			for (int j = 0; j < dctLists.size(); j++) {
				CompSDO dctList = (CompSDO) dctLists.get(j);
				CompSDO disList = (CompSDO) list.getValue("discountInfoList", j);
				disList.setValue("discounId", dctList.getValue("DCT_ID"));
				disList.setValue("discountName", dctList.getValue("DCT_NAME"));
				disList.setValue("discountType", dctList.getValue("DCT_TP"));
				disList.setValue("discountSubType", dctList.getValue("DCT_SUB_TP"));
				disList.setValue("discountQuota", dctList.getValue("DCT_QTA"));
				disList.setValue("discountAmount", dctList.getValue("DCT_AMT"));
				disList.setValue("discountAmount", new BigDecimal((Double) dctList.getValue("DCT_AMT"))
						.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
			}


			// 二级循环列表（校园缴费使用）
			ArrayList<Object> subLists = ElemUtil.getCompList(bookList, "SUB_LIST");
			for (int j = 0; j < subLists.size(); j++) {
				CompSDO subList = (CompSDO) subLists.get(j);
				CompSDO sub_list = (CompSDO) list.getValue("sub_list", j);
				sub_list.setValue("sub_ser", subList.getValue("SUB_SER"));
				sub_list.setValue("proj_name", subList.getValue("PROJ_NAME"));
				sub_list.setValue("owe_month", subList.getValue("OWE_MONTH"));
				sub_list.setValue("tot_amt",  new BigDecimal((Double) subList.getValue("TOT_AMT"))
						.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
				sub_list.setValue("dct_amt",  new BigDecimal((Double) subList.getValue("DCT_AMT"))
						.setScale(2, BigDecimal.ROUND_HALF_UP).toString());
			}
		}
	}
}
