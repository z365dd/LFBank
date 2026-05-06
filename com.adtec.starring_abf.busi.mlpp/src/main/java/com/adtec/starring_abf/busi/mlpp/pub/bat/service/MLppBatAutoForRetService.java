package com.adtec.starring_abf.busi.mlpp.pub.bat.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlRsltQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fbat.FBatCtrlRsltQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.fbat.service.FBatService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBatAutoForRetService {
	// 单例模式
	private static MLppBatAutoForRetService inst = null;

	private MLppBatAutoForRetService() {
	}

	public static synchronized MLppBatAutoForRetService getInstance() {
		if (inst == null) {
			inst = new MLppBatAutoForRetService();
		}
		return inst;
	}

	/**
	 * 自动批量代收-待批量返盘
	 * 
	 * @param batCtrlDO
	 */
	public void autoBatCtrlForWaitFBatRet(BatCtrlDO batCtrlDO) throws Exception {
		String logfile = PubUtil.getLogFile();
		FBatCtrlRsltQryReqDTO fbatCtrlRsltQryReqDTO = new FBatCtrlRsltQryReqDTO();
		// 查询请求字段赋值
		fbatCtrlRsltQryReqDTO.setBatNo(batCtrlDO.getBatSeq());
		fbatCtrlRsltQryReqDTO.setOperaTp("2"); // 0--查询 1--下载全部文件 2--下载回盘文件 3--下载成功失败文件 4--下载成功文件 5--下载失败文件
		if (StringTool.isNullOrEmpty(batCtrlDO.getBatSeq())) {
			// 日期和流水，若原交易超时，则需要使用批次申请交易的日期和流水去查询。
			fbatCtrlRsltQryReqDTO.setFileName(batCtrlDO.getReqHostFileName());
			fbatCtrlRsltQryReqDTO.setPlatDate(batCtrlDO.getPlatDate());
			fbatCtrlRsltQryReqDTO.setPlatSeq(batCtrlDO.getBatNo());
		}
		fbatCtrlRsltQryReqDTO.setBegNum(0);
		fbatCtrlRsltQryReqDTO.setQryNum(20);

		List<FBatCtrlRsltQryResDTO> lists = FBatService.getInstance().callFBatCtrlRsltQry(fbatCtrlRsltQryReqDTO);
		for (int i = 0; i < lists.size(); i++) {
			FBatCtrlRsltQryResDTO resDto = lists.get(i);
			// 判断结果文件是否可以下载
			/*
			 * 00--未处理数据文件 01--正在处理数据文件 02--数据文件处理成功 03--数据文件有误 04--正在处理业务数据 05--业务数据处理完成
			 * 06--业务数据处理失败 07--批量处理全部完成 08--批量处理异常结束 09--批量手续费收取失败 10--内部记账错误 11--生成结果文件失败
			 * 12--取消 13—没有记录或者为空 。
			 * 
			 * 1、状态为 00， 01 02， 04，05 或为空时是文件正在生成。但是当前还未生成文件成功。此时可以再次查询。 2、状态 07
			 * 是已经生成，可以取文件。 3、其余状态表明已经处理失败， 不能再取到文件。
			 */
			CLog.info(logfile, "核心返回当前批量状态:%s", () -> resDto.getStat());
			if ("07".equals(resDto.getStat())) {
				String succFile = resDto.getSuccFileName();
				String batFileName = resDto.getBatFileName();
				int idx = batFileName.indexOf("pldl");
				String hostDate = batCtrlDO.getPlatDate();
				if (idx != -1) {
					// 截取8位日期
					hostDate = batFileName.substring(idx + 5, idx + 13);
				}

				// 下载文件并处理。由于渠道和核心的日期可能不一致，核心放文件的目录是按照核心日期存的，因此此处用核心的日期.
				if (resDto.getSuccNum() > 0) {
					downFileAndDeal(batCtrlDO, succFile, hostDate);
				}
				// 如果有失败的则单独处理失败记录
				if (resDto.getFailNum() > 0) {
					String failFile = resDto.getFailFileName();
					downFileAndDeal(batCtrlDO, failFile, hostDate);
				}

				// 检查核心返回总笔数和平台请求核心总笔数是否一致.
				long succNum = resDto.getSuccNum();
				long failNum = resDto.getFailNum();
				long totNum = succNum + failNum;
				if (batCtrlDO.getSuccTotNum() != totNum) {
					CLog.info(logfile, "核心返回总笔数%ld,平台记录总笔数%ld不一致", () -> batCtrlDO.getSuccTotNum(), () -> totNum);
					batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_DEAL_FAIL);
					// 发送告警短信
					String msg = "生活缴费平台批量交易批次号[" + batCtrlDO.getBatNo() + "]请求核心批量记录数与核心返回批量记录数不一致，请检查";
					// 发送告警短信！！！
					LppsUtils.sendWarnMsg(msg, null, null);
					throw PubUtil.getBaseException("81001003");
				}
				// 汇总成功和失败总数
				countBatDtl(batCtrlDO);

				// 再拿数据库中成功的笔数与核心返回的成功笔数对比，防止出现核心成功，数据库没更新成功的记录。
				if (batCtrlDO.getSuccTotNum() != resDto.getSuccNum()) {
					CLog.info(logfile, "核心返回成功总笔数%ld,平台数据库更交易状态为成功总笔数%ld不一致", () -> resDto.getSuccNum(),
							() -> batCtrlDO.getSuccTotNum());
					batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_DEAL_FAIL);
					// 发送告警短信
					String msg = "生活缴费平台批量交易批次号[" + batCtrlDO.getBatNo() + "]处理核心返回结果文件更新数据库条数与核心报文返回条数不一致，请检查";
					// 发送告警短信！！！
					LppsUtils.sendWarnMsg(msg, null, null);
					throw PubUtil.getBaseException("80010011", "核心返回成功总笔数与数据库更新交易状态为成功的总笔数不一致");
				}

				// 更新下一状态
				batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_RET_OTH);
				batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
				batCtrlDO.setRetMsg("待三方回盘");
			} else if ("00".equals(resDto.getStat()) || "01".equals(resDto.getStat()) || "02".equals(resDto.getStat())
					|| "04".equals(resDto.getStat()) || "05".equals(resDto.getStat())) {
				// 状态不变
				batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_HOST_RESULT);
				batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
				batCtrlDO.setRetMsg("批量未完成，请等待");
				TrcLog.log(logfile, "核心批量尚未处理完成，请等待");
			} else {
				// 核心处理异常.
				batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_DEAL_FAIL);
				batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
				batCtrlDO.setRetMsg(resDto.getErrMsg());
				// 不用抛出异常，外层代码会更新批次状态为失败。

				// 发送告警短信
				String msg = "生活缴费平台批量交易批次号[" + batCtrlDO.getBatNo() + "]核心返回处理状态[" + resDto.getStat() + "]异常，请尽快处理";
				// 发送告警短信！！！
				LppsUtils.sendWarnMsg(msg, null, null);
				throw PubUtil.getBaseException("80010012", resDto.getStat());
			}
		}
	}

	/**
	 * 更新统计信息
	 * 
	 * @param batCtrlDO
	 * @throws Exception
	 */
	public void countBatDtl(BatCtrlDO batCtrlDO) throws Exception {

		List<Object> mapList = BatDtlDao.getInstance().sumBatDtl(batCtrlDO.getPlatDate(), batCtrlDO.getBatNo());
		@SuppressWarnings("unchecked")
		Map<String, Object> sumMap = (Map<String, Object>) mapList.get(1);
		batCtrlDO.setSuccTotAmt(Double.parseDouble(sumMap.get("SUCC_TOT_AMT") + ""));
		batCtrlDO.setSuccTotNum(Long.parseLong(sumMap.get("SUCC_TOT_NUM") + ""));
		batCtrlDO.setFailTotAmt(Double.parseDouble(sumMap.get("FAIL_TOT_AMT") + ""));
		batCtrlDO.setFailTotNum(Long.parseLong(sumMap.get("FAIL_TOT_NUM") + ""));
	}

	/**
	 * 下载核心文件并处理
	 * 
	 * @param batCtrlDO
	 * @param fileName
	 */
	@SuppressWarnings("unused")
	public void downFileAndDeal(BatCtrlDO batCtrlDO, String fileName, String hostDate) {
		String logFile = PubUtil.getLogFile();
		BufferedReader br = null;
		FileInputStream fin = null;
		try {
			// 下载文件
			String localPath = System.getenv("HOME") + "/print/" + batCtrlDO.getPlatDate() + "/host";
			// 核心批量结果文件路径；/data/800/核心日期/pldl/
			String remotPathFile = ResPool.configMap.get("HOST_FILE_PATH") + File.separator + hostDate + "/pldl/"
					+ fileName;
			CLog.info(logFile, "准备下载核心结果文件：%s", () -> remotPathFile);
			LppsUtils.ftpBankdownloadFile(localPath, remotPathFile, "UTF8");
			String localFile = "";
			if (fileName.contains("/")) {
				localFile = localPath + "/" + fileName.substring(fileName.lastIndexOf("/") + 1);
			} else {
				localFile = localPath + "/" + fileName;
			}
			localFile = localFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
			// 更新明细状态
			File file = new File(localFile);
			if (!file.exists()) {
				throw new BaseException(CommUtil.ERROR_FILE_READ, localFile + "文件不存在");
			}
			if (file.length() == 0) {
				throw new BaseException(CommUtil.ERROR_FILE_READ, localFile + "文件为空");
			}
			fin = new FileInputStream(file);
			br = new BufferedReader(new InputStreamReader(fin));
			if (br == null) {
				throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + localFile + "异常");
			}
			String line = null;
			boolean start = false;
			String SPLIT_MARK = "\\|";
			int totNum = 0;
//			double totAmt = 0.00;
			while ((line = br.readLine()) != null) {
				if (line.trim().length() == 0 || line.startsWith("序号")) {
					continue;
				}
				if (line.startsWith("--") && start == false) {
					start = true;
					continue;
				}

				if (start == true) {
					totNum++;
					// 文件格式：//序号|客户账号|客户姓名|金额|错误码|错误信息|备注|摘要描述|前置序号
					String[] colArray = line.split(SPLIT_MARK, -1);
					BatDtlDO batDtlDO = new BatDtlDO();
					batDtlDO.setPayAcct(colArray[1]);
					batDtlDO.setPlatDate(batCtrlDO.getPlatDate());
					batDtlDO.setBatNo(batCtrlDO.getBatNo());
					batDtlDO.setSer(Long.parseLong(colArray[8]));

					if ("AAAAAAAAAA".equals(colArray[4])) {// 成功
						batDtlDO.setStat(BatDtlDO.STAT_SUCC);
					} else {
						batDtlDO.setStat(BatDtlDO.STAT_FAIL);
					}

					batDtlDO.setRetCode(colArray[4]);
					batDtlDO.setRetMsg(colArray[5]);
					batDtlDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());

					int ret = BatDtlDao.getInstance().updateBatDtlForSpecifiedColumn(batDtlDO);
					if (ret != 1) {
						TrcLog.info(logFile, "更新批扣结果异常,请检查：%s", batDtlDO.toString());
					}
					if (totNum % 100 == 0) {
						DBUtil.commit();
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw new BaseException(CommUtil.ERROR_FILE_READ, "处理批量结果文件异常");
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
	 * 自动批量代收-查询异常批次状态
	 * 
	 * @param batCtrlDO
	 */
	public void autoBatCtrlForQryBatStat(BatCtrlDO batCtrlDO) throws Exception {
		String logfile = PubUtil.getLogFile();
		FBatCtrlRsltQryReqDTO fbatCtrlRsltQryReqDTO = new FBatCtrlRsltQryReqDTO();
		// 查询请求字段赋值
		fbatCtrlRsltQryReqDTO.setBatNo(batCtrlDO.getBatSeq());
		CLog.info(logfile, "准备查询异常批次，日期：%s, 文件名:%s", () -> batCtrlDO.getPlatDate(),
				() -> batCtrlDO.getReqHostFileName());
		fbatCtrlRsltQryReqDTO.setOperaTp("0"); // 0--查询 1--下载全部文件 2--下载回盘文件 3--下载成功失败文件 4--下载成功文件 5--下载失败文件
		if (StringTool.isNullOrEmpty(batCtrlDO.getBatSeq())) {
			// 日期和流水，若原交易超时，则需要使用批次申请交易的日期和流水去查询。
			fbatCtrlRsltQryReqDTO.setFileName(batCtrlDO.getReqHostFileName());
			fbatCtrlRsltQryReqDTO.setPlatDate(batCtrlDO.getPlatDate());
			fbatCtrlRsltQryReqDTO.setPlatSeq(batCtrlDO.getBatNo());
		}
		fbatCtrlRsltQryReqDTO.setBegNum(0);
		fbatCtrlRsltQryReqDTO.setQryNum(20);

		List<FBatCtrlRsltQryResDTO> lists = FBatService.getInstance().callFBatCtrlRsltQry(fbatCtrlRsltQryReqDTO);
		CLog.debug(logfile, "批次查询核心返回记录数：%d", () -> lists.size());
		for (int i = 0; i < lists.size(); i++) {
			FBatCtrlRsltQryResDTO resDto = lists.get(i);
			CLog.info(logfile, "核心批量文件名：%s, 状态:%s", () -> resDto.getBatFileName(), () -> resDto.getStat());
			// 核心有可能查询回来的是多条，按照文件名进行匹配
			if (!resDto.getBatFileName().contains(batCtrlDO.getReqHostFileName())) {
				continue;
			}
			CLog.info(logfile, "匹配到批量文件，委托号：%s,状态：%s ", () -> resDto.getBatSeq(), () -> resDto.getStat());
			batCtrlDO.setBatSeq(resDto.getBatSeq());
			// 判断结果文件是否可以下载
			/*
			 * 00--未处理数据文件 01--正在处理数据文件 02--数据文件处理成功 03--数据文件有误 04--正在处理业务数据 05--业务数据处理完成
			 * 06--业务数据处理失败 07--批量处理全部完成 08--批量处理异常结束 09--批量手续费收取失败 10--内部记账错误 11--生成结果文件失败
			 * 12--取消 13—没有记录或者为空 。
			 * 
			 * 1、状态为 00， 01 02， 04，05 或为空时是文件正在生成。但是当前还未生成文件成功。此时可以再次查询。 2、状态 07
			 * 是已经生成，可以取文件。 3、其余状态表明已经处理失败， 不能再取到文件。
			 */
			if ("13".equals(resDto.getStat())) {
				TrcLog.log(logfile, "核心没有对应批次信息:" + batCtrlDO.getBatNo());
				// 重新提交一次
				batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_FBAT_SMT);
			} else if ("08".equals(resDto.getStat()) || "10".equals(resDto.getStat())
					|| "11".equals(resDto.getStat())) {
				TrcLog.log(logfile, "核心处理失败批次信息:" + batCtrlDO.getBatNo());
				batCtrlDO.setStat(BatConst.CTRL_STAT_HOST_REQ_ERR);
			} else if ("00".equals(resDto.getStat()) || "01".equals(resDto.getStat()) || "02".equals(resDto.getStat())
					|| "04".equals(resDto.getStat()) || "05".equals(resDto.getStat())
					|| "07".equals(resDto.getStat())) {
				TrcLog.log(logfile, "核心正在处理中，批次信息:" + batCtrlDO.getBatNo());
				batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_HOST_RESULT);
				batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
				batCtrlDO.setRetMsg("批量提交成功");
			}

			break;
		}
	}
}
