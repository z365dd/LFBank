package com.adtec.starring_abf.busi.mlpp.web.icp;

import java.util.ArrayList;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联缴费时间规则查询
 * 
 * @author SunLu
 *
 */
public class Bstim001 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "FCtrlBusiRuleQry";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("MERT_NO", req.getValue("mert_no"));
		reqDst.setValue("MERT_NAME", req.getValue("mert_name"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

		// 返回报文赋值
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

		res.setValue("rec_num", resDst.getValue("REC_NUM"));
		ArrayList<Object> bookLists = ElemUtil.getCompList(resDst, "LIST");
		int recNum = bookLists.size();
		res.setValue("rec_num", recNum);

		for (int i = 0; i < recNum; i++) {
			CompSDO bookList = (CompSDO) bookLists.get(i);
			CompSDO list = (CompSDO) res.getValue("list", i);
			list.setValue("mert_no", bookList.getValue("MERT_NO"));
			list.setValue("mert_name", bookList.getValue("MERT_NAME"));
			list.setValue("rule_tp", bookList.getValue("RULE_TP"));
			list.setValue("str_time", bookList.getValue("STR_TIME"));
			list.setValue("end_time", bookList.getValue("END_TIME"));
			list.setValue("rule_no", bookList.getValue("RULE_NO"));
		}
	}
}
