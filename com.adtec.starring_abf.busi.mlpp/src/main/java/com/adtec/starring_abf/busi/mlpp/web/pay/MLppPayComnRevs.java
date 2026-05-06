package com.adtec.starring_abf.busi.mlpp.web.pay;

import com.adtec.starring_abf.busi.mlpp.dto.in.MLppPayComnRevsReqDTO;
import com.adtec.starring_abf.busi.mlpp.pub.pay.service.MLppPayComnRevsService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.CLog;
import com.adtec.starring_pubfunc.util.PubUtil;
/**
 * 系统名称: 金融交易云<br>
 * 模块名称: 生活缴费平台模型<br>
 * 类名称 : MLppPayComnRevs<br>
 * 功能说明: 通用缴费冲正<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发时间: 2023年8月10日上午10:58:02<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明 <br>
 * ========== ======= ===========================================<br>
 * 2023年8月10日 yanjgqa 创建<br>
 */
public class MLppPayComnRevs extends PubFuncDefault {

	@Override
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile();
		CLog.info(logFile, "%s", ()->"通用缴费冲正开始");
		// 获取数据对象到DTO
		MLppPayComnRevsReqDTO reqDTO = new MLppPayComnRevsReqDTO();

		// TODO 逻辑处理
		MLppPayComnRevsService.getInstance().dealMLppPayComnRevs(reqDTO);
		// 返回DTO赋值，并转换DTO到数据对象
//		MLppPayComnRevsResDTO resDTO = new MLppPayComnRevsResDTO();
//		resDTO.toDataPool();
		CLog.info(logFile, "%s", ()->"通用缴费冲正结束");
	}

}
