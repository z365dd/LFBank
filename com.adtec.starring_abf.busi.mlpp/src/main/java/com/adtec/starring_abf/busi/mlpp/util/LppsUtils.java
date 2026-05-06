package com.adtec.starring_abf.busi.mlpp.util;

import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.datapool.FieldSDO;
import com.adtec.starring.datapool.util.EnumOper;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.exception.SysErr;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.respool.ResPool;
import com.adtec.starring.respool.StarringSeq;
import com.adtec.starring.struct.data.Sql;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.tool.DTATool;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.SpringUtil;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryAcctInfoResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.fact.FActQryTranRsltResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.msg.Dx05MsgSendReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.msg.Dx05MsgSendResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.host.service.HostService;
import com.adtec.starring_abf.busi.mlpp.pub.outSvc.msg.service.MsgService;
import com.adtec.starring_abf.busi.mlpp.pub.para.dao.MlppParaDao;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.MlppParaDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.TimeCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.CustSignDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.TimeCtrlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import org.apache.commons.collections4.map.HashedMap;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.validator.GenericValidator;

import java.io.*;
import java.math.BigDecimal;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class LppsUtils {

    // 生活缴费平台渠道号
    public static final String LPPS_CHNL = "160"; //生活缴费平台
    public static final String HOST_CHNL = "800"; // 核心
    public static final String YXPT_CHNL = "125"; // 营销平台
    public static final String SJYH_CHNL = "030"; // 营销平台
    public static final String GM_CHNL = "000"; // 柜面
    public static final String POS_CHNL = "057"; // 收单

    // 生活缴费平台返回给综合前置交易成功响应码
    public static final String AIPS_CODE_SUCC = "AAAAAAAAAA";
    // 生活缴费平台返回给综合前置交易超时响应码
    public static final String AIPS_CODE_TIMEOUT = CommUtil.ERROR_TIME_OUT;
    // 生活缴费平台返回给综合前置交易失败响应码,不能区分的时候用这个
    public static final String AIPS_CODE_ERROR = CommUtil.ERROR_NORMAL;

    // 收单系统超时响应码
    public static final String POS_CODE_TIMEOUT = "cz0001";

    // 请求综合前置超时
    public static final String ZHQZ_TIME_OUT = "Sysc.E9999";
    public static final String ZHQZ_BUSI_TIME_OUT = "Busy.E9999";
    // 请求综合前置返回的目标系统超时
    public static final String DSTSYS_TIME_OUT = "Sysc.E0007";
    // 综合前置请求核心：请求发送主机成功，但接收报文失败，报错码是：00001，这个也要
    public static final String HOST_TIMEOUT = "00001";

    public static final String HOST_TIMEOUT_CONFM = "9999999999";
    //收银台接口请求超时
    public static final String POS_TIMEOUT = "ER129998";

    // 核心文件传输完成标识
    public static final String FILE_COMPLETE = "complete.txt";
    public static final String FILE_COMPLETE_CREAT = "CREAT";
    public static final String FILE_COMPLETE_ADD = "ADD";

    public static final String LPPS_FILE_PATH = System.getenv("HOME") + "/print/";

    /**
     * 综合前置访问内联公共请求字段处理
     */
    public static void aipsSetPubReqData() {
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                dtaInfo.getSvcName());

        String inElemName = svcLogic.getInElemName();

        CompSDO rootSDO = ElemUtil.getRootSDO("AIPS_XML_PUB_REQ");
        CompSDO req = ElemUtil.getRootSDO("STARRING_REQ");
        CompSDO commReq = (CompSDO) rootSDO.getValue("comm_req");
        CompSDO sysHead = (CompSDO) req.getValue("SYS_HEAD");
        CompSDO appHead = (CompSDO) req.getValue("APP_HEAD");

        sysHead.setValue("CHNL_NO", commReq.getValue("qudaohao"));
        sysHead.setValue("CHNL_SEQ", commReq.getValue("waiblius"));
        sysHead.setValue("CHNL_DATE", commReq.getValue("waibriqi"));
        // 请求ip地址，现金交易需要将源ip发送给核心，否则会 报错。
        sysHead.setValue("REQ_IP", commReq.getValue("ipdizhii"));
        // 请求组件号
        sysHead.setValue("REQ_COMP_NO", "");
        // 请求节点号
        sysHead.setValue("REQ_NODE_NO", "");
        // APP_HEAD
        appHead.setValue("BRCH", commReq.getValue("jiaoyijg"));
        appHead.setValue("TLR_NO", commReq.getValue("jiaoyigy"));
        appHead.setValue("REQ_DATE", commReq.getValue("waibriqi"));
        appHead.setValue("REQ_SEQ", commReq.getValue("waiblius"));
        // 终端号,现金交易需要传给核心
        appHead.setValue("TERM_NO", commReq.getValue("zhongdhm"));

        CompSDO reqBody = ElemUtil.getRootSDO(inElemName);
        if (isKeyExist(reqBody, "mert_no")) {
            // 业务编号
            LocalHeadUtil.setBusiNo((String) reqBody.getValue("mert_no"));
        }

        // 公共特殊字段都存在大字段中。
        try {
            Map<String, Object> map = new HashedMap<String, Object>();
            // 确认标识
            String querenbz = (String) commReq.getValue("querenbz");
            if (!StringTool.isNullOrEmpty(querenbz)) {
                map.put("querenbz", querenbz);
            }

            // 密码
            if (isKeyExist(reqBody, "pay_pwd")) {
                String pwd = (String) reqBody.getValue("pay_pwd");
                if (!StringTool.isNullOrEmpty(pwd)) {
                    map.put("pwd", pwd);
                }
            }

            // 密码校验方式
            if (isKeyExist(reqBody, "pwd_tp")) {
                String pwdTp = (String) reqBody.getValue("pwd_tp");
                if (!StringTool.isNullOrEmpty(pwdTp)) {
                    map.put("pwdTp", pwdTp);
                }
            }

            if (map.size() > 0) {
                String clob = JSON.toJSONString(map);
                String msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));
                ElemUtil.put("STARRING_REQ[0].LOCAL_HEAD[0].MSG_CLOB", msgClob);
            }
        } catch (Exception e) {
            TrcLog.error(PubUtil.getLogFile(), "设置公共请求数据异常");
        }

    }

    /**
     * 内联返回综合前置公共响应头赋值
     */
    public static void aipsSetPubResData() {

        // 协议头处理
        // 当前系统渠道号
        ElemUtil.put("AIPS_XML_RES[0].CHNL_NO", LPPS_CHNL);
        // 原渠道号
        ElemUtil.copy("AIPS_XML_REQ[0].SND_CHNL_NO", "AIPS_XML_RES[0].SND_CHNL_NO");
        // 目标渠道号为交易的发起渠道
        ElemUtil.copy("AIPS_XML_REQ[0].SND_CHNL_NO", "AIPS_XML_RES[0].APP_CHNL_NO");
        // 报文标识号 = 发起渠道（3位） + 8位日期(yyyymmdd) + 9位序号（在指定日期内唯一）
        ElemUtil.put("AIPS_XML_RES[0].MSG_NO", "");

        CompSDO rootSDO = ElemUtil.getRootSDO("AIPS_XML_PUB_RES");
        CompSDO res = ElemUtil.getRootSDO("STARRING_RES");
        CompSDO commRes = (CompSDO) rootSDO.getValue("comm_res");
        CompSDO sys = (CompSDO) rootSDO.getValue("sys");
        CompSDO sysHead = (CompSDO) res.getValue("SYS_HEAD");

        String tranStat = (String) sysHead.getValue("TRAN_STAT");
        String errCode = (String) ElemUtil.get("__PLAT_FLOW.__ERR_CODE", 0);
        String errMsg = (String) ElemUtil.get("__PLAT_FLOW.__ERR_MSG", 0);
        String retCode = (String) ((CompSDO) sysHead.getValue("TRAN_RET")).getValue("RET_CODE", 0);
        String retMsg = (String) ((CompSDO) sysHead.getValue("TRAN_RET")).getValue("RET_MSG", 0);
        if (StringTool.isNullOrEmpty(tranStat)) {
            // 超时判断
            if (SysErr.E_COMM_RECV_ERR.equals(errCode) || SysErr.E_UTIL_SOCK_READ.equals(errCode)
                    || SysErr.E_COMM_SOCK_TIMEOUT.equals(errCode) || SysErr.E_COMM_SOCK_READ.equals(errCode)
                    || SysErr.E_COMM_TRAN_TIMEOUT.equals(errCode) || SysErr.E_COMM_RECVDATA_FAIL.equals(errCode)
                    || SysErr.E_DTA_NORSPERROR.equals(errCode) || SysErr.E_COMM_SOCK_SEND.equals(errCode)
                    || SysErr.E_COMM_SEND_ERR.equals(errCode) || SysErr.E_FMT_PROCBUFFERFAILED.equals(errCode)
                    || SysErr.E_FMT_BUFFERERR.equals(errCode) || SysErr.E_DTA_NODECONN_FAILED.equals(errCode)
                    || SysErr.E_FMT_PARSEFAILED.equals(errCode)) {
                tranStat = CommUtil.TRAN_STAT_TIMEOUT;
                retCode = AIPS_CODE_TIMEOUT;
                retMsg = "交易超时";
            } else {
                tranStat = CommUtil.TRAN_STAT_FAIL;
                retCode = AIPS_CODE_ERROR;
                retMsg = errMsg;
            }
        } else {
            // 交易成功
            if (CommUtil.TRAN_STAT_SUCC.equals(tranStat)) {
                retCode = AIPS_CODE_SUCC;
                retMsg = "交易成功";
            } else if (CommUtil.TRAN_STAT_TIMEOUT.equals(tranStat)) { // 目的方返回超时
                retCode = AIPS_CODE_TIMEOUT;
                retMsg = "交易超时";
            } else {

            }
        }

        // sys头赋值
        sys.setValue("pckgsq", ElemUtil.get("__GDTA_FORMAT[0].__ESWT_SEQ"));
        sys.setValue("erorcd", retCode);
        sys.setValue("erortx", retMsg);
        sys.setValue("status", tranStat);
        // comres赋值
        CompSDO rootReq = ElemUtil.getRootSDO("AIPS_XML_PUB_REQ");
        CompSDO commReq = (CompSDO) rootReq.getValue("comm_req");
        commRes.setValue("jiaoyijg", commReq.getValue("jiaoyijg"));
        commRes.setValue("jiaoyigy", commReq.getValue("jiaoyigy"));
        commRes.setValue("jiaoyirq", commReq.getValue("jiaoyirq"));
        // 交易流水
        commRes.setValue("jiaoyils", "");
        // 会计日期
        commRes.setValue("kuaijirq", "");

        // 警告信息赋值, 后续如果有扩展，可以加在里面。
        try {
            String msgClob = ElemUtil.getString("STARRING_RES[0].LOCAL_HEAD[0].MSG_CLOB");
            if (!StringTool.isNullOrEmpty(msgClob)) {
                // 先解析msgclob
                byte[] decode = Base64.getDecoder().decode(msgClob);
                String msg = new String(decode, "UTF-8");
                JSONObject root = (JSONObject) JSONObject.parse(msg);

                String jgaobzhi = root.getString("jgaobzhi");
                if (!StringTool.isNullOrEmpty(jgaobzhi)) {
                    commRes.setValue("jgaobzhi", jgaobzhi);
                }
                JSONArray jgaoxinxArray = root.getJSONArray("jgaoxinx");
                if (jgaoxinxArray != null) {
                    for (int i = 0; i < jgaoxinxArray.size(); i++) {
                        JSONObject list = (JSONObject) jgaoxinxArray.get(i);
                        CompSDO jgList = (CompSDO) commRes.getValue("jgaoxinx", i);
                        jgList.setValue("jgaoxinx", list.getString("jgaoxinx"));
                        jgList.setValue("shoqxinx", list.getString("shoqxinx"));
                        jgList.setValue("tishxinx", list.getString("tishxinx"));
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
        }

    }

    // 调用平台接出点
    public static boolean dtaCall(String dtaName, String svcName) {
        String logFile = PubUtil.getLogFile();

        if (StringTool.isNullOrEmpty(dtaName)) {
            throw PubUtil.getBaseException("20000000", "调用dtaCall()上送接出点名称为空"); // 通用系统错误
        }
        if (StringTool.isNullOrEmpty(svcName)) {
            throw PubUtil.getBaseException("20000000", "调用dtaCall()上送服务名称为空"); // 通用系统错误
        }

        CompSDO Head = ElemUtil.getRootSDO("STARRING_REQ");
        CompSDO SysHead = (CompSDO) Head.getValue("SYS_HEAD");

        // SysHead.setValue("REQ_COMP_NO", getReqCompNo());// 请求组件号
        // SysHead.setValue("REQ_NODE_NO", getNodeNo());// 请求节点号
        // SysHead.setValue("LOG_STEP_NO", getLocalSeq());// 日志步骤号
        SysHead.setValue("REQ_SVC_CODE", DtaInfo.getInstance().getSvcName());// 请求服务码
        if (StringTool.isNullOrEmpty(SysHeadUtil.getReqIP())) {
            SysHead.setValue("REQ_IP", PubUtil.getLocalIp());// 请求ip
        }

        // if (StringTool.isNullOrEmpty((String)
        // SysHead.getValue("GLOBAL_SEQ"))) {
        // SysHead.setValue("GLOBAL_SEQ", PubUtil.getLocalSeq());// 全局流水号
        // }

        SysHead.setValue("MACH_DATE", DateTool.getNowDate());// 机器日期
        SysHead.setValue("MACH_TIME", DateTool.getCurTime());// 机器时间

        CompSDO localHead = (CompSDO) Head.getValue("LOCAL_HEAD");
        localHead.setValue("TNT_NO", PubUtil.getRentNo());// 租户

        String reqSeq = (String) SysHead.getValue("LOG_STEP_NO");
        TrcLog.info(logFile, "调用接出点[%s]服务[%s]日志步骤号[%s]...begin", dtaName, svcName, reqSeq);

        ElemUtil.delete("STARRING_RES[0].SYS_HEAD.TRAN_STAT");
        ElemUtil.delete("__PLAT_FLOW[0].__ERR_CODE[0]");
        ElemUtil.delete("__PLAT_FLOW[0].__ERR_MSG[0]");
        ElemUtil.delete("__GDTA_FORMAT[0].__ERR_RET[0]");
        ElemUtil.delete("__GDTA_FORMAT[0].__ERR_MSG[0]");
        ElemUtil.delete("STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE");
        ElemUtil.delete("STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG");
        try {
            DTATool dtaTool = (DTATool) SpringUtil.getBean("dtaTool");
            dtaTool.callOutPut(dtaName, svcName);
        } catch (Exception bex) {
            TrcLog.error(logFile, "29999998:接出点[" + dtaName + "]服务名称[" + svcName + "][" + bex.getMessage() + "]");
            String errCode = (String) ElemUtil.get("__PLAT_FLOW[0].__ERR_CODE");
            // String errMsg = (String)
            // ElemUtil.get("__PLAT_FLOW[0].__ERR_MSG");
            if (ElemUtil.isDtaTimeOut()) {// 超时
                TrcLog.error(logFile, "抛出超时异常29999998");
                ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT[0]", "T");
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", "交易通讯超时");
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", "交易通讯超时");
                ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", "交易通讯超时");
                throw PubUtil.getBaseException(CommUtil.ERROR_TIME_OUT, bex, "[" + svcName + "]交易通讯超时");
            } else {// 调度失败
                if (StringTool.isNullOrEmpty(SysHeadResUtil.getRetCode())
                        || CommUtil.ERROR_TIME_OUT.equals(SysHeadResUtil.getRetCode())) {
                    TrcLog.error(logFile, "没有错误码的情况下和错误码是超时错误码，抛出超时异常");
                    // 没有错误码的情况下和错误码是超时错误码，抛出超时异常
                    ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT[0]", "T");
                    ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_TIME_OUT);
                    ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", "交易通讯超时");
                    ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_TIME_OUT);
                    ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", "交易通讯超时");
                    ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", CommUtil.ERROR_TIME_OUT);
                    String retMsg = SysHeadResUtil.getRetMsg();
                    if (StringTool.isNullOrEmpty(retMsg)) {
                        retMsg = "交易通讯超时";
                    }
                    ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", retMsg);
                    throw PubUtil.getBaseException(CommUtil.ERROR_TIME_OUT, bex, "[" + svcName + "]交易通讯超时");
                }
                TrcLog.error(logFile, "抛出失败异常29999999errCode[" + errCode + "]");
                ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT[0]", "F");
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_SERVICE_CALL);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", "交易通讯失败" + SysHeadResUtil.getRetMsg());
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_SERVICE_CALL);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", "交易通讯失败" + SysHeadResUtil.getRetMsg());
                ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", SysHeadResUtil.getRetCode());
                ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", SysHeadResUtil.getRetMsg());
                throw new BaseException(CommUtil.ERROR_SERVICE_CALL, bex, bex.getMessage());
            }
        }
        // 判断并返回交易是否成功
        String txStat = (String) ElemUtil.trimElem("STARRING_RES[0].SYS_HEAD.TRAN_STAT");
        TrcLog.info(logFile, "txStat=" + txStat);
        if (!"S".equals(txStat)) {
            CompSDO out = (CompSDO) ElemUtil.getRootSDO("STARRING_RES");
            CompSDO sysHeadRes = (CompSDO) out.getValue("SYS_HEAD");
            CompSDO txRet = (CompSDO) sysHeadRes.getValue("TRAN_RET");
            String errCode = txRet.getValue("RET_CODE") == null ? "" : (String) txRet.getValue("RET_CODE");
            String errMsg = txRet.getValue("RET_MSG") == null ? "" : (String) txRet.getValue("RET_MSG");

            ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", errCode);
            ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", errMsg);

            if ("T".equals(txStat.trim())) {
                TrcLog.error(logFile, "29999998:接出点[" + dtaName + "]服务名称[" + svcName + "][T]");
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", errMsg);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", errMsg);
                throw new BaseException(CommUtil.ERROR_TIME_OUT,
                        "" + dtaName + ":" + svcName + "|" + errCode + ":" + errMsg);
            } else {

                TrcLog.error(logFile, "29999999:接出点[" + dtaName + "]服务名称[" + svcName + "][" + errCode + errMsg + "]");
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_SERVICE_CALL);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", errMsg);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_SERVICE_CALL);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", errMsg);
                throw new BaseException(CommUtil.ERROR_SERVICE_CALL,
                        "" + dtaName + ":" + svcName + "|" + errCode + ":" + errMsg);
            }
        }
        TrcLog.info(logFile, "调用接出点[%s]服务[%s]...end", dtaName, svcName);

        return "S".equals(txStat);
    }

    /**
     * 缴费实际规则校验
     *
     * @param date
     * @param ruleTp
     */
    public static void chkTimeCtrlValidDateFormat(String date, String ruleTp) {
        String format = "";
        if ("1".equals(ruleTp)) {
            format = "HH:mm";
        } else if ("2".equals(ruleTp)) {
            format = "dd";
        } else if ("3".equals(ruleTp)) {
            format = "yyyy-MM-dd HH:mm";
        } else {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "日期格式不正确");

        }
        if (!GenericValidator.isDate(date, format, true)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "日期格式不正确");
        }
    }

    public static boolean isValidDateFormat(String date, String format) {
        return GenericValidator.isDate(date, format, true);
    }

    public static boolean isKeyExist(CompSDO compSDO, String key) {
        return ElemUtil.isKeyExist(compSDO, key);
    }

    /**
     * 判断业务是否能执行
     *
     * @param busiNo 业务编号，商户号
     * @return
     */
    public static void chkBusiTimeCtrl() {
//		String logFile = PubUtil.getLogFile();
//		if (StringTool.isNullOrEmpty(busiNo)) {
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号/商户号不能为空");
//		}

        String svcName = (String) ElemUtil.get("__GDTA_FORMAT[0].__GDTA_SVCNAME");
        String flg = EnumOper.getEnumValue("BUSI_TIME_CTRL", svcName);
        // 枚举文件中配置了服务码，枚举值为1，则代表校验
        if (!"1".equals(flg)) {
            return;
        }

        String busiNo = LocalHeadUtil.getBusiNo();
        if (StringTool.isNullOrEmpty(busiNo)) {
            return;
        }
        TimeCtrlDO timeCtrlDO = TimeCtrlDao.getInstance().getTimeCtrlDO(busiNo);
        if (timeCtrlDO == null) {
            return;
        }

        String format = "";
        String nowDateTime = "";
        String strTime = timeCtrlDO.getStrTime();
        String endTime = timeCtrlDO.getEndTime();

        if (TimeCtrlDO.RULE_TIME.equals(timeCtrlDO.getRuleTp())) {
            format = "HH:mm";
        } else if (TimeCtrlDO.RULE_DATE.equals(timeCtrlDO.getRuleTp())) {
            format = "dd";
        } else if (TimeCtrlDO.RULE_DATE_TIME.equals(timeCtrlDO.getRuleTp())) {
            format = "yyyy-MM-dd HH:mm";
        }
        nowDateTime = DateTool.getNowDateByFmt(format);
//		TrcLog.info(logFile, "nowTime=" + nowDateTime);
        // 时间或者日期模式，不涉及跨日问题。
        if (endTime.compareTo(strTime) >= 0) {
            if (nowDateTime.compareTo(strTime) >= 0 && nowDateTime.compareTo(endTime) <= 0) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当前时间不允许做交易");
            }
        } else {
            if (nowDateTime.compareTo(strTime) >= 0 || nowDateTime.compareTo(endTime) <= 0) {
                throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "当前时间不允许做交易");
            }
        }
    }

    /**
     * 获取平台流水号
     *
     * @return
     */
    public static String getPlowSeq() {
        return (String) ElemUtil.get("__PLAT_FLOW.__FLOW_SEQ", 0);
    }

    /**
     * 交易成功后公共字段统一赋值
     */
    public static void SvcSucc() {
        ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT", CommUtil.TRAN_STAT_SUCC);
        ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_RET[0].RET_CODE", CommUtil.SUCCESS_CODE);
        ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_RET[0].RET_MSG", "交易成功");
        ElemUtil.put("STARRING_RES[0].APP_HEAD[0].RESP_SEQ", getPlowSeq());
        ElemUtil.put("STARRING_RES[0].APP_HEAD[0].RESP_DATE", DateTool.getNowDate());
    }

    /**
     * 调用综合前置dta通讯
     *
     * @param dtaName
     * @param svcName
     * @return
     */
    public static boolean aipsDtaCall(String dtaName, String svcName) {
        String logFile = PubUtil.getLogFile();

        if (StringTool.isNullOrEmpty(dtaName)) {
            throw PubUtil.getBaseException("20000000", "调用dtaCall()上送接出点名称为空"); // 通用系统错误
        }
        if (StringTool.isNullOrEmpty(svcName)) {
            throw PubUtil.getBaseException("20000000", "调用dtaCall()上送服务名称为空"); // 通用系统错误
        }

//		CompSDO Head = ElemUtil.getRootSDO("STARRING_REQ");
//		CompSDO SysHead = (CompSDO) Head.getValue("SYS_HEAD");
//
//		SysHead.setValue("REQ_SVC_CODE", DtaInfo.getInstance().getSvcName());// 请求服务码
//		if (StringTool.isNullOrEmpty(SysHeadUtil.getReqIP())) {
//			SysHead.setValue("REQ_IP", PubUtil.getLocalIp());// 请求ip
//		}
//
//		String reqSeq = (String) SysHead.getValue("LOG_STEP_NO");
//		TrcLog.info(logFile, "调用接出点[%s]服务[%s]日志步骤号[%s]...begin", dtaName, svcName, reqSeq);
        ElemUtil.delete("STARRING_RES[0].SYS_HEAD.TRAN_STAT");
        ElemUtil.delete("__PLAT_FLOW[0].__ERR_CODE[0]");
        ElemUtil.delete("__PLAT_FLOW[0].__ERR_MSG[0]");
        ElemUtil.delete("__GDTA_FORMAT[0].__ERR_RET[0]");
        ElemUtil.delete("__GDTA_FORMAT[0].__ERR_MSG[0]");
        ElemUtil.delete("STARRING_RES[0].SYS_HEAD[0].TRAN_RET[0].RET_CODE");
        ElemUtil.delete("STARRING_RES[0].SYS_HEAD[0].TRAN_RET[0].RET_MSG");
        try {
            DtaInfo.getInstance().getDrqInfo().setDrqErrNo(0);
            DTATool dtaTool = (DTATool) SpringUtil.getBean("dtaTool");
            dtaTool.call(dtaName, svcName);
        } catch (Exception bex) {
            TrcLog.error(logFile, "29999998:接出点[" + dtaName + "]服务名称[" + svcName + "][" + bex.getMessage() + "]");
            String errCode = (String) ElemUtil.get("__PLAT_FLOW[0].__ERR_CODE");
            // 未收到综合前置响应的情况下，判断交易是否超时
//			if (ElemUtil.isDtaTimeOut()) {// 超时
            if (SysErr.E_COMM_RECV_ERR.equals(errCode) || SysErr.E_UTIL_SOCK_READ.equals(errCode)
                    || SysErr.E_COMM_SOCK_TIMEOUT.equals(errCode) || SysErr.E_COMM_SOCK_READ.equals(errCode)
                    || SysErr.E_COMM_TRAN_TIMEOUT.equals(errCode) || SysErr.E_COMM_RECVDATA_FAIL.equals(errCode)
                    || SysErr.E_DTA_NORSPERROR.equals(errCode) || SysErr.E_COMM_SOCK_SEND.equals(errCode)
                    || SysErr.E_COMM_SEND_ERR.equals(errCode) || SysErr.E_FMT_PROCBUFFERFAILED.equals(errCode)
                    || SysErr.E_FMT_BUFFERERR.equals(errCode) || SysErr.E_DTA_NODECONN_FAILED.equals(errCode)
                    || SysErr.E_FMT_PARSEFAILED.equals(errCode)) {
                TrcLog.error(logFile, "抛出超时异常29999998");
                ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT[0]", "T");
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", "交易通讯超时");
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_TIME_OUT);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", "交易通讯超时");
                throw PubUtil.getBaseException(CommUtil.ERROR_TIME_OUT, "请求服务" + svcName + "交易通讯超时");
            } else {// 调度失败
                TrcLog.error(logFile, "抛出失败异常29999999errCode[" + errCode + "]");
                ElemUtil.put("STARRING_RES[0].SYS_HEAD[0].TRAN_STAT[0]", "F");
                ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_SERVICE_CALL);
                ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", "交易通讯失败");
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_SERVICE_CALL);
                ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", "交易通讯失败");
                throw new BaseException(CommUtil.ERROR_SERVICE_CALL, bex.getMessage());
            }
        }

        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                dtaInfo.getSvcName());

        String outElemName = svcLogic.getOutElemName();
        String errCode = (String) ElemUtil.get(outElemName + "." + svcName + "_PUB_RES.sys.erorcd", 0);
        String errMsg = (String) ElemUtil.get(outElemName + "." + svcName + "_PUB_RES.sys.erortx", 0);
        if (errMsg == null) {
            errMsg = "";
        }
        CompSDO res = (CompSDO) ElemUtil.getRootSDO(outElemName);

        CompSDO root = (CompSDO) res.getValue(svcName + "_PUB_RES");
        CompSDO commRes = (CompSDO) root.getValue("comm_res");

        // 收到 综合前置应答情况下，判断业务是否超时。
        TrcLog.info(logFile, "errCode=" + errCode);
        if (!AIPS_CODE_SUCC.equals(errCode)) {
            ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", errCode);
            ElemUtil.put("IN_STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", errMsg);
            ElemUtil.put("STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_CODE", errCode);
            ElemUtil.put("STARRING_RES[0].SYS_HEAD.TRAN_RET[0].RET_MSG", errMsg);

			/* 如果核心返回警告信息，需要原样返回给渠道,都通过local_head的大字段进行传递 */
			try {
				Map<String, Object> map = new HashedMap<String, Object>();
				String jgaobzhi = (String) commRes.getValue("jgaobzhi");
				if (!StringTool.isNullOrEmpty(jgaobzhi)) {
					map.put("jgaobzhi", jgaobzhi);
					FieldSDO jgaoxinx = commRes.getItemList().get("jgaoxinx");
					ArrayList<Map<String, Object>> list = new ArrayList<Map<String, Object>>();
					if (jgaoxinx != null) {
						List<Object> jgaoxinxList = jgaoxinx.get();
						for (int i = 0; i < jgaoxinxList.size(); i++) {
							CompSDO jgxx = (CompSDO) jgaoxinxList.get(i);
							Map<String, Object> jgxxMap = new HashedMap<>();
							jgxxMap.put("jgaoxinx", jgxx.getValue("jgaoxinx"));
							jgxxMap.put("shoqxinx", jgxx.getValue("shoqxinx"));
							jgxxMap.put("tishxinx", jgxx.getValue("tishxinx"));
							list.add(jgxxMap);
						}
					}
					map.put("jgaoxinx", list);
				}
				if (map.size() > 0) {
					String clob = JSON.toJSONString(map);
					String msgClob = new String(Base64.getEncoder().encodeToString(clob.getBytes()));

					ElemUtil.put("STARRING_RES[0].LOCAL_HEAD[0].MSG_CLOB", msgClob);
				}
			} catch (Exception e) {
				TrcLog.error(logFile, "发现异常");
			}

			// 特殊超时响应码判断
			if (POS_CODE_TIMEOUT.equals(errCode) || ZHQZ_TIME_OUT.equals(errCode) || DSTSYS_TIME_OUT.equals(errCode)
					|| ZHQZ_BUSI_TIME_OUT.equals(errCode)
					|| (HOST_TIMEOUT.equals(errCode) && !errMsg.contains("无法连接应用服务器"))
                    || (HOST_TIMEOUT_CONFM.equals(errCode)) || POS_TIMEOUT.equals(errCode)) {
			    //新增1650判斷
			    if ((ZHQZ_TIME_OUT.equals(errCode) || DSTSYS_TIME_OUT.equals(errCode)
                        || ZHQZ_BUSI_TIME_OUT.equals(errCode)) && svcName.equals("HOST_1650") ){
                    String outElemName1 = svcLogic.getOutElemName();
                    CompSDO res1 = ElemUtil.getRootSDO(outElemName1);
                    CompSDO resRoot = (CompSDO) res1.getValue(svcName + "_PUB_RES");
                    CompSDO resComm = (CompSDO) resRoot.getValue("comm_res");
                    // 核心系统账务日期，取jiaoyirq
                    String hostDate = (String) resComm.getValue("jiaoyirq");
                    String hostSeq = (String) resComm.getValue("jiaoyils");
                    try{
                        qryHostStat(hostDate,hostSeq);
                    }catch (Exception qryEx){
                        TrcLog.info(logFile,"响应信息："+qryEx.getMessage());
                        throw qryEx;
                    }
                }else {
                    TrcLog.error(logFile, "29999998:接出点[" + dtaName + "]服务名称[" + svcName + "][T]");
                    ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_TIME_OUT);
                    ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", errMsg);
                    ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_TIME_OUT);
                    ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", errMsg);
                    throw new BaseException(CommUtil.ERROR_TIME_OUT, "目的服务：" + svcName + "," + errCode + ":" + errMsg);
                }

			} else {
				TrcLog.error(logFile, "29999999:接出点[" + dtaName + "]服务名称[" + svcName + "][" + errCode + errMsg + "]");
				ElemUtil.put("__PLAT_FLOW[0].__ERR_CODE[0]", CommUtil.ERROR_SERVICE_CALL);
				ElemUtil.put("__PLAT_FLOW[0].__ERR_MSG[0]", errMsg);
				ElemUtil.put("__GDTA_FORMAT[0].__ERR_RET[0]", CommUtil.ERROR_SERVICE_CALL);
				ElemUtil.put("__GDTA_FORMAT[0].__ERR_MSG[0]", errMsg);
				throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "请求服务" + svcName + "," + errMsg);
			}
		}
		TrcLog.info(logFile, "调用接出点[%s]服务[%s]...end", dtaName, svcName);

        return AIPS_CODE_SUCC.equals(errCode);
    }

    /**
     * 设置请求综合前置公共报文头
     *
     * @param platDate
     * @param platSeq
     * @param svcName
     * @param svcNameDesc
     */
    public static void setAipsReqHead(String platDate, String platSeq, String svcName, String svcNameDesc) {
//		CompSDO req = ElemUtil.getRootSDO("AIPS_XML_PUB_REQ");
        DtaInfo dtaInfo = DtaInfo.getInstance();
        SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
                dtaInfo.getSvcName());

        String inElemName = svcLogic.getInElemName();
        CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);

        CompSDO req = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
        CompSDO commReq = (CompSDO) req.getValue("comm_req");
        commReq.setValue("farendma", "9999"); // 法人代码
        commReq.setValue("jiaoyirq", platDate); //
        // 渠道号，机构号，柜员号都用发起渠道的。如果是行外发起或者我们自己发起的话使用自己的渠道。
        // 日终对账生活不能根据渠道号对账，统一根据业务种类编号去对账。
        if (StringTool.isNullOrEmpty(SysHeadUtil.getChnlNo())) {
            commReq.setValue("qudaohao", LppsUtils.LPPS_CHNL);
        } else {
            commReq.setValue("qudaohao", SysHeadUtil.getChnlNo());
        }
        if (StringTool.isNullOrEmpty(AppHeadUtil.getTlrNo())) {
            commReq.setValue("jiaoyigy", getTlrNo()); // 交易柜员，从核心配置好的50个柜员总获取，同一时刻不能取同一个柜员
        } else {
            commReq.setValue("jiaoyigy", AppHeadUtil.getTlrNo()); // 交易柜员，从核心配置好的50个柜员总获取，同一时刻不能取同一个柜员
        }
        if (StringTool.isNullOrEmpty(AppHeadUtil.getBrch())) {
            commReq.setValue("jiaoyijg", ResPool.configMap.get("LPPS_BRCH")); // 交易机构 暂时赋值固定，！！！！！！！！后续修改。
        } else {
            commReq.setValue("jiaoyijg", AppHeadUtil.getBrch()); // 交易机构 暂时赋值固定，！！！！！！！！后续修改。
        }

        String dstSvcname = svcName;
        TrcLog.info(PubUtil.getLogFile(),"dstSvcname[%s]",dstSvcname);
        // 调用核心的交易码需要将HOST_替换掉。
        dstSvcname = svcName.replace("HOST_", "");
        TrcLog.info(PubUtil.getLogFile(),"dstSvcname[%s]",dstSvcname);
        // jiaoyima和waibclma必须上送，否则核心冲正的时候会报错，冲正不成功。
        commReq.setValue("jiaoyima", dstSvcname); // 交易码
        commReq.setValue("waibclma", dstSvcname); // 第三方交易码
        commReq.setValue("waibjymc", svcNameDesc); // 第三方交易名称
        commReq.setValue("waiblius", platSeq); // 第三方流水号
        commReq.setValue("waibriqi", platDate); // 第三方日期
        if (svcName.contains("1650") || svcName.contains("1692") || svcName.contains("1600")) { // 通用缴费、冲正、批量代扣
            commReq.setValue("jiaoyilx", "1"); // 交易类型, 0--查询类交易 1--金融类交易 2--维护类交易
        } else {
            commReq.setValue("jiaoyilx", "0");
        }
        // IP地址, 如果是现金交易必须传柜面上送的ip地址，否则报错。
        commReq.setValue("ipdizhii", SysHeadUtil.getReqIP());
        // 终端号,现金交易必须上送。
        commReq.setValue("zhongdhm", AppHeadUtil.getTermNo());

        String querenbz = "";
        try {
            String msgClob = ElemUtil.getString("STARRING_REQ[0].LOCAL_HEAD[0].MSG_CLOB");
            if (!StringTool.isNullOrEmpty(msgClob)) {
                // 先解析msgclob
                byte[] decode = Base64.getDecoder().decode(msgClob);
                String msg = new String(decode, "UTF-8");
                JSONObject root = (JSONObject) JSONObject.parse(msg);
                querenbz = root.getString("querenbz");
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
        }
        commReq.setValue("querenbz", querenbz); // 确认标志

        commReq.setValue("yanyinjg", ""); // 验印结果
        commReq.setValue("sfzhecjg", ""); // 身份证核查结果
        commReq.setValue("ercdxinx", ""); // 二磁道信息
        commReq.setValue("sacdxinx", ""); // 三磁道信息
        commReq.setValue("f55yxinx", ""); // F55域信息
        commReq.setValue("f55yzrxx", ""); // F55域(转入)信息
        commReq.setValue("iccdsybs", ""); // IC卡使用标识
        commReq.setValue("zhaiyodm", ""); // 摘要代码
        commReq.setValue("zhaiyoms", ""); // 摘要描述
        commReq.setValue("shoqlius", ""); // 授权流水号
        commReq.setValue("shoqguiy", ""); // 授权柜员
        commReq.setValue("shoqmima", ""); // 授权密码
        commReq.setValue("shoqjibe", ""); // 授权级别
        commReq.setValue("shoqfshi", ""); // 授权方式
        commReq.setValue("shoqjigo", ""); // 授权机构
        commReq.setValue("shoqjgjb", ""); // 授权机构级别
        commReq.setValue("shoqxinx", ""); // 授权信息
        commReq.setValue("ycsqbzhi", ""); // 远程授权标志
        commReq.setValue("shoqbzhi", ""); // 授权标志
        commReq.setValue("hejijine", ""); // 总金额
        commReq.setValue("zongbshu", ""); // 总笔数
        commReq.setValue("jiangjbz", ""); // 降级卡标志0--否 1--是
        commReq.setValue("kaxulieh", ""); // 卡序列号
        commReq.setValue("youwkabz", ""); // 有无卡标志
        // jiamixxlst
        // 加密信息列表。下面这两个字段名要和报文体送核心的字段名一致，如果不一致，请在调用核心的交易里面把这两个字段值覆盖掉，不要修改此处的值。
        CompSDO jiamixxlst = (CompSDO) commReq.getValue("jiamixxlst", 0);
        jiamixxlst.setValue("jiamizdm", "kehuzhao");
        jiamixxlst.setValue("mimazidm", "jiaoymma");

        CompSDO sysReq = (CompSDO) req.getValue("sys");
        TrcLog.info(PubUtil.getLogFile(),"dstSvcname[%s]",dstSvcname);
        sysReq.setValue("prcscd", dstSvcname); // 交易码
        TrcLog.info(PubUtil.getLogFile(),"prcscd[%s]",sysReq.getValue("prcscd"));
        sysReq.setValue("debug", "0"); // 调试标志
        sysReq.setValue("timeout", "0"); // 交易超时时间

        // 公共协议报文头AIPS_XML_REQ
        // 报文标识号
        ElemUtil.put("AIPS_XML_CLT_REQ[0].MSG_NO", "");
        // 发起系统标识
        String srcChnl = SysHeadUtil.getChnlNo();
        if (StringTool.isNullOrEmpty(srcChnl)) {
            srcChnl = LppsUtils.LPPS_CHNL;
        }
        ElemUtil.put("AIPS_XML_CLT_REQ[0].SND_CHNL_NO", srcChnl);
        // 当前交易系统
        ElemUtil.put("AIPS_XML_CLT_REQ[0].CHNL_NO", LppsUtils.LPPS_CHNL);
        // 目标系统, 从枚举文件中获取，默认核心
        String dstChnl = EnumOper.getEnumValue("CHNL_SVC_MAP", dstSvcname);
        if (StringTool.isNullOrEmpty(dstChnl)) {
            dstChnl = LppsUtils.HOST_CHNL;
        }
        //如果是调用收银台接口 目标渠道号改为收单系统
        if ("P04MC101".equals(svcName) || "T00AP006".equals(svcName)) {
            dstChnl = LppsUtils.POS_CHNL;
        }
        ElemUtil.put("AIPS_XML_CLT_REQ[0].APP_CHNL_NO", dstChnl);
        ElemUtil.put("AIPS_XML_CLT_REQ[0].SVC_NAME", dstSvcname);
        // 核对密码标识0-有；1-无
        ElemUtil.put("AIPS_XML_CLT_REQ[0].CHK_PWD_FLG", "");
    }

    /**
     * 获取柜员号。
     * <p>
     * 由于调用核心使用的柜员不能并发，首先会在核心申请一批柜员号，每次交易从这批柜员中获取一个。
     * <p>
     * 使用了流水号可以并发不重复的原理进行轮训柜员。
     *
     * @return
     */
    public static String getTlrNo() {
        String tlrNo = ResPool.configMap.get("LPPS_FIRST_TLR_NO");
        // 虚拟柜员的总个数
        String totNum = ResPool.configMap.get("LPPS_TLR_NO_NUM");
        int num = Integer.parseInt(totNum);
        // 3号流水，专门用来生成柜员序号；若有其他机器要使用，根据实际情况进行配置对应的专用流水号
        int seq = StarringSeq.getCustomSeq("3");
        int len = totNum.length();
        String no = String.format("%0" + len + "d",
                seq % num + Integer.parseInt(tlrNo.substring(tlrNo.length() - len)));
        tlrNo = tlrNo.substring(0, tlrNo.length() - len) + no;
        return tlrNo;
    }

    /**
     * 创建文件目录
     *
     * @param filePath
     */
    public static void creatFilePath(String filePath) {
        try {
            filePath = filePath.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
                    .replace("..", "");
            File path = new File(filePath);
            if (!path.exists()) {
                path.mkdirs();
            }
        } catch (Exception e) {
            throw PubUtil.getBaseException("20000010", e.getMessage());
        }
    }

    /**
     * 金额分转换为元
     *
     * @param str
     * @return
     */
    public static double FenToYuan(String str) {
        BigDecimal b1 = new BigDecimal(str);
        BigDecimal b2 = new BigDecimal(100);
        double amt = b1.divide(b2).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
        return amt;
    }

    /**
     * 金额元转分 一定要用BigDecimal去转换，否则出现精度错误。
     *
     * @param orgAmt
     * @return
     */
    public static String YuanToFen(double orgAmt) {
//		long amt = (long) (orgAmt * 100);
//		return String.valueOf(amt);
        String amt = new BigDecimal(orgAmt).multiply(new BigDecimal(100)).setScale(0, BigDecimal.ROUND_HALF_UP)
                .toString();
        return amt;
    }

    /**
     * 从行内ftp下载文件
     *
     * @param localPath     本地路径，不包括文件名
     * @param remotFilePath 需要下载的文件目录，绝对路径
     */
    public static void ftpBankdownloadFile(String localPath, String remotFilePath, String encoding) {
        String ip = ResPool.configMap.get("BANK_FTP_IP");
        int port = 21;
        if (ResPool.configMap.get("BANK_FTP_PORT") != null) {
            port = Integer.parseInt(ResPool.configMap.get("BANK_FTP_PORT"));
        }
        String user = ResPool.configMap.get("BANK_FTP_USER");
        String pwd = ResPool.configMap.get("BANK_FTP_PWD");
        String flg = ResPool.configMap.get("BANK_FTP_PASV");
        boolean pasv = "0".equals(flg) ? false : true;
        String fileName = remotFilePath.indexOf('/') != -1 ? remotFilePath.substring(remotFilePath.lastIndexOf('/') + 1)
                : remotFilePath;
        String remotPath = remotFilePath.indexOf('/') != -1 ? remotFilePath.substring(0, remotFilePath.lastIndexOf('/'))
                : "";
        FtpUtil.downloadFtpFile(ip, user, pwd, port, remotPath, localPath, fileName, encoding, pasv);

    }

    /**
     * 从行内ftp上传文件
     *
     * @param localFilePath 本地路径包括文件名
     * @param remotFilePath 需要上传文件目录，如果目标路径在用户主目录下可以使用相对路径，相对路径的话不要以/开头 否则必须使用绝对路径,
     *                      路径以/开头，
     */
    public static void ftpBankUploadFileNew(String localFilePath, String remotFilePath, String encoding) {
        String ip = ResPool.configMap.get("BANK_FTP_IP");
        int port = 21;
        if (ResPool.configMap.get("BANK_FTP_PORT") != null) {
            port = Integer.parseInt(ResPool.configMap.get("BANK_FTP_PORT"));
        }
        String user = ResPool.configMap.get("BANK_FTP_USER");
        String pwd = ResPool.configMap.get("BANK_FTP_PWD");
        String flg = ResPool.configMap.get("BANK_FTP_PASV");
        boolean pasv = "0".equals(flg) ? false : true;
        String fileName = localFilePath.indexOf('/') != -1 ? localFilePath.substring(localFilePath.lastIndexOf('/') + 1)
                : localFilePath;
        FtpUtil.uploadFtpFile(ip, user, pwd, port, remotFilePath, localFilePath, fileName, encoding, pasv);
    }

    /**
     * 获取目录下文件列表
     *
     * @param remoteFilePath
     * @param pattern
     * @return
     */
    public static List<String> ftpBankListFile(String remoteFilePath, String pattern) {
        FTPClient ftpClient = FtpUtil.getFtpClient();
        if (StringTool.isNullOrEmpty(pattern)) {
            pattern = "*";
        }
        return FtpUtil.getFileNameListFromFTP(ftpClient, remoteFilePath, pattern);
    }

    /**
     * 创建或者追加文件完成标识。与核心批量文件交互，需要将批量文件传输完成后， 必须在批量文件目录的complete.txt文件追加待处理批量文件名
     *
     * @param fullFilePath
     * @param dstFileName
     * @throws Exception
     */
    public static void crtAddCompFile(String fullFilePath, String dstFileName) throws Exception {
        fullFilePath = fullFilePath.replace("\\", File.separator).replace("/", File.separator).replace("%", "")
                .replace("..", "");
        File file = new File(fullFilePath);
        RandomAccessFile raf = null;
        try {
            raf = new RandomAccessFile(file, "rw");
            raf.seek(raf.length()); // 将文件指针移到文件末尾
            StringBuilder sb = new StringBuilder();
            sb.append("\n").append(dstFileName).append(":");
            sb.append(DateTool.getNowDateByFmt("yyyy-MM-dd HH:mm:ss"));
            sb.append("\n");
            raf.write(sb.toString().getBytes());
        } catch (Exception e) {
            throw e;
        } finally {
            try {
                if (raf != null) {
                    raf.close();
                }
            } catch (IOException e) {
                TrcLog.error(PubUtil.getLogFile(), "发现异常");
            }
        }
    }

    /*
     * 创建本地核心文件相关目录
     */
    public static String getHostLocalFilePath(String date) {
        String path = System.getenv("HOME") + "/print/" + date + "/host/";
        creatFilePath(path);
        return path;
    }

    /*
     * 创建本地营销文件相关目录
     */
    public static String getDctLocalFilePath(String date) {
        String path = System.getenv("HOME") + "/print/" + date + "/dct/";
        creatFilePath(path);
        return path;
    }

    /*
     * 创建本地三方文件相关目录
     */
    public static String getOthLocalFilePath(String date, String sys) {
        String path = System.getenv("HOME") + "/print/" + date + "/" + sys + "/";
        creatFilePath(path);
        return path;
    }

    /**
     * 获取生活缴费平台行内ftp用户主目录
     *
     * @return
     */
    public static String getBankFtpMainPath() {
        String path = ResPool.configMap.get("LPPS_USER_PATH");
        if (!path.endsWith(File.separator)) {
            path = path + File.separator;
        }
        return path;
    }

    /**
     * 获取三方文件上传至行内ftp服务器目录
     *
     * @return
     */
    public static String getBankFtpMainPathForOth(String date, String sys) {
        String path = ResPool.configMap.get("LPPS_USER_PATH") + File.separator + "date" + File.separator + sys
                + File.separator;
        return path;
    }

    /**
     * 发送告警短信
     *
     * @param msgData
     */
    public static Dx05MsgSendResDTO sendWarnMsg(String msgData, String reqDate, String reqSeq) {
        Dx05MsgSendReqDTO reqDTO = new Dx05MsgSendReqDTO();
        // 亿美短信公钥
        reqDTO.setPublicKey(ResPool.configMap.get("MSG_PUBLIC_KEY"));
        // 签名信息
        reqDTO.setSign(ResPool.configMap.get("MSG_SIGN"));
        // 是否加密false
        reqDTO.setEncry("false");
        if (StringTool.isNullOrEmpty(reqDate)) {
            reqDTO.setReqDate(DateTool.getNowDate());
        } else {
            reqDTO.setReqDate(reqDate);
        }
        if (StringTool.isNullOrEmpty(reqSeq)) {
            reqDTO.setReqSeq(LppsUtils.getLfBankSeq());
        } else {
            reqDTO.setReqSeq(reqSeq);
        }
        // 手机号列表,从参数表中获取。多个手机号用英文逗号分隔。
//		String phoneList = ResPool.configMap.get("PHONE_LIST");
        MlppParaDO mlppParaDO = MlppParaDao.getInstance().getMlppParaDO("WARN_PHONE");
        if (null == mlppParaDO) {
            return null;
        }
        String phoneList = mlppParaDO.getParaVal();
        if (!StringTool.isNullOrEmpty(phoneList)) {
            String[] arr = phoneList.split(",", -1);
            StringBuilder sb = new StringBuilder();
            sb.append("{&quot;mobiles&quot;:[");
            for (int i = 0; i < arr.length; i++) {
                if (!StringTool.isNullOrEmpty(arr[i]) && arr[i].length() == 11) {
                    if (i > 0) {
                        sb.append(",");
                    }
                    sb.append("&quot;").append(arr[i].trim()).append("&quot;");
                }
            }
            sb.append("],&quot;smscontent&quot;:&quot;").append(msgData).append("&quot;}");
//			String data = String.format("{&quot;mobiles&quot;:[&quot;%s&quot;],&quot;smscontent&quot;:&quot;%s&quot;}",
//					phoneList, msgData);
            String data = sb.toString();
            reqDTO.setSmsgData(data);
            Dx05MsgSendResDTO dx05ResDto = MsgService.getInstance().callYmMsgSend(reqDTO);
            return dx05ResDto;
        }
        return null;
    }

    /**
     * 检查支付交易，账户余额是否充足
     *
     * @param acct
     * @param tranAmt
     * @return
     */
    public static boolean chkAcctBalIsCanPay(String acct, double tranAmt, FActQryAcctInfoResDTO resDTO) {
        String logFile = PubUtil.getLogFile();
        try {
            FActQryAcctInfoReqDTO reqDTO = new FActQryAcctInfoReqDTO();
            reqDTO.setAcct(acct);
            resDTO = HostService.getInstance().callFActQryAcctInfo(reqDTO);
            // 内部户
            if (FActQryAcctInfoResDTO.INNER_ACCT.equals(resDTO.getAcctMode())) {
                TrcLog.info(logFile, "内部账户，余额方向：" + resDTO.getIntrmAcctBalTp());
//				// 不是贷方余额
//				if (!"1".equals(resDTO.getIntrmAcctBalTp())) {
//					return false;
//				}
                double bal = resDTO.getIntrmAcctBal();
                TrcLog.info(logFile, "内部账户，余额：" + bal + ",交易金额：" + tranAmt);

                if (new BigDecimal(bal).setScale(2, BigDecimal.ROUND_HALF_UP)
                        .compareTo(new BigDecimal(tranAmt).setScale(2, BigDecimal.ROUND_HALF_UP)) >= 0) {
                    return true;
                } else {
                    return false;
                }
            } else {
                if (resDTO.getList().size() > 0) {
                    for (int i = 0; i < resDTO.getList().size(); i++) {
                        // 获取主账户的余额
                        if ("0001".equals(resDTO.getList().get(i).getAcctSer())) {
                            double valBal = resDTO.getList().get(0).getValBal();
                            if (new BigDecimal(valBal).setScale(2, BigDecimal.ROUND_HALF_UP)
                                    .compareTo(new BigDecimal(tranAmt).setScale(2, BigDecimal.ROUND_HALF_UP)) >= 0) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace(BaseLog.getExpOut());
            if (e instanceof BaseException) {
                throw e;
            } else {
                throw PubUtil.getBaseException("81001004", e.getMessage());
            }
        }
        return false;
    }

    /**
     * 获取银行交易流水 3位渠道号+8位日期+6位时间+1位节点+6位自增流水号
     *
     * @return
     */
    public static String getLfBankSeq() {

        String bankSeq = "";
        String dateTime = DateTool.getCurDateTimeNoSeparator();
        // 2号流水，行内流水号
        int seq = StarringSeq.getCustomSeq("2");
        // 获取1位节点号
//		DtaInfo dtaInfo = DtaInfo.getInstance();
//		String node = dtaInfo.getDtaName();
        // 环境变量配置机器id
        String node = System.getenv("MACH_ID");
        if (StringTool.isNullOrEmpty(node)) {
            SecureRandom rand = new SecureRandom();
            int i = rand.nextInt(9);
            node = String.valueOf(i);
            bankSeq = String.format("%s%s%s%06d", LPPS_CHNL, dateTime, node, System.currentTimeMillis() % 1000000);
        } else {
            bankSeq = String.format("%s%s%s%06d", LPPS_CHNL, dateTime, node, seq);
        }
        return bankSeq;
    }

    /**
     * 使用1号流水号生成器 获取银行交易流水2位节点号+9位时分秒毫秒+ 9位递增流水号
     *
     * @return
     */
    public static String getPlatSeq() {

        String platSeq = "";
//		String dateTime = DateTool.getNowDateByFmt("HHmmssSSS");
        String dateTime = getDateTimeByFmt("HHmmssSSS");
        // 2号流水，行内流水号
        int seq = StarringSeq.getCustomSeq("1");
        // 获取1位节点号
        // 环境变量配置机器id
        String node = System.getenv("MACH_ID");
        if (StringTool.isNullOrEmpty(node)) {
            SecureRandom rand = new SecureRandom();
            int i = rand.nextInt(9);
            platSeq = String.format("%02d%s%09d", i, dateTime, System.currentTimeMillis() % 1000000000);
        } else {
            platSeq = String.format("%02d%s%09d", Integer.parseInt(node), dateTime, seq);
        }
        return platSeq;
    }

    /**
     * 使用1号流水号生成器 获取20位请求自来水交易流水。 14位年月日时分秒+1位节点号+5位递增流水号
     *
     * @return
     */
    public static String getQqwtSeq() {

        String platSeq = "";
//		String dateTime = DateTool.getNowDateByFmt("HHmmssSSS");
        String dateTime = getDateTimeByFmt("yyyyMMddHHmmss");
        // 2号流水，行内流水号
        int seq = StarringSeq.getCustomSeq("1");
        seq = seq % 100000;
        // 获取1位节点号
        // 环境变量配置机器id
        String node = System.getenv("MACH_ID");
        if (StringTool.isNullOrEmpty(node)) {
            SecureRandom rand = new SecureRandom();
            int i = rand.nextInt(9);
            platSeq = String.format("%s%01d%05d", dateTime, i, System.currentTimeMillis() % 100000);
        } else {
            platSeq = String.format("%s%01d%05d", dateTime, Integer.parseInt(node), seq);
        }
        return platSeq;
    }

    public static String getDateTimeByFmt(String fmt) {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat dateFormat = new SimpleDateFormat(fmt);
        return dateFormat.format(cal.getTime());
    }

    /**
     * 根据业务编号，三方客户号获取签约信息
     *
     * @param signProtNo
     * @param busiNo
     * @return
     */
    public static CustSignDO getAcctSignByCust(String custNo, String busiNo, String payNo) {
        String logFile = PubUtil.getLogFile();

        String sql = String.format(
                "SELECT * FROM T_FSIGN_CUST_SIGN WHERE SIGN_PROT_TP_ID=(SELECT RULE_ID FROM T_PIP_RULE_RELAT WHERE BUSI_NO='%s' AND RULE_TP='401') AND CUR_MAIN_ACCT='%s' AND OTH_CUST_NO='%s' ORDER BY SIGN_STAT ",
                busiNo, custNo, payNo);
        IBaseDos dos = DBUtil.getIBaseDos();
        int rec;
        try {
            ElemUtil.delete("T_FSIGN_CUST_SIGN");
            rec = dos.executeSql(Sql.SELLIST, sql, "T_FSIGN_CUST_SIGN");
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, "T_FSIGN_CUST_SIGN");
        }
        if (rec <= 0) {
            return null;
        }
        return new CustSignDO(0);
    }

    /**
     * 根据业务编号，缴费号获取签约信息
     *
     * @param signProtNo
     * @param busiNo
     * @return
     */
    public static CustSignDO getAcctSignByPayNo(String busiNo, String payNo) {
        String logFile = PubUtil.getLogFile();

        String sql = String.format(
                "SELECT * FROM T_FSIGN_CUST_SIGN WHERE SIGN_PROT_TP_ID=(SELECT RULE_ID FROM T_PIP_RULE_RELAT WHERE BUSI_NO='%s' AND RULE_TP='401') " +
                        "AND OTH_CUST_NO='%s' ORDER BY SIGN_STAT ",
                busiNo, payNo);
        IBaseDos dos = DBUtil.getIBaseDos();
        int rec;
        try {
            ElemUtil.delete("T_FSIGN_CUST_SIGN");
            rec = dos.executeSql(Sql.SELLIST, sql, "T_FSIGN_CUST_SIGN");
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e, "T_FSIGN_CUST_SIGN");
        }
        if (rec <= 0) {
            return null;
        }
        return new CustSignDO(0);
    }

    /**
     * 检查客户是否签约
     *
     * @param signProtNo
     * @param busiNo
     * @return
     */
    public static boolean chkCustIsSign(String custNo, String busiNo, String payNo) {
        String logFile = PubUtil.getLogFile();
        boolean flg = false;

        StringBuffer sqlWhere = new StringBuffer();
        Map<String,Object> map = new HashMap<>();

        //拼接子查询条件
        sqlWhere.append("WHERE SIGN_PROT_TP_ID=(SELECT RULE_ID FROM T_PIP_RULE_RELAT WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} AND RULE_TP='401')");
        map.put("WHERE_BUSI_NO",busiNo);
        //拼接主表条件
        sqlWhere.append(" AND CUR_MAIN_ACCT=#{WHERE_CUR_MAIN_ACCT,jdbcType=VARCHAR}");
        map.put("WHERE_CUR_MAIN_ACCT",custNo);
        sqlWhere.append(" AND OTH_CUST_NO=#{WHERE_OTH_CUST_NO,jdbcType=VARCHAR}");
        map.put("WHERE_OTH_CUST_NO",payNo);
        sqlWhere.append(" AND SIGN_STAT=#{WHERE_SIGN_STAT,jdbcType=VARCHAR}");
        map.put("WHERE_SIGN_STAT","00");

        String sql = String.format("SELECT * FROM T_FSIGN_CUST_SIGN " + sqlWhere);
        List<Object> resList = null;
        try {
           resList = DBUtil.executeSqlByMap(sql,Sql.SELECT,map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e);
        }
        if (resList != null && !resList.isEmpty()){
            int rec = (int) resList.get(0);
            if (rec > 0){
                flg = true;
            }
        }

        return flg;
    }

    /**
     * 将账户状态从字母转换为描述
     *
     * @param acctStat
     * @return
     */
    public static String convertAcctStatToDesc(String acctStat) {
        String desc = "异常";
        if ("A".equals(acctStat)) {
            desc = "正常";
        } else if ("C".equals(acctStat)) {
            desc = "销户";
        } else if ("D".equals(acctStat)) {
            desc = "久悬户";
        } else if ("W".equals(acctStat)) {
            desc = "未激活";
        } else if ("F".equals(acctStat)) {
            desc = "金额冻结";
        } else if ("E".equals(acctStat)) {
            desc = "封闭冻结";
        } else if ("S".equals(acctStat)) {
            desc = "睡眠";
        }

        return desc;
    }

    // 计算两个double类型值相加
    public static double add(double v1, double v2) {
        BigDecimal b1 = new BigDecimal(v1);
        BigDecimal b2 = new BigDecimal(v2);
        return b1.add(b2).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    // 计算两个double类型值相减
    public static double sub(double v1, double v2) {
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return b1.subtract(b2).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

	// 计算两个double类型值相乘
	public static double mul(double v1, double v2) {
		BigDecimal b1 = new BigDecimal(Double.toString(v1));
		BigDecimal b2 = new BigDecimal(Double.toString(v2));
		return b1.multiply(b2).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
	}

    // 计算两个double类型值相除
    public static double div(double v1, double v2, int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("精度不合法");
        }
        BigDecimal b1 = new BigDecimal(Double.toString(v1));
        BigDecimal b2 = new BigDecimal(Double.toString(v2));
        return b1.divide(b2, scale, BigDecimal.ROUND_HALF_UP).setScale(2, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * 判断金额是否大于0
     *
     * @param amt
     * @return
     */
    public static int compareZeroAmt(double amt) {
        return new BigDecimal(amt).setScale(2, BigDecimal.ROUND_HALF_UP).compareTo(BigDecimal.ZERO);
    }

    public static int compareAmt(double amt1, double amt2) {
        return new BigDecimal(amt1).setScale(2, BigDecimal.ROUND_HALF_UP)
                .compareTo(new BigDecimal(amt2).setScale(2, BigDecimal.ROUND_HALF_UP));
    }

    /**
     * 计算日期间隔
     *
     * @param dateStr
     * @param formatStrPara
     * @param type
     * @param nextDays
     * @return
     */
    public static String getNextDate(String dateStr, String formatStrPara, int type, int nextDays) {
        String nextDateStr = "";
        String formatStr = "";
        if (StringTool.isNullOrEmpty(formatStrPara)) {
            formatStr = "yyyyMMdd";
        } else {
            formatStr = formatStrPara;
        }

        SimpleDateFormat dateFormat = new SimpleDateFormat(formatStr);
        Date date = null;
        try {
            date = dateFormat.parse(dateStr);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int days = calendar.get(type);
            calendar.set(type, days + nextDays);
            nextDateStr = dateFormat.format(calendar.getTime());
            return nextDateStr;
        } catch (Exception e) {
            return "";
        }
    }

    /**
     * 根据业务编号获取单位信息
     */
    public static Map<String, Object> getEntrByBusiNo(String busiNo) {
        LocalHeadUtil.setBusiNo(busiNo);
        // 先加载业务参数，
        PubUtil.chkBusi(busiNo);
        Map<String, Object> busiMap = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_" + busiNo);
        String entrNo = (String) busiMap.get("ENTR_NO");
        return getEntrInfo(entrNo);
    }

    /**
     * 根据单位编号获取单位信息
     *
     * @param entrNo
     * @return
     */
    public static Map<String, Object> getEntrInfo(String entrNo) {
        String logFile = PubUtil.getLogFile();
        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE ENTR_NO=#{WHERE_ENTR_NO,jdbcType=VARCHAR} ");// 00待处理01对账成功02对账失败03正在处理
        map.put("WHERE_ENTR_NO", entrNo);
        String sql = String.format("SELECT * FROM T_PIP_ENTR " + sqlWhere);
        Map<String, Object> result = new HashMap<String, Object>();
        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e);
        }
        int rec = (int) resList.get(0);
        if (rec == 0) {
            return result;
        } else {
            return (Map<String, Object>) resList.get(1);
        }

    }

    /**
     * 根据关联系统编号获取业务信息
     *
     * @param othSys
     * @return
     */
    public static Map<String, Object> getBusiParaBySys(String othSys) {
        String logFile = PubUtil.getLogFile();
        if (StringTool.isNullOrEmpty(othSys)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "三方系统号为空");
        }

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE RELAT_SYS=#{WHERE_RELAT_SYS,jdbcType=VARCHAR} ");
        map.put("WHERE_RELAT_SYS", othSys);
        String sql = String.format("SELECT * FROM T_PIP_BUSI " + sqlWhere);
        Map<String, Object> result = new HashMap<String, Object>();
        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e);
        }
        int rec = (int) resList.get(0);
        if (rec == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "三方系统号对应的业务编号未配置，请联系系统管理员");
        } else {
            return (Map<String, Object>) resList.get(1);
        }
    }

    /**
     * 检查业务是否开通收单渠道
     *
     * @param busiNo
     * @return
     */
    public static boolean checkPosChnlOPen(String busiNo) {
        String logFile = PubUtil.getLogFile();
        if (StringTool.isNullOrEmpty(busiNo)) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号为空");
        }

        StringBuffer sqlWhere = new StringBuffer();
        Map<String, Object> map = new HashMap<>();
        sqlWhere.append(" WHERE BUSI_NO=#{WHERE_BUSI_NO,jdbcType=VARCHAR} ");
        map.put("WHERE_BUSI_NO", busiNo);
        sqlWhere.append(" AND CHNL_NO IN('125','" + POS_CHNL + "') ");

        String sql = String.format("SELECT COUNT(*) AS TOT_NUM FROM T_PIP_BUSI_CHNL_OPEN " + sqlWhere);
        Map<String, Object> result = new HashMap<String, Object>();
        List<Object> resList = null;
        try {
            resList = DBUtil.executeSqlByMap(sql, Sql.SELECT, map);
        } catch (Exception e) {
            String sqlStat = DBUtil.getSQLState(e);
            int sqlCode = DBUtil.getErrCode(e);
            TrcLog.error(logFile, "数据库操作失败:sqlState[" + sqlStat + "]sqlcode[" + sqlCode + "]");
            e.printStackTrace(BaseLog.getExpOut());
            throw PubUtil.getBaseException(CommUtil.ERROR_DB_OPER, e);
        }
        int rec = (int) resList.get(0);
        if (rec == 0) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "检查收单渠道信息失败，请联系系统管理员");
        } else {
            Map<String, Object> resMap = (Map<String, Object>) resList.get(1);
            Object object = resMap.get("TOT_NUM");
            if (object != null) {
                long totNum = Long.parseLong("" + object);
                if (totNum > 0) {
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }
    }

    /**
     * 创建收单本地对账文件路径
     *
     * @param chkDate
     * @return
     */
    public static String getPosLocalFilePath(String chkDate) {
        String path = System.getenv("HOME") + "/print/" + chkDate + "/pos/";
        creatFilePath(path);
        return path;
    }

    /**
     * 使用gzip压缩字符串
     *
     * @param str 要压缩的字符串
     * @return
     */
    public static String gzipCompress(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        GZIPOutputStream gzip = null;
        try {
            gzip = new GZIPOutputStream(out);
            gzip.write(str.getBytes());
        } catch (IOException e) {
            TrcLog.error(PubUtil.getLogFile(), "发现异常");
        } finally {
            if (gzip != null) {
                try {
                    gzip.close();
                } catch (IOException e) {
                    TrcLog.error(PubUtil.getLogFile(), "发现异常");
                }
            }
        }
        return new sun.misc.BASE64Encoder().encode(out.toByteArray());
    }

    /**
     * 使用gzip解压缩
     *
     * @param compressedStr 压缩字符串
     * @return
     */
    public static String gzipUncompress(String compressedStr) {
        if (compressedStr == null) {
            return null;
        }

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ByteArrayInputStream in = null;
        GZIPInputStream ginzip = null;
        byte[] compressed = null;
        String decompressed = null;
        try {
            compressed = new sun.misc.BASE64Decoder().decodeBuffer(compressedStr);
            in = new ByteArrayInputStream(compressed);
            ginzip = new GZIPInputStream(in);
            byte[] buffer = new byte[1024];
            int offset = -1;
            while ((offset = ginzip.read(buffer)) != -1) {
                out.write(buffer, 0, offset);
            }
            decompressed = out.toString();
        } catch (IOException e) {
            TrcLog.error(PubUtil.getLogFile(), "发现异常");
        } finally {
            if (ginzip != null) {
                try {
                    ginzip.close();
                } catch (IOException e) {
                    TrcLog.error(PubUtil.getLogFile(), "发现异常");
                }
            }
            if (in != null) {
                try {
                    in.close();
                } catch (IOException e) {
                    TrcLog.error(PubUtil.getLogFile(), "发现异常");
                }
            }
            if (out != null) {
                try {
                    out.close();
                } catch (IOException e) {
                    TrcLog.error(PubUtil.getLogFile(), "发现异常");
                }
            }
        }
        return decompressed;

    }
    /**
     * 查询核心记账状态
     *
     * @param bookDO
     */

    public static void qryHostStat(String hostDate ,String hostSeq) {

        FActQryTranRsltReqDTO reqDTO = new FActQryTranRsltReqDTO();
        reqDTO.setOrigReqDate(hostDate);
        reqDTO.setOrigReqSeq(hostSeq);

        FActQryTranRsltResDTO resDTO = HostService.getInstance().callFActQryTranRslt(reqDTO);
        BookDO whereBookDO = BookDao.getInstance().getHostBookDO(hostDate,hostSeq);
        BookDO bookDO = new BookDO();
        // 1-成功； 3-已冲正；4-失败
        if ("1".equals(resDTO.getOrigTranStat())) {
            bookDO.setHostStat(BookDOConst.HOST_STAT_SUCC);
            bookDO.setHostDate(resDTO.getHostDate());
            bookDO.setHostSeq(resDTO.getHostSeq());
            bookDO.setRetCode(CommUtil.SUCCESS_CODE);
            bookDO.setRetMsg("交易成功");
            BookDao.getInstance().updateBook(bookDO, whereBookDO);
        } else {
            bookDO.setHostStat(ClrDtlDO.STAT_FAIL);
            BookDao.getInstance().updateBook(bookDO, whereBookDO);
            throw PubUtil.getBaseException(CommUtil.ERROR_SERVICE_CALL, "调用核心记账失败");
        }

    }
}
