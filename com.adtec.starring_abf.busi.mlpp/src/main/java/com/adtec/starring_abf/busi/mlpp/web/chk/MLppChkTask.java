package com.adtec.starring_abf.busi.mlpp.web.chk;

import com.adtec.starring_abf.busi.mlpp.pub.chk.service.MLppChkTaskService;
import com.adtec.starring_pubfunc.frame.PubFuncDefault;

/**
 * 对账任务主流程
 * 
 * @author sunlu8719
 *
 */
public class MLppChkTask extends PubFuncDefault {
	@Override
	public void handle() throws Exception {

		MLppChkTaskService.getInstance().chkTaskMainProc();

	}
}
