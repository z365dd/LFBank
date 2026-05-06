package com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.dto;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 记账组件<br>
 * 类名称    : FileSvrDTO_1_00_001<br>
 * 功能说明: 文件传输数据传输类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间: 2018年1月25日下午 14:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2018-06-22     林耀希                         创建<br>
 */

public class FileDTO {

	private String fileName; // 文件名
	private String aliasFileName; // 文件名
	private String subFilePath; // 子目录名
	private String rmtFilePath; //远程服务器路径
	private long fileSize; // 文件大小
	private String fileMd5; // 文件MD5
	private String fileSetId; //文件集ID
	private long totNum;//文件格式转换文件明细总笔数

	public FileDTO() {
		subFilePath = "";
		fileName = "";
		fileMd5 = "";
		fileSetId = "";
		aliasFileName = "";
		fileSize = 0L;
		totNum = 0;
	}



	public String getFileSetId() {
		return fileSetId;
	}

	public void setFileSetId(String fileSetId) {
		this.fileSetId = fileSetId;
	}
	
	public String getSubFilePath() {
		return subFilePath;
	}

	public void setSubFilePath(String subFilePath) {
		this.subFilePath = subFilePath;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileMd5() {
		return fileMd5;
	}

	public void setFileMd5(String fileMd5) {
		this.fileMd5 = fileMd5;
	}



	public String getAliasFileName() {
		return aliasFileName;
	}


	public void setAliasFileName(String aliasFileName) {
		this.aliasFileName = aliasFileName;
	}


	public long getFileSize() {
		return fileSize;
	}


	public void setFileSize(long fileSize) {
		this.fileSize = fileSize;
	}


	public String getRmtFilePath() {
		return rmtFilePath;
	}


	public void setRmtFilePath(String rmtFilePath) {
		this.rmtFilePath = rmtFilePath;
	}


	public long getTotNum() {
		return totNum;
	}


	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}



	@Override
	public String toString() {
		return "FileDao_1_00_001 [fileName=" + fileName + ", aliasFileName=" + aliasFileName + ", subFilePath="
				+ subFilePath + ", fileSize=" + fileSize + ", fileMd5=" + fileMd5 + ", fileSetId=" + fileSetId
				+ ", rmtFilePath=" + rmtFilePath + ", totNum=" + totNum + "]";
	}
	

	
}
