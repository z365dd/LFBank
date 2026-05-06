package com.adtec.starring_abf.busi.mlpp.pub.chk.service;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.jdbc.JDBCTool;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActApplyChkFileReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActApplyChkFileResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpSndChkFileReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.PubTotTmp;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.*;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.*;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineBillDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.dao.OfflineProjDao;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineBillDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.YKTOcpService;
import com.adtec.starring_abf.busi.mlpp.pub.para.dao.MlppParaDao;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.MlppParaDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.qry.dao.ErrDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.qry.entity.ErrDtlDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.springframework.util.CollectionUtils;

import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

public class MLppChkTaskService {
	// 单例模式
	private static MLppChkTaskService inst = null;
	// 公交卡业务类型
	public static final String BUSCARD_TP = "100";
	// 收单清算文件中码牌汇总
	public static final String IS_POS_COUNT = "Y";

	// 构造方法访问权限为protected, 允许从这个类继承
	protected MLppChkTaskService() {
	}

	public static synchronized MLppChkTaskService getInstance() {
		if (inst == null) {
			inst = new MLppChkTaskService();
		}
		return inst;
	}

	/**
	 * 对账总控任务
	 */
	public void chkTaskMainProc() {
		// 1、处理待取核心对账的任务
		chkTaskProcHost();
		// 2、处理待取营销平台的记录
		chkTaskProcDct();
		// 3、处理待取pos的记录。
		chkTaskProcPos();
		// 4、流水勾对。
		chkDealDtl();
		// 5、生成差错、统计汇总。
		chkDealAll();
		// 6、推送三方对账文件,通知三方。
		OcpSndChkfile();
		// 7、预留位置

		// 8.处理清算主流程
		MLppClrTaskService.getInstance().chkClrTaskMainProc();

		// 对账异常告警
		sendChkWarnMsg();
	}

	/**
	 * 流水勾对
	 */
	public void chkDealDtl() {
		ChkTaskDao instance = ChkTaskDao.getInstance();
		String logFile = PubUtil.getLogFile();
		// 1、检查待取核心对账文件的任务
		List<ChkTaskDO> taskLists = instance.listWaitDealChkTask(ChkTaskDO.CHK_DTL);
		if (taskLists == null || taskLists.size() == 0) {
			return;
		}
		boolean lockStat = false;
		// 循环处理明细
		for (ChkTaskDO chkTaskDo : taskLists) {
			try {
				TrcLog.info(logFile, "准备执行流水勾对........");
				lockStat = false;
				// 1、检查前置依赖是否完成
				int rec = instance.chkTaskDealBefore(chkTaskDo.getChkDate(), "LOAD", chkTaskDo.getBusiNo());
				if (rec > 0) {
					TrcLog.info(logFile, "数据加载任务还未全部完成，暂不能执行勾对");
					continue;
				}

				// 2、锁定任务。
				rec = instance.updateChkTaskForLockStat(chkTaskDo, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES,
						chkTaskDo.getChkStat(), chkTaskDo.getBusiNo());
				if (rec != 1) {
					TrcLog.info(logFile, "锁定任务失败，chkDate=%s, taskNo=%s", chkTaskDo.getChkDate(),
							chkTaskDo.getChkStat());
					continue;
				}
				lockStat = true;

				// !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_YES);
				if (StringTool.isNullOrEmpty(chkTaskDo.getStrTime()))
					chkTaskDo.setStrTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

				// 2024-02-27新增公交卡对账改造--begin
				// 加载业务信息
				String busiNo = chkTaskDo.getBusiNo();
				Map<String, Object> entrMap = LppsUtils.getEntrByBusiNo(busiNo);
				String busiTp = (String) entrMap.get("SHORT_RMRK");
				// 流水表，默认是联机缴费的登记簿，特殊业务在进行修改
				String jrnlTabName = BookDO.TABLE_NAME;
				if (BUSCARD_TP.equals(busiTp)) {
					jrnlTabName = BusCardJrnlDO.TABLE_NAME;
				}
				// 2024-02-27新增公交卡对账改造--end

				// 3、本地流水抽取到临时表。
				TmpBookDao tmpBookInstance = TmpBookDao.getInstance();
				// 先清理一下临时表
				tmpBookInstance.deleteTmpBookDO(chkTaskDo);
				// 抽取流水到临时表, 抽取条件，清算日期的，交易状态成功的。后续关注退费交易流水的处理请情况!!!
				String column = "PLAT_DATE,PLAT_SEQ,REQ_DATE,REQ_SEQ,TRAN_STAT,SEQ_TP,CHNL_NO,REQ_HOST_DATE,REQ_HOST_SEQ,HOST_DATE,HOST_SEQ,HOST_STAT,OTH_DATE,OTH_SEQ,OTH_STAT,BUSI_NO,BUSI_NAME,FEE_AMT,DCT_AMT,TOT_AMT,PRCTL_AMT,PAY_ACCT,PAYEE_ACCT,PAY_NO,CHK_NO,CHK_STAT";
				String columnFrom = "CLR_DATE,PLAT_SEQ,REQ_DATE,REQ_SEQ,TRAN_STAT,SEQ_TP,CHNL_NO,REQ_HOST_DATE,REQ_HOST_SEQ,HOST_DATE,HOST_SEQ,HOST_STAT,OTH_DATE,OTH_SEQ,OTH_STAT,BUSI_NO,BUSI_NAME,FEE_AMT,DCT_AMT,TOT_AMT,PRCTL_AMT,PAY_ACCT,PAYEE_ACCT,PAY_NO,CHK_NO,CHK_STAT";
				String sql = String.format(
						"INSERT INTO %s (%s) SELECT %s FROM %s WHERE CLR_DATE='%s' AND TRAN_STAT='%s' AND BUSI_NO='%s'",
						TmpBookDO.TABLE_NAME, column, columnFrom, jrnlTabName, chkTaskDo.getChkDate(),
						BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getBusiNo());
				// 特殊表处理
				if (BUSCARD_TP.equals(busiTp)) {
					String val = "PLAT_DATE,PLAT_SEQ,REQ_DATE,REQ_SEQ,TRAN_STAT,'01',CHNL_NO,REQ_HOST_DATE,REQ_HOST_SEQ,HOST_DATE,HOST_SEQ,HOST_STAT,OTH_DATE,OTH_SEQ,OTH_STAT,BUSI_NO,BUSI_NAME,0,0,TRAN_AMT,TRAN_AMT,PAY_ACCT,PAYEE_ACCT,'','',CHK_STAT";
					sql = String.format(
							"INSERT INTO %s (%s) SELECT %s FROM %s WHERE PLAT_DATE='%s' AND TRAN_STAT='%s' AND BUSI_NO='%s'",
							TmpBookDO.TABLE_NAME, column, val, jrnlTabName, chkTaskDo.getChkDate(),
							BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getBusiNo());
				}
				TrcLog.info(logFile, sql);
				int num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "抽取本地数据到临时表数据条数:" + num);

				// 4、准备勾对核心流水。
				// 4.1本地有，核心有
				sql = String.format(
						"UPDATE %s A SET A.CHK_STAT='%s' WHERE A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND EXISTS (SELECT 1 FROM T_MLPP_HOST_DTL B WHERE A.REQ_HOST_DATE=B.REQ_DATE AND A.REQ_HOST_SEQ=B.REQ_SEQ AND A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND B.DATA='%s') ",
						TmpBookDO.TABLE_NAME, ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), chkTaskDo.getBusiNo());
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地流水与核心一致数据条数:" + num);

				// 4.2 核心有， 本地有
				sql = String.format(
						"UPDATE T_MLPP_HOST_DTL A SET A.CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND DATA='%s' AND EXISTS (SELECT 1 FROM %s B WHERE B.REQ_HOST_DATE=A.REQ_DATE AND B.REQ_HOST_SEQ=A.REQ_SEQ AND B.PLAT_DATE='%s' AND B.BUSI_NO='%s')",
						ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), TmpBookDO.TABLE_NAME,
						chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "核心与本地流水一致数据条数:" + num + ", sql: " + sql);
				// 4.3本地有，核心无(可能出现我们记账成功，但是柜员通过柜面0010交易直冲核心，我们不知道，次日核心对账没有该笔流水，这种情况需要修改本地)
				// 将本地流水存在，流水类型不是补录的记录，并且核心没有的记录的对账状态更新为 本地多核心少。
				sql = String.format(
						"UPDATE %s A SET CHK_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND CHK_STAT!='%s' AND SEQ_TP!='%s' AND NOT EXISTS (SELECT 1 FROM T_MLPP_HOST_DTL B WHERE A.REQ_HOST_DATE=B.REQ_DATE AND A.REQ_HOST_SEQ=B.REQ_SEQ AND B.CHK_DATE='%s')",
						TmpBookDO.TABLE_NAME, ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getChkDate(),
						chkTaskDo.getBusiNo(), ChkConst.CHK_STAT_EQUAL, BookDOConst.SEQ_TYPE_ADDED,
						chkTaskDo.getChkDate());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地有核心无数据条数:" + num + ", sql: " + sql);
				if (num > 0) {
					// 这种情况一般不会有的。若真存在的话只能将本地流水更新为失败了。
					sql = String.format(
							"UPDATE %s SET HOST_STAT='%s', TRAN_STAT='%s', RET_MSG='核心已冲正' WHERE PLAT_DATE='%s' AND HOST_STAT='%s' AND BUSI_NO='%s' AND (PLAT_DATE, PLAT_SEQ) IN ( SELECT PLAT_DATE, PLAT_SEQ FROM T_MLPP_TMP_BOOK WHERE PLAT_DATE='%s' AND CHK_STAT='%s' AND BUSI_NO='%s')",
							jrnlTabName, BookDOConst.HOST_STAT_FAIL, BookDOConst.TRAN_STAT_FAIL, chkTaskDo.getChkDate(),
							BookDOConst.HOST_STAT_SUCC, chkTaskDo.getBusiNo(), chkTaskDo.getChkDate(),
							ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getBusiNo());
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "由于核心对账文件中失败，修改登记簿中核心状态成功改为失败，交易状态改为失败的数据条数:" + num + ", sql: " + sql);
				}

				// 4.4 核心有，本地无（可能是发起了冲正，没有冲正成功;或者说是核心记账的联机交易失败，真实是核心成功了。)。。 加上对账数据区
				sql = String.format(
						"UPDATE T_MLPP_HOST_DTL A SET CHK_STAT='%s' WHERE CHK_DATE='%s' AND DATA='%s' AND CHK_STAT='%s' AND NOT EXISTS (SELECT 1 FROM %s B WHERE B.REQ_HOST_DATE=A.REQ_DATE AND B.REQ_HOST_SEQ=A.REQ_SEQ AND B.PLAT_DATE='%s' AND B.BUSI_NO='%s')",
						ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						ChkConst.CHK_STAT_INIT, TmpBookDO.TABLE_NAME, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "核心有,本地无数据条数:" + num + ", sql: " + sql);
				if (num > 0) {
					//非联网缴费 需要处理退款超时 订单状态接口调用失败的退款流水
					if(!ParaBusiBaseDO.isOnline(chkTaskDo.getBusiNo())){
						//处理批量退款超时 订单状态接口调用失败的退款流水
						sql = String.format(
								"SELECT * FROM T_MLPP_BOOK WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT!='%s' AND CHK_STAT='%s' AND (REQ_HOST_DATE,REQ_HOST_SEQ) IN (SELECT REQ_DATE,REQ_SEQ FROM T_MLPP_HOST_DTL WHERE CHK_DATE='%s' AND CHK_STAT='%s' AND DATA='%s')",
								chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),BookDOConst.HOST_STAT_SUCC,BookDOConst.CLR_STAT_NOT_DO,chkTaskDo.getChkDate(), ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getBusiNo());
						int num1 = 0;
						String tableName = "T_MLPP_BOOK";
						ElemUtil.delete(tableName);
						num1 = DBUtil.executeSelect(sql, tableName);
						TrcLog.info(logFile, "批量退款超时，核心成功，本地失败数据条数" + num + ", sql: " + sql);
						if (num1 > 0) {
							for (int i = 0; i < num1; i++) {
								BookDO bookDO = new BookDO(i);
								//只处理部分退款 全额退款longRmk为null
								if(!StringTool.isNullOrEmpty(bookDO.getLongRmrk())){
									//根据超时退款流水的长备注找到进行退费的缴费账单明细
									updateOfflineDtl(bookDO,ChkConst.CHK_STAT_ZERO_MORE);
								}
							}
						}
					}

					// 更新book表中对应状态为成功.
					sql = String.format(
							"UPDATE %s SET HOST_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT!='%s' AND (REQ_HOST_DATE,REQ_HOST_SEQ) IN (SELECT REQ_DATE,REQ_SEQ FROM T_MLPP_HOST_DTL WHERE CHK_DATE='%s' AND CHK_STAT='%s' AND DATA='%s')",
							jrnlTabName, BookDOConst.HOST_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
							BookDOConst.HOST_STAT_SUCC, chkTaskDo.getChkDate(), ChkConst.CHK_STAT_MORE_ZERO,
							chkTaskDo.getBusiNo());
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "修改登记簿中核心状态不为成功，核心真实成功的数据条数:" + num + ", sql: " + sql);
				}

				// 5、勾兑营销流水
				TrcLog.info(logFile, "准备勾对营销平台流水。");
				// 由于营销平台提供的流水类型有冲正的，有核销的。如果当天有冲正的和核销的, 需要把这一对流水都过滤掉。
				// 5.1.将交易类型为核销，状态为成功，当天被核销的流水置为无效状态。
				sql = String.format(
						"UPDATE T_MLPP_DCT_CHK_DTL A SET CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND A.TRAN_TP='%s' AND A.STAT='%s' AND A.BUSI_NO='%s' AND EXISTS( SELECT 1 FROM T_MLPP_DCT_CHK_DTL B WHERE B.CHK_DATE='%s' AND B.TRAN_TP='%s' AND B.DCT_ID =A.DCT_ID AND A.ORD_NO=B.ORD_NO AND B.STAT='%s')",
						ChkConst.CHK_STAT_NOT_EFFECT, chkTaskDo.getChkDate(), ChkConst.DCT_TRAN_TP_USE,
						ChkConst.CHK_DCT_TRAN_STAT_SUCC, chkTaskDo.getBusiNo(), chkTaskDo.getChkDate(),
						ChkConst.DCT_TRAN_TP_REVS, ChkConst.CHK_DCT_TRAN_STAT_SUCC);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "无效记录更新数据条数:" + num + ", sql:" + sql);
				// 5.2 将营销流水当天交易类型为冲正的，并且存在核销的流水置为无效状态。
				sql = String.format(
						"UPDATE T_MLPP_DCT_CHK_DTL A SET CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND A.TRAN_TP='%s' AND A.STAT='%s' AND A.BUSI_NO='%s' AND "
								+ "(ORD_NO,DCT_ID) IN ( SELECT ORD_NO,DCT_ID FROM T_MLPP_DCT_CHK_DTL WHERE CHK_DATE='%s' AND CHK_STAT='%s')",
						ChkConst.CHK_STAT_NOT_EFFECT, chkTaskDo.getChkDate(), ChkConst.DCT_TRAN_TP_REVS,
						ChkConst.CHK_DCT_TRAN_STAT_SUCC, chkTaskDo.getBusiNo(), chkTaskDo.getChkDate(),
						ChkConst.CHK_STAT_NOT_EFFECT);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "无效记录更新数据条数:" + num + ", sql:" + sql);

				// 5.3本地有，营销有
				sql = String.format(
						"UPDATE T_MLPP_DCT_BOOK A SET CHK_STAT='%s' WHERE A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND DCT_STAT='%s' AND BUSI_NO='%s' AND EXISTS (SELECT 1 FROM T_MLPP_DCT_CHK_DTL B WHERE B.CHK_DATE='%s' AND A.DCT_ID=B.DCT_ID AND A.ORD_NO=B.ORD_NO AND B.CHK_STAT!='%s') ",
						ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						ChkConst.DCT_BOOK_STAT_SUCC, chkTaskDo.getBusiNo(), chkTaskDo.getChkDate(),
						ChkConst.CHK_STAT_NOT_EFFECT);
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地有，营销有更新数据条数:" + num + ", sql:" + sql);

				// 5.4营销有本地有
				sql = String.format(
						"UPDATE T_MLPP_DCT_CHK_DTL A SET CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND A.BUSI_NO='%s' AND A.CHK_STAT!='%s' AND A.TRAN_TP='%s' AND A.STAT='%s' AND EXISTS (SELECT 1 FROM T_MLPP_DCT_BOOK B WHERE B.PLAT_DATE='%s' AND B.BUSI_NO='%s' AND A.DCT_ID=B.DCT_ID AND A.ORD_NO=B.ORD_NO AND B.DCT_STAT='%s' ) ",
						ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						DctChkDtlDO.CHK_STAT_NOT_EFFECT, ChkConst.DCT_TRAN_TP_USE, ChkConst.CHK_DCT_TRAN_STAT_SUCC,
						chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), ChkConst.DCT_BOOK_STAT_SUCC);
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "营销有，本地有 更新数据条数:" + num + ", sql:" + sql);
				// 5.5本地有，营销无
				sql = String.format(
						"UPDATE T_MLPP_DCT_BOOK A SET CHK_STAT='%s', DCT_STAT='%s' WHERE A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND A.DCT_STAT='%s' AND A.CHK_STAT!='%s' AND NOT EXISTS (SELECT 1 FROM T_MLPP_DCT_CHK_DTL B WHERE A.DCT_ID=B.DCT_ID AND A.ORD_NO=B.ORD_NO AND B.CHK_DATE='%s' AND B.CHK_STAT!='%s' AND B.TRAN_TP='%s' AND B.STAT='%s') ",
						ChkConst.CHK_STAT_MORE_ZERO, ChkConst.DCT_BOOK_STAT_FAIL, chkTaskDo.getChkDate(),
						chkTaskDo.getBusiNo(), ChkConst.DCT_BOOK_STAT_SUCC, ChkConst.CHK_STAT_EQUAL,
						chkTaskDo.getChkDate(), DctChkDtlDO.CHK_STAT_NOT_EFFECT, ChkConst.DCT_TRAN_TP_USE,
						ChkConst.CHK_DCT_TRAN_STAT_SUCC);
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地有，营销无更新数据条数:" + num + ", sql:" + sql);

				// 5.6营销有，本地无
				sql = String.format(
						"UPDATE T_MLPP_DCT_CHK_DTL A SET CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND A.BUSI_NO='%s' AND A.CHK_STAT!='%s' AND A.TRAN_TP='%s' AND A.STAT='%s' AND NOT EXISTS (SELECT 1 FROM T_MLPP_DCT_BOOK B WHERE A.DCT_ID=B.DCT_ID AND A.ORD_NO=B.ORD_NO AND B.PLAT_DATE='%s' AND B.DCT_STAT='%s' ) ",
						ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						DctChkDtlDO.CHK_STAT_NOT_EFFECT, ChkConst.DCT_TRAN_TP_USE, ChkConst.CHK_DCT_TRAN_STAT_SUCC,
						chkTaskDo.getChkDate(), ChkConst.DCT_BOOK_STAT_SUCC);
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "营销有，本地无更新数据条数:" + num + ", sql:" + sql);
				if (num > 0) {
					// 更新book表中营销状态。
					sql = String.format(
							"UPDATE %s SET DCT_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND DCT_STAT!='%s' AND (PLAT_DATE,PLAT_SEQ ) IN (SELECT PLAT_DATE, PLAT_SEQ FROM T_MLPP_DCT_BOOK WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND CHK_STAT='%s')",
							jrnlTabName, BookDOConst.DCT_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
							BookDOConst.DCT_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
							ChkConst.CHK_STAT_MORE_ZERO);
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "修改登记簿中营销非成功，对账发现营销成功数据条数:" + num + ", sql: " + sql);
				}

				// 5.7 将本地状态为非成功的更新对账状态为11-对平。
				sql = String.format(
						"UPDATE T_MLPP_DCT_BOOK A SET CHK_STAT='%s' WHERE A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND CHK_STAT='%s' AND DCT_STAT!='%s' ",
						ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), ChkConst.CHK_STAT_INIT,
						ChkConst.DCT_BOOK_STAT_SUCC);
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地非成功更新数据条数:" + num + ", sql:" + sql);
				// 将核心成功，营销成功 或者核心成功无优惠的记录更新为交易成功。
				if (BookDO.TABLE_NAME.equals(jrnlTabName)) {
					if (!BookDOConst.BUSI_YKT.equals(ParaBusiBaseDO.getRelatSys(chkTaskDo.getBusiNo()))){
						sql = String.format(
								"UPDATE T_MLPP_BOOK SET TRAN_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT='%s' AND TRAN_STAT!='%s' AND TRAN_TP!='%s' AND( DCT_STAT='%s' OR (DCT_STAT!='%s' AND DCT_FLG='N'))  ",
								BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
								BookDOConst.HOST_STAT_SUCC, BookDOConst.TRAN_STAT_SUCC, BookDOConst.TRAN_TP_RTN_PAY, BookDOConst.DCT_STAT_SUCC,
								BookDOConst.DCT_STAT_SUCC);
						num = DBUtil.executeUpdate(sql);
						TrcLog.info(logFile, "修改登记簿中核心成功，营销成功,交易状态不成功的缴费数据条数:" + num + ", sql: " + sql);
						//隔日退费后  营销优惠券无法冲正 所以对于退费交易 只要是核心成功 就能把交易状态改为成功
						sql = String.format(
								"UPDATE T_MLPP_BOOK SET TRAN_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT='%s' AND TRAN_STAT!='%s' AND TRAN_TP='%s' ",
								BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
								BookDOConst.HOST_STAT_SUCC, BookDOConst.TRAN_STAT_SUCC, BookDOConst.TRAN_TP_RTN_PAY);
						num = DBUtil.executeUpdate(sql);
						TrcLog.info(logFile, "修改登记簿中核心成功，交易状态不成功的退费数据条数:" + num + ", sql: " + sql);

					}else {
						sql = String.format(
								"UPDATE T_MLPP_BOOK SET TRAN_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT='%s' AND TRAN_STAT!='%s' AND CHNL_NO!='%s' AND TRAN_TP!='%s' AND( DCT_STAT='%s' OR (DCT_STAT!='%s' AND DCT_FLG='N'))  ",
								BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
								BookDOConst.HOST_STAT_SUCC, BookDOConst.TRAN_STAT_SUCC,LppsUtils.POS_CHNL, BookDOConst.TRAN_TP_RTN_PAY, BookDOConst.DCT_STAT_SUCC,
								BookDOConst.DCT_STAT_SUCC);
						num = DBUtil.executeUpdate(sql);
						TrcLog.info(logFile, "修改登记簿中核心成功，营销成功,交易状态不成功的缴费数据条数:" + num + ", sql: " + sql);
						//隔日退费后  营销优惠券无法冲正 所以对于退费交易 只要是核心成功 就能把交易状态改为成功
						sql = String.format(
								"UPDATE T_MLPP_BOOK SET TRAN_STAT='%s' WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT='%s' AND TRAN_STAT!='%s' AND CHNL_NO!='%s' AND TRAN_TP='%s' ",
								BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
								BookDOConst.HOST_STAT_SUCC, BookDOConst.TRAN_STAT_SUCC, LppsUtils.POS_CHNL,BookDOConst.TRAN_TP_RTN_PAY);
						num = DBUtil.executeUpdate(sql);
						TrcLog.info(logFile, "修改登记簿中核心成功，交易状态不成功的退费数据条数:" + num + ", sql: " + sql);


					}
					} else if (BusCardJrnlDO.TABLE_NAME.equals(jrnlTabName)) {
					// 2024-02-27新增公交卡对账改造--begin
					/**
					 * 有多种特殊情况进行处理。
					 *
					 * 1、确认状态为未确认的流水，如果核心存在，本地状态为非成功。此种情况渠道未写卡，要当成差错去处理，需要将确认状态状态一并修改未确认失败。
					 *
					 * 2、确认状态为确认失败，这种情况是调用核心冲正失败导致，这种情况也需要当成差错去处理。
					 *
					 * 3、确认状态为确认成功，这种情况只能是退款交易重复退款导致。需要将多余的退款当成差错处理。
					 */
					// 将核心记账成功的公交卡退款记录修改为成功。激活或充值的交易必须当作差错去处理，不能当成功（因为只有atm再次发起确认成功后才能当作成功，然后才能与公交公司清算。）。
					sql = String.format(
							"UPDATE T_BUSCARD_JRNL SET TRAN_STAT='%s'WHERE PLAT_DATE='%s' AND BUSI_NO='%s' AND HOST_STAT='%s' AND TRAN_STAT!='%s' AND TRAN_TP='%s'",
							BusCardJrnlDO.STAT_SUCC, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
							BusCardJrnlDO.STAT_SUCC, BusCardJrnlDO.STAT_SUCC, BusCardJrnlDO.TRAN_TP_RTN);
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "修改公交卡登记簿中核心成功,交易状态不成功的数据条数:" + num + ", sql: " + sql);
					// 如果是退款交易，需要修改公交卡账户表中的退卡状态。
					sql = String.format("UPDATE T_BUSCARD_ACCT A SET A.STAT='%s' WHERE A.STAT!='%s' AND EXISTS "
									+ "(SELECT 1 FROM T_BUSCARD_JRNL B WHERE B.PLAT_DATE='%s' AND B.TRAN_STAT='%s' AND B.TRAN_TP='%s' AND B.BUSI_NO='%s' AND A.APP_ID=B.APP_ID )",
							BusCardAcctDO.STAT_RTN_SUCC, BusCardAcctDO.STAT_RTN_SUCC, chkTaskDo.getChkDate(),
							BusCardJrnlDO.STAT_SUCC, BusCardJrnlDO.TRAN_TP_RTN, chkTaskDo.getBusiNo());
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "修改公交卡账户表中退卡成功数据条数:" + num + ", sql: " + sql);
				}
				// 将核心失败 交易状态为超时的流水状态修改为失败 (核心超时 实际失败)
				sql = String.format(
						"UPDATE T_MLPP_BOOK A SET A.TRAN_STAT='%s' WHERE A.CLR_DATE='%s' AND A.BUSI_NO='%s' AND A.TRAN_STAT='%s' AND NOT EXISTS (SELECT 1 FROM T_MLPP_HOST_DTL B WHERE A.REQ_HOST_DATE=B.REQ_DATE AND A.REQ_HOST_SEQ=B.REQ_SEQ AND A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND B.DATA='%s')",
						BookDOConst.TRAN_STAT_FAIL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						BookDOConst.TRAN_STAT_TIMEOUT, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						chkTaskDo.getBusiNo());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "修改交易状态超时，核心失败的条数:" + num + ", sql: " + sql);
