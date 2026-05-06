package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import java.util.List;

import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmChkGetInfoResDTO {

	private String dataSrcCode; // 对账周期
	private String fileSetSeq; // 对账日期
	private String rsltFileSetSeq; // 动作编号
	private List<String> list;

	public void toDataPool() {
		
		//赋值返回报文
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
				PoolOperate.LOGIC, dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		
		ElemUtil.put(outElemName + "[0].DATA_SRC_CODE", this.getDataSrcCode());
		ElemUtil.put(outElemName + "[0].CHK_FILE_SET_SEQ", this.getFileSetSeq());
		ElemUtil.put(outElemName + "[0].BOOK_FILE_SET_SEQ", this.getRsltFileSetSeq());
		for (int i=0; i<list.size(); i++) {
			ElemUtil.put(outElemName+"[0].LIST["+i+"].CHK_NO", list.get(i));
		}
	}

	/**
	 * @return list
	 */
	public List<String> getList() {
		return list;
	}

	/**
	 * @param list 要设置的 list
	 */
	public void setList(List<String> list) {
		this.list = list;
	}

	public String getDataSrcCode() {
		return dataSrcCode;
	}

	public void setDataSrcCode(String dataSrcCode) {
		this.dataSrcCode = dataSrcCode;
	}

	public String getFileSetSeq() {
		return fileSetSeq;
	}

	public void setFileSetSeq(String fileSetSeq) {
		this.fileSetSeq = fileSetSeq;
	}

	public String getRsltFileSetSeq() {
		return rsltFileSetSeq;
	}

	public void setRsltFileSetSeq(String rsltFileSetSeq) {
		this.rsltFileSetSeq = rsltFileSetSeq;
	}

}
