package com.adtec.starring_abf.busi.gpm.pub.book.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.BookAuxDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : BookAuxService_1_00_001<br>
 * 功能说明: 新增登记簿流水表记录<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月28日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180628 梁举仁 创建
 */

public class BookAuxService {

	String logFile = PubUtil.getLogFile();
	// 单例模式
	private static BookAuxService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected BookAuxService() {
	}

	public static synchronized BookAuxService getInstance() {
		if (inst == null) {
			inst = new BookAuxService();
		}
		return inst;
	}

	public BookAuxDO initBookAuxDO() throws Exception {

		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		// 取通用缴费模型公共域
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		BookAuxDO bookAuxDO = new BookAuxDO();
		// 辅助表登记
		bookAuxDO.setPlatDate((String) gpmPub.getValue("PLAT_DATE")); // 平台日期
		bookAuxDO.setPlatSeq((String) gpmPub.getValue("PLAT_SEQ")); // 平台流水

		if (GpmUtil.isKeyExist(req, "MSG_CLOB")) {
			TrcLog.log(logFile, "Map内容：" + req.getValue("MSG_CLOB"));
			String msgClob = (String) req.getValue("MSG_CLOB");
			if (!StringTool.isNullOrEmpty(msgClob)) {
				byte[] base64 = CommUtil.decodeBase64(msgClob); // 将Base64转为二进制
				String strBase64 = new String(base64);
				bookAuxDO.setDataClob(strBase64);
			}
		}
		return bookAuxDO;
	}
}
