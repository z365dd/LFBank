package com.adtec.starring_abf.busi.gpm.pub.chk.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.jdbc.JDBCExecuter;
import com.adtec.starring.jdbc.JDBCTool;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookAuxDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookBusiElemDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookAuxDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.chk.entity.ChkBookDO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.dto.FileDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.service.FileService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkGetInfoReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkGetInfoResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.FileTransUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : ChkBookService_1_00_001<br>
 * 功能说明: 对账登记表工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间: 2018年7月3日 下午16:02:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180703 杨晨 创建
 */

public class ChkBookService {

	// 单例模式
	private static ChkBookService inst = null;

	public static synchronized ChkBookService getInstance() {
		if (inst == null) {
			inst = new ChkBookService();
		}
		return inst;
	}


	/**
	 * 获取对账信息
	 * 
	 * @param chkGetInfoReqDTO
	 * @param chkGetInfoResDTO
	 * @throws Exception
	 */
	public void chkGetInfoFlow(GpmChkGetInfoReqDTO chkGetInfoReqDTO,
			GpmChkGetInfoResDTO chkGetInfoResDTO) throws Exception {
		// 查询登记簿列表
		BookDao bookDao = BookDao.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		ChkBookDO chkBookDO=new ChkBookDO();
		chkBookDO.setBusiNo(chkGetInfoReqDTO.getBusiNo());
		chkBookDO.setClrDate(chkGetInfoReqDTO.getChkDate());
		String sqlName = svcJrnlDao.listSvcJrnlForHostChk(chkBookDO);
		chkGetInfoResDTO.setDataSrcCode("MODLE_ACCT_"+GpmUtil.getModlNo());

		// 生成对账文件
		FileDTO fileGetInfoDTO;
		try {
			fileGetInfoDTO = fileChkGetInfo(sqlName);
		} catch (Exception e) {
			throw e;
		} finally {
			try {
				JDBCExecuter.getInstance().close(sqlName);
			} catch (Exception e) {
			}
		}
		// 发送文件到传输组件
		String fileSetSeq = FileTransUtil.uploadFile(fileGetInfoDTO.getSubFilePath().replace((new File(CommUtil.getFserverSndFilePath())).getAbsolutePath(), "")+File.separator+fileGetInfoDTO.getFileName());
		chkGetInfoResDTO.setFileSetSeq(fileSetSeq); // 对账信息文件集流水
		// 生成结果文件
		sqlName = bookDao.listBook(chkGetInfoReqDTO.getBusiNo(), chkGetInfoReqDTO.getChkDate());
		
		FileDTO fileChkRsltDTO;
		try {
			fileChkRsltDTO = fileChkRslt(sqlName);
		} catch (Exception e) {
			throw e;
		} finally {
			try {
				JDBCExecuter.getInstance().close(sqlName);
			} catch (Exception e) {
			}
		}
		// 发送文件到传输组件
		String chkRsltFileSetSeq = FileTransUtil.uploadFile(fileChkRsltDTO.getSubFilePath().replace((new File(CommUtil.getFserverSndFilePath())).getAbsolutePath(), "")+File.separator+fileChkRsltDTO.getFileName());
		chkGetInfoResDTO.setRsltFileSetSeq(chkRsltFileSetSeq); // 结果文件集流水
		
		//获取对账分类编号
		List<String> tmpList = new ArrayList<>();
//		List<Object> hostList = svcJrnlDao.getChkNoList(chkBookDO);
//		if ( hostList != null && hostList.size() > 1 ) {
//			for (int i=1; i<hostList.size(); i++) {
//				Map<String, String> tmpMap = (Map<String, String>) hostList.get(i);
//				String chkNo = tmpMap.get("CHK_NO");
//				tmpList.add(chkNo);
//			}
//		} else {
//		}
		tmpList.add(PubUtil.getHostChkNo(chkGetInfoReqDTO.getBusiNo()));
		chkGetInfoResDTO.setList(tmpList);
	}

