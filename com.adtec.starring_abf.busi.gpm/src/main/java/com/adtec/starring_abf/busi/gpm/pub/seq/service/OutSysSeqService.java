package com.adtec.starring_abf.busi.gpm.pub.seq.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.gpm.pub.para.entity.ParaBusiTechDO;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;
import com.adtec.starring_pubfunc.util.SeqUtil;

public class OutSysSeqService {

	// 单例模式
	private static OutSysSeqService inst = null;

	public static synchronized OutSysSeqService getInstance() {
		if (inst == null) {
			inst = new OutSysSeqService();
		}
		return inst;
	}

	/**
	 * 通过请求渠道，获取外部系统响应流水号
	 * 
	 * @param chnlNo
	 *            请求方渠道
	 * @return
	 * @throws Exception 
	 */
	public String getOutSysRespSeq(String chnlNo) throws Exception {
		String logFile = PubUtil.getLogFile();
		//根据渠道号取渠道信息
		HashMap<String,Object> param = new HashMap<>();
		param.put("CHNL_NO",chnlNo);
		List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, "ParaChnl");
		if(listMap == null){
			TrcLog.error(logFile, "获取渠道["+chnlNo+"]对应的渠道表缓存数据失败");
			throw new BaseException("20000014");
		}
		
		Map<String,Object> map = (Map<String, Object>)listMap.get(0);
		String relatSys = (String)map.get("RELAT_SYS");
		
		param.clear();
		param.put("RELAT_SYS",relatSys);
		param.put("SYS_TP","01");
		List<Map<String,Object>> listMapSys=RedisUtil.getParamFromRedis(param, "ParaRelatSys");
		if(listMapSys == null){
			TrcLog.error(logFile, "获取关联系统["+relatSys+"]对应的关联系统表缓存数据失败");
			throw new BaseException("20000014");
		}
		
		Map<String,Object> mapSys = (Map<String, Object>)listMapSys.get(0);
		//取流水号生成器ID
		String seqCrtId = (String) mapSys.get("SEQ_CRT_ID");
		//根据流水号生成器ID获取流水号
		String respSeq = SeqUtil.getOutSysSeq(seqCrtId);

		return respSeq;
	}

}
