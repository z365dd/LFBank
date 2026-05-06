package com.adtec.starring_abf.busi.gpm.web.qry;

import java.util.List;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.ElemUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring.respool.PoolOperate;
import com.adtec.starring.struct.dta.DtaInfo;
import com.adtec.starring.struct.svclogic.SvcLogic;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiBaseDO;

public class GpmQryPayTpList extends PubFuncDefault{
	
	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		List<String> payTypeList = (List<String>)ParaBusiBaseDO.getPayType();
		
		//返回报文赋值
		DtaInfo dtaInfo = DtaInfo.getInstance();
		SvcLogic svcLogic = (SvcLogic)PoolOperate.getResData(dtaInfo.getDtaName(),PoolOperate.LOGIC,dtaInfo.getSvcName());
		String outElemName = svcLogic.getOutElemName();

		TrcLog.log(logFile, "交易名称[" + svcLogic.getName() + "]，输出数据对象[" + outElemName + "]");
		int listSize = payTypeList.size();
		for(int i=0;i<listSize;i++){
			// 缴费类型
			if(!StringTool.isNullOrEmpty(payTypeList.get(i))){
				ElemUtil.put(outElemName+"[0].LIST["+i+"].PAY_TP", payTypeList.get(i));
			}
		}
	}
}