	/**
	 * 
	 */
	public FileDTO fileChkGetInfo(String sqlName) throws Exception {

		String logFile = PubUtil.getLogFile();
		// 产生文件名
		FileService fileServ = FileService.getInstance();
		File file = fileServ.getFile();
		TrcLog.info(logFile, "写文件：" + file);

		// 文件操作
		BufferedWriter bw = null;
		FileOutputStream fos = null;
		int iSeq = 1;
		try {
			// 创建文件
			fos = new FileOutputStream(file);
			bw = new BufferedWriter(new OutputStreamWriter(fos, "UTF-8"));
			if (sqlName != null) {
//				bw.newLine();
				// 逐行写入文件
				int i = 0;
				while (JDBCTool.next(sqlName)) {
					SvcJrnlDO dao = new SvcJrnlDO(i);
					i++;
					
					// 组件对账明细登记簿要素
					compChkBookGetChkInfoFile(dao, bw);
					bw.newLine();
					iSeq++;
					if ( i == 50 ) {
						ElemUtil.delete("T_GPM_SVC_JRNL");
						CommUtil.printExpr("");
						i=0;
					}
				}
			}
			bw.close();
			bw = null;
		} catch (Exception ex) {
			throw PubUtil.getBaseException("20000000", ex, "文件操作异常，" + ex); // 20000000通用系统错误
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (Exception ex) {
			}
			try {
				if ( fos != null ) {
					fos.close();
				}
			} catch (Exception e) {
			}
		}
		ElemUtil.delete("T_GPM_SVC_JRNL");
		FileDTO fileDTO = new FileDTO();
		fileDTO.setFileName(file.getName());
		fileDTO.setSubFilePath(file.getParent());
		fileDTO.setTotNum(iSeq);
		return fileDTO;
	}

	/**
	 * 组成对账结果文件集
	 * 
	 * @param bookDOList
	 * @return
	 * @throws Exception
	 */
	public FileDTO fileChkRslt(String sqlName) throws Exception {

		String logFile = PubUtil.getLogFile();
		// 产生文件名
		FileService fileServ = FileService.getInstance();
		// 取通用缴费模型公共域
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String nodeName = PubUtil.getNodeNo();// 节点号 从公函中取
		String platDate = (String) gpmPub.getValue("PLAT_DATE");// 平台日期 从公函中取
		String seq = (String) gpmPub.getValue("PLAT_SEQ");// 平台流水号 从公函中取
		String fileName = platDate + seq + nodeName;// 文件名称
		File file = fileServ.getFile(DateTool.getNowDate()+File.separator, fileName);
		TrcLog.info(logFile, "写文件：" + file);

		// 文件操作
		BufferedWriter bw = null;
		FileOutputStream fos = null;
		int iSeq = 1;
		try {
			// 创建文件
			fos = new FileOutputStream(file);
			bw = new BufferedWriter(new OutputStreamWriter(fos, "UTF-8"));
			// 标题
//			bw.write("平台日期&#$平台流水&#$状态&#$业务编号&#$组件号&#$清算日期&#$场次号&#$商户号&#$服务代码&#$场景编号
//					&#$租户号&#$节点号&#$系统日期时间&#$全局流水&#$发送渠道编号&#$请求日期&#$请求流水&#$请求时间&#$核心日期&#$核心流水
//					&#$法人号&#$终端号&#$柜员号&#$机构&#$授权柜员号&#$授权机构&#$复核柜员号&#$复核机构&#$来往标志&#$贷借类型&#$支付类型
//					&#$转外部的账号&#$转出账户名称&#$转出行号&#$转入账号&#$转入账户名称&#$转入行号&#$交易金额&#$手续费金额
//					&#$短备注&#$中备注&#$长备注&#$登记簿全字段&#$");
			if (sqlName != null) {
				// 逐行写入文件
				int i = 0;
				while (JDBCTool.next(sqlName)) {
					BookDO dao = new BookDO(i);
					i++;
					// 组件对账明细登记簿要素
					compChkBookDtlToFile(dao, bw);
					bw.newLine();
					iSeq++;
					if (i== 50) {
						ElemUtil.delete("T_GPM_BOOK");
						CommUtil.printExpr("");
						i=0;
					}
				}
			}
			bw.close();
			bw = null;
		} catch (Exception ex) {
			throw PubUtil.getBaseException("20000000", ex, "文件操作异常，" + ex); // 20000000通用系统错误
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (Exception ex) {
			}
			try {
				if ( fos != null ) {
					fos.close();
				}
			} catch (Exception e) {
			}
		}
		ElemUtil.delete("T_GPM_BOOK");
		FileDTO fileDTO = new FileDTO();
		fileDTO.setFileName(file.getName());
		fileDTO.setSubFilePath(file.getParent());
		fileDTO.setTotNum(iSeq);

		return fileDTO;
	}

