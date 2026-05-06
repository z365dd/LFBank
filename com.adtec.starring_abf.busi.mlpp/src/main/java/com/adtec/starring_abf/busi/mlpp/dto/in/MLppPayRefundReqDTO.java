package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppPayRefundReqDTO {

	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String busiNo;// 业务编号
	private String payNo;// 缴费号
	private double rfndAmt;// 退款金额
	private String phoneNo;// 手机号码
	private String vrfyNoCrtId;// 验证码生成标识号
	private String vrfyNo;// 验证号码
	private String acct;// 账号
	private String acctName;// 账户名称
	private String msgClob;// 报文CLOB
	private String projName;
	private String oweMonth;

	private List<MLppPayRefundReqListDTO> mLppPayRefundReqListDTOList = new ArrayList<MLppPayRefundReqListDTO>();// 退款明细列表

	public MLppPayRefundReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		platDate = CommUtil.trim((String) body.getValue("PLAT_DATE"));
		if (StringTool.isNullOrEmpty(platDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "平台日期不能为空");
		}
		platSeq = CommUtil.trim((String) body.getValue("PLAT_SEQ"));
		if (StringTool.isNullOrEmpty(platSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "平台流水不能为空");
		}
		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		if (body.getValue("RFND_AMT") != null) {
			rfndAmt = (double) body.getValue("RFND_AMT");
		}
		phoneNo = CommUtil.trim((String) body.getValue("PHONE_NO"));
		if (StringTool.isNullOrEmpty(phoneNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "手机号码不能为空");
		}
		vrfyNoCrtId = CommUtil.trim((String) body.getValue("VRFY_NO_CRT_ID"));
		if (StringTool.isNullOrEmpty(vrfyNoCrtId)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "验证码生成标识号不能为空");
		}
		vrfyNo = CommUtil.trim((String) body.getValue("VRFY_NO"));
		if (StringTool.isNullOrEmpty(vrfyNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "验证号码不能为空");
		}
		acct = CommUtil.trim((String) body.getValue("ACCT"));
		acctName = CommUtil.trim((String) body.getValue("ACCT_NAME"));
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));
		
//		projName = CommUtil.trim((String) body.getValue("PROJ_NAME"));
//		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));

		FieldSDO listFieldSDO = body.getItemList().get("LIST");
		List<Object> listList = listFieldSDO.get();
		for (int list = 0; list < listList.size(); list++) {
			CompSDO listCompSDO = (CompSDO) listList.get(list);
			MLppPayRefundReqListDTO mLppPayRefundReqListDTO = new MLppPayRefundReqListDTO();
			mLppPayRefundReqListDTOList.add(mLppPayRefundReqListDTO);

			mLppPayRefundReqListDTO.setProjName((String) listCompSDO.getValue("PROJ_NAME"));
			mLppPayRefundReqListDTO.setOweMonth((String) listCompSDO.getValue("OWE_MONTH"));
			mLppPayRefundReqListDTO.setSubSer((long) listCompSDO.getValue("SUB_SER"));
			mLppPayRefundReqListDTO.setName((String) listCompSDO.getValue("NAME"));
			mLppPayRefundReqListDTO.setPayNo((String) listCompSDO.getValue("PAY_NO"));
			mLppPayRefundReqListDTO.setPhoneNo((String) listCompSDO.getValue("PHONE_NO"));
			mLppPayRefundReqListDTO.setRfndAmt((double) listCompSDO.getValue("RFND_AMT"));
		}

	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getPlatSeq() {
		return platSeq;
	}

	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public double getRfndAmt() {
		return rfndAmt;
	}

	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getVrfyNoCrtId() {
		return vrfyNoCrtId;
	}

	public void setVrfyNoCrtId(String vrfyNoCrtId) {
		this.vrfyNoCrtId = vrfyNoCrtId;
	}

	public String getVrfyNo() {
		return vrfyNo;
	}

	public void setVrfyNo(String vrfyNo) {
		this.vrfyNo = vrfyNo;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public List<MLppPayRefundReqListDTO> getMLppPayRefundReqListDTOList() {
		return mLppPayRefundReqListDTOList;
	}

	public void setMLppPayRefundReqListDTOList(List<MLppPayRefundReqListDTO> mLppPayRefundReqListDTOList) {
		this.mLppPayRefundReqListDTOList = mLppPayRefundReqListDTOList;
	}

}
