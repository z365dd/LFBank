package com.adtec.starring_abf.busi.mlpp.dto.in;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppPayOnlinePayReqDTO {

	private String tranTp;// 交易类型
	private String payNo;// 缴费号
	private String name;// 名称
	private String addr;// 地址
	private String custNo;// 客户号
	private String openId;//
	private String custName;// 客户名称
	private String month;// 月
	private String ctctPhoneNo;// 联系手机号
	private String payTp;// 支付类型
	private String acct;// 账号
	private String posSeq;//收单流水
	private String tranDate;//交易日期（收单渠道上送)
	private String clrDate;//清算日期收单
	private String acctName;// 账户名称
	private double amt;// 金额
	private double lateFeeAmt;// 滞纳金金额
	private double feeAmt;// 手续费金额
	private double dctAmt;// 优惠金额
	private double totAmt;// 总金额
	private double prctlAmt;// 实际金额
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String msgClob;// 报文CLOB
	private String busiTp;
	private String vchTp;
	private String vchNo;
	private String vchDate;
	private String rmrk1;//存放校园缴费账单编号信息
	private String rmrk2;//存放校园缴费账单序号信息
	private String rmrk3;//


	private String pwd;
	private String pwdTp;
	private String confmFlg; // 确认标识
	private boolean uptFlg; // 特殊字段不是前段上送。主要用于标识此笔流水是否需要更新，用于处理柜面重复流水。
	private String platDate;// 特殊字段不是前段上送。
	private String platSeq;// 特殊字段不是前段上送。

	private List<MLppPayOnlinePayReqDctListDTO> mLppPayOnlinePayReqDctListDTOList = new ArrayList<MLppPayOnlinePayReqDctListDTO>();// 优惠列表

	public MLppPayOnlinePayReqDTO() {
		uptFlg = false;
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		confmFlg = CommUtil.trim((String) body.getValue("CONFM_FLG"));
		tranTp = CommUtil.trim((String) body.getValue("TRAN_TP"));
		if (StringTool.isNullOrEmpty(tranTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "交易类型不能为空");
		}
		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		name = CommUtil.trim((String) body.getValue("NAME"));
		addr = CommUtil.trim((String) body.getValue("ADDR"));

		custNo = CommUtil.trim((String) body.getValue("CUST_NO"));
		openId = CommUtil.trim((String) body.getValue("OPEN_ID"));
		custName = CommUtil.trim((String) body.getValue("CUST_NAME"));
		month = CommUtil.trim((String) body.getValue("MONTH"));
		ctctPhoneNo = CommUtil.trim((String) body.getValue("CTCT_PHONE_NO"));
		payTp = CommUtil.trim((String) body.getValue("PAY_TP"));
		if (StringTool.isNullOrEmpty(payTp)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "支付类型不能为空");
		}
		if (!BookDOConst.PAY_TYPE_CASH.equals(payTp)) {
			if (StringTool.isNullOrEmpty(custNo) && StringTool.isNullOrEmpty(openId)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非现金交易客户号和开户ID不能同时为空");
			}
		} else {
			if (!LppsUtils.GM_CHNL.equals(SysHeadUtil.getChnlNo())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非柜面渠道不能使用现金缴费");
			}
		}

		acct = CommUtil.trim((String) body.getValue("ACCT"));
		if (!LppsUtils.POS_CHNL.equals(SysHeadUtil.getChnlNo()) &&!BookDOConst.PAY_TYPE_CASH.equals(payTp) && StringTool.isNullOrEmpty(acct)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账号不能为空");
		}
		acctName = CommUtil.trim((String) body.getValue("ACCT_NAME"));
		if (!BookDOConst.PAY_TYPE_CASH.equals(payTp) && StringTool.isNullOrEmpty(acctName)
				&& !LppsUtils.YXPT_CHNL.equals(SysHeadUtil.getChnlNo())
				&& !LppsUtils.POS_CHNL.equals(SysHeadUtil.getChnlNo())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "账户名称不能为空");
		}

		if (StringTool.isNullOrEmpty(SysHeadUtil.getChnlSeq())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求流水号不能为空");
		}
		if (StringTool.isNullOrEmpty(SysHeadUtil.getChnlDate())) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "请求日期不能为空");
		}
		if (body.getValue("AMT") != null) {
			amt = (double) body.getValue("AMT");
		}
		if (body.getValue("LATE_FEE_AMT") != null) {
			lateFeeAmt = (double) body.getValue("LATE_FEE_AMT");
		}
		if (body.getValue("FEE_AMT") != null) {
			feeAmt = (double) body.getValue("FEE_AMT");
		}
		if (body.getValue("DCT_AMT") != null) {
			dctAmt = (double) body.getValue("DCT_AMT");
		}
		if (body.getValue("TOT_AMT") != null) {
			totAmt = (double) body.getValue("TOT_AMT");
		}
		if (body.getValue("PRCTL_AMT") != null) {
			prctlAmt = (double) body.getValue("PRCTL_AMT");
		}
		if (new BigDecimal(totAmt).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(BigDecimal.ZERO) <= 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费金额不合法");
		}

		if (new BigDecimal(prctlAmt).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(BigDecimal.ZERO) <= 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "实付金额不合法");
		}

		if (new BigDecimal(dctAmt).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(BigDecimal.ZERO) < 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "优惠金额不合法");
		}

		BigDecimal add = new BigDecimal(prctlAmt).add(new BigDecimal(dctAmt)).setScale(2, BigDecimal.ROUND_HALF_UP);
		if (add.compareTo(new BigDecimal(totAmt).setScale(2, BigDecimal.ROUND_HALF_UP)) != 0) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费金额不等于实付金额与优惠金额总和");
		}

		certTp = CommUtil.trim((String) body.getValue("CERT_TP"));
		certNo = CommUtil.trim((String) body.getValue("CERT_NO"));
		busiTp = CommUtil.trim((String) body.getValue("BUSI_TP"));
		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));

		pwd = CommUtil.trim((String) body.getValue("PWD"));
		pwdTp = CommUtil.trim((String) body.getValue("CHK_PWD_TP"));
		vchTp = CommUtil.trim((String) body.getValue("VCH_TP"));
		vchNo = CommUtil.trim((String) body.getValue("VCH_NO"));
		vchDate = CommUtil.trim((String) body.getValue("VCH_DATE"));

		tranDate  = CommUtil.trim((String) body.getValue("TRAN_DATE"));
		clrDate = CommUtil.trim((String) body.getValue("CLR_DATE"));
		posSeq =  CommUtil.trim((String) body.getValue("POS_SEQ"));
		rmrk1 = CommUtil.trim((String) body.getValue("RMRK1"));
		rmrk2 = CommUtil.trim((String) body.getValue("RMRK2"));
		rmrk3 = CommUtil.trim((String) body.getValue("RMRK3"));

		FieldSDO dctListFieldSDO = body.getItemList().get("DCT_LIST");
		List<Object> listDctList = dctListFieldSDO.get();
		if (listDctList != null) {
			for (int dctList = 0; dctList < listDctList.size(); dctList++) {
				CompSDO dctListCompSDO = (CompSDO) listDctList.get(dctList);
				MLppPayOnlinePayReqDctListDTO mLppPayOnlinePayReqDctListDTO = new MLppPayOnlinePayReqDctListDTO();

				mLppPayOnlinePayReqDctListDTO.setDctId((String) dctListCompSDO.getValue("DCT_ID"));
				mLppPayOnlinePayReqDctListDTO.setDctName((String) dctListCompSDO.getValue("DCT_NAME"));
				mLppPayOnlinePayReqDctListDTO.setDctTp((String) dctListCompSDO.getValue("DCT_TP"));
				mLppPayOnlinePayReqDctListDTO.setDctSubTp((String) dctListCompSDO.getValue("DCT_SUB_TP"));
				mLppPayOnlinePayReqDctListDTO.setDctQta((double) dctListCompSDO.getValue("DCT_QTA"));
				mLppPayOnlinePayReqDctListDTO.setDctAmt((double) dctListCompSDO.getValue("DCT_AMT"));
				mLppPayOnlinePayReqDctListDTOList.add(mLppPayOnlinePayReqDctListDTO);
			}
		}

		// 如果优惠金额大于0，没有优惠列表则报错。
		if (LppsUtils.compareZeroAmt(dctAmt) > 0 && (listDctList == null || listDctList.size() == 0)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "优惠金额大于0，但无优惠列表");
		}

		// 判断联网或者非联网缴费。
		boolean isOnline = ParaBusiBaseDO.isOnline();
		if (isOnline) {
			if (StringTool.isNullOrEmpty(payNo)) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费号不能为空");
			}
			if (StringTool.isNullOrEmpty(name)) {
				String relatSys = ParaBusiBaseDO.getRelatSys();
				//一卡通业务不校验名称
				if(!BookDOConst.BUSI_YKT.equals(relatSys)) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "三方客户名称不能为空");
				}
			}
			if (StringTool.isNullOrEmpty(addr)) {
				String relatSys = ParaBusiBaseDO.getRelatSys();
				//一卡通业务不校验地址
				if(!BookDOConst.BUSI_YKT.equals(relatSys)){
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "地址不能为空");
				}
			}
		}
