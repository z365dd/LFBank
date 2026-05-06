package com.adtec.starring_abf.busi.mlpp.dto.in.offline;

import java.io.File;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class MLppOfflineFileImportReqDTO {

	private String busiNo;// 业务编号
	private String busiName;// 业务名称
	private String projName;// 费用名称
	private String projTp;
	private String fileName;// 文件名
	private String oweMonth;// 欠费月份
	private String strDate;// 缴费开始日期
	private String endDate;// 缴费结束日期

	public MLppOfflineFileImportReqDTO() {
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO body = ElemUtil.getRootSDO(inElemName);

		busiNo = CommUtil.trim((String) body.getValue("BUSI_NO"));
		if (StringTool.isNullOrEmpty(busiNo)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		busiName = CommUtil.trim((String) body.getValue("BUSI_NAME"));
		if (StringTool.isNullOrEmpty(busiName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务名称不能为空");
		}
		projName = CommUtil.trim((String) body.getValue("PROJ_NAME"));
		if (StringTool.isNullOrEmpty(projName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "费用名称不能为空");
		}
		projTp = CommUtil.trim((String) body.getValue("PROJ_TP"));

		fileName = CommUtil.trim((String) body.getValue("FILE_NAME"));
		fileName = fileName.replace("\\", File.separator);
		if (StringTool.isNullOrEmpty(fileName)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "文件名不能为空");
		}
		oweMonth = CommUtil.trim((String) body.getValue("OWE_MONTH"));
		if (StringTool.isNullOrEmpty(oweMonth)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "收费周期不能为空");
		}
		strDate = CommUtil.trim((String) body.getValue("STR_DATE"));
		if (StringTool.isNullOrEmpty(strDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费开始日期不能为空");
		}
		endDate = CommUtil.trim((String) body.getValue("END_DATE"));
		if (StringTool.isNullOrEmpty(endDate)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "缴费结束日期不能为空");
		}

	}

	public String getProjTp() {
		return projTp;
	}

	public void setProjTp(String projTp) {
		this.projTp = projTp;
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

	public String getProjName() {
		return projName;
	}

	public void setProjName(String projName) {
		this.projName = projName;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getOweMonth() {
		return oweMonth;
	}

	public void setOweMonth(String oweMonth) {
		this.oweMonth = oweMonth;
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
}
