package com.adtec.starring_abf.busi.mlpp.web.chk;

import com.adtec.cache.cacheagent.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.HolidaysDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.HolidaysDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.io.*;

/**
 * 自动获取ods节假日文件数据并进行解析
 */
public class MLppChkHolTask extends PubFuncDefault {

    //是否锁定的标志数据
    public static final String FLG_DATE = "yyyyMMdd";
    //是否锁定
    public static final String LOCK_NO = "N";
    public static final String LOCK_YES = "Y";

    @Override
    public void handle() throws Exception {
        String logFile = PubUtil.getLogFile();
        String nowDate = DateTool.getNowDate();
        boolean lockStat = false;
        HolidaysDO holidaysDO = new HolidaysDO();
        String fileDate = CommUtil.addDay(nowDate, -1);
        //1.获取ods推送文件
        // 节假日文件路径 /home/fex/FEX/GDM/yyyyMMdd
        String fileName = File.separator + "home" + File.separator + "fex" + File.separator + "FEX"
                + File.separator + "GDM" + File.separator + fileDate + File.separator +"a_core_kapp_jiejrb_" + fileDate + ".dat";
        TrcLog.info(logFile,"文件路径[%s]",fileName);
        File file = new File(fileName);
        if (!file.exists()) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "节假日数据文件不存在");
        }
        holidaysDO.setShortRmrk(LOCK_YES);
        HolidaysDao instance = HolidaysDao.getInstance();
        HolidaysDO flgHoliday = instance.getHolidaysDO(FLG_DATE);
        if(flgHoliday.getModDate().compareTo(nowDate)>=0){
            TrcLog.info(logFile, "任务已完成 退出!");
            return;
        }
        int rec = instance.updateHolidays(holidaysDO,FLG_DATE);
        if (rec != 1) {
            TrcLog.info(logFile, "节假日数据文件解析入库任务锁定失败!");
            return;
        }
        try {
            lockStat = true;
            HolidaysDao holidaysDao = new HolidaysDao();
            holidaysDao.cleanHolData(nowDate);
            TrcLog.info(logFile, "数据删除成功!");
            //解析节假日文件并入库
            readDatFile();
            holidaysDO.setModDate(nowDate);
        }catch (Exception e){
            throw new BaseException(CommUtil.ERROR_CHECK, e.getMessage());
        }finally {
            if (lockStat) {
                holidaysDO.setShortRmrk(LOCK_NO);
                instance.updateHolidays(holidaysDO, FLG_DATE);
                DBUtil.commit();
            }
        }
    }

    /**
     * 解析节假日文件并入库
     */
    private void readDatFile() throws IOException {
        String logFile = PubUtil.getLogFile();
        String errMsg = "";
        String nowDate = DateTool.getNowDate();
        nowDate = CommUtil.addDay(nowDate, -1);
        //1.获取ods推送文件
        // 节假日文件路径 /home/fex/FEX/GDM/yyyyMMdd
        String fileName = File.separator + "home" + File.separator + "fex" + File.separator + "FEX"
                + File.separator + "GDM" + File.separator + nowDate + File.separator +"a_core_kapp_jiejrb_" + nowDate + ".dat";
        TrcLog.info(logFile,"文件路径[%s]",fileName);
        File file = new File(fileName);
        if (!file.exists()) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "节假日数据文件不存在");
        }
        TrcLog.info(logFile,"开始处理节假日数据");
        //2.假节日文件解析入库
        HolidaysDao holidaysDao = new HolidaysDao();
        BufferedReader br = null;
        FileInputStream fin = null;
        // 文件编码
        String fileEncoding = "UTF-8";
        String splitMark = "\u0003";
        int count = 1;
        try {

            fin = new FileInputStream(fileName);
            br = new BufferedReader(new InputStreamReader(fin, fileEncoding));

            String line = null;
            while((line = br.readLine())!= null) {
                if(line.trim().length() == 0) {
                    continue;
                }
                String[] col = line.split(splitMark, -1);
                //法人号 国家代码 机构 币种 对公对私标志 日期 生效日期 备注 修改柜员号 修改机构 修改日期 时间戳 状态
                HolidaysDO holidaysDO = new HolidaysDO();
                holidaysDO.setLegaNo(col[0]);//法人号
                holidaysDO.setNationCode(col[1]);//国家代码
                holidaysDO.setBrch(col[2]);//机构
                holidaysDO.setCurr(col[3]);//币种
                holidaysDO.setFlg(col[4]);//对公对私标志
                holidaysDO.setDate(col[5]);//日期
                if(nowDate.compareTo(col[5]) > 0){
                    continue;
                }
                holidaysDO.setEfftDate(col[6]);//生效日期
                holidaysDO.setRmrk(col[7]);//备注
                holidaysDO.setModTlrNo(col[8]);//修改柜员号
                holidaysDO.setModBrch(col[9]);//修改机构
                holidaysDO.setModDate(col[10]);//修改日期
                holidaysDO.setTimestamp(col[11]);//时间戳
                holidaysDO.setStat(col[12]);//状态
                try{
                    holidaysDao.insertHolidays(holidaysDO);
                }catch (Exception e){
                    //对重复插入直接跳过
                    continue;
                }
                count++;
                // 分批提交
                if (count % 500 == 0) {
                    DBUtil.commit();
                }
            }

        }catch (Exception e){
            if (e instanceof BaseException) {
                errMsg = ((BaseException) e).getErrorDesc();
            } else {
                errMsg = e.getMessage();
            }
            throw e;
        }finally{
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

}
