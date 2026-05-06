package com.adtec.starring_abf.busi.gpm.pub.seq.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class OutSysSeqDO {
	
	// 是否组合标志 Y-拼接日期 N-不拼接日期
	public static final String COMB_FLG_Y = "Y"; 
	public static final String COMB_FLG_N = "N"; 
	
	private String compNo;
	private String compName;
	private String outSys;
	private String outSubSys;
	private String seqCrtId;
	private String combFlg;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;
	
	public OutSysSeqDO()
	{
		compNo= "";
		compName= "";
		outSys= "";
		outSubSys= "";
		seqCrtId= "";
		combFlg="";
		shortRmrk= "";
		midRmrk= "";
		longRmrk= "";
		dac= "";
	}
	
	/**
	 * 从数据库表数据对象构造实例
	 * @param idx
	 */
	public OutSysSeqDO(int idx)
	{
		compNo=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].COMP_NO");
		compName=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].COMP_NAME");
		outSys=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].OUT_SYS");
		outSubSys=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].OUT_SUB_SYS");
		seqCrtId=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].SEQ_CRT_ID");
		combFlg=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].COMB_FLG");
		shortRmrk=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].SHORT_RMRK");
		midRmrk=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].MID_RMRK");
		longRmrk=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].LONG_RMRK");
		dac=(String)ElemUtil.trimElem("T_GPM_OUT_SYS_SEQ["+idx+"].DAC");
	}
	

	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx)
	{
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].COMP_NO",    CommUtil.trim(compNo));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].COMP_NAME",  CommUtil.trim(compName));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].OUT_SYS",    CommUtil.trim(outSys));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].OUT_SUB_SYS",CommUtil.trim(outSubSys));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].SEQ_CRT_ID", CommUtil.trim(seqCrtId));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].COMB_FLG", CommUtil.trim(combFlg));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].MID_RMRK",   CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].LONG_RMRK",  CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_OUT_SYS_SEQ["+idx+"].DAC",        CommUtil.trim(dac));
	}

	public String getCompNo() {
		return compNo;
	}

	public void setCompNo(String compNo) {
		this.compNo = compNo;
	}

	public String getCompName() {
		return compName;
	}

	public void setCompName(String compName) {
		this.compName = compName;
	}

	public String getOutSys() {
		return outSys;
	}

	public void setOutSys(String outSys) {
		this.outSys = outSys;
	}

	public String getOutSubSys() {
		return outSubSys;
	}

	public void setOutSubSys(String outSubSys) {
		this.outSubSys = outSubSys;
	}

	public String getSeqCrtId() {
		return seqCrtId;
	}

	public void setSeqCrtId(String seqCrtId) {
		this.seqCrtId = seqCrtId;
	}

	
	public String getCombFlg() {
		return combFlg;
	}

	public void setCombFlg(String combFlg) {
		this.combFlg = combFlg;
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

	public String getDac() {
		return dac;
	}

	public void setDac(String dac) {
		this.dac = dac;
	}

	@Override
	public String toString() {
		return "OutSysSeqDO_1_00_001 [compNo=" + compNo + ", compName=" + compName + ", outSys=" + outSys
				+ ", outSubSys=" + outSubSys + ", seqCrtId=" + seqCrtId + ", combFlg=" + combFlg + ", shortRmrk="
				+ shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}

}
