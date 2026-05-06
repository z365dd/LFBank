package com.adtec.starring_abf.busi.mlpp.pub.offline.entify;

import java.util.Map;

import com.adtec.starring.util.DateTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/*
 * 系统名称: 金融交易云
 * 类名称  : OfflineDtlDO
 * 功能说明: 脱机缴费明细表
 */
public class OfflineDtlDO {

	public static final String TABLE_NAME = "T_MLPP_OFFLINE_DTL";
	public static final String STAT_WAIT_PAY = "00"; // 待缴费
	public static final String STAT_PAY_SUCC = "01"; // 缴费成功
	public static final String STAT_DOING = "02"; // 缴费异常
	public static final String STAT_RTN_ALL = "03"; // 已退费
	public static final long MAX_FILE_NUM = 1000000;

	public static final String OPER_STAT_DEFAULT = "00";
	public static final String OPER_STAT_CODE = "01"; // 线下扫码
	public static final String OPER_STAT_CASH = "02"; // 线下现金
	public static final String OPER_STAT_ERR_ADD = "04"; // 差错补录
	public static final String STAT_LOCK = "99";//订单处理中

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String busiTp;// 业务类型
	private String crtDate;// 创建日期
	private String projName;// 收费名称
	private String projTp;
	private long subSer;// 子序号
	private String oweMonth;// 账单周期
	private String stat;// 状态
	private String operStat;// 状态
	private String platDate;// 平台日期
	private String platSeq;// 平台流水
	private String chnlNo;// 渠道号
	private String payNo;// 缴费号
	private String name;// 名称
	private String phoneNo;// 手机号码
	private String addr;// 地址
	private String community;// 小区名称
	private String buidNo;// 楼号
	private String unitNo;// 单元编号
	private String roomNo;// 房间编号
	private double totArea;// 总面积
	private double unitPrice;// 单价
	private long useNum;// 使用数量
	private String certTp;// 证件类型
	private String certNo;// 证件号码
	private String stuId;// 学号
	private String stuClass;// 班级
	private String college;// 学院
	private String school;// 学校
	private String major;// 专业
	private String grade;// 年级
	private String enrollYear;// 入学年度
	private double totAmt;// 总金额
	private double dctAmt;// 优惠金额
	private double dctQta;// 优惠额度
	private double prctlAmt;// 实际金额
	private double feeAmt;// 手续费金额
	private double lateFeeAmt;// 滞纳金金额
	private String carNo;// 车牌号
	private double rfndAmt;// 退款金额
	private String rfndDate;// 退款日期
	private String rfndPlatSeq;// 退款平台流水
	private String tlrNo;// 柜员号
	private String brch;// 机构
	private String clrDate;// 清算日期
	private String clrFlg;// 清算标志
	private String lockStat;// 锁定状态
	private long procNum;// 处理数量
	private String lastUptTime;// 最后更新时间
	private String retCode;// 返回代码
	private String retMsg;// 返回信息
	private String fileName;// 文件名
	private String strDate;// 文件名
	private String endDate;// 文件名
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private String dac;// DAC
	private String payTp;//缴费方式
	private String othPhoneNo;//备用手机号

	/*
	 * 初始化
	 */
	public OfflineDtlDO() {

		busiNo = "";
		busiName = "";
		busiTp = "";
		crtDate = "";
		projName = "";
		projTp = "";
		subSer = 0;
		oweMonth = "";
		stat = "";
		stat = "";
		platDate = "";
		platSeq = "";
		chnlNo = "";
		payNo = "";
		name = "";
		phoneNo = "";
		addr = "";
		community = "";
		buidNo = "";
		unitNo = "";
		roomNo = "";
		totArea = 0.00;
		unitPrice = 0.00;
		useNum = 0;
		certTp = "";
		certNo = "";
		stuId = "";
		stuClass = "";
		college = "";
		school = "";
		major = "";
		grade = "";
		enrollYear = "";
		totAmt = 0.00;
		dctAmt = 0.00;
		dctQta = 0.00;
		prctlAmt = 0.00;
		feeAmt = 0.00;
		lateFeeAmt = 0.00;
		carNo = "";
		rfndAmt = 0.00;
		rfndDate = "";
		rfndPlatSeq = "";
		tlrNo = "";
		brch = "";
		clrDate = "";
		clrFlg = "";
		lockStat = "";
		procNum = 0;
		lastUptTime = "";
		retCode = "";
		retMsg = "";
		shortRmrk = "";
		strDate = "";
		endDate = "";
		midRmrk = "";
		longRmrk = "";
		dac = "";
		payTp = "";
		othPhoneNo = "";
	}

