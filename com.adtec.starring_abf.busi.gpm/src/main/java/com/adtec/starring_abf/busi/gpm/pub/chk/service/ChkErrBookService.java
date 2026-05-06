package com.adtec.starring_abf.busi.gpm.pub.chk.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.SvcJrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.SvcJrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.outsvc.fact.service.FActService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkDealErrReqLISTDTO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : ChkErrBookService_1_00_001<br>
 * 功能说明: 差错表工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangchen@adtec.com.cn <br>
 * 开发时间: 2018年7月3日 下午16:03:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180703 杨晨 创建
 */

public class ChkErrBookService {

	// 单例模式
	private static ChkErrBookService inst = null;

	public static synchronized ChkErrBookService getInstance() {
		if (inst == null) {
			inst = new ChkErrBookService();
		}
		return inst;
	}

	
	/**
	 * 对账差错处理流程
	 * @param gpmChkDealErrReqLISTDTO 单笔差错
	 * @param chkParticipator 差错处理参与方：02-三方对账	01-两方对账
	 * 
	 */
	public void dealErrFlow(GpmChkDealErrReqLISTDTO gpmChkDealErrReqLISTDTO,String chkParticipator) {
		if("01".equals(chkParticipator)){
			dealOneErrTwo(gpmChkDealErrReqLISTDTO);
		}else {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"暂不支持三方对账的调账机制");
		}
	}
	/**
	 * 两方对账的差错处理
	 * 
	 * @param chkErrBookDO
	 */
	private void dealOneErrTwo(GpmChkDealErrReqLISTDTO gpmChkDealErrReqLISTDTO) {
		String logFile = PubUtil.getLogFile();
		FActService fActService = FActService.getInstance();
		SvcJrnlDao svcJrnlDao = SvcJrnlDao.getInstance();
		BookDao bookDao = BookDao.getInstance();
		
		String errProcTp = gpmChkDealErrReqLISTDTO.getErrProcTp();
		if("4".equals(errProcTp) || "9".equals(errProcTp)){
			return;
		}
		//差错处理返回的是平台日期平台流水 此为核心流水
		// 获取服务流水
		SvcJrnlDO svcJrnlDO = svcJrnlDao.getSvcJrnlDO(BookDO.SR_FLAG_SEND, SvcJrnlDO.REQ_SYS_FACT, gpmChkDealErrReqLISTDTO.getPlatDate(), gpmChkDealErrReqLISTDTO.getPlatSeq());
		if(svcJrnlDO == null){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"服务调用表记录不存在");
		}
				
		BookDO bookDO = bookDao.getBookDO(svcJrnlDO.getPlatDate(), svcJrnlDO.getPlatSeq());
		if(bookDO == null){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"登记簿记录不存在");
		}
		
		TrcLog.log(logFile,"errProcTp="+errProcTp);
		//"1"-改模型状态为成功"2"-补核心账"3"-冲核心账"4"-人工处理"5"-改模型状态为失败 "9"-不处理
		if("1".equals(errProcTp)){
			if (SvcJrnlDO.TRAN_STAT_SUCC.equals(svcJrnlDO.getTranStat())) {
				bookDO.setStat(BookDO.TRAN_STAT_SUCC);
				bookDO.setHostStat(BookDO.TRAN_STAT_SUCC);
				bookDO.setOthStat(BookDO.TRAN_STAT_SUCC);
				bookDO.setRetMsg("修改本地流水为成功");
				bookDao.updateBook(bookDO);
				DBUtil.commit();
				return;
			}
			svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_SUCC);
			svcJrnlDO.setRetMsg("修改本地流水为成功");
			svcJrnlDao.updateSvcJrnlTranStat(svcJrnlDO);
			
			bookDO.setHostStat(BookDO.TRAN_STAT_SUCC);
			bookDO.setOthStat(BookDO.TRAN_STAT_SUCC);
			bookDO.setStat(BookDO.TRAN_STAT_SUCC);
			bookDO.setRetMsg("修改本地流水为成功");
			bookDao.updateBook(bookDO);
			DBUtil.commit();
		}else if("2".equals(errProcTp)){
			fActService.callFactTranAcctSingle(bookDO,svcJrnlDO);
			bookDO.setHostStat(BookDO.TRAN_STAT_SUCC);
			bookDO.setStat(BookDO.TRAN_STAT_SUCC);
			bookDO.setOthStat(BookDO.TRAN_STAT_SUCC);
			DBUtil.commit();
		}else if("3".equals(errProcTp)){
			fActService.doFactTranAcctRvs(bookDO);
			
			bookDO.setOthStat(BookDO.TRAN_STAT_FAIL);
			bookDO.setHostStat(BookDO.TRAN_STAT_REVERSE);
			bookDO.setStat(BookDO.TRAN_STAT_REVERSE);
			bookDao.updateBook(bookDO);
			DBUtil.commit();
		}else if("5".equals(errProcTp)){
			if (SvcJrnlDO.TRAN_STAT_FAIL.equals(svcJrnlDO.getTranStat())) {
				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"模型状态已经是失败状态，不支持该修改方案");
			}
			svcJrnlDO.setTranStat(SvcJrnlDO.TRAN_STAT_FAIL);
			svcJrnlDO.setRetMsg("30-次方（核心）少账：修改本地流水为失败");
			svcJrnlDao.updateSvcJrnlTranStat(svcJrnlDO);
			
			bookDO.setOthStat(BookDO.TRAN_STAT_FAIL);
			bookDO.setHostStat(BookDO.TRAN_STAT_FAIL);
			bookDO.setStat(BookDO.TRAN_STAT_FAIL);
			bookDO.setRetMsg("30-次方（核心）少账：修改本地流水为失败");
			bookDao.updateBook(bookDO);
			DBUtil.commit();
		}else{
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"暂不支持该差错类型");
		}
		
		//主方差错（模型差错）
