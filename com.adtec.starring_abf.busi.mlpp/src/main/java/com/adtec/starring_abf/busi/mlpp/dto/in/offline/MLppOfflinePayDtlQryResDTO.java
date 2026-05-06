package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppOfflinePayDtlQryResDTO {

	private long totNum;// 总数量
	private double totAmt;// 总金额
	private double totPrctlAmt;// 应缴总金额
	private long succTotNum;// 已缴费总笔数
	private double succTotAmt;// 已缴费总金额
	private double succPrctlAmt;// 已缴费应缴总金额
	private long failTotNum;// 未缴费总笔数
	private double failTotAmt;// 未缴费总金额
	private double failPrctlAmt;// 未缴费应缴总金额
	private long recNum;// 记录数量

	private List<MLppOfflinePayDtlQryResListDTO> mLppOfflinePayDtlQryResListDTOList = new ArrayList<MLppOfflinePayDtlQryResListDTO>();// 明细列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("TOT_AMT", totAmt);
		body.setValue("TOT_PRCTL_AMT", totPrctlAmt);
		body.setValue("SUCC_TOT_NUM", succTotNum);
		body.setValue("SUCC_TOT_AMT", succTotAmt);
		body.setValue("SUCC_PRCTL_AMT", succPrctlAmt);
		body.setValue("SUCC_TOT_AMT", succTotAmt);
		body.setValue("FAIL_TOT_NUM", failTotNum);
		body.setValue("FAIL_TOT_AMT", failTotAmt);
		body.setValue("FAIL_PRCTL_AMT", failPrctlAmt);
		body.setValue("REC_NUM", recNum);

		for (int list = 0; list < mLppOfflinePayDtlQryResListDTOList.size(); list++) {
			MLppOfflinePayDtlQryResListDTO mLppOfflinePayDtlQryResListDTO = mLppOfflinePayDtlQryResListDTOList
					.get(list);
			CompSDO listCompSDO = (CompSDO) body.getValue("LIST", list);

			listCompSDO.setValue("BUSI_NO", mLppOfflinePayDtlQryResListDTO.getBusiNo());
			listCompSDO.setValue("BUSI_NAME", mLppOfflinePayDtlQryResListDTO.getBusiName());
			listCompSDO.setValue("PROJ_NAME", mLppOfflinePayDtlQryResListDTO.getProjName());
			listCompSDO.setValue("SUB_SER", mLppOfflinePayDtlQryResListDTO.getSubSer());
			listCompSDO.setValue("OWE_MONTH", mLppOfflinePayDtlQryResListDTO.getOweMonth());
			listCompSDO.setValue("NAME", mLppOfflinePayDtlQryResListDTO.getName());
			listCompSDO.setValue("PHONE_NO", mLppOfflinePayDtlQryResListDTO.getPhoneNo());
			listCompSDO.setValue("CHNL_NO", mLppOfflinePayDtlQryResListDTO.getChnlNo());
			listCompSDO.setValue("STAT", mLppOfflinePayDtlQryResListDTO.getStat());
			listCompSDO.setValue("PAY_NO", mLppOfflinePayDtlQryResListDTO.getPayNo());
			listCompSDO.setValue("ADDR", mLppOfflinePayDtlQryResListDTO.getAddr());
			listCompSDO.setValue("COMMUNITY", mLppOfflinePayDtlQryResListDTO.getCommunity());
			listCompSDO.setValue("BUID_NO", mLppOfflinePayDtlQryResListDTO.getBuidNo());
			listCompSDO.setValue("UNIT_NO", mLppOfflinePayDtlQryResListDTO.getUnitNo());
			listCompSDO.setValue("ROOM_NO", mLppOfflinePayDtlQryResListDTO.getRoomNo());
			listCompSDO.setValue("PROJ_NO", mLppOfflinePayDtlQryResListDTO.getProjNo());
			listCompSDO.setValue("PROJ_TP", mLppOfflinePayDtlQryResListDTO.getProjTp());
			listCompSDO.setValue("TOT_AREA", mLppOfflinePayDtlQryResListDTO.getTotArea());
			listCompSDO.setValue("UNIT_PRICE", mLppOfflinePayDtlQryResListDTO.getUnitPrice());
			listCompSDO.setValue("USE_NUM", mLppOfflinePayDtlQryResListDTO.getUseNum());
			listCompSDO.setValue("CERT_TP", mLppOfflinePayDtlQryResListDTO.getCertTp());
			listCompSDO.setValue("CERT_NO", mLppOfflinePayDtlQryResListDTO.getCertNo());
			listCompSDO.setValue("STU_ID", mLppOfflinePayDtlQryResListDTO.getStuId());
			listCompSDO.setValue("STU_CLASS", mLppOfflinePayDtlQryResListDTO.getStuClass());
			listCompSDO.setValue("COLLEGE", mLppOfflinePayDtlQryResListDTO.getCollege());
			listCompSDO.setValue("SCHOOL", mLppOfflinePayDtlQryResListDTO.getSchool());
			listCompSDO.setValue("MAJOR", mLppOfflinePayDtlQryResListDTO.getMajor());
			listCompSDO.setValue("TOT_AMT", mLppOfflinePayDtlQryResListDTO.getTotAmt());
			listCompSDO.setValue("DCT_AMT", mLppOfflinePayDtlQryResListDTO.getDctAmt());
			listCompSDO.setValue("DCT_QTA", mLppOfflinePayDtlQryResListDTO.getDctQta());
			listCompSDO.setValue("PRCTL_AMT", mLppOfflinePayDtlQryResListDTO.getPrctlAmt());
			listCompSDO.setValue("FEE_AMT", mLppOfflinePayDtlQryResListDTO.getFeeAmt());
			listCompSDO.setValue("LATE_FEE_AMT", mLppOfflinePayDtlQryResListDTO.getLateFeeAmt());
			listCompSDO.setValue("RFND_AMT", mLppOfflinePayDtlQryResListDTO.getRfndAmt());
			listCompSDO.setValue("PAY_TP", mLppOfflinePayDtlQryResListDTO.getPayTp());
			listCompSDO.setValue("STR_DATE", mLppOfflinePayDtlQryResListDTO.getStrDate());
			listCompSDO.setValue("END_DATE", mLppOfflinePayDtlQryResListDTO.getEndDate());
			listCompSDO.setValue("TLR_NO", mLppOfflinePayDtlQryResListDTO.getTlrNo());
			listCompSDO.setValue("BRCH", mLppOfflinePayDtlQryResListDTO.getBrch());
			listCompSDO.setValue("PLAT_DATE", mLppOfflinePayDtlQryResListDTO.getPlatDate());
			listCompSDO.setValue("PLAT_SEQ", mLppOfflinePayDtlQryResListDTO.getPlatSeq());
			listCompSDO.setValue("CLR_DATE", mLppOfflinePayDtlQryResListDTO.getClrDate());
			listCompSDO.setValue("CLR_FLG", mLppOfflinePayDtlQryResListDTO.getClrFlg());
			listCompSDO.setValue("RET_CODE", mLppOfflinePayDtlQryResListDTO.getRetCode());
			listCompSDO.setValue("RET_MSG", mLppOfflinePayDtlQryResListDTO.getRetMsg());
			listCompSDO.setValue("CRT_DATE", mLppOfflinePayDtlQryResListDTO.getCrtDate());
			listCompSDO.setValue("RFND_DATE", mLppOfflinePayDtlQryResListDTO.getRfndDate());
			listCompSDO.setValue("GRADE", mLppOfflinePayDtlQryResListDTO.getGrade());
			listCompSDO.setValue("ENROLL_YEAR", mLppOfflinePayDtlQryResListDTO.getEnrollYear());
			listCompSDO.setValue("CAR_NO", mLppOfflinePayDtlQryResListDTO.getCarNo());
			listCompSDO.setValue("RFND_PLAT_SEQ", mLppOfflinePayDtlQryResListDTO.getRfndPlatSeq());
			listCompSDO.setValue("OPER_STAT", mLppOfflinePayDtlQryResListDTO.getOperStat());
		}

	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public long getSuccTotNum() {
		return succTotNum;
	}

	public void setSuccTotNum(long succTotNum) {
		this.succTotNum = succTotNum;
	}

	public double getSuccTotAmt() {
		return succTotAmt;
	}

	public void setSuccTotAmt(double succTotAmt) {
		this.succTotAmt = succTotAmt;
	}

	public long getFailTotNum() {
		return failTotNum;
	}

	public void setFailTotNum(long failTotNum) {
		this.failTotNum = failTotNum;
	}

	public double getFailTotAmt() {
		return failTotAmt;
	}

	public void setFailTotAmt(double failTotAmt) {
		this.failTotAmt = failTotAmt;
	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public long getRecNum() {
		return recNum;
	}

	public void setRecNum(long recNum) {
		this.recNum = recNum;
	}

	public double getTotPrctlAmt() {
		return totPrctlAmt;
	}

	public void setTotPrctlAmt(double totPrctlAmt) {
		this.totPrctlAmt = totPrctlAmt;
	}

	public double getSuccPrctlAmt() {
		return succPrctlAmt;
	}

	public void setSuccPrctlAmt(double succPrctlAmt) {
		this.succPrctlAmt = succPrctlAmt;
	}

	public double getFailPrctlAmt() {
		return failPrctlAmt;
	}

	public void setFailPrctlAmt(double failPrctlAmt) {
		this.failPrctlAmt = failPrctlAmt;
	}

	public List<MLppOfflinePayDtlQryResListDTO> getmLppOfflinePayDtlQryResListDTOList() {
		return mLppOfflinePayDtlQryResListDTOList;
	}

	public void setmLppOfflinePayDtlQryResListDTOList(List<MLppOfflinePayDtlQryResListDTO> mLppOfflinePayDtlQryResListDTOList) {
		this.mLppOfflinePayDtlQryResListDTOList = mLppOfflinePayDtlQryResListDTOList;
	}

	public List<MLppOfflinePayDtlQryResListDTO> getMLppOfflinePayDtlQryResListDTOList() {
		return mLppOfflinePayDtlQryResListDTOList;
	}

	public void setMLppOfflinePayDtlQryResListDTOList(
			List<MLppOfflinePayDtlQryResListDTO> mLppOfflinePayDtlQryResListDTOList) {
		this.mLppOfflinePayDtlQryResListDTOList = mLppOfflinePayDtlQryResListDTOList;
	}

}
