package com.adtec.starring_abf.busi.mlpp.pub.offline.service;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppSmsBatNoticeReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.offline.MLppSmsBatNoticeResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.MLppParamDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.dao.MlppParaDao;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.MlppParaDO;
import com.adtec.starring_abf.busi.mlpp.util.FtpUtil;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class MLppSmsBatNoticeService {
    // 单例模式
    private static MLppSmsBatNoticeService inst = null;
    private static String SMS_FTP_PARAM = "SMS_FTP_PARAM";

    private MLppSmsBatNoticeService() {
    }

    public static synchronized MLppSmsBatNoticeService getInstance() {
        if (inst == null) {
            inst = new MLppSmsBatNoticeService();
        }
        return inst;
    }

    /**
     * 短信一键通知
     * @param reqDTO
     * @return
     */
    public MLppSmsBatNoticeResDTO sendBatNotice(MLppSmsBatNoticeReqDTO reqDTO) {

        String logFile = PubUtil.getLogFile();

        MlppParaDO mlppParaDO = MlppParaDao.getInstance().getMlppParaDO("PAY_TIME_LIMIT");
        String payTime = mlppParaDO.getParaVal();
        String strTime = payTime.split(";")[0];
        String endTime = payTime.split(";")[1];
        String nowTime = CommUtil.getCurTime();
        if (nowTime.compareTo(endTime) > 0 || nowTime.compareTo(strTime) < 0){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "一键短信通知功能仅在指定时间段内(" + payTime.split(";")[2]+ "~"+ payTime.split(";")[3] + ")使用");
        }
        String phoneNo = reqDTO.getPhoneNo();
        MLppSmsBatNoticeResDTO resDTO = new MLppSmsBatNoticeResDTO();
        OfflineCtrlDao ctrlDao = OfflineCtrlDao.getInstance();
        OfflineDtlDO dtlDO = new OfflineDtlDO();
        //未锁定状态的批次信息
        OfflineCtrlDO ctrlDO = new OfflineCtrlDO();

        //获取当日日期
        String nowDate = DateTool.getNowDate();
        ctrlDO.setBusiNo(reqDTO.getBusiNo());
        ctrlDO.setProjName(reqDTO.getProjName());
        ctrlDO.setOweMonth(reqDTO.getOweMonth());
        ctrlDO.setLockStat(ChkTaskDO.LOCK_NO);
        try {
            OfflineCtrlDO offlineCtrlDO = ctrlDao.getOfflineCtrlDO(ctrlDO);
            if(null == offlineCtrlDO){
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日该批次正在发送短信提醒,请稍等");
            }
            if (!StringTool.isNullOrEmpty(offlineCtrlDO.getShortRmrk()) && offlineCtrlDO.getShortRmrk().compareTo(nowDate)>=0){
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日该批次已发送短信提醒,不可重复发送");
            }

        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }
        dtlDO.setBusiNo(reqDTO.getBusiNo());
        dtlDO.setProjName(reqDTO.getProjName());
        dtlDO.setOweMonth(reqDTO.getOweMonth());
        dtlDO.setStat(OfflineDtlDO.STAT_WAIT_PAY);
        dtlDO.setStrDate(nowDate);
        dtlDO.setEndDate(nowDate);
        //锁定状态的对象
        OfflineCtrlDO ctrlDO1 = new OfflineCtrlDO();
        BeanUtils.copyProperties(ctrlDO,ctrlDO1);
        ctrlDO1.setLockStat(ChkTaskDO.LOCK_YES);
        boolean lock = false;
        try {
            int rec = ctrlDao.updateOfflineCtrl(ctrlDO1, ctrlDO);
            if (rec != 1) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当日该批次正在发送短信提醒,请稍等");
            }
            lock = true;
            //生成批量文件excel
            createSmsReqFile(dtlDO,phoneNo);
            //格式   手机号 + 内容（短信内容） + 定时时间（不填写是发送即时短信）
            //将文件上传到短信平台的对应目录
            ctrlDO.setShortRmrk(nowDate);
        }catch (Exception e){
            e.printStackTrace(BaseLog.getExpOut());
            throw e;
        }finally {
            if(lock){
                ctrlDao.updateOfflineCtrl(ctrlDO,ctrlDO1);
                DBUtil.commit();
            }
        }
        resDTO.setFlg("Y");
        return resDTO;
    }

    /**
     * 生成批量短信请求文件
     * @param dtlDO
     * @param phoneNo
     */
    private void createSmsReqFile(OfflineDtlDO dtlDO,String phoneNo) {
        String logFile = PubUtil.getLogFile();
        OfflineDtlDao dtlDao = OfflineDtlDao.getInstance();
        List<OfflineDtlDO> offlineDtlDOS = dtlDao.listOfflineDtlDO(dtlDO);
        if(CollectionUtils.isEmpty(offlineDtlDOS)){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当前日期不在该批次缴费时间段内或当前批次不存在未缴费明细,无法通知");
        }
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet();

        CellStyle cellStyle = workbook.createCellStyle();
        DataFormat dataFormat = workbook.createDataFormat();
        cellStyle.setDataFormat(dataFormat.getFormat("@"));

        Row row = sheet.createRow(0);
        Cell cell = row.createCell(0);
        cell.setCellStyle(cellStyle);
        cell.setCellValue("手机号");
        cell = row.createCell(1);
        cell.setCellStyle(cellStyle);
        cell.setCellValue("内容");
        cell = row.createCell(2);
        cell.setCellStyle(cellStyle);
        cell.setCellValue("定时时间");
        int i = 1;
        for (OfflineDtlDO offlineDtlDO : offlineDtlDOS) {
            row = sheet.createRow(i);
            cell = row.createCell(0);
            cell.setCellStyle(cellStyle);
            //客户短信号码
            cell.setCellValue(offlineDtlDO.getPhoneNo());
            cell = row.createCell(1);
            cell.setCellStyle(cellStyle);
            String smsContent = "尊敬的家长您好：(" + offlineDtlDO.getBusiName() + "，姓名: " + offlineDtlDO.getName() +
                    "）本期需缴纳费用（"+  offlineDtlDO.getTotAmt() +"）元，请登陆廊银小惠微信小程序或廊坊银行手机银行进行缴费，如有问题请您致电："
                    + phoneNo + "。";
            cell.setCellValue(smsContent);
            cell = row.createCell(2);
            cell.setCellStyle(cellStyle);
            cell.setCellValue("");
            i++;
        }
        MLppParamDao mLppParamDao = MLppParamDao.getInstance();
        //ip;port;userName;pwd;
        Map<String, Object> result = mLppParamDao.getParam(SMS_FTP_PARAM);
        String[] params = ((String) result.get("PARA_VAL")).split(";");
        String ip = params[0];
        int port = Integer.parseInt(params[1]);
        String userName = params[2];
        String pwd = params[3];
        String user = params[4];
        // 文件名称  用户名_文件名称.excel
        String fileName = user + "_" + LppsUtils.LPPS_CHNL + "_" + LppsUtils.getLfBankSeq().substring(3) + ".xlsx";
        //保存到本地路径
        String localPath = System.getenv("HOME") + File.separator +   "print" + File.separator
                + DateTool.getNowDate() + File.separator + "sms";

        LppsUtils.creatFilePath(localPath);
        localPath = localPath + File.separator + fileName;
        TrcLog.info(logFile, "本地文件路径为：" + localPath);
        try (FileOutputStream outputStream = new FileOutputStream(localPath)) {
            workbook.write(outputStream);
        } catch (IOException e1) {
            System.out.println("导出文件失败");
        } finally {
            try {
                workbook.close();
            } catch (IOException e) {
                System.out.println("关闭失败");
            }
        }
        String remotePath = "";
        fileName = localPath.indexOf('/') != -1 ? localPath.substring(localPath.lastIndexOf('/') + 1)
                : localPath;
        FtpUtil.uploadFtpFile(ip, userName, pwd, port, remotePath, localPath, fileName, "UTF-8", true);

    }
}
