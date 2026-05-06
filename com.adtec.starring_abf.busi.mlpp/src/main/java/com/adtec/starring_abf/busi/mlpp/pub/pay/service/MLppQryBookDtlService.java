package com.adtec.starring_abf.busi.mlpp.pub.pay.service;

import java.util.ArrayList;
import java.util.List;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookDtlResDctListDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookListResBookListSubListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.offline.entify.OfflineDtlDO;
import com.adtec.starring_abf.busi.mlpp.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.BookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.dao.DctBookDao;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.BookDOConst;
import com.adtec.starring_abf.busi.mlpp.pub.pay.entity.DctBookDO;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import org.springframework.util.CollectionUtils;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppQryBookDtlService.java<br>
 * 功能说明: 通用缴费流水详细查询服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： yangjqa<br>
 * 开发时间: 2023年8月10日上午9:39:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yangjqa 创建<br>
 */
public class MLppQryBookDtlService {
	// 单例模式
	private static MLppQryBookDtlService inst = null;

	private MLppQryBookDtlService() {
	}

	public static synchronized MLppQryBookDtlService getInstance() {
		if (inst == null) {
			inst = new MLppQryBookDtlService();
		}
		return inst;
	}

	public MLppQryBookDtlResDTO dealMLppQryBookDtl(MLppQryBookDtlReqDTO reqDTO) throws Exception {
		MLppQryBookDtlResDTO mLppQryBookDtlResDTO = new MLppQryBookDtlResDTO();
		String logFile = PubUtil.getLogFile();
		BookDO bookDO = null;
		boolean isOnline = ParaBusiBaseDO.isOnline();
		//如果渠道是运管平台
		if ("160".equals(SysHeadUtil.getChnlNo())){
			bookDO = BookDao.getInstance().getBookByPlatDateSeq(reqDTO.getOrigReqSeq(),reqDTO.getOrigReqDate());
		}else{
			bookDO = BookDao.getInstance().getBookDOByReqSeq(reqDTO.getOrigReqDate(), reqDTO.getOrigReqSeq(),
					reqDTO.getChnlNo());
		}

		if (bookDO == null) {
			throw PubUtil.getBaseException(CommUtil.ERROR_DB_NOFUND, "不存在符合要求的记录");
		} else {
			mLppQryBookDtlResDTO.setPlatDate(bookDO.getPlatDate());
			mLppQryBookDtlResDTO.setPlatSeq(bookDO.getPlatSeq());
			mLppQryBookDtlResDTO.setReqDate(bookDO.getReqDate());
			mLppQryBookDtlResDTO.setReqSeq(bookDO.getReqSeq());
			mLppQryBookDtlResDTO.setReqTime(bookDO.getReqTime());
			mLppQryBookDtlResDTO.setRespDate(bookDO.getRespDate());
			mLppQryBookDtlResDTO.setRespSeq(bookDO.getRespSeq());
			mLppQryBookDtlResDTO.setTranTp(bookDO.getTranTp());
			mLppQryBookDtlResDTO.setTranCode(bookDO.getTranCode());
			mLppQryBookDtlResDTO.setTranStat(bookDO.getTranStat());
			mLppQryBookDtlResDTO.setHostDate(bookDO.getHostDate());
			mLppQryBookDtlResDTO.setHostSeq(bookDO.getHostSeq());
			mLppQryBookDtlResDTO.setHostStat(bookDO.getHostStat());
			mLppQryBookDtlResDTO.setDctFlg(bookDO.getDctFlg());
			mLppQryBookDtlResDTO.setDctDate(bookDO.getDctDate());
			mLppQryBookDtlResDTO.setDctSeq(bookDO.getDctSeq());
			mLppQryBookDtlResDTO.setDctStat(bookDO.getDctStat());
			mLppQryBookDtlResDTO.setOthDate(bookDO.getOthDate());
			mLppQryBookDtlResDTO.setOthSeq(bookDO.getOthSeq());
			mLppQryBookDtlResDTO.setOthStat(bookDO.getOthStat());
			mLppQryBookDtlResDTO.setChnlNo(bookDO.getChnlNo());
			mLppQryBookDtlResDTO.setLegaNo(bookDO.getLegaNo());
			mLppQryBookDtlResDTO.setBusiNo(bookDO.getBusiNo());
			mLppQryBookDtlResDTO.setBusiName(bookDO.getBusiName());
			mLppQryBookDtlResDTO.setEntrNo(bookDO.getEntrNo());
			mLppQryBookDtlResDTO.setEntrName(bookDO.getEntrName());
			mLppQryBookDtlResDTO.setTermNo(bookDO.getTermNo());
			mLppQryBookDtlResDTO.setTlrNo(bookDO.getTlrNo());
			mLppQryBookDtlResDTO.setBrch(bookDO.getBrch());
			mLppQryBookDtlResDTO.setAuthTlrNo(bookDO.getAuthTlrNo());
			mLppQryBookDtlResDTO.setAuthBrch(bookDO.getAuthBrch());
			mLppQryBookDtlResDTO.setInsptTlrNo(bookDO.getInsptTlrNo());
			mLppQryBookDtlResDTO.setInsptBrch(bookDO.getInsptBrch());
			mLppQryBookDtlResDTO.setRecvSndFlg(bookDO.getRecvSndFlg());
			mLppQryBookDtlResDTO.setAmt(bookDO.getAmt());
			mLppQryBookDtlResDTO.setLateFeeAmt(bookDO.getLateFeeAmt());
			mLppQryBookDtlResDTO.setFeeAmt(bookDO.getFeeAmt());
			mLppQryBookDtlResDTO.setDctAmt(bookDO.getDctAmt());
			mLppQryBookDtlResDTO.setTotAmt(bookDO.getTotAmt());
			mLppQryBookDtlResDTO.setPrctlAmt(bookDO.getPrctlAmt());
			mLppQryBookDtlResDTO.setRfndStat(bookDO.getRfndStat());
			mLppQryBookDtlResDTO.setRfndAmt(bookDO.getRfndAmt());
			mLppQryBookDtlResDTO.setPayTp(bookDO.getPayTp());
			mLppQryBookDtlResDTO.setCurr(bookDO.getCurr());
			mLppQryBookDtlResDTO.setCashRemFlg(bookDO.getCashRemFlg());
			mLppQryBookDtlResDTO.setPayAcct(bookDO.getPayAcct());
			mLppQryBookDtlResDTO.setPayAcctName(bookDO.getPayAcctName());
			mLppQryBookDtlResDTO.setPayeeAcct(bookDO.getPayeeAcct());
			mLppQryBookDtlResDTO.setPayeeAcctName(bookDO.getPayeeAcctName());
			mLppQryBookDtlResDTO.setWdrMeth(bookDO.getWdrMeth());
			mLppQryBookDtlResDTO.setVchTp(bookDO.getVchTp());
			mLppQryBookDtlResDTO.setVchNo(bookDO.getVchNo());
			mLppQryBookDtlResDTO.setVchDate(bookDO.getVchDate());
			mLppQryBookDtlResDTO.setCertTp(bookDO.getCertTp());
			mLppQryBookDtlResDTO.setCertNo(bookDO.getCertNo());
			mLppQryBookDtlResDTO.setSumCode(bookDO.getSumCode());
			mLppQryBookDtlResDTO.setSumDesc(bookDO.getSumDesc());
			mLppQryBookDtlResDTO.setPrtStat(bookDO.getPrtStat());
			mLppQryBookDtlResDTO.setPayNo(bookDO.getPayNo());
			mLppQryBookDtlResDTO.setOweMonth(bookDO.getOweMonth());
			mLppQryBookDtlResDTO.setAddr(bookDO.getAddr());
			mLppQryBookDtlResDTO.setName(bookDO.getName());
			mLppQryBookDtlResDTO.setCtctPhoneNo(bookDO.getCtctPhoneNo());
			mLppQryBookDtlResDTO.setBillNo(bookDO.getBillNo());
			mLppQryBookDtlResDTO.setPayDate(bookDO.getPayDate());
			mLppQryBookDtlResDTO.setRetCode(bookDO.getRetCode());
			mLppQryBookDtlResDTO.setRetMsg(bookDO.getRetMsg());
			mLppQryBookDtlResDTO.setOpenCustBrch(bookDO.getOpenCustBrch());

			//只有非联机缴费 才需要去数据库查询组装对应的二级循环列表
			if (!isOnline) {
				List<MLppQryBookListResBookListSubListDTO> subList = new ArrayList<>();
				//使用平台流水和平台日期
				OfflineDtlDO whereSubBookDO = new OfflineDtlDO();
				whereSubBookDO.setPlatDate(bookDO.getPlatDate());
				whereSubBookDO.setPlatSeq(bookDO.getPlatSeq());
				//根据流水和日期获取这笔缴费的详细信息 诸如学号、姓名等
				List<OfflineDtlDO> offlineDtlDOList = BookDao.getInstance().getSubList(whereSubBookDO);
				if (!CollectionUtils.isEmpty(offlineDtlDOList)) {
					for (OfflineDtlDO offlineDtlDO : offlineDtlDOList) {
						MLppQryBookListResBookListSubListDTO itemDto = new MLppQryBookListResBookListSubListDTO();
						itemDto.setOweMonth(offlineDtlDO.getOweMonth());
						itemDto.setDctAmt(offlineDtlDO.getDctAmt());
						itemDto.setProjName(offlineDtlDO.getProjName());
						itemDto.setSubSer(offlineDtlDO.getSubSer());
						itemDto.setTotAmt(offlineDtlDO.getTotAmt());
						subList.add(itemDto);
					}
				}
				mLppQryBookDtlResDTO.setmLppQryBookDtlResSubListDTOList(subList);
			}
			DctBookDO whereDctBookDO = new DctBookDO();
			whereDctBookDO.setPlatDate(bookDO.getPlatDate());
			whereDctBookDO.setPlatSeq(bookDO.getPlatSeq());
			List<MLppQryBookDtlResDctListDTO> mLppQryBookDtlResDctListDTOList = new ArrayList<MLppQryBookDtlResDctListDTO>();
			//如果是退费的流水 赋值原交易日期和原交易流水
			if(bookDO.getTranTp().equals(BookDOConst.TRAN_TP_RTN_PAY)){
				whereDctBookDO.setPlatDate(bookDO.getRevsDate());
				whereDctBookDO.setPlatSeq(bookDO.getRevsSeq());
			}
			List<DctBookDO> dctBookDOList = DctBookDao.getInstance().listDctBookDO(whereDctBookDO);
			if (dctBookDOList != null) {
				for (int j = 0; j < dctBookDOList.size(); j++) {
					MLppQryBookDtlResDctListDTO mLppQryBookDtlResDctListDTO = new MLppQryBookDtlResDctListDTO();
					mLppQryBookDtlResDctListDTO.setDctId(dctBookDOList.get(j).getDctId());
					mLppQryBookDtlResDctListDTO.setDctName(dctBookDOList.get(j).getDctName());
					mLppQryBookDtlResDctListDTO.setDctTp(dctBookDOList.get(j).getDctTp());
					mLppQryBookDtlResDctListDTO.setDctSubTp(dctBookDOList.get(j).getDctSubTp());
					mLppQryBookDtlResDctListDTO.setDctQta(dctBookDOList.get(j).getDctQta());
					mLppQryBookDtlResDctListDTO.setDctAmt(dctBookDOList.get(j).getDctAmt());
					mLppQryBookDtlResDctListDTO.setDctBankAmt(dctBookDOList.get(j).getDctBankAmt());
					mLppQryBookDtlResDctListDTO.setDctMertAmt(dctBookDOList.get(j).getDctMertAmt());
					mLppQryBookDtlResDctListDTO.setDctFeeTP(dctBookDOList.get(j).getDctFeeTp());
					mLppQryBookDtlResDctListDTO.setDctBankPart(dctBookDOList.get(j).getDctBankPart());
					mLppQryBookDtlResDctListDTO.setDctMertPart(dctBookDOList.get(j).getDctMertPart());
					mLppQryBookDtlResDctListDTO.setDctDesc(dctBookDOList.get(j).getDctDesc());
					mLppQryBookDtlResDctListDTO.setDctBankAcct(dctBookDOList.get(j).getDctBankAcct());
					mLppQryBookDtlResDctListDTO.setDctBankBrch(dctBookDOList.get(j).getDctBankBrch());
					mLppQryBookDtlResDctListDTO.setDctMertAcct(dctBookDOList.get(j).getDctMertAcct());
					mLppQryBookDtlResDctListDTO.setDctBankAcctName(dctBookDOList.get(j).getDctBankAcctName());
					mLppQryBookDtlResDctListDTO.setDctMertBrch(dctBookDOList.get(j).getDctMertBrch());
					mLppQryBookDtlResDctListDTO.setDctMertBrchName(dctBookDOList.get(j).getDctMertBrchName());
					mLppQryBookDtlResDctListDTO.setDctShareTp(dctBookDOList.get(j).getDctShareTp());
					mLppQryBookDtlResDctListDTOList.add(mLppQryBookDtlResDctListDTO);
				}
			}
			mLppQryBookDtlResDTO.setMLppQryBookDtlResDctListDTOList(mLppQryBookDtlResDctListDTOList);
		}

		return mLppQryBookDtlResDTO;
	}

}
