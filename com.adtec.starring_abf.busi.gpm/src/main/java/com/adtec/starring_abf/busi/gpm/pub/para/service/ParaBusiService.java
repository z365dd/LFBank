package com.adtec.starring_abf.busi.gpm.pub.para.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiEntrDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiPayDO;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiTechDO;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

import io.netty.util.internal.StringUtil;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : ParaService_1_00_001<br>
 * 功能说明: 业务参数工具类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间:  2018年6月23日 上午10:00:00<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                  	 修改人员          	修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 20180623		林耀希			 创建
 */
public class ParaBusiService {

	// 单例模式
	private static ParaBusiService inst = null;

	public static synchronized ParaBusiService getInstance() {
		if (inst == null) {
			inst = new ParaBusiService();
		}
		return inst;
	}


	/**
	 * 转载参数到全局Map中
	 * 
	 * @return 返回包含参数的MAP
	 */
	public void loadPara() {
		String logFile = PubUtil.getLogFile();
		
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String busiNo = CommUtil.trim((String) gpmPub.getValue("BUSI_NO")); // 业务编号
		Map<String, Object> paraMap  = PubUtil.getLocalMap();
		if ( paraMap == null ) {
			TrcLog.error(logFile, "compNo["+GpmUtil.getModlNo()+"]busiNo["+busiNo+"]未配置参数");
			BaseException.clearErrRegInfo();
			ElemUtil.delete("__PLAT_FLOW[0].__ERR_CODE");
			ElemUtil.delete("__PLAT_FLOW[0].__ERR_MSG");
			throw new BaseException("20000009","compNo["+GpmUtil.getModlNo()+"]busiNo["+busiNo+"]未配置参数");
		}
		TrcLog.info(logFile, "paraMap："+paraMap.toString());
		
		ParaBusiBaseDO paraBusiBaseDO = new ParaBusiBaseDO(); // 业务基本信息配置
		ParaBusiEntrDO paraBusiEntrDO = new ParaBusiEntrDO(); // 代理单位配置
		ParaBusiPayDO paraBusiPayDO = new ParaBusiPayDO(); // 缴费配置
		ParaBusiTechDO paraBusiTechDO = new ParaBusiTechDO(); // 技术参数配置

		// 将上述参数对象放入线程共享MAP，供后续程序使用。
		Map<String, Object> localMap = PubUtil.getLocalMap();
		localMap.put("ParaBusiBase", paraBusiBaseDO);
		localMap.put("ParaBusiEntr", paraBusiEntrDO);
		localMap.put("ParaBusiPay",paraBusiPayDO);
		localMap.put("ParaBusiTech", paraBusiTechDO);
	}
	
	/**
	 * 自动任务加载业务参数
	 */
	public void loadParaForAtoTask(String busiNo) {
		//清空
		// 将上述参数对象放入线程共享MAP，供后续程序使用。
		Map<String, Object> localMap = PubUtil.getLocalMap();
		localMap.clear();
		
		//加载业务参数
		CompSDO gpmPub = ElemUtil.getRootSDO("GPM_PUB");
		
		gpmPub.setValue("COMP_NO", CommUtil.trim(GpmUtil.getModlNo()), 0);// 组件模型号
		gpmPub.setValue("TNT_NO", CommUtil.trim(PubUtil.getRentNo()), 0);// 取租户号
		gpmPub.setValue("NODE_NO", CommUtil.trim(PubUtil.getNodeNo()), 0);// 取节点号
		gpmPub.setValue("PLAT_DATE", CommUtil.trim(PubUtil.getPlatDate()), 0);// 取平台日期
		gpmPub.setValue("PLAT_SEQ", CommUtil.trim(PubUtil.getLocalSeq()), 0);// 取平台流水
		gpmPub.setValue("BUSI_NO", busiNo, 0);//业务编号
		
		
		gpmPub.setValue("SYS_DT", DateTool.getCurDateTime().replaceAll("-", ""),0);//日期时间
		gpmPub.setValue("LEGA_NO","", 0);//法人		
		
		//加载参数
		this.loadPara();
		localMap = PubUtil.getLocalMap();
		//gpmPub.setValue("CHNL_NO", ParaBusiTechDO_1_00_001.getThirdChnl());//渠道号
		
		CompSDO req = ElemUtil.getRootSDO("STARRING_REQ");
		CompSDO localHead = (CompSDO)req.getValue("LOCAL_HEAD");
		localHead.setValue("BUSI_NO", gpmPub.getValue("BUSI_NO"));
		localHead.setValue("CHNL_NO", gpmPub.getValue("CHNL_NO"));
		localHead.setValue("LEGA_NO", gpmPub.getValue("LEGA_NO"));
	}
	
	/**
	 * 检查平台日期当天的签到状态
	 * 
	 * @return 无
	 */
	public void checkLoginStat() {

		String busiNo = LocalHeadUtil.getBusiNo();

		String logFile = PubUtil.getLogFile();

		String relatSys = "";
		// 获取业务签到信息
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMapBusi=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMapBusi == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			Map<String,Object> mapBusi = (Map<String, Object>)listMapBusi.get(0);
			relatSys= (String)mapBusi.get("RELAT_SYS");
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo,mapBusi);
		} else {
			@SuppressWarnings("unchecked")
			Map<String,Object> mapBusi = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) ;
			relatSys= (String)mapBusi.get("RELAT_SYS");
		}
		
		Map<String,Object> map = PubUtil.getSysInfo(relatSys);
		String dimFlg= (String)map.get("DIM_FLG");
		boolean signStat=false;
		if("YY".equals(dimFlg.substring(1, 3))){
			signStat=true;
		}
		String loginStat= (String)map.get("LOGIN_STAT");
		
		// 校验签到状态 02-已签到
		if (signStat&&!"02".equals(loginStat)){
			TrcLog.error(logFile, "业务[" + busiNo + "]未开工。");
			throw PubUtil.getBaseException("80001004", "业务[" + busiNo + "]未开工。"); // 80001004检查项错误
		}
	}

	/**
	 * 检查机构是否开通
	 * 
	 * @return
	 */
	public void chkOpenBrch() {
		String logFile = PubUtil.getLogFile();
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		if(ParaBusiBaseDO.getOpenBrch().size() == 0){
			return;
		}
		if (!ParaBusiBaseDO.getOpenBrch().contains((String) gpmPub.getValue("BRCH"))) {
			TrcLog.error(logFile,
					"开通机构号[" + ParaBusiBaseDO.getOpenBrch() + "]不包含[" + (String) gpmPub.getValue("BRCH") + "]机构号。");
			throw PubUtil.getBaseException("80001004",
					"开通机构号[" + ParaBusiBaseDO.getOpenBrch() + "]不包含[" + (String) gpmPub.getValue("BRCH") + "]机构号。");
		}
	}
	/**
	 * 检查该渠道是否允许发生交易
	 * 
	 * @return
	 */
	public void chkOpenChnl() {
		String logFile = PubUtil.getLogFile();
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		String openChnl=ParaBusiBaseDO.getOpenChnl();
		if(StringUtil.isNullOrEmpty(openChnl)){
			return;
		}
		if (!openChnl.contains((String) gpmPub.getValue("CHNL_NO"))) {
			TrcLog.error(logFile,
					"开通渠道[" + openChnl + "]不包含[" + (String) gpmPub.getValue("CHNL_NO") + "]渠道号。");
			throw PubUtil.getBaseException("80001004",
					"开通渠道[" + openChnl + "]不包含[" + (String) gpmPub.getValue("CHNL_NO") + "]渠道号。");
		}
	}
}
