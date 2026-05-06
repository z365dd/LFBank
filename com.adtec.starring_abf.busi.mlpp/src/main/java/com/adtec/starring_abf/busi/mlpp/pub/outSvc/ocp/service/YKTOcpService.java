package com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileGetReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileGetResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileSearchReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatFileSearchResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatRsltNoteReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppBatRsltNoteResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppRePrintReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppRePrintResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdLoanQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdLoanQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdPayRevsResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdQryRstReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpLppTrdQryRstResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.OcpSndChkFileReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.QryLimitAmtResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.ocp.card.YKTOcpCltResDTO;

import com.adtec.starring_abf.busi.mlpp.util.AESUtil;
import com.adtec.starring_abf.busi.mlpp.util.RSAUtil;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：OcpService.java<br>
 * 功能说明：外联服务<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月9日下午2:29:45<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月9日 yangjqa 创建<br>
 */
public class YKTOcpService {
    // 单例模式
    private static YKTOcpService inst = null;

    private YKTOcpService() {
    }

    public static synchronized YKTOcpService getInstance() {
        if (inst == null) {
            inst = new YKTOcpService();
        }
        return inst;
    }


    /**
     * 一卡通请求后处理  验签  解密
     * @return
     */
    private JSONObject verifyDecrypt() throws Exception {
        YKTOcpCltResDTO yktOcpCommCltResDTO = new YKTOcpCltResDTO();
        String resContent = AESUtil.decrypt(yktOcpCommCltResDTO.getResponseBizContent());
        boolean verify = RSAUtil.verify(resContent, yktOcpCommCltResDTO.getSign());

        if(!verify){
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "验签失败");
        }
        JSONObject origRes = JSON.parseObject(resContent);
        TrcLog.info(PubUtil.getLogFile(),"origRes[%s]",origRes);
        String returnCode = origRes.getString("returnCode");
        String retrunMsg = origRes.getString("retrunMsg");