	/**
	 * 清算组件获取模型对账信息
	 * 文件格式：平台日期&#$平台流水号&#$业务编号&#$组件号&#$发起方渠道号&#$第三方日期&#$第三方流水号&#$转出账户&#$转出账户名称&#$转出行号&#$转入账户&#$转入账户名称&#$转入行号&#$交易金额&#$状态&
	 * @param dao
	 * @param bw
	 * @throws IOException
	 */
	private void compChkBookGetChkInfoFile(SvcJrnlDO svcJrnlDo, BufferedWriter bw) throws Exception {
		final String MARK_SPLIT = "&#$"; // 标题、数据分隔符
		
		BookDO dao = BookDao.getInstance().getBookDO(svcJrnlDo.getPlatDate(), svcJrnlDo.getPlatSeq());

		bw.write(dao.getPlatDate()); // 平台日期
		bw.write(MARK_SPLIT);
		bw.write(dao.getPlatSeq()); // 平台流水号
		bw.write(MARK_SPLIT);
		bw.write(dao.getBusiNo()); //业务编号
		bw.write(MARK_SPLIT);
		bw.write(GpmUtil.getModlNo()); //组件号
		bw.write(MARK_SPLIT);
		bw.write(dao.getChnlNo()); //发起方渠道号
		bw.write(MARK_SPLIT);
		bw.write(dao.getOthDate()); //第三方日期
		bw.write(MARK_SPLIT);
		bw.write(dao.getOthSeq()); //第三方流水号
		bw.write(MARK_SPLIT);
		bw.write(svcJrnlDo.getTfOutAcct()); // 转出账户
		bw.write(MARK_SPLIT);
		bw.write(svcJrnlDo.getTfOutAcctName()); // 转出账户名称
		bw.write(MARK_SPLIT);
		bw.write(""); // 转出行号
		bw.write(MARK_SPLIT);
		bw.write(svcJrnlDo.getTfInAcct()); // 转入账户
		bw.write(MARK_SPLIT);
		bw.write(svcJrnlDo.getTfInAcctName()); // 转入账户名称
		bw.write(MARK_SPLIT);
		bw.write(""); // 转入银行行号
		bw.write(MARK_SPLIT);
		bw.write(svcJrnlDo.getAmt() + ""); // 交易金额
		bw.write(MARK_SPLIT);
		if ( "01".equals(svcJrnlDo.getTranStat()) ) {
			//当核心记账成功，第三方记账失败，这时在对账那边核心跟本地是平，这样对出的结果体现不出来有差错，
			//所以需要下面这么处理才能体现出差错 mod at 20190508 jiangtsh
			if ( "01".equals(dao.getStat()) ) {
				bw.write("01"); // 成功
			} else {			
				bw.write("02"); // 失败
			}
		} else {
		    bw.write("02"); // 失败
		}
	}

