package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.util.ArrayList;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 内联缴费单位信息查询
 * 
 * @author SunLu
 *
 */
public class Bsqry001 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "FCtrlBusiInfoQry";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("MERT_NO", req.getValue("mert_no"));
		if(StringTool.isNullOrEmpty((String) req.getValue("mert_tp"))) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "商户类型不能为空");
		}
		reqDst.setValue("MERT_TP", req.getValue("mert_tp"));
		reqDst.setValue("CITY", req.getValue("city"));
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

		res.setValue("tot_num", resDst.getValue("TOT_NUM"));
		res.setValue("rec_num", resDst.getValue("REC_NUM"));
		ArrayList<Object> bookLists = ElemUtil.getCompList(resDst, "LIST");
		int recNum = bookLists.size();
		res.setValue("rec_num", recNum);

		for (int i = 0; i < recNum; i++) {
			CompSDO bookList = (CompSDO) bookLists.get(i);
			CompSDO list = (CompSDO) res.getValue("list", i);
			list.setValue("mert_tp", bookList.getValue("MERT_TP"));
			list.setValue("mert_no", bookList.getValue("MERT_NO"));
			list.setValue("mert_name", bookList.getValue("MERT_NAME"));
			list.setValue("mert_tel", bookList.getValue("PHONE_NO"));
			list.setValue("mert_addr", bookList.getValue("MERT_ADDR"));
			list.setValue("permit_sign_flg", bookList.getValue("SIGN_FLG"));
			list.setValue("permit_pay_flg", bookList.getValue("PAY_FLG"));
			list.setValue("rule_tp", bookList.getValue("RULE_TP"));
			list.setValue("str_time", bookList.getValue("STR_TIME"));
			list.setValue("end_time", bookList.getValue("END_TIME"));
			list.setValue("city", bookList.getValue("CITY"));
		}
	}
}
