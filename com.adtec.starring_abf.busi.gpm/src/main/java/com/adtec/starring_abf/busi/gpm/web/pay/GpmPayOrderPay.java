package com.adtec.starring_abf.busi.gpm.web.pay;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.MarketingDao;
import com.adtec.starring_abf.busi.gpm.pub.book.dao.PayInfoDao;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.MarketingDO;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.PayInfoDO;
import com.adtec.starring_abf.busi.gpm.pub.pay.PayService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOrderPayReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmPayOrderPayResDTO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.DBUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmPayOrderPay<br>
 * 功能说明: 订单缴费<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa@adtec.com.cn <br>
 * 开发时间: 2023年2月27日 下午16:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录: <br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========   =======    ===========================================<br>
 * 2023年2月27日		yangjqa		创建
 */

public class GpmPayOrderPay extends PubFuncDefault{
	@SuppressWarnings("unchecked")
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		//构建平台请求数据对象到订单缴费服务DTO
		PayService payService = PayService.getInstance();
		GpmPayOrderPayReqDTO payOrderPayReqDTO = new GpmPayOrderPayReqDTO();
		GpmPayOrderPayResDTO payOrderPayResDTO = new GpmPayOrderPayResDTO();
		
		String busiNo =LocalHeadUtil.getBusiNo();
		if (GpmUtil.isChkEnd(busiNo, PubUtil.getPlatDate())){//清算日期已对账
			throw new BaseException("80001071", PubUtil.getPlatDate());
		}
		
		// 缴费前检查订单状态
		String msgClob = (String) payOrderPayReqDTO.getMsgClob();
		TrcLog.log(logFile, "Map内容：" + msgClob);
		List<Map<?, ?>> listJson = new ArrayList<Map<?, ?>>();
		Map<String, Object> jsonInMap = null;
		if (!StringTool.isNullOrEmpty(msgClob)) {
			jsonInMap = (Map<String, Object>) GpmUtil.jsonToStringPubDeal(msgClob, "1");
			listJson = (List<Map<?, ?>>) jsonInMap.get("LIST");
		}
		else {
			throw new BaseException(CommUtil.ERROR_CHECK, "订单信息不能为空");
		}
		for (int k=0; k<listJson.size(); k++) {
			String projNo = (String) listJson.get(k).get("PRO_NO");
			if (!StringTool.isNullOrEmpty(projNo)) {
				PayInfoDO wherePayInfoDO = new PayInfoDO();
				wherePayInfoDO.setBusiNo(busiNo);
				wherePayInfoDO.setPayNo(payOrderPayReqDTO.getPayNo());
				wherePayInfoDO.setProjNo(projNo);
				PayInfoDO origPayInfoDO = PayInfoDao.getInstance().getPayInfoDO(wherePayInfoDO);
				if (origPayInfoDO == null) {
					throw new BaseException(CommUtil.ERROR_CHECK, "缴费订单不存在,订单号:"+projNo);
				}
				if (PayInfoDO.STAT_SUCC.equals(origPayInfoDO.getStat())) {
					throw new BaseException(CommUtil.ERROR_CHECK, "该订单已缴,订单号:"+projNo);
				}
			}
		}
		// 核查优惠是否存在
		MarketingDO origMarketingDO = new MarketingDO();
		MarketingDO whereMarketingDO = new MarketingDO();
		if (!StringTool.isNullOrEmpty((String)jsonInMap.get("RULE_NO"))) {
			whereMarketingDO.setRuleNo((String)jsonInMap.get("RULE_NO"));
			origMarketingDO = MarketingDao.getInstance().getMarketingDO(whereMarketingDO);
			if (origMarketingDO != null) {
				if (!"00".equals(origMarketingDO.getStat())) {
					throw new BaseException(CommUtil.ERROR_CHECK, "营销活动规则已失效");
				}
				String data=origMarketingDO.getEndTime();
				String date=data.substring(0, 4)+data.substring(5,7)+data.substring(8,10);
				if (DateTool.compareDate("yyyyMMdd", PubUtil.getPlatDate(), date)>0) {// 平台日期大于结束日期
					throw new BaseException(CommUtil.ERROR_CHECK, "营销活动规则已超过结束日期");
				}
			}
		}
		
		//处理订单缴费
		payService.gpmPayOrderPay( payOrderPayReqDTO, payOrderPayResDTO);
		
		// 更新订单信息
		for (int k=0; k<listJson.size(); k++) {
			String projNo = (String) listJson.get(k).get("PRO_NO");
			if (!StringTool.isNullOrEmpty(projNo)) {
				PayInfoDO wherePayInfoDO = new PayInfoDO();
				wherePayInfoDO.setBusiNo(busiNo);
				wherePayInfoDO.setPayNo(payOrderPayReqDTO.getPayNo());
				wherePayInfoDO.setProjNo(projNo);
				PayInfoDO uptPayInfoDO = new PayInfoDO();
				uptPayInfoDO.setStat(PayInfoDO.STAT_SUCC);
				PayInfoDao.getInstance().updatePayInfo(uptPayInfoDO, wherePayInfoDO);
			}
			
		}
		
		// 更新营销活动表
		if (origMarketingDO != null) {
			double endAmt = origMarketingDO.getEndAmt();
			BigDecimal amt1 = new BigDecimal(payOrderPayReqDTO.getAmt());
			BigDecimal amt2 = new BigDecimal(payOrderPayReqDTO.getTotAmt());
			BigDecimal totAmt = amt1.subtract(amt2);
			BigDecimal amt3 = new BigDecimal(endAmt);
			BigDecimal totAmt1 = amt3.add(totAmt);
			
			MarketingDO uptMarketingDO = new MarketingDO();
			uptMarketingDO.setEndAmt(totAmt1.doubleValue());
			MarketingDao.getInstance().updateMarketing(uptMarketingDO, whereMarketingDO);
			
			DBUtil.commit();
		}
		
		
		// 拼接记账组件及外来返回的 MSG_CLOB，返回给内联
		payOrderPayResDTO.setMsgClob(payService.msgClobMerge());
		//映射到平台数据对象
		payOrderPayResDTO.toDataPool();
	}
}