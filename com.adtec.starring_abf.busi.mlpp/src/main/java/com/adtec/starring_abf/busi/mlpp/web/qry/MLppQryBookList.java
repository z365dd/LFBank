package com.adtec.starring_abf.busi.mlpp.web.qry;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookListReqDTO;
import com.adtec.starring_abf.busi.mlpp.dto.in.MLppQryBookListResDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppQrySglBookListService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CommUtil;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : MLppQryBookList<br>
 * 功能说明: 通用缴费流水列表查询<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: yangjqa <br>
 * 开发时间: 2023年8月10日上午10:58:02<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yanjgqa 创建<br>
 */
public class MLppQryBookList extends PubFuncDefault {

    @Override
    public void handle() throws Exception {
//		String logFile = PubUtil.getLogFile();
        // 获取数据对象到DTO
        MLppQryBookListReqDTO reqDTO = new MLppQryBookListReqDTO();
        MLppQryBookListResDTO resDTO = new MLppQryBookListResDTO();
        String autoFlg = reqDTO.getAutoFlg();
        if ("0".equals(autoFlg) || "1".equals(autoFlg) || "2".equals(autoFlg)) { // 单笔或者批量
            resDTO = MLppQrySglBookListService.getInstance().dealMLppQrySglBookList(reqDTO);
        } else {
            throw PubUtil.getBaseException(CommUtil.ERROR_CHECK, "查询条件：自动标志值不符合要求");
        }

        // 返回DTO赋值，并转换DTO到数据对象
        resDTO.toDataPool();
    }

}
