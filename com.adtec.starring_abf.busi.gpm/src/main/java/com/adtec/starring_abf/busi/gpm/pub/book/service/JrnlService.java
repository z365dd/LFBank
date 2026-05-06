package com.adtec.starring_abf.busi.gpm.pub.book.service;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.JrnlDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.JrnlDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称 : JrnlService_1_00_001<br>
 * 功能说明: 新增操作流水表记录<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn <br>
 * 开发时间: 2018年6月29日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 20180629 梁举仁 创建
 */

public class JrnlService {

	// 单例模式
	private static JrnlService inst = null;

	// 构造方法访问权限为protected，允许从这个类继承
	protected JrnlService() {
	}

	public static synchronized JrnlService getInstance() {
		if (inst == null) {
			inst = new JrnlService();
		}
		return inst;
	}

	/**
	 * 预计操作登记表
	 */
	public void insertJrnl() {
		String logFile = PubUtil.getLogFile();
		// 取输入数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String inElemName = svcLogic.getInElemName();
		CompSDO req = ElemUtil.getRootSDO(inElemName);

		// 实例化DO
		JrnlDO jrnlDO = new JrnlDO();
		TrcLog.info(logFile, "实例化DO成功");

		// 取通用缴费模型公共域
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");

		// 获取参数表信息
		jrnlDO.setPlatDate((String) gpmPub.getValue("PLAT_DATE")); // 平台日期
		jrnlDO.setPlatSeq((String) gpmPub.getValue("PLAT_SEQ")); // 平台流水
		jrnlDO.setTntNo((String) gpmPub.getValue("TNT_NO")); // 租户号
		jrnlDO.setNodeNo((String) gpmPub.getValue("NODE_NO")); //节点号
		jrnlDO.setSysDt((String) gpmPub.getValue("SYS_DT"));// 系统日期时间
		jrnlDO.setWholeSeq((String) gpmPub.getValue("WHOLE_SEQ")); //全局流水号
		jrnlDO.setReqSys((String) gpmPub.getValue("CHNL_NO"));// 请求系统号
		jrnlDO.setReqDate((String) gpmPub.getValue("REQ_DATE")); //请求方日期
		jrnlDO.setReqSeq((String) gpmPub.getValue("REQ_SEQ")); //请求方流水
		jrnlDO.setReqTime(DateTool.getCurTime()); // 请求方时间
		jrnlDO.setRespDate((String) gpmPub.getValue("RESP_DATE"));// 响应日期
		jrnlDO.setRespSeq((String) gpmPub.getValue("RESP_SEQ"));// 响应流水
		jrnlDO.setRetCode(JrnlDO.TRAN_STAT_FALSE_CODE); // 响应码
		jrnlDO.setRetMsg(JrnlDO.TRAN_STAT_FALSE_MSG); // 响应信息
		jrnlDO.setChnlNo(CommUtil.trim((String) gpmPub.getValue("CHNL_NO"))); // 发起渠道编号
		jrnlDO.setLegaNo((String) gpmPub.getValue("LEGA_NO")); // 法人号
		jrnlDO.setTranCode((String) gpmPub.getValue("TRAN_CODE")); // 交易码
		jrnlDO.setBusiNo(CommUtil.trim((String) gpmPub.getValue("BUSI_NO"))); // 业务编号
		if (GpmUtil.isKeyExist(req, "BUSI_NAME"))
			jrnlDO.setBusiName(CommUtil.trim((String) req.getValue("BUSI_NAME"))); // 业务名称
		jrnlDO.setEntrNo(CommUtil.trim((String) gpmPub.getValue("ENTR_NO"))); // 代理单位编号
		if (GpmUtil.isKeyExist(req, "ENTR_NAME"))
			jrnlDO.setEntrName(CommUtil.trim((String) req.getValue("ENTR_NAME"))); // 代理单位名称
		jrnlDO.setTermNo(CommUtil.trim((String) gpmPub.getValue("CHNL_NO")));// 终端号
		jrnlDO.setTlrNo((String) gpmPub.getValue("TLR_NO")); // 柜员
		jrnlDO.setBrch((String) gpmPub.getValue("BRCH")); // 机构
		jrnlDO.setAuthTlrNo((String) gpmPub.getValue("AUTH_TLR_NO")); // 授权柜员
		jrnlDO.setStat(JrnlDO.TRAN_STAT_ABNOR);// 状态"01-正常02-异常"

		JrnlDao jrnlDao = JrnlDao.getInstance();
		jrnlDao.insertJrnl(jrnlDO);
		DBUtil.commit();

		TrcLog.info(logFile, "登记操作流水表成功");
	}

	/**
	 * 更新操作流水表
	 */
	public void updateJrnl(String stat) {

		// 取通用缴费模型公共域
		// 取输出数据对象
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		CompSDO errPub = (CompSDO) ElemUtil.getRootSDO("__PLAT_FLOW");
		JrnlDO jrnlDO = new JrnlDO();

		jrnlDO.setPlatDate((String) gpmPub.getValue("PLAT_DATE")); // 平台日期
		jrnlDO.setPlatSeq((String) gpmPub.getValue("PLAT_SEQ")); // 平台流水

		if (JrnlDO.TRAN_STAT_SUCC.equals(stat)) {
			jrnlDO.setStat(JrnlDO.TRAN_STAT_NOR);
			jrnlDO.setRetMsg(JrnlDO.TRAN_STAT_SUCC_MSG);
			jrnlDO.setRetCode(JrnlDO.TRAN_STAT_SUCC_CODE);
			jrnlDO.setRespDate(CommUtil.trim((String) gpmPub.getValue("RESP_DATE")));
			jrnlDO.setRespSeq(CommUtil.trim((String) gpmPub.getValue("RESP_SEQ")));
		} else if (JrnlDO.TRAN_STAT_FALSE.equals(stat)) {
			jrnlDO.setStat(JrnlDO.TRAN_STAT_ABNOR);
			jrnlDO.setRetMsg((String) errPub.getValue("__ERR_MSG"));
			jrnlDO.setRetCode((String) errPub.getValue("__ERR_CODE"));
		}

		JrnlDao jrnlDao = JrnlDao.getInstance();
		jrnlDao.updateJrnl(jrnlDO);
		DBUtil.commit();
	}
}
