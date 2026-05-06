package com.adtec.starring_abf.busi.mlpp.web.icp.bus;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 公交卡激活指令下发
 */
public class Lfgj0002 extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		try {
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();

			CompSDO req = ElemUtil.getRootSDO(inElemName);
			// 模型服务码
			String svcName = "MLppBusCardActive";
			String dtaName = "AIPS_OUTPUT";

			// 模型的输入输出数据对象
			String reqDstElem = svcName.toUpperCase() + "_REQ";
			String resDstElem = svcName.toUpperCase() + "_RES";

			// 模型的数据对象
			CompSDO reqDst = ElemUtil.getRootSDO(reqDstElem);
			if (StringTool.isNullOrEmpty((String) req.getValue("app_id"))) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "应用标识号不能为空");
			}
			reqDst.setValue("APP_ID", req.getValue("app_id"));
			if (StringTool.isNullOrEmpty((String) req.getValue("random"))) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "随机数不能为空");
			}
			reqDst.setValue("RANDOM", req.getValue("random"));
			if (StringTool.isNullOrEmpty((String) req.getValue("card_tp"))) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "卡类型不能为空");
			}
			reqDst.setValue("CARD_TP", req.getValue("card_tp"));
			if (StringTool.isNullOrEmpty((String) req.getValue("card_kd"))) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "卡种不能为空");
			}
			reqDst.setValue("CARD_KD", req.getValue("card_kd"));
			reqDst.setValue("ACCT_NAME", req.getValue("acct_name"));
			reqDst.setValue("CERT_NO", req.getValue("cert_no"));
			reqDst.setValue("CERT_TP", req.getValue("cert_tp"));
			reqDst.setValue("PHONE_NO", req.getValue("phone_no"));
			reqDst.setValue("ADDR", req.getValue("addr"));
			reqDst.setValue("DEPOT_AMT", req.getValue("depot_amt"));
			if (StringTool.isNullOrEmpty((String) req.getValue("acct"))) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
			}
			reqDst.setValue("ACCT", req.getValue("acct"));
//		if (StringTool.isNullOrEmpty((String) req.getValue("pwd"))) {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "密码不能为空");
//		}
			reqDst.setValue("PWD", req.getValue("pwd"));
			if (StringTool.isNullOrEmpty((String) req.getValue("oth_sys"))) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "第三方系统不能为空");
			}
			reqDst.setValue("OTH_SYS", req.getValue("oth_sys"));
			// 调用模型
			LppsUtils.dtaCall(dtaName, svcName);
			// 返回报文赋值
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resDst = ElemUtil.getRootSDO(resDstElem);

			res.setValue("app_id", resDst.getValue("APP_ID"));
			res.setValue("apdudata", resDst.getValue("APDUDATA"));
		}catch(Exception e){
			if(e.getMessage().contains("超过了最大长度")){
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "输入参数的长度超过了最大长度");
			}
			throw e;
		}
	}
}