//                }

				// 6.pos勾对
				// 6.1本地有，收单有
				sql = String.format(
						"UPDATE %s A SET A.CHK_STAT='%s' WHERE A.SEQ_TP='%s' AND A.PLAT_DATE='%s' AND A.BUSI_NO='%s' AND EXISTS (SELECT 1 FROM T_MLPP_POS_DTL B WHERE CHK_DATE='%s' AND A.REQ_SEQ=B.POS_SEQ AND A.BUSI_NO='%s') ",
						TmpBookDO.TABLE_NAME, ChkConst.CHK_STAT_EQUAL, BookDOConst.SEQ_TYPE_ADDED,
						chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
				TrcLog.info(logFile, "sql:" + sql);
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地流水与收单一致数据条数:" + num);

				// 6.2 收单有，本地有
				sql = String.format(
						"UPDATE T_MLPP_POS_DTL A SET A.CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND BUSI_NO='%s' AND EXISTS (SELECT 1 FROM %s B WHERE B.PLAT_DATE='%s' AND SEQ_TP='%s' AND A.POS_SEQ=B.REQ_SEQ AND B.BUSI_NO='%s')",
						ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), TmpBookDO.TABLE_NAME,
						chkTaskDo.getChkDate(), BookDOConst.SEQ_TYPE_ADDED, chkTaskDo.getBusiNo());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "收单与本地流水一致数据条数:" + num + ", sql: " + sql);

				// 6.3本地有，收单无(或者通知落库成功 返回给渠道超时 渠道发起退款成功会出现这种情况)
				sql = String.format(
						"UPDATE %s A SET CHK_STAT='%s' WHERE PLAT_DATE='%s' AND SEQ_TP='%s' AND BUSI_NO='%s' AND CHK_STAT!='%s' AND NOT EXISTS (SELECT 1 FROM T_MLPP_POS_DTL B WHERE B.CHK_DATE='%s' AND A.REQ_SEQ=B.POS_SEQ AND B.BUSI_NO='%s')",
						TmpBookDO.TABLE_NAME, ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getChkDate(),
						BookDOConst.SEQ_TYPE_ADDED, chkTaskDo.getBusiNo(), ChkConst.CHK_STAT_EQUAL,
						chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "本地有收单无数据条数:" + num + ", sql: " + sql);
				if (num > 0) {
					// 这种情况一般不会有的。若真存在的话只能将本地流水更新为失败了。
					sql = String.format(
							"UPDATE %s SET TRAN_STAT='%s',HOST_STAT='%s' WHERE CLR_DATE='%s' AND SEQ_TP='%s' AND TRAN_STAT!='%s' AND BUSI_NO='%s' AND (PLAT_DATE, PLAT_SEQ) IN ( SELECT PLAT_DATE,PLAT_SEQ FROM T_MLPP_TMP_BOOK WHERE PLAT_DATE='%s' AND SEQ_TP='%s' AND CHK_STAT='%s' AND BUSI_NO='%s')",
							jrnlTabName, BookDOConst.TRAN_STAT_FAIL, BookDOConst.HOST_STAT_FAIL, chkTaskDo.getChkDate(),
							BookDOConst.SEQ_TYPE_ADDED, BookDOConst.TRAN_STAT_FAIL, chkTaskDo.getBusiNo(),
							chkTaskDo.getChkDate(), BookDOConst.SEQ_TYPE_ADDED, ChkConst.CHK_STAT_MORE_ZERO,
							chkTaskDo.getBusiNo());
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "由于收单对账文件中失败，修改登记簿中交易成功改为失败，交易状态改为失败的数据条数:" + num + ", sql: " + sql);
					// 如果出现这种情况 将缴费成功的缴费账单明细状态改为 待缴费
					sql = String.format(
							"UPDATE T_MLPP_OFFLINE_DTL A SET  A.STAT='%s',A.PLAT_DATE = '',A.PLAT_SEQ='' WHERE A.STAT='%s' AND PLAT_DATE='%s' AND BUSI_NO='%s' AND EXISTS (SELECT 1 FROM T_MLPP_BOOK B WHERE A.PLAT_DATE = B.PLAT_DATE AND A.PLAT_SEQ = B.PLAT_SEQ AND B.TRAN_STAT!='%s' AND SEQ_TP='%s')",
							OfflineDtlDO.STAT_WAIT_PAY, OfflineDtlDO.STAT_PAY_SUCC, chkTaskDo.getChkDate(),
							chkTaskDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, BookDOConst.SEQ_TYPE_ADDED);
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "由于收单对账文件中失败，修改对应的缴费明细状态为待缴费:" + num + ", sql: " + sql);
				}

				// 6.4 收单有，本地无
				// 1.如果收单有 本地有 但本地状态不为成功 只有可能是退款超时 实际收单成功
				// 2.如果收单有 本地不存在 （缴费通知超时 需要补录缴费流水或者调用退款接口超时 调用订单状态查询接口报错系统异常 实际收单处理成功 没有对应收单流水号）
				sql = String.format(
						"UPDATE T_MLPP_POS_DTL A SET CHK_STAT='%s' WHERE CHK_DATE='%s' AND BUSI_NO='%s' AND CHK_STAT='%s' AND A.MER_ORD_NO IS NOT NULL AND NOT EXISTS (SELECT 1 FROM %s B WHERE B.SEQ_TP='%s' AND B.REQ_SEQ=A.POS_SEQ AND B.PLAT_DATE='%s' AND B.BUSI_NO='%s')",
						ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
						ChkConst.CHK_STAT_INIT, TmpBookDO.TABLE_NAME, BookDOConst.SEQ_TYPE_ADDED,
						chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
				num = DBUtil.executeUpdate(sql);
				TrcLog.info(logFile, "收单有,本地无数据条数:" + num + ", sql: " + sql);
				if (num > 0) {
					// 更新book表中对应状态为成功.
					sql = String.format(
							"UPDATE %s SET TRAN_STAT='%s' WHERE CLR_DATE='%s' AND SEQ_TP='%s' AND BUSI_NO='%s' AND TRAN_STAT!='%s' AND (CLR_DATE,REQ_SEQ) IN (SELECT CHK_DATE,POS_SEQ FROM T_MLPP_POS_DTL WHERE CHK_DATE='%s' AND CHK_STAT='%s' AND BUSI_NO='%s')",
							jrnlTabName, BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getChkDate(), BookDOConst.SEQ_TYPE_ADDED,
							chkTaskDo.getBusiNo(), BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getChkDate(),
							ChkConst.CHK_STAT_MORE_ZERO, chkTaskDo.getBusiNo());
					num = DBUtil.executeUpdate(sql);
					TrcLog.info(logFile, "修改登记簿中退款超时，收单真实成功的数据条数:" + num + ", sql: " + sql);
					// 处理退款超时 收单真实退款成功的退款流水
					if (num > 0) {
						sql = String.format(
								"UPDATE T_MLPP_OFFLINE_DTL A SET A.STAT='%s',A.PLAT_DATE='',A.PLAT_SEQ='' WHERE A.BUSI_NO='%s' AND EXISTS (SELECT 1 FROM T_MLPP_BOOK B WHERE A.PLAT_DATE = B.REVS_DATE AND A.PLAT_SEQ=B.REVS_SEQ AND B.BUSI_NO='%s' AND B.PLAT_DATE='%s' AND SEQ_TP='%s' AND TRAN_TP='%s' AND TRAN_STAT='%s')",
								OfflineDtlDO.STAT_WAIT_PAY, chkTaskDo.getBusiNo(), chkTaskDo.getBusiNo(),
								chkTaskDo.getChkDate(), BookDOConst.SEQ_TYPE_ADDED, BookDOConst.TRAN_TP_RTN_PAY,
								BookDOConst.TRAN_STAT_SUCC);
						num = DBUtil.executeUpdate(sql);
						TrcLog.info(logFile, "修改登记簿中退款超时，收单真实成功的数据条数:" + num + ", sql: " + sql);
						sql = String.format(
								"UPDATE T_MLPP_POS_DTL A SET CHK_STAT='%s' WHERE A.CHK_DATE='%s' AND A.BUSI_NO='%s' AND A.CHK_STAT='%s' AND EXISTS (SELECT 1 FROM %s B WHERE B.TRAN_STAT='%s' AND A.CHK_DATE = B.CLR_DATE AND A.POS_SEQ = B.REQ_SEQ AND B.BUSI_NO = '%s')",
								ChkConst.CHK_STAT_EQUAL, chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(),
								ChkConst.CHK_STAT_MORE_ZERO, jrnlTabName, BookDOConst.TRAN_STAT_SUCC,
								chkTaskDo.getBusiNo());
						num = DBUtil.executeUpdate(sql);
						TrcLog.info(logFile, "修改收单对账明细表中退款超时为账平的数据条数:" + num + ", sql: " + sql);
					}

					// 处理收单存在，但本地不存在对应流水的（缴费进行补录；退款流水使用商户订单号进行关联）
					sql = String.format(
							"SELECT * FROM T_MLPP_POS_DTL WHERE CHK_DATE='%s' AND BUSI_NO='%s' AND CHK_STAT='%s'",
							chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), ChkConst.CHK_STAT_MORE_ZERO);
					int num1 = 0;
					num1 = DBUtil.executeSelect(sql, "T_MLPP_POS_DTL");
					if (num1 > 0) {
						for (int i = 0; i < num1; i++) {
							PosDtlDO posDtlDO = new PosDtlDO(i);
							// 处理因超时没有获取到对应收单退款流水号的退费流水 如果退款收单流水 将关联订单对应的缴费账单明细修改为待缴费
							if (!StringTool.isNullOrEmpty(posDtlDO.getOrigPosSeq())) {
								// 根据 商户订单号关联退费流水
								sql = String.format(
										"UPDATE T_MLPP_BOOK SET TRAN_STAT='%s',HOST_STAT='%s' WHERE CLR_DATE='%s' AND PLAT_SEQ='%s' AND BUSI_NO='%s'",
										BookDOConst.TRAN_STAT_SUCC, BookDOConst.HOST_STAT_SUCC, chkTaskDo.getChkDate(),
										posDtlDO.getMerOrdNo(), chkTaskDo.getBusiNo());
								num = DBUtil.executeUpdate(sql);
								TrcLog.info(logFile, "根据商户订单号关联收单退费流水sql: " + sql);
								// 根据退费流水号获取原交易流水 将原交易流水关联的缴费账单明细状态改为待缴费
								sql = String.format(
										"UPDATE T_MLPP_OFFLINE_DTL A SET A.STAT='%s',A.PLAT_DATE='',A.PLAT_SEQ='' WHERE A.BUSI_NO='%s' AND EXISTS (SELECT 1 FROM T_MLPP_BOOK B WHERE A.PLAT_DATE = B.REVS_DATE AND A.PLAT_SEQ=B.REVS_SEQ AND B.BUSI_NO='%s' AND B.PLAT_DATE='%s' AND B.PLAT_SEQ='%s')",
										OfflineDtlDO.STAT_WAIT_PAY, chkTaskDo.getBusiNo(), chkTaskDo.getBusiNo(),
										chkTaskDo.getChkDate(), posDtlDO.getMerOrdNo());
								num = DBUtil.executeUpdate(sql);
								TrcLog.info(logFile, "根据原交易流水修改关联缴费明细状态为待缴费: " + sql);
							} else {
								TrcLog.info(logFile, "开始补录流水");
								// 如果修改账单明细成功 修改10状态的收单对账明细为账平
								if (!dealBillDtls(posDtlDO)) {
									continue;
								}
							}
							// 如果修改账单明细成功 修改10状态的收单对账明细为账平
							posDtlDO.setChkStat(ChkConst.CHK_STAT_EQUAL);
							PosDtlDao.getInstance().updatePosDtl(posDtlDO, posDtlDO);
						}
					}

				}

				chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
				chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
				chkTaskDo.setRetMsg("处理成功");

				if (!BUSCARD_TP.equals(busiTp)) {
					// 更新收单对账明细表中的手续费到本地流水簿当中
					sql = String.format(
							"UPDATE %s A SET A.FEE_AMT= (SELECT B.FEE_AMT FROM T_MLPP_POS_DTL B WHERE B.CHK_STAT='%s' AND A.CLR_DATE = B.CHK_DATE AND A.REQ_SEQ = B.POS_SEQ AND B.BUSI_NO='%s') "
									+ "WHERE A.BUSI_NO ='%s' AND A.SEQ_TP ='%s' AND A.CLR_DATE ='%s' AND TRAN_STAT='%s' "
									+ "AND EXISTS ( SELECT 1 FROM T_MLPP_POS_DTL C WHERE C.CHK_STAT='%s' AND A.CLR_DATE = C.CHK_DATE AND A.REQ_SEQ = C.POS_SEQ AND C.BUSI_NO='%s')",
							jrnlTabName, ChkConst.CHK_STAT_EQUAL, chkTaskDo.getBusiNo(), chkTaskDo.getBusiNo(),
							BookDOConst.SEQ_TYPE_ADDED, chkTaskDo.getChkDate(), BookDOConst.TRAN_STAT_SUCC,
							ChkConst.CHK_STAT_EQUAL, chkTaskDo.getBusiNo());
					DBUtil.executeUpdate(sql);
				}
				// 2024-07-16 跟收单老师确认 如果收单渠道发起的缴费 并且存在优惠由商户承担 收单给的清算金额是已经扣除
				// 更新收单对账明细表中的交易金额-手续费到本流水簿
