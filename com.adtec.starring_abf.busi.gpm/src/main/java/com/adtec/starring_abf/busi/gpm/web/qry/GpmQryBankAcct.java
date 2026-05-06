package com.adtec.starring_abf.busi.gpm.web.qry;

import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto.FactQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.service.FActService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankAcctReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmQryBankAcctResDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

public class GpmQryBankAcct extends PubFuncDefault {

	@Override
	public void handle() throws Exception {

		GpmQryBankAcctReqDTO qryBankAcctReqDTO = new GpmQryBankAcctReqDTO();
		GpmQryBankAcctResDTO qryBankAcctResDTO = new GpmQryBankAcctResDTO();
		
		FactQryAcctInfoReqDTO factQryAcctInfoReqDTO = new FactQryAcctInfoReqDTO();
		FactQryAcctInfoResDTO factQryAcctInfoResDTO = new FactQryAcctInfoResDTO();
		factQryAcctInfoReqDTO.setAcct(qryBankAcctReqDTO.getAcct());
		FActService fActService = FActService.getInstance();
		// 银行账号查询
		fActService.callFactQryAcctInfo(factQryAcctInfoReqDTO, factQryAcctInfoResDTO);
		// 名称，证件不为空时判断
		fActService.checkInformation(qryBankAcctReqDTO, factQryAcctInfoResDTO);
		// 赋值余额
		qryBankAcctResDTO.setValidBal(factQryAcctInfoResDTO.getValidBal());
		//从实体DTO赋值到返回的数据对象
		qryBankAcctResDTO.toDataPool();
	}
}
