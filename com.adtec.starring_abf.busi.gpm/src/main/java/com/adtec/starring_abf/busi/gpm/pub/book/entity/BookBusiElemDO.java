package com.adtec.starring_abf.busi.gpm.pub.book.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : BookBusiElemDO_1_00_001<br>
 * 功能说明: 登记簿业务要素表DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月16日 下午20:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180716 		梁举仁	          创建
 */

public class BookBusiElemDO {

	private String platDate;
	private String platSeq;
	private String elemKey;
	private String elemName;
	private String elemKv;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;
	
	public BookBusiElemDO(){
		platDate = "";
		platSeq = "";
		elemKey = "";
		elemName = "";
		elemKv = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}
	
	/**
	 * 从数据库表数据对象构造实例
	 * @param idx
	 */
	public BookBusiElemDO(int idx){
		platDate=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].PLAT_DATE");
		platSeq=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].PLAT_SEQ");
		elemKey=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].ELEM_KEY");
		elemName=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].ELEM_NAME");
		elemKv=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].ELEM_KV");
		shortRmrk=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].SHORT_RMRK");
		midRmrk=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].MID_RMRK");
		longRmrk=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].LONG_RMRK");
		dac=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM["+idx+"].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx){
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].PLAT_DATE",CommUtil.trim(platDate));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].PLAT_SEQ",CommUtil.trim(platSeq));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].ELEM_KEY",CommUtil.trim(elemKey));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].ELEM_NAME",CommUtil.trim(elemName));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].ELEM_KV",CommUtil.trim(elemKv));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].SHORT_RMRK",CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].MID_RMRK",CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].LONG_RMRK",CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM["+idx+"].DAC",CommUtil.trim(dac));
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

	public String getElemKey() {
		return elemKey;
	}

	public void setElemKey(String elemKey) {
		this.elemKey = elemKey;
	}

	public String getElemName() {
		return elemName;
	}

	public void setElemName(String elemName) {
		this.elemName = elemName;
	}

	public String getElemKv() {
		return elemKv;
	}

	public void setElemKv(String elemKv) {
		this.elemKv = elemKv;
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
		return "BookBusiElemDO_1_00_001 [platDate=" + platDate + ", platSeq=" + platSeq + ", elemKey=" + elemKey
				+ ", elemName=" + elemName + ", elemKv=" + elemKv + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk
				+ ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}
}
