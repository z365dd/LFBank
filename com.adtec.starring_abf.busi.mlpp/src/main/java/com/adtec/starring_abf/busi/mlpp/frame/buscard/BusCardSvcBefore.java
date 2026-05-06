package com.adtec.starring_abf.busi.mlpp.frame.buscard;

import java.util.Map;

import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.InSysHeadResUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 公交卡交易公共前处理
 */
public class BusCardSvcBefore extends PubFuncDefault {
	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		// 先清理本线程数据localMap
		PubUtil.removeLocalMap();

		// 生成平台流水号
		String platSeq = LppsUtils.getPlatSeq();
		if (StringTool.isNullOrEmpty(platSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "获取平台流水号失败");
		}
		PubUtil.getLocalMap().put("PLAT_SEQ", platSeq);
		PubUtil.getPlatDate();
		// 开启事务。
		DBUtil.begin();
		// 自动任务直接返回
		if (ElemUtil.isSvcLogicAutoTask()) {
			return;
		}
		// 对返回报文赋默认值，默认为交易失败
		InSysHeadResUtil.setTranStat(CommUtil.TRAN_STAT_FAIL);// F-交易失败
		Map<String, Object> localMap = PubUtil.getLocalMap();

		CompSDO req = ElemUtil.getInSdo();
		String busiNo = LocalHeadUtil.getBusiNo();
		// 根据关联系统编号获取业务信息，放在本地缓存中。
		if (StringTool.isNullOrEmpty(busiNo)) {
			// 根据渠道上送的关联系统标识获取业务编号
			if (LppsUtils.isKeyExist(req, "OTH_SYS")) {
				// 业务编号
				String othSys = (String) req.getValue("OTH_SYS");
				Map<String, Object> busiParaBySys = LppsUtils.getBusiParaBySys(othSys);
//				TrcLog.info(logFile, "获取业务数据成功：" + busiParaBySys.toString());
				localMap.put("BUSI_PARA", busiParaBySys);
				// 根据业务编号加载业务参数：t_pip_busi_para
				LocalHeadUtil.setBusiNo((String) busiParaBySys.get("BUSI_NO"));
				PubUtil.loadPara();
				// 业务检查
				busiNo = (String) busiParaBySys.get("BUSI_NO");
				LocalHeadUtil.setBusiNo(busiNo);
				if (!StringTool.isNullOrEmpty(busiNo)) {
					// 业务状态检查
					PubUtil.chkBusi(busiNo);

					// 业务渠道开通检查
					PubUtil.chkBusiChnlOpen(busiNo, SysHeadUtil.getChnlNo());

					// 业务机构开通检查
					PubUtil.chkBusiBrchOpen(busiNo, AppHeadUtil.getBrch());
				}
			}
		} else {
			// 业务状态检查
			PubUtil.chkBusi(busiNo);
			// 业务渠道开通检查
			PubUtil.chkBusiChnlOpen(busiNo, SysHeadUtil.getChnlNo());
			// 业务机构开通检查
			PubUtil.chkBusiBrchOpen(busiNo, AppHeadUtil.getBrch());
		}

		// 检查交易控制
		String svcCode = PubUtil.getLocalSvcCode();
		String sceneNo = AppHeadUtil.getSceneNo();
		String compNo = PubUtil.getCompNo();// 获取服务对应组件号
		// 渠道检查
		PubUtil.chkChnl(SysHeadUtil.getChnlNo());
		// 服务校验
		PubUtil.chkSvc(compNo, svcCode);
		// 服务场景校验
		PubUtil.chkSvcScene(compNo, svcCode, sceneNo);
	}

}
