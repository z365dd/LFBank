package com.adtec.starring_abf.busi.mlpp.web.chk;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ChkTaskDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ClrCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ClrRulDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.HolidaysDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.OthNoticeDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrRulDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.HolidaysDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.OthNoticeDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 自动生成对账任务和清算任务
 *
 * @author sunlu8719
 */
public class MLppChkAutoInitTask extends PubFuncDefault {
    @Override
    public void handle() throws Exception {
        String chkDate = PubUtil.getPlatDate();
        String nowDate = DateTool.getNowDate();
        if (chkDate.compareTo(nowDate) == 0) {
            chkDate = CommUtil.addDay(chkDate, -1);
            // clrDate清算日期，统一改为哪天清算的，不是清算哪天的了。
            initChkClrTask(chkDate, nowDate);
            initChkNoticeTask(chkDate);
        } else if (chkDate.compareTo(nowDate) < 0 || chkDate.compareTo(nowDate) > 0) {
            String nowTime = CommUtil.getCurTime();
            // 如果到凌晨1点还没有切日，或者切日异常，发送告警短信
            if (nowTime.compareTo("010000") > 0) {
                String msg = "生活缴费平台[" + nowDate + "]切日异常，请及时处理";
                LppsUtils.sendWarnMsg(msg, null, null);
            }
        }
    }

    /**
     * 生成对账任务
     *
     * @param chkDate
     */
    public void initChkTask(String chkDate, String busiNo, String busiName) {
        String logFile = PubUtil.getLogFile();
        ChkTaskDO whereChktaskDO = new ChkTaskDO();
        whereChktaskDO.setChkDate(chkDate);
        whereChktaskDO.setTaskNo(ChkTaskDO.CHK_ALL);
        whereChktaskDO.setBusiNo(busiNo);
        ChkTaskDao instance = ChkTaskDao.getInstance();
        if (null == instance.getChkTaskDO(whereChktaskDO)) {
            String[] taskList = new String[] { ChkTaskDO.LOAD_HOST_FILE, ChkTaskDO.LOAD_DCT_FILE,
                    ChkTaskDO.LOAD_POS_FILE, ChkTaskDO.CHK_DTL, ChkTaskDO.CHK_ALL };
            // 登记任务
//			DBUtil.begin();
            try {
                for (String task : taskList) {
                    ChkTaskDO chktaskDO = new ChkTaskDO();
                    chktaskDO.setChkDate(chkDate);
                    chktaskDO.setTaskNo(task);
                    if (ChkTaskDO.LOAD_HOST_FILE.equals(task)) {
                        chktaskDO.setJobDesc("处理核心对账文件");
                    } else if (ChkTaskDO.LOAD_DCT_FILE.equals(task)) {
                        chktaskDO.setJobDesc("处理营销对账文件");
                    } else if (ChkTaskDO.LOAD_POS_FILE.equals(task)) {
                        chktaskDO.setJobDesc("处理收单文件");
                    } else if (ChkTaskDO.CHK_DTL.equals(task)) {
                        chktaskDO.setJobDesc("流水勾对");
                    } else if (ChkTaskDO.CHK_ALL.equals(task)) {
                        chktaskDO.setJobDesc("对账总状态");
                    }
                    chktaskDO.setBusiNo(busiNo);
                    chktaskDO.setBusiName(busiName);
                    chktaskDO.setChkStat(ChkTaskDO.STAT_INIT);
                    chktaskDO.setLockStat(ChkTaskDO.LOCK_NO);
                    chktaskDO.setTotNum(0);
                    chktaskDO.setTotAmt(0.00);
                    chktaskDO.setErrNum(0);
                    chktaskDO.setProcNum(0);

                    // 业务种类编号，先保存到dac字段。
                    Map<String, Object> busiPara = PubUtil.getBusiPara(busiNo);
                    TrcLog.info(logFile, "业务参数信息:" + busiPara.toString());
                    String busiKdNo = (String) busiPara.get("BusiKdNo");
                    chktaskDO.setDac(busiKdNo);
                    instance.insertChkTask(chktaskDO);
                }
            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
                DBUtil.rollback();
//				throw e;
            }
            DBUtil.commit();
        } else {
            TrcLog.info(logFile, "对账任务已存在");
        }
    }

