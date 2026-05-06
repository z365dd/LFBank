package com.adtec.starring_abf.busi.mlpp.web.chk;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkErrDealReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkErrDealResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.service.ChkErrDealService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : MLppChkDealErr<br>
 * 功能说明: 差错处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间: 2023年8月12日上午10:58:02<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月12日 yanjgqa 创建<br>
 */
public class MLppChkErrDeal extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		// 从数据对象构建实体类DTO
		MLppChkErrDealReqDTO chkDealErrReqDTO = new MLppChkErrDealReqDTO();

		// 获取对账规则
		String busiNo = chkDealErrReqDTO.getBusiNo();
		HashMap<String, Object> param = new HashMap<>();
		param.put("BUSI_NO", busiNo);
		List<Map<String, Object>> listMap = RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
		if (listMap == null) {
			TrcLog.error(logFile, "获取业务[" + busiNo + "]对应的业务表缓存数据失败");
			throw new BaseException("20000014");
		}

		// 调账处理
		MLppChkErrDealResDTO chkDealErrResDTO = ChkErrDealService.getInstance().dealErrFlow(chkDealErrReqDTO);

		chkDealErrResDTO.toDataPool();

	}
}