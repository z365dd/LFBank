package com.adtec.starring_abf.busi.gpm.pub.book.service;

import java.util.List;
import java.util.Map;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookBusiElemConfDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.BookBusiElemDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemConfDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookBusiElemDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

public class BookBusiElemConfService {

	String logFile = PubUtil.getLogFile();
	// 单例模式
	private static BookBusiElemConfService inst = null;

	public static synchronized BookBusiElemConfService getInstance() {
		if (inst == null) {
			inst = new BookBusiElemConfService();
		}
		return inst;
	}

	public void bookBusiElemConfDeal(String clobCompSDO, String flag) {
		String logFile = PubUtil.getLogFile();

		if (!StringTool.isNullOrEmpty(clobCompSDO)) {
			@SuppressWarnings("unchecked")
			Map<String, Object> jsonInMap = (Map<String, Object>) GpmUtil.jsonToStringPubDeal(clobCompSDO, "1");
			if (jsonInMap.isEmpty()) {
				return;
			}
			
			// 循环获取配置表中的数据元素键
			BookBusiElemConfDao bookBusiElemConfDao = BookBusiElemConfDao.getInstance();
			BookBusiElemDao bookBusiElemDao = BookBusiElemDao.getInstance();
			BookBusiElemDO bookBusiElemDO = new BookBusiElemDO();
			List<BookBusiElemConfDO> bookBusiElemList = bookBusiElemConfDao.ListBookBusiElemConf(
					CommUtil.trim(PubUtil.getLocalSvcCode()),
					CommUtil.trim(LocalHeadUtil.getBusiNo()), flag);

			for (int i=0; i<bookBusiElemList.size(); i++) {
				BookBusiElemConfDO confReq = bookBusiElemList.get(i);

				if (BookBusiElemConfDO.IS_CHECK_NULL_Y.equals(confReq.getFlg())
						&& StringTool.isNullOrEmpty((String) jsonInMap.get(confReq.getElemKey()))) {
					throw PubUtil.getBaseException("80001004", "非空项校验失败[" + confReq.getElemKey() + "]");
				}
				TrcLog.info(logFile, "返回标志。。。。"+jsonInMap.get(confReq.getElemKey()));
				if (jsonInMap.get(confReq.getElemKey()) == null) {
					continue;
				}
				bookBusiElemDO.setPlatDate(CommUtil.trim(PubUtil.getPlatDate()));
				bookBusiElemDO.setPlatSeq(CommUtil.trim((String) PubUtil.getLocalMap().get("PLAT_SEQ")));
				bookBusiElemDO.setElemKey(confReq.getElemKey());
				bookBusiElemDO.setElemKv((String) jsonInMap.get(confReq.getElemKey()));
				bookBusiElemDO.setElemName(confReq.getElemName());
				bookBusiElemDao.insertBookBusiElem(bookBusiElemDO);
			}
		}
	}
}
