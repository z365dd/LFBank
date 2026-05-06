package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppCustPayQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppCustPayQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppCustPayQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdLoanQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdLoanQryResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service.OcpService;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookCustDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookCustDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.CustSignDO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;

public class MLppCustPayQryService {
    // 单例模式
    private static MLppCustPayQryService inst = null;

    private MLppCustPayQryService() {
    }

    public static synchronized MLppCustPayQryService getInstance() {
        if (inst == null) {
            inst = new MLppCustPayQryService();
        }
        return inst;
    }

    /**
     * 查询客户缴费信息
     *
     * @param reqDTO
     * @return
     */
    public MLppCustPayQryResDTO qryCustPayDtl(MLppCustPayQryReqDTO reqDTO) {
        MLppCustPayQryResDTO resDTO = new MLppCustPayQryResDTO();
        List<MLppCustPayQryResListDTO> resList = new ArrayList<MLppCustPayQryResListDTO>();
        //如果客户号为空 就使用openId作为查询条件
        String custNo = reqDTO.getCustNo();
        String openId = reqDTO.getOpenId();

        //校园缴费返回 学号和姓名
        List<BookCustDO> lists = BookCustDao.getInstance().getCustPayList(reqDTO.getBusiTp(), custNo,openId,
                reqDTO.getBusiNo(), reqDTO.getPayNo());

        if (lists != null && lists.size() > 0) {
            int totNum = lists.size();
            // 2023-10-17会议决定，返回所有的缴费号记录，但是只返回最近两条的欠费信息。
            if(BookDOConst.TYPE_WATER.equals(reqDTO.getBusiTp())){
                if (totNum > 2) {
                    totNum = 2;
                }
            }
            resDTO.setRecNum(lists.size());
            for (int i = 0; i < lists.size(); i++) {
                MLppCustPayQryResListDTO resListDto = new MLppCustPayQryResListDTO();
                BookCustDO custDo = lists.get(i);
                resListDto.setBusiName(custDo.getBusiName());
                resListDto.setBusiNo(custDo.getBusiNo());
                resListDto.setPayNo(custDo.getPayNo());
                resListDto.setCustName(custDo.getCustName());
                resListDto.setAddr(custDo.getAddr());
                resListDto.setSignStat(custDo.getSignStat());
//				resListDto.setSignDate(custDo.getSignDate());
//				resListDto.setSignAcct(custDo.getSignAcct());
//				resListDto.setAcctName(custDo.getAcctName());
                // 单独获取签约状态和签约账号等信息。
                // 2023-11-06 李亚波、牛婷婷开会讨论，签约状态是根据缴费号进行关联，不用根据客户号进行关联
//				CustSignDO acctSignByCust = LppsUtils.getAcctSignByCust(reqDTO.getCustNo(), resListDto.getBusiNo(), custDo.getPayNo());
                CustSignDO acctSignByCust = LppsUtils.getAcctSignByPayNo(resListDto.getBusiNo(), custDo.getPayNo());
                if (acctSignByCust == null) {
                    custDo.setSignStat("");
                } else {
                    // 不是null
                    resListDto.setSignStat(acctSignByCust.getSignStat());
                    custDo.setSignStat(acctSignByCust.getSignStat());
                    if ("00".equals(acctSignByCust.getSignStat())) {
                        resListDto.setSignDate(acctSignByCust.getSignDate());
                        resListDto.setSignAcct(acctSignByCust.getAcct());
                        resListDto.setAcctName(acctSignByCust.getAcctName());
                    }
                }
                // 签约状态为空，则根据业务是否可以签约进行判断
                if (StringTool.isNullOrEmpty(custDo.getSignStat())) {
                    if (MLppUtil.PERMIT_SIGN_FLG.equals(custDo.getSignPat())) {
                        resListDto.setSignStat("90");
                    } else {
                        resListDto.setSignStat("91");
                    }
                }
                if(BookDOConst.TYPE_WATER.equals(reqDTO.getBusiTp())){
                    // 调用三方进行欠费查询。最多查两次
                    if (i < totNum) {
                        // 如果是已签约，清泉不支持查询余额了。后续如果有其他业务单独放开吧。
                        if (!"00".equals(custDo.getSignPat())) {
                            dealMLppPayQryTrdLoan(resListDto);
                        }
                    }
                }


                resList.add(resListDto);
            }
        }

        resDTO.setMLppCustPayQryResListDTOList(resList);
        return resDTO;
    }

    /**
     * 调用外联进行欠费查询
     *
     * @param resListDto
     * @return
     * @throws Exception
     */
    public void dealMLppPayQryTrdLoan(MLppCustPayQryResListDTO resListDto) {
        OcpLppTrdLoanQryReqDTO othReqDTO = new OcpLppTrdLoanQryReqDTO();
        // 设置业务编号，接出点寻址使用
        LocalHeadUtil.setBusiNo(resListDto.getBusiNo());
        othReqDTO.setPayNo(resListDto.getPayNo());
        othReqDTO.setMonth("000000");
        othReqDTO.setMsgClob("");

        OcpLppTrdLoanQryResDTO othResDTO = new OcpLppTrdLoanQryResDTO();
        try {
            othResDTO = OcpService.getInstance().callOcpLppTrdLoanQry(othReqDTO, PubUtil.getPlatDate(),
                    (String) PubUtil.getLocalMap().get("PLAT_SEQ"));
            resListDto.setBal(othResDTO.getBal());
            resListDto.setPayTime(othResDTO.getPayTime());
            resListDto.setTotAmt(othResDTO.getTotAmt());
        } catch (Exception e) {
            TrcLog.log(PubUtil.getLogFile(), e.getMessage());
        }
    }
}
