package com.adtec.starring_abf.busi.gpm.pub.book.service;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.text.DecimalFormat;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.jdbc.JDBCTool;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.chk.entity.ChkBookDO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.dto.FileDTO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.tfmng.service.FileService;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.entity.AppHeadDO;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : SvcJrnlService_1_00_001<br>
 * 功能说明: 新增服务流水表记录<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月28日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 20180628		梁举仁		创建
 */

public class SvcJrnlService {
	
	// 单例模式
	private static SvcJrnlService inst = null;


	// 构造方法访问权限为protected，允许从这个类继承
	protected SvcJrnlService() {
	}

	public static synchronized SvcJrnlService getInstance() {
		if (inst == null) {
			inst = new SvcJrnlService();
		}
		return inst;
	}
	
	/**
	 * 构造服务流水DAO，新增并落地到数据库
	 * 
	 * @param SvcJrnlDO
	 *            服务调用流水
	 * @param jrnlType
	 *            服务流水标志 ，00-主机记账，01-第三方记账
	 * @return 服务流水DAO
	 * @throws Exception 
	 */
	public SvcJrnlDO insertSvcJrnl(BookDO bookDO, String jrnlType) throws Exception {
        String logFile = PubUtil.getLogFile();

		TrcLog.info(logFile, "SvcJrnlService.insertSvcJrnl()开始...");
		
		// 构造服务流水DO，并赋值
		SvcJrnlDO svcJrnlDO = new SvcJrnlDO();
		String reqSeq = "";
		if (jrnlType.equals(SvcJrnlDO.SVC_FLAG_THIRD)) {
			reqSeq = GpmUtil.setThirdReqHead();
			svcJrnlDO.setReqSys(bookDO.getReqSys()); // 调用方节点号
			svcJrnlDO.setSvcTp(SvcJrnlDO.SVC_FLAG_THIRD); // 服务流水标志
		}
		else {
			reqSeq = GpmUtil.setHostReqHead();
			svcJrnlDO.setReqSys("FAct"); // 调用方节点号
			svcJrnlDO.setSvcTp(jrnlType); // 服务流水标志
		}

		svcJrnlDO.setPlatDate(bookDO.getPlatDate()); // 登记簿日期
		svcJrnlDO.setPlatSeq(bookDO.getPlatSeq()); // 登记簿流水号
		svcJrnlDO.setSndRcvFlg(bookDO.getRcvSndFlg());// 往来标志
		svcJrnlDO.setReqDate(bookDO.getPlatDate()); // 调用日期
		svcJrnlDO.setReqSeq(bookDO.getPlatSeq()); // 调用流水号
		svcJrnlDO.setReqOrdNo(bookDO.getReqOrdNo()); //请求订单号	来账交易时有效
		svcJrnlDO.setTranCode(bookDO.getTranCode());// 交易码
		svcJrnlDO.setTranStat(bookDO.getStat()); //交易状态
		svcJrnlDO.setChkFlg(bookDO.getChkFlg());
		svcJrnlDO.setClrDate(bookDO.getClrDate()); // 清算日期
		svcJrnlDO.setChkNo(bookDO.getChkNo()); // 对账分类编号
		svcJrnlDO.setErrTp(BookDO.ERR_TYPE_OK); // 差错标识:00-正常
		svcJrnlDO.setPayTp(bookDO.getPayTp());
		svcJrnlDO.setAmt(bookDO.getTotAmt()); // 金额
		svcJrnlDO.setTfOutAcct(bookDO.getTfOutAcct()); // 转出账户
		svcJrnlDO.setTfOutAcctName(bookDO.getTfOutAcctName()); // 转出账户户名
		svcJrnlDO.setTfInAcct(bookDO.getTfInAcct()); // 转入账户
		svcJrnlDO.setTfInAcctName(bookDO.getTfInAcctName()); // 转入账户名
		svcJrnlDO.setSumCode(bookDO.getSumCode()); // 摘要码
		svcJrnlDO.setSumDesc(bookDO.getSumDesc()); // 摘要描述
		svcJrnlDO.setTabName("T_GPM_SVC_JRNL"); // 表名
		
		// 新增服务流水表记录
		SvcJrnlDao svcjrnlDao = SvcJrnlDao.getInstance();
		svcjrnlDao.insertSvcJrnl(svcJrnlDO);

		TrcLog.info(logFile, "SvcJrnlService.insertSvcJrnl()成功结束");

		return svcJrnlDO;
	}
	
	/**
	 * 生成对账流水文件
	 * @param clrDate
	 * @return
	 */
	public FileDTO fileSvcJrnlForChk(ChkBookDO chkBookDO) {

		String logFile = PubUtil.getLogFile();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		final String MARK_SPLIT = "@|@"; // 标题、数据分隔符
				
		String sqlName = svcJrnlDao.listSvcJrnlForHostChk(chkBookDO);
		FileService fileServ = FileService.getInstance();
		File file = fileServ.getFile();
		TrcLog.info(logFile, "写文件：" + file);
		// 文件操作
		BufferedWriter bw = null;
		try {
			// 创建文件
			bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file)));
			DecimalFormat df = new DecimalFormat("0.00");
			//平台日期&#$平台流水号&#$记账请求日期&#$记账请求流水号&#$交易金额&#$转出账号&#$转入账号&#$状态
			
			// 逐行写入文件
			int i = 0;
			while (JDBCTool.next(sqlName)) {
				SvcJrnlDO dao = new SvcJrnlDO(i);
				i++;
				bw.write(dao.getPlatDate()); // 平台日期
				bw.write(MARK_SPLIT);

				bw.write(dao.getPlatSeq()); // 平台流水号
				bw.write(MARK_SPLIT);
				
				bw.write(dao.getReqDate()); // 交易日期
				bw.write(MARK_SPLIT);

				bw.write(dao.getReqSeq()); // 交易流水
				bw.write(MARK_SPLIT);

				bw.write(df.format(dao.getAmt())); // 金额
				bw.write(MARK_SPLIT);

				bw.write(dao.getTfOutAcct()); // 转出方账户
				bw.write(MARK_SPLIT);

				bw.write(dao.getTfInAcct()); // 转入方账户
				bw.write(MARK_SPLIT);

				bw.write(dao.getTranStat()); // 状态
				bw.write(MARK_SPLIT);
				
				bw.write(dao.getSndRcvFlg()); // 往来标志 0-往帐 1-来帐
				bw.write(MARK_SPLIT);
				
				bw.write(dao.getReqSys()); // 请求系统号
				bw.write(MARK_SPLIT);
				
				bw.newLine();
			}
			bw.close();
			bw = null;
		} catch (IOException ex) {
			throw PubUtil.getBaseException("20000000", ex, "文件操作异常，" + ex); // 20000000通用系统错误
		} finally {
			try {
				if (bw != null) {
					bw.close();
				}
			} catch (IOException ex) {
				throw PubUtil.getBaseException("20000000", ex, "文件操作异常，" + ex); // 20000000通用系统错误
			}
		}
		
		FileDTO fileDao = new FileDTO();
		fileDao.setFileName(file.getName());
		fileDao.setSubFilePath(file.getParent());
		
		return fileDao;
	}
}
