package com.adtec.starring_abf.busi.gpm.pub.book.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : BookBusiElemConfDO_1_00_001<br>
 * 功能说明: 登记簿业务要素提取配置表DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月16日 下午20:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                           修改人员          	修改说明 <br>
 * ==========      =======    ===========================================<br>
 * 20180716 		梁举仁	          创建
 */

public class BookBusiElemConfDO {
	
	public static final String IS_CHECK_NULL_Y = "Y";
	public static final String IS_CHECK_NULL_N = "N";
	
	public static final String REQ_FLAG_Q = "Q";
	public static final String RES_FLAG_S = "S";

	private String busiNo;
	private String busiName;
	private String tranCode;
	private String elemKey;
	private String elemName;
	private String recvSndFlg;
	private String flg;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;
	
	public BookBusiElemConfDO(){
		
		busiNo = "";     
		busiName = "";   
		tranCode = "";   
		elemKey = "";    
		elemName = "";
		recvSndFlg = "";
		flg = "";
		shortRmrk = "";  
		midRmrk = "";    
		longRmrk = "";   
		dac = "";        

	}
	
	/**
	 * 从数据库表数据对象构造实例
	 * @param idx
	 */
	public BookBusiElemConfDO(int idx){
		busiNo=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].BUSI_NO");
		busiName=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].BUSI_NAME");
		tranCode=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].TRAN_CODE");
		elemKey=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].ELEM_KEY");
		elemName=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].ELEM_NAME");
		recvSndFlg = (String) ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF[" + idx + "].RECV_SND_FLG");
		flg=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].FLG");
		shortRmrk=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].SHORT_RMRK");
		midRmrk=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].MID_RMRK");
		longRmrk=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].LONG_RMRK");
		dac=(String)ElemUtil.trimElem("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx){
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].BUSI_NO",CommUtil.trim(busiNo));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].BUSI_NAME",CommUtil.trim(busiName));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].TRAN_CODE",CommUtil.trim(tranCode));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].ELEM_KEY",CommUtil.trim(elemKey));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].ELEM_NAME",CommUtil.trim(elemName));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF[" + idx + "].RECV_SND_FLG", CommUtil.trim(recvSndFlg));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].FLG",CommUtil.trim(flg));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].SHORT_RMRK",CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].MID_RMRK",CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].LONG_RMRK",CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_BOOK_BUSI_ELEM_CONF["+idx+"].DAC",CommUtil.trim(dac));
	}

	public String getRecvSndFlg() {
		return recvSndFlg;
	}

	public void setRecvSndFlg(String recvSndFlg) {
		this.recvSndFlg = recvSndFlg;
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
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

	public String getTranCode() {
		return tranCode;
	}

	public void setTranCode(String tranCode) {
		this.tranCode = tranCode;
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
		return "BookBusiElemConfDO_1_00_001 [busiNo=" + busiNo + ", busiName=" + busiName + ", tranCode=" + tranCode
				+ ", elemKey=" + elemKey + ", elemName=" + elemName + ", recvSndFlg=" + recvSndFlg + ", flg=" + flg
				+ ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}
	
}