//		if(GpmChkDealErrReqLISTDTO.ERR_SRC_SYS_MAIN.equals(errSrcSys)){
//			if("20".equals(errTp)){//20-次方（核心）多账：冲核心
//				TrcLog.log(logFile,"20-次方（核心）多账：冲核心");
//				fActService.doFactTranAcctRvs(bookDO);
//				
//				bookDO.setHostStat(BookDO_1_00_001.TRAN_STAT_REVERSE);
//				bookDO.setStat(BookDO_1_00_001.TRAN_STAT_REVERSE);
//				bookDao.updateBook(bookDO);
//				DBUtil.commit();
//			}else if("30".equals(errTp)){//30-次方（核心）少账：修改本地流水为失败
//				TrcLog.log(logFile,"30-次方（核心）少账：修改本地流水为失败");
//				svcJrnlDO.setTranStat(SvcJrnlDO_1_00_001.TRAN_STAT_FAIL);
//				svcJrnlDO.setRetMsg("30-次方（核心）少账：修改本地流水为失败");
//				svcJrnlDao.updateSvcJrnlTranStat(svcJrnlDO);
//				
//				bookDO.setHostStat(BookDO_1_00_001.TRAN_STAT_FAIL);
//				bookDO.setStat(BookDO_1_00_001.TRAN_STAT_FAIL);
//				bookDO.setRetMsg("30-次方（核心）少账：修改本地流水为失败");
//				bookDao.updateBook(bookDO);
//				DBUtil.commit();
//			}else{
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"暂不支持该差错类型");
//			}
//		}else {//次方差错（核心差错）
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"暂不支持该差错类型");
//			if("20".equals(errTp) || "02".equals(errTp) ){//20-左次方||02右次方（核心）多账：冲核心
//				TrcLog.log(logFile,"20-左次方||02右次方（核心）多账：冲核心");
//				TrcLog.log(logFile,"20-左次方||02右次方（核心）多账：冲核心");
//				fActService.doFactTranAcctRvs(bookDO);
//				
//				bookDO.setHostStat(BookDO_1_00_001.TRAN_STAT_REVERSE);
//				bookDO.setStat(BookDO_1_00_001.TRAN_STAT_REVERSE);
//				bookDO.setRetMsg("20-左次方||02右次方（核心）多账：冲核心");
//				bookDao.updateBook(bookDO);
//				DBUtil.commit();
//			}else{
//				throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"暂不支持该差错类型");
//			}
//		}
	}
}
