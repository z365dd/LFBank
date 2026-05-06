package com.adtec.starring_abf.busi.mlpp.pub.bat.service;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileGetReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileGetResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;

public class MLppBatAutoGetBatFileService {
	// 单例模式
	private static MLppBatAutoGetBatFileService inst = null;

	private MLppBatAutoGetBatFileService() {
	}

	public static synchronized MLppBatAutoGetBatFileService getInstance() {
		if (inst == null) {
			inst = new MLppBatAutoGetBatFileService();
		}
		return inst;
	}

	/**
	 * 自动获取批量代扣文件
	 * 
	 * @param autoParaDo
	 * @return
	 * @throws Exception
	 */
	public void doAutoGetBatFile(BatCtrlDO batCtrlDO) throws Exception {
		String logFile = PubUtil.getLogFile();
		String busiNo = batCtrlDO.getBusiName();
		LocalHeadUtil.setBusiNo(busiNo);
		CLog.info(PubUtil.getLogFile(), "业务[%s]", () -> busiNo);

		// 检查是否在允许的时间段内处理
//		String curTime = DateTool.getCurTime();
//		CLog.info("test.log", "当前时间[%s]起始时间[%s]结束时间[%s]", () -> curTime, () -> autoParaDo.getStrTime(),
//				() -> batCtrlDO.getEndTime());
//		if (autoParaDo.getStrTime().compareTo(curTime) > 0 || autoParaDo.getEndTime().compareTo(curTime) < 0) {// 当前时间小于起始时间或大于结束时间，不允许发起
//			CLog.info(logFile, "[%s]", () -> "未到时间发起交易");
//			return;
//		}

		// 更新处理状态为锁定并commit;
		BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatCtrlDO.LOCK_STAT_N, BatCtrlDO.LOCK_STAT_Y,
				batCtrlDO.getStat());
		String orgStat = batCtrlDO.getStat();
		try {
//			List<FileDO> list = new ArrayList<FileDO>();
			if (BatCtrlDO.REQ_TP_FMT.equals(batCtrlDO.getReqTp())) {// 报文请求外联获取
				TrcLog.info(logFile, "从外联获取批量文件");
				getBatFileByOcp(batCtrlDO);// 从外联获取批量文件
			} else {// 由模型调用文件中心进行文件获取
				TrcLog.info(logFile, "从文件中心获取批量文件");
//				list = getBatFileByPara(autoParaDo);
				throw new BaseException(CommUtil.ERROR_NORMAL, "暂不支持");
			}
			TrcLog.info(logFile, "获取文件完成");
			// 更新状态为文件已下载
			batCtrlDO.setStat(BatConst.STAT_WAIT_INSERT);
			batCtrlDO.setLockStat(BatCtrlDO.LOCK_STAT_N);
			batCtrlDO.setProcNum(0);
			batCtrlDO.setRetMsg("从三方获取文件成功");

			BatCtrlDao.getInstance().updateBatCtrl(batCtrlDO, orgStat);
			TrcLog.info(logFile, "更新状态完成，准备进入下一阶段");
		} catch (Exception e) {
			TrcLog.error(logFile, "[" + e.getMessage() + "][" + MLppUtil.getExceptionAllinformation(e) + "]");
//			DBUtil.rollback();
			batCtrlDO.setRetMsg("获取批量文件失败,流水号[" + SysHeadUtil.getGlobalSeq() + "]");
			batCtrlDO.setProcNum(batCtrlDO.getProcNum() + 1);
			// 还原中间状态并commit;
			BatCtrlDao.getInstance().updateBatCtrlForLockStat(batCtrlDO, BatCtrlDO.LOCK_STAT_Y, BatCtrlDO.LOCK_STAT_N,
					orgStat);
			String nowTime = CommUtil.getCurTime();
			// 超过12点发送告警短信，根据处理次数进行判断，防止多次发送。
			if (nowTime.compareTo("120000") > 0 && batCtrlDO.getProcNum() < 2) {
				// 发送告警短信
				String msg = "生活缴费平台批量代扣业务[" + batCtrlDO.getBusiName() + "]，批扣日期[" + batCtrlDO.getPlatDate()
						+ "]下载合作单位批量文件异常，请及时处理";
				LppsUtils.sendWarnMsg(msg, null, null);
				TrcLog.info(logFile, "下载文件异常，已发送告警短信");
			}

			throw new BaseException(CommUtil.ERROR_NORMAL, e.getMessage());
		}
	}

	/**
	 * 调用外联服务获取批量文件
	 * 
	 * @param autoParaDo
	 * @return
	 * @throws Exception
	 */
	private List<String> getBatFileByOcp(BatCtrlDO batCtrlDO) throws Exception {
		List<String> list = new ArrayList<String>();
		String fileName = batCtrlDO.getReqFileName();
		LocalHeadUtil.setBusiNo(batCtrlDO.getBusiNo());

		OcpLppBatFileGetReqDTO reqDTO = new OcpLppBatFileGetReqDTO();
		reqDTO.setChnlNo(batCtrlDO.getChnlNo());
		reqDTO.setFileName(fileName);
		reqDTO.setPlatDate(batCtrlDO.getPlatDate());
		OcpLppBatFileGetResDTO resDTO = OcpService.getInstance().callOcpLppBatFileGet(reqDTO, PubUtil.getPlatDate(),
				SeqUtil.getPlatSeq());
		// 调整了一下，外联直接将文件上传至行内ftp服务器。返回行内ftp服务器路径
		list.add(resDTO.getFileName());
		batCtrlDO.setReqFileName(resDTO.getFileName());
		return list;
	}

}
