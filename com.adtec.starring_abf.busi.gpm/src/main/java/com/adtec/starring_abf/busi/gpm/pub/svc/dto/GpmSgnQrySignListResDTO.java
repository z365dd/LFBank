package com.adtec.starring_abf.busi.gpm.pub.svc.dto;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class GpmSgnQrySignListResDTO {

	private String fileName;	//	文件名
	private String filePath;	//	文件路径
	private String fileSetSeq; // 文件集合流水号
	private List<GpmSgnQrySignListResLISTDTO> listRes = new ArrayList<GpmSgnQrySignListResLISTDTO>();
	
	public void toDataPool() {
        //赋值返回报文
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(),
        		PoolOperate.LOGIC, dtaInfo.getSvcName());
        String outElemName = svcLogic.getOutElemName();
        CompSDO res = ElemUtil.getRootSDO(outElemName);

        GpmSgnQrySignListReqDTO sgnQrySignListReqDTO = new GpmSgnQrySignListReqDTO();
        String respFileFlg = sgnQrySignListReqDTO.getRespFileFlg();
		if(GpmSgnQrySignListReqDTO.RESP_FILE_FLG_Y.equals(respFileFlg) || StringTool.isNullOrEmpty(respFileFlg)){
			ElemUtil.put(outElemName+"[0].FILE_NAME", this.getFileName()); //文件名
	        ElemUtil.put(outElemName+"[0].FILE_PATH", this.getFilePath()); //文件路径
			ElemUtil.put(outElemName + "[0].FILE_SET_SEQ", this.getFileSetSeq()); // 文件集合流水号

		}else{			
			FieldSDO listFieldSDO = new FieldSDO(res.getDataElement().getItemList().get("LIST"));
			res.getItemList().put("LIST", listFieldSDO);
			List<Object> listFieldSDOList = listFieldSDO.get();	
			for(GpmSgnQrySignListResLISTDTO listDTO: listRes){
				CompSDO sdoResDTO = new CompSDO("GPMSGNQRYSIGNLIST_RES_LIST");
				listFieldSDOList.add(sdoResDTO);
				sdoResDTO.setValue("BUSI_NO", listDTO.getBusiNo());
				sdoResDTO.setValue("BUSI_NAME", listDTO.getBusiName());
				sdoResDTO.setValue("ENTR_NO", listDTO.getEntrNo());
				sdoResDTO.setValue("ENTR_NAME", listDTO.getEntrName());
				sdoResDTO.setValue("SIGN_PROT_NO", listDTO.getSignProtNo());
				sdoResDTO.setValue("PAY_NO", listDTO.getPayNo());
				sdoResDTO.setValue("OTH_CUST_NAME", listDTO.getOthCustName());
				sdoResDTO.setValue("ACCT", listDTO.getAcct());
				sdoResDTO.setValue("ACCT_NAME", listDTO.getAcctName());
				sdoResDTO.setValue("CURR", listDTO.getCurr());
				sdoResDTO.setValue("CERT_TP", listDTO.getCertTp());
				sdoResDTO.setValue("CERT_NO", listDTO.getCertNo());
				sdoResDTO.setValue("CTCT_PHONE_NO", listDTO.getCtctPhoneNo());
				sdoResDTO.setValue("POST_TP", listDTO.getPostTp());
				sdoResDTO.setValue("POST_ECD", listDTO.getPostEcd());
				sdoResDTO.setValue("ADDR", listDTO.getAddr());
				sdoResDTO.setValue("EMAIL", listDTO.getEmail());
				sdoResDTO.setValue("SIGN_STAT", listDTO.getSignStat());
			}
		}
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

	
	public String getFileSetSeq() {
		return fileSetSeq;
	}

	public void setFileSetSeq(String fileSetSeq) {
		this.fileSetSeq = fileSetSeq;
	}

	public List<GpmSgnQrySignListResLISTDTO> getListRes() {
		return listRes;
	}

	public void setListRes(List<GpmSgnQrySignListResLISTDTO> listRes) {
		this.listRes = listRes;
	}

	@Override
	public String toString() {
		return "GpmSgnQrySignListResDTO_1_00_001 [fileName=" + fileName + ", filePath=" + filePath + ", fileSetSeq="
				+ fileSetSeq + "]";
	}
}
