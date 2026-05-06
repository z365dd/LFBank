package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineProjDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppPayQryTrdLoanReqDTO {

	private String payNo;// 缴费号
	private String month;// 月
	private String stuId;//学号
	private String name;//名称
	private String stuClass;//班级
	private String oweMonth;//欠费年月
	private String projTp;//项目类型
	private String msgClob;// 报文CLOB
	private String phoneNo;//手机号

	public MLppPayQryTrdLoanReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		payNo = CommUtil.trim((String) body.getValue("PAY_NO"));

		month = CommUtil.trim((String) body.getValue("MONTH"));

		msgClob = CommUtil.trim((String) body.getValue("MSG_CLOB"));



		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));

		projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));

		phoneNo = CommUtil.trim((String) body.getValue("PHONE_NO"));

//		if (!StringTool.isNullOrEmpty(projTp)) {
//			stuId = CommUtil.trim((String) body.getValue("STU_ID"));
//
//			name = CommUtil.trim((String) body.getValue("NAME"));
//
//			stuClass = CommUtil.trim((String) body.getValue("STU_CLASS"));
//			if(StringTool.isNullOrEmpty(stuId)){
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "校园缴费学号不能为空");
//			}
//
//			if(StringTool.isNullOrEmpty(name)){
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "校园缴费学生姓名不能为空");
//			}
//
//			if(StringTool.isNullOrEmpty(stuClass)){
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "校园缴费学生班级不能为空");
//			}
//
//		}

	}

	public String getPayNo() {
		return payNo;
	}

	public void setPayNo(String payNo) {
		this.payNo = payNo;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

	public String getStuId() {
		return stuId;
	}

	public void setStuId(String stuId) {
		this.stuId = stuId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStuClass() {
		return stuClass;
	}

	public void setStuClass(String stuClass) {
		this.stuClass = stuClass;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
	}

	public String getProjTp() {
		return projTp;
	}

	public void setProjTp(String projTp) {
		this.projTp = projTp;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
}