    /**
     * 登记清算任务。根据组件将所有的业务编号查询出来。
     *
     * @param chkDate 对账日期，核心哪天的账务。
     * @param clrDate 清算日期，哪天清算的。 D1清算模式clrDate =chkDate+1;
     *                T1清算模式，clrDate等于chkDate日期后的下一个工作日。
     */
    public void initChkClrTask(String chkDate, String clrDate) {
        String logFile = PubUtil.getLogFile();
        String compNo = PubUtil.getCompNo();
        // 根据组件查询组件下所有的业务。后续如果使用的不是生活缴费平台的组件999302，需要单独处理。
        Set<String> compBusiNo = PubUtil.getCompBusiNo(compNo);
        ClrCtrlDao instance = ClrCtrlDao.getInstance();
        ClrCtrlDO whereClrCtrlDO = new ClrCtrlDO();
        whereClrCtrlDO.setClrDate(clrDate);
        // 循环将所有的业务都登记在清算任务表
        for (String busiNo : compBusiNo) {
            TrcLog.info(logFile, "业务编号：" + busiNo);
            try {
                LocalHeadUtil.setBusiNo(busiNo);
                // 先加载业务参数，
                PubUtil.chkBusi(busiNo);
                Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_" + busiNo);
                String busiName = (String) busiMap.get("BUSI_NAME");
                // 对账任务还是每日对账。
                initChkTask(chkDate, busiNo, busiName);

                String entrNo = (String) busiMap.get("ENTR_NO");
                Map<String, Object> entrMap = LppsUtils.getEntrInfo(entrNo);
                // 单位表T_PIP_ENTR存储的是复合字段，用|分隔，第一位标识:是否T1清算，第二位：是否可以拆分支付（校园缴费场景）
                String longRmrk = (String) entrMap.get("LONG_RMRK");
                TrcLog.info(logFile, "longRmrk[%s]", longRmrk);
                // dac保存是否T1清算
                String dac = "";
                if (!StringTool.isNullOrEmpty(longRmrk)) {
                    String[] split = longRmrk.split("\\|", -1);
                    if (split.length > 1) {
                        String clrT1 = split[0];

                        // T+1清算模式，判断当前是否为工作日。非工作日不登记
                        if (ClrCtrlDO.T1_CLR.equals(clrT1)) {
                            dac = ClrCtrlDO.T1_CLR;
                            TrcLog.info(logFile,"当前是否节假日标志:[%s]",!HolidaysDao.getInstance().chkIsWorkDay(clrDate));
                            if (!HolidaysDao.getInstance().chkIsWorkDay(clrDate)) {
                                TrcLog.info(logFile, "业务编号%s,业务名称[%s]非工作日，暂不登记清算任务。", busiNo,busiName);
                                continue;
                            }
                        }
                    }
                }

                whereClrCtrlDO.setBusiNo(busiNo);
                if (null != instance.getClrCtrlDO(whereClrCtrlDO)) {
                    continue;
                }

                ClrCtrlDO clrCtrlDO = new ClrCtrlDO();
                clrCtrlDO.setBusiNo(busiNo);
                clrCtrlDO.setBusiName(busiName);
                clrCtrlDO.setClrDate(clrDate);
                clrCtrlDO.setStat(ClrCtrlDO.STAT_INIT);
                clrCtrlDO.setLockStat(ClrCtrlDO.LOCK_NO);
                clrCtrlDO.setProcNum(0);
                clrCtrlDO.setDac(dac);
                // T+1清算模式，计算清算开始日期。
                if (ClrCtrlDO.T1_CLR.equals(dac)) {
                    // 计算据清算日期最近的一个工作日。
                    HolidaysDO strClrHolidays = HolidaysDao.getInstance().getStrClrHolidays(clrDate);
                    clrCtrlDO.setStrDate(strClrHolidays.getDate());
                } else {
                    // 非T+1清算，则开始日期和结束日期都等于对账日期。
                    clrCtrlDO.setStrDate(chkDate);
                }
                clrCtrlDO.setEndDate(chkDate);

                // 根据业务编号获取对应的清算账户和内部户。
                ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
                clrCtrlDO.setIntrmAcct(paraEntrDO.getIntrmAcct());// 内部账户
                clrCtrlDO.setIntrmAcctName(paraEntrDO.getIntrmAcctName());// 内部账户名称
                clrCtrlDO.setEntrAcct(paraEntrDO.getEntrAcct());// 单位账户
                clrCtrlDO.setEntrAcctName(paraEntrDO.getEntrAcctName());// 单位账户名称
                TrcLog.info(logFile,"开始登记清算总控任务");
                instance.insertClrCtrl(clrCtrlDO);
                DBUtil.commit();
            } catch (Exception e) {
                e.printStackTrace(BaseLog.getExpOut());
                DBUtil.rollback();
//				throw e;
            }
        }
    }

