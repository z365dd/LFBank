package com.adtec.starring_abf.busi.gpm.frame;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : SvcSucc_1_00_001<br>
 * 功能说明: 通用缴费模型服务成功后处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: huying@adtec.com.cn <br>
 * 开发时间: 2017年7月4日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2017-07-04     胡映                   创建<br>
 */

import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.head.util.InAppHeadResUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.MonUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.datapool.CompSDO;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.DateTool;
import com.adtec.starring_abf.busi.gpm.pub.book.entity.JrnlDO;
import com.adtec.starring_abf.busi.gpm.pub.book.service.JrnlService;

public class SvcSucc extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		// 1. 返回响应流水号赋值
		retResSeq();
		// 2. 通用缴费模型监控数据域统一赋值
		putMon();
		
		// 3. 更新 操作流水表
		//updateJrnl();
	}

	// 返回响应流水号
	private boolean retResSeq() {
		
		if ( ElemUtil.isSvcLogicAutoTask() ) {
			return true;//自动任务直接返回
		}

		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		//产生响应响应日期、响应流水等响应信息	
		gpmPub.setValue("RESP_DATE", gpmPub.getValue("PLAT_DATE"), 0);
		gpmPub.setValue("RESP_TIME", DateTool.getCurTime(), 0);
//		OutSysSeqService_1_00_001 outSysSeqService = OutSysSeqService_1_00_001.getInstance();
//		String respSeq = outSysSeqService.getOutSysRespSeq((String)gpmPub.getValue("CHNL_NO"));
//		gpmPub.setValue("RESP_SEQ", respSeq, 0);		
				
		// 取输出数据对象
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();
		CompSDO bodySdo = (CompSDO) ElemUtil.getRootSDO(outElemName);
		// 如果返回交易报文中有响应日期和响应流水号，就赋值
		if (bodySdo.getDataElement().getItemList().containsKey("RESP_DATE")) {
			bodySdo.setValue("RESP_DATE", CommUtil.trim((String) gpmPub.getValue("RESP_DATE")), 0);
		}
		if (bodySdo.getDataElement().getItemList().containsKey("RESP_SEQ")) {
			bodySdo.setValue("RESP_SEQ", CommUtil.trim((String) gpmPub.getValue("RESP_SEQ")), 0);
		}
		
		//报文头赋值
		InAppHeadResUtil.setRespSeq((String) gpmPub.getValue("RESP_SEQ"));
		InAppHeadResUtil.setRespDate((String) gpmPub.getValue("RESP_DATE"));

		return true;
	}

	// 日志对象赋值
	private void putMon() {
		CompSDO gpmPub = (CompSDO) ElemUtil.getRootSDO("GPM_PUB");
		MonUtil.put("__TRAN_DATE", CommUtil.trim((String) gpmPub.getValue("RESP_DATE"))); // 响应日期.
		MonUtil.put("__ESWT_SEQ", CommUtil.trim((String) gpmPub.getValue("RESP_SEQ"))); // 响应流水
//		MonUtil.put("__FILE_NAME", CommUtil.trim((String) gpmPub.getValue("FILE_NAME"))); // 文件名
		MonUtil.put("__ORDER_NO", CommUtil.trim((String) gpmPub.getValue("PAY_NO"))); // 缴费号
		MonUtil.put("__USER_ACCT1", CommUtil.trim((String) gpmPub.getValue("TF_OUT_ACCT"))); // 用户账号1
		MonUtil.put("__USER_ACCT2", CommUtil.trim((String) gpmPub.getValue("TF_IN_ACCT"))); // 用户账号2
		MonUtil.put("__USER_NAME", CommUtil.trim((String) gpmPub.getValue("TF_IN_ACCT_NAME"))); // 用户名称
		MonUtil.put("__AMT", gpmPub.getValue("AMT")); // 金额		
	}
	
	private void updateJrnl(){
		
		String logFile = PubUtil.getLogFile();
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic) PoolOperate.getResData(dtaInfo.getDtaName(), PoolOperate.LOGIC,
				dtaInfo.getSvcName());
		if ( svcLogic.getLogicType() != 0 ) {//任务逻辑不用往下执行
			TrcLog.log(logFile, "任务逻辑不用执行getPubValue");
			return;
		}
		
		//更新操作流水表
		JrnlService jrnlService = JrnlService.getInstance();
		jrnlService.updateJrnl(JrnlDO.TRAN_STAT_SUCC);
	}
}