	/**
	 * 组件对账明细登记簿要素
	 * 
	 * @param dao
	 * @param bw
	 * @throws Exception
	 */
	private void compChkBookDtlToFile(BookDO bookDO, BufferedWriter bw) throws Exception {

		final String MARK_SPLIT = "&#$"; // 标题、数据分隔符
		String logFile = PubUtil.getLogFile();
		String compNo = GpmUtil.getModlNo(); // 模型组件号
		BookBusiElemDao bookBusiElemDao = BookBusiElemDao.getInstance();
		BookBusiElemDO bookBusiElemDO = new BookBusiElemDO();


		BookAuxDao bookAuxDao=new BookAuxDao();
		SvcJrnlDao svcJrnlDao=new SvcJrnlDao();
        //plat_date和plat_seq改为上核心的日期和流水
		
		SvcJrnlDO svcJrnlDO=svcJrnlDao.getSvcJrnlByPlatDO(bookDO.getPlatDate(), bookDO.getPlatSeq(), "FAct");
		if(svcJrnlDO!=null){
			bw.write(svcJrnlDO.getReqDate()); // 平台日期
			bw.write(MARK_SPLIT);
			bw.write(svcJrnlDO.getReqSeq()); // 平台流水号
			bw.write(MARK_SPLIT);
		}else{
			return;
		}
		TrcLog.info(logFile, "状态为。。" + bookDO.getStat());
		if((BookDO.TRAN_STAT_SUCC).equals(bookDO.getStat())){
			bw.write(bookDO.getStat()); //状态
		}else{
			bw.write(BookDO.TRAN_STAT_FAIL); //状态
		}
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBusiNo()); // 业务编号
		bw.write(MARK_SPLIT);
		bw.write(compNo); // 组件号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getClrDate()); //对账日期
		bw.write(MARK_SPLIT);
		bw.write("0"); //0-无多场次（日终场次）
		bw.write(MARK_SPLIT);
		if(StringTool.isNullOrEmpty(bookDO.getSubEntrNo())) {//商户号
			bw.write("0"); //0-主商户
		}else {
			bw.write(bookDO.getSubEntrNo());
		}
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTranCode()); //服务码
		bw.write(MARK_SPLIT);
		bw.write("0"); //场景编号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTntNo()); // 租户号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getNodeNo()); // 节点号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getSysDt()); // 系统日期时间
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getWholeSeq()); // 全局流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getChnlNo()); // 发起方渠道号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqDate()); // 请求日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqSeq()); // 请求流水号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReqTime()); // 请求时间
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getHostDate()); //核心日期
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getHostSeq()); //核心流水
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getLegaNo()); // 法人号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTermNo()); // 终端号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTlrNo()); // 柜员号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getBrch()); // 机构
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAuthTlrNo()); // 授权柜员
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAuthBrch()); // 授权机构
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getInsptTlrNo()); // 复核员
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getReptBrch()); // 复核机构
		bw.write(MARK_SPLIT);
		if(BookDO.SR_FLAG_SEND.equals(bookDO.getRcvSndFlg())) {// 往来标志：R-来账	S-往账
			bw.write("S"); 
		}else {
			bw.write("R");
		}
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getAgentPayeePayFlg()); // 代收付标志：C-代收 D-代付
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getPayTp()); // 缴费类型
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfOutAcct()); // 转出账户
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfOutAcctName()); // 转出账户名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfOutBank()); // 转出行号
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfInAcct()); // 转入账户
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfInAcctName()); // 转入账户名称
		bw.write(MARK_SPLIT);
		bw.write(bookDO.getTfInBank()); // 转入银行行号
		bw.write(MARK_SPLIT);
		bw.write(String.format("%.2f", bookDO.getTotAmt())); // 交易金额
		bw.write(MARK_SPLIT);
		bw.write(String.format("%.2f", bookDO.getFeeAmt())); // 手续费金额
		bw.write(MARK_SPLIT);
		bw.write(""); //短备注
		bw.write(MARK_SPLIT);
		bw.write(""); //中备注
		bw.write(MARK_SPLIT);
		bw.write(""); //长备注
		bw.write(MARK_SPLIT);
		// 将需要的字段装载进CLOB
		bookBusiElemDO.setPlatDate(bookDO.getPlatDate());
		bookBusiElemDO.setPlatSeq(bookDO.getPlatSeq());
		ObjectMapper mapper = new ObjectMapper();
		Map<String, Object> jsonMap = new HashMap<String, Object>();
		List<BookBusiElemDO> bookBusiElemList = bookBusiElemDao.listBookBusiElemDO(bookBusiElemDO);
		
		for (int i=0; i<bookBusiElemList.size(); i++) {
			BookBusiElemDO bookBusiElemNewDO = bookBusiElemList.get(i);
			jsonMap.put(bookBusiElemNewDO.getElemKey(), bookBusiElemNewDO.getElemKv());
		}
		BookAuxDO bookAuxDOnew = bookAuxDao.getBookAuxDO(bookDO.getPlatDate(),bookDO.getPlatSeq());
		if (bookAuxDOnew != null) {
			Map<String, Object> stringObjectMap = jsonToMap(bookAuxDOnew.getDataClob());
			if(stringObjectMap!=null&&stringObjectMap.containsKey("PUB")){
				jsonMap.put("PUB",stringObjectMap.get("PUB"));
			}
		}
		jsonMap.put("REQ_SYS", bookDO.getReqSys());// 请求系统号
		jsonMap.put("REQ_SEQ", bookDO.getReqSeq());// 请求流水号
		jsonMap.put("RESP_SEQ", bookDO.getRespSeq());// 响应流水号
		jsonMap.put("RESP_DATE", bookDO.getRespDate());// 响应日期
		jsonMap.put("REQ_TIME", bookDO.getReqTime());// 请求时间
		jsonMap.put("TF_OUT_ACCT", bookDO.getTfOutAcct());// 转出账户
		jsonMap.put("AGENT_PAYEE_PAY_FLG", bookDO.getAgentPayeePayFlg());// 代收付标志
		jsonMap.put("REQ_PLAT_SEQ", bookDO.getReqPlatSeq());// 请求平台流水
		jsonMap.put("REQ_ORD_NO", bookDO.getReqOrdNo());// 请求订单号
		jsonMap.put("HOST_DATE", bookDO.getHostDate());// 主机日期
		jsonMap.put("HOST_SEQ", bookDO.getHostSeq());// 主机流水号
		jsonMap.put("HOST_STAT", bookDO.getHostStat());// 主机状态
		jsonMap.put("OTH_DATE", bookDO.getOthDate());// 第三方日期
		jsonMap.put("OTH_SEQ", bookDO.getOthSeq());// 第三方流水号
		jsonMap.put("OTH_STAT", bookDO.getOthStat());// 第三方状态
		jsonMap.put("BUSI_TP", bookDO.getBusiTp());// 业务类型
		jsonMap.put("PAY_TP_NAME", bookDO.getPayTpName());// 缴费类型名称
		jsonMap.put("SEQ_TP", bookDO.getSeqTp());// 流水类型
		jsonMap.put("STAT", bookDO.getStat());// 状态
		jsonMap.put("PAY_TP", bookDO.getPayTp());// 费用类型
		jsonMap.put("PAY_NO", bookDO.getPayNo());// 缴费号
		jsonMap.put("TOT_AMT", bookDO.getTotAmt());// 总金额
		jsonMap.put("RET_CODE", bookDO.getRetCode());// 返回码
		jsonMap.put("RET_MSG", bookDO.getRetMsg());// 返回信息
		jsonMap.put("CHK_FLG", bookDO.getChkFlg());// 对账标志
		jsonMap.put("CHK_STAT", bookDO.getChkStat());// 对账状态
		jsonMap.put("ERR_TP", bookDO.getErrTp());// 差错类型
		jsonMap.put("AMT", bookDO.getAmt());// 金额
		jsonMap.put("LATE_FEE_AMT", bookDO.getLateFeeAmt());// 滞纳金
		jsonMap.put("CURR", bookDO.getCurr());// 币种
		jsonMap.put("CASH_REM_FLG", bookDO.getCashRemFlg());// 钞汇标志
		jsonMap.put("TF_OUT_BANK", bookDO.getTfOutBank());// 转出行号
		jsonMap.put("WDR_METH", bookDO.getWdrMeth());// 支取方式
		jsonMap.put("VCH_TP", bookDO.getVchTp());// 凭证类型
		jsonMap.put("VCH_NO", bookDO.getVchNo());// 凭证号码
		jsonMap.put("VCH_DATE", bookDO.getVchDate());// 凭证日期
		jsonMap.put("CERT_TP", bookDO.getCertTp());// 证件类型
		jsonMap.put("CERT_NO", bookDO.getCertNo());// 证件号码
		jsonMap.put("SUM_CODE", bookDO.getSumCode());// 摘要代码
		jsonMap.put("PRT_STAT", bookDO.getPrtStat());// 打印状态
		jsonMap.put("OWE_MONTH", bookDO.getOweMonth());// 欠费月份
		jsonMap.put("EXEC_ENTR_NO", bookDO.getExecEntrNo());//执行单位代码
		jsonMap.put("FEE_PROJ_NUM", bookDO.getFeeProjNum());// 收费项条数
		jsonMap.put("AGENT_NAME", bookDO.getAgentName());// 代理人名称
		jsonMap.put("RCPT_NO", bookDO.getRcptNo());// 收据号
		jsonMap.put("BILL_NO", bookDO.getBillNo());// 票据号
		jsonMap.put("CUST_NO", bookDO.getCustNo());// 客户号
		jsonMap.put("CUST_NAME", bookDO.getCustName());// 客户名称
		jsonMap.put("MARTNG_PER_NAME", bookDO.getMartngPerName());// 营销人员名称
		jsonMap.put("CTCT_PHONE_NO", bookDO.getCtctPhoneNo());// 联系电话
		jsonMap.put("EXEC_ENTR_NO", bookDO.getExecEntrNo());// 执行单位代码
		jsonMap.put("EXEC_ENTR_NAME", bookDO.getExecEntrName());// 执行单位名称
		jsonMap.put("ADDR", bookDO.getAddr());// 地址
		jsonMap.put("POST_ECD", bookDO.getPostEcd());// 邮编
		jsonMap.put("EMAIL_ADDR", bookDO.getEmailAddr());// 邮箱地址
		jsonMap.put("SUM_DESC", bookDO.getSumDesc());// 摘要描述
		jsonMap.put("PAY_DATE", bookDO.getPayDate());// 缴费日期
		jsonMap.put("ONE_EXPD_RMRK", bookDO.getOneExpdRmrk());// 扩展字段一
		jsonMap.put("TWO_EXPD_RMRK", bookDO.getTwoExpdRmrk());// 扩展字段二
		jsonMap.put("THREE_EXPD_RMRK", bookDO.getThreeExpdRmrk());// 扩展字段三
		jsonMap.put("SHORT_RMRK", bookDO.getShortRmrk());// 短备注
		jsonMap.put("MID_RMRK", bookDO.getMidRmrk());// 中备注
		jsonMap.put("LONG_RMRK", bookDO.getLongRmrk());// 长备注
		jsonMap.put("DAC", bookDO.getDac());// DAC
		String strPub = mapper.writeValueAsString(jsonMap);
		bw.write(GpmUtil.replaceBlank(strPub)); // 登记簿全字段
		TrcLog.info(logFile, "写文件：" + strPub);
		bw.write(MARK_SPLIT);
	}
	public static Map<String, Object> jsonToMap(String jsonObj) {
		JSONObject jsonObject = JSONObject.parseObject(jsonObj);
		Map<String, Object> map = (Map)jsonObject;
		return map;
	}

}
