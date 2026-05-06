package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

public class GpmMmngQryPayResLISTDTO {

		private String busiName;//业务名称
		private String tranDate;//交易日期
		private String tranSeq;//交易流水号
		private String ifOutAcct;//转出账户
		private String payNo;//缴费号
		private double totAmt;//总金额
		private String stat;//状态
		private String midRmrk;//备注
		
		public String getBusiName() {
			return busiName;
		}
		public void setBusiName(String busiName) {
			this.busiName = busiName;
		}
		public String getTranDate() {
			return tranDate;
		}
		public void setTranDate(String tranDate) {
			this.tranDate = tranDate;
		}
		public String getTranSeq() {
			return tranSeq;
		}
		public void setTranSeq(String tranSeq) {
			this.tranSeq = tranSeq;
		}
		public String getPayNo() {
			return payNo;
		}
		public void setPayNo(String payNo) {
			this.payNo = payNo;
		}
		public double getTotAmt() {
			return totAmt;
		}
		public void setTotAmt(double totAmt) {
			this.totAmt = totAmt;
		}
		public String getStat() {
			return stat;
		}
		public void setStat(String stat) {
			this.stat = stat;
		}
		public String getMidRmrk() {
			return midRmrk;
		}
		public void setMidRmrk(String midRmrk) {
			this.midRmrk = midRmrk;
		}
		public String getIfOutAcct() {
			return ifOutAcct;
		}
		public void setIfOutAcct(String ifOutAcct) {
			this.ifOutAcct = ifOutAcct;
		}
		
}
