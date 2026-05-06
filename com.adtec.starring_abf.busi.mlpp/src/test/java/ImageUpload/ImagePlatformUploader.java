package ImageUpload;

import com.sunyard.client.SunEcmClientApi;
import com.sunyard.client.bean.ClientBatchBean;
import com.sunyard.client.bean.ClientBatchFileBean;
import com.sunyard.client.bean.ClientBatchIndexBean;
import com.sunyard.client.bean.ClientFileBean;
import com.sunyard.client.impl.SunEcmClientSocketApiImpl;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.Socket;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;
import java.util.logging.Logger;

/**
 * 影像平台文件上传客户端 - 修正版
 */
public class ImagePlatformUploader {
    private static final Logger log = Logger.getLogger(ImagePlatformUploader.class.getName());

    // 配置参数 - 根据您提供的参数配置
    private static final String IP = "40.16.17.87";           // 影像平台服务器IP
    private static final int SOCKET_PORT = 8021;              // 影像平台端口
    private static final String MODEL_CODE = "ZJYW_SY";       // 内容模型代码
    private static final String USER_NAME = "zjyw";           // 用户名
    private static final String PASSWORD = "zjyw12345";       // 密码
    private static final String FILE_PART_NAME = "ZJYW_WD";  // 文档部件名称
    private static final String GROUP_NAME = "rcs";           // 服务器组名称
    private static final String FILE_TYPE = "7001";           // 文件类型编号


    // 序列号相关静态变量
    private static Integer currentSequence = 1;
    private static String lastSequenceDate = null;
    private static final String SEQUENCE_FILE = "sequence.properties";

