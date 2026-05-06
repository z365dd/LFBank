package com.adtec.starring_abf.busi.mlpp.pub.bat.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.math.BigDecimal;

import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.jdbc.JDBCTool;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatRsltNoteReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatConst;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppBatAutoForRsltNoteService {
	// 单例模式
	private static MLppBatAutoForRsltNoteService inst = null;

	private MLppBatAutoForRsltNoteService() {
	}

	public static synchronized MLppBatAutoForRsltNoteService getInstance() {
		if (inst == null) {
			inst = new MLppBatAutoForRsltNoteService();
		}
		return inst;
	}

	/**
	 * 通知批次结果
	 * 
	 * @param ctrlDo
	 * @throws Exception
	 */
	public void autoBatCtrlForWaitRsltNote(BatCtrlDO ctrlDO) throws Exception {

		// 生成结果文件并上传到行内ftp服务器
		dealRsltNoteForRecvDtlFile(ctrlDO);

		OcpLppBatRsltNoteReqDTO ocpReqDTO = new OcpLppBatRsltNoteReqDTO();
		ocpReqDTO.setBatNo(ctrlDO.getBatNo());
		ocpReqDTO.setBatDate(ctrlDO.getPlatDate());
		ocpReqDTO.setFileName(ctrlDO.getResFileName());
		if (BatConst.NOTE_FLG_YES.equals(ctrlDO.getNoteFlg())) {
			// 赋值业务编号，否则寻址找不到记录
			LocalHeadUtil.setBusiNo(ctrlDO.getBusiNo());
			// 获取请求三方对应的流水号
//			String reqSeq = SeqUtil.getChnlSeq(ctrlDO.getBusiNo());
			String reqSeq = LppsUtils.getPlatSeq();
			String outSys = PubUtil.getOthSysID(ctrlDO.getBusiNo());
			if("QQWT".equals(outSys)) {
				reqSeq = LppsUtils.getQqwtSeq();
			}
			OcpService.getInstance().callOcpLppBatRsltNote(ocpReqDTO, PubUtil.getPlatDate(), reqSeq);
		}

		ctrlDO.setNoteFlg(BatConst.NOTE_FLG_END);
		ctrlDO.setStat(BatConst.CTRL_STAT_SUCCESS);
		ctrlDO.setRetCode(CommUtil.SUCCESS_CODE);
		ctrlDO.setRetMsg("批量交易通知三方成功");
		BatCtrlDO wherebatCtrlDO = new BatCtrlDO();
		wherebatCtrlDO.setBatNo(ctrlDO.getBatNo());
		wherebatCtrlDO.setPlatDate(ctrlDO.getPlatDate());
		BatCtrlDao.getInstance().updateBatCtrl(ctrlDO, wherebatCtrlDO);

		DBUtil.commit();
	}

	/**
	 * 批量结果下载-生成批量代收结果文件
	 * 
	 * @param reqDTO
	 * @param resDTO
	 * @return
	 */
	public void dealRsltNoteForRecvDtlFile(BatCtrlDO batCtrlDO) throws Exception {
		String logFile = PubUtil.getLogFile();
		String SPLIT_MARK = "|";
		String outSys = PubUtil.getOthSysID(batCtrlDO.getBusiNo());
		TrcLog.log(logFile, "outsys=" + outSys);
		String encoding = "UTF-8";
		String fileName = "";
		if (!StringTool.isNullOrEmpty(batCtrlDO.getFileEncoding())) {
			encoding = batCtrlDO.getFileEncoding();
		}
		// 清泉自来水文件分割符号
		if ("QQWT".equals(outSys)) {
			String reqFile = batCtrlDO.getReqFileName();
			fileName = reqFile.substring(reqFile.lastIndexOf("/") + 1);
			fileName = fileName.substring(0, fileName.indexOf(".TXT")) + "A" + ".TXT";
		} else {
			// 不通的三方按照不通的规则去处理
		}
		String path = LppsUtils.getOthLocalFilePath(batCtrlDO.getPlatDate(), outSys);
		String localFullFile = path + fileName;
		localFullFile = localFullFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..", "");
		File file = new File(localFullFile);

		// 获取明细数据
		BatDtlDO wherebatDtlDO = new BatDtlDO();
		wherebatDtlDO.setBatNo(batCtrlDO.getBatNo());
		wherebatDtlDO.setPlatDate(batCtrlDO.getPlatDate());
		String cursorName = BatDtlDao.getInstance().listBatDtlForCursor(BatDtlDO.TABLE_NAME, wherebatDtlDO);

		// 写文件
		OutputStreamWriter bw = null;
		FileOutputStream fos = null;
		TrcLog.log(logFile, "本地文件路径：" + localFullFile);

		try {
			fos = new FileOutputStream(file);
			bw = new OutputStreamWriter(fos, encoding);
			StringBuffer lineStringBuffer = new StringBuffer();

			int cursor = 0;
			while (JDBCTool.next(cursorName)) {
				// 清泉自来水返盘文件
				// 三方流水|开户名称|开户账号|客户代码|金额|标识0-成功；1-余额不足；2-账号不存在|
				if ("QQWT".equals(outSys)) {
					BatDtlDO batDtlDO = new BatDtlDO(cursor);
					lineStringBuffer = new StringBuffer();
					lineStringBuffer.append(batDtlDO.getOthSeq()).append(SPLIT_MARK).append(batDtlDO.getPayAcctName())
							.append(SPLIT_MARK).append(batDtlDO.getPayAcct()).append(SPLIT_MARK)
							.append(batDtlDO.getProtNo()).append(SPLIT_MARK)
//							.append(LppsUtils.YuanToFen(batDtlDO.getTranAmt())).append(SPLIT_MARK);
							.append(new BigDecimal(batDtlDO.getTranAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)
									.toString())
							.append(SPLIT_MARK);
					if (BatDtlDO.STAT_SUCC.equals(batDtlDO.getStat())) {
						lineStringBuffer.append("0").append(SPLIT_MARK);
					} else if (BatDtlDO.STAT_FAIL.equals(batDtlDO.getStat()) && batDtlDO.getRetMsg().contains("余额")) {
						lineStringBuffer.append("1").append(SPLIT_MARK);
					} else if (BatDtlDO.STAT_FAIL.equals(batDtlDO.getStat()) && batDtlDO.getRetMsg().contains("不存在")) {
						lineStringBuffer.append("2").append(SPLIT_MARK);
					} else {
						lineStringBuffer.append("4").append(SPLIT_MARK);
					}

					bw.write(lineStringBuffer.toString());
					bw.write("\n");
				} else {
					// 按照不同的三方规则去处理

				}

				cursor++;
				if (cursor == 50) {
					ElemUtil.delete(BatDtlDO.TABLE_NAME);
					cursor = 0;
					CommUtil.printExpr("");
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
		// 上传文件
		String remotPath = batCtrlDO.getPlatDate() + "/" + outSys + "/";
		LppsUtils.ftpBankUploadFileNew(localFullFile, remotPath, encoding);
		TrcLog.log(logFile, "上传结果文件完成");
		// 更新批量登记簿信息
		batCtrlDO.setResFileName(remotPath + fileName);
	}
}
