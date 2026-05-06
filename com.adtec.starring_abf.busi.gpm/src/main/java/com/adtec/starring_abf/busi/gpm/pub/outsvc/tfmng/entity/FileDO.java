package com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.entity;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类  名  称: FileDO_1_00_001<br>
 * 功能说明: FileDO_1_00_001<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年8月21日下午9:52:46<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                       修改人员            修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018年8月21日        梁举仁                  创建<br>
 */

public class FileDO {
	
	public static final String STAT_RET_SUCC = "1";//成功
	public static final String STAT_RET_FAIL = "2";//失败
	public static final String STAT_RET_PROC = "3";//处理中
	
	private String fileName;
	private String dataSrcCode;
	private String filePath;
	private String subFilePath;
	private String fileFullPath;
	private String fileMd5;
	private String FileSetSeq;
	private long fileNum;
	private String fileSvcNo;
	private String defVal;
	private String shortRmrk;
	private String midRmrk;
	private List<String> detailList;
	private String chgNo;
	


	public FileDO() {
		
		fileName = "";
		dataSrcCode = "";
		filePath = "";
		subFilePath = "";
		fileFullPath = "";
		fileMd5 = "";
		FileSetSeq = "";
		fileNum = 0;
		fileSvcNo = "";
		defVal = "";
		shortRmrk = "";
		midRmrk = "";
		detailList = new ArrayList<String>();
		chgNo = "";
		
	}
	public String getChgNo() {
		return chgNo;
	}
	public void setChgNo(String chgNo) {
		this.chgNo = chgNo;
	}
	public List<String> getDetailList() {
		return detailList;
	}
	public void setDetailList(List<String> detailList) {
		this.detailList = detailList;
	}
	public String getDefVal() {
		return defVal;
	}

	public void setDefVal(String defVal) {
		this.defVal = defVal;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getDataSrcCode() {
		return dataSrcCode;
	}
	public void setDataSrcCode(String dataSrcCode) {
		this.dataSrcCode = dataSrcCode;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public String getSubFilePath() {
		return subFilePath;
	}
	public void setSubFilePath(String subFilePath) {
		this.subFilePath = subFilePath;
	}
	public String getFileFullPath() {
		return fileFullPath;
	}
	public void setFileFullPath(String fileFullPath) {
		this.fileFullPath = fileFullPath;
	}
	public String getFileMd5() {
		return fileMd5;
	}
	public void setFileMd5(String fileMd5) {
		this.fileMd5 = fileMd5;
	}
	public String getFileSetSeq() {
		return FileSetSeq;
	}
	public void setFileSetSeq(String FileSetSeq) {
		this.FileSetSeq = FileSetSeq;
	}
	public long getFileNum() {
		return fileNum;
	}
	public void setFileNum(long fileNum) {
		this.fileNum = fileNum;
	}
	public String getFileSvcNo() {
		return fileSvcNo;
	}
	public void setFileSvcNo(String fileSvcNo) {
		this.fileSvcNo = fileSvcNo;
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
	@Override
	public String toString() {
		return "FileDO_1_00_001 [fileName=" + fileName + ", dataSrcCode=" + dataSrcCode + ", filePath=" + filePath
				+ ", subFilePath=" + subFilePath + ", fileFullPath=" + fileFullPath + ", fileMd5=" + fileMd5
				+ ", FileSetSeq=" + FileSetSeq + ", fileNum=" + fileNum + ", fielSvcNo=" + fileSvcNo + ", shortRmrk="
				+ shortRmrk + ", midRmrk=" + midRmrk + "]";
	}
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((fileName == null) ? 0 : fileName.hashCode());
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
		FileDO other = (FileDO) obj;
		if (fileName == null) {
			if (other.fileName != null)
				return false;
		} else if (!fileName.equals(other.fileName))
			return false;
		return true;
	}
	
}
