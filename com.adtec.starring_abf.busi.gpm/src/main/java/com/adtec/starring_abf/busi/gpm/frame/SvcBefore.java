package com.adtec.starring_abf.busi.gpm.frame;

import java.util.List;
import java.util.Map;
import com.adtec.starring.data.ibatis.IBaseDos;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.seq.service.OutSysSeqService;
import com.adtec.starring_abf.busi.gpm.util.GpmUtil;
import com.adtec.starring_pubfunc.head.entity.AuthDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.head.util.LocalHeadUtil;
import com.adtec.starring_pubfunc.head.util.SysHeadUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;


/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : SvcBefore_1_00_001<br>
 * 功能说明: 通用缴费模型服务前处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: huying@adtec.com.cn <br>
 * 开发时间: 2017年6月30日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2017-06-30     胡映                   创建<br>
 */
public class SvcBefore extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 1. 检查模型参数及日终控制表T_GPM_DAY_CTR状态
		dayCtr();
		// 2. 通用缴费模型公共域赋值
		getPubValue();
	}

	// 检查模型参数及日终控制表T_GPM_DAY_CTR状态是否正常
	private void dayCtr() throws Exception {

		String logFile = PubUtil.getLogFile();

		CLog.debug(logFile, "%s", ()->"检查模型参数及日终控制表T_GPM_DAY_CTR状态，开始...");

		CompSDO dayCtr = (CompSDO) ElemUtil.getRootSDO("T_GPM_DAY_CTR");
		dayCtr.setValue("STEP_NO", "00000", 0);
		IBaseDos dos = GpmUtil.getIBaseDos();
		int ret = dos.selectOne("T_GPM_DAY_CTR", // 表名
				"T_GPM_DAY_CTR", // 查询结果存放的数据对象
				"T_GPM_DAY_CTR"); // 条件的数据对象，指值按"="拼接
		if (ret <= 0) {
			BaseException.clearErrRegInfo();
			ElemUtil.delete("__PLAT_FLOW[0].__ERR_CODE");
			ElemUtil.delete("__PLAT_FLOW[0].__ERR_MSG");
			throw PubUtil.getBaseException("20000000", "模型参数不存在"); // 20000000 通用系统错误
		}

		// 判断模型状态是否正常
		dayCtr = (CompSDO) ElemUtil.getRootSDO("T_GPM_DAY_CTR");
		String txStat = CommUtil.trim((String) dayCtr.getValue("PROC_STAT"));
		if (!txStat.equals("Y")) { // 状态：Y-正常，P-维护
			BaseException.clearErrRegInfo();
			ElemUtil.delete("__PLAT_FLOW[0].__ERR_CODE");
			ElemUtil.delete("__PLAT_FLOW[0].__ERR_MSG");
			throw PubUtil.getBaseException("80001013"); // 80001013 系统正在维护
		}

		CLog.debug(logFile, "%s", ()->"检查模型参数及日终控制表T_GPM_DAY_CTR状态，成功结束");
	}

	//通用缴费模型公共域赋值
	private void getPubValue() throws Exception {
		String logFile = PubUtil.getLogFile();
		
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,dtaInfo.getSvcName());
		CLog.debug(logFile, "%s", ()->"通用缴费模型公共域赋值，开始...");

		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");

		gpmPub.setValue("TRAN_CODE", CommUtil.trim(DtaInfo.getInstance().getSvcName()), 0);// 取服务码
		gpmPub.setValue("COMP_NO", CommUtil.trim(GpmUtil.getModlNo()), 0);// 组件模型号
		gpmPub.setValue("TNT_NO", CommUtil.trim(PubUtil.getRentNo()), 0);// 取租户号
		gpmPub.setValue("NODE_NO", CommUtil.trim(PubUtil.getNodeNo()), 0);// 取节点号
		gpmPub.setValue("PLAT_DATE", CommUtil.trim(PubUtil.getPlatDate()), 0);// 取平台日期
		String platSeq = SeqUtil.getPlatSeq();
		if ( StringTool.isNullOrEmpty(platSeq) ) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "获取平台流水号失败");
		}
		PubUtil.getLocalMap().put("PLAT_SEQ", platSeq);
		gpmPub.setValue("PLAT_SEQ", platSeq, 0);// 取平台流水
	
		CLog.info(logFile, "平台流水[%s]平台日期[%s]", ()->platSeq, ()->PubUtil.getPlatDate());
		if ( svcLogic.getLogicType() != 0 ) {//任务逻辑不用往下执行
			TrcLog.log(logFile, "任务逻辑不用执行getPubValue");
			return;
		}
		
		String busiNo = PubUtil.getPubHead().getLocalHeadDo().getBusiNo();
		// 容错设计：如果报文头里面没有赋业务编号，报文体里面正好有业务编号，就取这个业务编号
		if (busiNo.isEmpty()) {
			// 取输入数据对象
			String inElemName = svcLogic.getInElemName();
			CompSDO req = ElemUtil.getRootSDO(inElemName);
			CLog.debug(logFile, "交易名称[%s]，输入数据对象[%s]", ()->svcLogic.getName(), ()->inElemName);
			if (GpmUtil.isKeyExist(req, "BUSI_NO")) {
				busiNo = CommUtil.trim((String) req.getValue("BUSI_NO"));
			}
		}
		gpmPub.setValue("FUNC_NO", PubUtil.getPubHead().getAppHeadDo().getSceneNo(), 0);// 场景编号
		gpmPub.setValue("BUSI_NO", busiNo, 0);// 业务编号
		gpmPub.setValue("CHNL_NO", PubUtil.getPubHead().getSysHeadDo().getChnlNo(), 0);// 渠道
		gpmPub.setValue("SUB_ENTR_NO", PubUtil.getPubHead().getLocalHeadDo().getClrBrch(), 0);// 子单位
		gpmPub.setValue("BRCH", PubUtil.getPubHead().getAppHeadDo().getBrch(), 0);// 机构
		gpmPub.setValue("TLR_NO", PubUtil.getPubHead().getAppHeadDo().getTlrNo(), 0);// 柜员
		gpmPub.setValue("REQ_COMP_NO", PubUtil.getPubHead().getSysHeadDo().getReqCompNo(), 0);// 请求方组件/模型编号
		gpmPub.setValue("REQ_NODE_NO", PubUtil.getPubHead().getSysHeadDo().getReqNodeNo(), 0);// 请求方节点号
		gpmPub.setValue("REQ_SEQ", PubUtil.getPubHead().getSysHeadDo().getChnlSeq(), 0);// 请求方流水号
		gpmPub.setValue("REQ_DATE", PubUtil.getPubHead().getSysHeadDo().getChnlDate(), 0);// 请求方日期
		List<AuthDO> authDOList= PubUtil.getPubHead().getAppHeadDo().getAuthList();
		if(authDOList != null)
		{
			if(authDOList.size()>0){
				AuthDO authTlrCompSDO = authDOList.get(0);    //默认取一个授权柜员
				gpmPub.setValue("AUTH_TLR_NO", CommUtil.trim((String) authTlrCompSDO.getAuthTlrNo()), 0);// 授权柜员
			}
		}
		String seqNo = PubUtil.getPubHead().getSysHeadDo().getGlobalSeq();
		gpmPub.setValue("WHOLE_SEQ", seqNo, 0);// 全局流水号
		gpmPub.setValue("SYS_DT", DateTool.getCurDateTime(), 0);// 日期时间
		
		String chnlNo = (String) gpmPub.getValue("CHNL_NO");
		if ( !StringTool.isNullOrEmpty(chnlNo)) {
			// 获取响应流水
			//行内渠道
			if(GpmUtil.isBankChnl(chnlNo)){
				PubUtil.getLocalMap().put("RESP_SEQ", platSeq);
				gpmPub.setValue("RESP_SEQ", platSeq, 0);
			}else{
				OutSysSeqService outSysSeqService = OutSysSeqService.getInstance();
				String respSeq = outSysSeqService.getOutSysRespSeq(chnlNo);
				PubUtil.getLocalMap().put("RESP_SEQ", respSeq);
				gpmPub.setValue("RESP_SEQ", respSeq, 0);
			}
			CLog.info(logFile, "RESP_SEQ[%s]", ()->PubUtil.getLocalMap().get("RESP_SEQ"));
			if (!GpmUtil.isBankChnl(chnlNo)) {//非柜面渠道从渠道表中取机构跟柜员
				List<Map<String,Object>> chnlParaMap = RedisUtil.getChnlParaMap(chnlNo);
				CLog.debug(logFile, "Redis参数为%s", ()->chnlParaMap.get(0).toString());
				String tlrNo = (String) chnlParaMap.get(0).get("TLR_NO");
				String brch = (String) chnlParaMap.get(0).get("BRCH");
				ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].TLR_NO[0]", tlrNo);
				ElemUtil.put("STARRING_REQ[0].APP_HEAD[0].BRCH[0]", brch);
				gpmPub.setValue("BRCH", brch, 0);// 机构
				gpmPub.setValue("TLR_NO", tlrNo, 0);// 柜员
			}
		}
		
		CLog.info(logFile, "业务[%s]柜员[%s]机构[%s]渠道[%s]渠道流水[%s],渠道日期[%s]", 
				()->LocalHeadUtil.getBusiNo(), ()->AppHeadUtil.getTlrNo(), 
				()->AppHeadUtil.getBrch(), ()->SysHeadUtil.getChnlNo(),
				()->SysHeadUtil.getChnlSeq(), ()->SysHeadUtil.getChnlDate());
		
		CLog.debug(logFile, "通用缴费模型公共域赋值，成功结束，赋值结果GPM_PUB[%s]", ()->gpmPub.toJSON());
	}
}
