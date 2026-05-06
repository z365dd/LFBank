package com.adtec.starring_abf.busi.mlpp.web.icp;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 内联缴费时间规则维护
 * 
 * @author SunLu
 *
 */
public class Bstim002 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "FCtrlBusiRuleMod";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);

		reqDst.setValue("MERT_NO", req.getValue("mert_no"));
		reqDst.setValue("OPER_TP", req.getValue("oper_tp"));
		reqDst.setValue("RULE_TP", req.getValue("rule_tp"));
		reqDst.setValue("STR_TIME", req.getValue("str_time"));
		reqDst.setValue("END_TIME", req.getValue("end_time"));
		reqDst.setValue("RULE_NO", req.getValue("rule_no"));

		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);
	}
}