    // 默认下载目录
    private static final String DEFAULT_DOWNLOAD_DIR = "D:/chen/downloads/";

//    public static void main(String[] args) {
//        if (args.length > 0 && "query".equalsIgnoreCase(args[0])) {
//            // 查询并下载模式
//            if (args.length > 1) {
//                String batchId = args[1];
//                String downloadDir = DEFAULT_DOWNLOAD_DIR;
//
//                // 如果提供了下载目录，使用提供的目录
//                if (args.length > 2) {
//                    downloadDir = args[2];
//                }
//
//                log.info("查询并下载模式 - 批次号: " + batchId + ", 下载目录: " + downloadDir);
//                queryAndDownloadFile(batchId, downloadDir);
//            } else {
//                log.severe("查询模式需要提供批次号，例如: java ImagePlatformUploader query 批次号 [下载目录]");
//            }
//        } else {
//            // 上传模式
//            String filePath;
//            if (args.length > 0 && !"query".equalsIgnoreCase(args[0])) {
//                filePath = args[0];
//            } else {
//                filePath = "D:/chen/test.jpg"; // 默认文件路径
//            }
//
//            // 1. 首先测试网络连接
//            if (!testNetworkConnection()) {
//                return;
//            }
//
//            // 2. 验证文件
//            if (!validateFile(filePath)) {
//                return;
//            }
//
//            // 3. 执行上传（带重试机制和自动查询URL）
//            uploadImageWithRetry(filePath);
//        }
//    }
public static void main(String[] args) {

        // 如果没有参数，让用户选择模式
        System.out.println("请选择模式:");
        System.out.println("1. 上传文件");
        System.out.println("2. 查询并下载文件");

        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String choice = reader.readLine();

            if ("2".equals(choice)) {
                System.out.println("请输入批次号:");
                String batchId = reader.readLine();
                System.out.println("请输入下载目录 (默认: " + DEFAULT_DOWNLOAD_DIR + "):");
                String downloadDir = reader.readLine();
                if (downloadDir.trim().isEmpty()) {
                    downloadDir = DEFAULT_DOWNLOAD_DIR;
                }
                queryAndDownloadFile(batchId, downloadDir);
            } else {
                // 默认执行上传
                String filePath = "D:/chen/111.zip"; // 默认文件路径
                uploadImageWithRetry(filePath);
            }
        } catch (Exception e) {
            log.severe("输入错误: " + e.getMessage());
        }
    }


    /**
     * 测试网络连接是否通畅
     */
    private static boolean testNetworkConnection() {
        log.info("测试网络连接 " + IP + ":" + SOCKET_PORT + "...");
        try (Socket socket = new Socket(IP, SOCKET_PORT)) {
            log.info("网络连接测试成功 - 可以连接到 " + IP + ":" + SOCKET_PORT);
            return true;
        } catch (Exception e) {
            log.severe("网络连接失败 " + IP + ":" + SOCKET_PORT + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * 验证文件是否存在且可读
     */
    private static boolean validateFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            log.severe("文件路径为空");
            return false;
        }

        File file = new File(filePath);

        if (!file.exists()) {
            log.severe("文件不存在: " + filePath);
            return false;
        }

        if (!file.isFile()) {
            log.severe("路径不是文件: " + filePath);
            return false;
        }

        if (!file.canRead()) {
            log.severe("文件不可读: " + filePath);
            return false;
        }

        long fileSize = file.length();
        long maxFileSize = 5 * 1024 * 1024;

        if (fileSize == 0) {
            log.severe("文件大小为0: " + filePath);
            return false;
        }

        if (fileSize > maxFileSize) {
            log.severe("文件过大: " + fileSize + " 字节，最大支持: " + maxFileSize + " 字节");
            return false;
        }

        log.info("文件验证通过: " + filePath + " (大小: " + fileSize + " 字节)");
        return true;
    }

    /**
     * 上传文件到影像平台（带重试机制）
     */
    public static void uploadImageWithRetry(String filePath) {
        SunEcmClientApi clientApi = null;
        int retryCount = 0;
        final int MAX_RETRY = 2;
        String batchId = null;

        while (retryCount < MAX_RETRY) {
            try {
                log.info("开始上传文件到影像平台... (尝试 " + (retryCount + 1) + "/" + MAX_RETRY + ")");

                // 初始化客户端连接
                clientApi = new SunEcmClientSocketApiImpl(IP, SOCKET_PORT);
                log.info("已连接到影像平台服务器: " + IP + ":" + SOCKET_PORT);

                // 构建批次对象
                ClientBatchBean batch = createBatchBean(filePath);

                // 执行上传
                log.info("正在上传文件...");
                String result = clientApi.upload(batch, GROUP_NAME);

                // 处理结果
                batchId = handleUploadResult(result, filePath);

                if (batchId != null) {
                    // 上传成功，记录批次号和原始文件名
                    log.info("上传成功！批次号: " + batchId);
                }
                break; // 成功则退出循环

            } catch (Exception e) {
                retryCount++;
                analyzeAndLogError(e);

                if (retryCount < MAX_RETRY) {
                    log.info("等待5秒后重试...");
                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    log.severe("已达到最大重试次数，上传失败");
                }
            } finally {
                cleanup(clientApi);
            }
        }
    }

    /**
     * 分析并记录错误信息
     */
    private static void analyzeAndLogError(Exception e) {
        String errorMessage = e.getMessage();

        if (errorMessage != null) {
            if (errorMessage.contains("704") && errorMessage.contains("FileNotFoundException")) {
                log.severe("服务器存储错误 (错误码704): 服务器无法在指定路径创建文件");
                log.severe("这通常是服务器端配置问题，需要联系管理员解决");
            } else if (errorMessage.contains("Connection reset")) {
                log.severe("网络连接被重置: 可能是网络不稳定或服务器负载过高");
            } else {
                log.severe("上传过程中发生异常: " + errorMessage);
            }
        } else {
            log.severe("上传过程中发生异常: " + e.getClass().getName());
        }
    }

    /**
     * 创建批次Bean对象
     */
    private static ClientBatchBean createBatchBean(String filePath) {
        ClientBatchBean batch = new ClientBatchBean();
        batch.setModelCode(MODEL_CODE);
        batch.setUser(USER_NAME);
        batch.setPassWord(PASSWORD);
        batch.setBreakPoint(false);
        batch.setOwnMD5(false);
        batch.setIndex_Object(createIndexBean());
        batch.addDocument_Object(createFileBean(filePath));
        log.info("批次对象创建完成");
        return batch;
    }

    /**
     * 创建索引Bean对象
     */
    private static ClientBatchIndexBean createIndexBean() {
        ClientBatchIndexBean indexBean = new ClientBatchIndexBean();
        indexBean.setAmount("1");

        // 使用当前日期作为业务日期
        String currentDate = getCurrentDate();
        indexBean.addCustomMap("BUSI_START_DATE", currentDate);

        // 添加业务流水号 - 基于当前日期生成
        indexBean.addCustomMap("BUSI_SERIAL_NO", generateSerialNo());

        // 添加文件数量显示
        indexBean.addCustomMap("AMOUNT", "1");

        log.info("索引对象创建完成 - 业务日期: " + currentDate);
        return indexBean;
    }

    /**
     * 创建文件Bean对象
     */
    private static ClientBatchFileBean createFileBean(String filePath) {
        ClientBatchFileBean fileBean = new ClientBatchFileBean();
        fileBean.setFilePartName(FILE_PART_NAME);

        ClientFileBean clientFile = new ClientFileBean();
        clientFile.setFileName(filePath);
        clientFile.setFileFormat(getFileExtension(filePath));

        // 只设置必要的文件属性
        setFileAttributes(clientFile);

        fileBean.addFile(clientFile);
        log.info("文件对象创建完成");
        return fileBean;
    }

    /**
     * 设置文件的自定义属性 - 简化版，只保留必要属性
     */
    private static void setFileAttributes(ClientFileBean file) {
        // 只设置文件类型编号，其他属性都不需要
        file.addOtherAtt("BUSI_FILE_TYPE", FILE_TYPE);
    }

    /**
     * 处理上传结果，返回批次号
     */
    private static String handleUploadResult(String result, String filePath) {
        log.info("上传接口返回: " + result);

        if (result.startsWith("SUCC")) {
            String[] parts = result.split("<<::>>");
            if (parts.length > 1) {
                String batchId = parts[1];
                saveBatchId(batchId, filePath);
                return batchId; // 返回批次号
            }
        } else if (result.startsWith("FAIL")) {
            String[] parts = result.split("<<::>>");
            if (parts.length > 2) {
                log.severe("上传失败！批次号: " + parts[1] + ", 错误码: " + parts[2]);
            } else {
                log.severe("上传失败: " + result);
            }
        } else {
            log.warning("未知返回结果: " + result);
        }
        return null;
    }

    /**
     * 保存批次号和原始文件名信息
     */
    private static void saveBatchId(String batchId, String filePath) {
        try {
            String originalFileName = getFileNameWithExtension(filePath);
            String logMessage = String.format("批次号: %s, 原始文件名: %s, 上传时间: %s",
                    batchId, originalFileName, new Date().toString());

            // 将批次号和原始文件名保存到文件，便于后续查询时使用
            File historyFile = new File("upload_history.txt");
            try (FileWriter writer = new FileWriter(historyFile, true)) {
                writer.write(logMessage + "\n");
            }
            log.info("上传历史记录已经保存到："+historyFile.getAbsolutePath());

            log.info(logMessage);
        } catch (Exception e) {
            log.warning("保存批次号时发生错误: " + e.getMessage());
        }
    }

    /**
     * 清理资源
     */
    private static void cleanup(SunEcmClientApi clientApi) {
        if (clientApi != null) {
            try {
                log.info("资源清理完成");
            } catch (Exception e) {
                log.warning("清理资源时发生错误: " + e.getMessage());
            }
        }
    }

    /**
     * 获取当前日期字符串（格式：yyyyMMdd）
     */
    private static String getCurrentDate() {
        return new SimpleDateFormat("yyyyMMdd").format(new Date());
    }

    /**
     * 生成业务流水号
     * 格式：当前日期(8位) + 5位递增序列(00001-99999) = 13位
     */
    private static String generateSerialNo() {
        String currentDate = getCurrentDate();
        String sequenceStr = getFiveDigitSequence();
        String serialNo = currentDate + sequenceStr;
        log.info("生成业务流水号: " + serialNo);
        return serialNo;
    }

    /**
     * 获取5位递增序列号 (00001-99999)
     * 基于当前日期进行计数，支持持久化
     */
    private static synchronized String getFiveDigitSequence() {
        // 加载序列号
        loadSequence();

        String currentDate = getCurrentDate();

        // 如果日期变化或首次使用，重置序列号
        if (lastSequenceDate == null || !lastSequenceDate.equals(currentDate)) {
            currentSequence = 1;
            lastSequenceDate = currentDate;
            log.info("序列号重置，业务日期: " + currentDate + ", 序列号从: " + currentSequence + " 开始");
        } else {
            // 日期相同，递增序列号
            currentSequence++;
        }

        // 检查序列号是否超出范围
        if (currentSequence > 99999) {
            log.severe("序列号超出范围 (最大99999)，当前: " + currentSequence);
            currentSequence = 1; // 重置为1
        }

        // 保存序列号
        saveSequence();

        // 格式化为5位数字，不足补0
        String sequenceStr = String.format("%05d", currentSequence);

        return sequenceStr;
    }

    /**
     * 从文件加载序列号
     */
    private static void loadSequence() {
        try {
            File file = new File(SEQUENCE_FILE);
            if (file.exists()) {
                Properties props = new Properties();
                try (FileInputStream fis = new FileInputStream(file)) {
                    props.load(fis);
                    String savedDate = props.getProperty("lastSequenceDate");
                    String savedSequence = props.getProperty("currentSequence");

                    if (savedDate != null && savedSequence != null) {
                        lastSequenceDate = savedDate;
                        currentSequence = Integer.parseInt(savedSequence);
                        log.info("加载序列号: 日期=" + lastSequenceDate + ", 序列号=" + currentSequence);
                    }
                }
            }
        } catch (Exception e) {
            log.warning("加载序列号文件失败，使用默认值: " + e.getMessage());
            // 使用默认值
            currentSequence = 1;
            lastSequenceDate = getCurrentDate();
        }
    }

    /**
     * 保存序列号到文件
     */
    private static void saveSequence() {
        try {
            Properties props = new Properties();
            props.setProperty("lastSequenceDate", lastSequenceDate != null ? lastSequenceDate : getCurrentDate());
            props.setProperty("currentSequence", String.valueOf(currentSequence));

            try (FileOutputStream fos = new FileOutputStream(SEQUENCE_FILE)) {
                props.store(fos, "影像平台上传序列号配置");
            }

            log.info("保存序列号: 日期=" + lastSequenceDate + ", 序列号=" + currentSequence);
        } catch (Exception e) {
            log.warning("保存序列号文件失败: " + e.getMessage());
        }
    }

    /**
     * 查询并下载文件
     * @param batchId 批次号
     * @param downloadDir 下载目录
     */
    public static void queryAndDownloadFile(String batchId, String downloadDir) {
        SunEcmClientApi clientApi = null;
        try {
            log.info("开始查询文件URL，批次号: " + batchId);

            clientApi = new SunEcmClientSocketApiImpl(IP, SOCKET_PORT);

            ClientBatchBean queryBatch = new ClientBatchBean();
            queryBatch.setModelCode(MODEL_CODE);
            queryBatch.setUser(USER_NAME);
            queryBatch.setPassWord(PASSWORD);

            // 设置批次号
            queryBatch.getIndex_Object().setContentID(batchId);

            // 设置业务日期（使用当前日期）
            queryBatch.getIndex_Object().addCustomMap("BUSI_START_DATE", getCurrentDate());

            // 执行查询
            log.info("发送查询请求...");
            String resultMsg = clientApi.queryBatch(queryBatch, GROUP_NAME);

            // 解析查询结果，提取URL并下载文件
            parseAndDownloadFile(resultMsg, batchId, downloadDir);

        } catch (Exception e) {
            log.severe("查询文件失败: " + e.getMessage());
            e.printStackTrace();
        } finally {
            cleanup(clientApi);
        }
    }

    /**
     * 解析查询结果并下载文件
     */
    private static void parseAndDownloadFile(String xmlResult, String batchId, String downloadDir) {
        try {
            log.info("查询结果XML: " + xmlResult);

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

                        log.info("文件访问URL: " + fileUrl);

                        // 如果URL是相对路径，可能需要添加服务器地址
                        if (!fileUrl.startsWith("http")) {
                            // 尝试构造完整URL
                            String fullUrl = "http://" + IP + ":9080" + (fileUrl.startsWith("/") ? "" : "/") + fileUrl;
                            log.info("完整文件URL: " + fullUrl);
                            fileUrl = fullUrl;
                        }

                        // 获取原始文件名
                        String originalFileName = getOriginalFileNameFromHistory(batchId);
                        if (originalFileName == null) {
                            // 如果找不到原始文件名，使用批次号作为文件名
                            originalFileName = batchId + ".file";
                            log.warning("未找到原始文件名，使用批次号作为文件名: " + originalFileName);
                        } else {
                            log.info("使用原始文件名: " + originalFileName);
                        }

                        // 确保下载目录存在
                        File dir = new File(downloadDir);
                        if (!dir.exists()) {
                            dir.mkdirs();
                            log.info("创建下载目录: " + downloadDir);
                        }

                        // 构建完整保存路径
                        String fullSavePath = downloadDir + File.separator + originalFileName;

                        // 下载文件
                        downloadFromUrl(fileUrl, fullSavePath);

                    }
                }
            } else {
                log.warning("未在返回结果中找到URL，可能是文件尚未处理完成或批次号不正确");
                log.info("建议稍后重试或联系管理员确认批次号");
            }

        } catch (Exception e) {
            log.severe("解析URL并下载文件失败: " + e.getMessage());
        }
    }

    /**
     * 从上传历史中获取原始文件名
     */
    private static String getOriginalFileNameFromHistory(String batchId) {
        try {
            File historyFile = new File("upload_history.txt");
            if (historyFile.exists()) {
                try (BufferedReader reader = new BufferedReader(new FileReader(historyFile))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        if (line.contains(batchId) && line.contains("原始文件名:")) {
                            // 提取原始文件名
                            String[] parts = line.split(",");
                            for (String part : parts){
                                if(part.contains("原始文件名:")){
                                    String fileNamePart = part.split(":")[1].trim();
                                    log.info("解析到的文件名是："+fileNamePart);
                                    return fileNamePart;
                                }
                            }

                        }
                    }
                }
            }
        } catch (Exception e) {
            log.warning("读取上传历史失败: " + e.getMessage());
        }
        return null;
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

                    log.info("文件下载成功: " + savePath + " (大小: " + totalBytes + " 字节)");
                    log.info("文件已保存到: " + savePath);
                }
            } else {
                log.severe("下载失败，HTTP响应码: " + responseCode);
            }

            connection.disconnect();

        } catch (Exception e) {
            log.severe("下载文件失败: " + e.getMessage());
            throw new RuntimeException("下载失败", e);
        }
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
     * 获取包含扩展名的完整文件名
     */
    private static String getFileNameWithExtension(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return "unknown";
        }
        File file = new File(filePath);
        return file.getName();
    }



}