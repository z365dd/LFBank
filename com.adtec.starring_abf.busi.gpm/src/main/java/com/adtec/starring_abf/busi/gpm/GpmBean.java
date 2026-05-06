package com.adtec.starring_abf.busi.gpm;

import java.io.Serializable;
import com.adtec.starring.bpm.BaseBean;
import com.adtec.starring_pubfunc.frame.IPubFunc;
import com.adtec.starring_pubfunc.frame.PubFuncFactory;

/**
 * 系统名称: 中间业务云平台<br>
 * 模块名称: 通用缴费模型<br>
 * 类名称     : GpmBean<br>
 * 功能说明: 通用缴费模型交易处理Bean<br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: huying@adtec.com.cn <br>
 * 开发时间: 2017年6月30日 上午9:42:04<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期                   修改人员          修改说明 <br>
 * ==========     =======    ===========================================<br>
 * 2017-06-30     胡映                   创建<br>
 */
public class GpmBean extends BaseBean implements Serializable {

	private static final long serialVersionUID = -6177197354414952653L;
	private PubFuncFactory factory = new PubFuncFactory();

	/**
	 * 执行功能点
	 * 
	 * @param name
	 *            功能点名称
	 */
	public void doFunc(String name) {
		IPubFunc func = factory.getPubFunc(name);
		func.run();
	}

}
