package com.adtec.starring_abf.busi.mlpp.dto.out.fact;

public class FActTranAcctSingleResDTO {

	private String hostDate;// 核心日期
	private String hostTime;// 主机时间
	private String hostSeq;// 核心流水
	private double acctBal;// 账户余额(付款账户余额)
	private double validBal;// 可用余额(收款账户余额)
	private String acctName;// 账户名称
	private String msgClob;// 报文CLOB
	private String retCode;
	private String retMsg;
	private String openCustBrch;

	public String getOpenCustBrch() {
		return openCustBrch;
	}

	public void setOpenCustBrch(String openCustBrch) {
		this.openCustBrch = openCustBrch;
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

	public String getHostDate() {
		return hostDate;
	}

	public void setHostDate(String hostDate) {
		this.hostDate = hostDate;
	}

	public String getHostTime() {
		return hostTime;
	}

	public void setHostTime(String hostTime) {
		this.hostTime = hostTime;
	}

	public String getHostSeq() {
		return hostSeq;
	}

	public void setHostSeq(String hostSeq) {
		this.hostSeq = hostSeq;
	}

	public double getAcctBal() {
		return acctBal;
	}

	public void setAcctBal(double acctBal) {
		this.acctBal = acctBal;
	}

	public double getValidBal() {
		return validBal;
	}

	public void setValidBal(double validBal) {
		this.validBal = validBal;
	}

	public String getAcctName() {
		return acctName;
	}

	public void setAcctName(String acctName) {
		this.acctName = acctName;
	}

	public String getMsgClob() {
		return msgClob;
	}

	public void setMsgClob(String msgClob) {
		this.msgClob = msgClob;
	}

//    private String deOpenAcctBrch;// 借方开账户机构
//    private double deBal;// 借方余额
//    private double deValidBal;// 借方可用余额
//    private String crOpenAcctBrch;// 贷方开账户机构
//    private double crBal;// 贷方余额
//    private double crValidBal;// 贷方可用余额
//    private String msgClob;//报文CLOB
//
//    public void toDto() {
//        CompSDO body = ElemUtil.getRootSDO("MBCR_OUTPUT_FACTTRANACCTSINGLE_RES");
//
//        deOpenAcctBrch = (String) body.getValue("DE_OPEN_ACCT_BRCH");
//        if (body.getValue("DE_BAL") != null) {
//            deBal = (double) body.getValue("DE_BAL");
//        }
//        if (body.getValue("DE_VALID_BAL") != null) {
//            deValidBal = (double) body.getValue("DE_VALID_BAL");
//        }
//        crOpenAcctBrch = (String) body.getValue("CR_OPEN_ACCT_BRCH");
//        if (body.getValue("CR_BAL") != null) {
//            crBal = (double) body.getValue("CR_BAL");
//        }
//        if (body.getValue("CR_VALID_BAL") != null) {
//            crValidBal = (double) body.getValue("CR_VALID_BAL");
//        }
//        msgClob = (String) body.getValue("MSG_CLOB");
//    }
//
//    public String getDeOpenAcctBrch() {
//        return deOpenAcctBrch;
//    }
//
//    public void setDeOpenAcctBrch(String deOpenAcctBrch) {
//        this.deOpenAcctBrch = deOpenAcctBrch;
//    }
//
//    public double getDeBal() {
//        return deBal;
//    }
//
//    public void setDeBal(double deBal) {
//        this.deBal = deBal;
//    }
//
//    public double getDeValidBal() {
//        return deValidBal;
//    }
//
//    public void setDeValidBal(double deValidBal) {
//        this.deValidBal = deValidBal;
//    }
//
//    public String getCrOpenAcctBrch() {
//        return crOpenAcctBrch;
//    }
//
//    public void setCrOpenAcctBrch(String crOpenAcctBrch) {
//        this.crOpenAcctBrch = crOpenAcctBrch;
//    }
//
//    public double getCrBal() {
//        return crBal;
//    }
//
//    public void setCrBal(double crBal) {
//        this.crBal = crBal;
//    }
//
//    public double getCrValidBal() {
//        return crValidBal;
//    }
//
//    public void setCrValidBal(double crValidBal) {
//        this.crValidBal = crValidBal;
//    }
//
//    public String getMsgClob() {
//        return msgClob;
//    }
//
//    public void setMsgClob(String msgClob) {
//        this.msgClob = msgClob;
//    }
}
