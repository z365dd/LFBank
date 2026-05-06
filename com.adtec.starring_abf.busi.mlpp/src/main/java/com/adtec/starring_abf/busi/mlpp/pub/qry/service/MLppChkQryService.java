package com.adtec.starring_abf.busi.mlpp.pub.qry.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppChkQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ChkTaskDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChkTaskDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppChkQryService.java<br>
 * 功能说明: 查询对账信息服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： wangycha<br>
 * 开发时间: 2023年9月9日 18:03:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年9月9日 王云成 创建<br>
 */
public class MLppChkQryService {
	// 单例模式
	private static MLppChkQryService inst = null;

	private MLppChkQryService() {
	}

	public static synchronized MLppChkQryService getInstance() {
		if (inst == null) {
			inst = new MLppChkQryService();
		}
		return inst;
	}

	/**
	 * 查询对账信息
	 * 
	 * @param reqDTO
	 * @return resDTO
	 */
	public MLppChkQryResDTO qryChkInfo(MLppChkQryReqDTO reqDTO){
		String logFile = PubUtil.getLogFile();

		
		if (StringTool.isNullOrEmpty(reqDTO.getStrDate())){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "开始时间不能为空");
		}

		if (StringTool.isNullOrEmpty(reqDTO.getEndDate())){	
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "结束时间不能为空");
		}
		
		if (StringTool.isNullOrEmpty(reqDTO.getBusiNo())){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
		}
		
		if (StringTool.isNullOrEmpty(reqDTO.getChkStat())){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "对账状态不能为空");
		}
		
		ChkTaskDO whereChkTaskDO = new ChkTaskDO();
		TrcLog.info(logFile, "业务编号：[" + reqDTO.getBusiNo() + "]");
		whereChkTaskDO.setBusiNo(reqDTO.getBusiNo());
		//如果是AA 查询全部
		if (!"AA".equals(reqDTO.getChkStat())){
			whereChkTaskDO.setChkStat(reqDTO.getChkStat());	
		}
		String startDate = reqDTO.getStrDate();
		String endDate = reqDTO.getEndDate();
		// 每页条数
		int endIndex = (int) AppHeadUtil.getReqRecNum();
		if (0 == endIndex) {
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "每页返回记录条数需要大于0");
		}
		// 开始记录序号数
		int strIndex = (int) AppHeadUtil.getStrRecSer();
		strIndex = strIndex == 0 ? 0 : (strIndex - 1) * endIndex;

		TrcLog.info(logFile, "开始序号和每页条数为：[" + strIndex + "," + endIndex + "]");
		Map<String, Object> tmpMap = ChkTaskDao.getInstance().getTotNum(whereChkTaskDO, startDate, endDate);
		TrcLog.info(logFile, "总记录条数：" + tmpMap.get("TOT_NUM").toString());
		long recNum = tmpMap.get("TOT_NUM") == null ? 0 : Long.parseLong(tmpMap.get("TOT_NUM") + "");
		MLppChkQryResDTO resDTO = new MLppChkQryResDTO();
		resDTO.setRecNum(recNum);
		List<ChkTaskDO> lists = ChkTaskDao.getInstance().qryChkTaskInfoList(whereChkTaskDO, startDate, endDate, strIndex, endIndex);
		List<MLppChkQryResListDTO> resList = new ArrayList<MLppChkQryResListDTO>();
		if (lists != null && lists.size() > 0) {
			for (int i = 0; i < lists.size(); i++) {
				MLppChkQryResListDTO resListDto = new MLppChkQryResListDTO();
				ChkTaskDO resListDO = lists.get(i);
				resListDto.setBusiNo(resListDO.getBusiNo());
				resListDto.setBusiName(resListDO.getBusiName());
				resListDto.setChkDate(resListDO.getChkDate());
				resListDto.setTaskNo(resListDO.getTaskNo());
				TrcLog.info(logFile,"任务编号" + resListDO.getTaskNo());
				resListDto.setTotNum(resListDO.getTotNum());
				resListDto.setTotAmt(resListDO.getTotAmt());
				resListDto.setChkStat(resListDO.getChkStat());
				resListDto.setErrNum(resListDO.getErrNum());
				resList.add(resListDto);
			}
		}

		resDTO.setMLppChkQryResListDTOList(resList);
		return resDTO;
	}
}
