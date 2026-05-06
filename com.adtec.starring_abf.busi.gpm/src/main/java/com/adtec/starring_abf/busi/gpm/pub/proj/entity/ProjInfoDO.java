package com.adtec.starring_abf.busi.gpm.pub.proj.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ProjInfoDO_1_00_001<br>
 * 功能说明: 缴费项目信息表DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月27日 下午18:56:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180627		   杨晨		 创建
 */

public class ProjInfoDO {

	//增改标识
	public static final String FLAG_ADD = "0"; // 新增
	public static final String FLAG_MID = "1"; // 修改
	
	private String busiNo;
	private String busiName;
	private long   lvlNum;
	private String regBrch;
	private String regTlrNo;
	private String regDt;
	private String modBrch;
	private String modTlrNo;
	private String modDt;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;
	private String flag;
	
	public ProjInfoDO(){
		busiNo = "";
		busiName = "";
		lvlNum = 0;
		regBrch = "";
		regTlrNo = "";
		regDt = "";
		modBrch = "";
		modTlrNo = "";
		modDt = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac  = "";   
		flag="";
	}

	/**
	 * 从数据对象T_GPM_PROJ_INFO构造实例
	 * @param idx 数据对象T_GPM_PROJ_INFO的下标         
	 */
	public ProjInfoDO(int idx) {
		busiNo = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].BUSI_NAME");
		lvlNum = (long) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].LVL_NUM");
		regBrch = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].REG_BRCH");
		regTlrNo = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].REG_TLR_NO");
		regDt = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].REG_DT");
		modBrch = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].MOD_BRCH");
		modTlrNo = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].MOD_TLR_NO");
		modDt = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].MOD_DT");
		shortRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem("T_GPM_PROJ_INFO[" + idx + "].DAC");

	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx){
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].BUSI_NO", CommUtil.trim(busiNo));    
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].LVL_NUM", lvlNum);
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].REG_BRCH", CommUtil.trim(regBrch));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].REG_TLR_NO", CommUtil.trim(regTlrNo));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].REG_DT", CommUtil.trim(regDt));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].MOD_BRCH", CommUtil.trim(modBrch));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].MOD_TLR_NO", CommUtil.trim(modTlrNo));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].MOD_DT", CommUtil.trim(modDt));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_PROJ_INFO["+idx+"].DAC", CommUtil.trim(dac));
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

	public long getLvlNum() {
		return lvlNum;
	}

	public void setLvlNum(long lvlNum) {
		this.lvlNum = lvlNum;
	}

	public String getRegBrch() {
		return regBrch;
	}

	public void setRegBrch(String regBrch) {
		this.regBrch = regBrch;
	}

	public String getRegTlrNo() {
		return regTlrNo;
	}

	public void setRegTlrNo(String regTlrNo) {
		this.regTlrNo = regTlrNo;
	}

	public String getRegDt() {
		return regDt;
	}

	public void setRegDt(String regDt) {
		this.regDt = regDt;
	}

	public String getModBrch() {
		return modBrch;
	}

	public void setModBrch(String modBrch) {
		this.modBrch = modBrch;
	}

	public String getModTlrNo() {
		return modTlrNo;
	}

	public void setModTlrNo(String modTlrNo) {
		this.modTlrNo = modTlrNo;
	}

	public String getModDt() {
		return modDt;
	}

	public void setModDt(String modDt) {
		this.modDt = modDt;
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

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	@Override
	public String toString() {
		return "ProjInfoDO_1_00_001 [busiNo=" + busiNo + ", busiName=" + busiName + ", lvlNum=" + lvlNum + ", regBrch="
				+ regBrch + ", regTlrNo=" + regTlrNo + ", regDt=" + regDt + ", modBrch=" + modBrch + ", modTlrNo="
				+ modTlrNo + ", modDt=" + modDt + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk="
				+ longRmrk + ", dac=" + dac + ", flag=" + flag + "]";
	}


}