        if(!"0".equals(returnCode)){
            TrcLog.info(PubUtil.getLogFile(),"retrunMsg[%s]",retrunMsg);
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, retrunMsg);
//            throw new BaseException(CommUtil.ERROR_CHECK, "账户不存在");
        }
        return origRes;
    }

    /**
     * 请求前处理 加密加签
     * @param reqDTO
     * @throws Exception
     */
    private void encryptSign(JSONObject reqDTO) throws Exception {
        String req = JSON.toJSONString(reqDTO);
        // 1. AES加密生成response_biz_content
        String aesEncrypt = AESUtil.encrypt(req);
        TrcLog.info(PubUtil.getLogFile(),"response_biz_content: " + aesEncrypt);

        YKTOcpCltReqDTO yktOcpCltReqDTO = new YKTOcpCltReqDTO();
        // 2. RSA签名生成sign
        String sign = RSAUtil.sign(req);
        TrcLog.info(PubUtil.getLogFile(),"sign: " + sign);

        //赋值请求报文
        yktOcpCltReqDTO.setRequestBizContent(aesEncrypt);
        yktOcpCltReqDTO.setSign(sign);
        TrcLog.info(PubUtil.getLogFile(),"response_biz_content: " + yktOcpCltReqDTO.getRequestBizContent());
        TrcLog.info(PubUtil.getLogFile(),"sign: " + yktOcpCltReqDTO.getSign());
        yktOcpCltReqDTO.toDataPool();
    }

    /**
     * 调用通用欠费查询
     *
     * @param reqDTO
     * @return
     */
    public OcpLppTrdLoanQryResDTO callOcpLppTrdLoanQry(OcpLppTrdLoanQryReqDTO reqDTO, String reqDate, String reqSeq, QryLimitAmtResDTO qryLimitAmtResDTO) throws Exception {
        String logFile = PubUtil.getLogFile();
        // 赋值请求报文
//        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);
        String busiNo = LocalHeadUtil.getBusiNo();//业务编号
        String studentNo = reqDTO.getPayNo();//人员编号
        JSONObject req = new JSONObject();
        req.put("schoolNo", busiNo);
        req.put("studentNo", studentNo);
        TrcLog.info(logFile,"打印请求：" + req.toJSONString());
        //加密加签处理
        encryptSign(req);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        //请求一卡通
        PubUtil.dtaCall("MLPP_OUTPUT", "YKTOcpCltCall");

        JSONObject res = new JSONObject();
        //交易后处理 解密验签
        res = verifyDecrypt();
        TrcLog.info(logFile,"查询解密返回为" + res.toJSONString());
        OcpLppTrdLoanQryResDTO resDTO = new OcpLppTrdLoanQryResDTO();
        //处理响应
        resDTO.setPayNo(res.getString("account"));
        resDTO.setName(res.getString("accountName"));
        resDTO.setBal(new BigDecimal(res.getString("accountBalance")).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue());
        JSONObject msgClob = new JSONObject();
        msgClob.put("acct_stat", res.getString("accountStatus"));
        msgClob.put("stat", res.getString("rechargeStatus"));
        msgClob.put("card_no",res.getString("account"));
        if(res.getString("accountStatus").equals("0")){
            msgClob.put("lim_tran_amt",qryLimitAmtResDTO.getSingleLimitAmt());
            msgClob.put("lim_day_amt",qryLimitAmtResDTO.getDayLimitAmt());
            msgClob.put("lim_remain_amt",qryLimitAmtResDTO.getRemainingAmt());
        }
        String jsonStr = msgClob.toJSONString();//把msgClob转成base64
        String base64Str = Base64.getEncoder().encodeToString(jsonStr.getBytes());
        TrcLog.info(logFile,"base64Str[%s]",base64Str);
        resDTO.setMsgClob(base64Str);
        return resDTO;
    }

    /**
     * 调用通用缴费
     *
     * @param reqDTO
     * @return
     */
    public OcpLppTrdPayResDTO callOcpLppTrdPay(OcpLppTrdPayReqDTO reqDTO, String reqDate, String reqSeq) throws Exception {
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        String busiNo = LocalHeadUtil.getBusiNo();//业务编号
        String studentNo = reqDTO.getPayNo();//人员编号
        double totAmt = reqDTO.getTotAmt();//充值金额
        JSONObject req = new JSONObject();
        req.put("schoolNo", busiNo);
        req.put("studentNo", studentNo);
        req.put("orderNo", reqDate + reqSeq);
        req.put("orderAmt", totAmt);
        req.put("orderRemarks", "");

        //加密加签处理
        encryptSign(req);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "YKTOcpCltCall");

        // 取输出数据对象
        JSONObject res = new JSONObject();
        //交易后处理 解密验签
        verifyDecrypt();

        return new OcpLppTrdPayResDTO();
    }

    /**
     * 调用通用缴费冲正
     *
     * @param reqDTO
     * @return
     */
    public OcpLppTrdPayRevsResDTO callOcpLppTrdPayRevs(OcpLppTrdPayRevsReqDTO reqDTO, String reqDate, String reqSeq) {
        // 赋值请求报文
        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "OcpLppTrdPayRevs");

        // 取输出数据对象
        OcpLppTrdPayRevsResDTO resDTO = new OcpLppTrdPayRevsResDTO();
        resDTO.toDto();
        return resDTO;
    }

    /**
     * 交易补打
     *
     * @param reqDTO
     * @return
     */
    public OcpLppRePrintResDTO callOcpRePrint(OcpLppRePrintReqDTO reqDTO, String reqDate, String reqSeq) {
        // 赋值请求报文
        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "OcpRePrint");

        // 取输出数据对象
        OcpLppRePrintResDTO resDTO = new OcpLppRePrintResDTO();
        resDTO.toDto();
        return resDTO;
    }

    /**
     * 三方交易状态查询
     *
     * @param reqDTO
     * @return
     */
    public OcpLppTrdQryRstResDTO callOcpLppQryRst(OcpLppTrdQryRstReqDTO reqDTO, String reqDate, String reqSeq) {
        // 赋值请求报文
        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "OcpQryRst");

        // 取输出数据对象
        OcpLppTrdQryRstResDTO resDTO = new OcpLppTrdQryRstResDTO();
        resDTO.toDto();
        return resDTO;
    }

    /**
     * 调用第三方批量文件搜索
     *
     * @param reqDTO
     * @return
     */
    public OcpLppBatFileSearchResDTO callOcpLppBatFileSearch(OcpLppBatFileSearchReqDTO reqDTO, String reqDate,
                                                             String reqSeq) {
        // 赋值请求报文
        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "OcpLppBatFileSearch");

        // 取输出数据对象
        OcpLppBatFileSearchResDTO resDTO = new OcpLppBatFileSearchResDTO();
        resDTO.toDto();
        return resDTO;
    }

    /**
     * 调用第三方批量文件搜索
     *
     * @param reqDTO
     * @return
     */
    public OcpLppBatFileGetResDTO callOcpLppBatFileGet(OcpLppBatFileGetReqDTO reqDTO, String reqDate, String reqSeq) {
        // 赋值请求报文
        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "OcpLppBatFileGet");

        // 取输出数据对象
        OcpLppBatFileGetResDTO resDTO = new OcpLppBatFileGetResDTO();
        resDTO.toDto();
        return resDTO;
    }

    /**
     * 调用第三方批量结果通知
     *
     * @param reqDTO
     * @return
     */
    public OcpLppBatRsltNoteResDTO callOcpLppBatRsltNote(OcpLppBatRsltNoteReqDTO reqDTO, String reqDate,
                                                         String reqSeq) {
        // 赋值请求报文
        reqDTO.toDataPool();
        AppHeadUtil.setReqDate(reqDate);
        AppHeadUtil.setReqSeq(reqSeq);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        PubUtil.dtaCall("MLPP_OUTPUT", "OcpLppBatRsltNote");

        // 取输出数据对象
        OcpLppBatRsltNoteResDTO resDTO = new OcpLppBatRsltNoteResDTO();
        resDTO.toDto();
        return resDTO;
    }

    /**
     * 调用第三方对账通知
     *
     * @param reqDTO
     * @return
     */
    public void callOcpSndChkFile(JSONObject reqDTO) throws Exception {

        //加密加签处理
        encryptSign(reqDTO);

        // call调用
        ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
        //请求一卡通
        PubUtil.dtaCall("MLPP_OUTPUT", "YKTOcpCltCall");

        JSONObject res = new JSONObject();
        //交易后处理 解密验签
        verifyDecrypt();
    }


    public static void main(String[] args) throws Exception {
        //1-余额查询  2-充值 3-退款 4-对账通知
        createRes("3");
    }

    private static void createRes(String s) throws Exception {
        if(s.equals("1")){
            JSONObject reqQryBal = new JSONObject();
            reqQryBal.put("returnCode", "0");
//        reqQryBal.put("returnCode", "1");
            reqQryBal.put("returnMsg", "交易成功");
            reqQryBal.put("account", "12345678");
            reqQryBal.put("accountName", "龙");
            reqQryBal.put("accountBalance", "12.96");
            reqQryBal.put("accountStatus", "0");
            reqQryBal.put("rechargeStatus", "0");
            String req = JSON.toJSONString(reqQryBal);
            // 1. AES加密生成response_biz_content
            String aesEncrypt = AESUtil.encrypt(req);
            System.out.println("response_biz_content: " + aesEncrypt);

            YKTOcpCltReqDTO yktOcpCltReqDTO = new YKTOcpCltReqDTO();
            // 2. RSA签名生成sign
            String sign = RSAUtil.sign(req);
            System.out.println("sign: " + sign);
        }else if(s.equals("2")){
            JSONObject reqQryBal = new JSONObject();
            reqQryBal.put("returnCode", "0");
//        reqQryBal.put("returnCode", "1");
            reqQryBal.put("returnMsg", "交易成功");
            reqQryBal.put("orderNo", "2025090111003359622");
            String req = JSON.toJSONString(reqQryBal);
            // 1. AES加密生成response_biz_content
            String aesEncrypt = AESUtil.encrypt(req);
            System.out.println("response_biz_content: " + aesEncrypt);
            // 2. RSA签名生成sign
            String sign = RSAUtil.sign(req);
            System.out.println("sign: " + sign);
        }else if(s.equals("3")){

            JSONObject reqQryBal = new JSONObject();
            reqQryBal.put("schoolNo", "12345678");
            reqQryBal.put("account", "600001012240100150069");
            reqQryBal.put("accountName", "生活缴费待划转款项");
            reqQryBal.put("refundBalance", "10");
            reqQryBal.put("orderNo", "2025090111003359622");
            reqQryBal.put("bankAccount", "6230730032089121");
            reqQryBal.put("bankAccName", "苏红");
            String req = JSON.toJSONString(reqQryBal);
            // 1. AES加密生成response_biz_content
            String aesEncrypt = AESUtil.encrypt(req);
            System.out.println("response_biz_content: " + aesEncrypt);
            // 2. RSA签名生成sign
            String sign = RSAUtil.sign(req);
            System.out.println("sign: " + sign);

        }


    }
}
