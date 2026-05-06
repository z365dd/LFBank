package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import org.apache.commons.lang3.StringUtils;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflinePayDtlQryReqDTO {

	private String busiNo;// 业务编号
	private String projName;// 项目名称
	private String name;// 名称
	private String phoneNo;// 手机号码
	private String stat;// 缴费状态
	private String payNo;// 缴费号
	private String certNo;// 证件号码
	private String oweMonth;// 欠费月份
	private String stuId;// 学号
	private String strDate;// 开始日期
	private String endDate;// 结束日期
	private String stuClass;// 班级
	private String college;// 学院
	private String school;// 学校
	private String major;// 专业
	private String grade;// 年级
	private String enrollYear;// 入学年度
	private String addr;// 地址
	private String carNo;// 车牌号
	private String shortRmrk;// 短备注
	private String midRmrk;// 中备注
	private String longRmrk;// 长备注
	private double totAmt;// 缴费金额
	private String certTp;
	private String projTp;// 项目类型
	private long subSer;
	private double dctAmt;//优惠金额
	private String operStat;//操作状态

	public MLppOfflinePayDtlQryReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		projName = CommUtil.trim((String) body.getValue("PROJ_NAME"));
		projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));
		name = CommUtil.trim((String) body.getValue("NAME"));
		phoneNo = CommUtil.trim((String) body.getValue("PHONE_NO"));
		stat = CommUtil.trim((String) body.getValue("STAT"));
		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));
		certNo = CommUtil.trim((String) body.getValue("CERT_NO"));
		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
		stuId = CommUtil.trim((String) body.getValue("STU_ID"));
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));
		stuClass = CommUtil.trim((String) body.getValue("STU_CLASS"));
		college = CommUtil.trim((String) body.getValue("COLLEGE"));
		school = CommUtil.trim((String) body.getValue("SCHOOL"));
		major = CommUtil.trim((String) body.getValue("MAJOR"));
		grade = CommUtil.trim((String) body.getValue("GRADE"));
		enrollYear = CommUtil.trim((String) body.getValue("ENROLL_YEAR"));
		addr = CommUtil.trim((String) body.getValue("ADDR"));
		carNo = CommUtil.trim((String) body.getValue("CAR_NO"));
		shortRmrk = CommUtil.trim((String) body.getValue("SHORT_RMRK"));
		midRmrk = CommUtil.trim((String) body.getValue("MID_RMRK"));
		longRmrk = CommUtil.trim((String) body.getValue("LONG_RMRK"));

		// 备注字段存储扩展域， 分隔符是,$
		if (!StringTool.isNullOrEmpty(shortRmrk)) {
			setDynVal(shortRmrk);
		}
		if (!StringTool.isNullOrEmpty(midRmrk)) {
			setDynVal(midRmrk);
		}
		if (!StringTool.isNullOrEmpty(longRmrk)) {
			setDynVal(longRmrk);
		}
	}

	public void setDynVal(String rmrk) {
		String[] arr = rmrk.split(",\\$", 2);
		if (arr.length == 2) {
			String key = arr[0].trim();
			String val = arr[1].trim();
			if ("STU_CLASS".equals(key)) {
				this.stuClass = val;
			} else if ("COLLEGE".equals(key)) {
				this.college = val;
			} else if ("SCHOOL".equals(key)) {
				this.school = val;
			} else if ("MAJOR".equals(key)) {
				this.major = val;
			} else if ("GRADE".equals(key)) {
				this.grade = val;
			} else if ("ENROLL_YEAR".equals(key)) {
				this.enrollYear = val;
			} else if ("ADDR".equals(key)) {
				this.addr = val;
			} else if ("CAR_NO".equals(key)) {
				this.carNo = val;
			} else if ("STU_ID".equals(key)) {
				this.stuId = val;
			} else if ("TOT_AMT".equals(key)) {
				String tmpStr = val.replace(".", "");
				if (!StringUtils.isNumeric(tmpStr)) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "金额字段输入数据不合法");
				}
				this.totAmt = Double.parseDouble(val);
			} else if ("CERT_NO".equals(key)) {
				this.certNo = val;
			} else if ("DCT_AMT".equals(key)) {
				String tmpStr = val.replace(".", "");
				if (!StringUtils.isNumeric(tmpStr)) {
					throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "金额字段输入数据不合法");
				}
				this.dctAmt = Double.parseDouble(val);
			} else if ("CERT_TP".equals(key)) {
				this.certTp = val;
			} else if ("PROJ_TP".equals(key)) {
				this.projTp = val;
			} else if ("SUB_SER".equals(key)) {
				if (!StringTool.isNullOrEmpty(val)) {
					if (!StringUtils.isNumeric(val)) {
						throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "序号字段输入数据不合法");
					}
					this.subSer = Long.parseLong(val);
				} else {
					this.subSer = 0;
				}
			}
		}
	}

	public long getSubSer() {
		return subSer;
	}

	public void setSubSer(long subSer) {
		this.subSer = subSer;
	}

	public String getProjTp() {
		return projTp;
	}

	public void setProjTp(String projTp) {
		this.projTp = projTp;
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

	public String getCertTp() {
		return certTp;
	}

	public void setCertTp(String certTp) {
		this.certTp = certTp;
	}

	public String getBusiNo() {
		return busiNo;
	}

	public void setBusiNo(String busiNo) {
		this.busiNo = busiNo;
	}

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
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

	public String getStat() {
		return stat;
	}

	public void setStat(String stat) {
		this.stat = stat;
	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getCertNo() {
		return certNo;
	}

	public void setCertNo(String certNo) {
		this.certNo = certNo;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public String getStuId() {
		return stuId;
	}

	public void setStuId(String stuId) {
		this.stuId = stuId;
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

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getCarNo() {
		return carNo;
	}

	public void setCarNo(String carNo) {
		this.carNo = carNo;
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

	@Override
	public String toString() {
		return "MLppOfflinePayDtlQryReqDTO [busiNo=" + busiNo + ", projName=" + projName + ", name=" + name
				+ ", phoneNo=" + phoneNo + ", stat=" + stat + ", payNo=" + payNo + ", certNo=" + certNo + ", oweMonth="
				+ oweMonth + ", stuId=" + stuId + ", strDate=" + strDate + ", endDate=" + endDate + ", stuClass="
				+ stuClass + ", college=" + college + ", school=" + school + ", major=" + major + ", grade=" + grade
				+ ", enrollYear=" + enrollYear + ", addr=" + addr + ", carNo=" + carNo + ", shortRmrk=" + shortRmrk
				+ ", midRmrk=" + midRmrk + ", longRmrk=" + longRmrk + ", totAmt=" + totAmt + ", certTp=" + certTp +  ", dctAmt=" + dctAmt +  "]";
	}

}
