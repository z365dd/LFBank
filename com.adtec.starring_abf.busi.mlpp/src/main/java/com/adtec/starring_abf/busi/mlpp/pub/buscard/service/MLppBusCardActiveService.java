package com.adtec.starring_abf.busi.mlpp.pub.buscard.service;

import java.util.Base64;
import java.util.List;
import java.util.Map;

import org.apache.commons.collections4.map.HashedMap;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.buscard.MLppBusCardActiveResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardAcctDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardJrnlDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.dao.BusCardWhiteDao;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardAcctDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardJrnlDO;
import com.adtec.starring_abf.busi.mlpp.pub.buscard.entity.BusCardWhiteDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaEntrDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;

public class MLppBusCardActiveService {
	// 单例模式
	private static MLppBusCardActiveService inst = null;

	private MLppBusCardActiveService() {
	}

	public static synchronized MLppBusCardActiveService getInstance() {
		if (inst == null) {
			inst = new MLppBusCardActiveService();
		}
		return inst;
	}

	/**
	 * 公交卡激活
	 * 
	 * @param reqDTO
	 * @return
	 */
	public MLppBusCardActiveResDTO busCardActive(MLppBusCardActiveReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		BusCardJrnlDao jrnlDao = BusCardJrnlDao.getInstance();
		MLppBusCardActiveResDTO resDTO = new MLppBusCardActiveResDTO();
		// 公共检查
		BusCardAcctDO acctDO = cardActiveCheck(reqDTO);
		BusCardJrnlDO jrnlDO = new BusCardJrnlDO();
		boolean flg = false;
		try {
			// 登记流水
			buildJrnl(jrnlDO, reqDTO);
			flg = true;
			TrcLog.info(logFile, "流水登记完成");

			// 调用1671获取账户信息
			FActQryAcctInfoReqDTO AcctInfoReqDTO = new FActQryAcctInfoReqDTO();
			AcctInfoReqDTO.setAcct(jrnlDO.getPayAcct());
			FActQryAcctInfoResDTO acctInfoResDTO = HostService.getInstance().callFActQryAcctInfo(AcctInfoReqDTO);
			jrnlDO.setPayAcctName(acctInfoResDTO.getCustName());
			jrnlDO.setCertNo(acctInfoResDTO.getCertNo());
			jrnlDO.setCertTp(acctInfoResDTO.getCertTp());
			jrnlDO.setCustNo(acctInfoResDTO.getCustNo());
			jrnlDO.setPhoneNo(acctInfoResDTO.getPhoneNo());

			// 激活手续费检查。
			if (!BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(reqDTO.getCardKd())
					&& LppsUtils.compareZeroAmt(reqDTO.getDepotAmt()) <= 0) {
				// 查询账户是否在白名单中。如果不在白名单中，返回报错。
				BusCardWhiteDao instance = BusCardWhiteDao.getInstance();
				BusCardWhiteDO whereWhiteDO = new BusCardWhiteDO();
				whereWhiteDO.setCustNo(jrnlDO.getCustNo());
				whereWhiteDO.setCertNo(jrnlDO.getCertNo());
				List<BusCardWhiteDO> listWhiteDO = instance.listWhiteDO(whereWhiteDO);
				boolean whiteFlg = false;
				for (BusCardWhiteDO whiteDO : listWhiteDO) {
					if (whiteDO.getStat().equals(BusCardWhiteDO.STAT_VALID)) {
						whiteFlg = true;
						break;
					}
				}
				if (listWhiteDO.size() == 0 || !whiteFlg) {
					jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "金额不合法，不在白名单工会卡需要收取手续费");
				}
			}

			// 调用公交卡系统获取激活指令
			callOcpCardActive(reqDTO, jrnlDO, resDTO);
			TrcLog.info(logFile, "调用三方公交卡激活完成");
			// 判断是否英才卡，如果是英才卡不收手续费.并且交易金额大于0
			if (!BusCardAcctDO.CARD_KD_FREE_DEPOT.equals(reqDTO.getCardKd())
					&& LppsUtils.compareZeroAmt(reqDTO.getDepotAmt()) > 0) {
				if (!StringTool.isNullOrEmpty(reqDTO.getPwd())) {
					// 密码字段特殊处理(为了适配核心记账通用逻辑)
					Map<String, Object> map = new HashedMap<String, Object>();
					map.put("pwd", reqDTO.getPwd());
					map.put("pwdTp", "11");// 11-交易密码， 00-不校验
					String clob = JSON.toJSONString(map);
					String msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));
					ElemUtil.put("STARRING_REQ[0].LOCAL_HEAD[0].MSG_CLOB", msgClob);
				}
				// 调用核心记账（押金）
				dealPayCallHost(jrnlDO, acctInfoResDTO);
				TrcLog.info(logFile, "调用核心1650收取押金记账成功");
			}

			// 预记公交卡激活表。
			buildAcct(jrnlDO, reqDTO, acctDO, acctInfoResDTO);
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_SUCC);
			jrnlDO.setRetCode(CommUtil.SUCCESS_CODE);
			jrnlDO.setRetMsg("交易成功");
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			if (e instanceof BaseException) {
				BaseException bException = (BaseException) e;
				jrnlDO.setRetCode(bException.getErrorCode());
				jrnlDO.setRetMsg(bException.getErrorDesc());
			} else {
				jrnlDO.setRetCode(CommUtil.ERROR_NORMAL);
				jrnlDO.setRetMsg(e.getMessage());
			}
			if(jrnlDO.getTranStat().equals(BusCardJrnlDO.STAT_INIT)){
				jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
			}
			throw e;
		} finally {
			if (flg) {
				jrnlDao.updateJrnl(jrnlDO, jrnlDO);
			}
		}
		return resDTO;
	}

	/**
	 * 调用核心收取押金
	 * 
	 * @param jrnlDO
	 */
	public void dealPayCallHost(BusCardJrnlDO jrnlDO, FActQryAcctInfoResDTO acctInfoResDTO) {
		String logFile = PubUtil.getLogFile();
		jrnlDO.setReqHostDate(jrnlDO.getPlatDate());
		jrnlDO.setReqHostSeq(LppsUtils.getLfBankSeq());
		try {
			// 调用记账
			FActTranAcctSingleReqDTO factReqDTO = new FActTranAcctSingleReqDTO();
			factReqDTO.setDeAcct(jrnlDO.getPayAcct());
			factReqDTO.setDeAcctName(jrnlDO.getPayAcctName());
			factReqDTO.setDeCurr("01");
			factReqDTO.setCrAcct(jrnlDO.getPayeeAcct());
			factReqDTO.setCrAcctName(jrnlDO.getPayeeAcctName());
			factReqDTO.setTranAmt(jrnlDO.getTranAmt());
			factReqDTO.setSumCode(jrnlDO.getSumCode());
			factReqDTO.setSumDesc(jrnlDO.getSumDesc());
			factReqDTO.setBusiNo(jrnlDO.getBusiNo());
			// 现转标识-转账
			factReqDTO.setPayTp(BookDOConst.PAY_TYPE_TRAN);
			// 业务种类编码
			factReqDTO.setBusiKdNo(jrnlDO.getBusiKd());
			// 00--同业客户,01--对私客户,02--对公客户,03--内部客户
			factReqDTO.setDeAcctTp("01");
			factReqDTO.setCrAcctTp("03");
			// 对手金融机构字段赋值。
			// 借方金融机构信息。如果交易类型为转账。则调用1671查询账户信息
			factReqDTO.setDeOrgCode(acctInfoResDTO.getOpenAcctBrch());
			factReqDTO.setDeOrgName(acctInfoResDTO.getBrchName());
			factReqDTO.setDeOrgTp("13");

			// 处理贷方的金融机构信息。
			factReqDTO.setCrOrgTp("13");
			factReqDTO.setCrOrgName("廊坊银行股份有限公司");
			String crOrgCode = "";
			if (!StringTool.isNullOrEmpty(factReqDTO.getCrAcct()) && factReqDTO.getCrAcct().length() > 6) {
				crOrgCode = factReqDTO.getCrAcct().substring(0, 6);
			}
			factReqDTO.setCrOrgCode(crOrgCode);

			FActTranAcctSingleResDTO factTranAcctSingleResDTO = HostService.getInstance()
					.callFActTranAcctSingle(factReqDTO, jrnlDO.getReqHostDate(), jrnlDO.getReqHostSeq());

			// 状态赋值
			jrnlDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
			jrnlDO.setHostDate(factTranAcctSingleResDTO.getHostDate());
			jrnlDO.setHostSeq(factTranAcctSingleResDTO.getHostSeq());

		} catch (BaseException e) {
			// 状态赋值
			if (CommUtil.ERROR_TIME_OUT.equals(e.getErrorCode())) {
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
			} else {
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
			}

			// 记账失败的登记核心返回的日期和流水。
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String outElemName = svcLogic.getOutElemName();
			String hostDate = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyirq");
			String hostSeq = (String) ElemUtil.get(outElemName + "[0].HOST_1650_PUB_RES[0].comm_res[0].jiaoyils");
			jrnlDO.setHostDate(hostDate);
			jrnlDO.setHostSeq(hostSeq);
			jrnlDO.setRetCode(e.getErrorCode());
			jrnlDO.setRetMsg(e.getErrorDesc());
			TrcLog.info(logFile, "errcode[%s], errmsg[%s]", jrnlDO.getRetCode(), jrnlDO.getRetMsg());

			String errCode = SysHeadResUtil.getRetCode();
			String errMsg = SysHeadResUtil.getRetMsg();
			String retCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE[0]");
			if (CommUtil.ERROR_TIME_OUT.equals(retCode)) {
				jrnlDO.setRetCode(retCode);
				jrnlDO.setRetMsg(ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]"));
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_TIMEOUT);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_TIMEOUT);
			} else {
				String txStat = SysHeadResUtil.getTranStat();
				if (!StringTool.isNullOrEmpty(txStat) && CommUtil.TRAN_STAT_TIMEOUT.equals(txStat)) {
					String retMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG[0]");
					errCode = retCode;
					errMsg = retMsg;
				}
				if (StringTool.isNullOrEmpty(errCode)) {
					errCode = CommUtil.ERROR_NORMAL;
				}
				if (StringTool.isNullOrEmpty(errMsg)) {
					errMsg = "通用系统错误";
				}

				jrnlDO.setRetCode(errCode);
				jrnlDO.setRetMsg(errMsg);
				jrnlDO.setTranStat(BookDOConst.TRAN_STAT_FAIL);
				jrnlDO.setHostStat(BookDOConst.HOST_STAT_FAIL);
				TrcLog.info(logFile, "errcode[%s], errmsg[%s]", jrnlDO.getRetCode(), jrnlDO.getRetMsg());

			}
			throw e;
		} finally {
			// 如果核心记账超时，发起冲正。
			if (BusCardJrnlDO.STAT_TIMEOUT.equals(jrnlDO.getHostStat())) {
				revsHost(jrnlDO);
			}
		}
	}

	/**
	 * 流水表赋值
	 * 
	 * @param jrnlDO
	 * @param reqDTO
	 */
	public void buildJrnl(BusCardJrnlDO jrnlDO, MLppBusCardActiveReqDTO reqDTO) {
		BusCardJrnlDao jrnlDao = BusCardJrnlDao.getInstance();

		jrnlDO.setPlatDate(PubUtil.getPlatDate());
		jrnlDO.setPlatSeq((String) PubUtil.getLocalMap().get("PLAT_SEQ"));
		jrnlDO.setReqDate(SysHeadUtil.getChnlDate());
		jrnlDO.setReqSeq(SysHeadUtil.getChnlSeq());
		jrnlDO.setTranTp(BusCardJrnlDO.TRAN_TP_ACTIVE); // 激活
		jrnlDO.setReqTime(DateTool.getNowDateByFmt("yyyyMMddHHmmss"));

		jrnlDO.setChnlNo(SysHeadUtil.getChnlNo());
		jrnlDO.setTranStat(BusCardJrnlDO.STAT_INIT);
		jrnlDO.setHostStat(BusCardJrnlDO.STAT_INIT);
		jrnlDO.setOthStat(BusCardJrnlDO.STAT_INIT);
		jrnlDO.setOthDate(jrnlDO.getPlatDate());
		jrnlDO.setOthSeq(LppsUtils.getLfBankSeq());
		jrnlDO.setOthSys(reqDTO.getOthSys());
		jrnlDO.setConfmStat(BusCardJrnlDO.CONFM_NO);

		jrnlDO.setAppId(reqDTO.getAppId());
		// 押金
		jrnlDO.setTranAmt(reqDTO.getDepotAmt());
		jrnlDO.setPayAcct(reqDTO.getAcct());

		// 根据业务编号获取对应的清算账户和内部户。
		ParaEntrDO paraEntrDO = ParaBusiEntrDO.getEntrDO("0");
		jrnlDO.setPayeeAcct(paraEntrDO.getIntrmAcct());// 内部账户
		jrnlDO.setPayeeAcctName(paraEntrDO.getIntrmAcctName());// 内部账户名称
		jrnlDO.setBusiNo(LocalHeadUtil.getBusiNo());
		jrnlDO.setBusiName(ParaBusiBaseDO.getBusiName());

		// 摘要代码
		jrnlDO.setSumCode(ParaBusiDO.getMLppPayOnlinePaySumCode());
		jrnlDO.setSumDesc(ParaBusiDO.getMLppPayOnlinePaySumDesc());
		// 业务种类编码， 记账和对账都要使用
		jrnlDO.setBusiKd(ParaBusiDO.getMLppPayOnlinePayBusiKdNo());
		if (StringTool.isNullOrEmpty(jrnlDO.getBusiKd())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "核心记账业务种类编码未配置");
		}

		jrnlDO.setCertNo(reqDTO.getCertNo());
		jrnlDO.setCertTp(reqDTO.getCertTp());
		jrnlDO.setPhoneNo(reqDTO.getPhoneNo());
		jrnlDO.setTermNo(AppHeadUtil.getTermNo());
		jrnlDO.setBrch(AppHeadUtil.getBrch());
		jrnlDO.setTlrNo(AppHeadUtil.getTlrNo());

		jrnlDO.setLockStat("N");
		jrnlDO.setChkStat("00");

		jrnlDao.insertJrnl(jrnlDO);
	}

	/**
	 * 登记或者更新账户表
	 * 
	 * @param jrnlDO
	 * @param reqDTO
	 */
	public void buildAcct(BusCardJrnlDO jrnlDO, MLppBusCardActiveReqDTO reqDTO, BusCardAcctDO acctDO,
			FActQryAcctInfoResDTO acctInfoResDTO) {
		BusCardAcctDao instance = BusCardAcctDao.getInstance();
		if (acctDO == null) {
			acctDO = new BusCardAcctDO();
			acctDO.setAppId(jrnlDO.getAppId());
			acctDO.setAcct(jrnlDO.getPayAcct());
			acctDO.setAcctName(jrnlDO.getPayAcctName());
			acctDO.setCertNo(jrnlDO.getCertNo());
			acctDO.setCertTp(jrnlDO.getCertTp());
			acctDO.setCustNo(jrnlDO.getCustNo());
			acctDO.setPhoneNo(jrnlDO.getPhoneNo());
			acctDO.setAddr(reqDTO.getAddr());
			acctDO.setStat(BusCardAcctDO.STAT_NOT_ACTIVE);
			acctDO.setDepotAmt(jrnlDO.getTranAmt());
			acctDO.setCardTp(reqDTO.getCardTp());
			acctDO.setCardKd(reqDTO.getCardKd());
			acctDO.setSignStat(BusCardAcctDO.SIGN_STAT_INIT);
			acctDO.setMovStat("N");

			acctDO.setOpenCustBrch(acctInfoResDTO.getOpenAcctBrch());
			acctDO.setOpenCustBrchName(acctInfoResDTO.getBrchName());
			instance.insertAcct(acctDO);
		} else {
			acctDO.setAppId(jrnlDO.getAppId());
			acctDO.setAcct(jrnlDO.getPayAcct());
			acctDO.setAcctName(jrnlDO.getPayAcctName());
			acctDO.setCertNo(jrnlDO.getCertNo());
			acctDO.setCertTp(jrnlDO.getCertTp());
			acctDO.setCustNo(jrnlDO.getCustNo());
			acctDO.setPhoneNo(jrnlDO.getPhoneNo());
			acctDO.setAddr(reqDTO.getAddr());
			acctDO.setStat(BusCardAcctDO.STAT_NOT_ACTIVE);
			acctDO.setDepotAmt(jrnlDO.getTranAmt());
			acctDO.setCardTp(reqDTO.getCardTp());
			acctDO.setCardKd(reqDTO.getCardKd());
			acctDO.setSignStat(BusCardAcctDO.SIGN_STAT_INIT);
			acctDO.setMovStat("N");
			acctDO.setOpenCustBrch(acctInfoResDTO.getOpenAcctBrch());
			acctDO.setOpenCustBrchName(acctInfoResDTO.getBrchName());
			instance.updateAcct(acctDO, acctDO);
		}

	}

	public BusCardAcctDO cardActiveCheck(MLppBusCardActiveReqDTO reqDTO) {
		BusCardAcctDao acctDao = BusCardAcctDao.getInstance();
		// 检查卡号是否已经激活
		BusCardAcctDO acctDO = acctDao.getBusCardAcctById(reqDTO.getAppId());
		if (acctDO != null) {
			String stat = acctDO.getStat();
			if (BusCardAcctDO.STAT_ACTIVE.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已激活");
			}
			if (BusCardAcctDO.STAT_RTN_REG.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已发起退卡登记");
			}
			if (BusCardAcctDO.STAT_RTN_SUCC.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已退卡");
			}
			if (BusCardAcctDO.STAT_RTN_FAIL.equals(stat) || BusCardAcctDO.STAT_RTN_TIMEOUT.equals(stat)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "公交卡已发起退卡，不能再次激活");
			}
		}

		// 检查该银行卡下是否存在已激活的公交卡
		BusCardAcctDO activeBusCardByAcct = acctDao.getActiveBusCardByAcct(reqDTO.getAcct());
		if (activeBusCardByAcct != null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "该银行卡已存在激活状态的公交卡，不能重复开通");
		}
		return acctDO;
	}

	// 调用外联平台公交卡激活
	public void callOcpCardActive(MLppBusCardActiveReqDTO reqDTO, BusCardJrnlDO jrnlDO,
			MLppBusCardActiveResDTO resDTO) {
		try {
			String logFile = PubUtil.getLogFile();
			// 获取数据对象
			DtaInfo dtaInfo = DtaInfo.getInstance();
			String svcName = dtaInfo.getSvcName().replace("MLpp", "");
			CompSDO req = ElemUtil.getRootSDO(svcName.toUpperCase() + "_REQ");
			// 服务码前面加关联系统编号了。
			String realSvcName = reqDTO.getOthSys() + "_" + svcName;
			// 报文头请求日期和流水号
			AppHeadUtil.setReqDate(jrnlDO.getOthDate());
			AppHeadUtil.setReqSeq(jrnlDO.getOthSeq());
			// 公交卡公共部分赋值
			req.setValue("BTYPE", "3011");
//			req.setValue("OPNO", jrnlDO.getTlrNo());
//			req.setValue("TERNO", jrnlDO.getTermNo());
			req.setValue("OPNO", "000000008888");
			req.setValue("TERNO", "000000009999");
			req.setValue("TRADENO", System.currentTimeMillis() / 1000);
			// 公交卡交易input赋值
			CompSDO input = (CompSDO) req.getValue("INPUT");
			input.setValue("APPSID", jrnlDO.getAppId()); // 应用序列号
			input.setValue("RANDOM", reqDTO.getRandom()); // 卡片随机数
			input.setValue("CARDTYPE", reqDTO.getCardTp()); // 主类型, 芯片读取的参数
			input.setValue("SNAME", jrnlDO.getPayAcctName()); // 持卡人姓名
			input.setValue("SIDNO", jrnlDO.getCertNo());// 持卡人身份证号码
			input.setValue("SIDTYPE", jrnlDO.getCertTp());// 持卡人证件类型
			input.setValue("SPHONE", jrnlDO.getPhoneNo());// 持卡人电话
			input.setValue("SADDRESS", "");// 持卡人地址
			input.setValue("DEPOSIT", LppsUtils.YuanToFen(jrnlDO.getTranAmt())); // 押金，单位为分。
			input.setValue("SERNO", jrnlDO.getOthSeq()); // 业务流水号

			// call外联服务
			ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
			PubUtil.dtaCall("MLPP_OUTPUT", realSvcName);
			CompSDO res = ElemUtil.getRootSDO(svcName.toUpperCase() + "_RES");
			String code = (String) res.getValue("RESULT");
			String msg = (String) res.getValue("RESMSG");
			TrcLog.info(logFile, "公交三方返回code=[%s], msg[%s]", code, msg);
			// 9000-成功；9990-重复提交；9999 未知错误；9998 未找到匹配的业务;....
			if (!"9000".equals(code)) {
				throw PubUtil.getBaseException("20000009", msg);
			}
			CompSDO output = (CompSDO) res.getValue("OUTPUT");
			//实际联调中 实际返回和文档不符  实际返回是APDU
			resDTO.setApdudata((String) output.getValue("APDU"));
			resDTO.setAppId((String) output.getValue("APPSID"));

			jrnlDO.setOthStat(BusCardJrnlDO.STAT_SUCC);
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
			jrnlDO.setOthStat(BusCardJrnlDO.STAT_FAIL);
			String errMsg = ElemUtil.getString("__PLAT_FLOW[0].__ERR_MSG");
			String errCode = ElemUtil.getString("__PLAT_FLOW[0].__ERR_CODE");
			jrnlDO.setRetCode(errCode);
			jrnlDO.setRetMsg(errMsg);
			if (CommUtil.ERROR_TIME_OUT.equals(errCode)) {
				jrnlDO.setOthStat(BusCardJrnlDO.STAT_TIMEOUT);
			}
			throw e;
		}
	}

	/**
	 * 核心记账超时，发起冲正。
	 * 
	 * @param jrnlDO
	 */
	public void revsHost(BusCardJrnlDO jrnlDO) {
		String logFile = PubUtil.getLogFile();
		// 请求核心
		FActTranAcctRvsReqDTO fActTranAcctRvsReqDTO = new FActTranAcctRvsReqDTO();
		fActTranAcctRvsReqDTO.setSumDesc("");
		fActTranAcctRvsReqDTO.setOrigTranDate(jrnlDO.getReqHostDate());
		fActTranAcctRvsReqDTO.setOrigTranSeq(jrnlDO.getReqHostSeq());
		fActTranAcctRvsReqDTO.setFlg("0");// 是否隔日冲正。0--允许1--不允许
		String revsDate = PubUtil.getPlatDate();
		String revsSeq = LppsUtils.getLfBankSeq();

		try {
			HostService.getInstance().callFActTranAcctRvs(fActTranAcctRvsReqDTO, revsDate, revsSeq);
			jrnlDO.setHostStat(BusCardJrnlDO.STAT_REVS);
			jrnlDO.setTranStat(BusCardJrnlDO.STAT_FAIL);
		} catch (BaseException e) {
			TrcLog.info(logFile, "冲正异常，" + e.getMessage());
			// 冲正异常，不抛错了，仍然使用上层的记账错误信息。
//			throw e;
		}
	}

}
