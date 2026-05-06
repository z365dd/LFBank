package com.adtec.starring_abf.busi.mlpp.frame;

import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.util.LppsUtils;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.util.*;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : SvcBefore<br>
 * 功能说明: 生活缴费平台模型服务前处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间: 2023年08月09日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023-08-09 yangjqa 创建<br>
 */
public class SvcBefore extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();

		// SeqUtil.getPlatSeq()这个方法会查询平台日期表多次，不要使用了。
//		String platSeq = SeqUtil.getPlatSeq();
		String platSeq = LppsUtils.getPlatSeq();
		if (StringTool.isNullOrEmpty(platSeq)) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "获取平台流水号失败");
		}
		PubUtil.getLocalMap().put("PLAT_SEQ", platSeq);
		CLog.info(logFile, "平台流水[%s]平台日期[%s]", () -> platSeq, () -> PubUtil.getPlatDate());
		if (ElemUtil.isSvcLogicAutoTask()) {
			return;// 自动任务直接返回
		}
		if (StringTool.isNullOrEmpty(LocalHeadUtil.getBusiNo())) {
			String svcName = ElemUtil.getString("__GDTA_FORMAT[0].__GDTA_SVCNAME");
			// 查询客户缴费记录是根据业务类型查询，没有根据业务编号 || 对账查询为空的时候是查询所有的业务编号 || 差错查询支持查询所有业务编号 || 商户入账查询中支持所有业务编号
			if (!"MLppCustPayQry".equals(svcName)
					&& !"MLppChkQry".equals(svcName)
					&& !"MLppQryBookList".equals(svcName)
					&& !"MLppAcctConfm".equals(svcName)
					&& !"MLppMerRecList".equals(svcName)
					&& !"MLppMngProjMod".equals(svcName)
					&& !"MLppMngProjQry".equals(svcName)
					&& !"MLppProjInspMod".equals(svcName)
					&& !"MLppProjInspQry".equals(svcName)
					&& !"MLppErrListQry".equals(svcName)
					&& !"MLppYKTRefund".equals(svcName)) {//一卡通退款不校验商户编号
				throw new BaseException(CommUtil.ERROR_CHECK, "商户编号不能为空");
			}
		}
		String chnlNo = PubUtil.getPubHead().getSysHeadDo().getChnlNo();
		if (!StringTool.isNullOrEmpty(chnlNo)) {
			// 获取响应流水
			String respSeq = LppsUtils.getPlatSeq();
			// 行内渠道
			if (MLppUtil.isBankChnl(chnlNo)) {
				PubUtil.getLocalMap().put("RESP_SEQ", respSeq);
			} else {
//				String respSeq = MLppUtil.getOutSysRespSeq(chnlNo);
				PubUtil.getLocalMap().put("RESP_SEQ", respSeq);
			}
			CLog.info(logFile, "RESP_SEQ[%s]", () -> PubUtil.getLocalMap().get("RESP_SEQ"));
			if (!MLppUtil.isBankChnl(chnlNo)) {// 非柜面渠道从渠道表中取机构跟柜员
				List<Map<String, Object>> chnlParaMap = RedisUtil.getChnlParaMap(chnlNo);
				CLog.debug(logFile, "Redis参数为%s", () -> chnlParaMap.get(0).toString());
				String tlrNo = (String) chnlParaMap.get(0).get("TLR_NO");
				String brch = (String) chnlParaMap.get(0).get("BRCH");
				ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].TLR_NO[0]", tlrNo);
				ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].BRCH[0]", brch);
			}
		}

		LppsUtils.chkBusiTimeCtrl();

		CLog.info(logFile, "业务[%s]柜员[%s]机构[%s]渠道[%s]渠道流水[%s],渠道日期[%s]", () -> LocalHeadUtil.getBusiNo(),
				() -> AppHeadUtil.getTlrNo(), () -> AppHeadUtil.getBrch(), () -> SysHeadUtil.getChnlNo(),
				() -> SysHeadUtil.getChnlSeq(), () -> SysHeadUtil.getChnlDate());

	}
}
