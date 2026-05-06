package com.adtec.starring_abf.busi.mlpp.pub.outSvc.pos.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring_abf.busi.mlpp.dto.out.dct.DctCalculateResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosOrderStaQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosOrderStaQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosPayRefundReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.pos.PosPayRefundResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.PosDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 收单服务接口
 */
public class PosService {
    // 单例模式
    private static PosService inst = null;


    private PosService() {
    }

    public static synchronized PosService getInstance() {
        if (inst == null) {
            inst = new PosService();
        }
        return inst;
    }

    /**
     *  收单-退款接口
     * @param reqDTO
     * @param bookDO
     * @return
     */

    public PosPayRefundResDTO callPosPayRefund(PosPayRefundReqDTO reqDTO, BookDO bookDO){
        String dtaName = "AIPS_XML_CLT";
        String svcName = "P04MC101";
        try {
            // 公共报文头赋值
            LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "线上收银台退款");
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());
            String inElemName = svcLogic.getInElemName();
            CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
            CompSDO reqRoot = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
            CompSDO req = (CompSDO) reqRoot.getValue("input");

//            req.setValue("userId", "");//用户编号
            req.setValue("mchntNo",reqDTO.getMertNo());//商户号
            req.setValue("mchntOrderId",reqDTO.getOrderId());//商户订单号
            req.setValue("orderAmt",reqDTO.getRfndAmt());//退款金额
            req.setValue("origTxnDate",reqDTO.getPosOrigReqDate());//原交易日期
            req.setValue("oriPayId",reqDTO.getPosOrigReqSeq());//原交易订单号
            req.setValue("chanlId",reqDTO.getChanlId());//原交易订单号

            // call调用
            LppsUtils.aipsDtaCall(dtaName, svcName);

            // 取输出数据对象
            PosPayRefundResDTO resDTO = new PosPayRefundResDTO();
            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
            CompSDO resOutput = (CompSDO) resRoot.getValue("output");

            resDTO.setOrderId((String) resOutput.getValue("mchntOrderId"));//商户退款订单号
            resDTO.setRnfdSeq((String) resOutput.getValue("refundSeqNum"));//收单退款流水号
            resDTO.setRnfdAmt((double)resOutput.getValue("orderAmt"));//退款金额
            String busiStat = (String) resOutput.getValue("bizStatus");
            resDTO.setBusiStat(busiStat);//业务状态
            resDTO.setClrDate((String) resOutput.getValue("settleDate"));//清算日期
            return resDTO;
        }catch (BaseException bex) {
            throw bex;
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
        }
    }

    /**
     * 订单状态查询
     * @param reqDTO
     * @return
     */
    public PosOrderStaQryResDTO callPosOrderStaQry(PosOrderStaQryReqDTO reqDTO){
        String dtaName = "AIPS_XML_CLT";
        String svcName = "T00AP006";
        try {
            // 公共报文头赋值
            LppsUtils.setAipsReqHead(PubUtil.getPlatDate(), LppsUtils.getLfBankSeq(), svcName, "线上收银台订单状态查询");
            DtaInfo dtaInfo = DtaInfo.getInstance();
            SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                    dtaInfo.getSvcName());
            String inElemName = svcLogic.getInElemName();
            CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
            CompSDO reqRoot = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
            CompSDO req = (CompSDO) reqRoot.getValue("input");

//            req.setValue("userId", reqDTO.getUserId());//用户编号
            req.setValue("mchntNo",reqDTO.getMertNo());//商户号
            req.setValue("mchntOrderId",reqDTO.getOrderId());//商户订单号
            req.setValue("chanlId",reqDTO.getChanlId());//渠道号

            // call调用
            LppsUtils.aipsDtaCall(dtaName, svcName);

            // 取输出数据对象
            PosOrderStaQryResDTO resDTO = new PosOrderStaQryResDTO();

            String outElemName = svcLogic.getOutElemName();
            CompSDO res = ElemUtil.getRootSDO(outElemName);
            CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
            CompSDO resOutput = (CompSDO) resRoot.getValue("output");

            resDTO.setMertNo((String) resOutput.getValue("mchntNo"));//商户号
            resDTO.setOrderId((String) resOutput.getValue("mchntOrderId"));//商户订单号
            resDTO.setTranAmt((double)resOutput.getValue("orderAmt"));//交易金额
            resDTO.setPayOrderId((String) resOutput.getValue("payOrderId"));//支付订单号
            resDTO.setBusiStat((String) resOutput.getValue("bizStatus"));//业务状态
            resDTO.setTransDate((String) resOutput.getValue("transDate"));//交易日期
            resDTO.setClrDate((String) resOutput.getValue("settleDate"));//交易日期

//            resDTO.setUserId((String) resOutput.getValue("userId"));//用户编号
//            resDTO.setTransTime((String) resOutput.getValue("transTime"));//交易时间
//            resDTO.setTxnNum((String) resOutput.getValue("txnNum"));//交易类型
//            resDTO.setMchntName((String) resOutput.getValue("mchntName"));//商户名称
//            resDTO.setPayAcctNo((String) resOutput.getValue("payAcctNo"));//支付账号
//            resDTO.setOrderCcy((String) resOutput.getValue("orderCcy"));//交易币种
//            resDTO.setRealPayAmt((double)resOutput.getValue("realPayAmt"));//实际支付金额
//            resDTO.setRefundAmt((double)resOutput.getValue("refundAmt"));//已退款金额
//            resDTO.setDiscountAmt((double) resOutput.getValue("discountAmt"));//订单优惠金额
//            resDTO.setOrderExpiryTime((String) resOutput.getValue("orderExpiryTime"));//订单有效期
//            resDTO.setOrderStatus((String) resOutput.getValue("orderStatus"));//订单状态
//            resDTO.setOrderDesc((String) resOutput.getValue("orderDesc"));//订单描述
//            resDTO.setPayType((String) resOutput.getValue("payType"));//支付类型

            return resDTO;
        }catch (BaseException bex) {
            throw bex;
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
        }
    }
}
