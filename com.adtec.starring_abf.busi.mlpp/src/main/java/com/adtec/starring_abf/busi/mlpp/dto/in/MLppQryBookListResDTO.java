package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class MLppQryBookListResDTO {

	private long totNum;// 总数量
	private double totAmt;// 总金额
	private double dctAmt;// 优惠金额
	private long succTotNum;// 成功总数量
	private double succTotAmt;// 成功总金额
	private long failTotNum;// 失败的总数量
	private double failTotAmt;// 失败总金额
	private long revsTotNum;// 冲正总数量
	private double revsTotAmt;// 冲正总金额
	private long waitTotNum;//待清算笔数
	private double waitTotAmt;//待清算金额
	


	

	private List<MLppQryBookListResBookListDTO> mLppQryBookListResBookListDTOList = new ArrayList<MLppQryBookListResBookListDTO>();// 优惠列表

	public void toDataPool() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO body = ElemUtil.getRootSDO(outElemName);

		body.setValue("TOT_NUM", totNum);
		body.setValue("TOT_AMT", totAmt);
		body.setValue("DCT_AMT", dctAmt);
		body.setValue("SUCC_TOT_NUM", succTotNum);
		body.setValue("SUCC_TOT_AMT", succTotAmt);
		body.setValue("FAIL_TOT_NUM", failTotNum);
		body.setValue("FAIL_TOT_AMT", failTotAmt);
		body.setValue("REVS_TOT_NUM", revsTotNum);
		body.setValue("REVS_TOT_AMT", revsTotAmt);
		body.setValue("WAIT_CLR_NUM", waitTotNum);
		body.setValue("WAIT_CLR_AMT", waitTotAmt);

		for (int bookList = 0; bookList < mLppQryBookListResBookListDTOList.size(); bookList++) {
			MLppQryBookListResBookListDTO mLppQryBookListResBookListDTO = mLppQryBookListResBookListDTOList
					.get(bookList);
			CompSDO bookListCompSDO = (CompSDO) body.getValue("BOOK_LIST", bookList);

			bookListCompSDO.setValue("PLAT_DATE", mLppQryBookListResBookListDTO.getPlatDate());
			bookListCompSDO.setValue("PLAT_SEQ", mLppQryBookListResBookListDTO.getPlatSeq());
			bookListCompSDO.setValue("REQ_DATE", mLppQryBookListResBookListDTO.getReqDate());
			bookListCompSDO.setValue("REQ_SEQ", mLppQryBookListResBookListDTO.getReqSeq());
			bookListCompSDO.setValue("REQ_TIME", mLppQryBookListResBookListDTO.getReqTime());
			bookListCompSDO.setValue("RESP_DATE", mLppQryBookListResBookListDTO.getRespDate());
			bookListCompSDO.setValue("RESP_SEQ", mLppQryBookListResBookListDTO.getRespSeq());
			bookListCompSDO.setValue("TRAN_TP", mLppQryBookListResBookListDTO.getTranTp());
			bookListCompSDO.setValue("TRAN_CODE", mLppQryBookListResBookListDTO.getTranCode());
			bookListCompSDO.setValue("TRAN_STAT", mLppQryBookListResBookListDTO.getTranStat());
			bookListCompSDO.setValue("DCT_FLG", mLppQryBookListResBookListDTO.getDctFlg());
			bookListCompSDO.setValue("DCT_DATE", mLppQryBookListResBookListDTO.getDctDate());
			bookListCompSDO.setValue("DCT_SEQ", mLppQryBookListResBookListDTO.getDctSeq());
			bookListCompSDO.setValue("DCT_STAT", mLppQryBookListResBookListDTO.getDctStat());
			bookListCompSDO.setValue("HOST_DATE", mLppQryBookListResBookListDTO.getHostDate());
			bookListCompSDO.setValue("HOST_SEQ", mLppQryBookListResBookListDTO.getHostSeq());
			bookListCompSDO.setValue("HOST_STAT", mLppQryBookListResBookListDTO.getHostStat());
			bookListCompSDO.setValue("OTH_DATE", mLppQryBookListResBookListDTO.getOthDate());
			bookListCompSDO.setValue("OTH_SEQ", mLppQryBookListResBookListDTO.getOthSeq());
			bookListCompSDO.setValue("OTH_STAT", mLppQryBookListResBookListDTO.getOthStat());
			bookListCompSDO.setValue("CHNL_NO", mLppQryBookListResBookListDTO.getChnlNo());
			bookListCompSDO.setValue("LEGA_NO", mLppQryBookListResBookListDTO.getLegaNo());
			bookListCompSDO.setValue("BUSI_NO", mLppQryBookListResBookListDTO.getBusiNo());
			bookListCompSDO.setValue("BUSI_NAME", mLppQryBookListResBookListDTO.getBusiName());
			bookListCompSDO.setValue("ENTR_NO", mLppQryBookListResBookListDTO.getEntrNo());
			bookListCompSDO.setValue("ENTR_NAME", mLppQryBookListResBookListDTO.getEntrName());
			bookListCompSDO.setValue("TERM_NO", mLppQryBookListResBookListDTO.getTermNo());
			bookListCompSDO.setValue("TLR_NO", mLppQryBookListResBookListDTO.getTlrNo());
			bookListCompSDO.setValue("BRCH", mLppQryBookListResBookListDTO.getBrch());
			bookListCompSDO.setValue("OPEN_CUST_BRCH", mLppQryBookListResBookListDTO.getOpenCustBrch());
			bookListCompSDO.setValue("AUTH_TLR_NO", mLppQryBookListResBookListDTO.getAuthTlrNo());
			bookListCompSDO.setValue("AUTH_BRCH", mLppQryBookListResBookListDTO.getAuthBrch());
			bookListCompSDO.setValue("INSPT_TLR_NO", mLppQryBookListResBookListDTO.getInsptTlrNo());
			bookListCompSDO.setValue("INSPT_BRCH", mLppQryBookListResBookListDTO.getInsptBrch());
			bookListCompSDO.setValue("RECV_SND_FLG", mLppQryBookListResBookListDTO.getRecvSndFlg());
			bookListCompSDO.setValue("RET_CODE", mLppQryBookListResBookListDTO.getRetCode());
			bookListCompSDO.setValue("RET_MSG", mLppQryBookListResBookListDTO.getRetMsg());
			bookListCompSDO.setValue("AMT", mLppQryBookListResBookListDTO.getAmt());
			bookListCompSDO.setValue("LATE_FEE_AMT", mLppQryBookListResBookListDTO.getLateFeeAmt());
			bookListCompSDO.setValue("FEE_AMT", mLppQryBookListResBookListDTO.getFeeAmt());
			bookListCompSDO.setValue("DCT_AMT", mLppQryBookListResBookListDTO.getDctAmt());
			bookListCompSDO.setValue("TOT_AMT", mLppQryBookListResBookListDTO.getTotAmt());
			bookListCompSDO.setValue("PRCTL_AMT", mLppQryBookListResBookListDTO.getPrctlAmt());
			bookListCompSDO.setValue("RFND_STAT", mLppQryBookListResBookListDTO.getRfndStat());
			bookListCompSDO.setValue("RFND_AMT", mLppQryBookListResBookListDTO.getRfndAmt());
			bookListCompSDO.setValue("PAY_TP", mLppQryBookListResBookListDTO.getPayTp());
			bookListCompSDO.setValue("CURR", mLppQryBookListResBookListDTO.getCurr());
			bookListCompSDO.setValue("CASH_REM_FLG", mLppQryBookListResBookListDTO.getCashRemFlg());
			bookListCompSDO.setValue("PAY_ACCT", mLppQryBookListResBookListDTO.getPayAcct());
			bookListCompSDO.setValue("PAY_ACCT_NAME", mLppQryBookListResBookListDTO.getPayAcctName());
			bookListCompSDO.setValue("PAYEE_ACCT", mLppQryBookListResBookListDTO.getPayeeAcct());
			bookListCompSDO.setValue("PAYEE_ACCT_NAME", mLppQryBookListResBookListDTO.getPayeeAcctName());
			bookListCompSDO.setValue("WDR_METH", mLppQryBookListResBookListDTO.getWdrMeth());
			bookListCompSDO.setValue("VCH_TP", mLppQryBookListResBookListDTO.getVchTp());
			bookListCompSDO.setValue("VCH_NO", mLppQryBookListResBookListDTO.getVchNo());
			bookListCompSDO.setValue("VCH_DATE", mLppQryBookListResBookListDTO.getVchDate());
			bookListCompSDO.setValue("CERT_TP", mLppQryBookListResBookListDTO.getCertTp());
			bookListCompSDO.setValue("CERT_NO", mLppQryBookListResBookListDTO.getCertNo());
			bookListCompSDO.setValue("SUM_CODE", mLppQryBookListResBookListDTO.getSumCode());
			bookListCompSDO.setValue("SUM_DESC", mLppQryBookListResBookListDTO.getSumDesc());
			bookListCompSDO.setValue("PRT_STAT", mLppQryBookListResBookListDTO.getPrtStat());
			bookListCompSDO.setValue("PAY_NO", mLppQryBookListResBookListDTO.getPayNo());
			bookListCompSDO.setValue("NAME", mLppQryBookListResBookListDTO.getName());
			bookListCompSDO.setValue("OWE_MONTH", mLppQryBookListResBookListDTO.getOweMonth());
			bookListCompSDO.setValue("ADDR", mLppQryBookListResBookListDTO.getAddr());
			bookListCompSDO.setValue("CTCT_PHONE_NO", mLppQryBookListResBookListDTO.getCtctPhoneNo());
			bookListCompSDO.setValue("BILL_NO", mLppQryBookListResBookListDTO.getBillNo());
			bookListCompSDO.setValue("PAY_DATE", mLppQryBookListResBookListDTO.getPayDate());
			bookListCompSDO.setValue("MSG_CLOB", mLppQryBookListResBookListDTO.getMsgClob());
			bookListCompSDO.setValue("AUTO_FLG", mLppQryBookListResBookListDTO.getAutoFlg());
			bookListCompSDO.setValue("CUST_NO",mLppQryBookListResBookListDTO.getCustNo());
			bookListCompSDO.setValue("STU_ID",mLppQryBookListResBookListDTO.getStuId());
			bookListCompSDO.setValue("STU_CLASS",mLppQryBookListResBookListDTO.getStuClass());

			List<MLppQryBookListResBookListDctListDTO> mLppQryBookListResBookListDctListDTOList = mLppQryBookListResBookListDTO
					.getMLppQryBookListResBookListDctListDTOList();
			for (int bookListDctList = 0; bookListDctList < mLppQryBookListResBookListDctListDTOList
					.size(); bookListDctList++) {
				MLppQryBookListResBookListDctListDTO mLppQryBookListResBookListDctListDTO = mLppQryBookListResBookListDctListDTOList
						.get(bookListDctList);
				CompSDO bookListDctListCompSDO = (CompSDO) bookListCompSDO.getValue("DCT_LIST", bookListDctList);

				bookListDctListCompSDO.setValue("DCT_ID", mLppQryBookListResBookListDctListDTO.getDctId());
				bookListDctListCompSDO.setValue("DCT_NAME", mLppQryBookListResBookListDctListDTO.getDctName());
				bookListDctListCompSDO.setValue("DCT_TP", mLppQryBookListResBookListDctListDTO.getDctTp());
				bookListDctListCompSDO.setValue("DCT_SUB_TP", mLppQryBookListResBookListDctListDTO.getDctSubTp());
				bookListDctListCompSDO.setValue("DCT_QTA", mLppQryBookListResBookListDctListDTO.getDctQta());
				bookListDctListCompSDO.setValue("DCT_AMT", mLppQryBookListResBookListDctListDTO.getDctAmt());

			}

			List<MLppQryBookListResBookListSubListDTO> MLppQryBookListResBookListSubListDTOList = mLppQryBookListResBookListDTO
					.getMLppQryBookListResBookListSubListDTOList();
			for (int i = 0; i < MLppQryBookListResBookListSubListDTOList
					.size(); i++) {
				MLppQryBookListResBookListSubListDTO MLppQryBookListResBookListSubListDTO = MLppQryBookListResBookListSubListDTOList
						.get(i);
				CompSDO bookListSubListCompSDO = (CompSDO) bookListCompSDO.getValue("SUB_LIST", i);

				bookListSubListCompSDO.setValue("SUB_SER", MLppQryBookListResBookListSubListDTO.getSubSer());
				bookListSubListCompSDO.setValue("PROJ_NAME", MLppQryBookListResBookListSubListDTO.getProjName());
				bookListSubListCompSDO.setValue("OWE_MONTH", MLppQryBookListResBookListSubListDTO.getOweMonth());
				bookListSubListCompSDO.setValue("TOT_AMT", MLppQryBookListResBookListSubListDTO.getTotAmt());
				bookListSubListCompSDO.setValue("DCT_AMT", MLppQryBookListResBookListSubListDTO.getDctAmt());
			}

		}

	}

	public long getTotNum() {
		return totNum;
	}

	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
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

	public long getRevsTotNum() {
		return revsTotNum;
	}

	public void setRevsTotNum(long revsTotNum) {
		this.revsTotNum = revsTotNum;
	}

	public double getRevsTotAmt() {
		return revsTotAmt;
	}

	public void setRevsTotAmt(double revsTotAmt) {
		this.revsTotAmt = revsTotAmt;
	}
	
	public long getWaitTotNum() {
		return waitTotNum;
	}

	public void setWaitTotNum(long waitTotNum) {
		this.waitTotNum = waitTotNum;
	}

	public double getWaitTotAmt() {
		return waitTotAmt;
	}

	public void setWaitTotAmt(double waitTotAmt) {
		this.waitTotAmt = waitTotAmt;
	}

	public List<MLppQryBookListResBookListDTO> getMLppQryBookListResBookListDTOList() {
		return mLppQryBookListResBookListDTOList;
	}

	public void setMLppQryBookListResBookListDTOList(
			List<MLppQryBookListResBookListDTO> mLppQryBookListResBookListDTOList) {
		this.mLppQryBookListResBookListDTOList = mLppQryBookListResBookListDTOList;
	}

}
