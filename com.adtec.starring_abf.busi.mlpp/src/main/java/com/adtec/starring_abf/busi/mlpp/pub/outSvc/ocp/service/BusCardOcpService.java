package com.adtec.starring_abf.busi.mlpp.pub.outSvc.ocp.service;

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
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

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
public class BusCardOcpService {
	// 单例模式
	private static BusCardOcpService inst = null;

	private BusCardOcpService() {
	}

	public static synchronized BusCardOcpService getInstance() {
		if (inst == null) {
			inst = new BusCardOcpService();
		}
		return inst;
	}

	/**
	 * 公交卡激活
	 * 
	 * @param reqDTO
	 * @return
	 */
	public OcpLppTrdLoanQryResDTO callOcpLppTrdLoanQry(OcpLppTrdLoanQryReqDTO reqDTO, String reqDate, String reqSeq) {
		// 赋值请求报文
		reqDTO.toDataPool();
		AppHeadUtil.setReqDate(reqDate);
		AppHeadUtil.setReqSeq(reqSeq);
		// call调用
		ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
		PubUtil.dtaCall("MLPP_OUTPUT", "OcpLppTrdLoanQry");

		// 取输出数据对象
		OcpLppTrdLoanQryResDTO resDTO = new OcpLppTrdLoanQryResDTO();
		resDTO.toDto();
		return resDTO;
	}

	/**
	 * 调用通用缴费
	 * 
	 * @param reqDTO
	 * @return
	 */
	public OcpLppTrdPayResDTO callOcpLppTrdPay(OcpLppTrdPayReqDTO reqDTO, String reqDate, String reqSeq) {
		// 赋值请求报文
		reqDTO.toDataPool();
		AppHeadUtil.setReqDate(reqDate);
		AppHeadUtil.setReqSeq(reqSeq);

		// call调用
		ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
		PubUtil.dtaCall("MLPP_OUTPUT", "OcpLppTrdPay");

		// 取输出数据对象
		OcpLppTrdPayResDTO resDTO = new OcpLppTrdPayResDTO();
		resDTO.toDto();
		return resDTO;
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
	 * 调用第三方批量结果通知
	 * 
	 * @param reqDTO
	 * @return
	 */
	public void callOcpSndChkFile(OcpSndChkFileReqDTO reqDTO) {
		// 赋值请求报文
		reqDTO.toDataPool();
		AppHeadUtil.setReqDate(reqDTO.getOthDate());
		AppHeadUtil.setReqSeq(reqDTO.getOthSeq());

		// call调用
		ElemUtil.delete("STARRING_URL_OUTPUT[0].URL[0]");
		PubUtil.dtaCall("MLPP_OUTPUT", "OcpSndChkFile");
	}
}
