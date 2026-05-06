package com.adtec.starring_abf.busi.mlpp.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.FTPReply;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.PubUtil;

public class FtpUtil {
	/**
	 * 获取FTPClient对象
	 * 
	 * @param ftpHost     FTP主机服务器
	 * @param ftpPassword FTP 登录密码
	 * @param ftpUserName FTP登录用户名
	 * @param ftpPort     FTP端口 默认为21
	 * @return
	 */
	public static FTPClient getFTPClient(String ftpHost, String ftpUserName, String ftpPassword, int ftpPort,
			boolean pasv) {
		String logFile = "ftp.log";
		FTPClient ftpClient = new FTPClient();
		try {
			ftpClient = new FTPClient();
			ftpClient.connect(ftpHost, ftpPort);// 连接FTP服务器
			if (pasv) {
				ftpClient.enterLocalPassiveMode();
			} else {
				ftpClient.enterLocalActiveMode();
			}

			ftpClient.login(ftpUserName, ftpPassword);// 登陆FTP服务器
			if (!FTPReply.isPositiveCompletion(ftpClient.getReplyCode())) {
				TrcLog.info(logFile, "未连接到FTP，用户名或密码错误。");
				ftpClient.disconnect();
				throw new BaseException("20000000", "未连接到FTP，用户名或密码错误。");
			} else {
				TrcLog.info(logFile, "FTP连接成功。");
			}
		} catch (SocketException e) {
			TrcLog.info(logFile, "FTP的IP地址可能错误，请正确配置。");
			throw new BaseException("20000000", "FTP的IP地址可能错误，请正确配置。");
		} catch (IOException e) {
			TrcLog.info(logFile, "FTP的端口错误,请正确配置。");
			throw new BaseException("20000000", "FTP的IP地址可能错误，请正确配置。");
		}
		return ftpClient;
	}