	/*
	 * 从数据对象构造实例
	 */
	public OfflineDtlDO(int idx) {
		busiNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NO");
		busiName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_NAME");
		busiTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUSI_TP");
		crtDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CRT_DATE");
		projName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_NAME");
		projTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PROJ_TP");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].SUB_SER")) {
			subSer = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].SUB_SER");
		}
		oweMonth = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OWE_MONTH");
		stat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STAT");
		operStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OPER_STAT");
		platDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_DATE");
		platSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PLAT_SEQ");
		chnlNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CHNL_NO");
		payNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_NO");
		payTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PAY_TP");
		name = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].NAME");
		phoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].PHONE_NO");
		othPhoneNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].OTH_PHONE_NO");
		addr = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ADDR");
		community = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].COMMUNITY");
		buidNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BUID_NO");
		unitNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].UNIT_NO");
		roomNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ROOM_NO");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AREA")) {
			totArea = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AREA");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].UNIT_PRICE")) {
			unitPrice = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].UNIT_PRICE");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].USE_NUM")) {
			useNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].USE_NUM");
		}
		certTp = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_TP");
		certNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CERT_NO");
		stuId = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STU_ID");
		stuClass = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STU_CLASS");
		college = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].COLLEGE");
		school = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SCHOOL");
		major = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MAJOR");
		grade = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].GRADE");
		enrollYear = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].ENROLL_YEAR");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT")) {
			totAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].TOT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT")) {
			dctAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_QTA")) {
			dctQta = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].DCT_QTA");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT")) {
			prctlAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].PRCTL_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT")) {
			feeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].FEE_AMT");
		}
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].LATE_FEE_AMT")) {
			lateFeeAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].LATE_FEE_AMT");
		}
		carNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CAR_NO");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT")) {
			rfndAmt = (double) ElemUtil.get(TABLE_NAME + "[" + idx + "].RFND_AMT");
		}
		rfndDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RFND_DATE");
		rfndPlatSeq = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RFND_PLAT_SEQ");
		tlrNo = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].TLR_NO");
		brch = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].BRCH");
		clrDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_DATE");
		clrFlg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].CLR_FLG");
		lockStat = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LOCK_STAT");
		if (null != ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM")) {
			procNum = (long) ElemUtil.get(TABLE_NAME + "[" + idx + "].PROC_NUM");
		}
		lastUptTime = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME");
		retCode = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_CODE");
		retMsg = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].RET_MSG");
		fileName = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].FILE_NAME");
		shortRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].SHORT_RMRK");
		midRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].MID_RMRK");
		strDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].STR_DATE");
		endDate = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].END_DATE");
		longRmrk = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].LONG_RMRK");
		dac = (String) ElemUtil.trimElem(TABLE_NAME + "[" + idx + "].DAC");
	}

	/*
	 * 从map构造实例
	 */
	public OfflineDtlDO(Map<String, Object> map) {
		busiNo = (String) map.get("BUSI_NO");
		busiName = (String) map.get("BUSI_NAME");
		busiTp = (String) map.get("BUSI_TP");
		crtDate = (String) map.get("CRT_DATE");
		projName = (String) map.get("PROJ_NAME");
		projTp = (String) map.get("PROJ_TP");
		if (map.get("SUB_SER") != null) {
			subSer = Long.parseLong(map.get("SUB_SER").toString());
		}
		oweMonth = (String) map.get("OWE_MONTH");
		stat = (String) map.get("STAT");
		operStat = (String) map.get("OPER_STAT");
		platDate = (String) map.get("PLAT_DATE");
		platSeq = (String) map.get("PLAT_SEQ");
		chnlNo = (String) map.get("CHNL_NO");
		payNo = (String) map.get("PAY_NO");
		payTp = (String) map.get("PAY_TP");
		name = (String) map.get("NAME");
		phoneNo = (String) map.get("PHONE_NO");
		othPhoneNo = (String) map.get("OTH_PHONE_NO");
		addr = (String) map.get("ADDR");
		community = (String) map.get("COMMUNITY");
		buidNo = (String) map.get("BUID_NO");
		unitNo = (String) map.get("UNIT_NO");
		roomNo = (String) map.get("ROOM_NO");
		if (map.get("TOT_AREA") != null) {
			totArea = Double.parseDouble(map.get("TOT_AREA").toString());
		}
		if (map.get("UNIT_PRICE") != null) {
			unitPrice = Double.parseDouble(map.get("UNIT_PRICE").toString());
		}
		if (map.get("USE_NUM") != null) {
			useNum = Long.parseLong(map.get("USE_NUM").toString());
		}
		certTp = (String) map.get("CERT_TP");
		certNo = (String) map.get("CERT_NO");
		stuId = (String) map.get("STU_ID");
		stuClass = (String) map.get("STU_CLASS");
		college = (String) map.get("COLLEGE");
		school = (String) map.get("SCHOOL");
		major = (String) map.get("MAJOR");
		grade = (String) map.get("GRADE");
		enrollYear = (String) map.get("ENROLL_YEAR");
		if (map.get("TOT_AMT") != null) {
			totAmt = Double.parseDouble(map.get("TOT_AMT").toString());
		}
		if (map.get("DCT_AMT") != null) {
			dctAmt = Double.parseDouble(map.get("DCT_AMT").toString());
		}
		if (map.get("DCT_QTA") != null) {
			dctQta = Double.parseDouble(map.get("DCT_QTA").toString());
		}
		if (map.get("PRCTL_AMT") != null) {
			prctlAmt = Double.parseDouble(map.get("PRCTL_AMT").toString());
		}
		if (map.get("FEE_AMT") != null) {
			feeAmt = Double.parseDouble(map.get("FEE_AMT").toString());
		}
		if (map.get("LATE_FEE_AMT") != null) {
			lateFeeAmt = Double.parseDouble(map.get("LATE_FEE_AMT").toString());
		}
		carNo = (String) map.get("CAR_NO");
		if (map.get("RFND_AMT") != null) {
			rfndAmt = Double.parseDouble(map.get("RFND_AMT").toString());
		}
		rfndDate = (String) map.get("RFND_DATE");
		rfndPlatSeq = (String) map.get("RFND_PLAT_SEQ");
		tlrNo = (String) map.get("TLR_NO");
		brch = (String) map.get("BRCH");
		clrDate = (String) map.get("CLR_DATE");
		clrFlg = (String) map.get("CLR_FLG");
		lockStat = (String) map.get("LOCK_STAT");
		if (map.get("PROC_NUM") != null) {
			procNum = Long.parseLong(map.get("PROC_NUM").toString());
		}
		lastUptTime = (String) map.get("LAST_UPT_TIME");
		retCode = (String) map.get("RET_CODE");
		retMsg = (String) map.get("RET_MSG");
		fileName = (String) map.get("FILE_NAME");
		strDate = (String) map.get("STR_DATE");
		endDate = (String) map.get("END_DATE");
		shortRmrk = (String) map.get("SHORT_RMRK");
		midRmrk = (String) map.get("MID_RMRK");
		longRmrk = (String) map.get("LONG_RMRK");
		dac = (String) map.get("DAC");
	}

	/*
	 * 从实例导出到数据对象
	 */
	public void toDataPool(int idx) {
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NO", CommUtil.trim(busiNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_NAME", CommUtil.trim(busiName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUSI_TP", CommUtil.trim(busiTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CRT_DATE", CommUtil.trim(crtDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_NAME", CommUtil.trim(projName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROJ_TP", CommUtil.trim(projTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SUB_SER", subSer);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OWE_MONTH", CommUtil.trim(oweMonth));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STAT", CommUtil.trim(stat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OPER_STAT", CommUtil.trim(operStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_DATE", CommUtil.trim(platDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PLAT_SEQ", CommUtil.trim(platSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CHNL_NO", CommUtil.trim(chnlNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_NO", CommUtil.trim(payNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PAY_TP", CommUtil.trim(payTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].NAME", CommUtil.trim(name));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PHONE_NO", CommUtil.trim(phoneNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].OTH_PHONE_NO", CommUtil.trim(othPhoneNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ADDR", CommUtil.trim(addr));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].COMMUNITY", CommUtil.trim(community));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BUID_NO", CommUtil.trim(buidNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].UNIT_NO", CommUtil.trim(unitNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ROOM_NO", CommUtil.trim(roomNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AREA", totArea);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].UNIT_PRICE", unitPrice);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].USE_NUM", useNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_TP", CommUtil.trim(certTp));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CERT_NO", CommUtil.trim(certNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STU_ID", CommUtil.trim(stuId));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STU_CLASS", CommUtil.trim(stuClass));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].COLLEGE", CommUtil.trim(college));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SCHOOL", CommUtil.trim(school));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MAJOR", CommUtil.trim(major));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].GRADE", CommUtil.trim(grade));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].ENROLL_YEAR", CommUtil.trim(enrollYear));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TOT_AMT", totAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_AMT", dctAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DCT_QTA", dctQta);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PRCTL_AMT", prctlAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FEE_AMT", feeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LATE_FEE_AMT", lateFeeAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CAR_NO", CommUtil.trim(carNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_AMT", rfndAmt);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_DATE", CommUtil.trim(rfndDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RFND_PLAT_SEQ", CommUtil.trim(rfndPlatSeq));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].TLR_NO", CommUtil.trim(tlrNo));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].BRCH", CommUtil.trim(brch));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_DATE", CommUtil.trim(clrDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].CLR_FLG", CommUtil.trim(clrFlg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LOCK_STAT", CommUtil.trim(lockStat));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].PROC_NUM", procNum);
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LAST_UPT_TIME", DateTool.getNowDateByFmt("yyyyMMddHHmmss"));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_CODE", CommUtil.trim(retCode));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].RET_MSG", CommUtil.trim(retMsg));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].FILE_NAME", CommUtil.trim(fileName));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].SHORT_RMRK", CommUtil.trim(shortRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].MID_RMRK", CommUtil.trim(midRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].LONG_RMRK", CommUtil.trim(longRmrk));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].DAC", CommUtil.trim(dac));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].STR_DATE", CommUtil.trim(strDate));
		ElemUtil.put(TABLE_NAME + "[" + idx + "].END_DATE", CommUtil.trim(endDate));
	}

	public String getOperStat() {
		return operStat;
	}

	public void setOperStat(String operStat) {
		this.operStat = operStat;
	}

	public String getProjTp() {
		return projTp;
	}

	public void setProjTp(String projTp) {
		this.projTp = projTp;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getBusiName() {
		return busiName;
	}

	public void setBusiName(String busiName) {
		this.busiName = busiName;
	}

	public String getBusiTp() {
		return busiTp;
	}

	public void setBusiTp(String busiTp) {
		this.busiTp = busiTp;
	}

	public String getCrtDate() {
		return crtDate;
	}

	public void setCrtDate(String crtDate) {
		this.crtDate = crtDate;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public long getSubSer() {
		return subSer;
	}

	public void setSubSer(long subSer) {
		this.subSer = subSer;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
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

	public String getChnlNo() {
		return chnlNo;
	}

	public void setChnlNo(String chnlNo) {
		this.chnlNo = chnlNo;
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

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCommunity() {
		return community;
	}

	public void setCommunity(String community) {
		this.community = community;
	}

	public String getBuidNo() {
		return buidNo;
	}

	public void setBuidNo(String buidNo) {
		this.buidNo = buidNo;
	}

	public String getUnitNo() {
		return unitNo;
	}

	public void setUnitNo(String unitNo) {
		this.unitNo = unitNo;
	}

	public String getRoomNo() {
		return roomNo;
	}

	public void setRoomNo(String roomNo) {
		this.roomNo = roomNo;
	}

	public double getTotArea() {
		return totArea;
	}

	public void setTotArea(double totArea) {
		this.totArea = totArea;
	}

	public double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public long getUseNum() {
		return useNum;
	}

	public void setUseNum(long useNum) {
		this.useNum = useNum;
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

	public String getStuId() {
		return stuId;
	}

	public void setStuId(String stuId) {
		this.stuId = stuId;
	}

	public String getStuClass() {
		return stuClass;
	}

	public void setStuClass(String stuClass) {
		this.stuClass = stuClass;
	}

	public String getCollege() {
		return college;
	}

	public void setCollege(String college) {
		this.college = college;
	}

	public String getSchool() {
		return school;
	}

	public void setSchool(String school) {
		this.school = school;
	}

	public String getMajor() {
		return major;
	}

	public void setMajor(String major) {
		this.major = major;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public String getEnrollYear() {
		return enrollYear;
	}

	public void setEnrollYear(String enrollYear) {
		this.enrollYear = enrollYear;
	}

	public double getTotAmt() {
		return totAmt;
	}

	public void setTotAmt(double totAmt) {
		this.totAmt = totAmt;
	}

	public double getDctAmt() {
		return dctAmt;
	}

	public void setDctAmt(double dctAmt) {
		this.dctAmt = dctAmt;
	}

	public double getDctQta() {
		return dctQta;
	}

	public void setDctQta(double dctQta) {
		this.dctQta = dctQta;
	}

	public double getPrctlAmt() {
		return prctlAmt;
	}

	public void setPrctlAmt(double prctlAmt) {
		this.prctlAmt = prctlAmt;
	}

	public double getFeeAmt() {
		return feeAmt;
	}

	public void setFeeAmt(double feeAmt) {
		this.feeAmt = feeAmt;
	}

	public double getLateFeeAmt() {
		return lateFeeAmt;
	}

	public void setLateFeeAmt(double lateFeeAmt) {
		this.lateFeeAmt = lateFeeAmt;
	}

	public String getCarNo() {
		return carNo;
	}

	public void setCarNo(String carNo) {
		this.carNo = carNo;
	}

	public double getRfndAmt() {
		return rfndAmt;
	}

	public void setRfndAmt(double rfndAmt) {
		this.rfndAmt = rfndAmt;
	}

	public String getRfndDate() {
		return rfndDate;
	}

	public void setRfndDate(String rfndDate) {
		this.rfndDate = rfndDate;
	}

	public String getRfndPlatSeq() {
		return rfndPlatSeq;
	}

	public void setRfndPlatSeq(String rfndPlatSeq) {
		this.rfndPlatSeq = rfndPlatSeq;
	}

	public String getTlrNo() {
		return tlrNo;
	}

	public void setTlrNo(String tlrNo) {
		this.tlrNo = tlrNo;
	}

	public String getBrch() {
		return brch;
	}

	public void setBrch(String brch) {
		this.brch = brch;
	}

	public String getClrDate() {
		return clrDate;
	}

	public void setClrDate(String clrDate) {
		this.clrDate = clrDate;
	}

	public String getClrFlg() {
		return clrFlg;
	}

	public void setClrFlg(String clrFlg) {
		this.clrFlg = clrFlg;
	}

	public String getLockStat() {
		return lockStat;
	}

	public void setLockStat(String lockStat) {
		this.lockStat = lockStat;
	}

	public long getProcNum() {
		return procNum;
	}

	public void setProcNum(long procNum) {
		this.procNum = procNum;
	}

	public String getLastUptTime() {
		return lastUptTime;
	}

	public void setLastUptTime(String lastUptTime) {
		this.lastUptTime = lastUptTime;
	}

	public String getRetCode() {
		return retCode;
	}

	public void setRetCode(String retCode) {
		this.retCode = retCode;
	}

	public String getRetMsg() {
		return retMsg;
	}

	public void setRetMsg(String retMsg) {
		this.retMsg = retMsg;
	}

	public String getShortRmrk() {
		return shortRmrk;
	}

	public void setShortRmrk(String shortRmrk) {
		this.shortRmrk = shortRmrk;
	}

	public String getMidRmrk() {
		return midRmrk;
	}

	public void setMidRmrk(String midRmrk) {
		this.midRmrk = midRmrk;
	}

	public String getLongRmrk() {
		return longRmrk;
	}

	public void setLongRmrk(String longRmrk) {
		this.longRmrk = longRmrk;
	}

	public String getDac() {
		return dac;
	}

	public void setDac(String dac) {
		this.dac = dac;
	}

	public String getStrDate() {
		return strDate;
	}

	public void setStrDate(String strDate) {
		this.strDate = strDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getPayTp() {
		return payTp;
	}

	public void setPayTp(String payTp) {
		this.payTp = payTp;
	}

	public String getOthPhoneNo() {
		return othPhoneNo;
	}

	public void setOthPhoneNo(String othPhoneNo) {
		this.othPhoneNo = othPhoneNo;
	}

	@Override
	public String toString() {
		return "OfflineDtlDO [busiNo=" + busiNo + ", busiName=" + busiName + ", busiTp=" + busiTp + ", crtDate="
				+ crtDate + ", projName=" + projName + ", projTp=" + projTp + ", subSer=" + subSer + ", oweMonth="
				+ oweMonth + ", stat=" + stat + ", operStat=" + operStat + ", platDate=" + platDate + ", platSeq="
				+ platSeq + ", chnlNo=" + chnlNo + ", payNo=" + payNo +  ", payTp=" + payTp +", name=" + name + ", phoneNo=" + phoneNo
				+ ", othPhoneNo=" + othPhoneNo + ", addr=" + addr + ", community=" + community + ", buidNo=" + buidNo + ", unitNo=" + unitNo
				+ ", roomNo=" + roomNo + ", totArea=" + totArea + ", unitPrice=" + unitPrice + ", useNum=" + useNum
				+ ", certTp=" + certTp + ", certNo=" + certNo + ", stuId=" + stuId + ", stuClass=" + stuClass
				+ ", college=" + college + ", school=" + school + ", major=" + major + ", grade=" + grade
				+ ", enrollYear=" + enrollYear + ", totAmt=" + totAmt + ", dctAmt=" + dctAmt + ", dctQta=" + dctQta
				+ ", prctlAmt=" + prctlAmt + ", feeAmt=" + feeAmt + ", lateFeeAmt=" + lateFeeAmt + ", carNo=" + carNo
				+ ", rfndAmt=" + rfndAmt + ", rfndDate=" + rfndDate + ", rfndPlatSeq=" + rfndPlatSeq + ", tlrNo="
				+ tlrNo + ", brch=" + brch + ", clrDate=" + clrDate + ", clrFlg=" + clrFlg + ", lockStat=" + lockStat
				+ ", procNum=" + procNum + ", lastUptTime=" + lastUptTime + ", retCode=" + retCode + ", retMsg="
				+ retMsg + ", fileName=" + fileName + ", strDate=" + strDate +", endDate=" + endDate +", shortRmrk=" +
				shortRmrk + ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", dac=" + dac + "]";
	}
}
