package com.adtec.starring_abf.busi.mlpp.pub.outSvc.msg.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.BaseLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;

import com.adtec.starring_abf.busi.mlpp.dto.out.msg.Dx05MsgSendReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.out.msg.Dx05MsgSendResDTO;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;

/**
 * 系统名称：金融交易云<br>
 * 模块名称：生活缴费平台模型<br>
 * 类名称 ：FActService.java<br>
 * 功能说明：记账元件服务<br>
 * 软件版权：北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月9日下午2:30:16<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月9日 yangjqa 创建<br>
 */
public class MsgService {
	// 单例模式
	private static MsgService inst = null;

	private MsgService() {
	}

	public static synchronized MsgService getInstance() {
		if (inst == null) {
			inst = new MsgService();
		}
		return inst;
	}

	/**
	 * 调用亿美短信发送。
	 * 
	 * @param reqDTO
	 * @return
	 */
	public Dx05MsgSendResDTO callYmMsgSend(Dx05MsgSendReqDTO reqDTO) {
		// 赋值请求报文
		String dtaName = "AIPS_XML_CLT";
		String svcName = "DX05";
		// 取输出数据对象
		Dx05MsgSendResDTO resDTO = null;
		try {
			// 公共报文头赋值
			LppsUtils.setAipsReqHead(reqDTO.getReqDate(), reqDTO.getReqSeq(), svcName, "短信发送");
			DtaInfo dtaInfo = DtaInfo.getInstance();
			SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
					dtaInfo.getSvcName());
			String inElemName = svcLogic.getInElemName();
			CompSDO rootSDO = ElemUtil.getRootSDO(inElemName);
			CompSDO root = (CompSDO) rootSDO.getValue(svcName + "_PUB_REQ");
			CompSDO req = (CompSDO) root.getValue("input");
			req.setValue("public_key", reqDTO.getPublicKey());
			req.setValue("sign", reqDTO.getSign());
			req.setValue("encry", reqDTO.getEncry());
			req.setValue("sms_data", reqDTO.getSmsgData());
			// call调用
			LppsUtils.aipsDtaCall(dtaName, svcName);
			resDTO = new Dx05MsgSendResDTO();
			String outElemName = svcLogic.getOutElemName();
			CompSDO res = ElemUtil.getRootSDO(outElemName);
			CompSDO resRoot = (CompSDO) res.getValue(svcName + "_PUB_RES");
			CompSDO resOutput = (CompSDO) resRoot.getValue("output");

			resDTO.setCode((String) resOutput.getValue("code"));
			resDTO.setMessage((String) resOutput.getValue("message"));
			// 响应码0000为成功， 0001-部分成功。
			if (!"0000".equals(resDTO.getCode()) && !"0001".equals(resDTO.getCode())) {
				throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "亿美短信发送失败:" + resDTO.getMessage());
			}
			resDTO.setSmsId((String) resOutput.getValue("sms_id"));
			resDTO.setTotNum((String) resOutput.getValue("total_number"));
			resDTO.setPkgsno((String) resOutput.getValue("pkgsno"));
			return resDTO;
		} catch (BaseException bex) {
			throw bex;
		} catch (Exception e) {
			e.printStackTrace(BaseLog.getExpOut());
			// 发送失败不抛错了，根据返回值是否为null判断。
			return null;
//			throw new BaseException(CommUtil.ERROR_SERVICE_CALL, "调用服务" + svcName + "异常");
		}
	}

}
