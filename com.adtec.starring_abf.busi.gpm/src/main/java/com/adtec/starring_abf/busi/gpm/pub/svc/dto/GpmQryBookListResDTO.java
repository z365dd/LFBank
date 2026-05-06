package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmQryBookListResDTO {
	private	long	totNum;
	private	long	succTotNum;
	private	double	succAmt;
	private	long	failTotNum;
	private	double	failAmt;
	private	long 	revsTotNum;
	private	double	revsTotAmt;
	private	String	fileName;
	private	String	filePath;
	private String  fileSetSeq;
	
	private List<GpmQryBookListResLISTDTO> listRes=new ArrayList<GpmQryBookListResLISTDTO>();
	
	 public void toDataPool() {
	        // 赋值返回报文
	        DtaInfo dtaInfo = DtaInfo.getInstance();
	        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
	                                PoolOperate.LOGIC,
	                                dtaInfo.getSvcName());
	        String outElemName = svcLogic.getOutElemName();
	        ElemUtil.put(outElemName+"[0].TOT_NUM", this.getTotNum()); //总笔数
	        ElemUtil.put(outElemName+"[0].SUCC_TOT_NUM", this.getSuccTotNum()); //成功总笔数
	        ElemUtil.put(outElemName+"[0].SUCC_AMT", this.getSuccAmt());//成功金额 
	        ElemUtil.put(outElemName+"[0].FAIL_TOT_NUM", this.getFailTotNum() ); //失败总笔数
		    ElemUtil.put(outElemName+"[0].FAIL_AMT", this.getFailAmt()); //失败金额
	        ElemUtil.put(outElemName+"[0].REVS_TOT_NUM", this.getRevsTotNum()); //已冲正总笔数
	        ElemUtil.put(outElemName+"[0].REVS_TOT_AMT", this.getRevsTotAmt());//已冲正总金额  
	        ElemUtil.put(outElemName+"[0].FILE_NAME", this.getFileName()); //文件名
			ElemUtil.put(outElemName+"[0].FILE_PATH", this.getFilePath()); //文件路径
			ElemUtil.put(outElemName+"[0].FILE_SET_SEQ", this.getFileSetSeq()); //文件路径
			
			
	        CompSDO res = ElemUtil.getRootSDO(outElemName);

	        GpmQryBookListReqDTO qryBookListReqDTO = new GpmQryBookListReqDTO();
	        String respFileFlg = qryBookListReqDTO.getRespFileFlg();
			if(GpmQryBookListReqDTO.RESP_FILE_FLG_N.equals(respFileFlg)){		
				FieldSDO listFieldSDO = new FieldSDO(res.getDataElement().getItemList().get("LIST"));
				res.getItemList().put("LIST", listFieldSDO);
				List<Object> listFieldSDOList = listFieldSDO.get();	
				for(GpmQryBookListResLISTDTO listDTO: listRes){
					CompSDO qryResDTO = new CompSDO("GPMQRYBOOKLIST_RES_LIST");
					listFieldSDOList.add(qryResDTO);
					qryResDTO.setValue("BUSI_NO",listDTO.getBusiNo());
					qryResDTO.setValue("BUSI_NAME",listDTO.getBusiName());
					qryResDTO.setValue("ENTR_NO",listDTO.getEntrNo());
					qryResDTO.setValue("ENTR_NAME",listDTO.getEntrName());
					qryResDTO.setValue("CHNL_NO",listDTO.getChnlNo());
					qryResDTO.setValue("RESP_DATE",listDTO.getRespDate());
					qryResDTO.setValue("RESP_TIME",listDTO.getRespTime());
					qryResDTO.setValue("RESP_SEQ",listDTO.getRespSeq());
					qryResDTO.setValue("TRAN_STAT",listDTO.getTranStat());
					qryResDTO.setValue("PAY_TP",listDTO.getPayTp());
					qryResDTO.setValue("PAY_NO",listDTO.getPayNo());
					qryResDTO.setValue("CUST_NAME",listDTO.getCustName());
					qryResDTO.setValue("EXEC_ENTR_NO",listDTO.getExecEntrNo());
					qryResDTO.setValue("AMT",listDTO.getAmt());
					qryResDTO.setValue("PRCTL_AMT", listDTO.getPrctlAmt());
					qryResDTO.setValue("TF_OUT_ACCT",listDTO.getTfOutAcct());
					qryResDTO.setValue("TF_OUT_ACCT_NAME",listDTO.getTfOutAcctName());
					qryResDTO.setValue("TF_IN_ACCT",listDTO.getTfInAcct());
					qryResDTO.setValue("TF_IN_ACCT_NAME",listDTO.getTfInAcctName());
					qryResDTO.setValue("BRCH",listDTO.getBrch());
					qryResDTO.setValue("TLR_NO",listDTO.getTlrNo());
					qryResDTO.setValue("TRAN_TP",listDTO.getTranTp());
				}
			}
	    }
	 
	public String getFileSetSeq() {
		return fileSetSeq;
	}

	public void setFileSetSeq(String fileSetSeq) {
		this.fileSetSeq = fileSetSeq;
	}

	public long getTotNum() {
		return totNum;
	}
	public void setTotNum(long totNum) {
		this.totNum = totNum;
	}
	public long getSuccTotNum() {
		return succTotNum;
	}
	public void setSuccTotNum(long succTotNum) {
		this.succTotNum = succTotNum;
	}
	public double getSuccAmt() {
		return succAmt;
	}
	public void setSuccAmt(double succAmt) {
		this.succAmt = succAmt;
	}
	public long getFailTotNum() {
		return failTotNum;
	}
	public void setFailTotNum(long failTotNum) {
		this.failTotNum = failTotNum;
	}
	public double getFailAmt() {
		return failAmt;
	}
	public void setFailAmt(double failAmt) {
		this.failAmt = failAmt;
	}
	public long getRevsTotNum() {
		return revsTotNum;
	}
	public void setRevsTotNum(long revsTotNum) {
		this.revsTotNum = revsTotNum;
	}
	public double getRevsTotAmt() {
		return revsTotAmt;
	}
	public void setRevsTotAmt(double revsTotAmt) {
		this.revsTotAmt = revsTotAmt;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	public String getFilePath() {
		return filePath;
	}
	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}
	public List<GpmQryBookListResLISTDTO> getListRes() {
		return listRes;
	}
	public void setListRes(List<GpmQryBookListResLISTDTO> listRes) {
		this.listRes = listRes;
	}
	
}
