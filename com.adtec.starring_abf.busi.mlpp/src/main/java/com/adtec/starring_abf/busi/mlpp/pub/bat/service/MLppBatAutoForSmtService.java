package com.adtec.starring_abf.busi.mlpp.pub.bat.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;
import java.util.List;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.jdbc.JDBCTool;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctSignReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctSignResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctSignResListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlSubmitReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlSubmitResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.PubTotTmp;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.fbat.service.FBatService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBatAutoForSmtService {
	// 单例模式
	private static MLppBatAutoForSmtService inst = null;

	private MLppBatAutoForSmtService() {
	}

	public static synchronized MLppBatAutoForSmtService getInstance() {
		if (inst == null) {
			inst = new MLppBatAutoForSmtService();
		}
		return inst;
	}

	/**
	 * 自动批量代收-待批量提交
	 * 
	 * @param batCtrlDO
	 */
	public void autoBatCtrlForWaitFBatSmt(BatCtrlDO batCtrlDO) throws Exception {
		final String SPLIT_MARK = "|";
		String logFile = PubUtil.getLogFile();
		FActQryAcctSignResListDTO batSignInfo = new FActQryAcctSignResListDTO();

		// 获取行内账户记录
		BatDtlDO qryRecvDtlDO = new BatDtlDO();
		qryRecvDtlDO.setPlatDate(batCtrlDO.getPlatDate());
		qryRecvDtlDO.setBatNo(batCtrlDO.getBatNo());
		qryRecvDtlDO.setStat(BatDtlDO.STAT_INIT);
		String tabName = BatDtlDO.TABLE_NAME;
		String cursorName = BatDtlDao.getInstance().listBatDtlForCursor(tabName, qryRecvDtlDO);

		// 生成文件
		String fileName = LppsUtils.LPPS_CHNL + "_" + batCtrlDO.getBatNo() + ".txt";
		String localFullName = LppsUtils.getHostLocalFilePath(batCtrlDO.getPlatDate()) + fileName;
		localFullName = localFullName.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
		File file = new File(localFullName);

		TrcLog.info(logFile, "准备生成请求核心文件名:" + localFullName);
		BufferedWriter bw = null;
		FileOutputStream fos = null;
		int dtlCount = 0;
		long totNum = 0;
		double totAmt = 0.00;
		BigDecimal bigTotAmt = new BigDecimal(0);
		try {
			// 统计汇总笔数和金额
			String sqlTmp = String.format(
					"SELECT COUNT(*) AS TOT_NUM , SUM(TRAN_AMT) AS TOT_AMT FROM %s WHERE PLAT_DATE='%s' AND BAT_NO='%s' AND STAT='%s'",
					tabName, batCtrlDO.getPlatDate(), batCtrlDO.getBatNo(), BatDtlDO.STAT_INIT);
			ElemUtil.delete("T_TOT_TMP");
			DBUtil.executeSelect(sqlTmp, "T_TOT_TMP");
			PubTotTmp pubTotTmp = new PubTotTmp(0);
			totNum = pubTotTmp.getTotNum();
			totAmt = pubTotTmp.getTotAmt();
			// 将发送核心的总笔数和总金额先保存在成功笔数和成功金额字段，待取核心结果后再进行更新。
			batCtrlDO.setSuccTotAmt(totAmt);
			batCtrlDO.setSuccTotNum(totNum);

			// 总数为0的话直接修改为下一状态。
			if (totNum > 0) {
				// 获取对公账户的批扣签约信息
				batSignInfo = getBatSignInfo(batCtrlDO);
				if (batSignInfo == null) {
					throw new BaseException(CommUtil.ERROR_NORMAL, "获取签约信息失败");
				}

				// 如果签约信息是自动入账则报错。否则次日会重复入账。
//				if ("1".equals(batSignInfo.getFlg()) && BatCtrlDO.BAT_CLR_TP_TMR.equals(batCtrlDO.getClrTp())) {
				if ("1".equals(batSignInfo.getFlg())) {
					TrcLog.info(logFile, "客户签约信息是自动入账，不允许操作。");
					String msg = String.format("生活缴费平台%s业务编号[%s]，账户[%s]批量代扣签约类型为自动入账，不允许操作!", batCtrlDO.getBusiName(),
							batCtrlDO.getBusiNo(), batCtrlDO.getEntrAcct());
					// 发送告警短信
					LppsUtils.sendWarnMsg(msg, batCtrlDO.getPlatDate(), LppsUtils.getLfBankSeq());
					throw new BaseException(CommUtil.ERROR_NORMAL, "不允许批量代扣自动入账");
				}

				fos = new FileOutputStream(file);
				bw = new BufferedWriter(new OutputStreamWriter(fos));
				// 写核心文件头
				bw.write("JIAMBZ:0\n"); // 加密标识
				bw.write("DANWBH:" + batSignInfo.getEntrBusiNo() + "\n"); // 单位编号 ------- --待定
				bw.write("YWZLBH:" + batSignInfo.getBusiKdNo() + "\n"); // 业务种类编号 ------- --待定
				bw.write("KHZHLX:1\n");// 客户账号类型 ------- --待定
				bw.write("KEHUZH:" + batCtrlDO.getIntrmAcct() + "\n");// #客户账号
				bw.write("HUOBDH:01\n");// 货币代号
				bw.write("CHUIBZ:0\n");// 钞汇标志
				bw.write("ZHHUXZ:101\n");// 账户性质 ------- --待定
				bw.write("SHOFBZ:0\n");// 收付标志 0-代收；1-代付
				bw.write("ZONGJE:" + totAmt + "\n");// 总金额
				bw.write("BISHUU:" + totNum + "\n");// 总笔数
//			bw.write("RUZHRQ:" + qryRecvDtlDO.getPlatDate() + "\n");// 处理约定日期
				bw.write("RUZHRQ:" + batSignInfo.getHostDate() + "\n");// 处理约定日期, 核心的账务日期
				bw.write("----------------------\n");
				bw.write("账号|户名|金额|摘要|备注|序号\n");

				// 账号|户名|金额|摘要|备注|序号
				int cursor = 0;
				while (JDBCTool.next(cursorName)) {
					BatDtlDO recvDtlDO = new BatDtlDO(cursor);
					StringBuffer lineStringBuffer = new StringBuffer();

					lineStringBuffer.append(recvDtlDO.getPayAcct() + SPLIT_MARK)// 账号
							.append(recvDtlDO.getPayAcctName() + SPLIT_MARK)// 户名
							.append(recvDtlDO.getTranAmt() + SPLIT_MARK)// 金额
							.append(recvDtlDO.getSumDesc() + SPLIT_MARK)// 摘要
//							.append("代收水费" + SPLIT_MARK)// 摘要
							.append(recvDtlDO.getTranDesc() + SPLIT_MARK)// 备注
							.append(recvDtlDO.getSer())// 序号
							.append("\n");
					bw.write(lineStringBuffer.toString());

					cursor++;
					dtlCount++;
					bigTotAmt = bigTotAmt.add(new BigDecimal(recvDtlDO.getTranAmt()));
					if (cursor == 50) {
						ElemUtil.delete(tabName);
						cursor = 0;
						CommUtil.printExpr("");
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (Exception e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
			try {
				if (fos != null) {
					fos.close();
				}
			} catch (Exception e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
			
			try {
				JDBCExecuter.getInstance().close(cursorName);
			} catch (Exception e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
		}

		// 提交批
		if (dtlCount > 0) {// 有内容
			// 上传文件, 默认将文件上传到系统用户的，日期（核心日期）+ pldl 目录。同时要在目录下complete.txt文件追加本次要提交的文件名。
			// 目录的日期要用核心的账务日期
			String hostDate = batSignInfo.getHostDate();
			if (hostDate == null) {
				hostDate = PubUtil.getPlatDate();
			}
			String remotPath = hostDate + "/pldl/";
			CLog.info(logFile, "批量文件上传服务器路径：%s,本地文件名:%s", () -> remotPath, () -> file.getAbsolutePath());
			LppsUtils.ftpBankUploadFileNew(file.getAbsolutePath(), remotPath, "UTF-8");
			CLog.debug(logFile, "%s", () -> "批量文件上传完成");

			List<String> fileList = LppsUtils.ftpBankListFile(LppsUtils.LPPS_FILE_PATH + remotPath,
					LppsUtils.FILE_COMPLETE);
			String compFilePath = LppsUtils.getHostLocalFilePath(batCtrlDO.getPlatDate());
			TrcLog.info(logFile, fileList.toString());

			if (fileList != null && fileList.size() > 0) {
				CLog.debug(logFile, "%s", () -> "已存在标识文件,准备下载更新");
				LppsUtils.ftpBankdownloadFile(compFilePath, remotPath + LppsUtils.FILE_COMPLETE, "UTF8");
			}
			String fullCompFile = compFilePath + LppsUtils.FILE_COMPLETE;
			LppsUtils.crtAddCompFile(fullCompFile, file.getName());
			LppsUtils.ftpBankUploadFileNew(fullCompFile, remotPath, "UTF-8");
			CLog.debug(logFile, "%s", () -> "标识文件上传完成");
			batCtrlDO.setReqHostFileName(file.getName());

			// 提交批
			try {
				FBatCtrlSubmitReqDTO reqDTO = new FBatCtrlSubmitReqDTO();
				reqDTO.setBatBusiNo(batSignInfo.getAgtBusiNo());
				reqDTO.setBusiTpNo(batSignInfo.getBusiKdNo());
				reqDTO.setEntrNo(batSignInfo.getEntrBusiNo());
				String payFlg = "";
				String tranSence = "";
				if (BatCtrlDO.BAT_TASK_TP_DK.equals(batCtrlDO.getTaskTp())) {
					payFlg = "0"; // 0--代收 1--代付
					tranSence = "006"; // 005-代发 006-代扣
				} else if (BatCtrlDO.BAT_TASK_TP_DF.equals(batCtrlDO.getTaskTp())) {
					payFlg = "1"; // 0--代收 1--代付
					tranSence = "005";// 005-代发 006-代扣
				}
				reqDTO.setRecvPayFlg(payFlg); // 0--代收1--代付
				reqDTO.setEntrAcct(batCtrlDO.getIntrmAcct());
				reqDTO.setEntrAcctName(batCtrlDO.getIntrmAcctName());
				reqDTO.setBatFile(fileName);
//				reqDTO.setBatDate(PubUtil.getPlatDate());
				reqDTO.setBatDate(batSignInfo.getHostDate());
				reqDTO.setTotAmt(totAmt);
				reqDTO.setTotNum(dtlCount);
//				reqDTO.setSumCode(ParaBusiDO.getMLppBatAutoPayeeSumCode());
				reqDTO.setSumCode(ParaBusiDO.getMLppPayOnlinePaySumCode());
//				reqDTO.setSumDesc(ParaBusiDO.getMLppBatAutoPayeeSumDesc());
				reqDTO.setSumDesc(ParaBusiDO.getMLppPayOnlinePaySumDesc());
				reqDTO.setChkNameFlg("1");// 0-否 1-是
				reqDTO.setAutoFlg("1"); // 0 -- 到期自动扣账 1--非自动扣账
				reqDTO.setTranSence(tranSence); // 005-代发 006-代扣
				reqDTO.setDealFlg("1"); // 0--否1--是
				reqDTO.setSysCode("160"); // 系统码
				reqDTO.setPlatDate(batCtrlDO.getPlatDate());
				reqDTO.setPlatSeq(batCtrlDO.getBatNo());

				FBatCtrlSubmitResDTO resDTO = FBatService.getInstance().callFBatCtrlSubmit(reqDTO);

				// 更新下一状态
				batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_HOST_RESULT);
				batCtrlDO.setBatSeq(resDTO.getBatNo()); // 核心返回的委托号
				batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
				batCtrlDO.setRetMsg("待批量返盘");
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					if (CommUtil.ERROR_TIME_OUT.equals(bex.getErrorCode())) {
						batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_REQ_TIMEOUT);
					} else {
						batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_REQ_ERR);
					}
					throw e;
				} else {
					if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
						batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_REQ_TIMEOUT);
						throw new BaseException(CommUtil.ERROR_TIME_OUT, "请求核心超时");
					} else {
						batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_REQ_TIMEOUT);
						throw new BaseException(CommUtil.ERROR_NORMAL, "请求核心失败:" + e.getMessage());
					}
				}
			}
		} else { // 没有待提交核心的数据
			// 更新下一状态
			batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_RET_OTH);
			batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
			// 汇总失败总金额，总笔数
			batCtrlDO.setFailTotAmt(batCtrlDO.getTotAmt());
			batCtrlDO.setFailTotNum(batCtrlDO.getTotNum());
			batCtrlDO.setRetMsg("待批量转账提交记录为0");
		}
	}

	/**
	 * 根据单位户获取核心签约信息。包括批量代理业务编号、业务种类编号、单位编号
	 * 
	 * @param batCtrlDO
	 * @return
	 */
	public FActQryAcctSignResListDTO getBatSignInfo(BatCtrlDO batCtrlDO) {
		FActQryAcctSignReqDTO reqDTO = new FActQryAcctSignReqDTO();
		String logFile = PubUtil.getLogFile();

		FActQryAcctInfoResDTO acctInfo = getAcctInfo(batCtrlDO);
		// 用客户号去查询了，用账户可能查不到信息.
		CLog.debug(logFile, "准备查询客户号:%s的签约信息", () -> acctInfo.getCustNo());
		reqDTO.setCustNo(acctInfo.getCustNo());
//		reqDTO.setAcct(batCtrlDO.getEntrAcct()); // 合作商户对公账户
		if (BatCtrlDO.BAT_TASK_TP_DK.equals(batCtrlDO.getTaskTp())) {
			reqDTO.setDcFlg("0"); // 0--代收 1--代付
		} else if (BatCtrlDO.BAT_TASK_TP_DF.equals(batCtrlDO.getTaskTp())) {
			reqDTO.setDcFlg("1"); // 0--代收 1--代付
		} else {
			throw PubUtil.getBaseException(CommUtil.ERROR_NORMAL, "批次任务任务类型不正确");
		}
		reqDTO.setOpenFlg("1"); // 1--开通

		FActQryAcctSignResListDTO factQryAcctSignResListDTO = null;
		try {
			FActQryAcctSignResDTO resDTO = HostService.getInstance().callFActQryAcctSign(reqDTO);
			if (resDTO.getLists().size() > 0) {
				for (int i = 0; i < resDTO.getLists().size(); i++) {
					// 如果签约的单位账户与批次信息内部户一致，则返回
					TrcLog.info(logFile,
							"核心签约账户：" + resDTO.getLists().get(i).getAcct() + ", 批量签约账户：" + batCtrlDO.getIntrmAcct());
					if (resDTO.getLists().get(i).getAcct().equals(batCtrlDO.getIntrmAcct())) {
						factQryAcctSignResListDTO = resDTO.getLists().get(i);
						// 核心的日期,批量文件目录的日期要以核心的日期为准
						factQryAcctSignResListDTO.setHostDate(resDTO.getHostDate());
						break;
					}
				}
			}
			if (factQryAcctSignResListDTO == null) {
				throw new BaseException(CommUtil.ERROR_NORMAL, "获取签约信息失败");
			}
			CLog.debug(logFile, "%s", () -> "签约信息查询成功");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			String msg = String.format("生活缴费平台%s业务编号[%s]批量交易获取账户[%s]签约信息异常!", batCtrlDO.getBusiName(),
					batCtrlDO.getBusiNo(), batCtrlDO.getEntrAcct());
			// 发送告警短信
			LppsUtils.sendWarnMsg(msg, batCtrlDO.getPlatDate(), LppsUtils.getLfBankSeq());
			throw new BaseException(CommUtil.ERROR_NORMAL, "获取签约信息失败");

		}

		return factQryAcctSignResListDTO;
	}

	/**
	 * 查询客户号
	 * 
	 * @param batCtrlDO
	 * @return
	 */
	public FActQryAcctInfoResDTO getAcctInfo(BatCtrlDO batCtrlDO) {
		FActQryAcctInfoReqDTO reqDTO = new FActQryAcctInfoReqDTO();
		reqDTO.setAcct(batCtrlDO.getEntrAcct()); // 合作商户对公账户
		try {
			return HostService.getInstance().callFActQryAcctInfo(reqDTO);

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());

			throw new BaseException(CommUtil.ERROR_NORMAL, "获取签约信息失败");
		}
	}
}
