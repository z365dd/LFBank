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
public class Lppsig02 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());

		String inElemName = svcLogic.getInElemName();

		CompSDO req = ElemUtil.getRootSDO(inElemName);
		// 模型服务码
		String svcName = "FSignFuncSignCancl";
		String dtaName = "AIPS_OUTPUT";

		// 模型的输入输出数据对象
		String reqDstElem = svcName.toUpperCase() + "_REQ";
//		String resDstElem = svcName.toUpperCase() + "_RES";

		// 模型的数据对象
		CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);
		CompSDO list = (CompSDO) reqDst.getValue("LIST", 0);
		list.setValue("SER", 1);
		// 签约协议号
		list.setValue("SIGN_PROT_NO", req.getValue("oth_cust_no") + "_" + req.getValue("acct"));
		list.setValue("OTH_CUST_NAME", req.getValue("oth_cust_name"));
		list.setValue("ACCT", req.getValue("acct"));
		list.setValue("ACCT_NAME", req.getValue("acct_name"));
		list.setValue("OTH_CUST_NO", req.getValue("oth_cust_no"));
		list.setValue("CUST_NO", req.getValue("cust_no"));
		list.setValue("PHONE_NO", req.getValue("phone_no"));

		/*模型去处理赋值。
		 * 	public String getSignRuleId(String busiNo) {
		List<ParaRuleRelatDO> paraRuleRelatDOList = this.getRuleRelatDOList(busiNo, ParaRuleRelatDO.RULE_TP_SIGN);
		if (paraRuleRelatDOList.size() > 0) {
			return paraRuleRelatDOList.get(0).getRuleId();
		} else {
			throw new BaseException(CommUtil.ERROR_PARA_REDIS);
		}
	    }
		 */
		list.setValue("SIGN_PROT_TP_ID", "");
		// 调用模型
		LppsUtils.dtaCall(dtaName, svcName);

	}
}
