package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.util.ArrayList;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 客户签约查询
 * 
 * @author SunLu
 *
 */
public class Lppsig03 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "FSignFuncSignQryBat";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);
		CompSDO list = (CompSDO) reqDst.getValue("LIST", 0);
		// 签约协议号
		if (!StringTool.isNullOrEmpty((String) req.getValue("oth_cust_no"))
				&& !StringTool.isNullOrEmpty((String) req.getValue("acct"))) {
			list.setValue("SIGN_PROT_NO", req.getValue("oth_cust_no") + "_" + req.getValue("acct"));
		}
		/*
		 * 模型去处理赋值。 public String getSignRuleId(String busiNo) { List<ParaRuleRelatDO>
		 * paraRuleRelatDOList = this.getRuleRelatDOList(busiNo,
		 * ParaRuleRelatDO.RULE_TP_SIGN); if (paraRuleRelatDOList.size() > 0) { return
		 * paraRuleRelatDOList.get(0).getRuleId(); } else { throw new
		 * BaseException(CommUtil.ERROR_PARA_REDIS); } }
		 */
		list.setValue("SIGN_PROT_TP_ID", "");

		list.setValue("OTH_CUST_NO", req.getValue("oth_cust_no"));
		list.setValue("SIGN_STAT", req.getValue("sign_stat"));
		list.setValue("ACCT", req.getValue("acct"));
		list.setValue("OTH_ENTR_NO", req.getValue("oth_entr_no"));
		list.setValue("CUST_NO", req.getValue("cust_no"));
		list.setValue("BUSI_TP", req.getValue("mert_tp"));

		// 翻页查询
		String pagNum = (String) req.getValue("pag_num");
		if (!StringTool.isNullOrEmpty(pagNum)) {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].STR_REC_SER", Long.parseLong((String) req.getValue("pag_num")));
		} else {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].STR_REC_SER", 1);
		}

		String reqRecNum = (String) req.getValue("req_rec_num");
		if (!StringTool.isNullOrEmpty(reqRecNum)) {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].REQ_REC_NUM",
					Long.parseLong((String) req.getValue("req_rec_num")));
		} else {
			ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].REQ_REC_NUM", 10);
		}

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);
		ArrayList<Object> resLists = ElemUtil.getCompList(resDst, "LIST");
		int recNum = resLists.size();
		res.setValue("rec_num", recNum);
		res.setValue("tot_num", resDst.getValue("TOT_NUM"));

		for (int i = 0; i < recNum; i++) {
			CompSDO reslist = (CompSDO) resLists.get(i);
			CompSDO list1 = (CompSDO) res.getValue("list", i);
			list1.setValue("sign_ctrct_no", reslist.getValue("SIGN_CTRCT_NO"));
			list1.setValue("sign_date", reslist.getValue("SIGN_DATE"));
			list1.setValue("sign_stat", reslist.getValue("SIGN_STAT"));
			list1.setValue("oth_cust_name", reslist.getValue("OTH_CUST_NAME"));
			list1.setValue("oth_cust_no", reslist.getValue("OTH_CUST_NO"));
			list1.setValue("mert_no", reslist.getValue("BUSI_NO"));
			list1.setValue("mert_name", reslist.getValue("BUSI_NAME"));
			list1.setValue("mert_tp", reslist.getValue("BUSI_TP"));

			CompSDO acctNode = (CompSDO) reslist.getValue("ACCT_NODE", 0);
			list1.setValue("acct", acctNode.getValue("ACCT"));
			list1.setValue("acct_name", acctNode.getValue("ACCT_NAME"));
			list1.setValue("cust_addr", acctNode.getValue("COMM_ADDR"));

		}

	}
}
