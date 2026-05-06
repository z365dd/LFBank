package com.adtec.starring_abf.busi.mlpp.web.bat;

import java.util.List;

import com.adtec.starring.log.TrcLog;
import com.adtec.starring_abf.busi.mlpp.pub.bat.dao.BatCtrlDao;
import com.adtec.starring_abf.busi.mlpp.pub.bat.entity.BatCtrlDO;
import com.adtec.starring_abf.busi.mlpp.pub.bat.service.MLppBatAutoGetBatFileService;
import com.adtec.starring_abf.busi.mlpp.util.MLppUtil;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;
import com.adtec.starring_pubfunc.util.PubUtil;

/**
 * 系统名称: 金融交易云平台<br>
 * 模块名称: 代收付模块<br>
 * 类名称: MBatBgocAutoGetBatFile<br>
 * 功能说明: 自动获取批量文件<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员：yangjqa<br>
 * 开发时间：2023年8月14日上午9:57:59<br>
 * 修改记录：<br>
 * 修改日期 修改人员 修改说明 <br>
 * ====== ======= ===========================================<br>
 * 2023年8月14日 yangjqa 创建<br>
 */

public class MLppBatAutoGetBatFile extends PubFuncDefault {
	/**
	 * 自动任务入口方法
	 * 
	 * @throws Exception
	 */
	public void handle() throws Exception {
		String logFile = PubUtil.getLogFile(); // 日志文件

		List<BatCtrlDO> batLists = BatCtrlDao.getInstance().listBatCtrlToDeal(10, "00");
		TrcLog.log(logFile, "size=" + batLists.size());
		for (int i = 0; i < batLists.size(); i++) {
			try {// 获取批量文件
				MLppBatAutoGetBatFileService.getInstance().doAutoGetBatFile(batLists.get(i));
			} catch (Exception e) {
				TrcLog.error(logFile, "获取批量文件失败[" + MLppUtil.getExceptionAllinformation(e) + "]");
			}
		}

	}
}
