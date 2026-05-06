package com.adtec.starring_abf.busi.gpm.pub.outsvc.fsign.dto;

/**
 * 系统名称: 金融交易云<br>
 * 模板名称: 流水号组件<br>
 * 类 名 称: FSignVerifSignVerifyDynListReqDTO<br>
 * 功能说明: <br>
 * 软件版权: 北京先进数通信息技术股份公司<br>
 * 开发人员: liangjr@adtec.com.cn<br>
 * 开发时间: 2018年10月31日 上午10:31:21<br>
 * 系统版本: V1.00.001<br>
 * 修改记录:<br>
 * 修改日期 修改人员 修改说明<br>
 * ===================================================<br>
 * 2018-10-31 梁举仁 创建<br>
 */

public class FSignVerifSignVerifyDynListReqDTO {
	private String key;
	private String keyName;
	private String kv;

	public FSignVerifSignVerifyDynListReqDTO() {
		this.key = "";
		this.keyName = "";
		this.kv = "";
	}

	/**
	 * @return key
	 */
	public String getKey() {
		return key;
	}

	/**
	 * @param key
	 *            要设置的 key
	 */
	public void setKey(String key) {
		this.key = key;
	}

	/**
	 * @return keyName
	 */
	public String getKeyName() {
		return keyName;
	}

	/**
	 * @param keyName
	 *            要设置的 keyName
	 */
	public void setKeyName(String keyName) {
		this.keyName = keyName;
	}

	/**
	 * @return kv
	 */
	public String getKv() {
		return kv;
	}

	/**
	 * @param kv
	 *            要设置的 kv
	 */
	public void setKv(String kv) {
		this.kv = kv;
	}

	/*
	 * （非 Javadoc）
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "FSignVerifSignVerifyDynListReqDTO [key=" + key + ", keyName=" + keyName + ", kv=" + kv + "]";
	}

}
