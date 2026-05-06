package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import java.io.*;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.adtec.cache.cacheagent.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineFileImportReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppOfflineFileImportResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineTmplDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineTmplDtlDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflineFileImportService {
    // 单例模式
    private static MLppOfflineFileImportService inst = null;

    private MLppOfflineFileImportService() {
    }

    public static synchronized MLppOfflineFileImportService getInstance() {
        if (inst == null) {
            inst = new MLppOfflineFileImportService();
        }
        return inst;
    }

    public MLppOfflineFileImportResDTO importOfflineFile(MLppOfflineFileImportReqDTO reqDTO) throws Exception {
        String logFile = PubUtil.getLogFile();
        if (!reqDTO.getFileName().endsWith("xls") && !reqDTO.getFileName().endsWith("xlsx")
                && !reqDTO.getFileName().endsWith("txt") && !reqDTO.getFileName().endsWith("TXT")) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件名不合法");
        }
        MLppOfflineFileImportResDTO resDTO = new MLppOfflineFileImportResDTO();
        // 根据业务编号获取配置的模板字段明细
        List<OfflineTmplDtlDO> lists = OfflineTmplDtlDao.getInstance().listOfflineTmplDtlDO(reqDTO.getBusiNo());
        if (lists == null || lists.size() == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "模板配置为空，请检查模板配置表");
        }

        // 检查收费项目是否存在。
        OfflineProjDO whereOfflineProjDO = new OfflineProjDO();
        whereOfflineProjDO.setBusiNo(reqDTO.getBusiNo());
        whereOfflineProjDO.setProjName(reqDTO.getProjName());
        OfflineProjDO offlineProjDO = OfflineProjDao.getInstance().getOfflineProjDO(whereOfflineProjDO);
        if (offlineProjDO == null) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "收费项目不存在。");
        }

        List<String> keyList = new ArrayList<String>();
        List<String> keyNameList = new ArrayList<String>();
        for (OfflineTmplDtlDO dtlDo : lists) {
            keyList.add(dtlDo.getKeyNo());
            keyNameList.add(dtlDo.getKeyDesc());
        }
        TrcLog.info(logFile, "模板配置字段列表为：" + keyList.toString());
        TrcLog.info(logFile, "模板描述配置字段列表为：" + keyNameList.toString());
        // 校验模板必须包括字段是否为空。序号和金额必须配置。
        boolean serFlg = false;
        boolean amtFlg = false;
        for (String key : keyList) {
            if ("SUB_SER".equals(key)) {
                serFlg = true;
            } else if ("TOT_AMT".equals(key)) {
                amtFlg = true;
            }
        }
        if (!serFlg) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "序号为模板必配字段，请先进行配置");
        }

        if (!amtFlg) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "金额为模板必配字段，请先进行配置");
        }

        // 检查批次信息是否存在
        OfflineCtrlDO ctrlDo = new OfflineCtrlDO();
        ctrlDo.setBusiNo(reqDTO.getBusiNo());
        ctrlDo.setProjName(reqDTO.getProjName());
        ctrlDo.setOweMonth(reqDTO.getOweMonth());
        OfflineCtrlDO offlineCtrlDO = OfflineCtrlDao.getInstance().getOfflineCtrlDO(ctrlDo);
        /**
         * 最新需求，可以分多批次导入，因此不判断是否多次导入了。
         **/
        if (offlineCtrlDO == null) {
            offlineCtrlDO = new OfflineCtrlDO();
            offlineCtrlDO.setBusiNo(reqDTO.getBusiNo());
            offlineCtrlDO.setProjName(reqDTO.getProjName());
            offlineCtrlDO.setOweMonth(reqDTO.getOweMonth());
            offlineCtrlDO.setBusiName(reqDTO.getBusiName());
            offlineCtrlDO.setFileName(reqDTO.getFileName());
            offlineCtrlDO.setStat(OfflineCtrlDO.STAT_DOING);
            offlineCtrlDO.setCrtDate(DateTool.getNowDate());
            offlineCtrlDO.setStrDate(reqDTO.getStrDate());
            offlineCtrlDO.setEndDate(reqDTO.getEndDate());
            OfflineCtrlDao.getInstance().insertOfflineCtrl(offlineCtrlDO);
        } else {
            if (OfflineCtrlDO.STAT_DOING.equals(offlineCtrlDO.getStat())) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "相同收费周期的文件正在导入中，请等待导入完成后再提交。");
            } else {
                offlineCtrlDO.setStat(OfflineCtrlDO.STAT_DOING);
                OfflineCtrlDao.getInstance().updateOfflineCtrl(offlineCtrlDO, offlineCtrlDO);
            }
        }

        OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
        whereOfflineDtlDO.setBusiNo(reqDTO.getBusiNo());
        whereOfflineDtlDO.setProjName(reqDTO.getProjName());
        whereOfflineDtlDO.setOweMonth(reqDTO.getOweMonth());
        whereOfflineDtlDO.setFileName(reqDTO.getFileName());

        String errMsg = "";
        try {
            // 1、下载文件
            String localFullName = downloadOfflineFile(reqDTO);
            TrcLog.info(logFile, "本地文件：" + localFullName + ", 下载完成");
            localFullName = localFullName.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
            File file = new File(localFullName);
            if (!file.exists()) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "数据文件不存在");
            }
            //标记offlineCtrlDO是否存在


            try {
                // 2、解析文件；行外使用txt格式，行内使用excel格式。
                if (!reqDTO.getFileName().endsWith("txt") && !reqDTO.getFileName().endsWith("TXT")) {
                    readXlsDealExcel(localFullName, reqDTO, keyList, keyNameList, offlineCtrlDO.getTotNum() + 1);
                } else {
                    readXlsDealTxt(localFullName, reqDTO, keyList, keyNameList, offlineCtrlDO.getTotNum() + 1);
                }
            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
                //如果解析文件入库失败 将该标志置为false 防止finally修改的时候报错
                if (e instanceof BaseException) {
                    errMsg = ((BaseException) e).getErrorDesc();
                } else {
                    errMsg = e.getMessage();
                }
                throw e;
            }
            // 3、汇总更新任务表
            List<Map<String, Object>> countList = OfflineDtlDao.getInstance().countOfflineDtl(whereOfflineDtlDO);
            long totNum = 0L;
            double totAmt = 0.00;
            if (countList.size() > 0) {
                Object object = countList.get(0).get("TOT_NUM");
                if (object != null) {
                    totNum = Long.parseLong("" + object);
                }
                offlineCtrlDO.setTotNum(totNum);
                object = countList.get(0).get("TOT_AMT");
                if (object != null) {
                    totAmt = Double.parseDouble("" + object);
                }
                offlineCtrlDO.setTotAmt(totAmt);
            }
            errMsg = "文件导入成功";
            resDTO.setTotNum(totNum);
            resDTO.setTotAmt(totAmt);
            resDTO.setRetMsg(errMsg);
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        } finally {
            OfflineCtrlDO hasExistedCtrlDO = OfflineCtrlDao.getInstance().getOfflineCtrlDO(ctrlDo);
            if(null != hasExistedCtrlDO){
                //ctrlDo
                // 状态都置为成功。
                ctrlDo.setStat(OfflineCtrlDO.STAT_SUCC);
                ctrlDo.setStrDate(reqDTO.getStrDate());
                ctrlDo.setEndDate(reqDTO.getEndDate());
                if (errMsg.length() > 80) {
                    errMsg = errMsg.substring(0, 80);
                }

                ctrlDo.setRetMsg(errMsg);
                OfflineCtrlDao.getInstance().updateOfflineCtrl(ctrlDo, ctrlDo);
            }
            DBUtil.commit();
        }

        return resDTO;
    }

    /**
     * 下载脱机缴费账单文件
     *
     * @param reqDTO
     * @return
     */
    public String downloadOfflineFile(MLppOfflineFileImportReqDTO reqDTO) {
        String orgFileName = reqDTO.getFileName().replace("\\", File.separator);
        String fileName = orgFileName;
        int idx = fileName.lastIndexOf("/");
        if (idx != -1) {
            fileName = fileName.substring(idx + 1);
        }
        String localPath = System.getenv("HOME") + File.separator + "print" + File.separator + DateTool.getNowDate()
                + File.separator + reqDTO.getBusiNo() + File.separator + reqDTO.getOweMonth() + File.separator;

        LppsUtils.creatFilePath(localPath);
        LppsUtils.ftpBankdownloadFile(localPath, orgFileName, "utf8");

        return localPath + fileName;
    }

    public static void readXlsDealExcel(String fileName, MLppOfflineFileImportReqDTO reqDTO, List<String> keyList,
                                        List<String> keyNameList, long ser) throws IOException {
        String logFile = PubUtil.getLogFile();
        InputStream inputStream = new FileInputStream(fileName);
        Workbook workbook = null;
        if (fileName.endsWith("xls")) {
            workbook = new HSSFWorkbook(inputStream);
        } else if (fileName.endsWith("xlsx")) {
            workbook = new XSSFWorkbook(inputStream);
        }
        OfflineDtlDao instance = OfflineDtlDao.getInstance();
        OfflineDtlDO offlineDtlDO2 = new OfflineDtlDO();

        try {
            // 获取第一个sheet
            Sheet sheet = workbook.getSheetAt(0);
            // 循环获取每一行
            int num = sheet.getPhysicalNumberOfRows();
            if (num > 10001) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件明细条数不能大于1万条，请修改后再次提交");
            }

            TrcLog.info(logFile, "文件共有" + num + "行数据需要处理");
            offlineDtlDO2.setBusiNo(reqDTO.getBusiNo());
            offlineDtlDO2.setBusiName(reqDTO.getBusiName());
            offlineDtlDO2.setCrtDate(DateTool.getNowDate());
            offlineDtlDO2.setProjName(reqDTO.getProjName());
            offlineDtlDO2.setOweMonth(reqDTO.getOweMonth());
            offlineDtlDO2.setStat(OfflineDtlDO.STAT_WAIT_PAY);
            offlineDtlDO2.setOperStat(OfflineDtlDO.OPER_STAT_DEFAULT);
            offlineDtlDO2.setFileName(reqDTO.getFileName());
            offlineDtlDO2.setProjTp(reqDTO.getProjTp());
            offlineDtlDO2.setStrDate(reqDTO.getStrDate());
            offlineDtlDO2.setEndDate(reqDTO.getEndDate());
            // 利用反射获取对应字段的set方法
            List<Method> methods = getMethodList(offlineDtlDO2, keyList);
            for (int i = 0; i < num; i++) {
                OfflineDtlDO offlineDtlDO1 = new OfflineDtlDO();
                offlineDtlDO1.setBusiNo(reqDTO.getBusiNo());
                offlineDtlDO1.setBusiName(reqDTO.getBusiName());
                offlineDtlDO1.setCrtDate(DateTool.getNowDate());
                offlineDtlDO1.setProjName(reqDTO.getProjName());
                offlineDtlDO1.setOweMonth(reqDTO.getOweMonth());
                offlineDtlDO1.setStat(OfflineDtlDO.STAT_WAIT_PAY);
                offlineDtlDO1.setOperStat(OfflineDtlDO.OPER_STAT_DEFAULT);
                offlineDtlDO1.setFileName(reqDTO.getFileName());
                offlineDtlDO1.setProjTp(reqDTO.getProjTp());
                //缴费开始日期、缴费截止日期
                offlineDtlDO1.setStrDate(reqDTO.getStrDate());
                offlineDtlDO1.setEndDate(reqDTO.getEndDate());
                Row row = sheet.getRow(i);
                if (row == null) {
                    break;
                }
                TrcLog.info(logFile, "开始处理第" + i + "行数据");
                int cellNum = row.getPhysicalNumberOfCells();
                int max = (cellNum > keyList.size() ? keyList.size() : cellNum);

                if (i == 0) {
                    TrcLog.info(logFile, "表头数据");
                    // 新增校验表头信息，防止excel中数据域系统的对应字段值不一致，导致数据出现问题。
                    if (cellNum != keyList.size()) {
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件实际列数与系统设置模板列数不一致，请检查后再次导入");
                    }
                    for (int j = 0; j < cellNum; j++) {
                        Cell cell = row.getCell(j);
                        String cellVal = cell.getStringCellValue();
                        TrcLog.info(logFile, "文件表头中第[%d]列字段名称为[%s]", (j + 1), cellVal);
                        if (StringTool.isNullOrEmpty(cellVal)) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件第" + (j + 1) + "列表头不能为空");
                        }
                        if (!cellVal.contains(keyNameList.get(j))) {
                            TrcLog.info(logFile, "模板中第[%d]列字段名称为[%s]", (j + 1), keyNameList.get(j));
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件第" + (j + 1) + "列表头与系统设置名称不一致，请检查");
                        }
                    }
                    TrcLog.info(logFile, "表头数据检查完成");
                    continue;
                } else {
                    // 循环给表对象赋值。

                    for (int j = 0; j < max; j++) {
                        try {
                            Cell cell = row.getCell(j);
                            cell.setCellType(CellType.STRING);
                            String cellVal = cell.getStringCellValue();
                            Object val = cellVal;
                            if (keyList.get(j).contains("AMT")) {
                                cellVal = cellVal.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ","");
                                if (val.equals("")) {
                                    cellVal = "0.00";
                                }
                                val = new BigDecimal(cellVal).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
                            } else if (keyList.get(j).contains("NUM")) {
                                val = Long.parseLong(cellVal);
                            } else if (keyList.get(j).contains("SUB_SER")) {
                                cellVal = cellVal.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ","");
                                val = Long.parseLong(cellVal);
                            } else if(keyList.get(j).equals("PHONE_NO") || keyList.get(j).equals("STU_ID")){
                                val = cellVal.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ","");
                            }
                            TrcLog.log(logFile, "第" + j + "列，值为:" + val);

                            Method method = methods.get(j);
                            method.setAccessible(true);
                            method.invoke(offlineDtlDO1, val);
                            // 序号从excel文件中获取，不需要自行控制了
//							offlineDtlDO.setSubSer(ser);
                        } catch (Exception e) {
                            e.printStackTrace(BaseLog.getExpOut());
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件第" + (i + 1) + "行数据有问题，请检查。");
                        }
                    }
                    // 第一行数据，检查序号是否重复。
                    if (i == 1) {
                        OfflineDtlDO offlineDtlDOSer = instance.getOfflineDtlDOSer(offlineDtlDO1);
                        if (offlineDtlDOSer != null) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
                                    "文件明细中序号" + offlineDtlDO1.getSubSer() + "已导入，请先核实后修改文件数据。");
                        }
                    }
                    // 实际金额等于总金额。
                    offlineDtlDO1.setPrctlAmt(LppsUtils.sub(offlineDtlDO1.getTotAmt(), offlineDtlDO1.getDctAmt()));
                    offlineDtlDO1.setPayNo(offlineDtlDO1.getStuId());
                    if (LppsUtils.compareZeroAmt(offlineDtlDO1.getPrctlAmt()) <= 0) {
                        String errMsg = "文件明细中第" + (i + 1) + "行中缴费金额应大于优惠金额";
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, errMsg);
                    }
                    // 登记数据库
                    try {
                        instance.insertOfflineDtl(offlineDtlDO1);
                    } catch (Exception e) {
                        String errMsg = "";
                        if (e.getMessage().contains("违反唯一索引")) {
                            errMsg = "文件明细中序号为" + offlineDtlDO1.getSubSer() + "或学号为" + offlineDtlDO1.getStuId() + "已存在，请修改文件内容后再次提交";
                        } else {
                            Pattern pattern = Pattern.compile("列\\[(.*?)\\]");
                            Matcher matcher = pattern.matcher(e.getMessage());
                            String column = "";
                            String columnName = "";
                            if (matcher.find()) {
                                column = matcher.group(1);
                            }
                            TrcLog.info(logFile, "column=" + column);
                            if (!StringTool.isNullOrEmpty(column)) {
                                for (int k = 0; k < keyList.size(); k++) {
                                    if (keyList.get(k).equals(column)) {
                                        columnName = keyNameList.get(k);
                                        break;
                                    }
                                }
                            }
                            TrcLog.info(logFile, "columnName=" + columnName);
                            if (!StringTool.isNullOrEmpty(columnName)) {
                                errMsg = "文件第" + (i + 1) + "行数据[" + columnName + "]字段超长";
                            } else {
                                errMsg = "文件明细中第" + (i + 1) + "行数据导入失败，请检查";
                            }
                        }
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, errMsg);
                    }
                    ser++;
                    if (i % 500 == 0) {
                        DBUtil.commit();
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            DBUtil.rollback();
            // 删除已经提交的数据    
            offlineDtlDO2.setFileName(reqDTO.getFileName());
            instance.deleteBatOfflineDtl(offlineDtlDO2);
            throw e;
        } finally {
            if (workbook != null) {
                workbook.close();
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    TrcLog.error(PubUtil.getLogFile(), "关闭异常");
                }
            }
        }
    }

    /**
     * 解析txt格式账单
     *
     * @param fileName
     * @param reqDTO
     * @param keyList
     * @param keyNameList
     * @param ser
     * @throws IOException
     */
    public static void readXlsDealTxt(String fileName, MLppOfflineFileImportReqDTO reqDTO, List<String> keyList,
                                      List<String> keyNameList, long ser) throws IOException {
        String logFile = PubUtil.getLogFile();

        OfflineDtlDao instance = OfflineDtlDao.getInstance();
        BufferedReader br = null;
        FileInputStream fin = null;
        // 文件编码
        String fileEncoding = "GBK";
        String SPLIT_MARK = "\t";

        OfflineDtlDO offlineDtlDO2 = new OfflineDtlDO();
        offlineDtlDO2.setBusiNo(reqDTO.getBusiNo());
        offlineDtlDO2.setBusiName(reqDTO.getBusiName());
        offlineDtlDO2.setCrtDate(DateTool.getNowDate());
        offlineDtlDO2.setProjName(reqDTO.getProjName());
        offlineDtlDO2.setOweMonth(reqDTO.getOweMonth());
        offlineDtlDO2.setStat(OfflineDtlDO.STAT_WAIT_PAY);
        offlineDtlDO2.setOperStat(OfflineDtlDO.OPER_STAT_DEFAULT);
        offlineDtlDO2.setFileName(reqDTO.getFileName());
        offlineDtlDO2.setProjTp(reqDTO.getProjTp());
        offlineDtlDO2.setStrDate(reqDTO.getStrDate());
        offlineDtlDO2.setEndDate(reqDTO.getEndDate());
        try {
            //统计txt的文件行数 不允许超过1w条
            cuontTxtLine(fileName);
            fin = new FileInputStream(fileName);
            br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
//			if (br == null) {
//				throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + fileName + "异常");
//			}
            String line = null;

            int i = 0;
            while ((line = br.readLine()) != null) {
                if (line.trim().length() == 0) {
                    continue;
                }
                OfflineDtlDO offlineDtlDO1 = new OfflineDtlDO();
                offlineDtlDO1.setBusiNo(reqDTO.getBusiNo());
                offlineDtlDO1.setBusiName(reqDTO.getBusiName());
                offlineDtlDO1.setCrtDate(DateTool.getNowDate());
                offlineDtlDO1.setProjName(reqDTO.getProjName());
                offlineDtlDO1.setOweMonth(reqDTO.getOweMonth());
                offlineDtlDO1.setStat(OfflineDtlDO.STAT_WAIT_PAY);
                offlineDtlDO1.setOperStat(OfflineDtlDO.OPER_STAT_DEFAULT);
                offlineDtlDO1.setFileName(reqDTO.getFileName());
                offlineDtlDO1.setProjTp(reqDTO.getProjTp());
                offlineDtlDO1.setStrDate(reqDTO.getStrDate());
                offlineDtlDO1.setEndDate(reqDTO.getEndDate());
                offlineDtlDO1.setDctAmt(0);
                i++;
                String[] colArray = line.split(SPLIT_MARK, -1);
                TrcLog.info(logFile, "解析文件有" + colArray.length + "列");

                // 新增校验表头信息，防止文件中数据域系统的对应字段值不一致，导致数据出现问题。
                if (i == 1) {
                    if (colArray.length != keyNameList.size()) {
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件列表头与系统设置名称不一致，请检查");
                    }
                    for (int j = 0; j < colArray.length; j++) {
                        String cellVal = colArray[j];
                        TrcLog.info(logFile, "文件表头中第[%d]列字段名称为[%s]", (j + 1), cellVal);
                        if (StringTool.isNullOrEmpty(cellVal)) {
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件第" + (j + 1) + "列表头不能为空");
                        }
                        if (!cellVal.contains(keyNameList.get(j))) {
                            TrcLog.info(logFile, "模板中第[%d]列字段名称为[%s]", (j + 1), keyNameList.get(j));
                            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件第" + (j + 1) + "列表头与系统设置名称不一致，请检查");
                        }
                    }
                    TrcLog.info(logFile, "表头数据检查完成");
                    continue;
                }

                // 利用反射获取对应字段的set方法
                List<Method> methods = getMethodList(offlineDtlDO2, keyList);
                // 循环给表对象赋值。
                for (int j = 0; j < colArray.length; j++) {
                    try {
                        String cellVal = colArray[j];
                        Object val = cellVal;
                        if (keyList.get(j).contains("AMT")) {
                            cellVal = cellVal.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ","");
                            if (val.equals("")) {
                                cellVal = "0.00";
                            }
                            val = new BigDecimal(cellVal).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
                        } else if (keyList.get(j).contains("NUM")) {
                            val = Long.parseLong(cellVal);
                        } else if (keyList.get(j).contains("SUB_SER")) {
                            cellVal = cellVal.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ","");
                            val = Long.parseLong(cellVal);
                        } else if(keyList.get(j).equals("PHONE_NO") || keyList.get(j).equals("STU_ID")){
                            val = cellVal.replaceAll("\n", "").replaceAll("\r", "").replaceAll(" ","");
                        }
                        TrcLog.log(logFile, "第" + j + "列，值为:" + val);

                        Method method = methods.get(j);
                        method.setAccessible(true);
                        method.invoke(offlineDtlDO1, val);
                        // 序号从文件中获取，不需要自行控制了
//						offlineDtlDO.setSubSer(ser);
                    } catch (Exception e) {
                        e.printStackTrace(BaseLog.getExpOut());
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件第" + i + "行数据有问题，请检查。");
                    }
                }
                // 第一行数据，检查序号是否重复。
                if (i == 2) {
                    OfflineDtlDO offlineDtlDOSer = instance.getOfflineDtlDOSer(offlineDtlDO1);
                    if (offlineDtlDOSer != null) {
                        throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,
                                "文件明细中序号" + offlineDtlDO1.getSubSer() + "已导入，请先核实后修改文件数据。");
                    }
                }
                // 实际金额等于总金额减去优惠金额。
                offlineDtlDO1.setPrctlAmt(LppsUtils.sub(offlineDtlDO1.getTotAmt(), offlineDtlDO1.getDctAmt()));
                offlineDtlDO1.setPayNo(offlineDtlDO1.getStuId());
                if (LppsUtils.compareZeroAmt(offlineDtlDO1.getPrctlAmt()) <= 0) {
                    String errMsg = "文件明细中第" + i + "行中缴费金额应大于优惠金额";
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, errMsg);
                }
                try {
                    // 登记数据库
                    instance.insertOfflineDtl(offlineDtlDO1);
                } catch (Exception e) {
                    String errMsg = "";
                    if (e.getMessage().contains("违反唯一索引")) {
                        errMsg = "文件明细中序号为" + offlineDtlDO1.getSubSer() + "或学号为" + offlineDtlDO1.getStuId() + "已存在，请修改文件内容后再次提交";
                    } else {
                        Pattern pattern = Pattern.compile("列\\[(.*?)\\]");
                        Matcher matcher = pattern.matcher(e.getMessage());
                        String column = "";
                        String columnName = "";
                        if (matcher.find()) {
                            column = matcher.group(1);
                        }
                        TrcLog.info(logFile, "column=" + column);
                        if (!StringTool.isNullOrEmpty(column)) {
                            for (int k = 0; k < keyList.size(); k++) {
                                if (keyList.get(k).equals(column)) {
                                    columnName = keyNameList.get(k);
                                    break;
                                }
                            }
                        }
                        TrcLog.info(logFile, "columnName=" + columnName);
                        if (!StringTool.isNullOrEmpty(columnName)) {
                            errMsg = "文件第" + i + "行数据[" + columnName + "]字段超长";
                        } else {
                            errMsg = "文件明细中第" + i  + "行数据导入失败，请检查";
                        }
                    }
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, errMsg);
                }
                ser++;
                if (i % 500 == 0) {
                    DBUtil.commit();
                }
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            DBUtil.rollback();
            // 删除已经提交的数据
            offlineDtlDO2.setFileName(reqDTO.getFileName());
            instance.deleteBatOfflineDtl(offlineDtlDO2);
            throw e;
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (Exception e) {
                TrcLog.error(logFile, "关闭文件流异常");
            }
            try {
                if (fin != null) {
                    fin.close();
                }
            } catch (Exception e) {
                TrcLog.error(logFile, "关闭文件流异常");
            }
        }
    }

    /**
     * 统计txt的行数
     *
     * @param fileName
     * @throws IOException
     */
    private static void cuontTxtLine(String fileName) throws IOException {
        String logFile = PubUtil.getLogFile();
        FileInputStream fin = null;
        BufferedReader brCountLine = null;
        try {
            fin = new FileInputStream(fileName);
            brCountLine = new BufferedReader(new InputStreamReader(fin, StandardCharsets.UTF_8));
            String countLine = null;
            int count = 0;
            while ((countLine = brCountLine.readLine()) != null) {
                if (!StringTool.isNullOrEmpty(countLine)) {
                    count++;
                }
                //第一行的数据是表头数据
                if (count == 10002) {
                    throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件明细条数不能大于1万条，请修改后再次提交");
                }
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        } finally {
            try {
                if (brCountLine != null) {
                    brCountLine.close();
                }
            } catch (Exception e) {
                TrcLog.error(logFile, "关闭文件流异常");
            }
            if(null != fin){
                try {
                    fin.close();
                } catch (IOException e) {
                    TrcLog.error(logFile, "关闭文件流异常");
                }
            }
        }
    }

    /**
     * 根据配置模板的字段名获取表对象调用的set方法名 数组
     *
     * @param projDO
     * @param listKeys
     * @return
     */
    public static List<Method> getMethodList(Object projDO, List<String> listKeys) {
        try {
            Method[] methods = projDO.getClass().getMethods();
            List<Method> m = new ArrayList<Method>(listKeys.size());
            for (int j = 0; j < listKeys.size(); j++) {
                String key = listKeys.get(j);
                for (int i = 0; i < methods.length; i++) {
                    if (("set" + key.replace("_", "")).toUpperCase().equals(methods[i].getName().toUpperCase())) {
                        m.add(methods[i]);
                        break;
                    }
                }
            }
            return m;
        } catch (Exception e) {
            return null;
        }
    }
}
