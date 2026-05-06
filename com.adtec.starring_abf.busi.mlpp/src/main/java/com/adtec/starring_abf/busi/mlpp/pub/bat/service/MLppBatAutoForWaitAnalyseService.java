package com.adtec.starring_abf.busi.mlpp.pub.bat.service;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBatAutoForWaitAnalyseService {
	// 单例模式
	private static MLppBatAutoForWaitAnalyseService inst = null;

	private MLppBatAutoForWaitAnalyseService() {
	}

	public static synchronized MLppBatAutoForWaitAnalyseService getInstance() {
		if (inst == null) {
			inst = new MLppBatAutoForWaitAnalyseService();
		}
		return inst;
	}

	/**
	 * 自动批量代收-待解析文件
	 * 
	 * @param batCtrlDO
	 * @throws Exception
	 */
	@SuppressWarnings("unused")
	public void autoBatCtrlForWaitAnalyse(BatCtrlDO batCtrlDO) throws Exception {
		String SPLIT_MARK = "\\|";
		String logFile = PubUtil.getLogFile();

		String fileEncoding = "UTF-8";
		// 文件编码和文件分隔符
		if (!StringTool.isNullOrEmpty(batCtrlDO.getFileEncoding())) {
			fileEncoding = batCtrlDO.getFileEncoding();
		}
		if (!StringTool.isNullOrEmpty(batCtrlDO.getFileSplit())) {
			SPLIT_MARK = batCtrlDO.getFileSplit();
			// 解析的时候特殊符号要转义
			if (SPLIT_MARK.contains("|") && !SPLIT_MARK.contains("\\|")) {
				SPLIT_MARK = SPLIT_MARK.replace("|", "\\|");
			}
		}
		// 下载文件
		String outSys = PubUtil.getOthSysID(batCtrlDO.getBusiNo());
		CLog.info(logFile, "outsys=%s", () -> outSys);
		String localPath = LppsUtils.getOthLocalFilePath(batCtrlDO.getPlatDate(), outSys);
		LppsUtils.ftpBankdownloadFile(localPath, batCtrlDO.getReqFileName(), fileEncoding);
		String localFile = localPath + "/"
				+ batCtrlDO.getReqFileName().substring(batCtrlDO.getReqFileName().lastIndexOf("/"));
		CLog.info(logFile, "文件下载到本地%s完成", () -> localPath);

		// 解析文件入库
		BufferedReader br = null;
		FileInputStream fin = null;
		localFile = localFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
		File file = new File(localFile);
		int count = 0;
		double dtlTotAmt = 0.00;
		try {
			// 先清理历史记录
			BatDtlDao.getInstance().deleteBatDtlDO(batCtrlDO.getPlatDate(), batCtrlDO.getBatNo());
			fin = new FileInputStream(file);
			br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
			if (br == null) {
				throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + localFile + "异常");
			}
			String line = null;
			String sumDesc = ParaBusiDO.getMLppPayOnlinePaySumDesc();
			String sumCode = ParaBusiDO.getMLppPayOnlinePaySumCode();

			// 清泉自来水批扣文件。 流水号|开户名称|开户账号|客户代码|金额|
			while ((line = br.readLine()) != null) {
				if (line.trim().length() == 0) {
					continue;
				}
				BatDtlDO batDtlDO = new BatDtlDO();
				count++;
				String[] colArray = line.split(SPLIT_MARK, -1);
				if ("QQWT".equals(outSys)) {
					batDtlDO.setPlatDate(batCtrlDO.getPlatDate());
					batDtlDO.setBatNo(batCtrlDO.getBatNo());
					batDtlDO.setSer(count);
					batDtlDO.setStat(BatDtlDO.STAT_INIT);
					batDtlDO.setOthSeq(colArray[0]);
					batDtlDO.setPayAcct(colArray[2]);
					batDtlDO.setPayAcctName(colArray[1]);
					batDtlDO.setProtNo(colArray[3]);
					batDtlDO.setSumDesc(sumDesc);
					batDtlDO.setSumCode(sumCode);
					batDtlDO.setBusiNo(batCtrlDO.getBusiNo());
					batDtlDO.setBusiName(batCtrlDO.getBusiName());
					// 清泉自来水金额为分，需要转换。再次确认一下。
//					batDtlDO.setTranAmt(LppsUtils.FenToYuan(colArray[4]));
					batDtlDO.setTranAmt(Double.parseDouble(colArray[4]));

				} else {
					// 其他业务再特殊判断。！！！！！！！

				}

				BatDtlDao.getInstance().insertBatDtl(batDtlDO);
				// 分批提交
				if (count % 200 == 0) {
					DBUtil.commit();
				}
				dtlTotAmt = CommUtil.add(dtlTotAmt, batDtlDO.getTranAmt());
			}

			// 如果渠道上送了总笔数和总金额，则进行校验
			if (batCtrlDO.getTotNum() > 0 && count != batCtrlDO.getTotNum()) {
				throw new BaseException("80005036", batCtrlDO.getFailTotNum());
			}

			if (batCtrlDO.getTotAmt() > 0.005 && Math.abs(batCtrlDO.getTotAmt() - dtlTotAmt) > 0.005) {
				throw new BaseException("80005037", batCtrlDO.getFailTotAmt());
			}

			batCtrlDO.setStat(BatConst.CTRL_STAT_WAIT_FSIGN_SMT);
			batCtrlDO.setRetCode(CommUtil.SUCCESS_CODE);
			batCtrlDO.setRetMsg("待批量提交");
			batCtrlDO.setTotAmt(dtlTotAmt);
			batCtrlDO.setTotNum(count);
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			if (e instanceof BaseException) {
				throw e;
			} else {
				throw new BaseException(CommUtil.ERROR_FILE_READ, e);
			}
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
			DBUtil.commit();
		}
	}

	/**
	 * 校验明细是否签约
	 * 
	 * @param batCtrlDO
	 */
	public void autoBatCtrlDtlSign(BatCtrlDO batCtrlDO) {
		String logFile = PubUtil.getLogFile();
		try {

			if (batCtrlDO.getTotNum() > 0) {
				String sql = String.format(
						"UPDATE %s A SET STAT='%s', RET_CODE='80005065', RET_MSG='客户未签约'  WHERE PLAT_DATE='%s' AND BAT_NO='%s' AND NOT EXISTS "
								+ "(SELECT 1 FROM T_FSIGN_CUST_SIGN B WHERE A.PLAT_DATE='%s' AND A.BAT_NO='%s' AND A.PAY_ACCT=B.ACCT AND A.PROT_NO = B.OTH_CUST_NO AND B.SIGN_STAT='00') ",
						BatDtlDO.TABLE_NAME, BatDtlDO.STAT_FAIL_NOSIGN, batCtrlDO.getPlatDate(), batCtrlDO.getBatNo(),
						batCtrlDO.getPlatDate(), batCtrlDO.getBatNo());
				int rec = DBUtil.executeUpdate(sql);
				String msg = "更新未签约明细条数" + rec;
				CLog.info(logFile, "%s", () -> msg);

				sql = String.format(
						"UPDATE %s A SET (CUST_NAME, ADDR, CUST_NO) =(SELECT B.SHORT_RMRK,B.COMM_ADDR,B.CUR_MAIN_ACCT FROM T_FSIGN_CUST_SIGN B "
								+ "WHERE A.PLAT_DATE='%s' AND A.BAT_NO='%s' AND A.PAY_ACCT=B.ACCT AND A.PROT_NO = B.OTH_CUST_NO) "
								+ "WHERE EXISTS "
								+ "(SELECT 1 FROM T_FSIGN_CUST_SIGN B WHERE A.PLAT_DATE='%s' AND A.BAT_NO='%s' AND A.PAY_ACCT=B.ACCT AND A.PROT_NO = B.OTH_CUST_NO )",
						BatDtlDO.TABLE_NAME, batCtrlDO.getPlatDate(), batCtrlDO.getBatNo(), batCtrlDO.getPlatDate(),
						batCtrlDO.getBatNo());
				rec = DBUtil.executeUpdate(sql);
				DBUtil.commit();
			}
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());

			throw new BaseException(CommUtil.ERROR_FILE_READ, e);
		}

	}

}