    /**
     * 生成对账完成通知三方任务和切日通知任务。
     *
     * @param clrDate
     */
    public void initChkNoticeTask(String clrDate) {
        String logFile = PubUtil.getLogFile();
        String compNo = PubUtil.getCompNo();
        // 根据组件查询组件下所有的业务。后续如果使用的不是生活缴费平台的组件999302，需要单独处理。
        Set<String> compBusiNo = PubUtil.getCompBusiNo(compNo);
        ClrRulDao instance = ClrRulDao.getInstance();
        // 循环将所有的业务都登记在清算任务表
        for (String busiNo : compBusiNo) {
            TrcLog.info(logFile, "业务编号：" + busiNo);
            // 获取清算规则配置。
            ClrRulDO clrRulDO = instance.getClrRulDO(busiNo);
            List<OthNoticeDO> allBusiOthNoticeDO = OthNoticeDao.getInstance().getAllBusiOthNoticeDO(clrDate, busiNo);
            // 两个规则是一个事务，要么一个都么有，要么都有。
            if (clrRulDO != null && allBusiOthNoticeDO.size() == 0) {
//				DBUtil.begin();
                try {
                    // 对账完成后通知三方
                    if (ClrRulDO.CHK_NOTE.equals(clrRulDO.getNoteTp())) {
                        OthNoticeDO noticeDO = new OthNoticeDO();
                        noticeDO.setBusiNo(clrRulDO.getBusiNo());
                        noticeDO.setBusiName(clrRulDO.getBusiName());
                        noticeDO.setChkDate(clrDate);
                        noticeDO.setTaskTp(OthNoticeDO.TASK_TP_CHK_NOTICE);
                        noticeDO.setStat(OthNoticeDO.STAT_WAIT_NOTICE);
                        noticeDO.setTotNum(0);
                        noticeDO.setTotAmt(0.00);
                        noticeDO.setLockStat(OthNoticeDO.LOCK_STAT_NO);
                        noticeDO.setProcNum(0);
                        OthNoticeDao.getInstance().insertOthNotice(noticeDO);
                    }

                    // 日切通知三方.
                    if (ClrRulDO.DAY_NOTE.equals(clrRulDO.getDayNoteTp())) {
                        OthNoticeDO noticeDO = new OthNoticeDO();
                        noticeDO.setBusiNo(clrRulDO.getBusiNo());
                        noticeDO.setBusiName(clrRulDO.getBusiName());
                        noticeDO.setChkDate(clrDate);
                        noticeDO.setTaskTp(OthNoticeDO.TASK_TP_DAY_NOTICE);
                        noticeDO.setStat(OthNoticeDO.STAT_WAIT_NOTICE);
                        noticeDO.setTotNum(0);
                        noticeDO.setTotAmt(0.00);
                        noticeDO.setLockStat(OthNoticeDO.LOCK_STAT_NO);
                        noticeDO.setProcNum(0);
                        OthNoticeDao.getInstance().insertOthNotice(noticeDO);
                    }
                    DBUtil.commit();
                } catch (Exception e) {
                    e.printStackTrace(BaseLog.getExpOut());
                    DBUtil.rollback();
                    throw e;
                }
            }
        }
    }
}
