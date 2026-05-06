package com.adtec.starring_abf.busi.mlpp.pub.qry.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecDtlReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecDtlResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecDtlResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ChnlCountDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ChnlCountDO;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppMerRecDtlService.java<br>
 * 功能说明: 商户入账查询汇总服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： wangycha<br>
 * 开发时间: 2023年9月10日 15:33:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年9月10日 王云成 创建<br>
 */
public class MLppMerRecDtlService {
    // 单例模式
    private static MLppMerRecDtlService inst = null;

    private MLppMerRecDtlService() {
    }

    public static synchronized MLppMerRecDtlService getInstance() {
        if (inst == null) {
            inst = new MLppMerRecDtlService();
        }
        return inst;
    }

    /**
     * 商户入账查询汇总
     *
     * @param reqDTO
     * @return resDTO
     */
    public MLppMerRecDtlResDTO merRecDtlResDTO(MLppMerRecDtlReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        MLppMerRecDtlResDTO resDTO = new MLppMerRecDtlResDTO();
//		if (StringTool.isNullOrEmpty(reqDTO.getChnlNo())){
//			throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "渠道号不能为空");
//		}
        if (StringTool.isNullOrEmpty(reqDTO.getClrDate())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "清算时间不能为空");
        }
        if (StringTool.isNullOrEmpty(reqDTO.getBusiNo())) {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "业务编号不能为空");
        }
        TrcLog.info(logFile, "当前序号为:[" + reqDTO.getSer() + "]");


        ChnlCountDO whereChnlCountDO = new ChnlCountDO();

        whereChnlCountDO.setChnlNo(reqDTO.getChnlNo());
        whereChnlCountDO.setClrDate(reqDTO.getClrDate());
        TrcLog.info(logFile, "当前渠道为:[" + reqDTO.getChnlNo() + "]");
        whereChnlCountDO.setBusiNo(reqDTO.getBusiNo());
        whereChnlCountDO.setSer(reqDTO.getSer());

        List<ChnlCountDO> chnlCountDOList = ChnlCountDao.getInstance().qryChnlCountInfoList(whereChnlCountDO);
        List<MLppMerRecDtlResListDTO> resList = new ArrayList<MLppMerRecDtlResListDTO>();
        if (chnlCountDOList != null && chnlCountDOList.size() > 0) {
            resDTO.setRecNum(chnlCountDOList.size());
            for (int i = 0; i < chnlCountDOList.size(); i++) {
                MLppMerRecDtlResListDTO resListDto = new MLppMerRecDtlResListDTO();
                ChnlCountDO ChnlCountDO = chnlCountDOList.get(i);
                resListDto.setBusiNo(ChnlCountDO.getBusiNo());
                resListDto.setBusiName(ChnlCountDO.getBusiName());
                resListDto.setClrDate(ChnlCountDO.getClrDate());
                resListDto.setChnlNo(ChnlCountDO.getChnlNo());
                resListDto.setPayTp(ChnlCountDO.getPayTp());
                resListDto.setTotNum(ChnlCountDO.getTotNum());
                resListDto.setTotAmt(ChnlCountDO.getTotAmt());
                resListDto.setClrAmt(ChnlCountDO.getClrAmt());
                resListDto.setDctMertAmt(ChnlCountDO.getDctMertAmt());
                resListDto.setDctBankAmt(ChnlCountDO.getDctBankAmt());
                resListDto.setFeeAmt(ChnlCountDO.getFeeAmt());
                resListDto.setBatAmt(ChnlCountDO.getBatAmt());
                resListDto.setDctAmt(ChnlCountDO.getDctAmt());

                resList.add(resListDto);
            }
        }

        resDTO.setMLppMerRecDtlResListDTOList(resList);
        return resDTO;
    }
}
