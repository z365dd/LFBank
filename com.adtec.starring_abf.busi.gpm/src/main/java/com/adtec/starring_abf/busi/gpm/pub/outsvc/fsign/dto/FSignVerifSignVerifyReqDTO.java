package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模板名称: 流水号组件<br>
 * 类 名 称: FSignVerifSignVerifyReqDTO<br>
 * 功能说明:<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn<br>
 * 开发时间: 2018年10月20日 上午10:25:39<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明<br>
 * ===================================================<br>
 * 2018-10-31 梁举仁 创建<br>
 */

public class FSignVerifSignVerifyReqDTO {
	
	private List<FSignVerifSignVerifyListReqDTO> list = new ArrayList<FSignVerifSignVerifyListReqDTO>();

	public void toDataPool() {
		// 赋值返回报文
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		CompSDO reqBody = (CompSDO) req.getValue("VERIFSIGNVERIFY_REQ");
		FieldSDO listFieldSDO = new FieldSDO(reqBody.getDataElement().getItemList().get("LIST"));

		reqBody.getItemList().put("LIST", listFieldSDO);
		List<Object> listFieldSDOList = listFieldSDO.get();
		for (FSignVerifSignVerifyListReqDTO listDTO : list) {
			CompSDO sdoReqDTO = new CompSDO("GPM_OUTPUT_FSIGNVERIFSGL_REQ_LIST");
			listFieldSDOList.add(sdoReqDTO);
			
			sdoReqDTO.setValue("SIGN_PROT_TP_ID", listDTO.getSignProtTpId());//签约协议类型标识号
			sdoReqDTO.setValue("SIGN_PROT_NO", listDTO.getSignProtNo());//签约协议号
			sdoReqDTO.setValue("OTH_CUST_NO", listDTO.getOthCustNo());//第三方客户号
			sdoReqDTO.setValue("ACCT", listDTO.getAcct());//账号
			sdoReqDTO.setValue("OTH_CUST_NAME", listDTO.getOthCustName());//第三方客户名称
			sdoReqDTO.setValue("OTH_ENTR_NO", listDTO.getOthEnrtNo());//第三方单位编号
			sdoReqDTO.setValue("ACCT_NAME", listDTO.getAcctName());//账户名称
			sdoReqDTO.setValue("CERT_TP", listDTO.getCertTp());//证件类型
			sdoReqDTO.setValue("CERT_NO", listDTO.getCertNo());//证件号码
			sdoReqDTO.setValue("SIGN_CTRCT_NO", listDTO.getSignCtrctNo());//签约合同号
		}
	}

	public List<FSignVerifSignVerifyListReqDTO> getList() {
		return list;
	}

	public void setList(List<FSignVerifSignVerifyListReqDTO> list) {
		this.list = list;
	}

	
}
