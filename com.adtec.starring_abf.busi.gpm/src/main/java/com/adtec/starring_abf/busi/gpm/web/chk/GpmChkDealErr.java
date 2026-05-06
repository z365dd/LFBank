package com.adtec.starring_abf.busi.gpm.web.chk;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.adtec.starring.exception.BaseException;
import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.gpm.pub.chk.service.ChkErrBookService;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkDealErrReqDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkDealErrReqLISTDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkDealErrResDTO;
import com.adtec.starring_abf.busi.gpm.pub.svc.dto.GpmChkDealErrResLISTDTO;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;
import com.adtec.starring_pubfunc.util.RedisUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称    : GpmChkDealErr<br>
 * 功能说明: 差错处理<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: linyx@adtec.com.cn <br>
 * 开发时间: 2019年2月12日上午10:58:02<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                             修改人员          修改说明 <br>
 * ==========                    =======    ===========================================<br>
 * 2019年2月12日                 林耀希                         创建<br>
 */
public class GpmChkDealErr extends PubFuncDefault{
	
	@SuppressWarnings("unchecked")
	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		//从数据对象构建实体类DTO		
		ChkErrBookService chkErrBookService = ChkErrBookService.getInstance();
		GpmChkDealErrReqDTO chkDealErrReqDTO = new GpmChkDealErrReqDTO();
		GpmChkDealErrResDTO chkDealErrResDTO = new GpmChkDealErrResDTO();

		//获取对账规则
		String busiNo = chkDealErrReqDTO.getBusiNo();
		Map<String,Object> busiMap = null;
		if ( PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo) == null ) {
			HashMap<String,Object> param = new HashMap<>();
			param.put("BUSI_NO",busiNo);
			List<Map<String,Object>> listMap=RedisUtil.getParamFromRedis(param, RedisUtil.REDIS_PARAMTYPE_BUSI);
			if(listMap == null){
				TrcLog.error(logFile, "获取业务["+busiNo+"]对应的业务表缓存数据失败");
				throw new BaseException("20000014");
			}
			busiMap = (Map<String, Object>)listMap.get(0);
			PubUtil.getLocalMap().put("BUSI_MAP_"+busiNo, busiMap);
		} else {
			busiMap = (Map<String, Object>) PubUtil.getLocalMap().get("BUSI_MAP_"+busiNo);
		}
		
		String chkParticipator = (String) busiMap.get("CHK_PAT");//00-不对账  01-两方对账   02-三方对账
		TrcLog.log(logFile,"chkParticipator[%s]",chkParticipator); 
		if("02".equals(chkParticipator)){
			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK,"暂不支持三方对账的调账机制");
		}

		//调用service，执行差错处理流程
		List<GpmChkDealErrReqLISTDTO> gpmChkDealErrReqLISTDTOList = chkDealErrReqDTO.getListReq();
		List<GpmChkDealErrResLISTDTO> gpmChkDealErrResLISTDTOList = chkDealErrResDTO.getListRes();
		for(GpmChkDealErrReqLISTDTO gpmChkDealErrReqLISTDTO:gpmChkDealErrReqLISTDTOList){
			GpmChkDealErrResLISTDTO gpmChkDealErrResLISTDTO = new GpmChkDealErrResLISTDTO();
			gpmChkDealErrResLISTDTOList.add(gpmChkDealErrResLISTDTO);
			
			try {
				chkErrBookService.dealErrFlow(gpmChkDealErrReqLISTDTO, chkParticipator);
				
				gpmChkDealErrResLISTDTO.setReqDate(gpmChkDealErrReqLISTDTO.getReqDate());
				gpmChkDealErrResLISTDTO.setReqSeq(gpmChkDealErrReqLISTDTO.getReqSeq());
				gpmChkDealErrResLISTDTO.setProcStat(GpmChkDealErrResLISTDTO.PROC_STAT_SUCC);
				gpmChkDealErrResLISTDTO.setRetCode(CommUtil.SUCCESS_CODE);
				gpmChkDealErrResLISTDTO.setRetMsg("处理成功");
				gpmChkDealErrResLISTDTO.setPlatDate(gpmChkDealErrReqLISTDTO.getPlatDate());
				gpmChkDealErrResLISTDTO.setPlatSeq(gpmChkDealErrReqLISTDTO.getPlatSeq());
				gpmChkDealErrResLISTDTO.setSer(gpmChkDealErrReqLISTDTO.getSer());
			} catch (BaseException e) {
				TrcLog.log(logFile, CommUtil.getEstack(e));
				gpmChkDealErrResLISTDTO.setReqDate(gpmChkDealErrReqLISTDTO.getReqDate());
				gpmChkDealErrResLISTDTO.setReqSeq(gpmChkDealErrReqLISTDTO.getReqSeq());
				gpmChkDealErrResLISTDTO.setProcStat(GpmChkDealErrResLISTDTO.PROC_STAT_UNDO);
				gpmChkDealErrResLISTDTO.setRetCode(e.getErrorCode());
				gpmChkDealErrResLISTDTO.setRetMsg(e.getErrorDesc());
				gpmChkDealErrResLISTDTO.setPlatDate(gpmChkDealErrReqLISTDTO.getPlatDate());
				gpmChkDealErrResLISTDTO.setPlatSeq(gpmChkDealErrReqLISTDTO.getPlatSeq());
				gpmChkDealErrResLISTDTO.setSer(gpmChkDealErrReqLISTDTO.getSer());
			}
		}
		
		//从实体DTO赋值到返回的数据对象
		chkDealErrResDTO.toDataPool();
		
		boolean isAllDtlFail = true;
		for(GpmChkDealErrResLISTDTO gpmChkDealErrResLISTDTO:gpmChkDealErrResLISTDTOList){
			if(GpmChkDealErrResLISTDTO.PROC_STAT_SUCC.equals(gpmChkDealErrResLISTDTO.getProcStat())){
				isAllDtlFail = false;
				break;
			}
		}
		if(isAllDtlFail){
			if(gpmChkDealErrResLISTDTOList.size() == 1) {
				throw new BaseException(gpmChkDealErrResLISTDTOList.get(0).getRetCode(),gpmChkDealErrResLISTDTOList.get(0).getRetMsg());
			}else {
				throw new BaseException(CommUtil.ERROR_NORMAL,"差错明细处理失败");
			}
		}
		
	}
}