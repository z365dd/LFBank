package com.adtec.starring_abf.busi.mlpp.pub.proj.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.proj.MLppProjInspModReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.dao.MngProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.proj.dao.ProjInspRecDao;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.MngProjDO;
import com.adtec.starring_abf.busi.mlpp.pub.proj.entity.ProjInspRecDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.sunyard.client.SunEcmClientApi;
import com.sunyard.client.bean.ClientBatchBean;
import com.sunyard.client.bean.ClientBatchFileBean;
import com.sunyard.client.bean.ClientBatchIndexBean;
import com.sunyard.client.bean.ClientFileBean;
import com.sunyard.client.impl.SunEcmClientSocketApiImpl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Date;

public class MLppProjInspModService {
    // 单例模式
    private static MLppProjInspModService inst = null;

    private MLppProjInspModService() {
    }

    public static synchronized MLppProjInspModService getInstance() {
        if (inst == null) {
            inst = new MLppProjInspModService();
        }
        return inst;
    }

    // 配置参数 - 根据您提供的参数配置
    private static final String IP = "40.16.17.87";           // 影像平台服务器IP
    private static final int SOCKET_PORT = 8021;              // 影像平台端口
    private static final String MODEL_CODE = "ZJYW_SY";       // 内容模型代码
    private static final String USER_NAME = "zjyw";           // 用户名
    private static final String PASSWORD = "zjyw12345";       // 密码
    private static final String FILE_PART_NAME = "ZJYW_WD";  // 文档部件名称
    private static final String GROUP_NAME = "rcs";           // 服务器组名称
    private static final String FILE_TYPE = "7001";           // 文件类型编号

