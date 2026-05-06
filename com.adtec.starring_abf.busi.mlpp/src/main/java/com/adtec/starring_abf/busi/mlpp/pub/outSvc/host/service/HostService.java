package com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActApplyChkFileReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActApplyChkFileResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctSignReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctSignResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctSignResListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActSignUnSignReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActSignUnSignResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctRvsResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleReqListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActTranAcctSingleResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSONObject;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：FActService.java<br>
 * 功能说明：记账元件服务<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月9日下午2:30:16<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月9日 yangjqa 创建<br>
 */
public class HostService {
	// 单例模式
	private static HostService inst = null;

	private HostService() {
	}

	public static synchronized HostService getInstance() {
		if (inst == null) {
			inst = new HostService();
		}
		return inst;
	}

	/**
	 * 调用记账组件-一借一贷服务
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FActTranAcctSingleResDTO callFActTranAcctSingle(FActTranAcctSingleReqDTO reqDTO, String platDate,
			String platSeq) {
		// 赋值请求报文
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1650";
		// 取输出数据对象
		FActTranAcctSingleResDTO resDTO;
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(platDate, platSeq, svcName, "通用缴费");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			CompSDO commReq = (CompSDO) root.getValue("comm_req");

			// 业务种类编号, 对账的时候要根据业务种类编号去申请对账文件。
			// ！！！如果有新增业务，根据不同的业务种类编号去对账。！！！
			req.setValue("ywzlbhao", reqDTO.getBusiKdNo());

			// 单位业务编号
			req.setValue("dwywbhao", "");
			req.setValue("xianzzbz", reqDTO.getPayTp()); // 现转标志
			req.setValue("xjinxmdm", reqDTO.getCashCode()); // 现金项目代码, 现金必输
			req.setValue("yanmbzhi", "0"); // 密码校验方式 , 0-不验证密码 1-验查询密码 2-验交易密码
			req.setValue("shfeibzh", ""); // 收费币种
			req.setValue("mimazlei", "00"); // 密码种类 00-不检查密码,11-交易密码,22-电子银行支付密码,33-对公账号密码,44-客户查询密码
			req.setValue("kehuzhlx", ""); // 客户账号类型
			// 支付条件 0--无,1--凭密码,2--凭证件,3--密码+证件,4-密码+验印,5-凭印鉴/签名,9-不校验支付条件
			req.setValue("zhfutojn", "0");
			String acctSer = "";

			// 客户账号,现金缴费不用赋值。
			if (BookDOConst.PAY_TYPE_CASH.equals(reqDTO.getPayTp())) {
				req.setValue("kehuzhao", "");
			} else {
				req.setValue("kehuzhao", reqDTO.getDeAcct());
				// 账户序号，如果渠道送来，使用渠道的，否则默认为0001
				String acctId = "";
				if (LppsUtils.isKeyExist(rootSDO, "ACCT_ID")) {
					acctSer = (String) rootSDO.getValue("ACCT_ID");
					acctId = acctSer;
				}

				if (StringTool.isNullOrEmpty(acctId)) {
					acctId = "0001";
				}
				req.setValue("zhaoxhao", acctId); // 账号序号 客户账号唯一确定一个负债账号。如果需要就填0001
				// 处理密码
				try {
					String msgClob = ElemUtil.getString("STARRING_REQ[0].LOCAL_HEAD[0].MSG_CLOB");
					if (!StringTool.isNullOrEmpty(msgClob)) {
						// 先解析msgclob
						byte[] decode = Base64.getDecoder().decode(msgClob);
						String msg = new String(decode, "UTF-8");
						JSONObject jsonroot = (JSONObject) JSONObject.parse(msg);
						String pwd = jsonroot.getString("pwd");
						String pwdTp = jsonroot.getString("pwdTp");
						if (!StringTool.isNullOrEmpty(pwdTp)) {
							req.setValue("mimazlei", pwdTp);
						}
						if (!StringTool.isNullOrEmpty(pwd)) {
							req.setValue("jiaoymma", pwd); // 交易密码
							// 密码校验方式 , 0-不验证密码 1-验查询密码 2-验交易密码
							req.setValue("yanmbzhi", "2");
							// 支付条件 0--无,1--凭密码,2--凭证件,3--密码+证件,4-密码+验印,5-凭印鉴/签名,9-不校验支付条件
							req.setValue("zhfutojn", "1");
							ElemUtil.put("AIPS_XML_CLT_REQ[0].CHK_PWD_FLG", "0"); // 0-有密码，1-无密码
						}
					}
				} catch (Exception e) {
					e.printStackTrace(BaseLog.getExpOut());
				}
			}
			req.setValue("huobdaih", "01"); // 货币代码
			req.setValue("chaohubz", "0"); // 钞汇标志 0--钞户
			req.setValue("jiaoyije", reqDTO.getTranAmt()); // 交易金额
			req.setValue("pngzzlei", reqDTO.getDeVchTp()); // 凭证种类.

			String vchBatNo = "0001";
			if (LppsUtils.isKeyExist(rootSDO, "VCH_BAT_NO")) {
				vchBatNo = (String) rootSDO.getValue("VCH_BAT_NO");
			}
			req.setValue("pngzphao", vchBatNo); // 凭证批号.默认0001
			req.setValue("pngzxhao", reqDTO.getDeVchNo()); // 凭证序号.

			req.setValue("zhjnzlei", reqDTO.getDeCertTp()); // 证件种类
			req.setValue("zhjhaoma", reqDTO.getDeCertNo()); // 证件号码
			req.setValue("chpxuhao", "1"); // 传票序号 主账号所在的序号
			req.setValue("chpbishu", "2"); // 传票笔数
			req.setValue("pngzsybz", ""); // 凭证使用标志 0--不使用,1--使用,2--付出
			req.setValue("chupriqi", platDate); // 出票日期
			req.setValue("yzhfqzrq", ""); // 原前置日期
			req.setValue("yzhfqzls", ""); // 原前置流水
			req.setValue("yzhfpcho", ""); // 原批次号
			req.setValue("caidanma", ""); // 菜单码
			req.setValue("chanpinm", ""); // 产品码
			req.setValue("pngtaibz", ""); // 平台标志
			req.setValue("ptaijzrq", platDate); // 平台记账日期
			req.setValue("xlzhzhbz", ""); // 新老账号转换标志
			// 对账数据区. 缴费交易送业务编号。清算交易和差错需要上送特殊的字段。(清算送：LPPS_CLR_DEAL加业务号,
			// 差错调账送：LPPS_ERR_DEAL加业务号)
			// 外围系统如果在对账时需要该笔业务的数据，可将相关数据存放在此域。核心系统不做任何处理，只是登记下来，提供对账数据时，原样返回
			if (!StringTool.isNullOrEmpty(reqDTO.getChkData())) {
				req.setValue("duizshju", reqDTO.getChkData());
			} else {
				req.setValue("duizshju", reqDTO.getBusiNo());
			}
			// 控制/解控信息，如不需要，则无需输入.这部分先没写，暂时不用。
			req.setValue("jaoyanms", "1"); // 校验户名模式 0-不校验1-只校验借方 2-只检验贷方 3-借贷方都校验
			req.setValue("shfnbhjf", ""); // 是否允许内部户做为缴费账户 0-否 1-是
			req.setValue("tsjzbzhi", ""); // 特殊记账标志 000-无关 001-超网人行冲账

			String brch = (String) commReq.getValue("jiaoyijg");
			// 付款账号
			String payAcct = reqDTO.getDeAcct();
			// 现金交易
			if (BookDOConst.PAY_TYPE_CASH.equals(reqDTO.getPayTp())) {
				// 现金缴费，记账规则$A+柜员号
				payAcct = "$A" + AppHeadUtil.getTlrNo();
				brch = AppHeadUtil.getBrch();
			}

			// 客户类型赋值, 默认借方为对私。贷方为内部户
			String deAcctTp = "01";
			String crAcctTp = "03";
			if (!StringTool.isNullOrEmpty(reqDTO.getDeAcctTp())) {
				deAcctTp = reqDTO.getDeAcctTp();
			}
			if (!StringTool.isNullOrEmpty(reqDTO.getCrAcctTp())) {
				crAcctTp = reqDTO.getCrAcctTp();
			}

			// 明细数据1- 借方数据赋值
			CompSDO list = (CompSDO) req.getValue("listnm01", 0);
			list.setValue("chpxuhao", "1"); // 传票序号
			// 带减号的特殊账号处理.将账户拆分为两部分，第一部分为账户，第二部分为账户序号
			String deAcctSer = reqDTO.getDeAcctSer();
			if (payAcct != null && payAcct.contains("-")) {
				String[] payArr = payAcct.split("-");
				if (payArr.length == 2) {
					payAcct = payArr[0];
					deAcctSer = payArr[1];
				}
			}
			list.setValue("kehuzhao", payAcct); // 客户账号
			list.setValue("jigouhao", brch); // 记账机构
			// 特殊类型的活期一本通等业务，如果不送子账户序号，核心会报错。查询[客户账号对照表]失败，无对应记录。核心要求子账户序号也送上去
			if (StringTool.isNullOrEmpty(deAcctSer) && !StringTool.isNullOrEmpty(acctSer)) {
				deAcctSer = acctSer;
			}
			list.setValue("zhhaoxuh", deAcctSer); // 子账户序号
//			list.setValue("jiaoyije", reqDTO.getTranAmt()); // 交易金额
			list.setValue("jiaoyije", new BigDecimal(reqDTO.getTranAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)); // 交易金额
			list.setValue("jizhfanx", "D"); // 记账方向
			list.setValue("xianzzbz", reqDTO.getPayTp()); // 现转标志
			list.setValue("zhaiyodm", reqDTO.getSumCode()); // 摘要代码
			list.setValue("beizhuxx", reqDTO.getSumDesc()); // 备注信息
			list.setValue("duifkhzh", reqDTO.getCrAcct()); // 对方客户账户
			list.setValue("duifminc", reqDTO.getCrAcctName()); // 对方户名
			// 对方客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户. 暂时03
//			list.setValue("duifkhlx", "03");
			list.setValue("duifkhlx", crAcctTp);
//			list.setValue("duifjgmc", ""); // 对方金融机构名称
//			list.setValue("duifjglx", ""); // 对方金融机构类型
//			list.setValue("duifjgdm", ""); // 对方金融机构代码
			list.setValue("duifjgmc", reqDTO.getCrOrgName()); // 对方金融机构名称
			list.setValue("duifjglx", reqDTO.getCrOrgTp()); // 对方金融机构类型
			list.setValue("duifjgdm", reqDTO.getCrOrgCode()); // 对方金融机构代码
			list.setValue("shifoudz", "1"); // 否登记对账标志 0-否；1-是
			list.setValue("zikehmin", reqDTO.getDeAcctName()); // 客户名称
			list.setValue("dfzhhxuh", ""); //
			list.setValue("duifxtzh", ""); // 对方负债系统账号

			// 明细数据2 -贷方数据赋值
			list = (CompSDO) req.getValue("listnm01", 1);
			list.setValue("chpxuhao", "2"); // 传票序号
			// 带减号的特殊账号处理.将账户拆分为两部分，第一部分为账户，第二部分为账户序号
			String crAcctSer = reqDTO.getCrAcctSer();
			String payeeAcct = reqDTO.getCrAcct();
			if (payeeAcct != null && payeeAcct.contains("-")) {
				String[] payeeArr = payeeAcct.split("-");
				if (payeeArr.length == 2) {
					payeeAcct = payeeArr[0];
					crAcctSer = payeeArr[1];
				}
			}
//			list.setValue("kehuzhao", reqDTO.getCrAcct()); // 客户账号
			list.setValue("kehuzhao", payeeAcct); // 客户账号
			list.setValue("zhhaoxuh", crAcctSer); // 子账户序号
//			list.setValue("jiaoyije", reqDTO.getTranAmt()); // 交易金额
			list.setValue("jiaoyije", new BigDecimal(reqDTO.getTranAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)); // 交易金额

			list.setValue("jizhfanx", "C"); // 记账方向
			list.setValue("xianzzbz", reqDTO.getPayTp()); // 现转标志
			list.setValue("zhaiyodm", reqDTO.getSumCode()); // 摘要代码
			list.setValue("beizhuxx", reqDTO.getSumDesc()); // 备注信息
			list.setValue("duifkhzh", payAcct); // 对方客户账户
			list.setValue("jigouhao", brch); // 记账机构
			list.setValue("duifminc", reqDTO.getDeAcctName()); // 对方户名
			list.setValue("duifkhlx", deAcctTp); // 对方客户类型 0--同业客户,1--对私客户,2--对公客户,3--内部客户
			list.setValue("duifjgmc", reqDTO.getDeOrgName()); // 对方金融机构名称
			list.setValue("duifjglx", reqDTO.getDeOrgTp()); // 对方金融机构类型
			list.setValue("duifjgdm", reqDTO.getDeOrgCode()); // 对方金融机构代码
			list.setValue("shifoudz", "1"); // 否登记对账标志 0-否；1-是
			list.setValue("zikehmin", reqDTO.getCrAcctName()); // 客户名称
			list.setValue("dfzhhxuh", ""); //
			list.setValue("duifxtzh", ""); // 对方负债系统账号

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);
			resDTO = new FActTranAcctSingleResDTO();
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			resDTO.setAcctBal((double) resOutput.getValue("zhhuyuee"));
			resDTO.setAcctName((String) resOutput.getValue("zhhuzwmc"));
			String openCustBrch = (String) resOutput.getValue("kaihjigo");

			CompSDO resComm = (CompSDO) resRoot.getValue("comm_res");
			// 核心系统账务日期，取jiaoyirq
//			String hostDate = (String) resComm.getValue("kuaijirq");
			String hostDate = (String) resComm.getValue("jiaoyirq");
			String hostSeq = (String) resComm.getValue("jiaoyils");
			String hostTime = (String) resComm.getValue("jiaoyisj");
			resDTO.setHostDate(hostDate);
			resDTO.setHostSeq(hostSeq);
			resDTO.setHostTime(hostTime);
			resDTO.setOpenCustBrch(openCustBrch);
			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

	/**
	 * 冲正服务
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FActTranAcctRvsResDTO callFActTranAcctRvs(FActTranAcctRvsReqDTO reqDTO, String revDate, String revSeq) {
		// 赋值请求报文
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1692";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(revDate, revSeq, svcName, "冲正交易");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");

			req.setValue("picihaoo", ""); // 批次号
			req.setValue("yqzhriqi", reqDTO.getOrigTranDate()); // 原前置日期
			req.setValue("yqzhlshu", reqDTO.getOrigTranSeq()); // 原前置流水
			req.setValue("ypicihao", ""); // 原批次号
			req.setValue("gericzbz", "1"); // 隔日冲账标志,默认不允许。 0--允许1--不允许
			if (!StringTool.isNullOrEmpty(reqDTO.getFlg())) {
				req.setValue("gericzbz", reqDTO.getFlg()); // 隔日冲账标志 0--允许1--不允许
			}
			req.setValue("beiyzd01", ""); // 备用字段01
			req.setValue("caidanma", ""); // 菜单码
			req.setValue("chanpinm", ""); // 产品码
			req.setValue("pngtaibz", ""); // 平台标志
			req.setValue("ptaijzrq", ""); // 平台记账日期

			// 如果冲正的原交易是现金模式，机构和柜员不能使用生活缴费平台的机构和柜员号。
			if (BookDOConst.PAY_TYPE_CASH.equals(reqDTO.getPayTp())) {
				CompSDO commReq = (CompSDO) root.getValue("comm_req");
				commReq.setValue("jiaoyigy", AppHeadUtil.getTlrNo());
				commReq.setValue("jiaoyijg", AppHeadUtil.getBrch());
			}

			try {
				LppsUtils.aipsDtaCall(dtaName, svcName);
			} catch (BaseException bex) {
				String errMsg = bex.getErrorDesc();
				// 如果报错信息包含已冲正，则冲正成功。若原交易不存在，则也代表冲正成功。
				if (!StringTool.isNullOrEmpty(errMsg) && (errMsg.contains("已被冲正")
						|| (errMsg.contains(reqDTO.getOrigTranSeq())) && errMsg.contains("没有对应的交易日志"))) {
					TrcLog.info(PubUtil.getLogFile(), "原交易已被冲正或原交易不存在。errMsg=" + errMsg);
				} else {
					throw bex;
				}
			}

			// 取输出数据对象
			FActTranAcctRvsResDTO resDTO = new FActTranAcctRvsResDTO();

			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

	/**
	 * 调用记账组件-账号信息查询
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FActQryAcctInfoResDTO callFActQryAcctInfo(FActQryAcctInfoReqDTO reqDTO) {
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1671";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "账户信息分类查询");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			TrcLog.info(PubUtil.getLogFile(),"root[%s]",root.toJSON().toString());
			CompSDO sysReq = (CompSDO) root.getValue("sys");
			TrcLog.info(PubUtil.getLogFile(),"sysReq[%s]",sysReq.toJSON().toString());
			CompSDO req = (CompSDO) root.getValue("input");
			String acct = reqDTO.getAcct();
			//如果是组合账户 需要给账户序号进行赋值
			if(acct.contains("-")){
				req.setValue("zhaoxhao", acct.split("-")[1]); // 账户序号  mrenzihu-默认子户标志为1时起作用
				acct = acct.split("-")[0];
			}
			req.setValue("kehuzhao", acct); // 客户账号
			req.setValue("shifouym", "0"); // 验密标志
			req.setValue("khzhxxbz", "1"); // 客户账户信息标志
			req.setValue("khjcxxbz", "1"); // 客户基础信息标志
			req.setValue("hbmdxxbz", "1"); // 黑白名单信息标志
			req.setValue("pngzxxbz", "1"); // 凭证信息标志
			req.setValue("kaxinxbz", "1"); // 卡基本信息标志
			req.setValue("mrenzihu", "1"); // 默认子户标志
			TrcLog.info(PubUtil.getLogFile(),"sysReq[%s]",sysReq.toJSON().toString());
			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			// 取输出数据对象
			FActQryAcctInfoResDTO resDTO = new FActQryAcctInfoResDTO();
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			resDTO.setCustTp((String) resOutput.getValue("kehuleix"));
			resDTO.setCustName((String) resOutput.getValue("kehumich")); // 客户名称
			resDTO.setCustNo((String) resOutput.getValue("kehuhaoo"));// 客户号
			resDTO.setAcctName((String) resOutput.getValue("zhhuzwmc")); // 账户名称
			resDTO.setAcct((String) resOutput.getValue("kehuzhao")); // 账号
			resDTO.setCertNo((String) resOutput.getValue("fkzjhaom")); // 证件号码
			resDTO.setCertTp((String) resOutput.getValue("fkzjzlei")); // 证件种类
			resDTO.setCertValDate((String) resOutput.getValue("zhjsxriq"));
			resDTO.setPhoneNo((String) resOutput.getValue("yidongdh"));// 移动电话
			resDTO.setAcctStat((String) resOutput.getValue("zhhuztai"));// 账户状态
			resDTO.setOpenAcctBrch((String) resOutput.getValue("kaihjigo"));// 开户机构
			resDTO.setOpenAcctDate((String) resOutput.getValue("kaihriqi"));// 开户日期
			resDTO.setBrchName((String) resOutput.getValue("jigouzwm"));
			resDTO.setBlackWhiteFlg((String) resOutput.getValue("heihuibz"));
			resDTO.setChkFlg((String) resOutput.getValue("shenfhec"));

			resDTO.setAcctStat((String) resOutput.getValue("zhhuztai"));
			resDTO.setIntrmAcctStat((String) resOutput.getValue("nbzhztai")); // 内部账户状态
			resDTO.setWdrMeth((String) resOutput.getValue("zhfutojn"));
			resDTO.setAcctTp((String) resOutput.getValue("kehuzhlx")); // 客户账号类型
			resDTO.setVchTp((String) resOutput.getValue("pngzzlei")); //
			resDTO.setVchBatNo((String) resOutput.getValue("pngzphao")); //
			resDTO.setVchNo((String) resOutput.getValue("pngzxhao")); //
			resDTO.setVchStat((String) resOutput.getValue("pngzztai"));
			resDTO.setValDate((String) resOutput.getValue("youxzzrq"));
			resDTO.setStopPayStat((String) resOutput.getValue("zhzsbfbz"));
			resDTO.setStopPayeeStat((String) resOutput.getValue("zhzfbsbz"));
			resDTO.setAcctMode((String) resOutput.getValue("mokuaiii")); // DP--借记账户；TA--内部账户
			resDTO.setIntrmAcctBalProp((String) resOutput.getValue("nbzhyexz")); // 0--借方；1--贷方；2--轧差；3--双方
			resDTO.setIntrmAcctBalTp((String) resOutput.getValue("nbzhyefx"));
			resDTO.setIntrmAcctBal((double) resOutput.getValue("nbzhyuee"));
			resDTO.setIntrmAcctBrch((String) resOutput.getValue("nbzhyyjg"));
			resDTO.setIntrmBushKd((String) resOutput.getValue("nbzhywzl"));
			resDTO.setAcctFrzFlg((String) resOutput.getValue("zhjedjbz"));
			resDTO.setAcctCloFrzFlg((String) resOutput.getValue("zhfbdjbz"));

			List<FActQryAcctInfoResListDTO> lists = new ArrayList<FActQryAcctInfoResListDTO>();
			FieldSDO listSdo = resOutput.getItemList().get("zihuList");
			if (listSdo != null) {
				List<Object> listsSrc = listSdo.get();
				/* 循环处理子账户列表 */
				for (int i = 0; i < listsSrc.size(); i++) {
					FActQryAcctInfoResListDTO listDto = new FActQryAcctInfoResListDTO();
					CompSDO acctList = (CompSDO) listsSrc.get(i);
					listDto.setCustNo((String) acctList.getValue("kehuhaoo"));
					listDto.setAcct((String) acctList.getValue("kehuzhao"));
					listDto.setAcctStat((String) acctList.getValue("zhhuztai"));

					listDto.setAcctSer((String) acctList.getValue("zhhaoxuh"));
					listDto.setAcctName((String) acctList.getValue("zihumich"));
					listDto.setOpenDate((String) acctList.getValue("kaihriqi"));
					listDto.setOpenBrch((String) acctList.getValue("kaihjigo"));
					listDto.setFrzFlg((String) acctList.getValue("kaihdjbz"));
					listDto.setOpenChnl((String) acctList.getValue("kaihuqud"));
					listDto.setOpenTlrNo((String) acctList.getValue("kaihguiy"));
					listDto.setOpenBrchName((String) acctList.getValue("kaihujgm"));
					listDto.setZeroAcctFlg((String) acctList.getValue("lyuekhbz"));
					listDto.setBal((double) acctList.getValue("zhanghye"));
					listDto.setLastDayBal((double) acctList.getValue("shrizhye"));
					listDto.setValBal((double) acctList.getValue("keyongye"));
					listDto.setProdCode((String) acctList.getValue("chapbhao"));
					listDto.setCurr((String) acctList.getValue("huobdaih"));
					lists.add(listDto);
				}
			}
			resDTO.setList(lists);
			return resDTO;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			String errmsg = e.getMessage();
			if (e instanceof BaseException) {
				errmsg = ((BaseException) e).getErrorDesc();
			}
			throw new BaseException("80010011", errmsg);
		}
	}

	/**
	 * 调用记账组件-查询对公代发代扣签约信息
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FActQryAcctSignResDTO callFActQryAcctSign(FActQryAcctSignReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1609";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "查询对公代发代扣签约信息");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			req.setValue("kehuhaoo", reqDTO.getCustNo()); //
			req.setValue("shhjszha", reqDTO.getAcct()); // 商户结算账号
			req.setValue("dlywhaoo", reqDTO.getAgtBusiNo()); // 代理业务号
			req.setValue("qishibis", "0");
			req.setValue("chxunbis", "20"); // 默认20
			req.setValue("qishriqi", reqDTO.getStrDate());
			req.setValue("zhzhriqi", reqDTO.getEndDate());
			req.setValue("kaitonbz", reqDTO.getOpenFlg());
			req.setValue("shoufubz", reqDTO.getDcFlg());
			req.setValue("ywzlbhao", "");

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			// 取输出数据对象
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			FActQryAcctSignResDTO resDTO = new FActQryAcctSignResDTO();

			resDTO.setCustNo((String) resOutput.getValue("kehuhaoo"));
			resDTO.setEntrName((String) resOutput.getValue("danweimc"));

			List<FActQryAcctSignResListDTO> lists = new ArrayList<FActQryAcctSignResListDTO>();
			FieldSDO listSdo = resOutput.getItemList().get("listnm01");
			if (listSdo != null) {
				List<Object> listsSrc = listSdo.get();
				/* 循环处理子账户列表 */
				for (int i = 0; i < listsSrc.size(); i++) {
					FActQryAcctSignResListDTO resList = new FActQryAcctSignResListDTO();
					CompSDO hostList = (CompSDO) listsSrc.get(i);

					resList.setModDate((String) hostList.getValue("weihriqi"));
					resList.setAgtBusiNo((String) hostList.getValue("dlywhaoo"));
					resList.setBrch((String) hostList.getValue("yingyjig"));
					resList.setBusiKdNo((String) hostList.getValue("ywzlbhao"));
					resList.setDcFlg((String) hostList.getValue("shoufubz"));
					resList.setSignKdName((String) hostList.getValue("qyuezlmc"));
					resList.setAcct((String) hostList.getValue("dawezhha"));
					resList.setClrAcct((String) hostList.getValue("shhjszha"));
					resList.setOpenFlg((String) hostList.getValue("kaitonbz"));
					resList.setFeeFlg((String) hostList.getValue("shxufebz"));
					resList.setFeeTp((String) hostList.getValue("shxuflzl"));
					resList.setEntrBusiNo((String) hostList.getValue("danwebho"));
					resList.setEntrBusiName((String) hostList.getValue("danweimc"));
					resList.setFlg((String) hostList.getValue("shifoubz"));
					resList.setInerDirAcctFlg((String) hostList.getValue("sfzdzczh"));
					resList.setInerAcct((String) hostList.getValue("zdzczhao"));
					resList.setCustNo((String) hostList.getValue("kehuhaoo"));
					lists.add(resList);
				}

			}
			resDTO.setLists(lists);
			CompSDO comRes = (CompSDO) resRoot.getValue("comm_res");
			resDTO.setHostDate((String) comRes.getValue("jiaoyirq"));
			return resDTO;
		} catch (Exception e) {
			TrcLog.info(logFile, e.getMessage());
			String errmsg = e.getMessage();
			if (e instanceof BaseException) {
				errmsg = ((BaseException) e).getErrorDesc();
			}
			throw new BaseException("30010011", errmsg);
		}
	}

	/**
	 * 核心对账申请和查询
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FActApplyChkFileResDTO callFActApplyChkFile(FActApplyChkFileReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1694";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "对账申请");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			req.setValue("caozbzhi", reqDTO.getOptTp()); // 操作标志
			req.setValue("weituoho", reqDTO.getHostSeq());// 委托号
			// 因为渠道发起的缴费是透传，所以不能根据渠道号去申请对账文件了，要根据业务种类编号+开始日期+结束日期取申请。
//			req.setValue("qdaoleix", LppsUtils.LPPS_CHNL);// 交易渠道
//			req.setValue("xitongbs", LppsUtils.LPPS_CHNL);// 系统标识号
			req.setValue("jiaoyima", "");// 交易代码
			req.setValue("ywzlbhao", reqDTO.getBusiKdNo());// 业务种类编号
			req.setValue("danwebho", reqDTO.getEntrNo());// 单位编号
			req.setValue("huobdaih", "01");// 货币代号
			req.setValue("chaohubz", "0");// 钞汇标志
			req.setValue("yingyjig", reqDTO.getBrch());// 营业机构
			req.setValue("duizleix", reqDTO.getChkTp());// 对账类型
			req.setValue("qishriqi", reqDTO.getStrDate());// 起始日期
			req.setValue("zhzhriqi", reqDTO.getEndDate());// 终止日期
			req.setValue("duizphao", reqDTO.getBatNo());// 对账批号
			req.setValue("zhaiyodm", reqDTO.getSumcode());// 摘要代码
			req.setValue("liajplbz", reqDTO.getTranTp());// 联机批量标志
			req.setValue("beizhuxx", reqDTO.getRmrk());// 备注信息

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			// 取输出数据对象
			FActApplyChkFileResDTO resDTO = new FActApplyChkFileResDTO();
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			resDTO.setHostSeq((String) resOutput.getValue("weituoho")); // 客户名称
			resDTO.setFileName((String) resOutput.getValue("wenjanmc"));// 对账文件名
			resDTO.setStat((String) resOutput.getValue("weituozt")); // 委托状态

			String hostDate = (String) ElemUtil.get(outElemName + "[0].HOST_1694_PUB_RES[0].comm_res[0].jiaoyirq");
			resDTO.setHostDate(hostDate);
			return resDTO;
		} catch (Exception e) {
			TrcLog.info(logFile, e.getMessage());
			String errmsg = e.getMessage();
			if (e instanceof BaseException) {
				errmsg = ((BaseException) e).getErrorDesc();
			}
			throw new BaseException("30010011", errmsg);
		}
	}

	/**
	 * 交易成功性查询
	 * 
	 * @param factQryTranRsltReqDTO
	 * @return
	 */
	public FActQryTranRsltResDTO callFActQryTranRslt(FActQryTranRsltReqDTO reqDTO) {
		String logFile = PubUtil.getLogFile();
		// 赋值请求报文
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1693";
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "冲正交易");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");

			req.setValue("picihaoo", ""); // 批次号
			req.setValue("yqzhriqi", reqDTO.getOrigReqDate()); // 原前置日期
			req.setValue("yqzhlshu", reqDTO.getOrigReqSeq()); // 原前置流水
			// 取输出数据对象
			FActQryTranRsltResDTO resDTO = new FActQryTranRsltResDTO();

			try {
				LppsUtils.aipsDtaCall(dtaName, svcName);
			} catch (BaseException bex) {
				String errMsg = bex.getErrorDesc();
				TrcLog.info(logFile, "调用核心1693查询异常:" + bex.getMessage());
				// 如果报错信息包含已冲正，则冲正成功。
				if (!StringTool.isNullOrEmpty(errMsg) && errMsg.contains("信息不存在")) {
					TrcLog.info(PubUtil.getLogFile(), "原交易不存在。");
					resDTO.setOrigTranStat("4"); // 把原交易置为失败处理
				} else {
					throw bex;
				}
			}

			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			// 原交易状态
			resDTO.setOrigTranStat((String) resOutput.getValue("jioyztai"));
			resDTO.setHostDate((String) resOutput.getValue("jiaoyirq"));
			resDTO.setHostSeq((String) resOutput.getValue("jioylius"));
			return resDTO;

		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}

	}

	/**
	 * 核心5642综合签约解约
	 * 
	 * @param reqDTO
	 * @return
	 */
	public FActSignUnSignResDTO callFActSignUnSign(FActSignUnSignReqDTO reqDTO) {
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_5642";
		// 取输出数据对象
		FActSignUnSignResDTO resDTO = new FActSignUnSignResDTO();
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "检查签约种类信息");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());

			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			req.setValue("yewuzlbh", reqDTO.getBusiKdNo()); // 业务种类编号
			req.setValue("kehuzhao", reqDTO.getAcctNo()); // 客户账号
			req.setValue("huobdaih", "01"); // 货币代号01--人民币
			req.setValue("chaohubz", "0"); // 钞汇标志0--现钞 1--现汇
			req.setValue("qyueztai", reqDTO.getSignStat()); // 签约状态 1--正常 2--解约
			req.setValue("xianggbh", reqDTO.getRelBusiNo()); // 相关业务编号
			req.setValue("yngyjigo", reqDTO.getBrch()); // 营业机构
			req.setValue("kaitriqi", reqDTO.getOpenDate()); // 开通日期
			req.setValue("kaitguiy", reqDTO.getTlrNo()); // 开通柜员
			req.setValue("jieyuerq", reqDTO.getCloseDate()); // 解约日期
			req.setValue("jieyuegy", reqDTO.getCloseTlr()); // 解约柜员
			req.setValue("beizhuxx", reqDTO.getRmrk()); // 备注信息

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);

			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");

			resDTO.setBusiKdNo((String) resOutput.getValue("yewuzlbh")); // 客户名称
			resDTO.setCustNo((String) resOutput.getValue("kehuzhao"));// 客户号
			resDTO.setSignStat((String) resOutput.getValue("qyueztai")); // 账户名称
			resDTO.setTranDate((String) resOutput.getValue("jiaoyirq")); // 账号
			resDTO.setTranSeq((String) resOutput.getValue("guiylius")); // 证件号码
			return resDTO;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			String errmsg = e.getMessage();
			if (e instanceof BaseException) {
				errmsg = ((BaseException) e).getErrorDesc();
			}
			// 核心已签约或者已解约报错，代表处理成功。
			if ("1".equals(reqDTO.getSignStat()) && errmsg != null && errmsg.contains("账户已存在签约记录")) {
				return resDTO;
			} else if ("3".equals(reqDTO.getSignStat()) && errmsg != null && errmsg.contains("没有查询到正常的签约记录")) {
				return resDTO;
			} else {
				throw e;
			}
		}
	}

	/**
	 * 核心1650记账，多借多贷服务。
	 * 
	 * @param reqDTO
	 * @param platDate
	 * @param platSeq
	 * @return
	 */
	public FActTranAcctSingleResDTO callFActTranAcctMore(FActTranAcctSingleReqDTO reqDTO, String platDate,
			String platSeq) {
		// 赋值请求报文
		String dtaName = "AIPS_XML_CLT";
		String svcName = "HOST_1650";
		// 取输出数据对象
		FActTranAcctSingleResDTO resDTO;
		try {
			LppsUtils.setAipsReqHead(platDate, platSeq, svcName, "通用缴费");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			CompSDO commReq = (CompSDO) root.getValue("comm_req");

			// 业务种类编号, 对账的时候要根据业务种类编号去申请对账文件。
			// ！！！如果有新增业务，根据不同的业务种类编号去对账。！！！
			req.setValue("ywzlbhao", reqDTO.getBusiKdNo());

			// 单位业务编号
			req.setValue("dwywbhao", "");
			req.setValue("xianzzbz", reqDTO.getPayTp()); // 现转标志
			req.setValue("xjinxmdm", reqDTO.getCashCode()); // 现金项目代码, 现金必输
			req.setValue("yanmbzhi", "0"); // 密码校验方式 , 0-不验证密码 1-验查询密码 2-验交易密码
			req.setValue("shfeibzh", ""); // 收费币种
			req.setValue("mimazlei", "00"); // 密码种类 00-不检查密码,11-交易密码,22-电子银行支付密码,33-对公账号密码,44-客户查询密码
			req.setValue("kehuzhlx", ""); // 客户账号类型
			// 支付条件 0--无,1--凭密码,2--凭证件,3--密码+证件,4-密码+验印,5-凭印鉴/签名,9-不校验支付条件
			req.setValue("zhfutojn", "0");
			String acctSer = "";

			// 客户账号,现金缴费不用赋值。
			if (BookDOConst.PAY_TYPE_CASH.equals(reqDTO.getPayTp())) {
				req.setValue("kehuzhao", "");
			} else {
				req.setValue("kehuzhao", reqDTO.getDeAcct());
				// 账户序号，如果渠道送来，使用渠道的，否则默认为0001
				if (LppsUtils.isKeyExist(rootSDO, "ACCT_ID")) {
					acctSer = (String) rootSDO.getValue("ACCT_ID");
				}

				if (StringTool.isNullOrEmpty(acctSer)) {
					acctSer = "0001";
				}
				req.setValue("zhaoxhao", acctSer); // 账号序号 客户账号唯一确定一个负债账号。如果需要就填0001
				// 处理密码
				try {
					String msgClob = ElemUtil.getString("STARRING_REQ[0].LOCAL_HEAD[0].MSG_CLOB");
					if (!StringTool.isNullOrEmpty(msgClob)) {
						// 先解析msgclob
						byte[] decode = Base64.getDecoder().decode(msgClob);
						String msg = new String(decode, "UTF-8");
						JSONObject jsonroot = (JSONObject) JSONObject.parse(msg);
						String pwd = jsonroot.getString("pwd");
						String pwdTp = jsonroot.getString("pwdTp");
						if (!StringTool.isNullOrEmpty(pwdTp)) {
							req.setValue("mimazlei", pwdTp);
						}
						if (!StringTool.isNullOrEmpty(pwd)) {
							req.setValue("jiaoymma", pwd); // 交易密码
							// 密码校验方式 , 0-不验证密码 1-验查询密码 2-验交易密码
							req.setValue("yanmbzhi", "2");
							// 支付条件 0--无,1--凭密码,2--凭证件,3--密码+证件,4-密码+验印,5-凭印鉴/签名,9-不校验支付条件
							req.setValue("zhfutojn", "1");
							ElemUtil.put("AIPS_XML_CLT_REQ[0].CHK_PWD_FLG", "0"); // 0-有密码，1-无密码
						}
					}
				} catch (Exception e) {
					e.printStackTrace(BaseLog.getExpOut());
				}
			}
			req.setValue("huobdaih", "01"); // 货币代码
			req.setValue("chaohubz", "0"); // 钞汇标志 0--钞户
			req.setValue("jiaoyije", reqDTO.getTranAmt()); // 交易金额
			req.setValue("pngzzlei", reqDTO.getDeVchTp()); // 凭证种类.

			String vchBatNo = "0001";
			if (LppsUtils.isKeyExist(rootSDO, "VCH_BAT_NO")) {
				vchBatNo = (String) rootSDO.getValue("VCH_BAT_NO");
			}
			req.setValue("pngzphao", vchBatNo); // 凭证批号.默认0001
			req.setValue("pngzxhao", reqDTO.getDeVchNo()); // 凭证序号.

			req.setValue("zhjnzlei", reqDTO.getDeCertTp()); // 证件种类
			req.setValue("zhjhaoma", reqDTO.getDeCertNo()); // 证件号码
			req.setValue("chpxuhao", "1"); // 传票序号 主账号所在的序号
			req.setValue("pngzsybz", ""); // 凭证使用标志 0--不使用,1--使用,2--付出
			req.setValue("chupriqi", platDate); // 出票日期
			req.setValue("yzhfqzrq", ""); // 原前置日期
			req.setValue("yzhfqzls", ""); // 原前置流水
			req.setValue("yzhfpcho", ""); // 原批次号
			req.setValue("caidanma", ""); // 菜单码
			req.setValue("chanpinm", ""); // 产品码
			req.setValue("pngtaibz", ""); // 平台标志
			req.setValue("ptaijzrq", platDate); // 平台记账日期
			req.setValue("xlzhzhbz", ""); // 新老账号转换标志
			// 对账数据区. 缴费交易送业务编号。清算交易和差错需要上送特殊的字段。(清算送：LPPS_CLR_DEAL加业务号,
			// 差错调账送：LPPS_ERR_DEAL加业务号)
			// 外围系统如果在对账时需要该笔业务的数据，可将相关数据存放在此域。核心系统不做任何处理，只是登记下来，提供对账数据时，原样返回
			if (!StringTool.isNullOrEmpty(reqDTO.getChkData())) {
				req.setValue("duizshju", reqDTO.getChkData());
			} else {
				req.setValue("duizshju", reqDTO.getBusiNo());
			}
			// 控制/解控信息，如不需要，则无需输入.这部分先没写，暂时不用。
			req.setValue("jaoyanms", "1"); // 校验户名模式 0-不校验1-只校验借方 2-只检验贷方 3-借贷方都校验
			req.setValue("shfnbhjf", ""); // 是否允许内部户做为缴费账户 0-否 1-是
			req.setValue("tsjzbzhi", ""); // 特殊记账标志 000-无关 001-超网人行冲账

			String brch = (String) commReq.getValue("jiaoyijg");
			// 付款账号
			String payAcct = reqDTO.getDeAcct();
			// 现金交易
			if (BookDOConst.PAY_TYPE_CASH.equals(reqDTO.getPayTp())) {
				// 现金缴费，记账规则$A+柜员号
				payAcct = "$A" + AppHeadUtil.getTlrNo();
				brch = AppHeadUtil.getBrch();
			}

			// 客户类型赋值, 默认借方为对私。贷方为内部户
			String deAcctTp = "01";
			String crAcctTp = "03";
			if (!StringTool.isNullOrEmpty(reqDTO.getDeAcctTp())) {
				deAcctTp = reqDTO.getDeAcctTp();
			}
			if (!StringTool.isNullOrEmpty(reqDTO.getCrAcctTp())) {
				crAcctTp = reqDTO.getCrAcctTp();
			}

			List<FActTranAcctSingleReqListDTO> reqlists = reqDTO.getList();
			req.setValue("chpbishu", String.valueOf(reqlists.size())); // 传票笔数，要和借贷个数一致。必须是偶数。

			for (int i = 0; i < reqlists.size(); i++) {
				// 明细数据1- 借方数据赋值
				FActTranAcctSingleReqListDTO deList = reqlists.get(i);
				TrcLog.info(deAcctTp, deList.toString());
				CompSDO list = (CompSDO) req.getValue("listnm01", i);
				list.setValue("chpxuhao", String.valueOf(i+1)); // 传票序号
				// 带减号的特殊账号处理.将账户拆分为两部分，第一部分为账户，第二部分为账户序号
				String deAcctSer = "";
				String payAcctList=deList.getAcctNo();
				if (payAcctList != null && payAcctList.contains("-")) {
					String[] payArr = payAcctList.split("-");
					if (payArr.length == 2) {
						payAcctList = payArr[0];
						deAcctSer = payArr[1];
					}
				}
				list.setValue("kehuzhao", payAcctList); // 客户账号
				list.setValue("jigouhao", brch); // 记账机构
				// 特殊类型的活期一本通等业务，如果不送子账户序号，核心会报错。查询[客户账号对照表]失败，无对应记录。核心要求子账户序号也送上去
				if (StringTool.isNullOrEmpty(deAcctSer)) {
					deAcctSer = acctSer;
				}
				list.setValue("zhhaoxuh", deAcctSer); // 子账户序号
				list.setValue("jiaoyije", new BigDecimal(deList.getTranAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)); // 交易金额
				list.setValue("jizhfanx", deList.getDcFlg()); // 记账方向
				list.setValue("xianzzbz", reqDTO.getPayTp()); // 现转标志
				list.setValue("zhaiyodm", reqDTO.getSumCode()); // 摘要代码
				list.setValue("beizhuxx", reqDTO.getSumDesc()); // 备注信息
				list.setValue("duifkhzh", deList.getOppAcctNo()); // 对方客户账户
				list.setValue("duifminc", deList.getOppAcctName()); // 对方户名
				// 对方客户类型 00--同业客户,01--对私客户,02--对公客户,03--内部客户. 暂时03
				list.setValue("duifkhlx", deList.getOppAcctTp());
				list.setValue("duifjgmc", deList.getOppOrgName()); // 对方金融机构名称
				list.setValue("duifjglx", deList.getOppOrgTp()); // 对方金融机构类型
				list.setValue("duifjgdm", deList.getOppOrgCode()); // 对方金融机构代码
				list.setValue("shifoudz", "1"); // 否登记对账标志 0-否；1-是
				list.setValue("zikehmin", deList.getAcctName()); // 客户名称
				list.setValue("dfzhhxuh", ""); 
				list.setValue("duifxtzh", ""); 

				i++;
				// 明细数据2 -贷方数据赋值
				list = (CompSDO) req.getValue("listnm01", i);
				FActTranAcctSingleReqListDTO crList = reqlists.get(i);

				list.setValue("chpxuhao", String.valueOf(i+1)); // 传票序号
				// 带减号的特殊账号处理.将账户拆分为两部分，第一部分为账户，第二部分为账户序号
				String crAcctSer = "";
				String payeeAcct = crList.getAcctNo();
				if (payeeAcct != null && payeeAcct.contains("-")) {
					String[] payeeArr = payeeAcct.split("-");
					if (payeeArr.length == 2) {
						payeeAcct = payeeArr[0];
						crAcctSer = payeeArr[1];
					}
				}
				if (StringTool.isNullOrEmpty(crAcctSer)) {
					crAcctSer = acctSer;
				}
				list.setValue("kehuzhao", payeeAcct); // 客户账号
				list.setValue("zhhaoxuh", crAcctSer); // 子账户序号
				list.setValue("jiaoyije", new BigDecimal(crList.getTranAmt()).setScale(2, BigDecimal.ROUND_HALF_UP)); // 交易金额

				list.setValue("jizhfanx", crList.getDcFlg()); // 记账方向
				list.setValue("xianzzbz", reqDTO.getPayTp()); // 现转标志
				list.setValue("zhaiyodm", reqDTO.getSumCode()); // 摘要代码
				list.setValue("beizhuxx", reqDTO.getSumDesc()); // 备注信息
				list.setValue("duifkhzh", crList.getOppAcctNo()); // 对方客户账户
				list.setValue("jigouhao", brch); // 记账机构
				list.setValue("duifminc", crList.getOppAcctName()); // 对方户名
				list.setValue("duifkhlx", crList.getOppAcctTp()); // 对方客户类型 0--同业客户,1--对私客户,2--对公客户,3--内部客户
				list.setValue("duifjgmc", crList.getOppOrgName()); // 对方金融机构名称
				list.setValue("duifjglx", crList.getOppOrgTp()); // 对方金融机构类型
				list.setValue("duifjgdm", crList.getOppOrgCode()); // 对方金融机构代码
				list.setValue("shifoudz", "1"); // 否登记对账标志 0-否；1-是
				list.setValue("zikehmin", crList.getAcctName()); // 客户名称
				list.setValue("dfzhhxuh", "");
				list.setValue("duifxtzh", ""); 
			}

			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);
			resDTO = new FActTranAcctSingleResDTO();
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");
			resDTO.setAcctBal((double) resOutput.getValue("zhhuyuee"));
			resDTO.setAcctName((String) resOutput.getValue("zhhuzwmc"));
			String openCustBrch = (String) resOutput.getValue("kaihjigo");

			CompSDO resComm = (CompSDO) resRoot.getValue("comm_res");
			// 核心系统账务日期，取jiaoyirq
//			String hostDate = (String) resComm.getValue("kuaijirq");
			String hostDate = (String) resComm.getValue("jiaoyirq");
			String hostSeq = (String) resComm.getValue("jiaoyils");
			String hostTime = (String) resComm.getValue("jiaoyisj");
			resDTO.setHostDate(hostDate);
			resDTO.setHostSeq(hostSeq);
			resDTO.setHostTime(hostTime);
			resDTO.setOpenCustBrch(openCustBrch);
			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

}
