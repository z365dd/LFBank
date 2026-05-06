package com.adtec.starring_abf.busi.mlpp.dto.out.fsign;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring_pubfunc.util.ElemUtil;

public class FSignFuncSignQryResDTO {

	private String fileName;// 文件名称
	private String fileSetSeq;// 文件集流水

	private List<FSignFuncSignQryResListDTO> fSignFuncSignQryResListDTOList = new ArrayList<FSignFuncSignQryResListDTO>();// 循环列表

	public void toDto() {
		CompSDO body = ElemUtil.getRootSDO("MHUR_OUTPUT_FSIGNFUNCSIGNQRY_RES");

		fileName = (String) body.getValue("FILE_NAME");
		fileSetSeq = (String) body.getValue("FILE_SET_SEQ");

		List<FSignFuncSignQryResListDTO> fSignFuncSignQryResListDTOList = this.getFSignFuncSignQryResListDTOList();
		FieldSDO listFieldSDO = body.getItemList().get("LIST");
		if (listFieldSDO != null) {
			List<Object> listList = listFieldSDO.get();
			for (int list = 0; list < listList.size(); list++) {
				CompSDO listSDO = (CompSDO) listList.get(list);
				FSignFuncSignQryResListDTO fSignFuncSignQryResListDTO = new FSignFuncSignQryResListDTO();
				fSignFuncSignQryResListDTOList.add(fSignFuncSignQryResListDTO);

				fSignFuncSignQryResListDTO.setSer((Long) listSDO.getValue("SER"));
				fSignFuncSignQryResListDTO.setSignStat((String) listSDO.getValue("SIGN_STAT"));
				fSignFuncSignQryResListDTO.setSignProtTpId((String) listSDO.getValue("SIGN_PROT_TP_ID"));
				fSignFuncSignQryResListDTO.setSignProtNo((String) listSDO.getValue("SIGN_PROT_NO"));
				fSignFuncSignQryResListDTO.setOthCustNo((String) listSDO.getValue("OTH_CUST_NO"));
				fSignFuncSignQryResListDTO.setOthEntrNo((String) listSDO.getValue("OTH_ENTR_NO"));
				fSignFuncSignQryResListDTO.setSignCtrctNo((String) listSDO.getValue("SIGN_CTRCT_NO"));
				fSignFuncSignQryResListDTO.setProtEfftDate((String) listSDO.getValue("PROT_EFFT_DATE"));
				fSignFuncSignQryResListDTO.setProtEndDate((String) listSDO.getValue("PROT_END_DATE"));
				fSignFuncSignQryResListDTO.setSignDate((String) listSDO.getValue("SIGN_DATE"));
				fSignFuncSignQryResListDTO.setSignTime((String) listSDO.getValue("SIGN_TIME"));
				fSignFuncSignQryResListDTO.setSignBrch((String) listSDO.getValue("SIGN_BRCH"));
				fSignFuncSignQryResListDTO.setSignTlrNo((String) listSDO.getValue("SIGN_TLR_NO"));
				fSignFuncSignQryResListDTO.setSignModDate((String) listSDO.getValue("SIGN_MOD_DATE"));
				fSignFuncSignQryResListDTO.setModSignTime((String) listSDO.getValue("MOD_SIGN_TIME"));
				fSignFuncSignQryResListDTO.setSignModBrch((String) listSDO.getValue("SIGN_MOD_BRCH"));
				fSignFuncSignQryResListDTO.setSignModTlrNo((String) listSDO.getValue("SIGN_MOD_TLR_NO"));
				fSignFuncSignQryResListDTO.setCanclSignDate((String) listSDO.getValue("CANCL_SIGN_DATE"));
				fSignFuncSignQryResListDTO.setCanclSignTime((String) listSDO.getValue("CANCL_SIGN_TIME"));
				fSignFuncSignQryResListDTO.setCanclSignBrch((String) listSDO.getValue("CANCL_SIGN_BRCH"));
				fSignFuncSignQryResListDTO.setCanclSignTlrNo((String) listSDO.getValue("CANCL_SIGN_TLR_NO"));
				fSignFuncSignQryResListDTO.setErrTp((String) listSDO.getValue("ERR_TP"));

				List<FSignFuncSignQryResListAcctNodeDTO> fSignFuncSignQryResListAcctNodeDTOList = fSignFuncSignQryResListDTO
						.getFSignFuncSignQryResListAcctNodeDTOList();
				FieldSDO listAcctNodeFieldSDO = listSDO.getItemList().get("ACCT_NODE");
				if (listAcctNodeFieldSDO != null) {
					List listAcctNodeList = listAcctNodeFieldSDO.get();
					for (int listAcctNode = 0; listAcctNode < listAcctNodeList.size(); listAcctNode++) {
						CompSDO listAcctNodeSDO = (CompSDO) listAcctNodeList.get(listAcctNode);
						FSignFuncSignQryResListAcctNodeDTO fSignFuncSignQryResListAcctNodeDTO = new FSignFuncSignQryResListAcctNodeDTO();
						fSignFuncSignQryResListAcctNodeDTOList.add(fSignFuncSignQryResListAcctNodeDTO);

						fSignFuncSignQryResListAcctNodeDTO.setAcct((String) listAcctNodeSDO.getValue("ACCT"));
						fSignFuncSignQryResListAcctNodeDTO
								.setCurMainAcct((String) listAcctNodeSDO.getValue("CUR_MAIN_ACCT"));
						fSignFuncSignQryResListAcctNodeDTO.setAcctName((String) listAcctNodeSDO.getValue("ACCT_NAME"));
						fSignFuncSignQryResListAcctNodeDTO.setAcctTp((String) listAcctNodeSDO.getValue("ACCT_TP"));
						fSignFuncSignQryResListAcctNodeDTO.setCertTp((String) listAcctNodeSDO.getValue("CERT_TP"));
						fSignFuncSignQryResListAcctNodeDTO.setCertNo((String) listAcctNodeSDO.getValue("CERT_NO"));
						fSignFuncSignQryResListAcctNodeDTO.setPhoneNo((String) listAcctNodeSDO.getValue("PHONE_NO"));
						fSignFuncSignQryResListAcctNodeDTO.setCommAddr((String) listAcctNodeSDO.getValue("COMM_ADDR"));
						fSignFuncSignQryResListAcctNodeDTO
								.setEmailAddr((String) listAcctNodeSDO.getValue("EMAIL_ADDR"));
					}
				}

				List<FSignFuncSignQryResListDynListDTO> fSignFuncSignQryResListDynListDTOList = fSignFuncSignQryResListDTO
						.getFSignFuncSignQryResListDynListDTOList();
				FieldSDO listDynListFieldSDO = listSDO.getItemList().get("DYN_LIST");
				if (listDynListFieldSDO != null) {
					List listDynListList = listDynListFieldSDO.get();
					for (int listDynList = 0; listDynList < listDynListList.size(); listDynList++) {
						CompSDO listDynListSDO = (CompSDO) listDynListList.get(listDynList);
						FSignFuncSignQryResListDynListDTO fSignFuncSignQryResListDynListDTO = new FSignFuncSignQryResListDynListDTO();
						fSignFuncSignQryResListDynListDTOList.add(fSignFuncSignQryResListDynListDTO);

						fSignFuncSignQryResListDynListDTO.setKey((String) listDynListSDO.getValue("KEY"));
						fSignFuncSignQryResListDynListDTO.setKeyName((String) listDynListSDO.getValue("KEY_NAME"));
						fSignFuncSignQryResListDynListDTO.setKv((String) listDynListSDO.getValue("KV"));
					}
				}

				List<FSignFuncSignQryResListChnlListDTO> fSignFuncSignQryResListChnlListDTOList = fSignFuncSignQryResListDTO
						.getFSignFuncSignQryResListChnlListDTOList();
				FieldSDO listChnlListFieldSDO = listSDO.getItemList().get("CHNL_LIST");
				if (listChnlListFieldSDO != null) {
					List listChnlListList = listChnlListFieldSDO.get();
					for (int listChnlList = 0; listChnlList < listChnlListList.size(); listChnlList++) {
						CompSDO listChnlListSDO = (CompSDO) listChnlListList.get(listChnlList);
						FSignFuncSignQryResListChnlListDTO fSignFuncSignQryResListChnlListDTO = new FSignFuncSignQryResListChnlListDTO();
						fSignFuncSignQryResListChnlListDTOList.add(fSignFuncSignQryResListChnlListDTO);

						fSignFuncSignQryResListChnlListDTO.setChnlNo((String) listChnlListSDO.getValue("CHNL_NO"));
					}
				}

				List<FSignFuncSignQryResListLimitListDTO> fSignFuncSignQryResListLimitListDTOList = fSignFuncSignQryResListDTO
						.getFSignFuncSignQryResListLimitListDTOList();
				FieldSDO listLimitListFieldSDO = listSDO.getItemList().get("LIMIT_LIST");
				if (listLimitListFieldSDO != null) {
					List listLimitListList = listLimitListFieldSDO.get();
					for (int listLimitList = 0; listLimitList < listLimitListList.size(); listLimitList++) {
						CompSDO listLimitListSDO = (CompSDO) listLimitListList.get(listLimitList);
						FSignFuncSignQryResListLimitListDTO fSignFuncSignQryResListLimitListDTO = new FSignFuncSignQryResListLimitListDTO();
						fSignFuncSignQryResListLimitListDTOList.add(fSignFuncSignQryResListLimitListDTO);

						fSignFuncSignQryResListLimitListDTO.setChnlNo((String) listLimitListSDO.getValue("CHNL_NO"));
						fSignFuncSignQryResListLimitListDTO.setLimFlg((String) listLimitListSDO.getValue("LIM_FLG"));
						fSignFuncSignQryResListLimitListDTO.setLimNum((Long) listLimitListSDO.getValue("LIM_NUM"));
						fSignFuncSignQryResListLimitListDTO.setLimAmt((Double) listLimitListSDO.getValue("LIM_AMT"));
					}
				}

			}
		}

	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileSetSeq() {
		return fileSetSeq;
	}

	public void setFileSetSeq(String fileSetSeq) {
		this.fileSetSeq = fileSetSeq;
	}

	public List<FSignFuncSignQryResListDTO> getFSignFuncSignQryResListDTOList() {
		return fSignFuncSignQryResListDTOList;
	}

	public void setFSignFuncSignQryResListDTOList(List<FSignFuncSignQryResListDTO> fSignFuncSignQryResListDTOList) {
		this.fSignFuncSignQryResListDTOList = fSignFuncSignQryResListDTOList;
	}

}