	/*
	 * 从FTP服务器下载文件
	 * 
	 * @param ftpHost FTP IP地址
	 * 
	 * @param ftpUserName FTP 用户名
	 * 
	 * @param ftpPassword FTP用户名密码
	 * 
	 * @param ftpPort FTP端口
	 * 
	 * @param ftpPath FTP服务器中文件所在路径 格式： ftptest/aa
	 * 
	 * @param localPath 下载到本地的位置 格式：H:/download
	 * 
	 * @param fileName 文件名称
	 */
	public static void downloadFtpFile(String ftpHost, String ftpUserName, String ftpPassword, int ftpPort,
			String ftpPath, String localPath, String fileName, String encoding, boolean pasv) {
		String logFile = "ftp.log";
		FTPClient ftpClient = null;
		OutputStream os = null;
		try {
			ftpClient = getFTPClient(ftpHost, ftpUserName, ftpPassword, ftpPort, pasv);
			ftpClient.setControlEncoding(encoding); // 中文支持
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);

			TrcLog.info(logFile, "ftpPath=" + ftpPath);
			ftpClient.changeWorkingDirectory(ftpPath);
			String curDir = ftpClient.printWorkingDirectory();
			TrcLog.info(logFile, "curDir" + curDir);

			String FileName = new String(fileName.getBytes(encoding), "ISO-8859-1");
			String path = (localPath + File.separatorChar + fileName).replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
			File localFile = new File(path);
			os = new FileOutputStream(localFile);
			boolean success = false;
//			success = ftpClient.retrieveFile(fileName, os);
			success = ftpClient.retrieveFile(FileName, os);
//			if (success == true) {
			if (success) {
				TrcLog.info(logFile, ftpPath + "成功下载文件：" + fileName);
			} else {
				TrcLog.info(logFile, ftpPath + "文件下载失败");
				throw new BaseException("20000000", "文件下载失败");
			}
			if (os != null){
				try {
					os.close();
				}catch (IOException e){
					throw new BaseException("20000000", e.getMessage());
				}
			}

		} catch (FileNotFoundException e) {
			TrcLog.error(logFile, "没有找到" + ftpPath + "目录下文件：" + fileName);
			throw new BaseException("20000000", e, "没有找到" + ftpPath + "目录下文件：" + fileName);
		} catch (SocketException e) {
			TrcLog.error(logFile, "连接FTP失败.");
			throw new BaseException("20000000", e, "连接FTP失败.");
		} catch (IOException e) {
			TrcLog.error(logFile, "文件读取错误。");
			throw new BaseException("20000000", e, "文件读取错误。");
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					TrcLog.error(PubUtil.getLogFile(), "出现异常");
				}
			}
			if (ftpClient != null) {
				try {
					ftpClient.logout();
				} catch (IOException e) {
					TrcLog.error(logFile, "关闭ftpclient失败");
				}
			}
		}

	}

	/*
	 * 获取FTP某一特定目录下的所有文件名称
	 * 
	 * @param ftpDirPath FTP上的目标文件路径
	 * 
	 * @param patten FTP上的目标路径匹配模式，*或者空，或者null：全部；否则匹配patten开头的文件。
	 */
	public static List<String> getFileNameListFromFTP(FTPClient ftpClient, String ftpDirPath, String patten) {
		List<String> filesList = new ArrayList<String>();
		String rootPath = "";
		if (rootPath.endsWith("/") || ftpDirPath.startsWith("/")) {
			ftpDirPath = rootPath + ftpDirPath;
		} else {
			ftpDirPath = rootPath + "/" + ftpDirPath;
		}
		ftpDirPath = ftpDirPath.replace("//", "/");
		TrcLog.log("ftp.log", "ftpDirPath=[" + ftpDirPath + "]");
		try {
			if (ftpDirPath.startsWith("/") && ftpDirPath.endsWith("/")) {
				// 通过提供的文件路径获取FTPFile对象列表
				FTPFile[] files = ftpClient.listFiles(ftpDirPath);
				TrcLog.log("ftp.log", "files.length=[" + files.length + "]");
				// 遍历文件列表，打印出文件名称
				for (int i = 0; i < files.length; i++) {
					FTPFile ftpFile = files[i];
					TrcLog.log("ftp.log", "ftpFile.getName():" + ftpFile.getName());
					// 此处只打印文件，未遍历子目录（如果需要遍历，加上递归逻辑即可）
					if (ftpFile.isFile()) {
						if ("*".equals(patten) || StringTool.isNullOrEmpty(patten)) {
							filesList.add(ftpFile.getName());
						} else {
							String fileName = ftpFile.getName();
							TrcLog.log("ftp.log", "fileName=[" + fileName + "]");
							if (!StringTool.isNullOrEmpty(fileName) && fileName.startsWith(patten)) {
								filesList.add(fileName);
							}
						}
						// System.out.println(ftpDirPath + ftpFile.getName());
					}
				}
			} else {
				TrcLog.error("ftp.log", "当前FTP路径不可用。");
				throw new BaseException("20000000", "当前FTP路径不可用。");
			}

		} catch (IOException e) {
			TrcLog.error("ftp.log", "文件读取错误。");
			throw new BaseException("20000000", e, "文件读取错误。");
		} finally {
			if (ftpClient != null) {
				try {
					ftpClient.logout();
				} catch (IOException e) {
					TrcLog.error("ftp.log", "关闭ftpclient失败");
				}
			}
		}
		return filesList;
	}

	/**
	 * 
	 * @Title: downloadFtpFile
	 * @Description: ftp文件下载
	 * @author: chenyl
	 * @param ftpClient ftpClient
	 * @param ftpPath   ftp文件存在位置
	 * @param localPath 下载文件存放路径
	 * @param fileName  文件名
	 * @date: 2017年9月29日 下午2:39:44
	 */
	public static void downloadFtpFile(FTPClient ftpClient, String ftpPath, String ftpName, String localPath,
			String fileName) {
		String logFile = "ftp.log";
		OutputStream os = null;
		try {

			ftpClient.setControlEncoding("UTF-8"); // 中文支持
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			ftpClient.enterLocalPassiveMode();
			// ftpClient.changeWorkingDirectory(ftpPath);
			ftpClient.cwd("/" + ftpPath);
			TrcLog.info(logFile, "ftpPath:" + ftpPath);
			TrcLog.info(logFile, "ftpPath:" + ftpName);
			new File(localPath).mkdirs();
			File localFile = new File(localPath + File.separatorChar + fileName);
			TrcLog.info(logFile, "localPath:" + localPath);
			TrcLog.info(logFile, "fileName:" + fileName);
			os = new FileOutputStream(localFile);
			ftpClient.retrieveFile(ftpName, os);

		} catch (FileNotFoundException e) {
			TrcLog.error(logFile, "没有找到" + ftpPath + "文件");
			throw new BaseException("10000", e, "没有找到" + ftpPath + "文件");
		} catch (SocketException e) {
			TrcLog.error(logFile, "连接FTP失败.");
			throw new BaseException("10000", e, "连接FTP失败.");
		} catch (IOException e) {
			TrcLog.error(logFile, "文件读取错误。");
			throw new BaseException("10000", e, "文件读取错误。");
		} finally {
			if (os != null) {
				try {
					os.close();
				} catch (IOException e) {
					TrcLog.error(logFile, "关闭文件流失败");
				}
			}
			try {
				ftpClient.logout();
			} catch (IOException e) {
				TrcLog.error(logFile, "关闭ftpclient失败");
			}
		}

	}

	/**
	 * 
	 * @Title: uploadFtpFile
	 * @Description: ftp文件上传
	 * @author: 阮雅辉
	 * @param ftpClient ftpClient
	 * @param ftpPath   ftp文件存在位置
	 * @param localPath 本地文件存放路径
	 * @param fileName  文件名
	 * @date: 2017年9月29日 下午2:39:44
	 */
	public static void uploadFtpFile(String ftpHost, String ftpUserName, String ftpPassword, int ftpPort,
			String ftpPath, String localPath, String fileName, String encoding, boolean pasv) throws BaseException {
		String logFile = "ftp.log";
		FTPClient ftpClient = null;
		File localFile = null;
		InputStream is = null;
		try {
			ftpClient = getFTPClient(ftpHost, ftpUserName, ftpPassword, ftpPort, pasv);
			ftpClient.setControlEncoding(encoding); // 中文支持
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);

			TrcLog.info(logFile, "ftpPath:" + ftpPath);
			// 判断文件路径带 /的默认使用绝对路径目录，否则以用户工作目录
			if (ftpPath.startsWith("\\/")) {
				ftpClient.cwd("/" + ftpPath);
			} else {
				if (!ftpClient.changeWorkingDirectory(ftpPath)) {

					String[] dirs = ftpPath.split("\\/");
					for (String str : dirs) {
						if (".".equals(str) || "".equals(str)) {
							continue;
						} else {
							str = new String(str.getBytes(encoding), "ISO-8859-1");
							if (!ftpClient.changeWorkingDirectory(str)) {
								if (ftpClient.makeDirectory(str)) {
									ftpClient.changeWorkingDirectory(str);
								} else {
									throw new BaseException("20000000", "创建目录[" + str + "]失败");
								}
							}
						}
					}
				}
			}
			localPath = localPath.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
			localFile = new File(localPath);
			TrcLog.info(logFile, "本地文件：" + localPath);
			is = new FileInputStream(localFile);
			boolean succFlg = ftpClient.storeFile(new String(fileName.getBytes(encoding), "ISO-8859-1"), is);
			if (succFlg) {
				TrcLog.info(logFile, "文件上传成功");
			} else {
				TrcLog.info(logFile, "文件上传失败");
				throw new BaseException("20000000", "文件上传失败");
			}

		} catch (FileNotFoundException e) {
			TrcLog.error(logFile, "没有找到" + ftpPath + "文件");
			throw new BaseException("20000000", e, "没有找到" + ftpPath + "文件");
		} catch (SocketException e) {
			TrcLog.error(logFile, "连接FTP失败.");
			throw new BaseException("20000000", e, "连接FTP失败.");
		} catch (IOException e) {
			TrcLog.error(logFile, "文件读取错误。");
			throw new BaseException("20000000", e, "文件读取错误。");
		} finally {
			if (is != null) {
				try {
					is.close();
				} catch (IOException e) {
					TrcLog.error(logFile, "关闭文件流失败");
				}
			}

			try {
				ftpClient.logout();
			} catch (IOException e) {
				TrcLog.error(logFile, "关闭ftpclient失败");
			}
		}

	}

	/**
	 * 
	 * @Title: getFtpClient
	 * @Description: 默认ftp连接方式
	 * @return FTPClient
	 * @date: 2017年9月29日 下午2:41:25
	 */
	public static FTPClient getFtpClient() {
		String ftpHost = (String) ResPool.configMap.get("BANK_FTP_IP");
		String ftpUserName = (String) ResPool.configMap.get("BANK_FTP_USER");
		String ftpPassword = (String) ResPool.configMap.get("BANK_FTP_PWD");
		int ftpPort = 21;
		if (ResPool.configMap.get("BANK_FTP_PORT") != null) {
			ftpPort = Integer.parseInt(ResPool.configMap.get("BANK_FTP_PORT"));
		}

		String flg = ResPool.configMap.get("BANK_FTP_PASV");
		boolean pasv = "0".equals(flg) ? false : true;

		return FtpUtil.getFTPClient(ftpHost, ftpUserName, ftpPassword, ftpPort, pasv);
	}

	/**
	 * 
	 * @Title: getFtpClient
	 * @Description: 按命名获取ftp连接方式
	 * @param name 参数起始名
	 * @return FTPClient
	 * @date: 2017年9月29日 下午2:41:25
	 */
	public static FTPClient getFtpClient(String name) {
		String ftpHost = (String) ResPool.configMap.get(name.toLowerCase() + "_FTP_IP");
		String ftpUserName = (String) ResPool.configMap.get(name.toLowerCase() + "_FTP_USER");
		String ftpPassword = (String) ResPool.configMap.get(name.toLowerCase() + "_FTP_PWD");
		int ftpPort = 21;
		if (ResPool.configMap.get("BANK_FTP_PORT") != null) {
			ftpPort = Integer.parseInt(ResPool.configMap.get(name.toLowerCase() + "_FTP_PORT"));
		}
		String flg = ResPool.configMap.get(name.toLowerCase() + "_FTP_PASV");
		boolean pasv = "0".equals(flg) ? false : true;
		return FtpUtil.getFTPClient(ftpHost, ftpUserName, ftpPassword, ftpPort, pasv);
	}

	/**
	 * @param properFileName 配置文件名
	 * @return
	 */
	public static Map<String, Object> getConfig(String properFileName) {
		// 获得资源包
		ResourceBundle rb = ResourceBundle.getBundle(properFileName.trim());
		// 通过资源包拿到所有的key
		Enumeration<String> allKey = rb.getKeys();
		// 遍历key 得到 value
		Map<String, Object> map = new HashMap<String, Object>();
		while (allKey.hasMoreElements()) {
			String key = allKey.nextElement();
			String value = (String) rb.getString(key);
			map.put(key, value);
		}
		return map;
	}

}
