package com.adtec.starring_abf.busi.mlpp.pub.qry.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppErrListQryReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppErrListQryResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppErrListQryResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.qry.dao.ErrDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.qry.entity.ErrDtlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MlppErrListQryService.java<br>
 * 功能说明: 差错列表查询服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： zhudi<br>
 * 开发时间: 2023年9月9日 18:03:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年9月9日 朱迪 创建<br>
 */
public class MlppErrListQryService {
    // 单例模式
    private static MlppErrListQryService inst = null;

    private MlppErrListQryService() {
    }

    public static synchronized MlppErrListQryService getInstance() {
        if (inst == null) {
            inst = new MlppErrListQryService();
        }
        return inst;
    }

    /**
     * 商户入账查询汇总
     *
     * @param reqDTO
     * @return resDTO
     */
    public MLppErrListQryResDTO getMLppErrList(MLppErrListQryReqDTO reqDTO) {
        String logFile = PubUtil.getLogFile();
        MLppErrListQryResDTO resDTO = new MLppErrListQryResDTO();

        String busiNoList = reqDTO.getBusiNoList();
        ErrDtlDO whereErrDtlDO = new ErrDtlDO();
        whereErrDtlDO.setBusiNo(reqDTO.getBusiNo());
        //可能传递的值有  00   01   02,03 三种 如果是 02,03需要进一步进行处理
        String stat = reqDTO.getStat();
        whereErrDtlDO.setStat(stat);
        //获取开始结束时间
        String startDate = reqDTO.getStrDate();
        String endDate = reqDTO.getEndDate();

        // 每页条数
        int pageSize = (int) AppHeadUtil.getReqRecNum();
        // 开始记录序号数
        int strIndex = (int) AppHeadUtil.getStrRecSer();
        strIndex = strIndex == 0 ? 0 : (strIndex - 1) * pageSize;

        Map<String, Object> countErrDtlList = ErrDtlDao.getInstance().countErrDtlList(whereErrDtlDO, startDate, endDate,busiNoList);
        Object object = countErrDtlList.get("TOT_NUM");
        long totNum = 0;
        if (object != null) {
            totNum = Long.parseLong("" + object);
        }
        resDTO.setTotNum(totNum);
        resDTO.setRecNum(countErrDtlList.size());
        List<ErrDtlDO> lists = ErrDtlDao.getInstance().getErrDtlList(whereErrDtlDO, startDate, endDate, strIndex, pageSize,busiNoList);
        List<MLppErrListQryResListDTO> resList = new ArrayList<>();
        if (lists != null && lists.size() > 0) {
            resDTO.setRecNum(lists.size());
            for (int i = 0; i < lists.size(); i++) {
                MLppErrListQryResListDTO resListDTO = new MLppErrListQryResListDTO();
                ErrDtlDO errDtlDO = lists.get(i);
                resListDTO.setBusiNo(errDtlDO.getBusiNo());
                resListDTO.setBusiName(errDtlDO.getBusiName());
                resListDTO.setClrDate(errDtlDO.getClrDate());
                resListDTO.setPayNo(errDtlDO.getPayNo());
                resListDTO.setAcct(errDtlDO.getAcct());
                resListDTO.setName(errDtlDO.getName());
                resListDTO.setAmt(errDtlDO.getAmt());
                resListDTO.setPayTp(errDtlDO.getPayTp());
                resListDTO.setErrDesc(errDtlDO.getErrDesc());
                resListDTO.setStat(errDtlDO.getStat());
                resListDTO.setTranTp(errDtlDO.getShortRmrk());
                TrcLog.info(logFile, "流水日期[" + errDtlDO.getOrigPlatDate() + "],[" + errDtlDO.getOrigPlatSeq() + "]");
                resListDTO.setOrigPlatDate(errDtlDO.getOrigPlatDate());
                resListDTO.setOrigPlatSeq(errDtlDO.getOrigPlatSeq());
                TrcLog.info(logFile, "流水日期[" + resListDTO.getOrigPlatDate() + "],[" + resListDTO.getOrigPlatSeq() + "]");
                resList.add(resListDTO);
            }
        }
        resDTO.setMLppErrListQryResListDTOList(resList);
        return resDTO;
    }

}
