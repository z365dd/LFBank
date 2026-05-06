package com.adtec.starring_abf.busi.mlpp.pub.qry.service;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring.util.StringTool;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecListReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecListResDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppMerRecListResListDTO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ClrCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.dao.ClrDtlDao;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.chk.entity.ClrDtlDO;
import com.adtec.starring_pubfunc.head.util.AppHeadUtil;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

import java.util.ArrayList;
import java.util.List;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称: MLppMerRecListService.java<br>
 * 功能说明: 商户入账查询汇总服务类<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员： wangycha<br>
 * 开发时间: 2023年9月10日 12:13:42<br>
 * 修改记录: <br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年9月10日 王云成 创建<br>
 */
public class MLppMerRecListService {
    // 单例模式
    private static MLppMerRecListService inst = null;

    private MLppMerRecListService() {
    }

    public static synchronized MLppMerRecListService getInstance() {
        if (inst == null) {
            inst = new MLppMerRecListService();
        }
        return inst;
    }

    /**
     * 商户入账查询汇总
     *
     * @param reqDTO
     * @return resDTO
     */
    public MLppMerRecListResDTO merRecListResDTO(MLppMerRecListReqDTO reqDTO) {
        MLppMerRecListResDTO resDTO = new MLppMerRecListResDTO();
        //清算标志  Y-已完成  N-未完成
        resDTO.setClrFlg("N");
        TrcLog.info(PubUtil.getLogFile(), "开始判断");


        ClrCtrlDO whereClrCtrlDO = new ClrCtrlDO();
        whereClrCtrlDO.setBusiNo(reqDTO.getBusiNo());

        String startDate = reqDTO.getStrDate();
        String endDate = reqDTO.getEndDate();

        // 每页条数
        int endIndex = (int) AppHeadUtil.getReqRecNum();
        // 开始记录序号数
        int strIndex = (int) AppHeadUtil.getStrRecSer();
        strIndex = strIndex == 0 ? 0 : (strIndex - 1) * endIndex;
        String busiNoList = reqDTO.getBusiNoList();


        List<ClrCtrlDO> ClrCtrlDOlists = ClrCtrlDao.getInstance().qryClrCtrlInfoList(whereClrCtrlDO, startDate, endDate, busiNoList);
        if (ClrCtrlDOlists != null && ClrCtrlDOlists.size() == 1 && !StringTool.isNullOrEmpty(reqDTO.getBusiNo())) {

            //汇总数据
            ClrCtrlDO clrCtrlDO = ClrCtrlDOlists.get(0);
            //获得清算状态
            String stat = clrCtrlDO.getStat();
            //清算状态标志位
            String flag = stat.substring(1);

            if (ClrCtrlDO.STAT_SUCC.equals(stat)) {
                buildRes(clrCtrlDO, resDTO, strIndex, endIndex, null, 0);
                resDTO.setRecNum(1);
            } else if (ClrCtrlDO.STAT_INIT.equals(stat)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_NORMAL, "清算任务尚未处理，请检查当日对账是否完成。");
            } else if ("2".equals(flag)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_NORMAL, "清算过程出现异常，请核实。");
            } else if ("0".equals(flag)) {
                throw PubUtil.getBaseException(CommUtil.ERROR_NORMAL, "清算正在处理中，请稍后查询。");
            }

        } else if (StringTool.isNullOrEmpty(reqDTO.getBusiNo()) && ClrCtrlDOlists != null && ClrCtrlDOlists.size() > 0) {
            List<MLppMerRecListResListDTO> resListDTOList = new ArrayList<MLppMerRecListResListDTO>();
            int count = 0;
            for (ClrCtrlDO clrCtrlDO : ClrCtrlDOlists) {
                //每个商户最多产生一条清算类型为商户清算的清算明细
                count = buildRes(clrCtrlDO, resDTO, strIndex, endIndex, resListDTOList, count);
            }
            resDTO.setRecNum(count);

        }
        return resDTO;
    }

    /**
     * 获取resDTO
     *
     * @param clrCtrlDO      清算控制表信息
     * @param resDTO         商户入账响应DTO
     * @param strIndex       每页条数
     * @param endIndex       开始记录序号数
     * @param resListDTOList
     */
    private int buildRes(ClrCtrlDO clrCtrlDO, MLppMerRecListResDTO resDTO, int strIndex, int endIndex, List<MLppMerRecListResListDTO> resListDTOList, int count) {

        resDTO.setTotNum(clrCtrlDO.getTotNum());
        resDTO.setTotAmt(clrCtrlDO.getTotAmt());
        resDTO.setClrAmt(clrCtrlDO.getClrAmt());
        resDTO.setFeeAmt(clrCtrlDO.getFeeAmt());
        resDTO.setDctBankAmt(clrCtrlDO.getDctBankAmt());
        resDTO.setDctMertAmt(clrCtrlDO.getDctMertAmt());
        resDTO.setOthAmt(clrCtrlDO.getOthAmt());
        resDTO.setRfndAmt(clrCtrlDO.getRfndAmt());
        resDTO.setMualAmt(clrCtrlDO.getMualAmt());
        resDTO.setStrDate(clrCtrlDO.getStrDate());
        resDTO.setEndDate(clrCtrlDO.getEndDate());
        resDTO.setClrFlg("Y");

        ClrDtlDO whereClrDtlDO = new ClrDtlDO();
        whereClrDtlDO.setClrDate(clrCtrlDO.getClrDate());
        whereClrDtlDO.setBusiNo(clrCtrlDO.getBusiNo());
        whereClrDtlDO.setTranTp("2"); //只查商户清算的。
        //清算明细表业务查询(有无手续费)
        List<ClrDtlDO> ClrDtlDOList = ClrDtlDao.getInstance().qrylistClrDtlDO(whereClrDtlDO, strIndex, endIndex);
        if (null == resListDTOList) {
            resListDTOList = new ArrayList<MLppMerRecListResListDTO>();
        }
        if (ClrDtlDOList != null && ClrDtlDOList.size() > 0) {
            count++;
            for (int i = 0; i < ClrDtlDOList.size(); i++) {
                MLppMerRecListResListDTO resListDTO = new MLppMerRecListResListDTO();
                ClrDtlDO ClrlDtlDO = ClrDtlDOList.get(i);
                resListDTO.setSer(ClrlDtlDO.getSer());
                resListDTO.setBusiNo(ClrlDtlDO.getBusiNo());
                resListDTO.setBusiName(ClrlDtlDO.getBusiName());
                resListDTO.setClrDate(ClrlDtlDO.getClrDate());
                resListDTO.setReqDate(ClrlDtlDO.getReqDate());
                resListDTO.setPayeeAcct(ClrlDtlDO.getPayeeAcct());
                resListDTO.setTotNum(ClrlDtlDO.getTotNum());
                resListDTO.setTotAmt(ClrlDtlDO.getTotAmt());
                resListDTO.setClrAmt(ClrlDtlDO.getClrAmt());
                resListDTO.setDctBankAmt(ClrlDtlDO.getDctBankAmt());
                resListDTO.setDctMertAmt(ClrlDtlDO.getDctMertAmt());
                resListDTO.setFeeAmt(ClrlDtlDO.getFeeAmt());
                resListDTO.setMualAmt(ClrlDtlDO.getMualAmt());
                resListDTO.setOthAmt(ClrlDtlDO.getOthAmt());
                resListDTO.setRfndAmt(ClrlDtlDO.getRfndAmt());
                //批量金额按渠道汇总就一条
                if (ClrlDtlDO.getBatAmt() > 0) {
                    resListDTO.setBatAmt(ClrlDtlDO.getBatAmt());
                    resDTO.setBatAmt(ClrlDtlDO.getBatAmt());
                } else {
                    resListDTO.setBatAmt(0);
                }
                resListDTO.setBatAmt(ClrlDtlDO.getBatAmt());
                //新增清算状态
                resListDTO.setStat(clrCtrlDO.getStat());
                TrcLog.info(PubUtil.getLogFile(), "开始赋值STAT" + clrCtrlDO.getStat());
                resListDTOList.add(resListDTO);
            }
        }
        resDTO.setMLppMerRecListResListDTOList(resListDTOList);
        return count;
    }
}