//                sql = String.format(
//                        "UPDATE %s A SET A.PRCTL_AMT= (SELECT B.TRAN_AMT - B.FEE_AMT FROM T_MLPP_POS_DTL B WHERE B.CHK_STAT='%s' AND A.CLR_DATE = B.CHK_DATE AND A.REQ_SEQ = B.POS_SEQ AND B.BUSI_NO='%s')" +
//                                "WHERE A.BUSI_NO ='%s' AND A.SEQ_TP ='%s' AND A.CLR_DATE ='%s' AND TRAN_STAT='%s'",
//                        jrnlTabName, ChkConst.CHK_STAT_EQUAL, chkTaskDo.getBusiNo(), chkTaskDo.getBusiNo(), BookDOConst.SEQ_TYPE_ADDED,
//                        chkTaskDo.getChkDate(), BookDOConst.TRAN_STAT_SUCC);
//                DBUtil.executeUpdate(sql);

				// 业务要求t_chk_task中营销平台的总金额是没有差错的总金额。因此特殊处理一下。
				try {
					// 通过mlpp_book 表获取到缴费状态为01-成功的平台日期和平台流水，然后去关联
					String pubTabName = "T_TOT_TMP";
					String sqlTmp = String.format(
							"SELECT COUNT(*) AS TOT_NUM, SUM(DCT_NUM) AS TOT_AMT FROM T_MLPP_DCT_CHK_DTL WHERE CHK_DATE='%s' AND CHK_STAT='%s' AND BUSI_NO='%s' "
									+ "AND ORD_NO IN(SELECT PLAT_DATE||PLAT_SEQ FROM "
									+ "%s WHERE PLAT_DATE='%s' AND TRAN_STAT='%s' AND BUSI_NO='%s')",
							chkTaskDo.getChkDate(), ChkConst.CHK_STAT_EQUAL, chkTaskDo.getBusiNo(), jrnlTabName,
							chkTaskDo.getChkDate(), BookDOConst.TRAN_STAT_SUCC, chkTaskDo.getBusiNo());
					TrcLog.info(logFile, "统计交易成功，核销营销平台总数的sql:%s", sqlTmp);
					ElemUtil.delete(pubTabName);
					DBUtil.executeSelect(sqlTmp, pubTabName);
					PubTotTmp pubTotTmp = new PubTotTmp(0);
					ElemUtil.delete(pubTabName);

					TrcLog.info(logFile, "流水勾对后营销总笔数：%d, 总金额:%.2f", pubTotTmp.getTotNum(), pubTotTmp.getTotAmt());
					sqlTmp = String.format(
							"UPDATE T_MLPP_CHK_TASK SET TOT_NUM =%d, TOT_AMT = %.2f WHERE CHK_DATE ='%s' AND TASK_NO ='LOAD_DCT_FILE' AND BUSI_NO ='%s'",
							pubTotTmp.getTotNum(), pubTotTmp.getTotAmt(), chkTaskDo.getChkDate(),
							chkTaskDo.getBusiNo());
					TrcLog.info(logFile, "更新营销对账总条数总笔数sql:%s", sqlTmp);
					num = DBUtil.executeUpdate(sqlTmp);
					TrcLog.info(logFile, "num=" + num);
				} catch (Exception e) {
					e.printStackTrace(BaseLog.getExpOut());
				}

				TrcLog.info(logFile, "勾对完成...");
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc().replace("'", ""));
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
			} finally {
				if (lockStat) {
					// 释放锁定状态。
					chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
					chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
					chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
					ChkTaskDO whereChkTaskDO = new ChkTaskDO();
					whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
					whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
					whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
					whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());

					instance.updateChkTask(chkTaskDo, whereChkTaskDO);
					DBUtil.commit();
				}
			}
		}
	}

	/**
	 * 超时处理
	 * @param bookDO 超时退费流水
	 */
	private void updateOfflineDtl(BookDO bookDO,String chkStat) {
		String longRmrk = bookDO.getLongRmrk();
		String[] dtlInfos = longRmrk.split("\\|");
		OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
		whereOfflineDtlDO.setBusiNo(bookDO.getBusiNo());
		whereOfflineDtlDO.setProjName(dtlInfos[0]);
		whereOfflineDtlDO.setOweMonth(dtlInfos[1]);
		whereOfflineDtlDO.setPayNo(dtlInfos[2]);
		OfflineDtlDO offlineDtlDO = OfflineDtlDao.getInstance().getOfflineDtlDO(whereOfflineDtlDO);
		String sql = "";

		BookDO origBookDO = BookDao.getInstance().getBookByPlatDateSeq(bookDO.getRevsSeq(), bookDO.getRevsDate());
		//本地多核心少
		if(chkStat.equals(ChkConst.CHK_STAT_MORE_ZERO)){
			// 更新原交易信息。
			double rfndAmt = LppsUtils.sub(origBookDO.getRfndAmt(), bookDO.getPrctlAmt());
			origBookDO.setRfndAmt(rfndAmt);
			if (LppsUtils.compareZeroAmt(rfndAmt) == 0) {
				origBookDO.setRfndStat(BookDOConst.REF_STAT_INIT);
			} else {
				origBookDO.setRfndStat(BookDOConst.REF_STAT_FAIL);
			}

			//缴费账单明细的退费金额
			double sumRfndAmt = LppsUtils.sub(offlineDtlDO.getRfndAmt(), bookDO.getPrctlAmt());
			//缴费账单明细的退费金额、退费日期、退费流水
			sql = String.format(
					"UPDATE T_MLPP_OFFLINE_DTL SET RFND_AMT='%s' WHERE BUSI_NO='%s' AND PROJ_NAME='%s' AND STU_ID='%s' AND OWE_MONTH='%s'",
					sumRfndAmt, bookDO.getBusiNo(), dtlInfos[0], dtlInfos[2], dtlInfos[1]);
		}else{
			double rfndAmt = LppsUtils.add(origBookDO.getRfndAmt(), bookDO.getPrctlAmt());
			origBookDO.setRfndAmt(rfndAmt);
			if (LppsUtils.compareAmt(rfndAmt, origBookDO.getPrctlAmt()) == 0) {
				origBookDO.setRfndStat(BookDOConst.REF_STAT_SUCC);
			} else {
				origBookDO.setRfndStat(BookDOConst.REF_STAT_FAIL);
			}
			//缴费账单明细的退费金额
			double sumRfndAmt = LppsUtils.add(offlineDtlDO.getRfndAmt(), bookDO.getPrctlAmt());
			//缴费账单明细的退费金额、退费日期、退费流水
			sql = String.format(
					"UPDATE T_MLPP_OFFLINE_DTL SET RFND_AMT='%s',RFND_DATE='%s',RFND_PLAT_SEQ='%s' WHERE BUSI_NO='%s' AND PROJ_NAME='%s' AND STU_ID='%s' AND OWE_MONTH='%s'",
					sumRfndAmt, bookDO.getPlatDate(), bookDO.getPlatSeq(), bookDO.getBusiNo(), dtlInfos[0], dtlInfos[2], dtlInfos[1]);
		}
		// 更新原交易信息。
		BookDao.getInstance().updateBook(origBookDO, origBookDO);
		DBUtil.executeUpdate(sql);
	}

	/**
	 * 缴费账单序号获取对应的缴费账单明细 修改缴费账单明细
	 *
	 * @param posDtlDO
	 * @return
	 */
	private boolean dealBillDtls(PosDtlDO posDtlDO) {
		String logFile = PubUtil.getLogFile();
		// 根据收单对账信息的缴费账单编号获取对应的缴费账单
		String payBillNo = posDtlDO.getPayBillNo();
		OfflineBillDO whereBillDo = new OfflineBillDO();
		whereBillDo.setBusiNo(LocalHeadUtil.getBusiNo());
		whereBillDo.setPayBillNo(payBillNo);
		OfflineBillDO offlineBillDO = OfflineBillDao.getInstance().getOfflineBillDO(whereBillDo);
		if (null == offlineBillDO) {
			return false;
		}
		// 解析账单明细
		String payBillSer = posDtlDO.getPayBillSer();
		String payBill = LppsUtils.gzipUncompress(offlineBillDO.getMsgClob());
		byte[] decode = Base64.getDecoder().decode(payBill);
		String data = new String(decode);
		TrcLog.info(logFile, "请求扩展数据[%s]", data);
		JSONObject parse = (JSONObject) JSON.parse(data);
		JSONArray list = parse.getJSONArray("list");
		JSONArray jsonArray = new JSONArray();
		if (StringTool.isNullOrEmpty(payBillSer)) {
			jsonArray = list;
		} else {
			String[] billNos = payBillSer.split("-");
			for (String billNo : billNos) {
				JSONObject jsonObject = list.getJSONObject(Integer.parseInt(billNo) - 1);
				jsonArray.add(jsonObject);
			}
		}
		String projTp = parse.getString("proj_tp");
		String stuId = parse.getString("stu_id");
		String name = parse.getString("name");
		String stuClass = parse.getString("stu_class");
		double totAmt = 0.00;
		List<OfflineDtlDO> dtlListsDos = new ArrayList<>();
		// 获取待缴费账单明细
		for (int j = 0; j < jsonArray.size(); j++) {
			JSONObject object = (JSONObject) jsonArray.get(j);
			OfflineDtlDO whereOfflineDtlDO = new OfflineDtlDO();
			whereOfflineDtlDO.setBusiNo(object.getString("busi_no"));
			whereOfflineDtlDO.setProjName(object.getString("proj_name"));
			whereOfflineDtlDO.setProjTp(object.getString("proj_tp"));
			whereOfflineDtlDO.setOweMonth(object.getString("owe_month"));
			whereOfflineDtlDO.setSubSer(object.getInteger("sub_ser"));
			if (OfflineProjDO.PROJ_TP_MER_IMPORT.equals(projTp)) {
				OfflineDtlDO offlineDtlDO = OfflineDtlDao.getInstance().getOfflineDtlDOSer(whereOfflineDtlDO);
				offlineDtlDO.setStuId(stuId);
				offlineDtlDO.setName(name);
				offlineDtlDO.setStuClass(stuClass);
				dtlListsDos.add(offlineDtlDO);
				if (!OfflineDtlDO.STAT_WAIT_PAY.equals(offlineDtlDO.getStat())
						&& !OfflineDtlDO.STAT_RTN_ALL.equals(offlineDtlDO.getStat())) {
					TrcLog.info(logFile,
							"对账流水勾兑：缴费项" + offlineDtlDO.getProjName() + ",序号" + offlineDtlDO.getSubSer() + "状态不是待缴费状态");
					// 如果一条不是 待缴费 整个缴费账单就没有必要继续遍历了
					return false;
				}
				totAmt = LppsUtils.add(totAmt, LppsUtils.sub(offlineDtlDO.getTotAmt(), offlineDtlDO.getDctAmt()));
			} else {
				// 自主录入的交易，需要手动将缴费信息补充完成。
				OfflineDtlDO offlineDtlDO = new OfflineDtlDO();
				offlineDtlDO.setBusiNo(whereOfflineDtlDO.getBusiNo());
				offlineDtlDO.setBusiName(whereOfflineDtlDO.getBusiName());
				offlineDtlDO.setProjName(whereOfflineDtlDO.getProjName());
				offlineDtlDO.setProjTp(projTp);
				offlineDtlDO.setCrtDate(PubUtil.getPlatDate());
				offlineDtlDO.setOweMonth(whereOfflineDtlDO.getOweMonth());
				offlineDtlDO.setStat(OfflineDtlDO.STAT_WAIT_PAY);
				offlineDtlDO.setChnlNo(SysHeadUtil.getChnlNo());
				// 将学号、姓名等保存到OFFLINE_DTL中
				offlineDtlDO.setStuId(stuId);
				offlineDtlDO.setName(name);
				offlineDtlDO.setStuClass(stuClass);
				offlineDtlDO.setTotAmt(object.getDoubleValue("tot_amt"));
				offlineDtlDO.setPrctlAmt(offlineDtlDO.getTotAmt());
				dtlListsDos.add(offlineDtlDO);
				// 检查交易金额是否与系统配置一致。
				OfflineProjDO whereOfflineProjDO = new OfflineProjDO();
				whereOfflineProjDO.setBusiNo(offlineDtlDO.getBusiNo());
				whereOfflineProjDO.setProjName(offlineDtlDO.getProjName());
				whereOfflineProjDO.setProjTp(projTp);
				OfflineProjDO offlineProjDO = OfflineProjDao.getInstance().getOfflineProjDO(whereOfflineProjDO);
				if (LppsUtils.compareAmt(offlineProjDO.getAmt(), offlineDtlDO.getTotAmt()) != 0) {
					TrcLog.info(logFile, "系统对账时缴费项" + offlineDtlDO.getProjName() + "金额与系统配置金额不一致");
					continue;
				}
				totAmt = LppsUtils.add(totAmt, LppsUtils.sub(offlineDtlDO.getTotAmt(), offlineDtlDO.getDctAmt()));
			}
		}
		// 校验总金额是否一致
		if (LppsUtils.compareAmt(totAmt, posDtlDO.getTranAmt()) != 0) {
			TrcLog.info(logFile, "系统对账时计算待缴费总金额[%f],上送缴费总金额[%f],待缴费明细总金额与系统不一致", totAmt, posDtlDO.getTranAmt());
			return false;
		}
		OfflineDtlDao offlineDtlDao = OfflineDtlDao.getInstance();
		// 生成补录流水
		BookDO bookDO = new BookDO();
		if (!CollectionUtils.isEmpty(dtlListsDos)) {
			bookDO.setPlatDate(posDtlDO.getChkDate());
			bookDO.setPlatSeq(LppsUtils.getPlatSeq());
			bookDO.setName(dtlListsDos.get(0).getName());
			if (OfflineProjDO.PROJ_TP_MER_IMPORT.equals(projTp)) {
				for (OfflineDtlDO offlineDtlDO : dtlListsDos) {
					offlineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
					offlineDtlDO.setPlatDate(bookDO.getPlatDate());
					offlineDtlDO.setPlatSeq(bookDO.getPlatSeq());
					offlineDtlDao.updateOfflineDtl(offlineDtlDO, offlineDtlDO);
				}
			} else {
				// 自主录入的需要插入缴费明细表。
				for (OfflineDtlDO offlineDtlDO : dtlListsDos) {
					offlineDtlDO.setStat(OfflineDtlDO.STAT_PAY_SUCC);
					// 获取批次最大序号。
					Long offlineMaxSer = offlineDtlDao.getOfflineMaxSer(offlineDtlDO);
					offlineDtlDO.setSubSer(offlineMaxSer + 1);
					offlineDtlDao.insertOfflineDtl(offlineDtlDO);
				}
			}
			bookDO.setClrDate(posDtlDO.getChkDate());
			bookDO.setReqSeq(posDtlDO.getPosSeq());
			bookDO.setBusiNo(posDtlDO.getBusiNo());
			bookDO.setFeeAmt(posDtlDO.getFeeAmt());
			bookDO.setTotAmt(posDtlDO.getTranAmt());
			bookDO.setPayNo(posDtlDO.getPayNo());
			//设置对账状态 否则补录流水无法汇总清算金额到清算明细表
			bookDO.setChkStat(BookDOConst.CHK_STAT_TODO);
			bookDO.setSeqTp(BookDOConst.SEQ_TYPE_ADDED);
			bookDO.setTranTp(BookDOConst.TRAN_TP_OFFLINE_PAY);
			bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
			bookDO.setTranStat(BookDOConst.TRAN_STAT_SUCC);
			BookDao.getInstance().insertBook(bookDO);
		}
		return true;
	}

	/**
	 * 生成差错,汇总
	 */
	public void chkDealAll() {
		ChkTaskDao instance = ChkTaskDao.getInstance();
		String logFile = PubUtil.getLogFile();
		// 1、检查待取核心对账文件的任务
		List<ChkTaskDO> taskLists = instance.listWaitDealChkTask(ChkTaskDO.CHK_ALL);
		if (taskLists == null || taskLists.size() == 0) {
			return;
		}
		boolean lockStat = false;
		// 循环处理明细
		for (ChkTaskDO chkTaskDo : taskLists) {
			try {
				lockStat = false;
				// 1、检查前置依赖是否完成
				int rec = instance.chkTaskDealBefore(chkTaskDo.getChkDate(), ChkTaskDO.CHK_DTL, chkTaskDo.getBusiNo());
				if (rec > 0) {
					TrcLog.info(logFile, "数据勾对还未全部完成，暂不能执行差错。");
					continue;
				}

				// 2、锁定任务。
				rec = instance.updateChkTaskForLockStat(chkTaskDo, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES,
						chkTaskDo.getChkStat(), chkTaskDo.getBusiNo());
				if (rec != 1) {
					TrcLog.info(logFile, "锁定任务失败，chkDate=%s, taskNo=%s", chkTaskDo.getChkDate(),
							chkTaskDo.getChkStat());
					continue;
				}
				lockStat = true;
				// !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_YES);
				if (StringTool.isNullOrEmpty(chkTaskDo.getStrTime()))
					chkTaskDo.setStrTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

				// 2024-02-27新增公交卡对账改造--begin
				// 加载业务信息
				String busiNo = chkTaskDo.getBusiNo();
				Map<String, Object> entrMap = LppsUtils.getEntrByBusiNo(busiNo);
				String busiTp = (String) entrMap.get("SHORT_RMRK");
				// 流水表，默认是联机缴费的登记簿，特殊业务在进行修改
				String jrnlTabName = BookDO.TABLE_NAME;
				if (BUSCARD_TP.equals(busiTp)) {
					jrnlTabName = BusCardJrnlDO.TABLE_NAME;
				}
				// 2024-02-27新增公交卡对账改造--end

				// 3、登记差错。。。
				Long errCount = dealChkErrDtl(chkTaskDo, jrnlTabName);

				// 4、汇总成功总数。
				String pubTabName = "T_TOT_TMP";
				StringBuilder sb = new StringBuilder();
				if (BookDO.TABLE_NAME.equals(jrnlTabName)) {
					sb.append(
							"SELECT COUNT(*) AS TOT_NUM, DECODE(SUM(TOT_AMT), NULL,0, SUM(TOT_AMT)) AS TOT_AMT FROM T_MLPP_BOOK WHERE CLR_DATE='")
							.append(chkTaskDo.getChkDate()).append("' AND TRAN_STAT='01' AND RFND_STAT='00'")
							.append(" AND BUSI_NO='").append(chkTaskDo.getBusiNo()).append("'");
				} else if (BusCardJrnlDO.TABLE_NAME.equals(jrnlTabName)) {
					sb.append(
							"SELECT COUNT(*) AS TOT_NUM, DECODE(SUM(TRAN_AMT), NULL,0, SUM(TRAN_AMT)) AS TOT_AMT FROM T_BUSCARD_JRNL WHERE PLAT_DATE='")
							.append(chkTaskDo.getChkDate()).append("' AND TRAN_STAT='01'").append(" AND BUSI_NO='")
							.append(chkTaskDo.getBusiNo()).append("'");
				}
				ElemUtil.delete(pubTabName);
				rec = DBUtil.executeSelect(sb.toString(), pubTabName);
				PubTotTmp pubTotTmp = new PubTotTmp(0);
				chkTaskDo.setErrNum(errCount);
				chkTaskDo.setTotNum(pubTotTmp.getTotNum());
				chkTaskDo.setTotAmt(pubTotTmp.getTotAmt());
				chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
				chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
				chkTaskDo.setRetMsg("处理成功");
				TrcLog.info(logFile, "对账任务登记完成");

				// 登记一下公交卡业务通知三方任务。
				if (BUSCARD_TP.equals(busiTp)) {
					try {
						OthNoticeDO noticeDO = new OthNoticeDO();
						noticeDO.setBusiNo(busiNo);
						noticeDO.setBusiName(chkTaskDo.getBusiName());
						noticeDO.setChkDate(chkTaskDo.getChkDate());
						noticeDO.setTaskTp(OthNoticeDO.TASK_TP_CHK_NOTICE);
						noticeDO.setStat(OthNoticeDO.STAT_WAIT_NOTICE);
						noticeDO.setTotNum(0);
						noticeDO.setTotAmt(0.00);
						noticeDO.setLockStat(OthNoticeDO.LOCK_STAT_NO);
						noticeDO.setProcNum(0);
						if (null == OthNoticeDao.getInstance().getOthNoticeDO(noticeDO)) {
							OthNoticeDao.getInstance().insertOthNotice(noticeDO);
						}
					} catch (Exception e) {
						e.printStackTrace(BaseLog.getExpOut());
						TrcLog.info(logFile, e.getMessage());
					}
				}
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc().replace("'", ""));
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
			} finally {
				if (lockStat) {
					// 释放锁定状态。
					chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
					chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
					chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
					ChkTaskDO whereChkTaskDO = new ChkTaskDO();
					whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
					whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
					whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
					whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());

					instance.updateChkTask(chkTaskDo, whereChkTaskDO);
					DBUtil.commit();
				}
			}
		}

	}

	/**
	 * 申请核心对账文件并加载数据库
	 */
	public void chkTaskProcHost() {
		ChkTaskDao instance = ChkTaskDao.getInstance();
		String logFile = PubUtil.getLogFile();
		// 1、检查待取核心对账文件的任务
		List<ChkTaskDO> hostTaskLists = instance.listWaitDealChkTask(ChkTaskDO.LOAD_HOST_FILE);
		if (hostTaskLists == null || hostTaskLists.size() == 0) {
			return;
		}
		boolean lockStat = false;
		ChkFileDao chkFileDao = ChkFileDao.getInstance();
		boolean fileFlg = false;
		// 循环处理明细
		for (ChkTaskDO chkTaskDo : hostTaskLists) {
			//这里跟营销获取对账文件、收单获取对账文件区分开 防止循环中上一个任务不同业务种类的数据污染此任务（一个业务种类一个对账文件）
			ChkFileDO chkFileDO = new ChkFileDO();
			chkFileDO.setChkDate(chkTaskDo.getChkDate());
			chkFileDO.setSys(ChkTaskDO.SYS_HOST);
			chkFileDO.setBusiKd(chkTaskDo.getDac());
			fileFlg = false;

			try {
				lockStat = false;
				TrcLog.info(logFile, "%s", chkTaskDo.toString());
				// 1、锁定任务。
				int rec = instance.updateChkTaskForLockStat(chkTaskDo, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES,
						chkTaskDo.getChkStat(), chkTaskDo.getBusiNo());
				if (rec != 1) {
					TrcLog.info(logFile, "锁定任务失败，chkDate=%s, taskNo=%s, busiNo=%s", chkTaskDo.getChkDate(),
							chkTaskDo.getTaskNo(), chkTaskDo.getBusiNo());
					continue;
				}
				lockStat = true;
				// !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_YES);
				if (StringTool.isNullOrEmpty(chkTaskDo.getStrTime()))
					chkTaskDo.setStrTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

				fileFlg = chkFileDao.getAndLockFileTask(chkFileDO);
				if (fileFlg) {
					if (StringTool.isNullOrEmpty(chkFileDO.getHostSeq())) {
						// 如果都没有申请过，则重新申请。
						String hostSeq = sendFileQryRequest(chkTaskDo);
						chkTaskDo.setShortRmrk(hostSeq);
						chkFileDO.setHostSeq(hostSeq);
						chkFileDO.setHostDate(chkTaskDo.getMidRmrk());
						chkFileDO.setStrTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

						// 查询成功，待下次任务进行下载
						chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
						chkTaskDo.setRetMsg("申请核心对账文件成功");
						chkTaskDo.setChkStat(ChkTaskDO.STAT_DOING);
					} else {
						TrcLog.info(logFile,"委托号已经申请");
						if (ChkFileDO.STAT_SUCC.equals(chkFileDO.getStat())) {
							// 如果对账文件已经下载，则更新汇总信息。
							chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
							chkTaskDo.setFileName(chkFileDO.getFileName());
							chkTaskDo.setShortRmrk(chkFileDO.getHostSeq());
							chkTaskDo.setMidRmrk(chkFileDO.getHostDate());
							// 汇总业务的总笔数和总金额。
							String sqlTmp = String.format(
									"SELECT COUNT(*) AS TOT_NUM, SUM(TRAN_AMT) AS TOT_AMT FROM T_MLPP_HOST_DTL"
											+ " WHERE CHK_DATE ='%s' AND DATA='%s' ",
									chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
							String pubTabName = "T_TOT_TMP";
							ElemUtil.delete(pubTabName);
							DBUtil.executeSelect(sqlTmp, pubTabName);
							PubTotTmp pubTotTmp = new PubTotTmp(0);
							chkTaskDo.setTotNum(pubTotTmp.getTotNum());
							chkTaskDo.setTotAmt(pubTotTmp.getTotAmt());
							// 设置任务状态为成功。
							chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
							chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
							chkTaskDo.setRetMsg("处理成功");
						} else {
							// 防止刚申请就查询，根据时间进行过滤一下。
							String nowTime = DateTool.getNowDateByFmt("yyyyMMddHHmmss");
							if (LppsUtils.getNextDate(chkFileDO.getStrTime(), "yyyyMMddHHmmss", Calendar.MINUTE, 5)
									.compareTo(nowTime) > 0) {
								return;
							}

							// 如果委托号不为空，则查询核心是否生成文件完成。
							if (!ChkFileDO.STAT_SUCC.equals(chkFileDO.getStat())) {
								TrcLog.info(logFile, "准备调用1694查询核心处理状态。");
								// 为了和优化前保持数据一致，将短备注保存委托号，中备注保存核心日期。
								chkTaskDo.setShortRmrk(chkFileDO.getHostSeq());
								chkTaskDo.setMidRmrk(chkFileDO.getHostDate());
								TrcLog.info(logFile, "准备调用1694查询  委托号为" + chkTaskDo.getShortRmrk());
								String fileName = qryFileStatusResult(chkTaskDo.getShortRmrk());
								if (StringTool.isNullOrEmpty(fileName)) {
									TrcLog.info(logFile, "核心对账文件尚未处理完成，等待下一次继续查询。");
									return;
								}
								chkTaskDo.setFileName(fileName);
								chkFileDO.setFileName(fileName);
								downHostChkFile(chkTaskDo);
								// 设置文件任务状态为成功。
								chkFileDO.setStat(ChkFileDO.STAT_SUCC);
								chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
								chkTaskDo.setRetMsg("处理成功");
								chkFileDO.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
							}
						}
					}
				}
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc().replace("'", ""));
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
			} finally {
				if (lockStat) {
					// 释放锁定状态。
					chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
					chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
					chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
					ChkTaskDO whereChkTaskDO = new ChkTaskDO();
					whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
					whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
					whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
					whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());

					instance.updateChkTask(chkTaskDo, whereChkTaskDO);
					DBUtil.commit();
				}

				if (fileFlg) {
					chkFileDO.setLockStat(ChkFileDO.LOCK_NO);
					chkFileDao.updateChkFile(chkFileDO, chkFileDO);
					DBUtil.commit();
				}
			}
		}
	}

	/**
	 * 处理营销平台对账任务
	 */
	public void chkTaskProcDct() {
		ChkTaskDao instance = ChkTaskDao.getInstance();
		String logFile = PubUtil.getLogFile();
		// 1、检查待取核心对账文件的任务
		List<ChkTaskDO> dctTaskLists = instance.listWaitDealChkTask(ChkTaskDO.LOAD_DCT_FILE);
		if (dctTaskLists == null || dctTaskLists.size() == 0) {
			return;
		}
		ChkFileDao chkFileDao = ChkFileDao.getInstance();
		ChkFileDO chkFileDO = new ChkFileDO();
		boolean fileFlg = false;
		boolean lockStat = false;
		// 循环处理明细
		for (ChkTaskDO chkTaskDo : dctTaskLists) {
			chkFileDO.setChkDate(chkTaskDo.getChkDate());
			chkFileDO.setSys(ChkTaskDO.SYS_YXPT);
			chkFileDO.setBusiKd(ChkTaskDO.SYS_YXPT);
			fileFlg = false;
			try {
				lockStat = false;
				// 1、锁定任务。
				int rec = instance.updateChkTaskForLockStat(chkTaskDo, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES,
						chkTaskDo.getChkStat(), chkTaskDo.getBusiNo());
				if (rec != 1) {
					TrcLog.info(logFile, "锁定任务失败，chkDate=%s, taskNo=%s", chkTaskDo.getChkDate(),
							chkTaskDo.getChkStat());
					continue;
				}
				lockStat = true;
				// !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_YES);
				if (StringTool.isNullOrEmpty(chkTaskDo.getStrTime()))
					chkTaskDo.setStrTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
				fileFlg = chkFileDao.getAndLockFileTask(chkFileDO);
				if(fileFlg){
					if( !chkFileDO.getStat().equals(ChkFileDO.STAT_SUCC)){
						// 2、 下载营销平台对账文件。
						downDctChkFile(chkTaskDo);
						//如果对账文件还未生成  跳出该方法 防止还没有处理完营销平台对账文件 任务自动完成
						if(StringTool.isNullOrEmpty(chkTaskDo.getFileName())){
							continue;
						}
						chkFileDO.setStat(ChkFileDO.STAT_SUCC);
						chkFileDO.setFileName(chkTaskDo.getFileName());
					}
					chkTaskDo.setFileName(chkFileDO.getFileName());
					chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
					if (ChkTaskDO.STAT_SUCC.equals(chkTaskDo.getChkStat())) {
						String pubTabName = "T_TOT_TMP";
						// 更新优惠总金额和总笔数
						String sqlTmp = String.format(
								"SELECT COUNT(*) AS TOT_NUM, SUM(DCT_NUM) AS TOT_AMT FROM T_MLPP_DCT_CHK_DTL A "
										+ "WHERE A.CHK_DATE='%s' AND A.BUSI_NO='%s' AND A.TRAN_TP ='1' AND A.STAT='1' AND NOT EXISTS ( SELECT 1 FROM T_MLPP_DCT_CHK_DTL B WHERE B.CHK_DATE='%s' AND B.BUSI_NO='%s' AND B.TRAN_TP ='2' AND B.STAT='1' AND A.ORD_NO=B.ORD_NO AND A.DCT_ID=B.DCT_ID)",
								chkTaskDo.getChkDate(), chkTaskDo.getBusiNo(), chkTaskDo.getChkDate(),
								chkTaskDo.getBusiNo());
						ElemUtil.delete(pubTabName);
						DBUtil.executeSelect(sqlTmp, pubTabName);
						PubTotTmp pubTotTmp = new PubTotTmp(0);
						chkTaskDo.setTotNum(pubTotTmp.getTotNum());
						chkTaskDo.setTotAmt(pubTotTmp.getTotAmt());
						chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
						chkTaskDo.setRetMsg("处理成功");
					}
				}
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc());
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
			} finally {
				if (lockStat) {
					// 释放锁定状态。
					chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
					chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
					chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
					ChkTaskDO whereChkTaskDO = new ChkTaskDO();
					whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
					whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
					whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
					whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());

					instance.updateChkTask(chkTaskDo, whereChkTaskDO);
					DBUtil.commit();
				}
				//营销下载解析任务解锁
				if (fileFlg) {
					chkFileDO.setLockStat(ChkFileDO.LOCK_NO);
					chkFileDao.updateChkFile(chkFileDO, chkFileDO);
					DBUtil.commit();
				}
			}
		}
	}

	/**
	 * 处理收单对账文件
	 */
	public void chkTaskProcPos() {
		ChkTaskDao instance = ChkTaskDao.getInstance();
		String logFile = PubUtil.getLogFile();
		// 1、检查待取收单对账文件的任务
		List<ChkTaskDO> hostTaskLists = instance.listWaitDealChkTask(ChkTaskDO.LOAD_POS_FILE);
		if (hostTaskLists == null || hostTaskLists.size() == 0) {
			return;
		}
		boolean lockStat = false;
		ChkFileDao chkFileDao = ChkFileDao.getInstance();
		ChkFileDO chkFileDO = new ChkFileDO();
		boolean fileFlg = false;
		// 循环处理明细
		for (ChkTaskDO chkTaskDo : hostTaskLists) {
			chkFileDO.setChkDate(chkTaskDo.getChkDate());
			chkFileDO.setSys(ChkTaskDO.SYS_POS);
			chkFileDO.setBusiKd(ChkTaskDO.SYS_POS);
			fileFlg = false;
			try {
				lockStat = false;
				// 1、锁定任务。
				int rec = instance.updateChkTaskForLockStat(chkTaskDo, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES,
						chkTaskDo.getChkStat(), chkTaskDo.getBusiNo());
				if (rec != 1) {
					TrcLog.info(logFile, "锁定任务失败，chkDate=%s, taskNo=%s", chkTaskDo.getChkDate(),
							chkTaskDo.getChkStat());
					continue;
				}
				lockStat = true;
				// !!!一定要先设置锁定状态，防止中间有任务更新造成锁定状态丢失。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_YES);
				if (StringTool.isNullOrEmpty(chkTaskDo.getStrTime())) {
					chkTaskDo.setStrTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
				}
				// 检查是否开通收单渠道，如果未开通则跳过。
				if (LppsUtils.checkPosChnlOPen(chkTaskDo.getBusiNo())) {
					TrcLog.info(logFile, "业务开通了收单缴费渠道，准备进行收单对账。");
					fileFlg = chkFileDao.getAndLockFileTask(chkFileDO);
					if(fileFlg){
						if(!chkFileDO.getStat().equals(ChkFileDO.STAT_SUCC)){
							TrcLog.info(logFile, "收单文件名称：[%s]",chkTaskDo.getFileName());
							// 2、 下载收单对账文件  只下载解析一次
							if (StringTool.isNullOrEmpty(chkTaskDo.getFileName())) {
								downPosChkFile(chkTaskDo);
								//如果对账文件已经解析入库 给对账文件控制表的实体类文件名称字段赋值
								if(!StringTool.isNullOrEmpty(chkTaskDo.getFileName())){
									chkFileDO.setFileName(chkTaskDo.getFileName());
								}
							}
						}

						// 3、 处理清算文件 只下载解析一次
						if (!StringTool.isNullOrEmpty(chkTaskDo.getFileName()) && StringTool.isNullOrEmpty(chkFileDO.getShortRmrk())) {
							downPosClrFile(chkTaskDo);
							//如果文件名称包含CLEAR 证明当日清算文件已经解析完毕
							if(!StringTool.isNullOrEmpty(chkTaskDo.getFileName()) && chkTaskDo.getFileName().contains("CLEAR")){
								//文件控制表 短备注存放清算文件名称
								chkFileDO.setShortRmrk(chkTaskDo.getFileName());
								chkFileDO.setStat(ChkTaskDO.STAT_SUCC);
							}

						}
						//下载收单对账文件时  已经将对应业务的对账任务的文件名称赋值了  之后只处理那些文件名称为空的对账任务
						//4. 对账任务汇总
						if(StringTool.isNullOrEmpty(chkTaskDo.getFileName())){
							//汇总统计业务明细汇总金额、笔数
							String sqlTmp = String.format(
									"SELECT COUNT(*) AS TOT_NUM, SUM(TRAN_AMT) AS TOT_AMT FROM T_MLPP_POS_DTL"
											+ " WHERE CHK_DATE ='%s' AND BUSI_NO='%s' AND MER_ORD_NO IS NOT NULL",
									chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
							String pubTabName = "T_TOT_TMP";
							ElemUtil.delete(pubTabName);
							DBUtil.executeSelect(sqlTmp, pubTabName);
							PubTotTmp pubTotTmp = new PubTotTmp(0);
							chkTaskDo.setTotNum(pubTotTmp.getTotNum());
							chkTaskDo.setTotAmt(pubTotTmp.getTotAmt());
							chkTaskDo.setFileName(chkFileDO.getFileName());
						}

						if(!StringTool.isNullOrEmpty(chkFileDO.getShortRmrk())
								&& chkFileDO.getShortRmrk().contains("CLEAR")){
							String sqlTmp = String.format(
									"SELECT SUM(TRAN_AMT) AS CLR_AMT,SUM(FEE_AMT) AS FEE_AMT FROM T_MLPP_POS_DTL"
											+ " WHERE POS_SEQ = '%s' AND CHK_DATE ='%s' AND BUSI_NO='%s' ",
									PosDtlDO.CLEAR_TYPE_NOT_CARD,chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
							String pubTabName = "T_TOT_TMP";
							ElemUtil.delete(pubTabName);
							DBUtil.executeSelect(sqlTmp, pubTabName);
							PubTotTmp totNotCard = new PubTotTmp(0);
							TrcLog.info(logFile, "获取清算金额" + totNotCard.getClrAmt());
							TrcLog.info(logFile, "获取手续费金额" + totNotCard.getFeeAmt());
							double totAmt = LppsUtils.add(totNotCard.getClrAmt(), totNotCard.getFeeAmt());
							chkTaskDo.setShortRmrk(new BigDecimal(totNotCard.getClrAmt()).setScale(2, BigDecimal.ROUND_HALF_UP).toString());
							chkTaskDo.setMidRmrk(new BigDecimal(totAmt).setScale(2, BigDecimal.ROUND_HALF_UP).toString());
							sqlTmp = String.format(
									"SELECT SUM(TRAN_AMT) AS CLR_AMT,SUM(FEE_AMT) AS FEE_AMT FROM T_MLPP_POS_DTL"
											+ " WHERE POS_SEQ = '%s' AND CHK_DATE ='%s' AND BUSI_NO='%s' ",
									PosDtlDO.CLEAR_TYPE_CARD,chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
							ElemUtil.delete(pubTabName);
							DBUtil.executeSelect(sqlTmp, pubTabName);
							PubTotTmp totCard = new PubTotTmp(0);
							chkTaskDo.setLongRmrk(new BigDecimal(totCard.getClrAmt()).setScale(2, BigDecimal.ROUND_HALF_UP).toString());
							chkTaskDo.setFileName(chkFileDO.getShortRmrk());
							chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
							chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
							chkTaskDo.setRetMsg("处理成功");
						}

					}
				} else {
					chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
					chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
					chkTaskDo.setRetMsg("处理成功");
				}
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc().replace("'", ""));
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}

			} finally {
				if (lockStat) {
					// 释放锁定状态。
					chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
					chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
					chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
					ChkTaskDO whereChkTaskDO = new ChkTaskDO();
					whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
					whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
					whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
					whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());

					instance.updateChkTask(chkTaskDo, whereChkTaskDO);
					DBUtil.commit();
				}

				if (fileFlg) {
					chkFileDO.setLockStat(ChkFileDO.LOCK_NO);
					chkFileDao.updateChkFile(chkFileDO, chkFileDO);
					DBUtil.commit();
				}
			}
		}
	}

	/**
	 * 下载收单对账文件
	 *
	 * @param chkTaskDo
	 */
	private void downPosChkFile(ChkTaskDO chkTaskDo) {
		String logFile = PubUtil.getLogFile();

		try {
			// remoteFilePath = "/data/057/" + chkDate
			String remoteFilePath = ResPool.configMap.get("POS_FILE_PATH") + File.separator + chkTaskDo.getChkDate()
					+ File.separator;
			TrcLog.info(logFile, "收单对账文件路径：" + remoteFilePath);
			remoteFilePath = remoteFilePath.replace("//", "/");
			List<String> files = LppsUtils.ftpBankListFile(remoteFilePath, "*");
			TrcLog.info(logFile, "收单对账文件路径下文件列表：" + files.toString() + "对账日期" + chkTaskDo.getChkDate());
			String remoteFileName = "";
			String chkFile = "SD_PAYPLAT_" + chkTaskDo.getChkDate() + "_01.OK";
			for (String file : files) {
				if (file.equals(chkFile)) {
					remoteFileName = file.replace("OK", "txt");
				}
			}
			TrcLog.info(logFile, "准备下载收单对账文件：" + remoteFileName);
			if (StringTool.isNullOrEmpty(remoteFileName)) {
				TrcLog.info(logFile, "收单对账文件还未生成。。。");
				chkTaskDo.setRetMsg("收单对账文件尚未生成");
				return;
			}
			String localPath = LppsUtils.getPosLocalFilePath(chkTaskDo.getChkDate());
			// 由于收单是一个文件 为防止后续多业务同时处理出现问题 需要为各业务创建单独的目录
			localPath = localPath + File.separator + chkTaskDo.getBusiNo();
			LppsUtils.creatFilePath(localPath);
			String fullRemoteFilePath = remoteFilePath + remoteFileName;
			LppsUtils.ftpBankdownloadFile(localPath, fullRemoteFilePath, "UTF8");
			String localFile = localPath + File.separator + remoteFileName;
			TrcLog.info(logFile, "收单对账文件下载到本地文件：" + remoteFileName);
			localFile = localFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
					.replace("..", "");
			File file = new File(localFile);
			if (!file.exists()) {
				throw PubUtil.getBaseException("20000012");
			}
			String posFileName = localFile;
			TrcLog.info(logFile, "pos本地文件：" + posFileName);

			TrcLog.info(logFile, "开始读取pos对账文件");

			// 分隔符
			String SPLIT_MARK = "\\|\\+\\|";
			String fileEncoding = "UTF-8";
			int count = 0;
			BufferedReader br = null;
			FileInputStream fin = null;

			try {
				fin = new FileInputStream(posFileName);
				br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
				if (null == br) {
					throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + localFile + "异常");

				}
				String line = null;
				PosDtlDao instance = PosDtlDao.getInstance();
				// 先清理一下批次，防止上次有脏数据。
				instance.deletePosDtlDO(chkTaskDo.getChkDate());
				double totAmt = 0.00;
				double totAmt1 = 0.00;
				int totNum = 0;
				while ((line = br.readLine()) != null) {
					if (line == null) {
						throw new BaseException(CommUtil.ERROR_CHECK, "文件读取异常");
					}
					if (line.trim().length() == 0) {
						continue;
					}
					String[] col = line.split(SPLIT_MARK, -1);
					String busiNo = col[7].trim();
					if (chkTaskDo.getBusiNo().equals(busiNo)) {
						totNum ++ ;
						totAmt1 = LppsUtils.add(totAmt1, Double.parseDouble(col[3]));
					}
					count++;

					PosDtlDO posDtlDO = new PosDtlDO();
					posDtlDO.setChkDate(chkTaskDo.getChkDate());
					posDtlDO.setChkStat(ChkConst.CHK_STAT_INIT);
					// 原交易日期|+|时间|+|收单流水号|+|交易金额|+|订单号|+|原收单流水号|+|原商户订单号|+|商户号|+|平台商户号|+|支付方式|+|手续费|+|缴费号|+|缴费账单编号信息1|+|缴费账单编号信息2
					posDtlDO.setTranDate(col[0]);
					posDtlDO.setTime(col[1]);
					posDtlDO.setPosSeq(col[2]);
					posDtlDO.setTranAmt(Double.parseDouble(col[3]));
					posDtlDO.setMerOrdNo(col[4]);
					posDtlDO.setOrigPosSeq(col[5]);
					posDtlDO.setOrigMerOrdNo(col[6]);
					posDtlDO.setMertNo(col[7]);
					posDtlDO.setBusiNo(col[7]);
					// 支付方式
					posDtlDO.setPayPosts(col[8]);
					posDtlDO.setFeeAmt(Double.parseDouble(col[9]));
					posDtlDO.setPayNo(col[10]);
					// 缴费账单编号
					posDtlDO.setPayBillNo(col[11]);
					// 缴费账单序号
					posDtlDO.setPayBillSer(col[12]);
					instance.insertPosDtl(posDtlDO);
					totAmt = LppsUtils.add(Double.parseDouble(col[3]), totAmt);
					// 分批提交
					if (count % 500 == 0) {
						DBUtil.commit();
					}
				}
				chkTaskDo.setFileName(remoteFileName);
				TrcLog.info(logFile, "收单对账文件共插入%d条，总金额[%f]", count, totAmt);
				chkTaskDo.setTotNum(totNum);
				chkTaskDo.setTotAmt(totAmt1);
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc());
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
				throw new BaseException(CommUtil.ERROR_FILE_READ, e);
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
				// 释放锁定状态。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
				chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
				chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

			}
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * 下载收单清算文件
	 *
	 * @param chkTaskDo
	 */
	private void downPosClrFile(ChkTaskDO chkTaskDo) {
		String logFile = PubUtil.getLogFile();

		try {
			// remoteFilePath = "/data/057/" + chkDate
			String remoteFilePath = ResPool.configMap.get("POS_FILE_PATH") + File.separator + chkTaskDo.getChkDate()
					+ File.separator;
			remoteFilePath = remoteFilePath.replace("//", "/");
			List<String> files = LppsUtils.ftpBankListFile(remoteFilePath, "*");
			TrcLog.info(logFile, "收单清算文件路径下文件列表：" + files.toString());
			String remoteFileName = "";
			String clrFile = "SD_PAYPLAT_" + chkTaskDo.getChkDate() + "_CLEAR.OK";
			for (String file : files) {
				if (file.equals(clrFile)) {
					remoteFileName = file.replace("OK", "txt");
				}
			}

			TrcLog.info(logFile, "准备下载收单清算文件：" + remoteFileName);
			if (StringTool.isNullOrEmpty(remoteFileName)) {
				TrcLog.info(logFile, "收单清算文件还未生成。。。");
				chkTaskDo.setRetMsg("收单清算文件尚未生成");
				return;
			}
			String localPath = LppsUtils.getPosLocalFilePath(chkTaskDo.getChkDate());
			// 由于收单清算是一个文件 为防止后续多业务同时处理出现问题 需要为各业务创建单独的目录
			localPath = localPath + File.separator + chkTaskDo.getBusiNo();
			LppsUtils.creatFilePath(localPath);
			String fullRemoteFilePath = remoteFilePath + remoteFileName;
			LppsUtils.ftpBankdownloadFile(localPath, fullRemoteFilePath, "UTF8");
			String localFile = localPath + File.separator + remoteFileName;
			TrcLog.info(logFile, "收单清算文件下载到本地文件：" + remoteFileName);
			localFile = localFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
					.replace("..", "");
			File file = new File(localFile);
			if (!file.exists()) {
				throw PubUtil.getBaseException("20000012");
			}
			String posFileName = localFile;
			TrcLog.info(logFile, "pos清算本地文件：" + posFileName);

			TrcLog.info(logFile, "开始读取pos清算文件");

			// 分隔符
			String SPLIT_MARK = "\\|\\+\\|";
			String fileEncoding = "UTF-8";
			int count = 0;
			BufferedReader br = null;
			FileInputStream fin = null;

			try {
				fin = new FileInputStream(posFileName);
				br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
				if (null == br) {
					throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + localFile + "异常");
				}
				String line = null;

//				double clrAmt = 0.00;
//				double cardClrAmt = 0.00;
//				double feeAmt = 0.00;
				PosDtlDao instance = PosDtlDao.getInstance();
				while ((line = br.readLine()) != null) {
					if (line.trim().length() == 0) {
						continue;
					}
					count++;
//					TrcLog.info(logFile, "开始处理收单清算文件：" + line);
					PosDtlDO posDtlDO = new PosDtlDO();
					posDtlDO.setChkDate(chkTaskDo.getChkDate());
					posDtlDO.setChkStat(ChkConst.CHK_STAT_EQUAL);
					// 日期|+|商户号|+|清算金额|+|手续费|+|是否服务商交易
					// 示例
					// 20240605|+|202405000000003|+|2103.85|+|20.36|+|N
					// Y经过，N不经过 N是码牌汇总
					String[] col = line.split(SPLIT_MARK, -1);
					posDtlDO.setTranDate(col[0]);
					posDtlDO.setMertNo(col[1].trim());
					posDtlDO.setBusiNo(col[1].trim());
//					String busiNo = col[1].trim();
//					if (!chkTaskDo.getBusiNo().equals(busiNo)) {
//						TrcLog.info(logFile, "不处理.文件业务编号" + busiNo + "不是需要的对账业务编号：" + chkTaskDo.getBusiNo());
//						continue;
//					}
					// 是否属于码牌汇总
					String isPosCount = col[4].trim();
					// 非码牌汇总的不进行处理
					if (IS_POS_COUNT.equals(isPosCount)) {

//						clrAmt = LppsUtils.add(clrAmt, Double.parseDouble(col[2]));
//
//						feeAmt = LppsUtils.add(feeAmt, Double.parseDouble(col[3]));
						// 收单清算文件 CLEAR_Y  tranAmt存放清算金额  feeAmt存放手续费
						posDtlDO.setTranAmt(Double.parseDouble(col[2]));
						posDtlDO.setFeeAmt(Double.parseDouble(col[3]));
						posDtlDO.setPosSeq(PosDtlDO.CLEAR_TYPE_NOT_CARD);
					} else {
						// 码牌汇总清算金额
//						cardClrAmt = LppsUtils.add(cardClrAmt, Double.parseDouble(col[2]));
						posDtlDO.setTranAmt(Double.parseDouble(col[2]));
						posDtlDO.setPosSeq(PosDtlDO.CLEAR_TYPE_CARD);
					}
					instance.insertPosDtl(posDtlDO);
//					totAmt = LppsUtils.add(Double.parseDouble(col[3]), totAmt);
					// 分批提交
					if (count % 500 == 0) {
						DBUtil.commit();
					}

				}
				// 收单清算文件 收单明细清算金额
//				chkTaskDo.setShortRmrk(String.valueOf(clrAmt));
//
//				chkTaskDo.setMidRmrk(String.valueOf(totAmt));
//				chkTaskDo.setLongRmrk(String.valueOf(cardClrAmt));
//				TrcLog.info(logFile, "收单清算文件 收单明细交易金额为[%f],手续费为[%f]", clrAmt, feeAmt);
//				TrcLog.info(logFile, "收单清算文件码牌汇总清算金额为[%f]", cardClrAmt);
				// 存放收单清算文件名称
				chkTaskDo.setFileName(remoteFileName);
//				chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
//				chkTaskDo.setRetCode(CommUtil.SUCCESS_CODE);
//				chkTaskDo.setRetMsg("处理成功");
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc());
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
				throw new BaseException(CommUtil.ERROR_FILE_READ, e);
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
				// 释放锁定状态。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
				chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
				chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

			}
		} catch (Exception e) {
			throw e;
		}

	}

	/**
	 * 发送核心申请对账文件请求
	 *
	 * @param chkTaskDo
	 * @return
	 */
	private String sendFileQryRequest(ChkTaskDO chkTaskDo) {
		String hostSeq = "";
		String logFile = PubUtil.getLogFile();
		try {
			FActApplyChkFileReqDTO reqDTO = new FActApplyChkFileReqDTO();
			reqDTO.setOptTp("0");// 0--申请,3--查询
			// 2023-10-11修改，不能根据渠道号去申请对账文件了，得根据业务种类编号去申请，因为联机交易1650使用的渠道号是透传发起渠道的值。
//			reqDTO.setChnlNo(LppsUtils.LPPS_CHNL);
//			String busiKdNo = ResPool.configMap.get("BusiKdNo");
			Map<String, Object> busiPara = PubUtil.getBusiPara(chkTaskDo.getBusiNo());
			TrcLog.info(logFile, "业务参数信息:" + busiPara.toString());
			TrcLog.info(logFile, "业务编号：" + chkTaskDo.getBusiNo() + ",业务种类编号:" + (String) busiPara.get("BusiKdNo"));
			String busiKdNo = (String) busiPara.get("BusiKdNo");
			reqDTO.setBusiKdNo(busiKdNo);
			reqDTO.setCashRemFlg("0");
			// 对账类型 1--根据前台日期计算2--根据后台日期计算 3--根据对账批号对账
			reqDTO.setChkTp("1");
			reqDTO.setStrDate(chkTaskDo.getChkDate());
			reqDTO.setEndDate(chkTaskDo.getChkDate());
			// 联机批量标志 0--联机 1--批量. 联机实时返回结果。批量方式需要再次查询。
			reqDTO.setTranTp("1");
			FActApplyChkFileResDTO resDTO = HostService.getInstance().callFActApplyChkFile(reqDTO);
			// 核心的日期
			chkTaskDo.setMidRmrk(resDTO.getHostDate());
			hostSeq = resDTO.getHostSeq();
		} catch (Exception e) {
			throw new BaseException("80001073", e.getMessage());
		}
		return hostSeq;
	}

	/**
	 * 查询核心对账结果状态
	 *
	 * @param hostSeq 对账委托号
	 * @return
	 */
	private String qryFileStatusResult(String hostSeq) {
		try {
			FActApplyChkFileReqDTO reqDTO = new FActApplyChkFileReqDTO();
			reqDTO.setOptTp("3");// 0--申请,3--查询
			reqDTO.setHostSeq(hostSeq);
			FActApplyChkFileResDTO resDTO = HostService.getInstance().callFActApplyChkFile(reqDTO);
//			if("07".equals(resDTO.getStat()) || "02".equals(resDTO.getStat())|| "05".equals(resDTO.getStat())) {
			if ("07".equals(resDTO.getStat())) {
				return resDTO.getFileName();
			} else {
				return null;
			}
		} catch (Exception e) {
			throw new BaseException("80001073", e.getMessage());
		}
	}

	/**
	 * 下载核心对账文件
	 *
	 * @param chkTaskDo
	 */
	@SuppressWarnings("unused")
	private void downHostChkFile(ChkTaskDO chkTaskDo) {
		String logFile = PubUtil.getLogFile();
		// 去核心查询文件是否已经准备就绪，就绪下载文件
		try {
			String fileName = chkTaskDo.getFileName();
			// remoteFileName:800_20371021100739540.txt
//			String date = fileName.split("_")[1].substring(0, 8);
//			String date = fileName.split("_")[1].substring(4, 12);

			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String outElemName = svcLogic.getOutElemName();
			// 日期要使用1694对账申请的核心日期,已经保存在midrmrk字段中 。取查询日期的话有可能会错误。
//			String hostDate = ElemUtil.getString(outElemName + "[0].HOST_1694_PUB_RES[0].comm_res[0].jiaoyirq");
			String hostDate = chkTaskDo.getMidRmrk();
			// 日期取核心1904返回的报文头comm_res中的交易日期。（测试环境核心的日期和自然日不一致）
			String remoteFilePath = ResPool.configMap.get("HOST_FILE_PATH") + "/" + hostDate + "/" + fileName;
			// 因为使用的是同一个文件，为了防止正在使用过程中被覆盖，参数加了一个业务编号
			String localPath = LppsUtils
					.getHostLocalFilePath(chkTaskDo.getChkDate() + File.separator + chkTaskDo.getBusiNo());
			LppsUtils.ftpBankdownloadFile(localPath, remoteFilePath, "UTF8");
			String localFile = localPath + "/" + fileName;
			TrcLog.info(logFile, "下载到本地文件：" + localFile);
			localFile = localFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
					.replace("..", "");
			File file = new File(localFile);
			if (!file.exists()) {
				throw PubUtil.getBaseException("20000012");
			}
			String fileEncoding = "UTF8";
			String SPLIT_MARK = "~\\|~";
			int count = 0;
			BufferedReader br = null;
			FileInputStream fin = null;
			try {
				fin = new FileInputStream(file);
				br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
				if (br == null) {
					throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + localFile + "异常");
				}
				String line = null;

				HostDtlDao instance = HostDtlDao.getInstance();
				// 先清理一下批次，防止上次有脏数据。
//				instance.deleteHostDtlDO(chkTaskDo.getChkDate(), chkTaskDo.getBusiNo());
				//业务种类编号
				instance.deleteHostDtlDO(chkTaskDo.getChkDate(), "", chkTaskDo.getDac());

				double totAmt = 0.00;
				// 对账批号~|~交易码~|~代理业务号~|~业务种类编号~|~单位编号~|~单位名称~|~货币代号~|~钞汇标志~|~渠道号~|~后台日期~|~后台流水号~|~前台日期~|~前台流水号~|~营业机构号~|~开户机构~|~收付标志~|~转出账号~|~转入账号~|~交易金额~|~手续费金额~|~冻结编号~|~摘要代码~|~对账数据区~|~系统标识号~|~
				while ((line = br.readLine()) != null) {
					if (line.trim().length() == 0) {
						continue;
					}
					TrcLog.info(logFile, line);
					String[] colArray = line.split(SPLIT_MARK, -1);
					HostDtlDO hostDtlDO = new HostDtlDO();
					hostDtlDO.setChkDate(chkTaskDo.getChkDate());
					hostDtlDO.setBatNo(colArray[0]);
					hostDtlDO.setTranCode(colArray[1]);
					hostDtlDO.setAgtBusiNo(colArray[2]);
					hostDtlDO.setBusiNo(colArray[3]);
					hostDtlDO.setEntrNo(colArray[4]);
					hostDtlDO.setEntrName(colArray[5]);
					hostDtlDO.setCurr(colArray[6]);
					hostDtlDO.setCashRemFlg(colArray[7]);
					hostDtlDO.setChnlNo(colArray[8]);
					hostDtlDO.setHostDate(colArray[9]);
					hostDtlDO.setHostSeq(colArray[10]);
					hostDtlDO.setReqDate(colArray[11]);
					hostDtlDO.setReqSeq(colArray[12]);
					hostDtlDO.setBrch(colArray[13]);
					hostDtlDO.setOpenCustBrch(colArray[14]);
					hostDtlDO.setRecvPayFlg(colArray[15]);
					hostDtlDO.setPayAcct(colArray[16]);
					hostDtlDO.setPayeeAcct(colArray[17]);

					hostDtlDO.setTranAmt(Double.parseDouble(colArray[18]));
					hostDtlDO.setFeeAmt(Double.parseDouble(colArray[19]));
					hostDtlDO.setFrzNo(colArray[20]);
					hostDtlDO.setSumCode(colArray[21]);
					hostDtlDO.setData(colArray[22]);
					hostDtlDO.setSys(colArray[23]);
					hostDtlDO.setChkStat(HostDtlDO.CHK_STAT_INIT);

					// lpps开头的对账数据区是差错或者清算的交易。
					if (hostDtlDO.getData().startsWith("LPPS")) {
						hostDtlDO.setChkStat(HostDtlDO.CHK_STAT_EQUAL);
					} else {
						// 只统计缴费交易的笔数和金额

						// 2023-10-21
						// 对账又分开了,按照业务进行分开对账。因此下载对账时候根据1650记账的业务种类编码来下载。如果后续再来一个缴费也是使用同一个业务分类编号的话，两个对账任务都去下载对账流水，插入数据库就会重复。
						// 因此此时只插入对账数据区的数据是对应业务编号的数据（*******1650记账的对账数据区一定要上送业务编号*****************）
						if (hostDtlDO.getData().trim().equals(chkTaskDo.getBusiNo())) {
							count++;
							totAmt = CommUtil.add(totAmt, hostDtlDO.getTranAmt());
						}
						instance.insertHostDtl(hostDtlDO);
					}

					// 分批提交
					if (count % 1000 == 0) {
						DBUtil.commit();
					}
				}
				chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
				chkTaskDo.setTotNum(count);
				chkTaskDo.setTotAmt(totAmt);

			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc());
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
				throw new BaseException(CommUtil.ERROR_FILE_READ, e);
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
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * 下载营销平台对账文件
	 *
	 * @param chkTaskDo
	 * @throws Exception
	 */
	@SuppressWarnings("unused")
	private void downDctChkFile(ChkTaskDO chkTaskDo) throws Exception {
		String logFile = PubUtil.getLogFile();
		try {
			// String remoteFilePath = "/data/125/rights/" + chkDate +"/160" + "/";
			String remoteFilePath = ResPool.configMap.get("DCT_FILE_PATH") + File.separator + chkTaskDo.getChkDate()
					+ File.separator + LppsUtils.LPPS_CHNL + File.separator;
			remoteFilePath = remoteFilePath.replace("//", "/");
			List<String> files = LppsUtils.ftpBankListFile(remoteFilePath, "*");
			TrcLog.info(logFile, "营销平台目录下文件列表：" + files.toString());
			String remoteFileName = "";
			for (String string : files) {
				if (string.endsWith(".ok")) {
					remoteFileName = string.replace("ok", "csv");
				}
			}
			TrcLog.info(logFile, "准备下载营销平台对账文件：" + remoteFileName);
			if (StringTool.isNullOrEmpty(remoteFileName)) {
				TrcLog.info(logFile, "营销平台对账文件还未生成。。。");
				chkTaskDo.setRetMsg("营销平台对账文件尚未生成");
				return;
			}

			String localPath = LppsUtils.getDctLocalFilePath(chkTaskDo.getChkDate());
			// 由于营销平台是一个文件，为防止后续多业务同时处理出现问题，则需要为各业务创建单独的目录
			localPath = localPath + File.separator + chkTaskDo.getBusiNo();
			LppsUtils.creatFilePath(localPath);

			String fullFilePath = remoteFilePath + remoteFileName;
			LppsUtils.ftpBankdownloadFile(localPath, fullFilePath, "UTF8");
			String localFile = localPath + File.separator + remoteFileName;
			TrcLog.info(logFile, "下载到本地文件：" + remoteFileName);
			localFile = localFile.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
					.replace("..", "");
			File file = new File(localFile);
			if (!file.exists()) {
				throw PubUtil.getBaseException("20000012");
			}
			String dstFieName = localFile;
//			String dstFieName = localFile.replace(".csv", ".txt");
			TrcLog.info(logFile, "本地文件：" + dstFieName);

//			fileFromCsvToTxt(localFile, dstFieName);
			// 营销平台csv文件编码个格式是gbk
			String fileEncoding = "GB18030";
			TrcLog.info(logFile, "转换完成 ,开始读文件");

			// 转换后的分隔符
			String SPLIT_MARK = ",";
			int count = 0;
			BufferedReader br = null;
			FileInputStream fin = null;
			try {
				dstFieName = dstFieName.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
						.replace("..", "");
				fin = new FileInputStream(dstFieName);
				br = new BufferedReader(new InputStreamReader(fin, fileEncoding));
				if (br == null) {
					throw new BaseException(CommUtil.ERROR_FILE_READ, "读取文件" + localFile + "异常");
				}
				String line = null;

				DctChkDtlDao instance = DctChkDtlDao.getInstance();
				// 先清理一下批次，防止上次有脏数据。 全部清理
				instance.deleteDctChkDtlDO(chkTaskDo.getChkDate(), "");
				double totAmt = 0.00;
				while ((line = br.readLine()) != null) {
					if (line.trim().length() == 0) {
						continue;
					}
					// 跳过表头
					if (line.startsWith("CHANNEL_NO")) {
						continue;
					}
					TrcLog.info(logFile, "开始处理：" + line);
					String[] colArray = line.split(SPLIT_MARK, -1);
					String busiNo = colArray[23].replace("\"", "").trim();
					count++;

					DctChkDtlDO dctChkDtlDO = new DctChkDtlDO();
					dctChkDtlDO.setChkDate(chkTaskDo.getChkDate());
					dctChkDtlDO.setChnlNo(colArray[0].replace("\"", "").trim());
					dctChkDtlDO.setUserNo(colArray[1].replace("\"", "").trim());
					dctChkDtlDO.setOrdNo(colArray[2].replace("\"", "").trim());
					dctChkDtlDO.setTranAmt(Double.parseDouble(colArray[3].replace("\"", "").trim()));
					dctChkDtlDO.setTranTp(colArray[4].replace("\"", "").trim());
					dctChkDtlDO.setStat(colArray[5].replace("\"", "").trim());
					dctChkDtlDO.setUserName(colArray[6].replace("\"", "").trim());
					dctChkDtlDO.setTranDate(colArray[7].replace("\"", "").trim());
					dctChkDtlDO.setTranTime(colArray[8].replace("\"", "").trim());
					dctChkDtlDO.setDctId(colArray[9].replace("\"", "").trim());
					dctChkDtlDO.setDctRelId(colArray[10].replace("\"", "").trim());
					dctChkDtlDO.setDctName(colArray[11].replace("\"", "").trim().replace("\n", ""));
					dctChkDtlDO.setDctTp(colArray[12].replace("\"", "").trim());
					dctChkDtlDO.setDctSubTp(colArray[13].replace("\"", "").trim());
					dctChkDtlDO.setDctNum(Double.parseDouble(colArray[14].replace("\"", "").trim()));
					dctChkDtlDO.setDctAmt(Double.parseDouble(colArray[15].replace("\"", "").trim()));
					String dctQta = colArray[16].replace("\"", "").trim();
					if (StringTool.isNullOrEmpty(dctQta)) {
						dctChkDtlDO.setDctQta(0.00);
					} else {
						dctChkDtlDO.setDctQta(Double.parseDouble(dctQta));
					}
					dctChkDtlDO.setDctPrizId(colArray[17].replace("\"", "").trim());
					dctChkDtlDO.setDctShareTp(colArray[18].replace("\"", "").trim());
					dctChkDtlDO.setDctBankPart(colArray[19].replace("\"", "").trim());
					dctChkDtlDO.setDctMertPart(colArray[20].replace("\"", "").trim());

					String bankAmt = colArray[21].replace("\"", "").trim();
					if (StringTool.isNullOrEmpty(bankAmt)) {
						dctChkDtlDO.setDctQta(0.00);
					} else {
						dctChkDtlDO.setDctBankAmt(Double.parseDouble(bankAmt));
					}
					String mertAmt = colArray[22].replace("\"", "").trim();
					if (StringTool.isNullOrEmpty(mertAmt)) {
						dctChkDtlDO.setDctQta(0.00);
					} else {
						dctChkDtlDO.setDctMertAmt(Double.parseDouble(mertAmt));
					}

					dctChkDtlDO.setBusiNo(busiNo);
					dctChkDtlDO.setChkStat(ChkConst.CHK_STAT_INIT);

					instance.insertDctChkDtl(dctChkDtlDO);
					// 分批提交
					if (count % 500 == 0) {
						DBUtil.commit();
					}
//					totAmt = LppsUtils.add(totAmt, dctChkDtlDO.getDctAmt());
					// DctNum为真实的优惠金额。
//					totAmt = LppsUtils.add(totAmt, dctChkDtlDO.getDctNum());
				}
				TrcLog.info(logFile, "营销对账文件共插入%d条，总金额[%f]", count, totAmt);
				chkTaskDo.setFileName(remoteFileName);
				chkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
				chkTaskDo.setTotNum(count);
				chkTaskDo.setTotAmt(totAmt);
				chkTaskDo.setProcNum(0);
				// 统计优惠总金额，去除冲正部分的金额和笔数。

			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
				if (e instanceof BaseException) {
					BaseException bex = (BaseException) e;
					chkTaskDo.setRetCode(bex.getErrorCode());
					chkTaskDo.setRetMsg(bex.getErrorDesc());
				} else {
					chkTaskDo.setRetCode(CommUtil.ERROR_NORMAL);
					chkTaskDo.setRetMsg(e.getMessage());
				}
				throw new BaseException(CommUtil.ERROR_FILE_READ, e);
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
				// 释放锁定状态。
				chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
				chkTaskDo.setProcNum(chkTaskDo.getProcNum() + 1);
				chkTaskDo.setEndTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
				// 外层统一更新，此处不能更新了。否则有问题。
//				ChkTaskDO whereChkTaskDO = new ChkTaskDO();
//				whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
//				whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
//				whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
//				whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());
//
//				ChkTaskDao.getInstance().updateChkTask(chkTaskDo, whereChkTaskDO);
//				DBUtil.commit();
			}
		} catch (Exception e) {
			throw e;
		}
	}

	/**
	 * 生成对账文件，发送三方系统
	 */
	public void OcpSndChkfile() {
		String logFile = PubUtil.getLogFile();
		TrcLog.info(logFile, "开始准备生成对账文件");
		OthNoticeDO whereOthNoticeDO = new OthNoticeDO();
//		String nowDate = DateTool.getNowDate();
//		String chkDate = CommUtil.addDay(nowDate, -1);

		// 检查清算日期对账任务是否已经完成
		List<ChkTaskDO> lists = ChkTaskDao.getInstance().listSendFileTask(ChkTaskDO.CHK_ALL);
		if (lists == null || lists.size() == 0) {
			TrcLog.info(logFile, "没有待发送对账文件的任务");
			return;
		}
		TrcLog.info(logFile, "有生成对账文件");

		for (int i = 0; i < lists.size(); i++) {
			//获取从任务表中获取清算日期
			String chkDate = lists.get(i).getChkDate();
			ChkTaskDO chkTaskDO = lists.get(i);
			whereOthNoticeDO.setChkDate(chkDate);
			whereOthNoticeDO.setStat(OthNoticeDO.STAT_WAIT_NOTICE);
			whereOthNoticeDO.setTaskTp(OthNoticeDO.TASK_TP_CHK_NOTICE);
			whereOthNoticeDO.setLockStat(OthNoticeDO.LOCK_STAT_NO);
			whereOthNoticeDO.setBusiNo(chkTaskDO.getBusiNo());
			OthNoticeDao instance = OthNoticeDao.getInstance();
			List<OthNoticeDO> listothNoticeDO = instance.listOthNoticeDO(whereOthNoticeDO);
			if (listothNoticeDO.size() == 0) {
				TrcLog.info(logFile, "不准备发送对账");
				continue;
			}

			TrcLog.info(logFile, "准备发送对账");
			for (OthNoticeDO othNoticeDO : listothNoticeDO) {
				// 锁定任务
				int rec = instance.updateNoticeForLockStat(othNoticeDO, OthNoticeDO.LOCK_STAT_NO,
						OthNoticeDO.LOCK_STAT_YES);
				if (rec == 0) {
					TrcLog.info(logFile, "占用记录锁失败");
					continue;
				}
				othNoticeDO.setLockStat(OthNoticeDO.LOCK_STAT_YES);

				try {
					String othSysID = PubUtil.getOthSysID(othNoticeDO.getBusiNo());
					othNoticeDO.setSys(othSysID);
					if ("QQWT".equals(othSysID)) {
						// 清泉自来水
						dealQqwtChkFile(othNoticeDO);
					} else if ("LFGJ".equals(othSysID)) {
						// 廊坊公交业务对账处理
						dealLfgjChkFile(othNoticeDO);
					} else if(BookDOConst.BUSI_YKT.equals(othSysID)){
						// 一卡通
						TrcLog.info(logFile, "准备生成一卡通文件");
						dealYKTChkFile(othNoticeDO);
					} else {
						// 新增系统自行扩展!!!!!!
					}

				} catch (Exception e) {
					e.printStackTrace(BaseLog.getExpOut());
					if (e instanceof BaseException) {
						BaseException bex = (BaseException) e;
						othNoticeDO.setRetCode(bex.getErrorCode());
						othNoticeDO.setRetMsg(bex.getErrorDesc());
					} else {
						othNoticeDO.setRetCode(CommUtil.ERROR_NORMAL);
						othNoticeDO.setRetMsg(e.getMessage());
					}
					// 不能抛异常，如果抛了后续其他的业务就没法进行了。
//					throw new BaseException(CommUtil.ERROR_FILE_READ, e);
				} finally {
					othNoticeDO.setProcNum(othNoticeDO.getProcNum() + 1);
					othNoticeDO.setLockStat(OthNoticeDO.LOCK_STAT_NO);
					othNoticeDO.setLastUptTime(DateTool.getCurDateTimeNoSeparator());
					whereOthNoticeDO.setBusiNo(othNoticeDO.getBusiNo());
					instance.updateOthNotice(othNoticeDO, whereOthNoticeDO);
				}

			}
		}
	}

	/**
	 * 生成一卡通对账文件
	 *
	 * @param othNoticeDO
	 */
	private void dealYKTChkFile(OthNoticeDO othNoticeDO) {
//		//获取交易日期
//		String nowDate = CommUtil.addDay(othNoticeDO.getChkDate(), 1);
//		//一卡通T+1上传一卡通对账文件
//		if(!HolidaysDao.getInstance().chkIsWorkDay(nowDate)){
//			othNoticeDO.setStat(OthNoticeDO.STAT_NOTICE_SUCC);
//			othNoticeDO.setRetCode(CommUtil.SUCCESS_CODE);
//			othNoticeDO.setRetMsg("交易成功");
//			return;
//		}
//		//获取上一个工作日
//		HolidaysDO strClrHolidays = HolidaysDao.getInstance().getStrClrHolidays(nowDate);
		String strDate = othNoticeDO.getChkDate();
		String endDate = othNoticeDO.getChkDate();
		String busiNo = othNoticeDO.getBusiNo();

		String logFile = PubUtil.getLogFile();
		String pubTabName = "T_TOT_TMP";
		String sqlTmp = "";
		//获取充值交易总笔数、总金额
		sqlTmp = String.format(
				"SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT FROM T_MLPP_BOOK WHERE CLR_DATE>='%s' AND CLR_DATE<='%s' AND BUSI_NO='%s' AND TRAN_STAT='%s' AND TRAN_TP!='%s'",
				strDate, endDate, busiNo, BookDOConst.TRAN_STAT_SUCC, BookDOConst.TRAN_TP_RTN_PAY);
		TrcLog.info(logFile, "统计一卡通充值交易的sql:%s", sqlTmp);
		ElemUtil.delete(pubTabName);
		DBUtil.executeSelect(sqlTmp, pubTabName);
		PubTotTmp totBookTmp = new PubTotTmp(0);
		long totPayNum = totBookTmp.getTotNum();
		double totPayAmt = totBookTmp.getTotAmt();
		//获取退款交易总笔数、总金额
		sqlTmp = String.format(
				"SELECT COUNT(*) AS TOT_NUM, SUM(TOT_AMT) AS TOT_AMT FROM T_MLPP_BOOK WHERE CLR_DATE>='%s' AND CLR_DATE<='%s' AND BUSI_NO='%s' AND TRAN_STAT='%s' AND TRAN_TP='%s'",
				strDate, endDate, busiNo, BookDOConst.TRAN_STAT_SUCC, BookDOConst.TRAN_TP_RTN_PAY);
		TrcLog.info(logFile, "统计一卡通退款交易的sql:%s", sqlTmp);
		ElemUtil.delete(pubTabName);
		DBUtil.executeSelect(sqlTmp, pubTabName);
		PubTotTmp totRtnTmp = new PubTotTmp(0);
		long totRfndNum = totRtnTmp.getTotNum();
		double totRfndAmt = totRtnTmp.getTotAmt();

		// 1、游标方式获取对应业务的交易数据。交易成功的
		StringBuilder sb = new StringBuilder();
		// 不能用PLAT_DATE日期了，因为有收单交易，23点-24点交易收单算下一日交易了。
		sb.append("SELECT * FROM T_MLPP_BOOK WHERE CLR_DATE BETWEEN'").append(strDate)
				.append("' AND '")
				.append(endDate)
				.append("' AND BUSI_NO = '").append(othNoticeDO.getBusiNo()).append("' ")
				.append(" AND TRAN_STAT='01' AND RFND_STAT='00'");

		// 执行sql
		String sql = sb.toString();
		String cursorName = DBUtil.executeSelectCursor(sql, BookDO.TABLE_NAME, BookDO.TABLE_NAME);
		OutputStreamWriter bw = null;
		FileOutputStream fos = null;
		String chkDate = othNoticeDO.getChkDate();
		//LF_学校编号_交易日期.txt
		String dstfileName = "LF_" + busiNo + "_" + chkDate + ".txt";
		othNoticeDO.setFileName(dstfileName);
		String encoding = "GBK";
		String path = LppsUtils.getOthLocalFilePath(othNoticeDO.getChkDate(), othNoticeDO.getSys());
		String fileName = path + dstfileName;
		TrcLog.info(logFile, "本地文件：" + fileName);
		fileName = fileName.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..",
				"");
		File file = new File(fileName);
		try {
			// 1、写文件
			fos = new FileOutputStream(file);
			bw = new OutputStreamWriter(fos, encoding);
			String tranDate = othNoticeDO.getChkDate();

			int cursor = 0;
			long totNum = 0;
			double totAmt = 0.00;

			// 第一行为汇总内容：充值交易总笔数、充值交易总金额、退款交易总笔数、退款交易总金额
			bw.write(String.valueOf(totPayNum));
			bw.write("|");
			bw.write(String.valueOf(totPayAmt));
			bw.write("|");
			bw.write(String.valueOf(totRfndNum));
			bw.write("|");
			bw.write(String.valueOf(totRfndAmt));
			bw.write("|");
			bw.write("\n");
			totNum++;
			//如果没有交易只有一行内容    充值交易总笔数|充值交易总金额|退款交易总笔数|退款交易总金额
			if (totPayNum > 0 || totRfndNum > 0) {
				//第二行到第n行为明细内容：“学校编号、订单编号、人员编号、交易金额、结算状态、交易日期、交易时间、交易类型”。
				while (JDBCTool.next(cursorName)) {
					BookDO bookDO = new BookDO(cursor);
					bw.write(bookDO.getBusiNo());
					bw.write("|");
					bw.write(bookDO.getBillNo());
					bw.write("|");
					bw.write(bookDO.getPayNo());
					bw.write("|");
					bw.write(String.valueOf(bookDO.getTotAmt()));
					bw.write("|");
					//清算状态：01=成功，00=失败
					bw.write("01");
					bw.write("|");
					bw.write(bookDO.getClrDate());
					bw.write("|");
					bw.write(bookDO.getReqTime().substring(8));
					bw.write("|");
					//交易类型：01=充值，02=退款
					bw.write(bookDO.getTranTp().equals(BookDOConst.TRAN_TP_PAY) ? "01" : "02");
					bw.write("\n");
					cursor++;
					//如果已经连续处理了20条数据 释放当批次数据占用的内存
					if (cursor == 20) {
						ElemUtil.delete(BookDO.TABLE_NAME);
						cursor = 0;
						CommUtil.printExpr("");
					}
				}
			}


			bw.close();
			bw = null;


			// 2、上传文件到行内ftp
			String remotPath = tranDate + "/" + othNoticeDO.getSys() + "/";
			TrcLog.info(logFile, "准备上传文件服务器路径:" + remotPath);
			LppsUtils.ftpBankUploadFileNew(fileName, remotPath, encoding);

			// 3、 发送外联交易。
			YKTOcpCltReqDTO reqDTO = new YKTOcpCltReqDTO();
			JSONObject req = new JSONObject();
			AppHeadUtil.setSceneNo("checkaccountinform");
			AppHeadUtil.setPinNodeNo(dstfileName);
			AppHeadUtil.setPinNodeNo(chkDate+ ";" + dstfileName);
			req.put("schoolNo", busiNo);
			req.put("checkDate", chkDate);
			TrcLog.info(logFile,"打印请求第三方通知：[%s]",req);
			YKTOcpService.getInstance().callOcpSndChkFile(req);
			othNoticeDO.setStat(OthNoticeDO.STAT_NOTICE_SUCC);
			othNoticeDO.setRetCode(CommUtil.SUCCESS_CODE);
			othNoticeDO.setRetMsg("交易成功");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (IOException e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
			try {
				if (fos != null) {
					fos.close();
				}
			} catch (Exception e2) {
				TrcLog.error(logFile, "关闭文件流异常");
			}

			try {
				JDBCExecuter.getInstance().close(cursorName);
			} catch (Exception e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
		}

	}

	// 生成清泉自来水对账文件.经与自来水公司沟通，对账文件只放联机交易的缴费流水。不放批量交易的明细。
	public void dealQqwtChkFile(OthNoticeDO othNoticeDO) {
		String logFile = PubUtil.getLogFile();

		// 1、游标方式获取对应业务的交易数据。交易成功的，未退费的记录
		StringBuilder sb = new StringBuilder();
//		sb.append("SELECT * FROM T_MLPP_BOOK WHERE PLAT_DATE='" + othNoticeDO.getChkDate() + "' AND BUSI_NO = '"
//				+ othNoticeDO.getBusiNo() + "' ").append(" AND TRAN_STAT='01' AND RFND_STAT='00'");
		// 不能用PLAT_DATE日期了，因为有收单交易，23点-24点交易收单算下一日交易了。
		sb.append("SELECT * FROM T_MLPP_BOOK WHERE CLR_DATE='" + othNoticeDO.getChkDate() + "' AND BUSI_NO = '"
				+ othNoticeDO.getBusiNo() + "' ").append(" AND TRAN_STAT='01' AND RFND_STAT='00'");

		// 执行sql
		String sql = sb.toString();
		String cursorName = DBUtil.executeSelectCursor(sql, BookDO.TABLE_NAME, BookDO.TABLE_NAME);
		OutputStreamWriter bw = null;
		FileOutputStream fos = null;
		String chkDate = othNoticeDO.getChkDate();
		if (chkDate == null) {
			chkDate = PubUtil.getPlatDate();
		}
		String dstfileName = "dz0010_" + chkDate + ".txt";
		othNoticeDO.setFileName(dstfileName);
		String encoding = "GB18030";
		String path = LppsUtils.getOthLocalFilePath(othNoticeDO.getChkDate(), othNoticeDO.getSys());
		String fileName = path + dstfileName;
		TrcLog.info(logFile, "本地文件：" + fileName);
		fileName = fileName.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..",
				"");
		File file = new File(fileName);
		try {
			// 1、写文件
			fos = new FileOutputStream(file);
			bw = new OutputStreamWriter(fos, encoding);
			String tranDate = othNoticeDO.getChkDate();

			int cursor = 0;
			long totNum = 0;
			double totAmt = 0.00;
			// 20位客户代码 20位银行流水 8位缴费日期 10字节缴费金额
			while (JDBCTool.next(cursorName)) {
				BookDO bookDO = new BookDO(cursor);
				bw.write(String.format("%-20s", bookDO.getPayNo()));
				bw.write(String.format("%-20s", bookDO.getOthSeq()));
				bw.write(tranDate);
				// 金额单位为分。
				bw.write(String.format("%-10s", LppsUtils.YuanToFen(bookDO.getTotAmt())));
				bw.write("\n");

				cursor++;
				totNum++;
				totAmt = new BigDecimal(totAmt).add(new BigDecimal(bookDO.getTotAmt())).doubleValue();
				if (cursor == 20) {
					ElemUtil.delete(BookDO.TABLE_NAME);
					cursor = 0;
					CommUtil.printExpr("");
				}
			}

			bw.close();
			bw = null;
			othNoticeDO.setTotNum(totNum);
			othNoticeDO.setTotAmt(totAmt);

			// 2、上传文件到行内ftp
//			String remotPath = LppsUtils.getBankFtpMainPath() + "/" + tranDate + "/" + othNoticeDO.getSys() + "/";
			String remotPath = tranDate + "/" + othNoticeDO.getSys() + "/";
			TrcLog.info(logFile, "准备上传文件服务器路径:" + remotPath);
			LppsUtils.ftpBankUploadFileNew(fileName, remotPath, encoding);

			// 3、 发送外联交易。
			OcpSndChkFileReqDTO reqDTO = new OcpSndChkFileReqDTO();
			reqDTO.setChkDate(othNoticeDO.getChkDate());
			reqDTO.setFileName(remotPath + File.separator + dstfileName);
			reqDTO.setTotNum(totNum);
			reqDTO.setTotAmt(String.valueOf(totAmt));
			reqDTO.setOthDate(DateTool.getNowDate());
			reqDTO.setOthSeq(LppsUtils.getPlatSeq());
			othNoticeDO.setReqDate(reqDTO.getOthDate());
			othNoticeDO.setReqSeq(reqDTO.getOthSeq());
			LocalHeadUtil.setBusiNo(othNoticeDO.getBusiNo());
			OcpService.getInstance().callOcpSndChkFile(reqDTO);
			othNoticeDO.setStat(OthNoticeDO.STAT_NOTICE_SUCC);
			othNoticeDO.setRetCode(CommUtil.SUCCESS_CODE);
			othNoticeDO.setRetMsg("交易成功");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (IOException e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
			try {
				if (fos != null) {
					fos.close();
				}
			} catch (Exception e2) {
				TrcLog.error(logFile, "关闭文件流异常");
			}

			try {
				JDBCExecuter.getInstance().close(cursorName);
			} catch (Exception e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
		}

	}

	/**
	 * 处理廊坊公交对账任务
	 *
	 * @param othNoticeDO
	 */
	public void dealLfgjChkFile(OthNoticeDO othNoticeDO) {
		String logFile = PubUtil.getLogFile();

		// 1、游标方式获取对应业务的交易数据。
		// 1.1 日期等于对账日期，交易状态是成功，确认状态是成功的。
		// 1.2 交易状态是成功，确认状态是成功， 确认日期等于对账日期的。
		String sql = String.format(
				"SELECT * FROM %s WHERE TRAN_STAT='%s' AND CONFM_STAT='%s' AND BUSI_NO='%s' "
						+ "AND (PLAT_DATE='%s' OR CONFM_DATE ='%s' )",
				BusCardJrnlDO.TABLE_NAME, BusCardJrnlDO.STAT_SUCC, BusCardJrnlDO.CONFM_SUCC_YES,
				othNoticeDO.getBusiNo(), othNoticeDO.getChkDate(), othNoticeDO.getChkDate());

		// 执行sql
		String cursorName = DBUtil.executeSelectCursor(sql, BusCardJrnlDO.TABLE_NAME, BusCardJrnlDO.TABLE_NAME);
		OutputStreamWriter bw = null;
		FileOutputStream fos = null;
		String chkDate = othNoticeDO.getChkDate();
		if (chkDate == null) {
			chkDate = PubUtil.getPlatDate();
		}
		TrcLog.info(logFile, "开始生成廊坊公交对账文件");
		// 1）文件命名规则： LFGJ_yyyymmdd（清算日期）.txt
		String dstfileName = "LFGJ_" + chkDate + ".txt";
		othNoticeDO.setFileName(dstfileName);
		String encoding = "UTF-8";
		String path = LppsUtils.getOthLocalFilePath(othNoticeDO.getChkDate(), othNoticeDO.getSys());
		String fileName = path + dstfileName;
		TrcLog.info(logFile, "本地文件：" + fileName);
		fileName = fileName.replace("\\", File.separator).replace("/", File.separator).replace("%", "").replace("..",
				"");
		File file = new File(fileName);
		try {
			// 1、写文件
			fos = new FileOutputStream(file);
			bw = new OutputStreamWriter(fos, encoding);
			String tranDate = othNoticeDO.getChkDate();

			long totNum = 0;
			double totAmt = 0.00;
			String tranTp = "";
			String line = "";
			while (JDBCTool.next(cursorName)) {
				// 每次取出表数据后，删除数据对象占用的内存，否则如果数据量很大会导致内存占满。
				BusCardJrnlDO jrnlDO = new BusCardJrnlDO(0);
				ElemUtil.delete(BusCardJrnlDO.TABLE_NAME);

				// 交易类型110开卡，120充值钱包，121钱包回退，130充值月票，131月票回退，310退卡
				tranTp = jrnlDO.getTranTp();
				if (BusCardJrnlDO.TRAN_TP_ACTIVE.equals(tranTp)) {
					tranTp = "110";
				} else if (BusCardJrnlDO.TRAN_TP_CHARGE.equals(tranTp)) {
					tranTp = "120";
				} else if (BusCardJrnlDO.TRAN_TP_RTN.equals(tranTp)) {
					tranTp = "310";
				}
				// （2）文件明细内容，每条记录以“\r\n”结束，记录字段间以“|”分割：订单编号|公交卡号|交易类型 |交易时间|充值月票|交易金额|网点编号|操作员编号
				line = String.format("%s|%s|%s|%s|%s|%s|%s|%s\r\n", jrnlDO.getOthSeq(), jrnlDO.getAppId(), tranTp,
						jrnlDO.getReqTime(), "", LppsUtils.YuanToFen(jrnlDO.getTranAmt()), jrnlDO.getBrch(),
						jrnlDO.getTlrNo());

				bw.write(line);
				totNum++;
				totAmt = LppsUtils.add(totAmt, jrnlDO.getTranAmt());
			}

			bw.close();
			bw = null;
			othNoticeDO.setTotNum(totNum);
			othNoticeDO.setTotAmt(totAmt);

			// 2、上传文件到行内ftp
			String remotPath = tranDate + "/" + othNoticeDO.getSys() + "/";
			TrcLog.info(logFile, "准备上传文件服务器路径:" + remotPath);
			LppsUtils.ftpBankUploadFileNew(fileName, remotPath, encoding);

			// 3、 发送外联交易。
			ElemUtil.put("BUSCARDSNDCHKFILE_REQ[0].FILE_NAME", remotPath + File.separator + dstfileName);
			ElemUtil.put("BUSCARDSNDCHKFILE_REQ[0].CHK_DATE", othNoticeDO.getChkDate());
			// 报文头请求日期和流水号
			AppHeadUtil.setReqDate(PubUtil.getPlatDate());
			String reqSeq = LppsUtils.getLfBankSeq();
			AppHeadUtil.setReqSeq(reqSeq);
			othNoticeDO.setReqDate(PubUtil.getPlatDate());
			othNoticeDO.setReqSeq(reqSeq);
			LocalHeadUtil.setBusiNo(othNoticeDO.getBusiNo());
			ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
			PubUtil.dtaCall("MLPP_OUTPUT", "LFGJ_BusCardSndChkFile");

			othNoticeDO.setStat(OthNoticeDO.STAT_NOTICE_SUCC);
			othNoticeDO.setRetCode(CommUtil.SUCCESS_CODE);
			othNoticeDO.setRetMsg("交易成功");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (IOException e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
			try {
				if (fos != null) {
					fos.close();
				}
			} catch (Exception e2) {
				TrcLog.error(logFile, "关闭文件流异常");
			}

			try {
				JDBCExecuter.getInstance().close(cursorName);
			} catch (Exception e) {
				TrcLog.error(logFile, "关闭文件流异常");
			}
		}

	}

	/**
	 * 处理差错信息
	 *
	 * @param chkTaskDo
	 */
	public Long dealChkErrDtl(ChkTaskDO chkTaskDo, String jrnlTabName) {
		Long count = 0L;
		String logFile = PubUtil.getLogFile();
		ErrDtlDao instance = ErrDtlDao.getInstance();
		TrcLog.info(logFile, "准备登记差错信息");
		try {
			ErrDtlDO errDtlDO = null;
			// 1、 登记核心差错。
			try {
				if (BookDO.TABLE_NAME.equals(jrnlTabName)) {
					// 将核心有，本地无（或者本地非成功抽取出来)
					BookDO whereBookDO = new BookDO();
					whereBookDO.setPlatDate(chkTaskDo.getChkDate());
					whereBookDO.setBusiNo(chkTaskDo.getBusiNo());
					whereBookDO.setSeqTp(BookDOConst.SEQ_TYPE_NORMAL);
					List<BookDO> bookLists = BookDao.getInstance().getChkHostNotEqual(whereBookDO);
					for (BookDO list : bookLists) {
						errDtlDO = new ErrDtlDO();
						errDtlDO.setClrDate(chkTaskDo.getChkDate());
						errDtlDO.setBusiNo(list.getBusiNo());
						errDtlDO.setBusiName(list.getBusiName());
						errDtlDO.setOrigPlatDate(list.getPlatDate());
						errDtlDO.setOrigPlatSeq(list.getPlatSeq());
						errDtlDO.setTabName(jrnlTabName);
						errDtlDO.setRoundNo("0");
						errDtlDO.setStat(ChkConst.ERR_STAT_INIT);
						errDtlDO.setErrDesc("核心多，平台非成功");
						errDtlDO.setErrTp("21001");
						errDtlDO.setErrProcTp(ChkConst.ERR_PROC_TP_MAN_DEAL);
						errDtlDO.setChnlNo(list.getChnlNo());
						errDtlDO.setPayTp(list.getPayTp());
						errDtlDO.setPayNo(list.getPayNo());
						errDtlDO.setName(list.getName());
						errDtlDO.setAddr(list.getAddr());
						errDtlDO.setAmt(list.getTotAmt());
						errDtlDO.setAcct(list.getPayAcct());
						errDtlDO.setTfOutAcct(list.getPayAcct());
						errDtlDO.setTfOutAcctName(list.getPayAcctName());
						errDtlDO.setTfInAcct(list.getPayeeAcct());
						errDtlDO.setTfInAcctName(list.getPayeeAcctName());
						errDtlDO.setLockStat(ChkConst.LOCK_STAT_NO);
						errDtlDO.setProcNum(0);
						instance.insertErrDtl(errDtlDO);
						count++;
					}
					TrcLog.info(logFile, "登记核心差错记录数" + bookLists.size());
				} else if (BusCardJrnlDO.TABLE_NAME.equals(jrnlTabName)) {
					// 2024-02-27新增公交卡对账改造--begin
					// 以核心为准， 所以公交卡业务差错只存在核心多的情况。
					BusCardJrnlDO whereJrnlDO = new BusCardJrnlDO();
					whereJrnlDO.setPlatDate(chkTaskDo.getChkDate());
					whereJrnlDO.setBusiNo(chkTaskDo.getBusiNo());
					List<BusCardJrnlDO> listErrJrnlDO = BusCardJrnlDao.getInstance().listErrJrnlDO(whereJrnlDO);
					for (BusCardJrnlDO jrnlDO : listErrJrnlDO) {
						// 通过管理台确认失败的 不计入差错中
						if (LppsUtils.LPPS_CHNL.equals(jrnlDO.getShortRmrk())) {
							continue;
						}
						errDtlDO = new ErrDtlDO();
						errDtlDO.setClrDate(chkTaskDo.getChkDate());
						errDtlDO.setBusiNo(jrnlDO.getBusiNo());
						errDtlDO.setBusiName(jrnlDO.getBusiName());
						errDtlDO.setOrigPlatDate(jrnlDO.getPlatDate());
						errDtlDO.setOrigPlatSeq(jrnlDO.getPlatSeq());
						errDtlDO.setTabName(jrnlTabName);
						errDtlDO.setRoundNo("0");
						errDtlDO.setShortRmrk(jrnlDO.getTranTp());
						errDtlDO.setStat(ChkConst.ERR_STAT_INIT);
						errDtlDO.setErrDesc("核心多，平台非成功");
						errDtlDO.setErrTp("21000");
						errDtlDO.setChnlNo(jrnlDO.getChnlNo());
						errDtlDO.setPayTp("1");
						errDtlDO.setPayNo(jrnlDO.getAppId());
						errDtlDO.setErrProcTp(ChkConst.ERR_PROC_TP_MAN_DEAL);
						if (BusCardJrnlDO.TRAN_TP_RTN.equals(jrnlDO.getTranTp())) {
							errDtlDO.setName(jrnlDO.getPayeeAcctName());
							errDtlDO.setAcct(jrnlDO.getPayeeAcct());
						} else {
							errDtlDO.setName(jrnlDO.getPayAcctName());
							errDtlDO.setAcct(jrnlDO.getPayAcct());
						}
						errDtlDO.setAddr("");
						errDtlDO.setAmt(jrnlDO.getTranAmt());
						errDtlDO.setTfOutAcct(jrnlDO.getPayAcct());
						errDtlDO.setTfOutAcctName(jrnlDO.getPayAcctName());
						errDtlDO.setTfInAcct(jrnlDO.getPayeeAcct());
						errDtlDO.setTfInAcctName(jrnlDO.getPayeeAcctName());
						errDtlDO.setLockStat(ChkConst.LOCK_STAT_NO);
						errDtlDO.setProcNum(0);
						instance.insertErrDtl(errDtlDO);
						count++;
					}
				}
			} catch (Exception e) {
				TrcLog.info(logFile, "登记核心差错出现异常");
			}

			// 2、 登记营销差错
			// 将营销有，本地无得记录插入差错表中。
			DctChkDtlDO whereDctChkDtlDO = new DctChkDtlDO();
			whereDctChkDtlDO.setChkDate(chkTaskDo.getChkDate());
//			whereDctChkDtlDO.setChkStat(ChkConst.CHK_STAT_MORE_ZERO);
			List<String> ordNoLists = DctChkDtlDao.getInstance().listDistinctDctChkDtlDO(whereDctChkDtlDO,
					chkTaskDo.getBusiNo());
			TrcLog.info(logFile, "待处理的营销数据：" + ordNoLists.toString());

			for (String ordNo : ordNoLists) {
				// 根据订单号找原交易信息
				BookDO origBookDO = BookDao.getInstance().getErrBookDOByDctOrdNo(chkTaskDo.getChkDate(), ordNo);
				// 原交易存在
				if (origBookDO != null) {
					// 检查err表中是否有记录
					errDtlDO = instance.getErrDtlDO(chkTaskDo.getChkDate(), origBookDO.getPlatDate(),
							origBookDO.getPlatSeq());
					if (errDtlDO == null) {
						// 登记差错信息表
						errDtlDO = new ErrDtlDO();
						errDtlDO.setClrDate(chkTaskDo.getChkDate());
						errDtlDO.setBusiNo(origBookDO.getBusiNo());
						errDtlDO.setBusiName(origBookDO.getBusiName());
						errDtlDO.setOrigPlatDate(origBookDO.getPlatDate());
						errDtlDO.setOrigPlatSeq(origBookDO.getPlatSeq());
						errDtlDO.setTabName("T_MLPP_BOOK");
						errDtlDO.setRoundNo("0");
						errDtlDO.setStat(ChkConst.ERR_STAT_INIT);
						errDtlDO.setErrDesc("平台无,营销有");
						errDtlDO.setErrTp("20001");
						// 手工处理
						errDtlDO.setErrProcTp(ChkConst.ERR_PROC_TP_MAN_DEAL);
						errDtlDO.setChnlNo(origBookDO.getChnlNo());
						errDtlDO.setPayTp(origBookDO.getPayTp());
						errDtlDO.setPayNo(origBookDO.getPayNo());
						errDtlDO.setName(origBookDO.getName());
						errDtlDO.setAddr(origBookDO.getAddr());
						errDtlDO.setAmt(origBookDO.getTotAmt());
						errDtlDO.setTfOutAcct(origBookDO.getPayAcct());
						errDtlDO.setTfOutAcctName(origBookDO.getPayAcctName());
						errDtlDO.setTfInAcct(origBookDO.getPayeeAcct());
						errDtlDO.setTfInAcctName(origBookDO.getPayeeAcctName());
						errDtlDO.setLockStat(ChkConst.LOCK_STAT_NO);
						errDtlDO.setProcNum(0);
						instance.insertErrDtl(errDtlDO);
						count++;
					} else {
						// 更新差错信息表
						String errTp = errDtlDO.getErrTp();
						if (StringTool.isNullOrEmpty(errTp)) {
							errTp = "20001";
						} else {
							errTp = errTp.substring(0, 4) + "1";
						}
						errDtlDO.setErrTp(errTp);
						instance.updateErrDtl(errDtlDO);
					}

				} else {
					// 原交易不存在。。。一般不会有。但是真是有特殊的话请注意。
					TrcLog.info(logFile, "营销订单号：" + ordNo + ",无法获取原缴费交易信息！！！");
				}

			}

			// 3、 登记pos差错. 和核心处理一样 这个本地流水要使用CLR_DATE
			try {
				PosDtlDO posDtlDO = new PosDtlDO();
				posDtlDO.setChkDate(chkTaskDo.getChkDate());
				posDtlDO.setBusiNo(chkTaskDo.getBusiNo());
				posDtlDO.setChkStat(ChkConst.CHK_STAT_MORE_ZERO);
				List<PosDtlDO> posDtlDOS = PosDtlDao.getInstance().listPosDtlDO(posDtlDO);
				for (PosDtlDO item : posDtlDOS) {
					errDtlDO = new ErrDtlDO();
					errDtlDO.setClrDate(chkTaskDo.getChkDate());
					errDtlDO.setBusiNo(item.getBusiNo());
					errDtlDO.setBusiName(chkTaskDo.getBusiName());
					errDtlDO.setOrigPlatDate(item.getTranDate());
					errDtlDO.setOrigPlatSeq(item.getPosSeq());
					errDtlDO.setTabName(jrnlTabName);
					errDtlDO.setRoundNo("0");
					errDtlDO.setStat(ChkConst.ERR_STAT_INIT);
					errDtlDO.setErrDesc("收单多，本地无");
					errDtlDO.setErrTp("21001");
					errDtlDO.setErrProcTp(ChkConst.ERR_PROC_TP_MAN_DEAL);
					errDtlDO.setChnlNo(LppsUtils.POS_CHNL);
//                    errDtlDO.setPayTp(item.getPayPosts());
					// 根据收单明细有无原收单流水来判断该差错的缴费类型 目前只有非联网缴费接入收单 因此缴费赋值为02 后续需要拓展
					if (!StringTool.isNullOrEmpty(posDtlDO.getOrigPosSeq())) {
						// 退款由生活缴费平台发起 不会存在收单有本地无的情况
						continue;
					}
					errDtlDO.setShortRmrk(BookDOConst.TRAN_TP_OFFLINE_PAY);
					errDtlDO.setPayNo(item.getPayNo());
//                    errDtlDO.setName(item.getName());
//                    errDtlDO.setAddr(item.getAddr());
					errDtlDO.setAmt(item.getTranAmt());
//                    errDtlDO.setAcct(item.getPayAcct());
//                    errDtlDO.setTfOutAcct(item.getPayAcct());
//                    errDtlDO.setTfOutAcctName(item.getPayAcctName());
//                    errDtlDO.setTfInAcct(item.getPayeeAcct());
//                    errDtlDO.setTfInAcctName(item.getPayeeAcctName());
					errDtlDO.setLockStat(ChkConst.LOCK_STAT_NO);
					errDtlDO.setProcNum(0);
					instance.insertErrDtl(errDtlDO);
					count++;
				}
				TrcLog.info(logFile, "登记收单差错记录数" + posDtlDOS.size());
			} catch (Exception e) {
				TrcLog.info(logFile, "登记收单差错出现异常");
			}

		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw e;
		}
		return count;
	}

	public void sendChkWarnMsg() {
		ChkTaskDao instance = ChkTaskDao.getInstance();
		String nowDate = DateTool.getNowDate();
		String chkDate = CommUtil.addDay(nowDate, -1);
		String logFile = PubUtil.getLogFile();

		ChkTaskDO whereChkTaskDo = new ChkTaskDO();
		whereChkTaskDo.setChkDate(chkDate);
		whereChkTaskDo.setTaskNo(ChkTaskDO.CHK_ALL);
		whereChkTaskDo.setChkStat(ChkTaskDO.STAT_SUCC);
		// 1、检查待取核心对账文件的任务
		List<ChkTaskDO> taskLists = instance.getWarnChkTaskDO(whereChkTaskDo);
		if (taskLists == null || taskLists.size() == 0) {
			return;
		}
		for (ChkTaskDO chkTaskDo : taskLists) {
			if(!chkTaskDo.getChkStat().equals(ChkTaskDO.STAT_SUCC) && !StringTool.isNullOrEmpty(chkTaskDo.getLongRmrk())){
				//如果任一一个商户发送过告警短信 就不再发送告警短信
				return;
			}
		}
		boolean flg = false;
		// 循环处理明细
		for (ChkTaskDO chkTaskDo : taskLists) {
			try {
				flg = false;
				String nowTime = CommUtil.getCurTime();
				MlppParaDO mlppParaDO = MlppParaDao.getInstance().getMlppParaDO("WARN_MSG_TIME");
				String sendWarnMsgTime = mlppParaDO.getParaVal();
				if (nowTime.compareTo(sendWarnMsgTime) > 0 && StringTool.isNullOrEmpty(chkTaskDo.getLongRmrk())) {
					// 1、锁定任务。
					int rec = instance.updateChkTaskForLockStat(chkTaskDo, ChkTaskDO.LOCK_NO, ChkTaskDO.LOCK_YES,
							chkTaskDo.getChkStat(), chkTaskDo.getBusiNo());
					if (rec != 1) {
						TrcLog.info(logFile, "锁定任务失败，chkDate=%s, taskNo=%s, busiNo=%s", chkTaskDo.getChkDate(),
								chkTaskDo.getTaskNo(), chkTaskDo.getBusiNo());
						continue;
					}
					flg = true;
					// 发送告警短信
					String msg = "生活缴费平台对账日期[" + chkDate + "]对账异常，请及时处理";
					chkTaskDo.setLongRmrk(msg);
					LppsUtils.sendWarnMsg(msg, null, null);
					//发完短信后跳出当前方法
					return;
				}
			} catch (Exception e) {
				e.printStackTrace(BaseLog.getExpOut());
			} finally {
				if (flg) {
					// 释放锁定状态。
					chkTaskDo.setLockStat(ChkTaskDO.LOCK_NO);
					ChkTaskDO whereChkTaskDO = new ChkTaskDO();
					whereChkTaskDO.setChkDate(chkTaskDo.getChkDate());
					whereChkTaskDO.setTaskNo(chkTaskDo.getTaskNo());
					whereChkTaskDO.setLockStat(ChkTaskDO.LOCK_YES);
					whereChkTaskDO.setBusiNo(chkTaskDo.getBusiNo());

					instance.updateChkTask(chkTaskDo, whereChkTaskDO);
					DBUtil.commit();
				}
			}
		}
	}

}