    public void projInspMod(MLppProjInspModReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        try{
            MngProjDO whereMngProjDO = new MngProjDO();
            whereMngProjDO.setProjTp(reqDTO.getProjTp());
            whereMngProjDO.setCustName(reqDTO.getCustName());
            whereMngProjDO.setBrch(reqDTO.getBrch());

            MngProjDO mngProjDO = new MngProjDO();
            //修改方法
            if(MngProjDO.OPER_UPT.equals(reqDTO.getOperTp())){
                // 下载文件到本地并获取本地路径
                String localFilePath = downloadMngInspFile(reqDTO);
                TrcLog.info(logFile, "本地文件：" + localFilePath + ", 下载完成");

                // 调用影像平台接口上传文件
                String batchId = callYXClientUpload(localFilePath, logFile);

                if (batchId != null) {
                    // 上传成功，更新数据库
                    mngProjDO.setInspFileName(reqDTO.getInspFileName());  // 文件内容
                    mngProjDO.setLstInspDate(reqDTO.getInspDate());       // 巡检时间
                    mngProjDO.setLocalFilePath(localFilePath);                // 文件本地地址路径
                    mngProjDO.setBatchId(batchId);                        // 批次号

                    MngProjDao.getInstance().updateMngProj(mngProjDO, whereMngProjDO);

                    // 插入巡检记录
                    ProjInspRecDO projInspRecDO = new ProjInspRecDO();
                    projInspRecDO.setProjTp(reqDTO.getProjTp());
                    projInspRecDO.setCustName(reqDTO.getCustName());
                    projInspRecDO.setBrch(reqDTO.getBrch());
                    projInspRecDO.setInspDate(reqDTO.getInspDate());
                    projInspRecDO.setInspUserName(reqDTO.getInspUserName());
                    ProjInspRecDao.getInstance().insertProjInspRec(projInspRecDO);

                    DBUtil.commit();
                    TrcLog.info(logFile, "文件上传成功，批次号: " + batchId + "，数据已更新到数据库");
                } else {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "影像平台文件上传失败");
                }
            }else if (MngProjDO.OPER_INST.equals(reqDTO.getOperTp())){
                //新增记录和文件
                mngProjDO.setProjTp(reqDTO.getProjTp());
                mngProjDO.setCustName(reqDTO.getCustName());
                mngProjDO.setBrch(reqDTO.getBrch());
                mngProjDO.setBrchName(reqDTO.getBrchName());
                mngProjDO.setAcct(reqDTO.getAcct());
                mngProjDO.setInspCyc(reqDTO.getInspCyc());
                mngProjDO.setSpclAcct(reqDTO.getSpclAcct());//专户账号
                mngProjDO.setSecdApprName(reqDTO.getSpclAcctName());//专户名称
                mngProjDO.setAgtBusiNo(reqDTO.getAgtBusiNo());//代理业务号
                mngProjDO.setInspDate(reqDTO.getInspDate());//巡检日期
                if (!reqDTO.getInspFileName().isEmpty()){
                    String orgFileName = reqDTO.getInspFileName().replace("\\", File.separator);
                    String fileName = orgFileName;
                    int idx = fileName.lastIndexOf("/");
                    if (idx != -1) {
                        fileName = fileName.substring(idx + 1);
                    }
                    mngProjDO.setInspFileName(fileName);//巡检文件
                }else{
                    mngProjDO.setInspFileName(reqDTO.getInspFileName());//巡检文件
                }


                mngProjDO.setLstInspDate(reqDTO.getLstInspDate());//最晚巡检日期
                mngProjDO.setInspUserName(reqDTO.getInspUserName());//巡检人员
                //设置巡检状态为未巡检
                mngProjDO.setInspStat(MngProjDO.INSP_STAT_N);
                //设置签约状态为初始状态
                mngProjDO.setSignStat(MngProjDO.SIGN_STAT_INIT);
                // 下载文件到本地并获取本地路径
                String localFilePath = downloadMngInspFile(reqDTO);
                TrcLog.info(logFile, "本地文件：" + localFilePath + ", 下载完成");

                // 调用影像平台接口上传文件
                String batchId = callYXClientUpload(localFilePath, logFile);
                if (batchId != null) {
                    mngProjDO.setLocalFilePath(localFilePath);             // 文件本地地址路径
                    mngProjDO.setBatchId(batchId);                         // 批次号

                    MngProjDao.getInstance().insertMngProj(mngProjDO);//插入数据库
                    // 插入巡检记录
                    ProjInspRecDO projInspRecDO = new ProjInspRecDO();
                    projInspRecDO.setProjTp(reqDTO.getProjTp());
                    projInspRecDO.setCustName(reqDTO.getCustName());
                    projInspRecDO.setBrch(reqDTO.getBrch());
                    projInspRecDO.setInspDate(reqDTO.getInspDate());
                    projInspRecDO.setInspUserName(reqDTO.getInspUserName());
                    ProjInspRecDao.getInstance().insertProjInspRec(projInspRecDO);

                    DBUtil.commit();
                    TrcLog.info(logFile, "文件上传成功，批次号: " + batchId + "，数据已更新到数据库");
                }else {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "影像平台文件上传失败");
                }
            }else if (MngProjDO.OPER_DOWN.equals(reqDTO.getOperTp())) {
                //下载文件
                 whereMngProjDO = new MngProjDO();
                whereMngProjDO.setProjTp(reqDTO.getProjTp());
                whereMngProjDO.setCustName(reqDTO.getCustName());
                whereMngProjDO.setBrch(reqDTO.getBrch());
//                whereMngProjDO.setBatchId(reqDTO.getBatchId());
                mngProjDO = MngProjDao.getInstance().getMngProjDO(whereMngProjDO);//插入数据库
                String downloadDir = System.getenv("HOME") + File.separator + "print" + File.separator + "downloads" + File.separator + reqDTO.getProjTp()
                        + File.separator + reqDTO.getBrch() ;

                queryAndDownloadFile(mngProjDO.getBatchId(), downloadDir,mngProjDO.getInspFileName());
            }


        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            //出现异常后全部进行回滚
            DBUtil.rollback();
            throw e;
        }

    }

    /**
     * 调用影像平台接口上传文件接口
     * @param localFilePath 本地文件路径
     * @param logFile 日志文件
     * @return 批次号
     */
    private String callYXClientUpload(String localFilePath, String logFile) {
        File file = new File(localFilePath);
        if (!file.exists()) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "数据文件不存在");
        }

        // 调用影像平台接口
        return uploadImageWithRetry(localFilePath, logFile);
    }

    /**
     * 下载文件到本地
     *
     * @param reqDTO
     * @return
     */
    public String downloadMngInspFile(MLppProjInspModReqDTO reqDTO) {
        String orgFileName = reqDTO.getInspFileName().replace("\\", File.separator);
        String fileName = orgFileName;
        int idx = fileName.lastIndexOf("/");
        if (idx != -1) {
            fileName = fileName.substring(idx + 1);
        }
        String localPath = System.getenv("HOME") + File.separator + "print" + File.separator + reqDTO.getProjTp()
                + File.separator + reqDTO.getBrch() + File.separator + reqDTO.getCustName();

        LppsUtils.creatFilePath(localPath);
        LppsUtils.ftpBankdownloadFile(localPath, orgFileName, "utf8");

        return localPath + File.separator + fileName;
    }

    /**
     * 上传文件到影像平台（带重试机制）
     */
    public static String uploadImageWithRetry(String filePath, String logFile){
        SunEcmClientApi clientApi = null;
        int retryCount = 0;
        final int MAX_RETRY = 2;
        String batchId = null;

        while (retryCount < MAX_RETRY) {
            try {
                TrcLog.info(logFile,"开始上传文件到影像平台... (尝试 [%s]/[%s])" ,(retryCount + 1) , MAX_RETRY );

                // 初始化客户端连接
                clientApi = new SunEcmClientSocketApiImpl(IP, SOCKET_PORT);
                TrcLog.info(logFile,"已连接到影像平台服务器: " + IP + ":" + SOCKET_PORT);

                // 构建批次对象
                ClientBatchBean batch = createBatchBean(filePath, logFile);

                // 执行上传
                TrcLog.info(logFile,"正在上传文件...");
                String result = clientApi.upload(batch, GROUP_NAME);

                // 处理结果
                batchId = handleUploadResult(result, filePath, logFile);

                if (batchId != null) {
                    // 上传成功
                    TrcLog.info(logFile,"上传成功！批次号: " + batchId);
                    break; // 成功则退出循环
                }

            } catch (Exception e) {
                retryCount++;
                analyzeAndLogError(e, logFile);

                if (retryCount < MAX_RETRY) {
                    TrcLog.info(logFile,"等待5秒后重试...");
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    TrcLog.info(logFile,"已达到最大重试次数，上传失败");
                }
            } finally {
                cleanup(clientApi, logFile);
            }
        }

        return batchId;
    }

    /**
     * 创建批次Bean对象
     */
    private static ClientBatchBean createBatchBean(String filePath, String logFile) {
        ClientBatchBean batch = new ClientBatchBean();
        batch.setModelCode(MODEL_CODE);
        batch.setUser(USER_NAME);
        batch.setPassWord(PASSWORD);
        batch.setBreakPoint(false);
        batch.setOwnMD5(false);
        batch.setIndex_Object(createIndexBean(logFile));
        batch.addDocument_Object(createFileBean(filePath, logFile));
        TrcLog.info(logFile,"批次对象创建完成");
        return batch;
    }

    /**
     * 处理上传结果，返回批次号
     */
    private static String handleUploadResult(String result, String filePath, String logFile) {
        TrcLog.info(logFile,"上传接口返回: " + result);

        if (result.startsWith("SUCC")) {
            String[] parts = result.split("<<::>>");
            if (parts.length > 1) {
                String batchId = parts[1];
                TrcLog.info(logFile,"上传成功，批次号: " + batchId + ", 文件: " + getFileNameWithExtension(filePath));
                return batchId; // 返回批次号
            }
        } else if (result.startsWith("FAIL")) {
            String[] parts = result.split("<<::>>");
            if (parts.length > 2) {
                TrcLog.error(logFile,"上传失败！批次号: " + parts[1] + ", 错误码: " + parts[2]);
            } else {
                TrcLog.error(logFile,"上传失败: " + result);
            }
        } else {
            TrcLog.error(logFile,"未知返回结果: " + result);
        }
        return null;
    }

    /**
     * 分析并记录错误信息
     */
    private static void analyzeAndLogError(Exception e, String logFile) {
        String errorMessage = e.getMessage();

        if (errorMessage != null) {
            if (errorMessage.contains("704") && errorMessage.contains("FileNotFoundException")) {
                TrcLog.error(logFile,"服务器存储错误 (错误码704): 服务器无法在指定路径创建文件");
                TrcLog.error(logFile,"这通常是服务器端配置问题，需要联系管理员解决");
            } else if (errorMessage.contains("Connection reset")) {
                TrcLog.error(logFile,"网络连接被重置: 可能是网络不稳定或服务器负载过高");
            } else {
                TrcLog.error(logFile,"上传过程中发生异常: " + errorMessage);
            }
        } else {
            TrcLog.error(logFile,"上传过程中发生异常: " + e.getClass().getName());
        }
    }

    /**
     * 清理资源
     */
    private static void cleanup(SunEcmClientApi clientApi, String logFile) {
        if (clientApi != null) {
            try {
                TrcLog.info(logFile,"资源清理完成");
            } catch (Exception e) {
                TrcLog.error(logFile,"清理资源时发生错误: " + e.getMessage());
            }
        }
    }

    /**
     * 创建索引Bean对象
     */
    private static ClientBatchIndexBean createIndexBean(String logFile) {
        ClientBatchIndexBean indexBean = new ClientBatchIndexBean();
        indexBean.setAmount("1");

        // 使用当前日期作为业务日期
        String currentDate = PubUtil.getPlatDate();
        indexBean.addCustomMap("BUSI_START_DATE", currentDate);

        // 添加业务流水号 - 使用时间戳确保唯一性
        String serialNo = generateSerialNo();
        indexBean.addCustomMap("BUSI_SERIAL_NO", serialNo);

        // 添加文件数量显示
        indexBean.addCustomMap("AMOUNT", "1");

        TrcLog.info(logFile,"索引对象创建完成 - 业务日期: " + currentDate + ", 流水号: " + serialNo);
        return indexBean;
    }

    /**
     * 创建文件Bean对象
     */
    private static ClientBatchFileBean createFileBean(String filePath, String logFile) {
        ClientBatchFileBean fileBean = new ClientBatchFileBean();
        fileBean.setFilePartName(FILE_PART_NAME);

        ClientFileBean clientFile = new ClientFileBean();
        clientFile.setFileName(filePath);
        clientFile.setFileFormat(getFileExtension(filePath));

        // 只设置必要的文件属性
        setFileAttributes(clientFile);

        fileBean.addFile(clientFile);
        TrcLog.info(logFile,"文件对象创建完成");
        return fileBean;
    }

    /**
     * 生成业务流水号
     * 格式：当前日期(8位) + 时间戳(13位) 确保唯一性
     */
    private static String generateSerialNo() {
        String currentDate = PubUtil.getPlatDate();
        String timestamp = String.valueOf(System.currentTimeMillis());
        // 取时间戳的后6位，避免过长
        String timePart = timestamp.substring(timestamp.length() - 6);
        String serialNo = currentDate + timePart;
        return serialNo;
    }

    /**
     * 获取文件扩展名
     */
    private static String getFileExtension(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return "";
        }
        int lastDot = filePath.lastIndexOf('.');
        return (lastDot > 0 && lastDot < filePath.length() - 1)
                ? filePath.substring(lastDot + 1).toLowerCase()
                : "";
    }

    /**
     * 设置文件的自定义属性 - 简化版，只保留必要属性
     */
    private static void setFileAttributes(ClientFileBean file) {
        // 只设置文件类型编号，其他属性都不需要
        file.addOtherAtt("BUSI_FILE_TYPE", FILE_TYPE);
    }

    /**
     * 获取包含扩展名的完整文件名
     */
    private static String getFileNameWithExtension(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return "unknown";
        }
        File file = new File(filePath);
        return file.getName();
    }

    /**
     * 查询并下载文件
     * @param batchId 批次号
     * @param downloadDir 下载目录
     */
    public static void queryAndDownloadFile(String batchId, String downloadDir ,String originalFileName) {
        SunEcmClientApi clientApi = null;
        try {
            TrcLog.info(PubUtil.getLogFile(),"开始查询文件URL，批次号: " + batchId);

            clientApi = new SunEcmClientSocketApiImpl(IP, SOCKET_PORT);

            ClientBatchBean queryBatch = new ClientBatchBean();
            queryBatch.setModelCode(MODEL_CODE);
            queryBatch.setUser(USER_NAME);
            queryBatch.setPassWord(PASSWORD);

            // 设置批次号
            queryBatch.getIndex_Object().setContentID(batchId);

            // 设置业务日期（使用当前日期）
            queryBatch.getIndex_Object().addCustomMap("BUSI_START_DATE", PubUtil.getPlatDate());

            // 执行查询
            TrcLog.info(PubUtil.getLogFile(),"发送查询请求...");
            String resultMsg = clientApi.queryBatch(queryBatch, GROUP_NAME);

            // 解析查询结果，提取URL并下载文件
            parseAndDownloadFile(resultMsg, batchId, downloadDir,originalFileName);

        } catch (Exception e) {
            TrcLog.info(PubUtil.getLogFile(),"查询文件失败: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cleanup(clientApi);
        }
    }

    /**
     * 解析查询结果并下载文件
     */
    private static void parseAndDownloadFile(String xmlResult, String batchId, String downloadDir ,String originalFileName) {
        try {
            TrcLog.info(PubUtil.getLogFile(),"查询结果XML: " + xmlResult);

            // 查找URL字段
            if (xmlResult.contains("URL=")) {
                int urlStart = xmlResult.indexOf("URL=\"");
                if (urlStart != -1) {
                    urlStart += 5; // 跳过 "URL=\""
                    int urlEnd = xmlResult.indexOf("\"", urlStart);
                    if (urlEnd != -1) {
                        String fileUrl = xmlResult.substring(urlStart, urlEnd);

                        // 对URL进行解码（如果需要）
                        fileUrl = fileUrl.replace("&amp;", "&");

                        TrcLog.info(PubUtil.getLogFile(),"文件访问URL: " + fileUrl);

                        // 如果URL是相对路径，可能需要添加服务器地址
                        if (!fileUrl.startsWith("http")) {
                            // 尝试构造完整URL
                            String fullUrl = "http://" + IP + ":9080" + (fileUrl.startsWith("/") ? "" : "/") + fileUrl;
                            TrcLog.info(PubUtil.getLogFile(),"完整文件URL: " + fullUrl);
                            fileUrl = fullUrl;
                        }

                        // 获取原始文件名
//                        String originalFileName = getOriginalFileNameFromHistory(batchId);
                        if (originalFileName == null) {
                            // 如果找不到原始文件名，使用批次号作为文件名
                            originalFileName = batchId + ".file";
                            TrcLog.info(PubUtil.getLogFile(),"未找到原始文件名，使用批次号作为文件名: " + originalFileName);
                        } else {
                            TrcLog.info(PubUtil.getLogFile(),"使用原始文件名: " + originalFileName);
                        }

                        // 确保下载目录存在
                        File dir = new File(downloadDir);
                        if (!dir.exists()) {
                            dir.mkdirs();
                            TrcLog.info(PubUtil.getLogFile(),"创建下载目录: " + downloadDir);
                        }

                        // 构建完整保存路径
                        String fullSavePath = downloadDir + File.separator + originalFileName;

                        // 下载文件
                        downloadFromUrl(fileUrl, fullSavePath);

                    }
                }
            } else {
                TrcLog.info(PubUtil.getLogFile(),"未在返回结果中找到URL，可能是文件尚未处理完成或批次号不正确");
                TrcLog.info(PubUtil.getLogFile(),"建议稍后重试或联系管理员确认批次号");
            }

        } catch (Exception e) {
            TrcLog.info(PubUtil.getLogFile(),"解析URL并下载文件失败: " + e.getMessage());
        }
    }

    /**
     * 从URL下载文件
     */
    private static void downloadFromUrl(String fileUrl, String savePath) {
        try {
            URL url = new URL(fileUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(30000);
            connection.setReadTimeout(30000);

            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (InputStream inputStream = connection.getInputStream();
                     FileOutputStream outputStream = new FileOutputStream(savePath)) {

                    byte[] buffer = new byte[4096];
                    int bytesRead;
                    long totalBytes = 0;

                    while ((bytesRead = inputStream.read(buffer)) != -1) {
                        outputStream.write(buffer, 0, bytesRead);
                        totalBytes += bytesRead;
                    }

                    TrcLog.info(PubUtil.getLogFile(),"文件下载成功: " + savePath + " (大小: " + totalBytes + " 字节)");
                    TrcLog.info(PubUtil.getLogFile(),"文件已保存到: " + savePath);
                }
            } else {
                TrcLog.info(PubUtil.getLogFile(),"下载失败，HTTP响应码: " + responseCode);
            }

            connection.disconnect();

        } catch (Exception e) {
            TrcLog.info(PubUtil.getLogFile(),"下载文件失败: " + e.getMessage());
            throw new RuntimeException("下载失败", e);
        }
    }
    /**
     * 清理资源
     */
    private static void cleanup(SunEcmClientApi clientApi) {
        if (clientApi != null) {
            try {
                TrcLog.info(PubUtil.getLogFile(),"资源清理完成");
            } catch (Exception e) {
                TrcLog.info(PubUtil.getLogFile(),"清理资源时发生错误: " + e.getMessage());
            }
        }
    }


}