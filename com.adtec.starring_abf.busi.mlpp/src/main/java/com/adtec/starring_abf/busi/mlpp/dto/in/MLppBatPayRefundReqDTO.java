package com.adtec.starring_abf.busi.mlpp.dto.in;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;

public class MLppBatPayRefundReqDTO {

    private String busiNo; //业务编号
    private String phoneNo;// 手机号码
    private String vrfyNoCrtId;// 验证码生成标识号
    private String vrfyNo;// 验证号码



    private List<MLppBatPayRefundReqListDTO> list = new ArrayList<>();

    public MLppBatPayRefundReqDTO(){
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDrqInfo().getdDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
        String inElemName = svcLogic.getInElemName();
        CompSDO body = ElemUtil.getRootSDO(inElemName);

        busiNo= CommUtil.trim((String) body.getValue("BUSI_NO"));
        phoneNo= CommUtil.trim((String) body.getValue("PHONE_NO"));
        if (StringTool.isNullOrEmpty(phoneNo)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "手机号码不能为空");
        }
        vrfyNoCrtId= CommUtil.trim((String) body.getValue("VRFY_NO_CRT_ID"));
        if (StringTool.isNullOrEmpty(vrfyNoCrtId)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "验证码生成标识号不能为空");
        }
        vrfyNo= CommUtil.trim((String) body.getValue("VRFY_NO"));
        if (StringTool.isNullOrEmpty(vrfyNo)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "验证号码不能为空");
        }


        FieldSDO listFieldSDO = body.getItemList().get("LIST");
        List<Object> listList = listFieldSDO.get();



        for(int i=0;i<listList.size();i++) {
            CompSDO reqItemSDO = (CompSDO) listList.get(i);
            MLppBatPayRefundReqListDTO mLppBatPayRefundReqListDTO = new MLppBatPayRefundReqListDTO();
            list.add(mLppBatPayRefundReqListDTO);

            mLppBatPayRefundReqListDTO.setBusiNo((String)reqItemSDO.getValue("BUSI_NO"));
            mLppBatPayRefundReqListDTO.setProjName((String)reqItemSDO.getValue("PROJ_NAME"));
            mLppBatPayRefundReqListDTO.setOweMonth((String)reqItemSDO.getValue("OWE_MONTH"));
            mLppBatPayRefundReqListDTO.setPayNo((String)reqItemSDO.getValue("PAY_NO"));
            mLppBatPayRefundReqListDTO.setPlatDate((String)reqItemSDO.getValue("PLAT_DATE"));
            mLppBatPayRefundReqListDTO.setPlatSeq((String)reqItemSDO.getValue("PLAT_SEQ"));
            mLppBatPayRefundReqListDTO.setRfndAmt((double)reqItemSDO.getValue("RFND_AMT"));

        }

    }

    public String getBusiNo() {
        return busiNo;
    }

    public void setBusiNo(String busiNo) {
        this.busiNo = busiNo;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getVrfyNoCrtId() {
        return vrfyNoCrtId;
    }

    public void setVrfyNoCrtId(String vrfyNoCrtId) {
        this.vrfyNoCrtId = vrfyNoCrtId;
    }

    public String getVrfyNo() {
        return vrfyNo;
    }

    public void setVrfyNo(String vrfyNo) {
        this.vrfyNo = vrfyNo;
    }

    public List<MLppBatPayRefundReqListDTO> getList() {
        return list;
    }

    public void setList(List<MLppBatPayRefundReqListDTO> list) {
        this.list = list;
    }
}
