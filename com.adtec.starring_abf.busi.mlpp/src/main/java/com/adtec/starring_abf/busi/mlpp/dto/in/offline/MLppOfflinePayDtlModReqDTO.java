package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflinePayDtlModReqDTO {

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String projName;// 项目名称
	private String oweMonth;// 欠费月份
	private long subSer;// 子序号
	private String operTp;// 操作类型
	private String payNo;// 缴费号
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String msgClob;// 报文CLOB
	private String operStat;// 状态
	private String phoneNo;// 手机号码
	private String vrfyNoCrtId;// 验证码生成标识号
	private String vrfyNo;// 验证号码

	private List<MLppOfflinePayDtlModReqListDTO> mLppOfflinePayDtlModReqListDTOList = new ArrayList<MLppOfflinePayDtlModReqListDTO>();// 明细列表

	public MLppOfflinePayDtlModReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		busiName = CommUtil.trim((String) body.getValue("BUSI_NAME"));
		projName = CommUtil.trim((String) body.getValue("PROJ_NAME"));
		if (StringTool.isNullOrEmpty(projName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "项目名称不能为空");
		}
		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
		if (StringTool.isNullOrEmpty(oweMonth)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "欠费月份不能为空");
		}
		if (body.getValue("SUB_SER") != null) {
			subSer = (long) body.getValue("SUB_SER");
		}
		operTp = CommUtil.trim((String) body.getValue("OPER_TP"));
		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		shortRmrk = CommUtil.trim((String) body.getValue("SHORT_RMRK"));
		midRmrk = CommUtil.trim((String) body.getValue("MID_RMRK"));
		longRmrk = CommUtil.trim((String) body.getValue("LONG_RMRK"));
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));
		operStat = CommUtil.trim((String) body.getValue("OPER_STAT"));
		if (!StringTool.isNullOrEmpty(operStat)
				&& !OfflineDtlDO.OPER_STAT_DEFAULT.equals(operStat)
				&&!OfflineDtlDO.OPER_STAT_CODE.equals(operStat)
				&& !OfflineDtlDO.OPER_STAT_CASH.equals(operStat)
				&& !OfflineDtlDO.OPER_STAT_ERR_ADD.equals(operStat)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "线下操作状态不合法");
		}
		phoneNo = CommUtil.trim((String) body.getValue("PHONE_NO"));
		vrfyNoCrtId = CommUtil.trim((String) body.getValue("VRFY_NO_CRT_ID"));
		vrfyNo = CommUtil.trim((String) body.getValue("VRFY_NO"));

		FieldSDO listFieldSDO = body.getItemList().get("LIST");
		List<Object> listList = listFieldSDO.get();
		for (int list = 0; list < listList.size(); list++) {
			CompSDO listCompSDO = (CompSDO) listList.get(list);
			MLppOfflinePayDtlModReqListDTO mLppOfflinePayDtlModReqListDTO = new MLppOfflinePayDtlModReqListDTO();
			mLppOfflinePayDtlModReqListDTOList.add(mLppOfflinePayDtlModReqListDTO);

			mLppOfflinePayDtlModReqListDTO.setPayNo((String) listCompSDO.getValue("PAY_NO"));
			if (listCompSDO.getValue("SUB_SER") != null) {
				mLppOfflinePayDtlModReqListDTO.setSubSer((long) listCompSDO.getValue("SUB_SER"));
			}
			mLppOfflinePayDtlModReqListDTO.setName((String) listCompSDO.getValue("NAME"));
			mLppOfflinePayDtlModReqListDTO.setOweMonth((String) listCompSDO.getValue("OWE_MONTH"));
			mLppOfflinePayDtlModReqListDTO.setAddr((String) listCompSDO.getValue("ADDR"));
			mLppOfflinePayDtlModReqListDTO.setCommunity((String) listCompSDO.getValue("COMMUNITY"));
			mLppOfflinePayDtlModReqListDTO.setBuidNo((String) listCompSDO.getValue("BUID_NO"));
			mLppOfflinePayDtlModReqListDTO.setUnitNo((String) listCompSDO.getValue("UNIT_NO"));
			mLppOfflinePayDtlModReqListDTO.setRoomNo((String) listCompSDO.getValue("ROOM_NO"));
			mLppOfflinePayDtlModReqListDTO.setProjNo((String) listCompSDO.getValue("PROJ_NO"));
			mLppOfflinePayDtlModReqListDTO.setProjName((String) listCompSDO.getValue("PROJ_NAME"));

			if (listCompSDO.getValue("TOT_AREA") != null) {
				mLppOfflinePayDtlModReqListDTO.setTotArea((double) listCompSDO.getValue("TOT_AREA"));
			} else {
				mLppOfflinePayDtlModReqListDTO.setTotArea(0.00);
			}
			if (listCompSDO.getValue("UNIT_PRICE") != null) {
				mLppOfflinePayDtlModReqListDTO.setUnitPrice((double) listCompSDO.getValue("UNIT_PRICE"));
			} else {
				mLppOfflinePayDtlModReqListDTO.setUnitPrice(0.00);
			}
			if (listCompSDO.getValue("USE_NUM") != null) {
				mLppOfflinePayDtlModReqListDTO.setUseNum((long) listCompSDO.getValue("USE_NUM"));
			}
			mLppOfflinePayDtlModReqListDTO.setCertTp((String) listCompSDO.getValue("CERT_TP"));
			mLppOfflinePayDtlModReqListDTO.setCertNo((String) listCompSDO.getValue("CERT_NO"));
			mLppOfflinePayDtlModReqListDTO.setStuId((String) listCompSDO.getValue("STU_ID"));
			mLppOfflinePayDtlModReqListDTO.setStuClass((String) listCompSDO.getValue("STU_CLASS"));
			mLppOfflinePayDtlModReqListDTO.setCollege((String) listCompSDO.getValue("COLLEGE"));
			mLppOfflinePayDtlModReqListDTO.setSchool((String) listCompSDO.getValue("SCHOOL"));
			mLppOfflinePayDtlModReqListDTO.setMajor((String) listCompSDO.getValue("MAJOR"));
			mLppOfflinePayDtlModReqListDTO.setPhoneNo((String) listCompSDO.getValue("PHONE_NO"));
			if (listCompSDO.getValue("TOT_AMT") != null) {
				mLppOfflinePayDtlModReqListDTO.setTotAmt((double) listCompSDO.getValue("TOT_AMT"));
			}
			if (listCompSDO.getValue("DCT_AMT") != null)
				mLppOfflinePayDtlModReqListDTO.setDctAmt((double) listCompSDO.getValue("DCT_AMT"));
			if (listCompSDO.getValue("DCT_QTA") != null)
				mLppOfflinePayDtlModReqListDTO.setDctQta((double) listCompSDO.getValue("DCT_QTA"));
			if (listCompSDO.getValue("PRCTL_AMT") != null)
				mLppOfflinePayDtlModReqListDTO.setPrctlAmt((double) listCompSDO.getValue("PRCTL_AMT"));
			if (listCompSDO.getValue("FEE_AMT") != null)
				mLppOfflinePayDtlModReqListDTO.setFeeAmt((double) listCompSDO.getValue("FEE_AMT"));
			if (listCompSDO.getValue("LATE_FEE_AMT") != null)
				mLppOfflinePayDtlModReqListDTO.setLateFeeAmt((double) listCompSDO.getValue("LATE_FEE_AMT"));
			mLppOfflinePayDtlModReqListDTO.setTlrNo((String) listCompSDO.getValue("TLR_NO"));
			mLppOfflinePayDtlModReqListDTO.setBrch((String) listCompSDO.getValue("BRCH"));
		}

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

	public String getOperStat() {
		return operStat;
	}

	public void setOperStat(String operStat) {
		this.operStat = operStat;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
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

	public long getSubSer() {
		return subSer;
	}

	public void setSubSer(long subSer) {
		this.subSer = subSer;
	}

	public String getOperTp() {
		return operTp;
	}

	public void setOperTp(String operTp) {
		this.operTp = operTp;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getShortRmrk() {
		return shortRmrk;
	}

	public void setShortRmrk(String shortRmrk) {
		this.shortRmrk = shortRmrk;
	}

	public String getMidRmrk() {
		return midRmrk;
	}

	public void setMidRmrk(String midRmrk) {
		this.midRmrk = midRmrk;
	}

	public String getLongRmrk() {
		return longRmrk;
	}

	public void setLongRmrk(String longRmrk) {
		this.longRmrk = longRmrk;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public List<MLppOfflinePayDtlModReqListDTO> getMLppOfflinePayDtlModReqListDTOList() {
		return mLppOfflinePayDtlModReqListDTOList;
	}

	public void setMLppOfflinePayDtlModReqListDTOList(
			List<MLppOfflinePayDtlModReqListDTO> mLppOfflinePayDtlModReqListDTOList) {
		this.mLppOfflinePayDtlModReqListDTOList = mLppOfflinePayDtlModReqListDTOList;
	}

}
