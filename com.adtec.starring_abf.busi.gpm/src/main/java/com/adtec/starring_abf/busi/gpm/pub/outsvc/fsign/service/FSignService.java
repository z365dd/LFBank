package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.service;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : FSignService_1_00_001<br>
 * 功能说明: 调用签约组件工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间:  2018年4月1日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180401		林耀希			 创建
 */

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto.FSignVerifSignVerifyReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto.FSignVerifSignVerifyResDTO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class FSignService {

	private static FSignService instance = null;

	public static synchronized FSignService getInstance() {
		if (instance == null) {
			instance = new FSignService();
		}
		return instance;
	}

	/**
	 * 调用服务：业务编号生成
	 * 
	 */
	public String callFSignParaBusiNoCrt() {
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);
		CompSDO callReq = (CompSDO) req.getValue("FSIGNPARABUSINOCRT_REQ");

		// 报文体赋值
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		callReq.setValue("COMP_NO", gpmPub.getValue("COMP_NO")); // 本系统模型编号

		// call操作
		PubUtil.dtaCall("GPM_OUTPUT", "FSignSignBusiNoCrt");

		// 取输出数据对象
		String outElemName = svcLogic.getOutElemName();
		CompSDO res = ElemUtil.getRootSDO(outElemName);
		CompSDO callRes = (CompSDO) res.getValue("FSIGNPARABUSINOCRT_RES");

		// 读取新业务编号
		String busiNo = CommUtil.trim((String) callRes.getValue("BUSI_NO"));

		return busiNo;
	}


	/**
	 * 上签约组件进行签约校验
	 * 
	 * @param fSignVerifSignVerifyReqDTO
	 * @return
	 */
	public FSignVerifSignVerifyResDTO callFsignVerifSignVerify(FSignVerifSignVerifyReqDTO fSignVerifSignVerifyReqDTO) {

		// 数据对象赋值
		fSignVerifSignVerifyReqDTO.toDataPool();
		// call操作
		PubUtil.dtaCall("GPM_OUTPUT", "FSignVerifSgl");
		FSignVerifSignVerifyResDTO fSignVerifSignVerifyResDTO = new FSignVerifSignVerifyResDTO();
		return fSignVerifSignVerifyResDTO;
	}
}
