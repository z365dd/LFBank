package com.adtec.starring_abf.busi.gpm.pub.day.entity;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : DayCtrDO_1_00_001<br>
 * 功能说明: 日终处理步骤表实体类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年7月3日 上午11:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-07-03     梁举仁                        创建<br>
 */

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class DayCtrDO {
	
	/*处理状态列表*/
	public static final String PROC_STAT_INIT = "I";  //I-初始状态
	public static final String PROC_STAT_ING = "P";  //P-正在处理
	public static final String PROC_STAT_SUCCESS = "Y";  //Y-处理成功
	public static final String PROC_STAT_FAIL = "N";  //N-处理失败
	public static final String PROC_STAT_WAIT = "R";  //R-待处理
	/*通知状态列表*/
	public static final String NOTE_STAT_WAIT = "R";  //R-待处理
	public static final String NOTE_STAT_ING = "P";  //P-通知中
	public static final String NOTE_STAT_SUCCESS = "Y";  //Y-已通知
	/*标志 : Y-有效,N-无效*/
	public static final String FLAG_ENABLE = "Y";  //R-待处理
	public static final String FLAG_DISABLE = "N";  //P-通知中
	
	
	private String clrDate  ;		//日终日期    
	private String stepNo   ;		//步骤号      
	private String stepName ;		//步骤名称    
	private String procStat ;		//状态        
	private String noteStat ;		//通知标志    
	private String retMsg   ;		//错误信息    
	private String strDate  ;		//执行开始日期
	private String strTime  ;		//执行开始时间
	private String endDate  ;		//执行结束日期
	private String endTime  ;		//执行结束时间
	private String Flg      ;		//有效标志    
	private String shortRmrk;		//短备注      
	private String midRmrk  ;		//中备注      
	private String longRmrk ;		//长备注      
	private String dac      ;		//dac         
	
	public DayCtrDO() {
		clrDate		= "";
		stepNo		= "";
		stepName   	= "";
		procStat   	= "";
		noteStat   	= "";
		retMsg		= "";
		strDate		= "";
		strTime   	= "";
		endDate   	= "";
		endTime   	= "";
		Flg   		= "";
		shortRmrk   = "";
		midRmrk   	= "";
		longRmrk   	= "";
		dac   		= "";
	}
	
	/**
	 * 从数据对象T_GPM_DAY_CTR构造实例
	 * 
	 * @param idx
	 *            数据对象T_GPM_DAY_CTR的下标
	 */
	public DayCtrDO(int idx) {
		clrDate		= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].CLR_DATE");
		stepNo		= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].STEP_NO");
		stepName   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].STEP_NAME");
		procStat   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].PROC_STAT");
		noteStat   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].NOTE_STAT");
		retMsg		= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].RET_MSG");
		strDate		= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].STR_DATE");
		strTime   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].STR_TIME");
		endDate   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].END_DATE");
		endTime   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].END_TIME");
		Flg   		= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].FLG");
		shortRmrk   = (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].SHORT_RMRK");
		midRmrk   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].MID_RMRK");
		longRmrk   	= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].LONG_RMRK");
		dac   		= (String) ElemUtil.trimElem("T_GPM_DAY_CTR[" + idx + "].DAC");
	}
	/**
	 * 从实例导出到数据对象T_GPM_DAY_CTR
	 * 
	 * @param idx
	 *            数据对象T_GPM_DAY_CTR的下标
	 */
	public void toDataPool(int idx) {
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].STEP_NO", CommUtil.trim(stepNo));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].STEP_NAME", CommUtil.trim(stepName));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].PROC_STAT", CommUtil.trim(procStat));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].NOTE_STAT", CommUtil.trim(noteStat));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].STR_DATE", CommUtil.trim(strDate));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].STR_TIME", CommUtil.trim(strTime));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].END_DATE", CommUtil.trim(endDate));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].END_TIME", CommUtil.trim(endTime));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].FLG", CommUtil.trim(Flg));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_DAY_CTR[" + idx + "].DAC", CommUtil.trim(dac));
	}
	
	public String getDate() {
		return clrDate;
	}
	public void setDate(String clrDate) {
		this.clrDate = clrDate;
	}
	public String getStepNo() {
		return stepNo;
	}
	public void setStepNo(String stepNo) {
		this.stepNo = stepNo;
	}
	public String getStepName() {
		return stepName;
	}
	public void setStepName(String stepName) {
		this.stepName = stepName;
	}
	public String getProcStat() {
		return procStat;
	}
	public void setProcStat(String procStat) {
		this.procStat = procStat;
	}
	public String getNoteStat() {
		return noteStat;
	}
	public void setNoteStat(String noteStat) {
		this.noteStat = noteStat;
	}
	public String getRetMsg() {
		return retMsg;
	}
	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}
	public String getStrDate() {
		return strDate;
	}
	public void setStrDate(String strDate) {
		this.strDate = strDate;
	}
	public String getStrTime() {
		return strTime;
	}
	public void setStrTime(String strTime) {
		this.strTime = strTime;
	}
	public String getEndDate() {
		return endDate;
	}
	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}
	public String getEndTime() {
		return endTime;
	}
	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}
	public String getFlg() {
		return Flg;
	}
	public void setFlg(String flg) {
		Flg = flg;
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
		return "DayCtrDO_1_00_001 [clrDate=" + clrDate + ", stepNo=" + stepNo + ", stepName=" + stepName + ", procStat="
				+ procStat + ", noteStat=" + noteStat + ", retMsg=" + retMsg + ", strDate=" + strDate + ", strTime="
				+ strTime + ", endDate=" + endDate + ", endTime=" + endTime + ", Flg=" + Flg + ", shortRmrk="
				+ shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((Flg == null) ? 0 : Flg.hashCode());
		result = prime * result + ((dac == null) ? 0 : dac.hashCode());
		result = prime * result + ((clrDate == null) ? 0 : clrDate.hashCode());
		result = prime * result + ((endDate == null) ? 0 : endDate.hashCode());
		result = prime * result + ((endTime == null) ? 0 : endTime.hashCode());
		result = prime * result + ((longRmrk == null) ? 0 : longRmrk.hashCode());
		result = prime * result + ((midRmrk == null) ? 0 : midRmrk.hashCode());
		result = prime * result + ((noteStat == null) ? 0 : noteStat.hashCode());
		result = prime * result + ((procStat == null) ? 0 : procStat.hashCode());
		result = prime * result + ((retMsg == null) ? 0 : retMsg.hashCode());
		result = prime * result + ((shortRmrk == null) ? 0 : shortRmrk.hashCode());
		result = prime * result + ((stepName == null) ? 0 : stepName.hashCode());
		result = prime * result + ((stepNo == null) ? 0 : stepNo.hashCode());
		result = prime * result + ((strDate == null) ? 0 : strDate.hashCode());
		result = prime * result + ((strTime == null) ? 0 : strTime.hashCode());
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
		DayCtrDO other = (DayCtrDO) obj;
		if (Flg == null) {
			if (other.Flg != null)
				return false;
		} else if (!Flg.equals(other.Flg))
			return false;
		if (dac == null) {
			if (other.dac != null)
				return false;
		} else if (!dac.equals(other.dac))
			return false;
		if (clrDate == null) {
			if (other.clrDate != null)
				return false;
		} else if (!clrDate.equals(other.clrDate))
			return false;
		if (endDate == null) {
			if (other.endDate != null)
				return false;
		} else if (!endDate.equals(other.endDate))
			return false;
		if (endTime == null) {
			if (other.endTime != null)
				return false;
		} else if (!endTime.equals(other.endTime))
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
		if (noteStat == null) {
			if (other.noteStat != null)
				return false;
		} else if (!noteStat.equals(other.noteStat))
			return false;
		if (procStat == null) {
			if (other.procStat != null)
				return false;
		} else if (!procStat.equals(other.procStat))
			return false;
		if (retMsg == null) {
			if (other.retMsg != null)
				return false;
		} else if (!retMsg.equals(other.retMsg))
			return false;
		if (shortRmrk == null) {
			if (other.shortRmrk != null)
				return false;
		} else if (!shortRmrk.equals(other.shortRmrk))
			return false;
		if (stepName == null) {
			if (other.stepName != null)
				return false;
		} else if (!stepName.equals(other.stepName))
			return false;
		if (stepNo == null) {
			if (other.stepNo != null)
				return false;
		} else if (!stepNo.equals(other.stepNo))
			return false;
		if (strDate == null) {
			if (other.strDate != null)
				return false;
		} else if (!strDate.equals(other.strDate))
			return false;
		if (strTime == null) {
			if (other.strTime != null)
				return false;
		} else if (!strTime.equals(other.strTime))
			return false;
		return true;
	}
}