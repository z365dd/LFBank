package com.adtec.starring_abf.busi.gpm.pub.proj.entity;

import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ProjDO_1_00_001<br>
 * 功能说明: 缴费项目明细表DO<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间:  2018年6月27日 下午19:55:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180627		   杨晨		 创建
 */

public class ProjDO {
	
	//状态
	public static final String STAT_OPEN = "01";   //正常
	public static final String STAT_CLOSE = "02";  //关闭
	public static final String STAT_DELETE = "03"; //删除
	
	//层级序号
	public static final long LVL_SER_0 = 0;   //初始化值
	public static final long LVL_SER_1 = 1;   //查询默认值
	
	//是否有下一层标志
	public static final String LVL_FLAG_Y = "Y";  //有
	public static final String LVL_FLAG_N = "N";  //无
	
	private String busiNo;
	private long curLvlSer;
	private String upLvlProjNo;
	private String projNo;
	private String projName;
	private double projAmt;
	private String stat;
	private String shortRmrk;
	private String midRmrk;
	private String longRmrk;
	private String dac;
	
	public ProjDO(){
		busiNo = "";
		curLvlSer = 0;
		upLvlProjNo = "";
		projNo = "";
		projName = "";
		projAmt = 0.00;
		stat = "";
		shortRmrk = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
	}


	/**
	 * 从数据对象T_GPM_PROJ构造实例
	 * @param idx 数据对象T_GPM_PROJ的下标         
	 */
	public ProjDO(int idx) {
		busiNo = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].BUSI_NO");
		curLvlSer = (long) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].CUR_LVL_SER");
		upLvlProjNo = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].UP_LVL_PROJ_NO");
		projNo = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].PROJ_NO");
		projName = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].PROJ_NAME");
		projAmt = (double) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].PROJ_AMT");
		stat = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].STAT");
		shortRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].MID_RMRK");
		longRmrk = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem("T_GPM_PROJ[" + idx + "].DAC");
	}
	
	/**
	 * 从数据库表DO构建到数据库数据对象
	 * @param idx
	 */
	public void toDataPool(int idx){
		ElemUtil.put("T_GPM_PROJ["+idx+"].BUSI_NO", CommUtil.trim(busiNo));  
		ElemUtil.put("T_GPM_PROJ["+idx+"].CUR_LVL_SER", curLvlSer);
		ElemUtil.put("T_GPM_PROJ["+idx+"].UP_LVL_PROJ_NO", CommUtil.trim(upLvlProjNo));
		ElemUtil.put("T_GPM_PROJ["+idx+"].PROJ_NO", CommUtil.trim(projNo));
		ElemUtil.put("T_GPM_PROJ["+idx+"].PROJ_NAME", CommUtil.trim(projName));
		ElemUtil.put("T_GPM_PROJ["+idx+"].PROJ_AMT", projAmt);
		ElemUtil.put("T_GPM_PROJ["+idx+"].STAT", CommUtil.trim(stat));
		ElemUtil.put("T_GPM_PROJ["+idx+"].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put("T_GPM_PROJ["+idx+"].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put("T_GPM_PROJ["+idx+"].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put("T_GPM_PROJ["+idx+"].DAC", CommUtil.trim(dac));
	}


	public String getBusiNo() {
		return busiNo;
	}


	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}


	public long getCurLvlSer() {
		return curLvlSer;
	}


	public void setCurLvlSer(long curLvlSer) {
		this.curLvlSer = curLvlSer;
	}


	public String getUpLvlProjNo() {
		return upLvlProjNo;
	}


	public void setUpLvlProjNo(String upLvlProjNo) {
		this.upLvlProjNo = upLvlProjNo;
	}


	public String getProjNo() {
		return projNo;
	}


	public void setProjNo(String projNo) {
		this.projNo = projNo;
	}


	public String getProjName() {
		return projName;
	}


	public void setProjName(String projName) {
		this.projName = projName;
	}


	public double getProjAmt() {
		return projAmt;
	}


	public void setProjAmt(double projAmt) {
		this.projAmt = projAmt;
	}


	public String getStat() {
		return stat;
	}


	public void setStat(String stat) {
		this.stat = stat;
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
		return "ProjDO_1_00_001 [busiNo=" + busiNo + ", curLvlSer=" + curLvlSer + ", upLvlProjNo=" + upLvlProjNo
				+ ", projNo=" + projNo + ", projName=" + projName + ", projAmt=" + projAmt + ", stat=" + stat
				+ ", shortRmrk=" + shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}
	
}
