package com.adtec.starring_abf.busi.gpm.pub.day.entity;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : DayClrTabDO_1_00_001<br>
 * 功能说明: 日终参数配置表实体类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月3日 上午15:43:10<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-07-03     梁举仁                        创建<br>
 */

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class DayClrTabDO {
	
	public static final String TAB_TP_NORMAL = "1";//普通表
	public static final String TAB_TP_DIVI = "2";//分区表
	
	private String srcTabName;		//归档数据表名
	private String dstTabName;		//目标数据表名
	private String tabTp     ;		//表类型      
	private String whereExpr ;		//WHERE表达式 
	private String shortRmrk ;		//短备注      
	private String midRmrk   ;		//中备注      
	private String longRmrk  ;		//长备注      
	private String dac       ;		//dac         
	
	public DayClrTabDO() {
		srcTabName		= "";
		dstTabName		= "";
		tabTp   	= "";
		whereExpr   	= "";
		shortRmrk   = "";
		midRmrk   	= "";
		longRmrk   	= "";
		dac   		= "";
	}
	
	/**
	 * 从数据对象T_GPM_DAY_CLR_TAB构造实例
	 * 
	 * @param idx
	 *            数据对象T_GPM_DAY_CLR_TAB的下标
	 */
	public DayClrTabDO(int idx) {
		srcTabName		= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].SRC_TAB_NAME");
		dstTabName		= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].DST_TAB_NAME");
		tabTp   	= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].TAB_TP");
		whereExpr   	= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].WHERE_EXPR");
		shortRmrk   = (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].SHORT_RMRK");
		midRmrk   	= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].MID_RMRK");
		longRmrk   	= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].LONG_RMRK");
		dac   		= (String) ElemUtil.trimElem("T_GPM_DAY_CLR_TAB[" + idx + "].DAC");
	}
	/**
	 * 从实例导出到数据对象T_GPM_DAY_CLR_TAB
	 * 
	 * @param idx
	 *            数据对象T_GPM_DAY_CLR_TAB的下标
	 */
	public void toDataPool(int idx) {
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].SRC_TAB_NAME", CommUtil.trim(srcTabName));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].DST_TAB_NAME", CommUtil.trim(dstTabName));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].TAB_TP", CommUtil.trim(tabTp));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].WHERE_EXPR", CommUtil.trim(whereExpr));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_DAY_CLR_TAB[" + idx + "].DAC", CommUtil.trim(dac));
	}
	
	public String getSrcTabName() {
		return srcTabName;
	}
	public void setSrcTabName(String srcTabName) {
		this.srcTabName = srcTabName;
	}
	public String getDstTabName() {
		return dstTabName;
	}
	public void setDstTabName(String dstTabName) {
		this.dstTabName = dstTabName;
	}
	public String getTabTp() {
		return tabTp;
	}
	public void setTabTp(String tabTp) {
		this.tabTp = tabTp;
	}
	public String getWhereExpr() {
		return whereExpr;
	}
	public void setWhereExpr(String whereExpr) {
		this.whereExpr = whereExpr;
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
		return "DayClrTabDO_1_00_001 [srcTabName=" + srcTabName + ", dstTabName=" + dstTabName + ", tabTp=" + tabTp
				+ ", whereExpr=" + whereExpr + ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk="
				+ longRmrk + ", dac=" + dac + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((dac == null) ? 0 : dac.hashCode());
		result = prime * result + ((dstTabName == null) ? 0 : dstTabName.hashCode());
		result = prime * result + ((longRmrk == null) ? 0 : longRmrk.hashCode());
		result = prime * result + ((midRmrk == null) ? 0 : midRmrk.hashCode());
		result = prime * result + ((shortRmrk == null) ? 0 : shortRmrk.hashCode());
		result = prime * result + ((srcTabName == null) ? 0 : srcTabName.hashCode());
		result = prime * result + ((tabTp == null) ? 0 : tabTp.hashCode());
		result = prime * result + ((whereExpr == null) ? 0 : whereExpr.hashCode());
		return result;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		DayClrTabDO other = (DayClrTabDO) obj;
		if (dac == null) {
			if (other.dac != null)
				return false;
		} else if (!dac.equals(other.dac))
			return false;
		if (dstTabName == null) {
			if (other.dstTabName != null)
				return false;
		} else if (!dstTabName.equals(other.dstTabName))
			return false;
		if (longRmrk == null) {
			if (other.longRmrk != null)
				return false;
		} else if (!longRmrk.equals(other.longRmrk))
			return false;
		if (midRmrk == null) {
			if (other.midRmrk != null)
				return false;
		} else if (!midRmrk.equals(other.midRmrk))
			return false;
		if (shortRmrk == null) {
			if (other.shortRmrk != null)
				return false;
		} else if (!shortRmrk.equals(other.shortRmrk))
			return false;
		if (srcTabName == null) {
			if (other.srcTabName != null)
				return false;
		} else if (!srcTabName.equals(other.srcTabName))
			return false;
		if (tabTp == null) {
			if (other.tabTp != null)
				return false;
		} else if (!tabTp.equals(other.tabTp))
			return false;
		if (whereExpr == null) {
			if (other.whereExpr != null)
				return false;
		} else if (!whereExpr.equals(other.whereExpr))
			return false;
		return true;
	}
}
