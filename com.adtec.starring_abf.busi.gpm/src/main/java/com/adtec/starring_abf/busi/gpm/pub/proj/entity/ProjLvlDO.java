package com.adtec.starring_abf.busi.gpm.pub.proj.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ProjLvl_1_00_001<br>
 * 功能说明: 缴费项层级表DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月27日 下午19:23:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180627		   杨晨		 创建
 */

public class ProjLvlDO {
	
	private String busiNo;
	private String busiName;
	private long lvlSer;
	private String lvlName;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;

	public ProjLvlDO(){
		busiNo = "";
		busiName = "";
		lvlSer = 0;
		lvlName = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}
	
	/**
	 * 从数据对象T_GPM_PROJ_LVL构造实例
	 * @param idx 数据对象T_GPM_PROJ_LVL的下标         
	 */
	public ProjLvlDO(int idx) {
		busiNo = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].BUSI_NAME");
		lvlSer = (long) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].LVL_SER");
		lvlName = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].LVL_NAME");
		shortRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem("T_GPM_PROJ_LVL[" + idx + "].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx){
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].BUSI_NO", CommUtil.trim(busiNo)); 
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].LVL_SER", lvlSer);
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].LVL_NAME", CommUtil.trim(lvlName));
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_PROJ_LVL["+idx+"].DAC", CommUtil.trim(dac));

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

	public long getLvlSer() {
		return lvlSer;
	}

	public void setLvlSer(long lvlSer) {
		this.lvlSer = lvlSer;
	}

	public String getLvlName() {
		return lvlName;
	}

	public void setLvlName(String lvlName) {
		this.lvlName = lvlName;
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
		return "ProjLvlDO_1_00_001 [busiNo=" + busiNo + ", busiName=" + busiName + ", lvlSer=" + lvlSer + ", lvlName="
				+ lvlName + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac="
				+ dac + "]";
	}
}
