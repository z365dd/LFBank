package com.adtec.starring_abf.busi.mlpp.pub.file.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.file.entity.FileDO;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.FileChgSynUtil;
import com.adtec.starring_pubfunc.util.FileTransUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 对账组件<br>
 * 类名称 : FileService_1_00_001<br>
 * 功能说明: 文件处理服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: jiangtsh <br>
 * 开发时间: 2018年05月14日 上午08:46:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2018-05-14 江涛生 创建<br>
 * 2020-01-20 洪江 根据PubFunc v3.0.1修改，并删除数据对象MBAT_PUB<br>
 */

public class FileService {

	// 单例模式
	private static FileService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected FileService() {
	}

	public static synchronized FileService getInstance() {
		if (inst == null) {
			inst = new FileService();
		}
		return inst;
	}

	/**
	 * 生成文件名称
	 * 
	 * @return
	 * @throws Exception
	 */
	public String createFile(String fileName, String date) throws Exception {
		String logFile = PubUtil.getLogFile();

		if (StringTool.isNullOrEmpty(fileName)) {
			fileName = PubUtil.getLocalSeq();
		}
		String filePath = CommUtil.getFserverSndFilePath() + date + File.separator + "mlpp" + File.separator + "send"
				+ File.separator;// 发送文件存放目录
		File path = new File(filePath);
		if (!path.exists()) {
			path.mkdirs();
		}
		String file = filePath + fileName;
		CLog.info(logFile, "file[%s]", () -> file);
		return filePath + fileName;
	}

	/**
	 * 下载文件
	 * 
	 * @param fileSetSeq
	 * @return filePath 文件全路径
	 * @throws Exception
	 */
	public String downloadFile(String fileSetSeq) throws Exception {
		List<String> fileList = null;
		fileList = FileTransUtil.downloadFile(fileSetSeq,
				DateTool.getNowDate() + File.separator + "mlpp" + File.separator + "recv" + File.separator);
		if (fileList == null || fileList.isEmpty()) {
			return null;
		} else {
			return CommUtil.trim(fileList.get(0));
		}
	}

	/**
	 * 同步文件格式转换
	 */
	public FileDO fileConverSyn(FileDO fileDo) throws Exception {
		String logFile = PubUtil.getLogFile();
		CLog.debug(logFile, "%s", () -> "文件格式转换处理开始...");
		if (StringTool.isNullOrEmpty(fileDo.getFileSetSeq())) {
			throw PubUtil.getBaseException("80004016");
		}
		String fileSetSeqId = FileChgSynUtil.fileChgSyn(fileDo.getFileNum(), fileDo.getFileSetSeq(), fileDo.getChgNo());
		FileDO tmpfileDo = new FileDO();
		tmpfileDo.setFileSetSeq(fileSetSeqId);
		CLog.debug(logFile, "%s", () -> "文件格式转换结束！");
		return tmpfileDo;
	}

	/**
	 * 从外部文件服务器获取文件到文件中心
	 * 
	 * @param fileSvrNo
	 *            文件服务器ID （原来代表的是外部文件服务器的维度标识，现在需要调用方改为传输外部文件服务器ID）
	 * @param fileName
	 * @return fileSetId
	 */
	public String pullFileFromOutside(String fileSvrNo, String fileName) throws Exception {
		return FileTransUtil.pullFile(fileName, fileSvrNo);
	}

	/**
	 * 把文件从文件中心推送给外部文件服务器
	 * 
	 * @param fileSvrNo
	 *            外部文件服务器ID （原来代表的是外部文件服务器的维度标识，现在需要调用方改为传输外部文件服务器ID）
	 * @return 文件集流水ID
	 */
	public String pushFileToOutside(String fileSvrNo, FileDO fileDo) {

		String fileSetId = fileDo.getFileSetSeq();
		List<String> fileList = null;
		try {
			fileList = FileTransUtil.pushFile(fileSetId, fileSvrNo, fileDo.getAliasFileName());
		} catch (Exception e) {
			throw PubUtil.getBaseException("", "文件推送给外部文件服务器错误！");
		}
		if (fileList == null || fileList.isEmpty()) {
			return null;
		} else {
			return fileList.get(0);
		}
	}

	/**
	 * 上传并推送文件 TFmngTranUploadAndPut
	 * 
	 * @param fileName
	 * @param fileFsvrNo
	 *            文件服务器ID （原来代表的是外部文件服务器的维度标识，现在需要调用方改为传输外部文件服务器ID）
	 * @return
	 */
	public String uploadAndPushFileToOutside(String fileName, String fileFsvrNo) throws Exception {
		String logFile = PubUtil.getLogFile();
		if (fileName == null || "".equals(fileName)) {
			TrcLog.error(logFile, "上传文件为空");
			throw new BaseException("30070013");
		}
		return FileTransUtil.uploadAndPushFile(fileName, fileFsvrNo);
	}

	/**
	 * 文件搜索
	 * 
	 * @param fileDo
	 * @return
	 */
	public List<FileDO> searchFileInOutside(FileDO fileDo) throws Exception {
		List<String> fileNameList = FileTransUtil.searchDownloadPathFile(fileDo.getFilePath(), fileDo.getExpr(),
				fileDo.getDimFlg());
		List<FileDO> fileDOList = new ArrayList<FileDO>();
		for (int i = 0; i < fileNameList.size(); i++) {
			FileDO tempFileDo = new FileDO();
			tempFileDo.setFileName(fileNameList.get(i));
			fileDOList.add(tempFileDo);
		}
		return fileDOList;
	}

}