//		else {
//			if (StringTool.isNullOrEmpty(msgClob)) {
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "非联网缴费扩展域不能为空");
//			}
//		}

	}

	public String getVchTp() {
		return vchTp;
	}

	public void setVchTp(String vchTp) {
		this.vchTp = vchTp;
	}

	public String getVchNo() {
		return vchNo;
	}

	public void setVchNo(String vchNo) {
		this.vchNo = vchNo;
	}

	public String getVchDate() {
		return vchDate;
	}

	public void setVchDate(String vchDate) {
		this.vchDate = vchDate;
	}

	public String getConfmFlg() {
		return confmFlg;
	}

	public void setConfmFlg(String confmFlg) {
		this.confmFlg = confmFlg;
	}

	public String getPlatDate() {
		return platDate;
	}

	public void setPlatDate(String platDate) {
		this.platDate = platDate;
	}

	public String getPlatSeq() {
		return platSeq;
	}

	public void setPlatSeq(String platSeq) {
		this.platSeq = platSeq;
	}

	public boolean isUptFlg() {
		return uptFlg;
	}

	public void setUptFlg(boolean uptFlg) {
		this.uptFlg = uptFlg;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getPwdTp() {
		return pwdTp;
	}

	public void setPwdTp(String pwdTp) {
		this.pwdTp = pwdTp;
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getTranTp() {
		return tranTp;
	}

	public void setTranTp(String tranTp) {
		this.tranTp = tranTp;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCustNo() {
		return custNo;
	}

	public void setCustNo(String custNo) {
		this.custNo = custNo;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getCtctPhoneNo() {
		return ctctPhoneNo;
	}

	public void setCtctPhoneNo(String ctctPhoneNo) {
		this.ctctPhoneNo = ctctPhoneNo;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getAcct() {
		return acct;
	}

	public void setAcct(String acct) {
		this.acct = acct;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public double getLateFeeAmt() {
		return lateFeeAmt;
	}

	public void setLateFeeAmt(double lateFeeAmt) {
		this.lateFeeAmt = lateFeeAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public double getPrctlAmt() {
		return prctlAmt;
	}

	public void setPrctlAmt(double prctlAmt) {
		this.prctlAmt = prctlAmt;
	}

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getRmrk1() {
		return rmrk1;
	}

	public void setRmrk1(String rmrk1) {
		this.rmrk1 = rmrk1;
	}

	public String getRmrk2() {
		return rmrk2;
	}

	public void setRmrk2(String rmrk2) {
		this.rmrk2 = rmrk2;
	}

	public String getRmrk3() {
		return rmrk3;
	}

	public void setRmrk3(String rmrk3) {
		this.rmrk3 = rmrk3;
	}

	public List<MLppPayOnlinePayReqDctListDTO> getMLppPayOnlinePayReqDctListDTOList() {
		return mLppPayOnlinePayReqDctListDTOList;
	}

	public String getOpenId() {
		return openId;
	}

	public void setOpenId(String openId) {
		this.openId = openId;
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public String getPosSeq() {
		return posSeq;
	}

	public void setPosSeq(String posSeq) {
		this.posSeq = posSeq;
	}

	public String getTranDate() {
		return tranDate;
	}

	public void setTranDate(String tranDate) {
		this.tranDate = tranDate;
	}
}
