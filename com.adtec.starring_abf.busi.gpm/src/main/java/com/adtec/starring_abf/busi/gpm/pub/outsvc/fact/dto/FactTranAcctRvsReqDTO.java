package com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.dto;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FactTranAcctRvsReqDTO {

	private String origTranDate;
	private String origTranSeq;
	private String sumDesc;
	private String origChnlNo;
	private String entrNo;
	private String busiNo;
	
	public void toDataPool() {
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
                                PoolOperate.LOGIC,
                                dtaInfo.getSvcName());
        
        String inElemName = svcLogic.getInElemName()+"[0].FACTTRANACCTRVS_REQ";
		        
        ElemUtil.put(inElemName+"[0].ORIG_TRAN_DATE",this.getOrigTranDate());
        ElemUtil.put(inElemName+"[0].ORIG_TRAN_SEQ",this.getOrigTranSeq());
        ElemUtil.put(inElemName+"[0].SUM_DESC",this.getSumDesc());
        ElemUtil.put(inElemName+"[0].ORIG_CHNL_NO",this.getOrigChnlNo());
        
	}

	/**
	 * @return entrNo
	 */
	public String getEntrNo() {
		return entrNo;
	}

	/**
	 * @param entrNo 要设置的 entrNo
	 */
	public void setEntrNo(String entrNo) {
		this.entrNo = entrNo;
	}

	/**
	 * @return busiNo
	 */
	public String getBusiNo() {
		return busiNo;
	}

	/**
	 * @param busiNo 要设置的 busiNo
	 */
	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getOrigTranDate() {
		return origTranDate;
	}

	public void setOrigTranDate(String origTranDate) {
		this.origTranDate = origTranDate;
	}

	public String getOrigTranSeq() {
		return origTranSeq;
	}

	public void setOrigTranSeq(String origTranSeq) {
		this.origTranSeq = origTranSeq;
	}

	public String getSumDesc() {
		return sumDesc;
	}

	public void setSumDesc(String sumDesc) {
		this.sumDesc = sumDesc;
	}

	public String getOrigChnlNo() {
		return origChnlNo;
	}

	public void setOrigChnlNo(String origChnlNo) {
		this.origChnlNo = origChnlNo;
	}

	@Override
	public String toString() {
		return "FactTranAcctRvsReqDTO_1_00_001 [origTranDate=" + origTranDate + ", origTranSeq=" + origTranSeq
				+ ", sumDesc=" + sumDesc + "]";
	}
}
